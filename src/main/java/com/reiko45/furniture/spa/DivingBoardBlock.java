package com.reiko45.furniture.spa;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.block.FurnitureBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * A springy diving board; its tip points the way it faces. Land on it (jump on it) and it throws you up
 * and out over the water. Sneak to stand on it without bouncing.
 */
public class DivingBoardBlock extends FurnitureBlock {
    public static final double BOUNCE = 0.95;
    public static final double FORWARD = 0.35;

    public DivingBoardBlock(Properties properties) {
        super(properties, ShapeUtil.boxes(ShapeUtil.box(3, 0, 0, 13, 5, 16)));
    }

    @Override
    public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, float fallDistance) {
        if (entity.isSuppressingBounce()) {
            super.fallOn(level, state, pos, entity, fallDistance);
        } else {
            entity.causeFallDamage(fallDistance, 0.0F, level.damageSources().fall());
        }
    }

    @Override
    public void updateEntityAfterFallOn(BlockGetter level, Entity entity) {
        if (entity.isSuppressingBounce()) {
            super.updateEntityAfterFallOn(level, entity);
            return;
        }
        Vec3 motion = entity.getDeltaMovement();
        if (motion.y < -0.05) {
            Direction tip = level.getBlockState(entity.getOnPos()).getBlock() == this
                    ? level.getBlockState(entity.getOnPos()).getValue(FACING) : Direction.NORTH;
            entity.setDeltaMovement(motion.x + tip.getStepX() * FORWARD, BOUNCE, motion.z + tip.getStepZ() * FORWARD);
        } else {
            super.updateEntityAfterFallOn(level, entity);
        }
    }
}
