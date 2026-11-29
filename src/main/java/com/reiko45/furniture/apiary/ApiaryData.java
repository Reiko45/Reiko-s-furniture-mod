package com.reiko45.furniture.apiary;

import static com.reiko45.furniture.apiary.ApiaryFurniture.BEE_SMOKER;
import static com.reiko45.furniture.apiary.ApiaryFurniture.CANDELABRA;
import static com.reiko45.furniture.apiary.ApiaryFurniture.CANDLE_MAKER;
import static com.reiko45.furniture.apiary.ApiaryFurniture.FLOWER_CART;
import static com.reiko45.furniture.apiary.ApiaryFurniture.HIVE_BOX;
import static com.reiko45.furniture.apiary.ApiaryFurniture.HONEY_EXTRACTOR;
import static com.reiko45.furniture.apiary.ApiaryFurniture.HONEY_SHELF;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.FurnitureTags;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureBlockTagsProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import com.reiko45.furniture.kitchen.appliance.ApplianceBlock;
import com.reiko45.furniture.kitchen.appliance.ApplianceRecipe;
import com.reiko45.furniture.kitchen.appliance.ApplianceType;
import java.util.List;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ModelFile;

/** Models, recipes and tags for the apiary and candle shop. */
public class ApiaryData implements RoomData {
    private static final Room ROOM = Room.APIARY;

    private static String name(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }

    @Override
    public void models(FurnitureBlockStateProvider models) {
        for (FurnitureWood wood : FurnitureWood.values()) {
            Block hive = HIVE_BOX.get(wood).get();
            ModelFile plain = models.woodModel(name(hive), models.template(HIVE_BOX, "hive_box"), wood);
            ModelFile honey = models.woodModel(name(hive) + "_honey", models.template(HIVE_BOX, "hive_box_honey"), wood);
            models.facingBlock(hive, state -> state.getValue(BeehiveBlock.HONEY_LEVEL) == BeehiveBlock.MAX_HONEY_LEVELS ? honey : plain);
            models.woodItem(hive, models.template(HIVE_BOX, "hive_box"), wood);
        }
        models.woodFacing(FLOWER_CART, "flower_cart");
        models.woodFacing(HONEY_SHELF, "honey_shelf");
        appliance(models, HONEY_EXTRACTOR.get(), "honey_extractor");
        appliance(models, CANDLE_MAKER.get(), "candle_maker");
        models.singleFacingLit(CANDELABRA.get(), ROOM, "candelabra");
        models.singleFacing(BEE_SMOKER.get(), ROOM, "bee_smoker");
    }

    private static void appliance(FurnitureBlockStateProvider models, Block block, String template) {
        ModelFile off = models.existingTemplate(ROOM, template);
        ModelFile on = models.existingTemplate(ROOM, template + "_on");
        models.facingBlock(block, state -> state.getValue(ApplianceBlock.RUNNING) ? on : off);
        models.blockItem(block, models.template(ROOM, template));
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        Map<Character, Ingredient> honeycomb = Map.of('H', Ingredient.of(Items.HONEYCOMB));
        recipes.woodShaped(output, HIVE_BOX, 1, wood -> honeycomb, "SSS", "HHH", "P P");
        recipes.woodShaped(output, FLOWER_CART, 1, wood -> Map.of('F', Ingredient.of(Items.FLOWER_POT), 'T', Ingredient.of(Items.STICK)),
                "FFF", "SSS", "T T");
        recipes.woodShaped(output, HONEY_SHELF, 1, wood -> honeycomb, "SSS", "H H", "SSS");
        recipes.shaped(HONEY_EXTRACTOR.get(), 1, " T ", "IHI", "III").define('T', Items.STICK).define('H', Items.HONEYCOMB)
                .define('I', Items.IRON_INGOT).unlockedBy("has_honeycomb", FurnitureRecipeProvider.hasItem(Items.HONEYCOMB)).save(output);
        recipes.shaped(CANDLE_MAKER.get(), 1, " C ", "PIP", "PPP").define('C', Items.CANDLE).define('P', ItemTags.PLANKS)
                .define('I', Items.IRON_INGOT).unlockedBy("has_candle", FurnitureRecipeProvider.hasItem(Items.CANDLE)).save(output);
        recipes.shaped(CANDELABRA.get(), 1, " C ", "CGC", " G ").define('C', Items.CANDLE).define('G', Items.GOLD_INGOT)
                .unlockedBy("has_candle", FurnitureRecipeProvider.hasItem(Items.CANDLE)).save(output);
        recipes.shaped(BEE_SMOKER.get(), 1, "I", "C").define('I', Items.IRON_INGOT).define('C', Items.CAMPFIRE)
                .unlockedBy("has_campfire", FurnitureRecipeProvider.hasItem(Items.CAMPFIRE)).save(output);

        // The appliances: honey from honeycomb, and candles in any color.
        appliance(output, "honey_bottle", ApplianceType.HONEY_EXTRACTOR, new ItemStack(Items.HONEY_BOTTLE), 120,
                Items.HONEYCOMB, Items.HONEYCOMB, Items.GLASS_BOTTLE);
        // Both take three things, so a plain candle never starts before the dye is in.
        appliance(output, "candle", ApplianceType.CANDLE_MAKER, new ItemStack(Items.CANDLE, 2), 100, Items.HONEYCOMB, Items.HONEYCOMB,
                Items.STRING);
        for (DyeColor color : DyeColor.values()) {
            Item dye = item(color.getName() + "_dye");
            Item candle = item(color.getName() + "_candle");
            appliance(output, color.getName() + "_candle", ApplianceType.CANDLE_MAKER, new ItemStack(candle, 2), 100,
                    Items.HONEYCOMB, Items.STRING, dye);
        }
    }

    private static Item item(String name) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(name));
    }

    private static void appliance(RecipeOutput output, String name, ApplianceType type, ItemStack result, int ticks, Item... ingredients) {
        output.accept(ReikosFurniture.id("appliance/" + name), new ApplianceRecipe(type.id(),
                List.of(ingredients).stream().map(Ingredient::of).toList(), result, ticks), null);
    }

    @Override
    public void tags(FurnitureBlockTagsProvider tags) {
        HIVE_BOX.all().forEach(hive -> tags.tagFor(BlockTags.BEEHIVES).add(hive.get()));
        tags.tagFor(FurnitureTags.LAMPS).add(CANDELABRA.get());
    }
}
