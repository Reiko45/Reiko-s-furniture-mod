package com.reiko45.furniture.gym;

import static com.reiko45.furniture.gym.GymFurniture.BASKETBALL_HOOP;
import static com.reiko45.furniture.gym.GymFurniture.BRONZE_TROPHY;
import static com.reiko45.furniture.gym.GymFurniture.DUMBBELL_RACK;
import static com.reiko45.furniture.gym.GymFurniture.EXERCISE_BIKE;
import static com.reiko45.furniture.gym.GymFurniture.GOLD_TROPHY;
import static com.reiko45.furniture.gym.GymFurniture.PUNCHING_BAG;
import static com.reiko45.furniture.gym.GymFurniture.SILVER_TROPHY;
import static com.reiko45.furniture.gym.GymFurniture.SPORTS_LOCKER;
import static com.reiko45.furniture.gym.GymFurniture.TREADMILL;
import static com.reiko45.furniture.gym.GymFurniture.TROPHY_SHELF;
import static com.reiko45.furniture.gym.GymFurniture.WEIGHT_BENCH;
import static com.reiko45.furniture.gym.GymFurniture.YOGA_MAT;

import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ModelFile;

/** Models, recipes and texts for the gym and sports room. */
public class GymData implements RoomData {
    private static final Room ROOM = Room.GYM;

