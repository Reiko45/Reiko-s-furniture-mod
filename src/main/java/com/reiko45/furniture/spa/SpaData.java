package com.reiko45.furniture.spa;

import static com.reiko45.furniture.spa.SpaFurniture.PARASOL;
import static com.reiko45.furniture.spa.SpaFurniture.DIVING_BOARD;
import static com.reiko45.furniture.spa.SpaFurniture.HOT_TUB;
import static com.reiko45.furniture.spa.SpaFurniture.MASSAGE_TABLE;
import static com.reiko45.furniture.spa.SpaFurniture.POOL_FLOAT;
import static com.reiko45.furniture.spa.SpaFurniture.POOL_LADDER;
import static com.reiko45.furniture.spa.SpaFurniture.SAUNA_BENCH;
import static com.reiko45.furniture.spa.SpaFurniture.SAUNA_HEATER;
import static com.reiko45.furniture.spa.SpaFurniture.SUN_LOUNGER;

import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.MultiPartBlockStateBuilder;

/** Models, recipes and texts for the spa and pool. */
public class SpaData implements RoomData {
    private static final Room ROOM = Room.SPA;

    @Override
    public void models(FurnitureBlockStateProvider models) {
        // The hot tub: a floor, a wall on every side without a tub next to it, and water when filled.
        ModelFile base = models.existingTemplate(ROOM, "hot_tub_base");
        ModelFile wall = models.existingTemplate(ROOM, "hot_tub_wall");
        ModelFile water = models.existingTemplate(ROOM, "hot_tub_water");
        MultiPartBlockStateBuilder tub = models.getMultipartBuilder(HOT_TUB.get());
        tub.part().modelFile(base).addModel().end();
        for (Direction side : Direction.Plane.HORIZONTAL) {
            tub.part().modelFile(wall).rotationY(((int) side.toYRot() + 180) % 360).addModel()
                    .condition(HotTubBlock.SIDES.get(side), false).end();
        }
        tub.part().modelFile(water).addModel().condition(HotTubBlock.FILLED, true).end();
        models.blockItem(HOT_TUB.get(), models.template(ROOM, "hot_tub_item"));

        models.singleFacing(SAUNA_HEATER.get(), ROOM, "sauna_heater");
        models.woodFacing(SAUNA_BENCH, "sauna_bench");
        models.colorFacing(MASSAGE_TABLE, "massage_table");
        models.singleFacing(POOL_LADDER.get(), ROOM, "pool_ladder");
        models.singleFacing(DIVING_BOARD.get(), ROOM, "diving_board");
        models.colorFacing(SUN_LOUNGER, "sun_lounger");
        for (DyeColor color : DyeColor.values()) {
            Block umbrella = PARASOL.get(color).get();
            String name = BuiltInRegistries.BLOCK.getKey(umbrella).getPath();
            models.tallBlock(umbrella, models.woolModel(name + "_lower", models.template(PARASOL, "parasol_lower"), color),
                    models.woolModel(name + "_upper", models.template(PARASOL, "parasol_upper"), color));
            models.woolItem(PARASOL, color, "parasol_item");

            Block ring = POOL_FLOAT.get(color).get();
            String ringName = BuiltInRegistries.BLOCK.getKey(ring).getPath();
            ModelFile ringModel = models.colorModel(ringName, models.template(POOL_FLOAT, "pool_float"), "color",
                    FurnitureBlockStateProvider.concreteTexture(color));
            models.facingBlock(ring, state -> ringModel);
            models.blockItem(ring, models.modLoc("block/" + ringName));
        }
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        recipes.shaped(HOT_TUB.get(), 1, "Q Q", "QWQ", "QRQ")
                .define('Q', Items.QUARTZ_BLOCK).define('W', Items.WATER_BUCKET).define('R', Items.REDSTONE)
                .unlockedBy("has_quartz_block", FurnitureRecipeProvider.hasItem(Items.QUARTZ_BLOCK)).save(output);
        recipes.shaped(SAUNA_HEATER.get(), 1, "CCC", "IMI", "III")
                .define('C', Items.COBBLESTONE).define('I', Items.IRON_INGOT).define('M', Items.MAGMA_BLOCK)
                .unlockedBy("has_magma_block", FurnitureRecipeProvider.hasItem(Items.MAGMA_BLOCK)).save(output);
        recipes.woodShaped(output, SAUNA_BENCH, 2, wood -> Map.of(), "SSS", "P P");
        recipes.shaped(POOL_LADDER.get(), 3, "N N", "NNN", "N N").define('N', Items.IRON_NUGGET)
                .unlockedBy("has_iron_nugget", FurnitureRecipeProvider.hasItem(Items.IRON_NUGGET)).save(output);
        recipes.shaped(DIVING_BOARD.get(), 1, "WWW", " I ")
                .define('W', Items.WHITE_CONCRETE).define('I', Items.IRON_INGOT)
                .unlockedBy("has_white_concrete", FurnitureRecipeProvider.hasItem(Items.WHITE_CONCRETE)).save(output);
        for (DyeColor color : DyeColor.values()) {
            Item wool = item(color.getName() + "_wool");
            Item carpet = item(color.getName() + "_carpet");
            recipes.shaped(MASSAGE_TABLE.get(color).get(), 1, "WWW", "L L")
                    .define('W', wool).define('L', ItemTags.LOGS)
                    .unlockedBy("has_wool", FurnitureRecipeProvider.hasItem(wool)).save(output);
            recipes.shaped(SUN_LOUNGER.get(color).get(), 1, "  W", "WWW", "N N")
                    .define('W', wool).define('N', Items.IRON_NUGGET)
                    .unlockedBy("has_wool", FurnitureRecipeProvider.hasItem(wool)).save(output);
            recipes.shaped(PARASOL.get(color).get(), 1, "WWW", " S ", " S ")
                    .define('W', wool).define('S', Items.STICK)
                    .unlockedBy("has_wool", FurnitureRecipeProvider.hasItem(wool)).save(output);
            recipes.shaped(POOL_FLOAT.get(color).get(), 1, " C ", "C C", " C ")
                    .define('C', carpet)
                    .unlockedBy("has_carpet", FurnitureRecipeProvider.hasItem(carpet)).save(output);
        }
    }

    private static Item item(String name) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(name));
    }

    @Override
    public void translations(BiConsumer<String, String> add) {
        add.accept("message.reikos_furniture.hot_tub_empty", "Fill the hot tub with a water bucket first");
    }
}
