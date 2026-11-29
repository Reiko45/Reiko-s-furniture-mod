package com.reiko45.furniture.cafe;

import static com.reiko45.furniture.cafe.CafeFurniture.BAKERY_SHELF;
import static com.reiko45.furniture.cafe.CafeFurniture.BERRY_ICE_CREAM;
import static com.reiko45.furniture.cafe.CafeFurniture.BERRY_MUFFIN;
import static com.reiko45.furniture.cafe.CafeFurniture.BISTRO_CHAIR;
import static com.reiko45.furniture.cafe.CafeFurniture.BISTRO_TABLE;
import static com.reiko45.furniture.cafe.CafeFurniture.BOOTH_SEAT;
import static com.reiko45.furniture.cafe.CafeFurniture.CAKE_DISPLAY_CASE;
import static com.reiko45.furniture.cafe.CafeFurniture.CAKE_STAND;
import static com.reiko45.furniture.cafe.CafeFurniture.CASH_REGISTER;
import static com.reiko45.furniture.cafe.CafeFurniture.CHOCOLATE_ICE_CREAM;
import static com.reiko45.furniture.cafe.CafeFurniture.CROISSANT;
import static com.reiko45.furniture.cafe.CafeFurniture.CUPCAKE;
import static com.reiko45.furniture.cafe.CafeFurniture.ICE_CREAM_MAKER;
import static com.reiko45.furniture.cafe.CafeFurniture.MELON_ICE_CREAM;
import static com.reiko45.furniture.cafe.CafeFurniture.OVEN;
import static com.reiko45.furniture.cafe.CafeFurniture.STAND_MIXER;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import com.reiko45.furniture.kitchen.appliance.ApplianceBlock;
import com.reiko45.furniture.kitchen.appliance.ApplianceRecipe;
import com.reiko45.furniture.kitchen.appliance.ApplianceType;
import com.reiko45.furniture.livingroom.LivingRoomData;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.client.model.generators.ModelFile;

/** Models, recipes and texts for the café and bakery. */
public class CafeData implements RoomData {
    private static final Room ROOM = Room.CAFE;

    @Override
    public void models(FurnitureBlockStateProvider models) {
        appliance(models, OVEN.get(), "oven");
        appliance(models, ICE_CREAM_MAKER.get(), "ice_cream_maker");
        models.woodFacing(CAKE_DISPLAY_CASE, "cake_display_case");
        models.woodFacing(BAKERY_SHELF, "bakery_shelf");
        models.singleFacingOpenable(CASH_REGISTER.get(), ROOM, "cash_register");
        for (DyeColor color : DyeColor.values()) {
            LivingRoomData.sofa(models, BOOTH_SEAT, color);
            models.woolItem(BOOTH_SEAT, color, "sofa_item");
        }
        models.woodFacing(BISTRO_TABLE, "bistro_table");
        models.woodFacing(BISTRO_CHAIR, "bistro_chair");
        models.singleFacing(CAKE_STAND.get(), ROOM, "cake_stand");
        for (DyeColor color : DyeColor.values()) {
            Block mixer = STAND_MIXER.get(color).get();
            String name = BuiltInRegistries.BLOCK.getKey(mixer).getPath();
            ResourceLocation paint = FurnitureBlockStateProvider.concreteTexture(color);
            ModelFile idle = models.colorModel(name, models.template(STAND_MIXER, "stand_mixer"), "color", paint);
            ModelFile running = models.colorModel(name + "_running", models.template(STAND_MIXER, "stand_mixer_running"), "color", paint);
            models.facingBlock(mixer, state -> state.getValue(StandMixerBlock.RUNNING) ? running : idle);
            models.blockItem(mixer, models.modLoc("block/" + name));
        }
        for (var food : List.of(CROISSANT, CUPCAKE, BERRY_MUFFIN, CHOCOLATE_ICE_CREAM, BERRY_ICE_CREAM, MELON_ICE_CREAM)) {
            models.itemModels().basicItem(food.get());
        }
    }

