package com.reiko45.furniture.school;

import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.text.RowText;
import com.reiko45.furniture.core.text.TextBlockEntity;
import com.reiko45.furniture.core.text.TextEditing;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * A blackboard or whiteboard on the wall. Boards of the same kind side by side join into one long board,
 * and the text (three lines) is written across the whole row in chalk or marker. Right-click to write.
 */
public class BoardBlock extends FurnitureBlock implements EntityBlock, RowText {
    public static final int LINES = 3;
    public static final int MAX_LENGTH = 32;
    private final int textColor;

    public BoardBlock(Properties properties, VoxelShape northShape, int textColor) {
        super(properties, northShape);
        this.textColor = textColor;
        registerDefaultState(defaultBlockState().setValue(LEFT, false).setValue(RIGHT, false));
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
        return Style.CHALK;
    }

    @Override
    public int textColor() {
        return textColor;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LEFT, RIGHT);
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return state == null ? null : RowText.connect(state, context.getLevel(), context.getClickedPos());
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level,
                                     BlockPos pos, BlockPos neighborPos) {
        return RowText.connect(super.updateShape(state, direction, neighborState, level, pos, neighborPos), level, pos);
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        return mirror == Mirror.NONE ? mirrored : mirrored.setValue(LEFT, state.getValue(RIGHT)).setValue(RIGHT, state.getValue(LEFT));
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.isClientSide) {
            TextEditing.openEditor(level, pos);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (level.isClientSide && placer instanceof Player
                && RowText.text(level, RowText.row(level, RowText.owner(level, pos), MAX_ROW)).isEmpty()) {
            TextEditing.openEditorFor(level, pos, placer);
        }
    }

    /** When the first board of a row is wiped away, its text moves to the next one. */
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