    @Override
    public void models(FurnitureBlockStateProvider models) {
        models.singleFacingLit(TREADMILL.get(), ROOM, "treadmill");
        models.singleFacing(EXERCISE_BIKE.get(), ROOM, "exercise_bike");
        models.singleFacing(WEIGHT_BENCH.get(), ROOM, "weight_bench");
        models.singleFacing(DUMBBELL_RACK.get(), ROOM, "dumbbell_rack");
        models.singleFacing(GOLD_TROPHY.get(), ROOM, "gold_trophy");
        models.singleFacing(SILVER_TROPHY.get(), ROOM, "silver_trophy");
        models.singleFacing(BRONZE_TROPHY.get(), ROOM, "bronze_trophy");
        models.singleFacing(BASKETBALL_HOOP.get(), ROOM, "basketball_hoop");
        models.woodFacing(TROPHY_SHELF, "trophy_shelf");
        models.colorFacing(YOGA_MAT, "yoga_mat");
        for (DyeColor color : DyeColor.values()) {
            Block bag = PUNCHING_BAG.get(color).get();
            String bagName = BuiltInRegistries.BLOCK.getKey(bag).getPath();
            ModelFile still = models.woolModel(bagName, models.template(PUNCHING_BAG, "punching_bag"), color);
            ModelFile swinging = models.woolModel(bagName + "_swinging", models.template(PUNCHING_BAG, "punching_bag_swinging"), color);
            models.facingBlock(bag, state -> state.getValue(PunchingBagBlock.SWINGING) ? swinging : still);
            models.blockItem(bag, models.modLoc("block/" + bagName));

            Block locker = SPORTS_LOCKER.get(color).get();
            String name = BuiltInRegistries.BLOCK.getKey(locker).getPath();
            ResourceLocation paint = FurnitureBlockStateProvider.concreteTexture(color);
            models.tallOpenableBlock(locker,
                    models.colorModel(name + "_lower", models.template(SPORTS_LOCKER, "sports_locker_lower"), "color", paint),
                    models.colorModel(name + "_upper", models.template(SPORTS_LOCKER, "sports_locker_upper"), "color", paint),
                    models.colorModel(name + "_lower_open", models.template(SPORTS_LOCKER, "sports_locker_lower_open"), "color", paint),
                    models.colorModel(name + "_upper_open", models.template(SPORTS_LOCKER, "sports_locker_upper_open"), "color", paint));
            models.itemModels().withExistingParent(name, models.template(SPORTS_LOCKER, "sports_locker_item")).texture("color", paint);
        }
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        recipes.shaped(TREADMILL.get(), 1, "I  ", "BBB", "IRI")
                .define('I', Items.IRON_INGOT).define('B', Items.BLACK_CARPET).define('R', Items.REDSTONE)
                .unlockedBy("has_iron_ingot", FurnitureRecipeProvider.hasItem(Items.IRON_INGOT)).save(output);
        recipes.shaped(EXERCISE_BIKE.get(), 1, "W I", "III", "I I")
                .define('W', Items.BLACK_WOOL).define('I', Items.IRON_INGOT)
                .unlockedBy("has_iron_ingot", FurnitureRecipeProvider.hasItem(Items.IRON_INGOT)).save(output);
        recipes.shaped(WEIGHT_BENCH.get(), 1, "WWW", "I I")
                .define('W', Items.BLACK_WOOL).define('I', Items.IRON_INGOT)
                .unlockedBy("has_iron_ingot", FurnitureRecipeProvider.hasItem(Items.IRON_INGOT)).save(output);
        recipes.shaped(DUMBBELL_RACK.get(), 1, "NNN", "III", "I I")
                .define('N', Items.IRON_NUGGET).define('I', Items.IRON_INGOT)
                .unlockedBy("has_iron_ingot", FurnitureRecipeProvider.hasItem(Items.IRON_INGOT)).save(output);
        trophy(recipes, output, GOLD_TROPHY.get(), Items.GOLD_INGOT);
        trophy(recipes, output, SILVER_TROPHY.get(), Items.IRON_INGOT);
        trophy(recipes, output, BRONZE_TROPHY.get(), Items.COPPER_INGOT);
        recipes.woodShaped(output, TROPHY_SHELF, 2, wood -> Map.of('N', Ingredient.of(Items.GOLD_NUGGET)), "SSS", "N N");
        recipes.shaped(BASKETBALL_HOOP.get(), 1, "WWW", "ITI")
                .define('W', Items.WHITE_CONCRETE).define('I', Items.IRON_INGOT).define('T', Items.STRING)
                .unlockedBy("has_string", FurnitureRecipeProvider.hasItem(Items.STRING)).save(output);
        for (DyeColor color : DyeColor.values()) {
            Item wool = item(color.getName() + "_wool");
            Item carpet = item(color.getName() + "_carpet");
            Item concrete = item(color.getName() + "_concrete");
            recipes.shaped(PUNCHING_BAG.get(color).get(), 1, " N ", "WWW", "WWW")
                    .define('N', Items.CHAIN).define('W', wool).unlockedBy("has_wool", FurnitureRecipeProvider.hasItem(wool)).save(output);
            recipes.shaped(YOGA_MAT.get(color).get(), 1, "CCC")
                    .define('C', carpet).unlockedBy("has_carpet", FurnitureRecipeProvider.hasItem(carpet)).save(output);
            recipes.shaped(SPORTS_LOCKER.get(color).get(), 1, "CNC", "CHC", "CCC")
                    .define('C', concrete).define('N', Items.IRON_NUGGET).define('H', Items.CHEST)
                    .unlockedBy("has_concrete", FurnitureRecipeProvider.hasItem(concrete)).save(output);
        }
    }

    private static void trophy(FurnitureRecipeProvider recipes, RecipeOutput output, Block trophy, Item metal) {
        recipes.shaped(trophy, 1, "MMM", " M ", " S ")
                .define('M', metal).define('S', Items.SMOOTH_STONE_SLAB)
                .unlockedBy("has_metal", FurnitureRecipeProvider.hasItem(metal)).save(output);
    }

    private static Item item(String name) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(name));
    }

    @Override
    public void translations(BiConsumer<String, String> add) {
        add.accept("message.reikos_furniture.workout_progress", "Workout: %s%%");
        add.accept("message.reikos_furniture.workout_done", "Workout done: %s for a minute!");
        add.accept("message.reikos_furniture.workout_rest", "Have a rest before your next workout");
    }
}
