package com.reiko45.furniture.core.catalog;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.blueprint.Blueprint;
import com.reiko45.furniture.core.registry.ModDataComponents;
import com.reiko45.furniture.core.registry.ModRecipes;
import com.reiko45.furniture.core.workbench.CarpentryRecipe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import org.jetbrains.annotations.Nullable;

/** Favorites and the shopping list of the furniture catalog: editing them, adding up materials, crafting the list. */
public final class CatalogShopping {
    /** The ways a player can change their catalog's lists (sent from the catalog screen). */
    public enum Action { FAVORITE, ADD, CLEAR, CRAFT, ADD_BLUEPRINT }

    /** One material the shopping list needs: what counts (any planks, white wool...), how it looks, and how many. */
    public record Material(Ingredient ingredient, ItemStack icon, int need) {
        /** How many of it the inventory holds. */
        public int have(Inventory inventory) {
            int total = 0;
            for (ItemStack stack : inventory.items) {
                if (ingredient.test(stack)) {
                    total += stack.getCount();
                }
            }
            return total;
        }
    }

    private CatalogShopping() {
    }

    /** The catalog the player holds (main hand first), or an empty stack. */
    public static ItemStack heldCatalog(Player player) {
        for (InteractionHand hand : InteractionHand.values()) {
            if (player.getItemInHand(hand).is(Catalog.CATALOG.get())) {
                return player.getItemInHand(hand);
            }
        }
        return ItemStack.EMPTY;
    }

    /** A filled room blueprint the player holds, or null. */
    @Nullable
    public static Blueprint heldBlueprint(Player player) {
        for (InteractionHand hand : InteractionHand.values()) {
            Blueprint blueprint = player.getItemInHand(hand).get(ModDataComponents.BLUEPRINT.get());
            if (blueprint != null) {
                return blueprint;
            }
        }
        return null;
    }

    public static CatalogLists lists(ItemStack catalog) {
        return catalog.getOrDefault(ModDataComponents.CATALOG_LISTS.get(), CatalogLists.EMPTY);
    }

    /** Applies an edit to the catalog the player holds. Runs on the server (and on the client, to show it at once). */
    public static void edit(Player player, Action action, ResourceLocation item, int amount) {
        ItemStack catalog = heldCatalog(player);
        if (catalog.isEmpty()) {
            return;
        }
        CatalogLists lists = lists(catalog);
        boolean known = item.getNamespace().equals(ReikosFurniture.MODID) && BuiltInRegistries.ITEM.containsKey(item);
        lists = switch (action) {
            case FAVORITE -> known ? lists.toggleFavorite(item) : lists;
            case ADD -> known ? lists.add(item, Math.max(-CatalogLists.MAX_COUNT, Math.min(CatalogLists.MAX_COUNT, amount))) : lists;
            case CLEAR -> lists.clearList();
            case CRAFT -> player instanceof ServerPlayer serverPlayer ? craftList(serverPlayer, lists) : lists;
            case ADD_BLUEPRINT -> addBlueprint(player, lists);
        };
        catalog.set(ModDataComponents.CATALOG_LISTS.get(), lists);
    }

    private static CatalogLists addBlueprint(Player player, CatalogLists lists) {
        Blueprint blueprint = heldBlueprint(player);
        if (blueprint != null) {
            for (Map.Entry<Item, Integer> entry : blueprint.items().entrySet()) {
                lists = lists.add(BuiltInRegistries.ITEM.getKey(entry.getKey()), entry.getValue());
            }
        }
        return lists;
    }

    /** The recipe the catalog makes an item with: its crafting recipe, or else its furniture workbench recipe. */
    @Nullable
    public static RecipeHolder<?> recipeFor(RecipeManager recipes, RegistryAccess access, Item item) {
        for (RecipeHolder<CraftingRecipe> holder : recipes.getAllRecipesFor(RecipeType.CRAFTING)) {
            if (!holder.value().isSpecial() && holder.value().getResultItem(access).is(item)) {
                return holder;
            }
        }
        for (RecipeHolder<CarpentryRecipe> holder : recipes.getAllRecipesFor(ModRecipes.CARPENTRY.get())) {
            if (holder.value().result().is(item)) {
                return holder;
            }
        }
        return null;
    }

    /** Crafts as much of the shopping list as the player has materials for, and takes what was made off the list. */
    private static CatalogLists craftList(ServerPlayer player, CatalogLists lists) {
        RecipeManager recipes = player.server.getRecipeManager();
        for (CatalogLists.Wanted wanted : lists.wanted()) {
            Item item = BuiltInRegistries.ITEM.get(wanted.item());
            RecipeHolder<?> holder = recipeFor(recipes, player.registryAccess(), item);
            if (holder == null) {
                continue;
            }
            int perCraft = Math.max(1, holder.value().getResultItem(player.registryAccess()).getCount());
            int made = 0;
            while (made < wanted.count() && CatalogCrafting.craft(player, holder.id(), false) > 0) {
                made += perCraft;
            }
            if (made > 0) {
                lists = lists.add(wanted.item(), -made);
            }
        }
        return lists;
    }

    /** Everything the shopping list takes to make, added up per material, in the order first needed. */
    public static List<Material> materials(RecipeManager recipes, RegistryAccess access, List<CatalogLists.Wanted> wanted) {
        Map<String, Material> merged = new LinkedHashMap<>();
        for (CatalogLists.Wanted entry : wanted) {
            Item item = BuiltInRegistries.ITEM.get(entry.item());
            RecipeHolder<?> holder = recipeFor(recipes, access, item);
            if (holder == null) {
                // Made in an appliance, or found: the piece itself is what's needed.
                add(merged, Ingredient.of(item), entry.count());
            } else if (holder.value() instanceof CarpentryRecipe carpentry) {
                int times = ceilDiv(entry.count(), Math.max(1, carpentry.result().getCount()));
                add(merged, carpentry.ingredient(), carpentry.count() * times);
            } else {
                int times = ceilDiv(entry.count(), Math.max(1, holder.value().getResultItem(access).getCount()));
                for (Ingredient ingredient : holder.value().getIngredients()) {
                    if (!ingredient.isEmpty()) {
                        add(merged, ingredient, times);
                    }
                }
            }
        }
        return new ArrayList<>(merged.values());
    }

    private static void add(Map<String, Material> merged, Ingredient ingredient, int amount) {
        ItemStack[] items = ingredient.getItems();
        String key = Arrays.stream(items).map(stack -> BuiltInRegistries.ITEM.getKey(stack.getItem()).toString()).sorted()
                .collect(Collectors.joining(","));
        Material old = merged.get(key);
        ItemStack icon = items.length > 0 ? items[0] : new ItemStack(Items.BARRIER);
        merged.put(key, new Material(ingredient, icon, (old == null ? 0 : old.need()) + amount));
    }

    private static int ceilDiv(int a, int b) {
        return (a + b - 1) / b;
    }
}
