package com.reiko45.furniture.gametest;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.modded.WoodResources;
import com.reiko45.furniture.core.registry.ModBlocks;
import com.reiko45.furniture.core.registry.ModItems;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestAssertException;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class LanguageGameTests {
    static final List<String> LANGUAGES = List.of("es_es", "fr_fr", "de_de", "pt_br", "it_it", "pl_pl", "ru_ru", "ja_jp", "zh_cn");

    /** A language file from the mod's own resources. */
    static JsonObject language(String code) {
        Path file = ModList.get().getModFileById(ReikosFurniture.MODID).getFile()
                .findResource("assets", ReikosFurniture.MODID, "lang", code + ".json");
        try {
            return JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();
        } catch (IOException e) {
            throw new GameTestAssertException("can't read " + code + ": " + e.getMessage());
        }
    }

    private static int placeholders(String text) {
        return text.split("%s", -1).length - 1;
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void everyLanguageHasEveryText(GameTestHelper helper) {
        JsonObject english = language("en_us");
        for (String code : LANGUAGES) {
            JsonObject other = language(code);
            for (String key : english.keySet()) {
                helper.assertTrue(other.has(key), code + " is missing " + key);
                helper.assertValueEqual(placeholders(other.get(key).getAsString()), placeholders(english.get(key).getAsString()),
                        code + " " + key + " placeholders");
            }
            helper.assertValueEqual(other.size(), english.size(), code + " has no extra keys");
        }
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void everyBlockAndItemHasAName(GameTestHelper helper) {
        JsonObject english = language("en_us");
        ModItems.ITEMS.getEntries().forEach(item -> helper.assertTrue(english.has(item.value().getDescriptionId()),
                item.getId() + " has an English name"));
        // The mod's own blocks; pieces in other mods' woods get their names from the oak ones at runtime.
        ModBlocks.BLOCKS.getEntries().forEach(block -> helper.assertTrue(english.has(block.value().getDescriptionId()),
                block.getId() + " has an English name"));
        helper.succeed();
    }

    /** Names follow each language's grammar: word order, gender and plural agreement, and wood phrases. */
    @GameTest(template = CoreGameTests.EMPTY)
    public static void namesFollowEachLanguagesGrammar(GameTestHelper helper) {
        String[][] expected = {
                {"it_it", "oak_nightstand", "Comodino di quercia"},
                {"it_it", "red_royal_armchair", "Poltrona regale rossa"},
                {"pl_pl", "oak_nightstand", "Dębowa szafka nocna"},
                {"pl_pl", "dark_oak_nightstand", "Szafka nocna z ciemnego dębu"},
                {"pl_pl", "oak_french_door", "Dębowe drzwi balkonowe"},
                {"pl_pl", "spruce_modern_dresser", "Nowoczesna świerkowa komoda"},
                {"ru_ru", "oak_nightstand", "Дубовая тумбочка"},
                {"ru_ru", "jungle_rustic_bed", "Деревенская кровать из тропического дерева"},
                {"ru_ru", "blue_curtains", "Синие шторы"},
                {"ru_ru", "red_royal_armchair", "Королевское красное кресло"},
                {"ja_jp", "oak_nightstand", "オークのナイトテーブル"},
                {"ja_jp", "jungle_rustic_bed", "素朴なジャングルのベッド"},
                {"zh_cn", "oak_nightstand", "橡木床头柜"},
                {"zh_cn", "spruce_modern_dresser", "现代风云杉木斗柜"}};
        for (String[] row : expected) {
            helper.assertValueEqual(language(row[0]).get("block.reikos_furniture." + row[1]).getAsString(), row[2], row[0] + " " + row[1]);
        }
        helper.succeed();
    }

    /** Pieces in other mods' woods are named from the oak ones: the wood's name goes in and no word for oak is left. */
    @GameTest(template = CoreGameTests.EMPTY)
    public static void moddedNamesEveryLanguage(GameTestHelper helper) {
        WoodResources.Swap fir = new WoodResources.Swap("somemod_fir", "Fir", "somemod:fir_planks", "somemod:fir_log",
                "somemod:fir_slab", "", "", "");
        List<String> codes = new java.util.ArrayList<>(LANGUAGES);
        codes.add("en_us");
        for (String code : codes) {
            JsonObject names = language(code);
            JsonObject modded = JsonParser.parseString(new String(WoodResources.lang(names.toString(), List.of(fir)),
                    StandardCharsets.UTF_8)).getAsJsonObject();
            helper.assertTrue(modded.size() > 60, code + " names the modded pieces: " + modded.size());
            List<String> oakForms = List.of(names.get("reikos_furniture.wood.oak_forms").getAsString().toLowerCase(Locale.ROOT).split("\\|"));
            for (String key : modded.keySet()) {
                String name = modded.get(key).getAsString();
                helper.assertTrue(name.contains("Fir"), code + " " + key + " has the wood's name: " + name);
                for (String form : oakForms) {
                    helper.assertFalse(name.toLowerCase(Locale.ROOT).contains(form), code + " " + key + " has no oak left: " + name);
                }
            }
        }
        helper.succeed();
    }
}
