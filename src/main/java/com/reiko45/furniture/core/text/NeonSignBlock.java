package com.reiko45.furniture.core.text;

import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * A neon sign. Signs of the same color next to each other on a wall join into one long sign, and the
 * text (two lines) is spread over the whole row; it belongs to the sign at the row's start (the
 * viewer's left). Right-click to write on it; sneak and right-click, redstone or a light switch turn
 * the whole row on and off.
 */
public class NeonSignBlock extends SwitchableFurnitureBlock implements EntityBlock, RowText {
    /** Whether the row goes on to the viewer's left or right. */
    public static final BooleanProperty LEFT = RowText.LEFT;
    public static final BooleanProperty RIGHT = RowText.RIGHT;
    /** Text is spread over at most this many signs; longer rows just glow. */
    public static final int MAX_ROW = RowText.MAX_ROW;
    public static final int LINES = 2;
    public static final int MAX_LENGTH = 32;

    private final DyeColor color;

    public NeonSignBlock(Properties properties, VoxelShape northShape, DyeColor color) {
        super(properties, northShape);
        this.color = color;
        registerDefaultState(defaultBlockState().setValue(LEFT, false).setValue(RIGHT, false));
    }

    public DyeColor color() {
        return color;
    }

    @Override
    public int textLines() {
        return LINES;
    }

    @Override
    public int maxLength() {
        return MAX_LENGTH;
    }

    @Override
    public Style textStyle() {
        return Style.NEON;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LEFT, RIGHT);
    }

    /** The viewer's left, where the text starts. */
    public static Direction leftOf(BlockState state) {
        return RowText.leftOf(state);
    }

    public static Direction rightOf(BlockState state) {
        return RowText.rightOf(state);
    }

    private static boolean joins(BlockState state, BlockState other) {
        return RowText.joins(state, other);
    }

    private static BlockState connect(BlockState state, BlockGetter level, BlockPos pos) {
        return RowText.connect(state, level, pos);
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state == null) {
            return null;
        }
        // Lit when placed, unless it joins a row that is switched off.
        BlockState joined = connect(state.setValue(LIT, true), context.getLevel(), context.getClickedPos());
        for (Direction side : new Direction[] {leftOf(joined), rightOf(joined)}) {
            BlockState neighbour = context.getLevel().getBlockState(context.getClickedPos().relative(side));
            if (joins(joined, neighbour)) {
                return joined.setValue(LIT, neighbour.getValue(LIT));
            }
        }
        return joined;
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level,
                                     BlockPos pos, BlockPos neighborPos) {
        return connect(super.updateShape(state, direction, neighborState, level, pos, neighborPos), level, pos);
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        return mirror == Mirror.NONE ? mirrored : mirrored.setValue(LEFT, state.getValue(RIGHT)).setValue(RIGHT, state.getValue(LEFT));
    }

    /** The first sign of the row {@code pos} is in. */
    public static BlockPos owner(BlockGetter level, BlockPos pos) {
        return RowText.owner(level, pos);
    }

    /** The signs of a row from its first one, up to {@code max}. */
    public static List<BlockPos> row(BlockGetter level, BlockPos owner, int max) {
        return RowText.row(level, owner, max);
    }

    /** The row's text: the first text found along it (it is normally on the first sign). */
    public static List<String> text(BlockGetter level, List<BlockPos> row) {
        return RowText.text(level, row);
    }

    /** The whole row switches together; each sign keeps its own redstone power. */
    @Override
    protected void setSwitched(Level level, BlockPos pos, BlockState oldState, BlockState newState) {
        super.setSwitched(level, pos, oldState, newState);
        boolean lit = newState.getValue(LIT);
        for (BlockPos sign : row(level, owner(level, pos), 64)) {
            BlockState state = level.getBlockState(sign);
            if (!sign.equals(pos) && state.getValue(LIT) != lit) {
                level.setBlock(sign, state.setValue(LIT, lit), Block.UPDATE_ALL);
            }
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (player.isSecondaryUseActive()) {
            return super.useWithoutItem(state, level, pos, player, hit);
        }
        if (level.isClientSide) {
            TextClient.openEditor(level, pos);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (level.isClientSide && placer instanceof Player && text(level, row(level, owner(level, pos), MAX_ROW)).isEmpty()) {
            TextClient.openEditorFor(level, pos, placer);
        }
    }

    /** When the first sign of a row is broken, its text moves to the next one. */
    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        RowText.handOnText(state, level, pos, newState);
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    @Override
    @Nullable
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TextBlockEntity(pos, state);
    }
}
