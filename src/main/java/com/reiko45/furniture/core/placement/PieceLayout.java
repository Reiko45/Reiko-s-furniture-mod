package com.reiko45.furniture.core.placement;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;

/**
 * The blocks a piece of furniture takes up, worked out from the state of its main block (the one its
 * item places): the upper half of tall pieces and doors, the head of beds, and whatever a
 * {@link MultiBlockPiece} adds. Used by the placement preview and by room blueprints.
 */
public final class PieceLayout {
    /** One block of a piece. */
    public record Part(BlockPos pos, BlockState state) {
    }

    private PieceLayout() {
    }

    /** Every block the piece puts into the world when {@code state} is placed at {@code main}, the main block first. */
    public static List<Part> parts(BlockPos main, BlockState state) {
        List<Part> parts = new ArrayList<>();
        parts.add(new Part(main, state));
        Block block = state.getBlock();
        if (block instanceof MultiBlockPiece piece) {
            parts.addAll(piece.extraParts(main, state));
        } else if (state.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF)) {
            if (state.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.LOWER) {
                parts.add(new Part(main.above(), state.setValue(BlockStateProperties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.UPPER)));
            }
        } else if (block instanceof BedBlock && state.hasProperty(BedBlock.PART) && state.getValue(BedBlock.PART) == BedPart.FOOT) {
            parts.add(new Part(main.relative(state.getValue(BedBlock.FACING)), state.setValue(BedBlock.PART, BedPart.HEAD)));
        }
        return parts;
    }

    /**
     * Whether {@code state} is the main block of its piece: the lower half, the foot of a bed, the part a
     * {@link MultiBlockPiece} places. Helper blocks without an item of their own (top bunks) never are.
     */
    public static boolean isMain(BlockState state) {
        Block block = state.getBlock();
        if (block.asItem() == Items.AIR) {
            return false;
        }
        if (block instanceof MultiBlockPiece piece) {
            return piece.isMainPart(state);
        }
        if (state.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF)) {
            return state.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.LOWER;
        }
        if (block instanceof BedBlock && state.hasProperty(BedBlock.PART)) {
            return state.getValue(BedBlock.PART) == BedPart.FOOT;
        }
        return true;
    }
}
