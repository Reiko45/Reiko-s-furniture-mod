package com.reiko45.furniture.lab;

import com.reiko45.furniture.core.block.FurnitureBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/** A moon calendar on the wall: it always shows tonight's phase of the moon (0 is a full moon, as in vanilla). */
public class MoonCalendarBlock extends FurnitureBlock {
    public static final IntegerProperty PHASE = IntegerProperty.create("phase", 0, 7);
    /** How often it looks at the sky again. */
    public static final int CHECK_TICKS = 100;

    public MoonCalendarBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape);
        registerDefaultState(defaultBlockState().setValue(PHASE, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(PHASE);
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return state == null ? null : state.setValue(PHASE, context.getLevel().getMoonPhase());
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        if (!state.is(oldState.getBlock())) {
            level.scheduleTick(pos, this, 1);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int phase = level.getMoonPhase();
        if (state.getValue(PHASE) != phase) {
            level.setBlock(pos, state.setValue(PHASE, phase), Block.UPDATE_CLIENTS);
        }
        level.scheduleTick(pos, this, CHECK_TICKS);
    }
}
