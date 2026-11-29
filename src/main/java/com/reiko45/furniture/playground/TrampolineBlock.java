package com.reiko45.furniture.playground;

import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.block.ConnectingTableBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A trampoline. Trampolines of one color next to each other join into a big one. Land on it and you
 * bounce back up a little higher each time, up to a limit; you never take fall damage on it. Sneak to
 * stop bouncing.
 */
public class TrampolineBlock extends ConnectingTableBlock {
    /** Upward speed added on each bounce, and the most it bounces you up with (about 8 blocks high). */
    public static final double BOOST = 0.12;
    public static final double MAX_BOUNCE = 1.5;
    /** Falling this far onto a trampoline counts for the Boing! advancement. */
    public static final float HIGH_FALL = 8;

    public TrampolineBlock(Properties properties, VoxelShape top, VoxelShape northWestLeg) {
        super(properties, top, northWestLeg);
    }

    @Override
    public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, float fallDistance) {
        if (entity.isSuppressingBounce()) {
            super.fallOn(level, state, pos, entity, fallDistance);
            return;
        }
        if (!level.isClientSide && fallDistance >= HIGH_FALL && entity instanceof Player player) {
            FurnitureActionTrigger.award(player, FurnitureActionTrigger.BOING);
        }
        entity.causeFallDamage(fallDistance, 0.0F, level.damageSources().fall());
    }

    @Override
    public void updateEntityAfterFallOn(BlockGetter level, Entity entity) {
        Vec3 motion = entity.getDeltaMovement();
        if (entity.isSuppressingBounce() || motion.y >= 0) {
            super.updateEntityAfterFallOn(level, entity);
            return;
        }
        entity.setDeltaMovement(motion.x, bounce(motion.y, entity instanceof LivingEntity), motion.z);
    }

    /** The upward speed after landing at {@code fallSpeed} (negative). */
    public static double bounce(double fallSpeed, boolean living) {
        double up = Math.min(-fallSpeed + BOOST, MAX_BOUNCE);
        return living ? up : up * 0.8;
    }
}
