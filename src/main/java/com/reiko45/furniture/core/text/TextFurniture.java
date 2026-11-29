package com.reiko45.furniture.core.text;

/** A piece of furniture with text the player writes on it (see {@link TextBlockEntity}). */
public interface TextFurniture {
    /**
     * How the text is drawn: glowing on a wall, on a plate, lying on a mat, on both sides of a hanging sign,
     * or in chalk (or marker) along a row of school boards.
     */
    enum Style { NEON, PLATE, MAT, HANGING, CHALK }

    int textLines();

    int maxLength();

    Style textStyle();

    /** The color of the text, for styles that take it from the piece (chalk). */
    default int textColor() {
        return 0xF0F0E8;
    }
}
