package com.reiko45.furniture.core.smarthome;

import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.lighting.Lighting;
import com.reiko45.furniture.core.registry.ModDataComponents;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/** A block with linked devices (see {@link LinkedDevicesBlockEntity}). Its drop keeps the links. */
public abstract class LinkedDevicesBlock extends FurnitureBlock implements EntityBlock {
    protected LinkedDevicesBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape);
    }

    /** Tells the player if some linked devices are too far from where the block went. */
    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide && placer instanceof Player player) {
            long far = stack.getOrDefault(ModDataComponents.LINKED_LAMPS.get(), List.<BlockPos>of()).stream()
                    .filter(device -> !device.closerThan(pos, Lighting.MAX_DISTANCE)).count();
            if (far > 0) {
                player.displayClientMessage(Component.translatable("message.reikos_furniture.devices_too_far", far,
                        Lighting.MAX_DISTANCE), false);
            }
        }
    }
}
