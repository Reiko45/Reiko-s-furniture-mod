package com.reiko45.furniture.playground;

import com.reiko45.furniture.core.block.FurnitureBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

/**
 * Shared handling of the two-block pieces placed in a row (the slide and the seesaw): the second part
 * goes in front of the first, each part needs the other, and breaking either breaks both (dropping one).
 */
final class TwoParts {
    private TwoParts() {
    }

    /** Whether there is room for the second part in front of the clicked spot. */
    static boolean fits(BlockPlaceContext context, Direction facing) {
        return context.getLevel().getBlockState(context.getClickedPos().relative(facing)).canBeReplaced(context);
    }

    /** Puts the second part in (server side). */
    static void place(Level level, BlockPos pos, BlockState other) {
        level.setBlock(pos, other.setValue(FurnitureBlock.WATERLOGGED, level.getFluidState(pos).getType() == Fluids.WATER), Block.UPDATE_ALL);
    }

    /** The block a part turns into when its other part, towards {@code partner}, is no longer there. */
    static BlockState gone(BlockState state) {
        return state.getValue(FurnitureBlock.WATERLOGGED) ? Blocks.WATER.defaultBlockState() : Blocks.AIR.defaultBlockState();
    }

    /** In creative mode, breaking the second part must not drop an item from the first. */
    static void breakMainQuietly(Level level, BlockPos main, Block block, Player player) {
        BlockState mainState = level.getBlockState(main);
        if (!level.isClientSide && player.isCreative() && mainState.is(block)) {
            level.setBlock(main, gone(mainState), Block.UPDATE_ALL | Block.UPDATE_SUPPRESS_DROPS);
            level.levelEvent(player, 2001, main, Block.getId(mainState));
        }
    }
}
