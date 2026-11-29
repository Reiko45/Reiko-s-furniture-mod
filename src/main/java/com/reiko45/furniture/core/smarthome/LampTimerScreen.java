package com.reiko45.furniture.core.smarthome;

import com.reiko45.furniture.core.network.ModNetwork;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;

/** The lamp timer's screen: the hour the lights go on and the hour they go off. */
public class LampTimerScreen extends Screen {
    private final BlockPos pos;
    private int on;
    private int off;

    LampTimerScreen(BlockPos pos, int on, int off) {
        super(Component.translatable("block.reikos_furniture.lamp_timer"));
        this.pos = pos;
        this.on = on;
        this.off = off;
    }

    private int top() {
        return height / 2 - 60;
    }

    @Override
    protected void init() {
        int y = top() + 20;
        int x = width / 2 + 40;
        addRenderableWidget(Button.builder(Component.literal("-"), button -> change(-1, 0)).bounds(x, y, 20, 20).build());
        addRenderableWidget(Button.builder(Component.literal("+"), button -> change(1, 0)).bounds(x + 22, y, 20, 20).build());
        addRenderableWidget(Button.builder(Component.literal("-"), button -> change(0, -1)).bounds(x, y + 26, 20, 20).build());
        addRenderableWidget(Button.builder(Component.literal("+"), button -> change(0, 1)).bounds(x + 22, y + 26, 20, 20).build());
        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> onClose()).bounds(width / 2 - 50, y + 90, 100, 20).build());
    }

    private void change(int onStep, int offStep) {
        on = Math.floorMod(on + onStep, 24);
        off = Math.floorMod(off + offStep, 24);
        PacketDistributor.sendToServer(new ModNetwork.SetTimer(pos, on, off));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        int y = top();
        graphics.drawCenteredString(font, title, width / 2, y, 0xFFFFFF);
        int labelX = width / 2 - 110;
        graphics.drawString(font, Component.translatable("smarthome.reikos_furniture.on_at", LampTimerBlockEntity.time(on)), labelX, y + 26, 0xFFFFFF);
        graphics.drawString(font, Component.translatable("smarthome.reikos_furniture.off_at", LampTimerBlockEntity.time(off)), labelX, y + 52, 0xFFFFFF);
        graphics.drawWordWrap(font, Component.translatable("smarthome.reikos_furniture.timer_hint"), labelX, y + 76, 220, 0xA0A0A0);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
