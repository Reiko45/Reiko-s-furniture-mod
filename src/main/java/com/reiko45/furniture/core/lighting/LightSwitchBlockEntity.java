package com.reiko45.furniture.core.lighting;

import com.reiko45.furniture.core.smarthome.LinkedDevicesBlockEntity;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Remembers the lamps a light switch controls. The list comes from the switch item when it is placed
 * and goes back onto the item when the switch is broken.
 */
public class LightSwitchBlockEntity extends LinkedDevicesBlockEntity {
    /** How far a switch with {@code AutoLink} looks for lamps. */
    public static final int AUTO_LINK_RANGE = 6;

    /**
     * Set on switches in structures (like the village workshop), whose lamp positions can't be saved in
     * advance: the first time the switch is used, it links the lamps around it.
     */
    private boolean autoLink;

    public LightSwitchBlockEntity(BlockPos pos, BlockState state) {
        super(Lighting.LIGHT_SWITCH_BLOCK_ENTITY.get(), pos, state);
    }

    public List<BlockPos> lamps() {
        return devices();
    }

    /** Keeps lamps within reach of the switch, up to the maximum. */
    public void setLamps(List<BlockPos> lamps) {
        setDevices(lamps);
    }

    public boolean autoLink() {
        return autoLink;
    }

    /** Links every lamp within {@link #AUTO_LINK_RANGE} blocks (up to the maximum), and stops auto-linking. */
    public void linkNearby(Level level) {
        List<BlockPos> found = new ArrayList<>();
        for (BlockPos pos : BlockPos.betweenClosed(worldPosition.offset(-AUTO_LINK_RANGE, -AUTO_LINK_RANGE, -AUTO_LINK_RANGE),
                worldPosition.offset(AUTO_LINK_RANGE, AUTO_LINK_RANGE, AUTO_LINK_RANGE))) {
            BlockState state = level.getBlockState(pos);
            if (Lighting.isLamp(state)) {
                BlockPos lamp = Lighting.lampPos(state, pos).immutable();
                if (!found.contains(lamp)) {
                    found.add(lamp);
                }
            }
        }
        autoLink = false;
        setLamps(found);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (autoLink) {
            tag.putBoolean("AutoLink", true);
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        autoLink = tag.getBoolean("AutoLink");
    }
}
