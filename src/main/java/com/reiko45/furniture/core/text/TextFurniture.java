package com.reiko45.furniture.core.text;

/** A piece of furniture with text the player writes on it (see {@link TextBlockEntity}). */
public interface TextFurniture {
    /** How the text is drawn: glowing on a wall, on a plate, lying on a mat, or on both sides of a hanging sign. */
    enum Style { NEON, PLATE, MAT, HANGING }

    int textLines();

    int maxLength();

    Style textStyle();
}
