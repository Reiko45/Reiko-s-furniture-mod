package com.reiko45.furniture.playground;

import com.reiko45.furniture.core.block.SeatBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A picnic table with its benches. You sit on the front bench, facing the table. */
public class PicnicTableBlock extends SeatBlock {
    /** How far the front bench is from the middle of the block. */
    public static final double BENCH = 0.3;

    public PicnicTableBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape, 7);
    }

    @Override
    public Vec3 riderOffset(Level level, BlockPos pos, BlockState state) {
        Direction front = state.getValue(FACING);
        return new Vec3(front.getStepX() * BENCH, 0, front.getStepZ() * BENCH);
    }

    @Override
    public Direction sitterFacing(BlockState state) {
        return state.getValue(FACING).getOpposite();
    }
}
