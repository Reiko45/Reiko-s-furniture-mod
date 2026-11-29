package com.reiko45.furniture.core.text;

import com.reiko45.furniture.core.FurnitureTags;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureBlockTagsProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ModelFile;

/** Models, recipes and tags for neon signs, doormats, house number plates and shop signs. */
public class TextSignsData implements RoomData {
    @Override
    public void models(FurnitureBlockStateProvider models) {
        for (DyeColor color : DyeColor.values()) {
            Block sign = TextSigns.NEON_SIGN.get(color).get();
            String name = BuiltInRegistries.BLOCK.getKey(sign).getPath();
            ResourceLocation tube = FurnitureBlockStateProvider.concreteTexture(color);
            // One model per side the row goes on (no tube at that end) and per on/off.
            ModelFile[] variants = new ModelFile[8];
            for (int i = 0; i < 8; i++) {
                String suffix = ((i & 1) != 0 ? "_l" : "") + ((i & 2) != 0 ? "_r" : "") + ((i & 4) != 0 ? "_on" : "");
                variants[i] = models.colorModel(name + suffix, models.template(Room.DECOR, "neon_sign" + suffix), "color", tube);
            }
            models.facingBlock(sign, state -> variants[(state.getValue(NeonSignBlock.LEFT) ? 1 : 0)
                    + (state.getValue(NeonSignBlock.RIGHT) ? 2 : 0) + (state.getValue(NeonSignBlock.LIT) ? 4 : 0)]);
            models.itemModels().withExistingParent(name, models.modLoc("block/" + name + "_on"));
        }
        models.colorFacing(TextSigns.DOORMAT, "doormat");
        models.singleFacing(TextSigns.HOUSE_NUMBER_PLATE.get(), Room.OUTDOOR, "house_number_plate");
        models.woodFacing(TextSigns.SHOP_SIGN, "shop_sign");
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        for (DyeColor color : DyeColor.values()) {
            Item dye = item(color.getName() + "_dye");
            Item carpet = item(color.getName() + "_carpet");
            recipes.shaped(TextSigns.NEON_SIGN.get(color).get(), 2, "GGG", "DLD")
                    .define('G', Items.GLASS_PANE).define('D', dye).define('L', Items.GLOWSTONE_DUST)
                    .unlockedBy("has_glowstone_dust", FurnitureRecipeProvider.hasItem(Items.GLOWSTONE_DUST)).save(output);
            recipes.shaped(TextSigns.DOORMAT.get(color).get(), 1, "WCW")
                    .define('W', Items.WHEAT).define('C', carpet)
                    .unlockedBy("has_carpet", FurnitureRecipeProvider.hasItem(carpet)).save(output);
        }
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, TextSigns.HOUSE_NUMBER_PLATE.get())
                .requires(Items.POLISHED_BLACKSTONE).requires(Items.GOLD_NUGGET)
                .unlockedBy("has_gold_nugget", FurnitureRecipeProvider.hasItem(Items.GOLD_NUGGET)).save(output);
        recipes.woodShaped(output, TextSigns.SHOP_SIGN, 1, wood -> Map.of('N', Ingredient.of(Items.IRON_NUGGET),
                'C', Ingredient.of(Items.CHAIN)), "NNN", " C ", " P ");
    }

    @Override
    public void tags(FurnitureBlockTagsProvider tags) {
        // Neon signs count as lamps, so light switches, control panels and timers can work them.
        TextSigns.NEON_SIGN.all().forEach(sign -> tags.tagFor(FurnitureTags.LAMPS).add(sign.get()));
    }

    private static Item item(String name) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(name));
    }

    @Override
    public void translations(BiConsumer<String, String> add) {
    }
}
