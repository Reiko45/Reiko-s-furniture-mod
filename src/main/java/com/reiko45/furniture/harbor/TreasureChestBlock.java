package com.reiko45.furniture.harbor;

import com.reiko45.furniture.office.SafeBlock;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A treasure chest: a safe in pirate's clothing. Only the player who placed it can open or break it. */
public class TreasureChestBlock extends SafeBlock {
    public TreasureChestBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape);
    }

    @Override
    public SoundEvent openSound() {
        return SoundEvents.CHEST_OPEN;
    }

    @Override
    public SoundEvent closeSound() {
        return SoundEvents.CHEST_CLOSE;
    }
}