    private static void appliance(FurnitureBlockStateProvider models, Block block, String template) {
        ModelFile off = models.existingTemplate(ROOM, template);
        ModelFile on = models.existingTemplate(ROOM, template + "_on");
        models.facingBlock(block, state -> state.getValue(ApplianceBlock.RUNNING) ? on : off);
        models.blockItem(block, models.template(ROOM, template));
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        recipes.shaped(OVEN.get(), 1, "WWW", "WFW", "III")
                .define('W', Items.WHITE_CONCRETE).define('F', Items.FURNACE).define('I', Items.IRON_INGOT)
                .unlockedBy("has_furnace", FurnitureRecipeProvider.hasItem(Items.FURNACE)).save(output);
        recipes.shaped(ICE_CREAM_MAKER.get(), 1, "GPG", "PSP", "III")
                .define('G', Items.GLASS_PANE).define('P', Items.PINK_CONCRETE).define('S', Items.SNOWBALL).define('I', Items.IRON_INGOT)
                .unlockedBy("has_snowball", FurnitureRecipeProvider.hasItem(Items.SNOWBALL)).save(output);
        recipes.woodShaped(output, CAKE_DISPLAY_CASE, 1, wood -> Map.of('G', Ingredient.of(Items.GLASS_PANE)), "GGG", "G G", "PPP");
        recipes.woodShaped(output, BAKERY_SHELF, 2, wood -> Map.of('W', Ingredient.of(Items.WHEAT)), "SSS", "W W");
        recipes.shaped(CASH_REGISTER.get(), 1, "NGN", "ICI")
                .define('N', Items.GOLD_NUGGET).define('G', Items.GLASS_PANE).define('I', Items.IRON_INGOT).define('C', Items.CHEST)
                .unlockedBy("has_gold_nugget", FurnitureRecipeProvider.hasItem(Items.GOLD_NUGGET)).save(output);
        for (DyeColor color : DyeColor.values()) {
            Item wool = BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(color.getName() + "_wool"));
            recipes.shaped(BOOTH_SEAT.get(color).get(), 2, "  W", "WWW", "PPP")
                    .define('W', wool).define('P', ItemTags.PLANKS)
                    .unlockedBy("has_wool", FurnitureRecipeProvider.hasItem(wool)).save(output);
            Item concrete = BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(color.getName() + "_concrete"));
            recipes.shaped(STAND_MIXER.get(color).get(), 1, "CI", "CB", "CC")
                    .define('C', concrete).define('I', Items.IRON_INGOT).define('B', Items.BOWL)
                    .unlockedBy("has_concrete", FurnitureRecipeProvider.hasItem(concrete)).save(output);
        }
        recipes.woodShaped(output, BISTRO_TABLE, 1, wood -> Map.of('I', Ingredient.of(Items.IRON_INGOT), 'N', Ingredient.of(Items.IRON_NUGGET)),
                "SSS", " I ", " N ");
        recipes.woodShaped(output, BISTRO_CHAIR, 2, wood -> Map.of('N', Ingredient.of(Items.IRON_NUGGET)), "N  ", "SSS", "N N");
        recipes.shaped(CAKE_STAND.get(), 1, " G ", "GQG", " Q ")
                .define('G', Items.GLASS_PANE).define('Q', Items.WHITE_TERRACOTTA)
                .unlockedBy("has_glass_pane", FurnitureRecipeProvider.hasItem(Items.GLASS_PANE)).save(output);

        // What the oven bakes and the ice cream maker churns.
        oven(output, "bread", new ItemStack(Items.BREAD, 2), 100, Items.WHEAT, Items.WHEAT, Items.WHEAT);
        oven(output, "cookies", new ItemStack(Items.COOKIE, 8), 100, Items.WHEAT, Items.WHEAT, Items.COCOA_BEANS);
        oven(output, "cake", new ItemStack(Items.CAKE), 160, Items.WHEAT, Items.SUGAR, Items.EGG, Items.MILK_BUCKET);
        oven(output, "pumpkin_pie", new ItemStack(Items.PUMPKIN_PIE), 120, Items.PUMPKIN, Items.SUGAR, Items.EGG);
        // Milk or butter from the churn (one recipe, so the catalog finds it either way).
        oven(output, "croissant", new ItemStack(CROISSANT.get(), 3), 120, Ingredient.of(Items.WHEAT), Ingredient.of(Items.WHEAT),
                Ingredient.of(Items.MILK_BUCKET, com.reiko45.furniture.farm.FarmFurniture.BUTTER.get()));
        oven(output, "cupcake", new ItemStack(CUPCAKE.get(), 2), 120, Items.WHEAT, Items.SUGAR, Items.EGG, Items.COCOA_BEANS);
        oven(output, "berry_muffin", new ItemStack(BERRY_MUFFIN.get(), 2), 120, Items.WHEAT, Items.SUGAR, Items.SWEET_BERRIES);
        iceCream(output, CHOCOLATE_ICE_CREAM.get(), Items.COCOA_BEANS);
        iceCream(output, BERRY_ICE_CREAM.get(), Items.SWEET_BERRIES);
        iceCream(output, MELON_ICE_CREAM.get(), Items.MELON_SLICE);
    }

    private static void oven(RecipeOutput output, String name, ItemStack result, int ticks, ItemLike... ingredients) {
        oven(output, name, result, ticks, java.util.Arrays.stream(ingredients).map(Ingredient::of).toArray(Ingredient[]::new));
    }

    private static void oven(RecipeOutput output, String name, ItemStack result, int ticks, Ingredient... ingredients) {
        output.accept(ReikosFurniture.id("appliance/oven_" + name), new ApplianceRecipe(ApplianceType.OVEN.id(),
                List.of(ingredients), result, ticks), null);
    }

    private static void iceCream(RecipeOutput output, Item result, Item flavor) {
        output.accept(ReikosFurniture.id("appliance/" + BuiltInRegistries.ITEM.getKey(result).getPath()),
                new ApplianceRecipe(ApplianceType.ICE_CREAM_MAKER.id(), List.of(Ingredient.of(Items.SNOWBALL), Ingredient.of(Items.MILK_BUCKET),
                        Ingredient.of(Items.SUGAR), Ingredient.of(flavor)), new ItemStack(result, 2), 120), null);
    }

    @Override
    public void translations(BiConsumer<String, String> add) {
        add.accept(CROISSANT.get().getDescriptionId(), "Croissant");
        add.accept(CUPCAKE.get().getDescriptionId(), "Cupcake");
        add.accept(BERRY_MUFFIN.get().getDescriptionId(), "Berry Muffin");
        add.accept(CHOCOLATE_ICE_CREAM.get().getDescriptionId(), "Chocolate Ice Cream");
        add.accept(BERRY_ICE_CREAM.get().getDescriptionId(), "Berry Ice Cream");
        add.accept(MELON_ICE_CREAM.get().getDescriptionId(), "Melon Ice Cream");
    }
}
