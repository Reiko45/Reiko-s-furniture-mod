package com.reiko45.furniture.gym;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * A basketball hoop on a backboard. Hang it on a wall; a snowball (or any other projectile) that drops
 * through the net scores with a swish and a one-second redstone signal. Shots against the backboard don't.
 */
public class BasketballHoopBlock extends FurnitureBlock {
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    /** The net hangs below the rim, which is this high (in blocks). */
    public static final double RIM = 9 / 16.0;
    /** Hits closer to the wall than this (in blocks from the block's centre) are on the backboard. */
    public static final double BOARD = 0.3;

    public BasketballHoopBlock(Properties properties) {
        super(properties, ShapeUtil.boxes(ShapeUtil.box(1, 6, 14, 15, 16, 16), ShapeUtil.box(5, 4, 8, 11, 9, 14)));
        registerDefaultState(defaultBlockState().setValue(POWERED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(POWERED);
    }

    /** Clicking the side of a block hangs the hoop on it. */
    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state != null && context.getClickedFace().getAxis().isHorizontal()) {
            state = state.setValue(FACING, context.getClickedFace());
        }
        return state;
    }

    /** Whether a hit at {@code location} went through the net rather than against the backboard. */
    public static boolean scores(BlockState state, BlockPos pos, Vec3 location) {
        Vec3 fromCentre = location.subtract(Vec3.atCenterOf(pos));
        Direction wall = state.getValue(FACING).getOpposite();
        double towardWall = fromCentre.x * wall.getStepX() + fromCentre.z * wall.getStepZ();
        return towardWall < BOARD && location.y - pos.getY() <= RIM + 0.01;
    }

    @Override
    protected void onProjectileHit(Level level, BlockState state, BlockHitResult hit, Projectile projectile) {
        if (!level.isClientSide && scores(state, hit.getBlockPos(), hit.getLocation())) {
            score(level, hit.getBlockPos(), state);
        }
    }

    public void score(Level level, BlockPos pos, BlockState state) {
        level.setBlock(pos, state.setValue(POWERED, true), Block.UPDATE_ALL);
        level.scheduleTick(pos, this, 20);
        level.playSound(null, pos, ModSounds.BASKET_SWISH.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.getX() + 0.5, pos.getY() + 0.4, pos.getZ() + 0.5, 6, 0.2, 0.1, 0.2, 0);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(POWERED)) {
            level.setBlock(pos, state.setValue(POWERED, false), Block.UPDATE_ALL);
        }
    }

    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return state.getValue(POWERED) ? 15 : 0;
    }
}
