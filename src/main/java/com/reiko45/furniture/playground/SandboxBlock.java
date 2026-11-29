package com.reiko45.furniture.playground;

import com.reiko45.furniture.core.block.ConnectingTableBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A sandbox. Sandboxes of the same wood next to each other join into one, with posts only at the outer
 * corners and boards only around the outside. Right-click with an empty hand to build a sandcastle, and
 * again to flatten it.
 */
public class SandboxBlock extends ConnectingTableBlock {
    public static final BooleanProperty CASTLE = BooleanProperty.create("castle");

    public SandboxBlock(Properties properties, VoxelShape top, VoxelShape northWestPost) {
        super(properties, top, northWestPost);
        registerDefaultState(defaultBlockState().setValue(CASTLE, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(CASTLE);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide) {
            level.setBlock(pos, state.cycle(CASTLE), Block.UPDATE_ALL);
            level.playSound(null, pos, SoundEvents.SAND_PLACE, SoundSource.BLOCKS, 0.8F, state.getValue(CASTLE) ? 0.8F : 1.1F);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
