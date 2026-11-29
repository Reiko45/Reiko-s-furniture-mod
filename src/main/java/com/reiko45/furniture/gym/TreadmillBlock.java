package com.reiko45.furniture.gym;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import com.reiko45.furniture.core.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * A treadmill. Switch it on (right-click or redstone) and run on it: the belt carries you back towards
 * the end you step on from, and ten seconds of running give Speed.
 */
public class TreadmillBlock extends SwitchableFurnitureBlock {
    /** How fast the running belt carries you, in blocks per tick. */
    public static final double BELT_SPEED = 0.04;

    public TreadmillBlock(Properties properties) {
        super(properties, ShapeUtil.boxes(ShapeUtil.box(1, 0, 0, 15, 3, 16), ShapeUtil.box(1, 3, 13, 15, 16, 16)));
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
        if (state.getValue(LIT) && !entity.isSteppingCarefully()) {
            Direction back = state.getValue(FACING);
            entity.setDeltaMovement(entity.getDeltaMovement().add(back.getStepX() * BELT_SPEED, 0, back.getStepZ() * BELT_SPEED));
            if (!level.isClientSide && level.getGameTime() % 50 == 0) {
                level.playSound(null, pos, ModSounds.TREADMILL.get(), SoundSource.BLOCKS, 0.6F, 1.0F);
            }
        }
        super.stepOn(level, pos, state, entity);
    }
}
