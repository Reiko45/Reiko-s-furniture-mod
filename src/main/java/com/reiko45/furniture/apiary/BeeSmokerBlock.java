package com.reiko45.furniture.apiary;

import com.reiko45.furniture.core.block.FurnitureBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A beekeeper's smoker: a tin can with bellows, puffing a little smoke from its spout. */
public class BeeSmokerBlock extends FurnitureBlock {
    public BeeSmokerBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(4) == 0) {
            level.addParticle(ParticleTypes.SMOKE, pos.getX() + 0.5, pos.getY() + 0.85, pos.getZ() + 0.5, 0, 0.02, 0);
        }
    }
}
