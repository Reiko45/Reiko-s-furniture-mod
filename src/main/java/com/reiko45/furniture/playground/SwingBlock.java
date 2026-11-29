package com.reiko45.furniture.playground;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.block.SeatBlock;
import com.reiko45.furniture.core.block.TallBlockHelper;
import com.reiko45.furniture.core.entity.SeatEntity;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * A swing on a two-block-tall frame. Sit on it and it starts to swing, higher and higher, and slows down
 * again when you get off. The seat and its chains are drawn by {@link PlaygroundRenderer} (the
 * {@code seat=true} state is never placed: it is only the seat's model).
 */
public class SwingBlock extends SeatBlock implements EntityBlock, PlaygroundBlockEntity.Moving {
    public static final EnumProperty<DoubleBlockHalf> HALF = TallBlockHelper.HALF;
    public static final BooleanProperty SEAT = BooleanProperty.create("seat");
    /** Height of the beam the seat hangs from, above the bottom of the lower block. */
    public static final float PIVOT = 30F / 16;
    /** From the beam down to the seat. */
    public static final float ROPE = PIVOT - 6F / 16;
    /** How far it swings at most (about 35 degrees), and how long one swing takes. */
    public static final float MAX_ANGLE = 0.6F;
    public static final int PERIOD = 50;

    private final Map<Direction, VoxelShape> upperShapes;

    public SwingBlock(Properties properties, VoxelShape lowerShape, VoxelShape upperShape) {
        super(properties, lowerShape, 6, false);
        this.upperShapes = ShapeUtil.horizontal(upperShape);
        registerDefaultState(defaultBlockState().setValue(HALF, DoubleBlockHalf.LOWER).setValue(SEAT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(HALF, SEAT);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return TallBlockHelper.isUpper(state) ? upperShapes.get(state.getValue(FACING)) : super.getShape(state, level, pos, context);
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return TallBlockHelper.placementState(super.getStateForPlacement(context), context);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        TallBlockHelper.placeUpperHalf(level, pos, state);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level,
                                     BlockPos pos, BlockPos neighborPos) {
        BlockState gone = TallBlockHelper.checkOtherHalf(this, state, direction, neighborState);
        return gone != null ? gone : super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        TallBlockHelper.preventCreativeDrop(this, level, pos, state, player);
        return super.playerWillDestroy(level, pos, state, player);
    }

    /** Clicking the frame above sits you on the seat below. */
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (TallBlockHelper.isUpper(state)) {
            BlockState lower = level.getBlockState(pos.below());
            return lower.is(this) ? super.useWithoutItem(lower, level, pos.below(), player, hit) : InteractionResult.PASS;
        }
        return super.useWithoutItem(state, level, pos, player, hit);
    }

    /** The rider follows the seat along its arc. */
    @Override
    public Vec3 riderOffset(Level level, BlockPos pos, BlockState state) {
        if (!(level.getBlockEntity(pos) instanceof PlaygroundBlockEntity swing)) {
            return Vec3.ZERO;
        }
        return offset(state.getValue(FACING), swing.angle());
    }

    /** Where the seat is at {@code angle}, compared with where it hangs at rest. */
    public static Vec3 offset(Direction facing, float angle) {
        double forward = ROPE * Mth.sin(angle);
        return new Vec3(facing.getStepX() * forward, ROPE * (1 - Mth.cos(angle)), facing.getStepZ() * forward);
    }

    /** Builds up while someone sits, and dies down when they get off. */
    @Override
    public void move(Level level, BlockPos pos, BlockState state, PlaygroundBlockEntity swing) {
        boolean seated = SeatEntity.occupant(level, pos) != null;
        swing.amplitude = seated ? Math.min(MAX_ANGLE, swing.amplitude + MAX_ANGLE / 60) : Math.max(0, swing.amplitude - MAX_ANGLE / 40);
        swing.angle = swing.amplitude * Mth.sin((float) (level.getGameTime() % PERIOD) / PERIOD * Mth.TWO_PI);
    }

    @Override
    @Nullable
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return TallBlockHelper.isUpper(state) ? null : new PlaygroundBlockEntity(pos, state);
    }

    @Override
    @Nullable
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return type == PlaygroundFurniture.PLAYGROUND_BLOCK_ENTITY.get()
                ? (lvl, pos, st, entity) -> PlaygroundBlockEntity.tick(lvl, pos, st, (PlaygroundBlockEntity) entity) : null;
    }
}
