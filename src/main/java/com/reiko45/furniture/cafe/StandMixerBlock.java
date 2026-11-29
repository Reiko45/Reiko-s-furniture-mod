package com.reiko45.furniture.cafe;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

/** A stand mixer. Right-click and it whirs for three seconds with its beater down in the bowl. */
public class StandMixerBlock extends FurnitureBlock {
    public static final BooleanProperty RUNNING = BooleanProperty.create("running");
    public static final int RUN_TICKS = 60;

    public StandMixerBlock(Properties properties) {
        super(properties, ShapeUtil.boxes(ShapeUtil.box(4, 0, 3, 12, 13, 13)));
        registerDefaultState(defaultBlockState().setValue(RUNNING, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(RUNNING);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide && !state.getValue(RUNNING)) {
            level.setBlock(pos, state.setValue(RUNNING, true), Block.UPDATE_ALL);
            level.playSound(null, pos, ModSounds.BLENDER.get(), SoundSource.BLOCKS, 0.6F, 1.3F);
            level.scheduleTick(pos, this, RUN_TICKS);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(RUNNING)) {
            level.setBlock(pos, state.setValue(RUNNING, false), Block.UPDATE_ALL);
        }
    }
}
