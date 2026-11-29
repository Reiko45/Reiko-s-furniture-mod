package com.reiko45.furniture.core.smarthome;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * A wall motion sensor (see {@link MotionSensorBlockEntity}). Right-click to change its range, from
 * 2 to 8 blocks. It powers redstone like a lever while it sees someone.
 */
public class MotionSensorBlock extends LinkedDevicesBlock {
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final int MIN_RANGE = 2;
    public static final int MAX_RANGE = 8;
    public static final IntegerProperty RANGE = IntegerProperty.create("range", MIN_RANGE, MAX_RANGE);

    public MotionSensorBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape);
        registerDefaultState(defaultBlockState().setValue(POWERED, false).setValue(RANGE, 4));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(POWERED, RANGE);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide) {
            int range = state.getValue(RANGE) >= MAX_RANGE ? MIN_RANGE : state.getValue(RANGE) + 1;
            level.setBlock(pos, state.setValue(RANGE, range), Block.UPDATE_ALL);
            level.playSound(null, pos, SoundEvents.STONE_BUTTON_CLICK_ON, SoundSource.BLOCKS, 0.4F, 1.6F);
            player.displayClientMessage(Component.translatable("message.reikos_furniture.sensor_range", range), true);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    /** The block the sensor is fixed to. */
    private static BlockPos attachedTo(BlockState state, BlockPos pos) {
        return pos.relative(state.getValue(FACING).getOpposite());
    }

    static void setPowered(Level level, BlockPos pos, BlockState state, boolean powered) {
        BlockState now = state.setValue(POWERED, powered);
        level.setBlock(pos, now, Block.UPDATE_ALL);
        level.updateNeighborsAt(pos, now.getBlock());
        level.updateNeighborsAt(attachedTo(now, pos), now.getBlock());
    }

    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return state.getValue(POWERED) ? 15 : 0;
    }

    /** Like a lever, it powers the block it is fixed to. */
    @Override
    protected int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return state.getValue(POWERED) && direction == state.getValue(FACING) ? 15 : 0;
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        super.onRemove(state, level, pos, newState, movedByPiston);
        if (!movedByPiston && !state.is(newState.getBlock()) && state.getValue(POWERED)) {
            level.updateNeighborsAt(pos, this);
            level.updateNeighborsAt(attachedTo(state, pos), this);
        }
    }

    @Override
    @Nullable
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MotionSensorBlockEntity(pos, state);
    }

    @Override
    @Nullable
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide || type != SmartHome.MOTION_SENSOR_BLOCK_ENTITY.get()) {
            return null;
        }
        return (lvl, pos, st, sensor) -> MotionSensorBlockEntity.serverTick(lvl, pos, st, (MotionSensorBlockEntity) sensor);
    }
}
