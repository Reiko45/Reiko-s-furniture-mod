package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.bedroom.BedroomFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.blueprint.Blueprint;
import com.reiko45.furniture.core.catalog.Catalog;
import com.reiko45.furniture.core.catalog.CatalogLists;
import com.reiko45.furniture.core.catalog.CatalogShopping;
import com.reiko45.furniture.core.registry.ModDataComponents;
import com.reiko45.furniture.livingroom.LivingRoomFurniture;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.NbtOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for the catalog's favorites and shopping list. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
@SuppressWarnings("removal") // mock server players hold the catalog
public class CatalogListGameTests {
    private static ResourceLocation id(Item item) {
        return BuiltInRegistries.ITEM.getKey(item);
    }

    private static ServerPlayer withCatalog(GameTestHelper helper) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        player.getInventory().clearContent();
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Catalog.CATALOG.get()));
        return player;
    }

    private static CatalogLists lists(ServerPlayer player) {
        return CatalogShopping.lists(player.getMainHandItem());
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void favoritesAndListAreKeptOnTheCatalog(GameTestHelper helper) {
        ServerPlayer player = withCatalog(helper);
        ResourceLocation nightstand = id(BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get().asItem());
        ResourceLocation sofa = id(LivingRoomFurniture.SOFA.get(DyeColor.WHITE).get().asItem());

        CatalogShopping.edit(player, CatalogShopping.Action.FAVORITE, nightstand, 0);
        helper.assertTrue(lists(player).isFavorite(nightstand), "a favorite");
        CatalogShopping.edit(player, CatalogShopping.Action.ADD, sofa, 2);
        CatalogShopping.edit(player, CatalogShopping.Action.ADD, sofa, -1);
        CatalogShopping.edit(player, CatalogShopping.Action.ADD, nightstand, 1);
        helper.assertValueEqual(lists(player).count(sofa), 1, "sofas on the list");
        // Only the mod's own pieces go on the lists.
        CatalogShopping.edit(player, CatalogShopping.Action.ADD, id(Items.DIAMOND), 5);
        helper.assertValueEqual(lists(player).wanted().size(), 2, "pieces on the list");

        CatalogLists saved = lists(player);
        var ops = helper.getLevel().registryAccess().createSerializationContext(NbtOps.INSTANCE);
        helper.assertValueEqual(CatalogLists.CODEC.parse(ops, CatalogLists.CODEC.encodeStart(ops, saved).getOrThrow()).getOrThrow(),
                saved, "saved and loaded");

        CatalogShopping.edit(player, CatalogShopping.Action.FAVORITE, nightstand, 0);
        helper.assertFalse(lists(player).isFavorite(nightstand), "no longer a favorite");
        CatalogShopping.edit(player, CatalogShopping.Action.CLEAR, nightstand, 0);
        helper.assertTrue(lists(player).wanted().isEmpty(), "cleared");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void materialsAddUp(GameTestHelper helper) {
        Item nightstand = BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get().asItem();
        Item sofa = LivingRoomFurniture.SOFA.get(DyeColor.WHITE).get().asItem();
        List<CatalogShopping.Material> materials = CatalogShopping.materials(helper.getLevel().getRecipeManager(),
                helper.getLevel().registryAccess(), List.of(new CatalogLists.Wanted(id(nightstand), 2), new CatalogLists.Wanted(id(sofa), 2)));
        // Two nightstands: 10 oak planks and 2 chests. Two sofas are one craft: 5 white wool and 2 of any planks.
        helper.assertValueEqual(need(materials, Items.CHEST), 2, "chests");
        helper.assertValueEqual(need(materials, Items.WHITE_WOOL), 5, "white wool");
        helper.assertTrue(materials.stream().anyMatch(m -> m.ingredient().getItems().length == 1 && m.ingredient().test(new ItemStack(Items.OAK_PLANKS))
                && m.need() == 10), "oak planks");
        helper.succeed();
    }

    private static int need(List<CatalogShopping.Material> materials, Item item) {
        return materials.stream().filter(m -> m.ingredient().getItems().length == 1 && m.ingredient().test(new ItemStack(item)))
                .mapToInt(CatalogShopping.Material::need).sum();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void craftWhatICanTakesItOffTheList(GameTestHelper helper) {
        ServerPlayer player = withCatalog(helper);
        Item nightstand = BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get().asItem();
        CatalogShopping.edit(player, CatalogShopping.Action.ADD, id(nightstand), 3);
        player.getInventory().add(new ItemStack(Items.OAK_PLANKS, 10));
        player.getInventory().add(new ItemStack(Items.CHEST, 2));

        CatalogShopping.edit(player, CatalogShopping.Action.CRAFT, id(nightstand), 0);
        helper.assertValueEqual(player.getInventory().countItem(nightstand), 2, "made two (materials for two)");
        helper.assertValueEqual(lists(player).count(id(nightstand)), 1, "one still to make");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void blueprintGoesOnTheList(GameTestHelper helper) {
        BlockPos pos = new BlockPos(1, 1, 1);
        Block block = BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get();
        helper.setBlock(pos, block.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH));
        helper.setBlock(pos.east(), block.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH));
        Blueprint blueprint = Blueprint.capture(helper.getLevel(), helper.absolutePos(pos), helper.absolutePos(pos.east()), Direction.NORTH);
        ServerPlayer player = withCatalog(helper);
        ItemStack paper = new ItemStack(com.reiko45.furniture.core.blueprint.Blueprints.ROOM_BLUEPRINT.get());
        paper.set(ModDataComponents.BLUEPRINT.get(), blueprint);
        player.setItemInHand(InteractionHand.OFF_HAND, paper);

        CatalogShopping.edit(player, CatalogShopping.Action.ADD_BLUEPRINT, id(block.asItem()), 0);
        helper.assertValueEqual(lists(player).count(id(block.asItem())), 2, "both nightstands on the list");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void everyHandbookPageHasATitleTextAndIcon(GameTestHelper helper) {
        java.util.Set<String> ids = new java.util.HashSet<>();
        for (com.reiko45.furniture.core.catalog.CatalogHandbook.Topic topic : com.reiko45.furniture.core.catalog.CatalogHandbook.TOPICS) {
            helper.assertTrue(ids.add(topic.id()), topic.id() + " is used once");
            helper.assertFalse(topic.title().isBlank() || topic.text().isBlank(), topic.id() + " has a title and a text");
            helper.assertFalse(topic.iconStack().isEmpty(), topic.id() + " has an icon");
        }
        helper.assertTrue(ids.size() >= 20, "about twenty pages");
        helper.succeed();
    }
}
