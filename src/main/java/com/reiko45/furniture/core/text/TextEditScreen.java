package com.reiko45.furniture.core.text;

import com.reiko45.furniture.core.network.ModNetwork;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

/** Writing on a neon sign, doormat, house number plate or shop sign: one box per line. */
public class TextEditScreen extends Screen {
    private final BlockPos pos;
    private final int lines;
    private final int maxLength;
    private final List<String> values = new ArrayList<>();
    private final List<EditBox> boxes = new ArrayList<>();
    private boolean sent;

    TextEditScreen(BlockPos pos, Component title, List<String> current, int lines, int maxLength) {
        super(title);
        this.pos = pos;
        this.lines = lines;
        this.maxLength = maxLength;
        for (int i = 0; i < lines; i++) {
            values.add(i < current.size() ? current.get(i) : "");
        }
    }

    @Override
    protected void init() {
        boxes.clear();
        int top = height / 2 - 12 * lines;
        for (int i = 0; i < lines; i++) {
            EditBox box = new EditBox(font, width / 2 - 110, top + i * 24, 220, 20, Component.empty());
            box.setMaxLength(maxLength);
            box.setValue(values.get(i));
            int line = i;
            box.setResponder(value -> values.set(line, value));
            addRenderableWidget(box);
            boxes.add(box);
        }
        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> onClose())
                .bounds(width / 2 - 50, top + lines * 24 + 8, 100, 20).build());
        setInitialFocus(boxes.get(0));
    }

    @Override
    public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
            int focused = boxes.indexOf(getFocused());
            if (focused >= 0 && focused < boxes.size() - 1) {
                setFocused(boxes.get(focused + 1));
            } else {
                onClose();
            }
            return true;
        }
        return super.keyPressed(key, scanCode, modifiers);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, height / 2 - 12 * lines - 18, 0xFFFFFF);
    }

    private void send() {
        if (!sent) {
            sent = true;
            PacketDistributor.sendToServer(new ModNetwork.EditText(pos, List.copyOf(values)));
        }
    }

    @Override
    public void removed() {
        send();
        super.removed();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
