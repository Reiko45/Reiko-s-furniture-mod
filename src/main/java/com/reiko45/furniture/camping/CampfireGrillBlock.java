package com.reiko45.furniture.camping;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.outdoor.GrillBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/** A grate over a ring of stones and a log fire. It cooks like the grill (four pieces of raw food), and smokes while lit. */
public class CampfireGrillBlock extends GrillBlock {
    public CampfireGrillBlock(Properties properties) {
        super(properties, ShapeUtil.boxes(ShapeUtil.box(0, 0, 0, 16, 11, 16)));
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        super.animateTick(state, level, pos, random);
        if (state.getValue(LIT) && random.nextInt(3) == 0) {
            level.addAlwaysVisibleParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, true, pos.getX() + 0.5 + random.nextDouble() / 3 * (random.nextBoolean() ? 1 : -1),
                    pos.getY() + 0.8, pos.getZ() + 0.5 + random.nextDouble() / 3 * (random.nextBoolean() ? 1 : -1), 0, 0.05, 0);
        }
    }
}
