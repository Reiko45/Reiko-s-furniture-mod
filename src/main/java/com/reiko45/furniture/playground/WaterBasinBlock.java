package com.reiko45.furniture.playground;

import com.reiko45.furniture.kitchen.SinkBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A garden fountain or a bird bath: a stone basin of water. Like a sink, it fills buckets and bottles
 * and takes water buckets back. The fountain's water splashes down from the top all the time.
 */
public class WaterBasinBlock extends SinkBlock {
    private final boolean fountain;

    public WaterBasinBlock(Properties properties, VoxelShape northShape, boolean fountain) {
        super(properties, northShape);
        this.fountain = fountain;
    }

    public boolean isFountain() {
        return fountain;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (!fountain) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            level.addParticle(ParticleTypes.SPLASH, pos.getX() + 0.3 + random.nextDouble() * 0.4, pos.getY() + 0.45,
                    pos.getZ() + 0.3 + random.nextDouble() * 0.4, 0, 0.05, 0);
        }
        if (random.nextInt(8) == 0) {
            level.playLocalSound(pos, SoundEvents.WATER_AMBIENT, SoundSource.BLOCKS, 0.25F, 1.2F + random.nextFloat() * 0.2F, false);
        }
    }
}
