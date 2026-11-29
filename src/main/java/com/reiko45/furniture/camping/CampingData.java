package com.reiko45.furniture.camping;

import static com.reiko45.furniture.camping.CampingFurniture.CAMPFIRE_GRILL;
import static com.reiko45.furniture.camping.CampingFurniture.CAMP_CHAIR;
import static com.reiko45.furniture.camping.CampingFurniture.COOLER;
import static com.reiko45.furniture.camping.CampingFurniture.FIREWOOD_RACK;
import static com.reiko45.furniture.camping.CampingFurniture.HAMMOCK;
import static com.reiko45.furniture.camping.CampingFurniture.LANTERN_POST;
import static com.reiko45.furniture.camping.CampingFurniture.LOG_BENCH;
import static com.reiko45.furniture.camping.CampingFurniture.MOUNTED_ANTLERS;
import static com.reiko45.furniture.camping.CampingFurniture.ROCKING_CHAIR;
import static com.reiko45.furniture.camping.CampingFurniture.SLEEPING_BAG;
import static com.reiko45.furniture.camping.CampingFurniture.TENT;
import static com.reiko45.furniture.camping.CampingFurniture.WOOD_STOVE;

import com.reiko45.furniture.core.ColorSet;
import com.reiko45.furniture.core.FurnitureTags;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.block.FurnitureBedBlock;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureBlockTagsProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.ModelFile;

/** Models, recipes and tags for camping and the cabin. */
public class CampingData implements RoomData {
    private static final Room ROOM = Room.CAMPING;

    @Override
    public void models(FurnitureBlockStateProvider models) {
        campBeds(models, TENT, "tent");
        campBeds(models, SLEEPING_BAG, "sleeping_bag");
        campBeds(models, HAMMOCK, "hammock");
        models.colorFacing(CAMP_CHAIR, "camp_chair");
        models.woodFacing(LOG_BENCH, "log_bench");
        models.woodFacing(ROCKING_CHAIR, "rocking_chair");
        models.facingLitBlock(CAMPFIRE_GRILL.get(), models.existingTemplate(ROOM, "campfire_grill"), models.existingTemplate(ROOM, "campfire_grill_on"));
        models.blockItem(CAMPFIRE_GRILL.get(), models.template(ROOM, "campfire_grill"));
        models.facingLitBlock(WOOD_STOVE.get(), models.existingTemplate(ROOM, "wood_stove"), models.existingTemplate(ROOM, "wood_stove_on"));
        models.blockItem(WOOD_STOVE.get(), models.template(ROOM, "wood_stove"));
        for (DyeColor color : DyeColor.values()) {
            Block cooler = COOLER.get(color).get();
            String name = BuiltInRegistries.BLOCK.getKey(cooler).getPath();
            ResourceLocation paint = FurnitureBlockStateProvider.concreteTexture(color);
            ModelFile closed = models.colorModel(name, models.template(COOLER, "cooler"), "color", paint);
            ModelFile open = models.colorModel(name + "_open", models.template(COOLER, "cooler_open"), "color", paint);
            models.facingBlock(cooler, state -> state.getValue(BlockStateProperties.OPEN) ? open : closed);
            models.blockItem(cooler, models.modLoc("block/" + name));
        }
        models.woodFacingLit(LANTERN_POST, "lantern_post");
        models.woodFacing(FIREWOOD_RACK, "firewood_rack");
        models.singleFacing(MOUNTED_ANTLERS.get(), ROOM, "mounted_antlers");
    }

    /** A color set of beds: a head and a foot model per color (the color is the set's own). */
    private static void campBeds(FurnitureBlockStateProvider models, ColorSet<CampBedBlock> set, String template) {
        for (DyeColor color : DyeColor.values()) {
            Block bed = set.get(color).get();
            String name = BuiltInRegistries.BLOCK.getKey(bed).getPath();
            ModelFile head = models.woolModel(name + "_head", models.template(set, template + "_head"), color);
            ModelFile foot = models.woolModel(name + "_foot", models.template(set, template + "_foot"), color);
            models.facingBlock(bed, state -> state.getValue(BedBlock.PART) == BedPart.HEAD ? head : foot,
                    BedBlock.OCCUPIED, FurnitureBedBlock.COLOR);
            models.woolItem(set, color, template + "_item");
        }
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        for (DyeColor color : DyeColor.values()) {
            Item wool = item(color.getName() + "_wool");
            Item carpet = item(color.getName() + "_carpet");
            Item concrete = item(color.getName() + "_concrete");
            recipes.shaped(TENT.get(color).get(), 1, " S ", "WWW", "W W")
                    .define('S', Items.STICK).define('W', wool).unlockedBy("has_wool", FurnitureRecipeProvider.hasItem(wool)).save(output);
            recipes.shaped(SLEEPING_BAG.get(color).get(), 1, "CCC", "WWW")
                    .define('C', carpet).define('W', wool).unlockedBy("has_wool", FurnitureRecipeProvider.hasItem(wool)).save(output);
            recipes.shaped(HAMMOCK.get(color).get(), 1, "T T", "WWW", "L L")
                    .define('T', Items.STRING).define('W', wool).define('L', ItemTags.LOGS)
                    .unlockedBy("has_wool", FurnitureRecipeProvider.hasItem(wool)).save(output);
            recipes.shaped(CAMP_CHAIR.get(color).get(), 1, "S S", "WWW", "S S")
                    .define('S', Items.STICK).define('W', wool).unlockedBy("has_wool", FurnitureRecipeProvider.hasItem(wool)).save(output);
            recipes.shaped(COOLER.get(color).get(), 1, "CCC", "CIC")
                    .define('C', concrete).define('I', Items.ICE).unlockedBy("has_ice", FurnitureRecipeProvider.hasItem(Items.ICE)).save(output);
        }
        recipes.woodShaped(output, LOG_BENCH, 2, wood -> Map.of(), "LLL", "L L");
        recipes.woodShaped(output, ROCKING_CHAIR, 1, wood -> Map.of(), "P  ", "PSP", "SSS");
        recipes.woodShaped(output, LANTERN_POST, 1, wood -> Map.of('N', Ingredient.of(Items.LANTERN)), "LN", "L ", "L ");
        recipes.woodShaped(output, FIREWOOD_RACK, 1, wood -> Map.of(), "PLP", "PLP");
        recipes.shaped(CAMPFIRE_GRILL.get(), 1, "BBB", " C ", "SSS")
                .define('B', Items.IRON_BARS).define('C', Items.CAMPFIRE).define('S', Items.COBBLESTONE)
                .unlockedBy("has_campfire", FurnitureRecipeProvider.hasItem(Items.CAMPFIRE)).save(output);
        recipes.shaped(WOOD_STOVE.get(), 1, " B ", "IFI", "III")
                .define('B', Items.IRON_BARS).define('I', Items.IRON_INGOT).define('F', Items.FURNACE)
                .unlockedBy("has_furnace", FurnitureRecipeProvider.hasItem(Items.FURNACE)).save(output);
        recipes.shaped(MOUNTED_ANTLERS.get(), 1, "B B", " P ")
                .define('B', Items.BONE).define('P', ItemTags.PLANKS)
                .unlockedBy("has_bone", FurnitureRecipeProvider.hasItem(Items.BONE)).save(output);
    }

    private static Item item(String name) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(name));
    }

    @Override
    public void tags(FurnitureBlockTagsProvider tags) {
        LANTERN_POST.all().forEach(block -> tags.tagFor(FurnitureTags.LAMPS).add((Block) block.get()));
    }
}
