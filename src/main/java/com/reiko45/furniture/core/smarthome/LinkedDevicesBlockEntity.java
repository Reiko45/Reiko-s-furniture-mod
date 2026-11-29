package com.reiko45.furniture.core.smarthome;

import com.reiko45.furniture.core.lighting.Lighting;
import com.reiko45.furniture.core.registry.ModDataComponents;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * A block that controls other furniture (a light switch, control panel, lamp timer or motion sensor):
 * it remembers the devices linked to it. The list comes from the item when the block is placed and goes
 * back onto the item when it is broken, and is sent to the client (the control panel shows counts).
 */
public abstract class LinkedDevicesBlockEntity extends BlockEntity {
    private List<BlockPos> devices = List.of();

    protected LinkedDevicesBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public List<BlockPos> devices() {
        return devices;
    }

    /** Keeps the devices within reach, up to the maximum. Returns how many were left out for being too far. */
    public int setDevices(List<BlockPos> list) {
        List<BlockPos> kept = new ArrayList<>();
        int far = 0;
        for (BlockPos device : list) {
            if (!device.closerThan(worldPosition, Lighting.MAX_DISTANCE)) {
                far++;
            } else if (kept.size() < Lighting.MAX_LAMPS && !kept.contains(device)) {
                kept.add(device.immutable());
            }
        }
        devices = List.copyOf(kept);
        setChanged();
        if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
        return far;
    }

    @Override
    protected void applyImplicitComponents(DataComponentInput input) {
        super.applyImplicitComponents(input);
        setDevices(input.getOrDefault(ModDataComponents.LINKED_LAMPS.get(), List.of()));
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);
        if (!devices.isEmpty()) {
            components.set(ModDataComponents.LINKED_LAMPS.get(), devices);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        BlockPos.CODEC.listOf().encodeStart(NbtOps.INSTANCE, devices).ifSuccess(list -> tag.put("Lamps", list));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        Tag list = tag.get("Lamps");
        devices = list == null ? List.of() : BlockPos.CODEC.listOf().parse(NbtOps.INSTANCE, list).result().orElse(List.of());
    }

    @Override
    @SuppressWarnings("deprecation")
    public void removeComponentsFromTag(CompoundTag tag) {
        tag.remove("Lamps");
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveCustomOnly(registries);
    }

    @Override
    @Nullable
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
