package com.reiko45.furniture.datagen;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.ColorSet;
import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.config.FurnitureConfig;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.WoodSet;
import com.reiko45.furniture.core.registry.ModSounds;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredBlock;

/** English names. "oak_nightstand" becomes "Oak Nightstand", "light_gray_sofa" becomes "Light Gray Sofa". */
public class FurnitureLanguageProvider extends LanguageProvider {
    /** Words that should not just be capitalized. */
    private static final Map<String, String> SPECIAL_WORDS = Map.ofEntries(Map.entry("tv", "TV"), Map.entry("iv", "IV"),
            Map.entry("xray", "X-Ray"), Map.entry("teachers", "Teacher's"), Map.entry("doctors", "Doctor's"), Map.entry("ships", "Ship's"),
            Map.entry("captains", "Captain's"), Map.entry("in", "in"), Map.entry("a", "a"));

    /** Key holding the word for oak as it appears in names; modded woods swap it for their own name. */
    public static final String OAK_WORD_KEY = "reikos_furniture.wood.oak";
    /** Every form of the oak word, separated by |, and the pattern for modded wood names (see Grammar). */
    public static final String OAK_FORMS_KEY = "reikos_furniture.wood.oak_forms";
    public static final String MODDED_NAME_KEY = "reikos_furniture.wood.modded_name";

    public FurnitureLanguageProvider(PackOutput output) {
        super(output, ReikosFurniture.MODID, "en_us");
    }

    /** Every English key and text, in the order they are added (the other languages are checked against these). */
    public static Map<String, String> english(PackOutput output) {
        Map<String, String> english = new LinkedHashMap<>();
        new FurnitureLanguageProvider(output) {
            @Override
            public void add(String key, String value) {
                english.put(key, value);
            }
        }.addTranslations();
        return english;
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.reikos_furniture", "Reiko's Furniture");
        add(OAK_WORD_KEY, "Oak");
        add(OAK_FORMS_KEY, "Oak");
        add(MODDED_NAME_KEY, "");
        for (Room room : Room.values()) {
            add(room.translationKey(), room.displayName());
        }

        Set<Block> named = new HashSet<>();
        for (WoodSet<?> set : FurnitureRegistry.woodSets()) {
            if (!set.hasItem()) {
                continue; // helper blocks (the top bunk) are named by their room
            }
            for (FurnitureWood wood : FurnitureWood.values()) {
                Block block = set.get(wood).get();
                add(block, wood.displayName() + " " + words(set.piece()));
                named.add(block);
            }
        }
        for (ColorSet<?> set : FurnitureRegistry.colorSets()) {
            for (DyeColor color : DyeColor.values()) {
                Block block = set.get(color).get();
                add(block, FurnitureRegistry.titleCase(color.getName()) + " " + words(set.piece()));
                named.add(block);
            }
        }
        for (DeferredBlock<?> holder : FurnitureRegistry.rooms().keySet()) {
            Block block = holder.get();
            if (!named.contains(block)) {
                add(block, words(BuiltInRegistries.BLOCK.getKey(block).getPath()));
            }
        }

        ModSounds.SUBTITLES.forEach((name, text) -> add("subtitles.reikos_furniture." + name, text));
        add("container.reikos_furniture.furniture_workbench", "Furniture Workbench");
        add("container.reikos_furniture.furniture_workbench.cost", "Needs %s planks");
        add("entity.minecraft.villager.reikos_furniture.furniture_maker", "Furniture Maker");
        FurnitureConfig.NAMES.forEach((name, text) -> add(FurnitureConfig.key(name), text));
        add("reikos_furniture.configuration.title", "Reiko's Furniture Settings");
        add("key.categories.reikos_furniture", "Reiko's Furniture");
        add("key.reikos_furniture.turn", "Turn Furniture");
        add("message.reikos_furniture.turned", "Furniture turned %s°");
        // Recipe viewer categories (JEI uses the first key, EMI the second).
        add("recipe_category.reikos_furniture.carpentry", "Furniture Workbench");
        add("recipe_category.reikos_furniture.appliance", "Kitchen Appliances");
        add("emi.category.reikos_furniture.carpentry", "Furniture Workbench");
        add("emi.category.reikos_furniture.appliance", "Kitchen Appliances");
        add("recipe.reikos_furniture.appliance_time", "Takes %s s");
        add("entity.minecraft.villager.furniture_maker", "Furniture Maker");

        DataGenerators.ROOMS.forEach(room -> room.translations(this::add));
    }

    private static String words(String id) {
        StringBuilder sb = new StringBuilder();
        for (String part : id.split("_")) {
            if (!sb.isEmpty()) {
                sb.append(' ');
            }
            sb.append(SPECIAL_WORDS.getOrDefault(part, FurnitureRegistry.titleCase(part)));
        }
        return sb.toString();
    }
}
