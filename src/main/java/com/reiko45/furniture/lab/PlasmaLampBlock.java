package com.reiko45.furniture.lab;

import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A plasma lamp: a glass globe full of purple sparks. A lamp like any other, so switches, panels and timers work it. */
public class PlasmaLampBlock extends SwitchableFurnitureBlock {
    public PlasmaLampBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(LIT) && random.nextInt(4) == 0) {
            double angle = random.nextDouble() * Math.PI * 2;
            level.addParticle(ParticleTypes.ELECTRIC_SPARK, pos.getX() + 0.5 + Math.cos(angle) * 0.22, pos.getY() + 0.45 + random.nextDouble() * 0.2,
                    pos.getZ() + 0.5 + Math.sin(angle) * 0.22, 0, 0, 0);
        }
    }
}
