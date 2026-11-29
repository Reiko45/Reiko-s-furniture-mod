package com.reiko45.furniture.core.smarthome;

import com.reiko45.furniture.core.network.ModNetwork;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;

/** The control panel's screen: buttons for each kind of device, and the scenes. */
public class ControlPanelScreen extends Screen {
    private static final int ROW = 26;
    private final BlockPos pos;

    ControlPanelScreen(BlockPos pos) {
        super(Component.translatable("block.reikos_furniture.control_panel"));
        this.pos = pos;
    }

    private int top() {
        return height / 2 - 82;
    }

    @Override
    protected void init() {
        int y = top() + 22;
        row(y, Devices.Action.LIGHTS_ON, "on", Devices.Action.LIGHTS_OFF, "off");
        row(y + ROW, Devices.Action.SCREENS_ON, "on", Devices.Action.SCREENS_OFF, "off");
        row(y + 2 * ROW, Devices.Action.OPEN, "open", Devices.Action.CLOSE, "close");
        int sceneY = y + 3 * ROW + 22;
        int left = width / 2 - 104;
        scene(left, sceneY, Devices.Action.MOVIE_NIGHT, "movie_night");
        scene(left + 106, sceneY, Devices.Action.GOOD_MORNING, "good_morning");
        scene(left, sceneY + 24, Devices.Action.GOOD_NIGHT, "good_night");
        scene(left + 106, sceneY + 24, Devices.Action.ALL_OFF, "all_off");
    }

    private static Component text(String key) {
        return Component.translatable("smarthome.reikos_furniture." + key);
    }

    private void row(int y, Devices.Action first, String firstLabel, Devices.Action second, String secondLabel) {
        addRenderableWidget(Button.builder(text(firstLabel), button -> send(first)).bounds(width / 2 + 2, y, 50, 20).build());
        addRenderableWidget(Button.builder(text(secondLabel), button -> send(second)).bounds(width / 2 + 54, y, 50, 20).build());
    }

    private void scene(int x, int y, Devices.Action action, String label) {
        addRenderableWidget(Button.builder(text(label), button -> send(action)).bounds(x, y, 102, 20).build());
    }

    private void send(Devices.Action action) {
        PacketDistributor.sendToServer(new ModNetwork.SmartHomeAction(pos, action));
    }

    /** How many linked devices of a kind there are (light switches count with the lights). */
    private int count(Devices.Kind... kinds) {
        Level level = minecraft == null ? null : minecraft.level;
        if (level == null || !(level.getBlockEntity(pos) instanceof ControlPanelBlockEntity panel)) {
            return 0;
        }
        int count = 0;
        for (BlockPos device : panel.devices()) {
            Devices.Kind kind = level.isLoaded(device) ? Devices.kind(level.getBlockState(device)) : null;
            for (Devices.Kind wanted : kinds) {
                if (kind == wanted) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        int y = top();
        graphics.drawCenteredString(font, title, width / 2, y, 0xFFFFFF);
        int labelX = width / 2 - 104;
        graphics.drawString(font, Component.translatable("smarthome.reikos_furniture.lights", count(Devices.Kind.LIGHT,
                Devices.Kind.SWITCH)), labelX, y + 28, 0xFFFFFF);
        graphics.drawString(font, Component.translatable("smarthome.reikos_furniture.screens", count(Devices.Kind.SCREEN)), labelX,
                y + 28 + ROW, 0xFFFFFF);
        graphics.drawString(font, Component.translatable("smarthome.reikos_furniture.coverings", count(Devices.Kind.COVERING)), labelX,
                y + 28 + 2 * ROW, 0xFFFFFF);
        graphics.drawCenteredString(font, text("scenes"), width / 2, y + 22 + 3 * ROW + 8, 0xFFE08A);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
