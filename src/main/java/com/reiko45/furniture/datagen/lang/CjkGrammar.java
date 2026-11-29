package com.reiko45.furniture.datagen.lang;

import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.Style;
import java.util.Map;
import net.minecraft.world.item.DyeColor;
import org.jetbrains.annotations.Nullable;

/**
 * Japanese and Chinese names: no gender and no spaces; the style, color and wood come before the noun,
 * each with its own particle where the language needs one: "素朴なオークのベッド", "乡村风橡木床".
 */
abstract class CjkGrammar extends Grammar {
    /** Wood words in vanilla wood order, as in Minecraft's door names without "door". */
    protected abstract String[] woods();

    /** Color words in dye color order, as in Minecraft's wool names. */
    protected abstract String[] colors();

    protected abstract Map<Style, String> styles();

    @Override
    public String name(Noun noun, @Nullable FurnitureWood wood, @Nullable DyeColor color, @Nullable Style style) {
        StringBuilder name = new StringBuilder();
        if (style != null) {
            name.append(styles().get(style));
        }
        if (color != null) {
            name.append(colors()[color.ordinal()]);
        }
        if (wood != null) {
            name.append(woods()[index(wood)]);
        }
        return name.append(noun.text()).toString();
    }
}
