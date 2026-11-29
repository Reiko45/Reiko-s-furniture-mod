package com.reiko45.furniture.core.smarthome;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;

/** Client only: opens the smart home screens. Kept apart so the server never loads screen classes. */
final class SmartHomeClient {
    private SmartHomeClient() {
    }

    static void openControlPanel(BlockPos pos) {
        Minecraft.getInstance().setScreen(new ControlPanelScreen(pos));
    }

    static void openLampTimer(BlockPos pos, int on, int off) {
        Minecraft.getInstance().setScreen(new LampTimerScreen(pos, on, off));
    }
}
