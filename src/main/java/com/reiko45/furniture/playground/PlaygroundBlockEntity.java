package com.reiko45.furniture.playground;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * How far a swing has swung or a seesaw has tipped. It is worked out on both sides every tick from the
 * game time and who is sitting, so the server (where riders are placed) and the client (which draws the
 * moving seat and plank) agree without sending anything. Nothing is saved.
 */
public class PlaygroundBlockEntity extends BlockEntity {
    /** Blocks with a moving part that this block entity keeps track of. */
    public interface Moving {
        /** Moves the angle on by one tick. */
        void move(Level level, BlockPos pos, BlockState state, PlaygroundBlockEntity entity);
    }

    float prevAngle;
    float angle;
    /** How far the swing goes out at most right now (it builds up and dies down). */
    float amplitude;

    public PlaygroundBlockEntity(BlockPos pos, BlockState state) {
        super(PlaygroundFurniture.PLAYGROUND_BLOCK_ENTITY.get(), pos, state);
    }

    /** The angle in radians: the swing forward of rest, or the seesaw's main end down. */
    public float angle() {
        return angle;
    }

    public float angle(float partialTick) {
        return Mth.lerp(partialTick, prevAngle, angle);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, PlaygroundBlockEntity entity) {
        entity.prevAngle = entity.angle;
        if (state.getBlock() instanceof Moving moving) {
            moving.move(level, pos, state, entity);
        }
    }
}
