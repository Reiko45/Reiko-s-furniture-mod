package com.reiko45.furniture.core.smarthome;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/** A wall timer that works its lamps and coverings by the time of day. Right-click to set the hours. */
public class LampTimerBlock extends LinkedDevicesBlock {
    /** Whether it is between the on and off hours (its light shows green). */
    public static final BooleanProperty ACTIVE = BooleanProperty.create("active");

    public LampTimerBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape);
        registerDefaultState(defaultBlockState().setValue(ACTIVE, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(ACTIVE);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.isClientSide && level.getBlockEntity(pos) instanceof LampTimerBlockEntity timer) {
            SmartHomeClient.openLampTimer(pos, timer.onHour(), timer.offHour());
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    /** Server side: a player set new hours on the timer's screen. */
    public static void setHours(ServerPlayer player, BlockPos pos, int on, int off) {
        Level level = player.level();
        if (level.isLoaded(pos) && player.canInteractWithBlock(pos, 4.0) && level.getBlockEntity(pos) instanceof LampTimerBlockEntity timer) {
            timer.setHours(on, off);
        }
    }

    @Override
    @Nullable
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new LampTimerBlockEntity(pos, state);
    }

    @Override
    @Nullable
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide || type != SmartHome.LAMP_TIMER_BLOCK_ENTITY.get()) {
            return null;
        }
        return (lvl, pos, st, timer) -> LampTimerBlockEntity.serverTick(lvl, pos, st, (LampTimerBlockEntity) timer);
    }
}
