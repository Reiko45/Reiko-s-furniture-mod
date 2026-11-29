package com.reiko45.furniture.core.smarthome;

import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * A wall panel that works the lights, screens and window coverings linked to it, all at once or in
 * scenes (Movie Night, Good Morning, Good Night, All Off). Right-click it to open its screen.
 */
public class ControlPanelBlock extends LinkedDevicesBlock {
    /** A scene that works at least this many devices counts for the Smart Home advancement. */
    public static final int SMART_HOME_DEVICES = 10;

    public ControlPanelBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.isClientSide) {
            SmartHomeClient.openControlPanel(pos);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    /** Server side: a player pressed a button on the panel's screen. */
    public static void press(ServerPlayer player, BlockPos pos, Devices.Action action) {
        Level level = player.level();
        if (!level.isLoaded(pos) || !player.canInteractWithBlock(pos, 4.0)
                || !(level.getBlockEntity(pos) instanceof ControlPanelBlockEntity panel)) {
            return;
        }
        if (panel.devices().isEmpty()) {
            player.displayClientMessage(Component.translatable("message.reikos_furniture.panel_empty"), true);
            return;
        }
        int worked = Devices.apply(level, panel.devices(), action);
        level.playSound(null, pos, SoundEvents.STONE_BUTTON_CLICK_ON, SoundSource.BLOCKS, 0.5F, 1.4F);
        if (action.isScene() && worked >= SMART_HOME_DEVICES) {
            FurnitureActionTrigger.award(player, FurnitureActionTrigger.SMART_HOME);
        }
    }

    @Override
    @Nullable
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ControlPanelBlockEntity(pos, state);
    }
}
