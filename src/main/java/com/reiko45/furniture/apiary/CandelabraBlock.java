package com.reiko45.furniture.apiary;

import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A brass candelabra with three beeswax candles. A lamp like any other, so switches, panels and timers work it. */
public class CandelabraBlock extends SwitchableFurnitureBlock {
    /** Where the three flames are, for a north-facing candelabra (pixels). */
    private static final double[][] FLAMES = {{4.5, 14.5}, {8, 15.5}, {11.5, 14.5}};

    public CandelabraBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (!state.getValue(LIT)) {
            return;
        }
        // The arms run across the candelabra: along the direction to its right.
        net.minecraft.core.Direction across = state.getValue(FACING).getClockWise();
        for (double[] flame : FLAMES) {
            double offset = (flame[0] - 8) / 16;
            if (random.nextInt(3) == 0) {
                level.addParticle(ParticleTypes.SMALL_FLAME, pos.getX() + 0.5 + across.getStepX() * offset, pos.getY() + flame[1] / 16,
                        pos.getZ() + 0.5 + across.getStepZ() * offset, 0, 0, 0);
            }
        }
    }
}
