package com.reiko45.furniture.core.text;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

/**
 * Wall pieces that join side by side into one long row with one text spread over it: neon signs and
 * school boards. The text belongs to the row's first piece (the viewer's left). Pieces only join others
 * of the same block facing the same way, so the {@link #LEFT}/{@link #RIGHT} flags say where a row goes.
 */
public interface RowText extends TextFurniture {
    /** Whether the row goes on to the viewer's left or right. */
    BooleanProperty LEFT = BooleanProperty.create("left");
    BooleanProperty RIGHT = BooleanProperty.create("right");
    /** Text is spread over at most this many pieces. */
    int MAX_ROW = 16;

    /** The viewer's left, where the text starts. */
    static Direction leftOf(BlockState state) {
        return state.getValue(HorizontalDirectionalBlock.FACING).getClockWise();
    }

    static Direction rightOf(BlockState state) {
        return state.getValue(HorizontalDirectionalBlock.FACING).getCounterClockWise();
    }

    /** Whether {@code other} continues the row of {@code state}: the same block, facing the same way. */
    static boolean joins(BlockState state, BlockState other) {
        return other.is(state.getBlock()) && other.getValue(HorizontalDirectionalBlock.FACING) == state.getValue(HorizontalDirectionalBlock.FACING);
    }

    /** Sets the join flags from the neighbours. */
    static BlockState connect(BlockState state, BlockGetter level, BlockPos pos) {
        return state.setValue(LEFT, joins(state, level.getBlockState(pos.relative(leftOf(state)))))
                .setValue(RIGHT, joins(state, level.getBlockState(pos.relative(rightOf(state)))));
    }

    /** The first piece of the row {@code pos} is in. */
    static BlockPos owner(BlockGetter level, BlockPos pos) {
        BlockPos at = pos;
        BlockState state = level.getBlockState(at);
        for (int i = 0; i < 64 && state.getBlock() instanceof RowText && state.getValue(LEFT); i++) {
            BlockPos next = at.relative(leftOf(state));
            BlockState nextState = level.getBlockState(next);
            if (!(nextState.getBlock() instanceof RowText)) {
                break;
            }
            at = next;
            state = nextState;
        }
        return at;
    }

    /** The pieces of a row from its first one, up to {@code max}. */
    static List<BlockPos> row(BlockGetter level, BlockPos owner, int max) {
        List<BlockPos> row = new ArrayList<>();
        BlockPos at = owner;
        BlockState state = level.getBlockState(at);
        while (state.getBlock() instanceof RowText && row.size() < max) {
            row.add(at);
            if (!state.getValue(RIGHT)) {
                break;
            }
            at = at.relative(rightOf(state));
            state = level.getBlockState(at);
        }
        return row;
    }

    /** The row's text: the first text found along it (it is normally on the first piece). */
    static List<String> text(BlockGetter level, List<BlockPos> row) {
        for (BlockPos pos : row) {
            if (level.getBlockEntity(pos) instanceof TextBlockEntity text && text.hasText()) {
                return text.lines();
            }
        }
        return List.of();
    }

    /** Call before a piece is removed: if it was a row's first piece, its text moves to the next one. */
    static void handOnText(BlockState state, Level level, BlockPos pos, BlockState newState) {
        if (!level.isClientSide && !state.is(newState.getBlock()) && state.getValue(RIGHT)
                && level.getBlockEntity(pos) instanceof TextBlockEntity text && text.hasText()) {
            BlockPos next = pos.relative(rightOf(state));
            if (level.getBlockEntity(next) instanceof TextBlockEntity nextText && !nextText.hasText()) {
                nextText.setLines(text.lines());
            }
        }
    }
}
