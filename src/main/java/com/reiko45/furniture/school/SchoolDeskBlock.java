package com.reiko45.furniture.school;

import com.reiko45.furniture.core.block.SeatBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A school desk with its chair: you sit on the chair at the back, facing the desk. */
public class SchoolDeskBlock extends SeatBlock {
    /** How far back from the middle of the block the chair is. */
    public static final double CHAIR = 0.22;

    public SchoolDeskBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape, 7);
    }

    @Override
    public Vec3 riderOffset(Level level, BlockPos pos, BlockState state) {
        Direction back = state.getValue(FACING).getOpposite();
        return new Vec3(back.getStepX() * CHAIR, 0, back.getStepZ() * CHAIR);
    }
}
