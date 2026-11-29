package com.reiko45.furniture.villager;

import com.reiko45.furniture.core.block.FurnitureBedBlock;
import com.reiko45.furniture.core.registry.ModBlocks;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureBlockTagsProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;

/** Tags for villagers: the mod's beds go in {@code minecraft:beds}, which villagers need to sleep in a bed. */
public class VillagerData implements RoomData {
    @Override
    public void models(FurnitureBlockStateProvider models) {
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
    }

    @Override
    public void tags(FurnitureBlockTagsProvider tags) {
        ModBlocks.BLOCKS.getEntries().stream().map(holder -> (Block) holder.get()).filter(FurnitureBedBlock.class::isInstance)
                .forEach(block -> tags.tagFor(BlockTags.BEDS).add(block));
    }
}
