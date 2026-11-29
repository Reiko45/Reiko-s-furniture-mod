package com.reiko45.furniture.core.elevator;

import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ModelFile;

/** Models and recipes for the elevators. */
public class ElevatorData implements RoomData {
    @Override
    public void models(FurnitureBlockStateProvider models) {
        for (DyeColor color : DyeColor.values()) {
            Block elevator = Elevators.ELEVATOR.get(color).get();
            String name = BuiltInRegistries.BLOCK.getKey(elevator).getPath();
            ModelFile model = models.colorModel(name, models.template(Elevators.ELEVATOR, "elevator"), "wool",
                    FurnitureBlockStateProvider.woolTexture(color));
            models.simpleBlock(elevator, model);
            models.blockItem(elevator, models.modLoc("block/" + name));
        }
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        for (DyeColor color : DyeColor.values()) {
            Item wool = BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(color.getName() + "_wool"));
            recipes.shaped(Elevators.ELEVATOR.get(color).get(), 1, "WWW", "WEW", "WWW").define('W', wool).define('E', Items.ENDER_PEARL)
                    .unlockedBy("has_ender_pearl", FurnitureRecipeProvider.hasItem(Items.ENDER_PEARL)).save(output);
        }
    }
}
