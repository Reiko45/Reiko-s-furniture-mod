package com.reiko45.furniture.core.text;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

/**
 * Opens the text editor for pieces outside this package (school boards). Call only on the client; the
 * screen classes stay in {@link TextClient}, so the server never loads them.
 */
public final class TextEditing {
    private TextEditing() {
    }

    public static void openEditor(Level level, BlockPos pos) {
        TextClient.openEditor(level, pos);
    }

    /** Opens the editor after placing, for the player who placed the piece. */
    public static void openEditorFor(Level level, BlockPos pos, Entity placer) {
        TextClient.openEditorFor(level, pos, placer);
    }
}
