package com.reiko45.furniture.datagen.lang;

import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.Style;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.world.item.DyeColor;
import org.jetbrains.annotations.Nullable;

/**
 * Polish and Russian names: style, color and wood adjectives come before the noun and agree with it
 * (masculine, feminine, neuter or plural): "Dębowa szafka nocna", "Деревенская дубовая кровать". A wood
 * said with a preposition ("z ciemnego dębu", "из тёмного дуба") follows the noun instead. Only the first
 * word is capitalized, as in Minecraft's own names.
 */
abstract class SlavicGrammar extends Grammar {
    /** Each vanilla wood in four forms: masculine, feminine, neuter, plural. */
    protected abstract String[][] woods();

    /** Each dye color in the four forms. */
    protected abstract String[][] colors();

    /** Each style in the four forms. */
    protected abstract Map<Style, String[]> styles();

    /** The prepositions that make a wood phrase follow the noun ("z ", "из "). */
    protected abstract List<String> prepositions();

    @Override
    public String oakWord() {
        return woods()[0][0];
    }

    @Override
    public List<String> oakForms() {
        return List.of(woods()[0]).stream().distinct().toList();
    }

    /** The oak adjective can't simply be swapped for a wood's name, so modded pieces are named "Szafka nocna (Fir)". */
    @Override
    public String moddedPattern() {
        return "{piece} ({wood})";
    }

    @Override
    public String name(Noun noun, @Nullable FurnitureWood wood, @Nullable DyeColor color, @Nullable Style style) {
        int form = noun.plural() ? 3 : noun.gender().ordinal(); // M, F, N, plural
        List<String> words = new ArrayList<>();
        String after = null;
        if (style != null) {
            words.add(styles().get(style)[form]);
        }
        if (color != null) {
            words.add(colors()[color.ordinal()][form]);
        }
        if (wood != null) {
            String word = woods()[index(wood)][form];
            if (prepositions().stream().anyMatch(word::startsWith)) {
                after = word;
            } else {
                words.add(word);
            }
        }
        words.add(words.isEmpty() ? noun.text() : lowerFirst(noun.text()));
        if (after != null) {
            words.add(after);
        }
        String name = String.join(" ", words);
        return name.substring(0, 1).toUpperCase(Locale.ROOT) + name.substring(1);
    }
}
