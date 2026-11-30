package com.reiko45.furniture.harbor;

import static com.reiko45.furniture.harbor.HarborFurniture.ANCHOR;
import static com.reiko45.furniture.harbor.HarborFurniture.CAPTAINS_CHAIR;
import static com.reiko45.furniture.harbor.HarborFurniture.LIFEBUOY;
import static com.reiko45.furniture.harbor.HarborFurniture.PORTHOLE;
import static com.reiko45.furniture.harbor.HarborFurniture.ROPE_COIL;
import static com.reiko45.furniture.harbor.HarborFurniture.SEA_CHART;
import static com.reiko45.furniture.harbor.HarborFurniture.SHIPS_WHEEL;
import static com.reiko45.furniture.harbor.HarborFurniture.SHIP_IN_A_BOTTLE;
import static com.reiko45.furniture.harbor.HarborFurniture.SHIP_LANTERN;
import static com.reiko45.furniture.harbor.HarborFurniture.TREASURE_CHEST;

import com.reiko45.furniture.core.FurnitureTags;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureBlockTagsProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import com.reiko45.furniture.library.GlobeBlock;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ModelFile;

/** Models, recipes and tags for the ship cabin and harbor. */
public class HarborData implements RoomData {
    private static final Room ROOM = Room.HARBOR;

    @Override
    public void models(FurnitureBlockStateProvider models) {
        for (FurnitureWood wood : FurnitureWood.values()) {
            Block wheel = SHIPS_WHEEL.get(wood).get();
            String name = BuiltInRegistries.BLOCK.getKey(wheel).getPath();
            ModelFile still = models.woodModel(name, models.template(SHIPS_WHEEL, "ships_wheel"), wood);
            ModelFile turned = models.woodModel(name + "_turned", models.template(SHIPS_WHEEL, "ships_wheel_turned"), wood);
            // Eight spokes: a turn of 45 degrees looks the same, so every other 22.5 degree step uses the turned model.
            models.facingBlock(wheel, state -> state.getValue(GlobeBlock.ANGLE) % 2 == 0 ? still : turned, GlobeBlock.SPEED);
            models.blockItem(wheel, models.modLoc("block/" + name));
        }
        models.woodFacing(CAPTAINS_CHAIR, "captains_chair");
        models.singleFacingOpenable(TREASURE_CHEST.get(), ROOM, "treasure_chest");
        models.singleFacingOpenable(PORTHOLE.get(), ROOM, "porthole");
        models.singleFacingLit(SHIP_LANTERN.get(), ROOM, "ship_lantern");
        models.singleFacing(ANCHOR.get(), ROOM, "anchor");
        models.singleFacing(LIFEBUOY.get(), ROOM, "lifebuoy");
        models.singleFacing(ROPE_COIL.get(), ROOM, "rope_coil");
        models.singleFacing(SHIP_IN_A_BOTTLE.get(), ROOM, "ship_in_a_bottle");
        models.singleFacing(SEA_CHART.get(), ROOM, "sea_chart");
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        recipes.woodShaped(output, SHIPS_WHEEL, 1, wood -> Map.of(), "P P", " L ", "P P");
        recipes.woodShaped(output, CAPTAINS_CHAIR, 1, wood -> Map.of('W', Ingredient.of(Items.RED_WOOL)), "P  ", "SWS", "L L");
        recipes.shaped(TREASURE_CHEST.get(), 1, " G ", "GCG", " G ").define('G', Items.GOLD_INGOT).define('C', Items.CHEST)
                .unlockedBy("has_gold_ingot", FurnitureRecipeProvider.hasItem(Items.GOLD_INGOT)).save(output);
        recipes.shaped(PORTHOLE.get(), 1, " C ", "CGC", " C ").define('C', Items.COPPER_INGOT).define('G', Items.GLASS)
                .unlockedBy("has_copper_ingot", FurnitureRecipeProvider.hasItem(Items.COPPER_INGOT)).save(output);
        recipes.shaped(SHIP_LANTERN.get(), 1, " C ", "GTG", " C ").define('C', Items.COPPER_INGOT).define('G', Items.GLASS_PANE)
                .define('T', Items.TORCH).unlockedBy("has_copper_ingot", FurnitureRecipeProvider.hasItem(Items.COPPER_INGOT)).save(output);
        recipes.shaped(ANCHOR.get(), 1, " I ", " I ", "I I").define('I', Items.IRON_INGOT)
                .unlockedBy("has_iron_ingot", FurnitureRecipeProvider.hasItem(Items.IRON_INGOT)).save(output);
        recipes.shaped(LIFEBUOY.get(), 1, "RWR", "W W", "RWR").define('R', Items.RED_WOOL).define('W', Items.WHITE_WOOL)
                .unlockedBy("has_red_wool", FurnitureRecipeProvider.hasItem(Items.RED_WOOL)).save(output);
        recipes.shaped(ROPE_COIL.get(), 1, "SSS", "S S", "SSS").define('S', Items.STRING)
                .unlockedBy("has_string", FurnitureRecipeProvider.hasItem(Items.STRING)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, SHIP_IN_A_BOTTLE.get()).requires(Items.GLASS_BOTTLE)
                .requires(ItemTags.BOATS).requires(Items.STICK)
                .unlockedBy("has_glass_bottle", FurnitureRecipeProvider.hasItem(Items.GLASS_BOTTLE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, SEA_CHART.get()).requires(Items.MAP).requires(Items.BLUE_DYE)
                .unlockedBy("has_map", FurnitureRecipeProvider.hasItem(Items.MAP)).save(output);
    }

    @Override
    public void tags(FurnitureBlockTagsProvider tags) {
        tags.tagFor(FurnitureTags.LAMPS).add(SHIP_LANTERN.get());
    }
}
