package com.reiko45.furniture.spa;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.block.SeatBlock;
import com.reiko45.furniture.core.entity.SeatEntity;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * A hot tub. Tubs next to each other join into one big tub. Fill it with a water bucket (the whole tub
 * fills) and empty it with a bucket. Sneak and right-click, or power it with redstone, to switch the
 * bubbles on; sit in it with a right-click. While it bubbles, whoever sits in it gets Regeneration.
 */
public class HotTubBlock extends SeatBlock {
    public static final BooleanProperty FILLED = BooleanProperty.create("filled");
    public static final BooleanProperty BUBBLING = BooleanProperty.create("bubbling");
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final Map<Direction, BooleanProperty> SIDES = PipeBlock.PROPERTY_BY_DIRECTION;
    /** How often sitters are soothed while it bubbles. */
    public static final int SOOTHE_TICKS = 40;
    private static final int MAX_TUB = 64;
    private static final VoxelShape SHAPE = ShapeUtil.boxes(ShapeUtil.box(0, 0, 0, 16, 12, 16));

    public HotTubBlock(Properties properties) {
        super(properties, SHAPE, 4);
        BlockState state = defaultBlockState().setValue(FILLED, false).setValue(BUBBLING, false).setValue(POWERED, false);
        for (Direction side : Direction.Plane.HORIZONTAL) {
            state = state.setValue(SIDES.get(side), false);
        }
        registerDefaultState(state);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FILLED, BUBBLING, POWERED);
        for (Direction side : Direction.Plane.HORIZONTAL) {
            builder.add(SIDES.get(side));
        }
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state == null) {
            return null;
        }
        for (Direction side : Direction.Plane.HORIZONTAL) {
            state = state.setValue(SIDES.get(side), context.getLevel().getBlockState(context.getClickedPos().relative(side)).is(this));
        }
        return state.setValue(POWERED, context.getLevel().hasNeighborSignal(context.getClickedPos()));
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor, LevelAccessor level, BlockPos pos,
                                     BlockPos neighborPos) {
        BlockState updated = super.updateShape(state, direction, neighbor, level, pos, neighborPos);
        return direction.getAxis().isHorizontal() ? updated.setValue(SIDES.get(direction), neighbor.is(this)) : updated;
    }

    /** Every block of the tub this block belongs to (joined tubs count as one). */
    public List<BlockPos> tub(Level level, BlockPos start) {
        List<BlockPos> tub = new ArrayList<>();
        Set<BlockPos> seen = new HashSet<>();
        Deque<BlockPos> todo = new ArrayDeque<>();
        todo.add(start);
        seen.add(start);
        while (!todo.isEmpty() && tub.size() < MAX_TUB) {
            BlockPos pos = todo.poll();
            tub.add(pos);
            for (Direction side : Direction.Plane.HORIZONTAL) {
                BlockPos next = pos.relative(side);
                if (seen.add(next) && level.getBlockState(next).is(this)) {
                    todo.add(next);
                }
            }
        }
        return tub;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                              InteractionHand hand, BlockHitResult hit) {
        boolean filled = state.getValue(FILLED);
        if (stack.is(Items.WATER_BUCKET) && !filled || stack.is(Items.BUCKET) && filled) {
            if (!level.isClientSide) {
                for (BlockPos part : tub(level, pos)) {
                    BlockState partState = level.getBlockState(part);
                    level.setBlock(part, partState.setValue(FILLED, !filled).setValue(BUBBLING, false), Block.UPDATE_ALL);
                }
                level.playSound(null, pos, filled ? SoundEvents.BUCKET_FILL : SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
                player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, new ItemStack(filled ? Items.WATER_BUCKET : Items.BUCKET)));
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }

    /** Sneak and right-click to switch the bubbles; otherwise sit down. */
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (player.isSecondaryUseActive()) {
            if (!state.getValue(FILLED)) {
                player.displayClientMessage(Component.translatable("message.reikos_furniture.hot_tub_empty"), true);
            } else if (!level.isClientSide) {
                setBubbling(level, pos, !state.getValue(BUBBLING));
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        return super.useWithoutItem(state, level, pos, player, hit);
    }

    /** Switches the bubbles of the whole tub (only a filled tub bubbles). */
    public void setBubbling(Level level, BlockPos pos, boolean bubbling) {
        for (BlockPos part : tub(level, pos)) {
            BlockState state = level.getBlockState(part);
            boolean on = bubbling && state.getValue(FILLED);
            if (state.getValue(BUBBLING) != on) {
                level.setBlock(part, state.setValue(BUBBLING, on), Block.UPDATE_ALL);
                if (on) {
                    level.scheduleTick(part, this, SOOTHE_TICKS);
                }
            }
        }
        level.playSound(null, pos, SoundEvents.BUBBLE_COLUMN_UPWARDS_AMBIENT, SoundSource.BLOCKS, 1.0F, 1.0F);
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean moving) {
        boolean powered = level.hasNeighborSignal(pos);
        if (powered != state.getValue(POWERED)) {
            level.setBlock(pos, state.setValue(POWERED, powered), Block.UPDATE_CLIENTS);
            setBubbling(level, pos, powered);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(BUBBLING)) {
            soothe(level, pos);
            level.scheduleTick(pos, this, SOOTHE_TICKS);
        }
    }

    /** Gives whoever sits here Regeneration for a while. */
    public static void soothe(Level level, BlockPos pos) {
        for (Player player : SeatEntity.sitters(level, pos)) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, SOOTHE_TICKS * 2 + 20, 0, true, true));
            FurnitureActionTrigger.award(player, FurnitureActionTrigger.SPA_DAY);
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(BUBBLING)) {
            for (int i = 0; i < 3; i++) {
                level.addParticle(random.nextBoolean() ? ParticleTypes.BUBBLE_POP : ParticleTypes.SPLASH,
                        pos.getX() + 0.15 + random.nextDouble() * 0.7, pos.getY() + 0.7, pos.getZ() + 0.15 + random.nextDouble() * 0.7,
                        0, 0.05, 0);
            }
        }
    }

    /** Villagers don't sit here. */
    @Override
    public boolean villagersSit() {
        return false;
    }
}
