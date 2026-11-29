package com.reiko45.furniture.core.text;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/** Client only: opens the text editor. Kept apart so the server never loads screen classes. */
final class TextClient {
    private TextClient() {
    }

    static void openEditor(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof TextFurniture furniture)) {
            return;
        }
        List<String> current;
        if (state.getBlock() instanceof NeonSignBlock) {
            current = NeonSignBlock.text(level, NeonSignBlock.row(level, NeonSignBlock.owner(level, pos), NeonSignBlock.MAX_ROW));
        } else {
            current = level.getBlockEntity(pos) instanceof TextBlockEntity text ? text.lines() : List.of();
        }
        Minecraft.getInstance().setScreen(new TextEditScreen(pos, state.getBlock().getName(), current, furniture.textLines(),
                furniture.maxLength()));
    }

    /** Opens the editor after placing, for the player who placed the piece. */
    static void openEditorFor(Level level, BlockPos pos, Entity placer) {
        if (placer == Minecraft.getInstance().player) {
            openEditor(level, pos);
        }
    }
}
