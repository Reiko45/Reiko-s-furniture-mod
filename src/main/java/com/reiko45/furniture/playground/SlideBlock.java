package com.reiko45.furniture.playground;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.placement.MultiBlockPiece;
import com.reiko45.furniture.core.placement.PieceLayout;
import com.reiko45.furniture.core.registry.ModSounds;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * A slide: a ladder at the back and a chute in front that runs down towards whoever placed it. Walk into
 * the ladder to climb it, step onto the chute and you slide down (sneak to stay put).
 */
public class SlideBlock extends FurnitureBlock implements MultiBlockPiece {
    public enum Part implements StringRepresentable {
        BACK, FRONT;

        @Override
        public String getSerializedName() {
            return name().toLowerCase(java.util.Locale.ROOT);
        }
    }

    public static final EnumProperty<Part> PART = EnumProperty.create("part", Part.class);
    /** How hard the chute pushes each tick, and the speed it pushes you up to. */
    public static final double PUSH = 0.08;
    public static final double MAX_SPEED = 0.5;
    /** The ladder: only its rails are solid, so you climb inside it. */
    private static final Map<Direction, VoxelShape> BACK = ShapeUtil.horizontal(ShapeUtil.boxes(
            ShapeUtil.box(0, 0, 0, 2, 16, 16), ShapeUtil.box(14, 0, 0, 16, 16, 16)));
    /** The chute steps down from the ladder towards the front. */
    private static final Map<Direction, VoxelShape> FRONT = ShapeUtil.horizontal(ShapeUtil.boxes(
            ShapeUtil.box(0, 0, 0, 16, 4, 16), ShapeUtil.box(0, 4, 4, 16, 8, 16), ShapeUtil.box(0, 8, 8, 16, 12, 16),
            ShapeUtil.box(0, 12, 12, 16, 16, 16)));

    public SlideBlock(Properties properties) {
        super(properties, ShapeUtil.boxes(ShapeUtil.box(0, 0, 0, 16, 16, 16)));
        registerDefaultState(defaultBlockState().setValue(PART, Part.BACK));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(PART);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return (state.getValue(PART) == Part.BACK ? BACK : FRONT).get(state.getValue(FACING));
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return state != null && TwoParts.fits(context, state.getValue(FACING)) ? state.setValue(PART, Part.BACK) : null;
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
        return List.of(new PieceLayout.Part(main.relative(state.getValue(FACING)), state.setValue(PART, Part.FRONT).setValue(WATERLOGGED, false)));
    }

    @Override
    public boolean isMainPart(BlockState state) {
        return state.getValue(PART) == Part.BACK;
    }

    /** The ladder and the chute need each other. */
    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor, LevelAccessor level,
                                     BlockPos pos, BlockPos neighborPos) {
        BlockState updated = super.updateShape(state, direction, neighbor, level, pos, neighborPos);
        Direction facing = state.getValue(FACING);
        boolean back = state.getValue(PART) == Part.BACK;
        if (direction == (back ? facing : facing.getOpposite())
                && !(neighbor.is(this) && neighbor.getValue(PART) != state.getValue(PART) && neighbor.getValue(FACING) == facing)) {
            return TwoParts.gone(state);
        }
        return updated;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (state.getValue(PART) == Part.FRONT) {
            TwoParts.breakMainQuietly(level, pos.relative(state.getValue(FACING).getOpposite()), this, player);
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public boolean isLadder(BlockState state, LevelReader level, BlockPos pos, LivingEntity entity) {
        return state.getValue(PART) == Part.BACK;
    }

    /** The chute carries you down and off the front. */
    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
        if (state.getValue(PART) == Part.FRONT && !entity.isSteppingCarefully()) {
            Direction down = state.getValue(FACING);
            Vec3 motion = entity.getDeltaMovement();
            double along = motion.x * down.getStepX() + motion.z * down.getStepZ();
            if (along < MAX_SPEED) {
                double push = Math.min(PUSH, MAX_SPEED - along);
                entity.setDeltaMovement(motion.add(down.getStepX() * push, 0, down.getStepZ() * push));
            }
            if (!level.isClientSide && entity instanceof Player player && along > 0.2) {
                FurnitureActionTrigger.award(player, FurnitureActionTrigger.WEEE);
                if (player.tickCount % 15 == 0) {
                    level.playSound(null, pos, ModSounds.SLIDE.get(), SoundSource.BLOCKS, 0.6F, 1.0F);
                }
            }
        }
        super.stepOn(level, pos, state, entity);
    }
}
