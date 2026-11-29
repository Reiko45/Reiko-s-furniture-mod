package com.reiko45.furniture.playground;

import com.reiko45.furniture.core.block.SeatBlock;
import com.reiko45.furniture.core.entity.SeatEntity;
import com.reiko45.furniture.core.placement.MultiBlockPiece;
import com.reiko45.furniture.core.placement.PieceLayout;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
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
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * A seesaw two blocks long, one seat at each end. With one rider it tips down on their side; with two it
 * rocks up and down. The two halves face each other across the pivot; the main half (placed first) has the
 * stand and keeps the angle. The planks are drawn by {@link PlaygroundRenderer} ({@code plank=true} is
 * only their model).
 */
public class SeesawBlock extends SeatBlock implements EntityBlock, MultiBlockPiece, PlaygroundBlockEntity.Moving {
    public static final BooleanProperty MAIN = BooleanProperty.create("main");
    public static final BooleanProperty PLANK = BooleanProperty.create("plank");
    /** Height of the pivot, at the front edge of each half. */
    public static final float PIVOT = 6F / 16;
    /** From the pivot to the rider. */
    public static final float ARM = 0.75F;
    public static final float MAX_ANGLE = 0.35F;
    public static final int PERIOD = 40;
    private static final float STEP = 0.06F;

    public SeesawBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape, 8, false);
        registerDefaultState(defaultBlockState().setValue(MAIN, true).setValue(PLANK, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(MAIN, PLANK);
    }

    /** The other half: in front of this one, facing back at it. */
    public static BlockPos otherHalf(BlockPos pos, BlockState state) {
        return pos.relative(state.getValue(FACING));
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return state != null && TwoParts.fits(context, state.getValue(FACING)) ? state.setValue(MAIN, true) : null;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide) {
            for (PieceLayout.Part part : extraParts(pos, state)) {
                TwoParts.place(level, part.pos(), part.state());
            }
        }
    }

    @Override
    public List<PieceLayout.Part> extraParts(BlockPos main, BlockState state) {
        return List.of(new PieceLayout.Part(otherHalf(main, state),
                state.setValue(MAIN, false).setValue(FACING, state.getValue(FACING).getOpposite()).setValue(WATERLOGGED, false)));
    }

    @Override
    public boolean isMainPart(BlockState state) {
        return state.getValue(MAIN);
    }

    /** Each half needs the other one, in front of it facing back. */
    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor, LevelAccessor level,
                                     BlockPos pos, BlockPos neighborPos) {
        BlockState updated = super.updateShape(state, direction, neighbor, level, pos, neighborPos);
        if (direction == state.getValue(FACING) && !(neighbor.is(this) && neighbor.getValue(MAIN) != state.getValue(MAIN)
                && neighbor.getValue(FACING) == direction.getOpposite())) {
            return TwoParts.gone(state);
        }
        return updated;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!state.getValue(MAIN)) {
            TwoParts.breakMainQuietly(level, otherHalf(pos, state), this, player);
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    /** The main half of the seesaw a half belongs to. */
    public static BlockPos mainHalf(BlockPos pos, BlockState state) {
        return state.getValue(MAIN) ? pos : otherHalf(pos, state);
    }

    /** The rider sits at the seat end and goes up and down with it. */
    @Override
    public Vec3 riderOffset(Level level, BlockPos pos, BlockState state) {
        BlockPos main = mainHalf(pos, state);
        if (!(level.getBlockEntity(main) instanceof PlaygroundBlockEntity seesaw)) {
            return Vec3.ZERO;
        }
        float angle = state.getValue(MAIN) ? seesaw.angle() : -seesaw.angle();
        Direction back = state.getValue(FACING).getOpposite();
        return new Vec3(back.getStepX() * 0.25, -ARM * Mth.sin(angle), back.getStepZ() * 0.25);
    }

    /** Where the seesaw is heading: rocking with two riders, down on the side of one, resting on the main side when empty. */
    public static float target(boolean mainRider, boolean otherRider, long gameTime) {
        if (mainRider && otherRider) {
            return MAX_ANGLE * Mth.sin((float) (gameTime % PERIOD) / PERIOD * Mth.TWO_PI);
        }
        return otherRider ? -MAX_ANGLE : MAX_ANGLE;
    }

    @Override
    public void move(Level level, BlockPos pos, BlockState state, PlaygroundBlockEntity seesaw) {
        boolean mainRider = SeatEntity.occupant(level, pos) != null;
        boolean otherRider = SeatEntity.occupant(level, otherHalf(pos, state)) != null;
        float target = target(mainRider, otherRider, level.getGameTime());
        seesaw.angle += Mth.clamp(target - seesaw.angle, -STEP, STEP);
    }

    @Override
    @Nullable
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return state.getValue(MAIN) ? new PlaygroundBlockEntity(pos, state) : null;
    }

    @Override
    @Nullable
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return type == PlaygroundFurniture.PLAYGROUND_BLOCK_ENTITY.get()
                ? (lvl, pos, st, entity) -> PlaygroundBlockEntity.tick(lvl, pos, st, (PlaygroundBlockEntity) entity) : null;
    }
}
