package com.reiko45.furniture.core.catalog;

import com.reiko45.furniture.core.advancement.FurnitureAdvancements;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import java.util.function.BiConsumer;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;

/** Item model, recipe and names for the furniture catalog, and the names of the advancements. */
public class CatalogData implements RoomData {
    @Override
    public void models(FurnitureBlockStateProvider models) {
        models.itemModels().basicItem(Catalog.CATALOG.get());
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Catalog.CATALOG.get())
                .requires(Items.BOOK)
                .requires(ItemTags.PLANKS)
                .unlockedBy("has_book", FurnitureRecipeProvider.hasItem(Items.BOOK))
                .save(output);
    }

    @Override
    public void translations(BiConsumer<String, String> add) {
        add.accept("item.reikos_furniture.furniture_catalog", "Furniture Catalog");
        add.accept("item.reikos_furniture.furniture_catalog.tooltip", "Every piece of furniture, by room and style");
        add.accept("catalog.reikos_furniture.extras", "Tools & Food");
        add.accept("catalog.reikos_furniture.pieces", "%s pieces");
        add.accept("catalog.reikos_furniture.variants", "Variant %s of %s");
        add.accept("catalog.reikos_furniture.hint", "Pick a section on the left, then click a piece to see how it is made. Scroll over the recipe for its other woods and colors.");
        add.accept("catalog.reikos_furniture.no_recipe", "Not craftable");
        add.accept("catalog.reikos_furniture.made_in", "Made in: %s");
        add.accept("catalog.reikos_furniture.workbench", "Furniture Workbench: %s planks");
        add.accept("catalog.reikos_furniture.craft", "Craft");
        add.accept("catalog.reikos_furniture.craft_all", "Craft all");
        add.accept("catalog.reikos_furniture.missing", "You don't have the materials for this");
        add.accept("catalog.reikos_furniture.search", "Search…");
        add.accept("catalog.reikos_furniture.search_results", "Search: %s");
        add.accept("catalog.reikos_furniture.favorites", "★ Favorites");
        add.accept("catalog.reikos_furniture.shopping_list", "Shopping List");
        add.accept("catalog.reikos_furniture.favorite_add", "Add to favorites");
        add.accept("catalog.reikos_furniture.favorite_remove", "Remove from favorites");
        add.accept("catalog.reikos_furniture.list_add", "+ List");
        add.accept("catalog.reikos_furniture.list_add_tip", "Put one on the shopping list (shift: four)");
        add.accept("catalog.reikos_furniture.list_remove", "− List");
        add.accept("catalog.reikos_furniture.list_remove_tip", "Take one off the shopping list (shift: all of them)");
        add.accept("catalog.reikos_furniture.materials", "Materials needed");
        add.accept("catalog.reikos_furniture.have", "You have %s of %s");
        add.accept("catalog.reikos_furniture.more_materials", "…%s more");
        add.accept("catalog.reikos_furniture.list_empty", "The shopping list is empty. Choose a piece and click + List, or hold a room blueprint and click + Blueprint.");
        add.accept("catalog.reikos_furniture.no_favorites", "No favorites yet. Choose a piece and click the star.");
        add.accept("catalog.reikos_furniture.no_results", "Nothing found.");
        add.accept("catalog.reikos_furniture.craft_list", "Craft What I Can");
        add.accept("catalog.reikos_furniture.clear_list", "Clear");
        add.accept("catalog.reikos_furniture.add_blueprint", "+ Blueprint");
        // Block tooltips from Jade or WTHIT.
        add.accept("tooltip.reikos_furniture.progress", "Progress: %s%%");
        add.accept("tooltip.reikos_furniture.done_in", "Done in %s s");
        add.accept("tooltip.reikos_furniture.owner", "Owner: %s");
        add.accept("tooltip.reikos_furniture.mail", "Mail waiting: %s");
        add.accept("tooltip.reikos_furniture.lamps", "Lamps linked: %s");
        add.accept("tooltip.reikos_furniture.fish", "Fish: %s of %s");
        add.accept("tooltip.reikos_furniture.growth", "Growth: %s of %s");
        add.accept("tooltip.reikos_furniture.painting", "\"%s\" by %s");
        add.accept("config.jade.plugin_reikos_furniture.furniture", "Reiko's Furniture");
        add.accept("config.waila.plugin_reikos_furniture.furniture", "Reiko's Furniture");
        CatalogHandbook.translations(add);
        FurnitureAdvancements.NAMES.forEach((id, text) -> {
            add.accept(FurnitureAdvancements.titleKey(id), text[0]);
            add.accept(FurnitureAdvancements.descriptionKey(id), text[1]);
        });
    }
}
