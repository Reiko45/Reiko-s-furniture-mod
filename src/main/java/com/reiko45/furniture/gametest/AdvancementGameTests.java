package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.bedroom.BedroomFurniture;
import com.reiko45.furniture.cafe.CafeFurniture;
import com.reiko45.furniture.camping.CampingFurniture;
import com.reiko45.furniture.core.FurnitureTags;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.Style;
import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.advancement.FurnitureAdvancements;
import com.reiko45.furniture.core.catalog.Catalog;
import com.reiko45.furniture.core.catalog.CatalogEntries;
import com.reiko45.furniture.core.item.FurnitureBlockItem;
import com.reiko45.furniture.core.registry.ModItems;
import com.reiko45.furniture.kitchen.appliance.ApplianceBlockEntity;
import com.reiko45.furniture.styles.StyleFurniture;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestAssertException;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class AdvancementGameTests {
    private static AdvancementHolder advancement(GameTestHelper helper, String id) {
        AdvancementHolder holder = helper.getLevel().getServer().getAdvancements().get(FurnitureAdvancements.id(id));
        if (holder == null) {
            throw new GameTestAssertException("advancement " + id + " did not load");
        }
        return holder;
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void advancementsLoad(GameTestHelper helper) {
        for (String id : FurnitureAdvancements.NAMES.keySet()) {
            AdvancementHolder holder = advancement(helper, id);
            helper.assertTrue(holder.value().display().isPresent(), id + " is shown in the tab");
            helper.assertTrue(id.equals("root") == holder.value().parent().isEmpty(), id + " parent");
        }
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    @SuppressWarnings("removal") // the mock server player is the only way to get a player with advancements
    public static void furnitureActionsGrantAdvancements(GameTestHelper helper) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        AdvancementHolder hammer = advancement(helper, "interior_designer");
        AdvancementHolder piano = advancement(helper, "tickling_the_ivories");
        helper.assertFalse(player.getAdvancements().getOrStartProgress(hammer).isDone(), "not done before");

        FurnitureActionTrigger.award(player, FurnitureActionTrigger.HAMMER);
        helper.assertTrue(player.getAdvancements().getOrStartProgress(hammer).isDone(), "the hammer advancement is done");
        helper.assertFalse(player.getAdvancements().getOrStartProgress(piano).isDone(), "other actions don't count");

        FurnitureActionTrigger.award(player, FurnitureActionTrigger.PIANO);
        helper.assertTrue(player.getAdvancements().getOrStartProgress(piano).isDone(), "the piano advancement is done");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    @SuppressWarnings("removal")
    public static void newRoomActionsGrantTheirAdvancements(GameTestHelper helper) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        for (String[] pair : new String[][] {{FurnitureActionTrigger.SPA_DAY, "spa_day"}, {FurnitureActionTrigger.WORKOUT, "no_pain_no_gain"},
                {FurnitureActionTrigger.BLUEPRINT, "master_plan"}}) {
            AdvancementHolder holder = advancement(helper, pair[1]);
            helper.assertFalse(player.getAdvancements().getOrStartProgress(holder).isDone(), pair[1] + " not done before");
            FurnitureActionTrigger.award(player, pair[0]);
            helper.assertTrue(player.getAdvancements().getOrStartProgress(holder).isDone(), pair[1] + " is done");
        }
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    @SuppressWarnings("removal")
    public static void newActionsInOnePointSixGrantTheirAdvancements(GameTestHelper helper) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        for (String[] pair : new String[][] {{FurnitureActionTrigger.SMART_HOME, "smart_home"},
                {FurnitureActionTrigger.BRIGHT_LIGHTS, "bright_lights"}, {FurnitureActionTrigger.VILLAGER_SAT, "make_yourself_at_home"},
                {FurnitureActionTrigger.WEEE, "weee"}, {FurnitureActionTrigger.BOING, "boing"}, {FurnitureActionTrigger.FARM_FRESH, "farm_fresh"},
                {FurnitureActionTrigger.FEEDING_TIME, "feeding_time"}, {FurnitureActionTrigger.STARGAZER, "stargazer"},
                {FurnitureActionTrigger.MAD_SCIENTIST, "mad_scientist"}}) {
            AdvancementHolder holder = advancement(helper, pair[1]);
            helper.assertFalse(player.getAdvancements().getOrStartProgress(holder).isDone(), pair[1] + " not done before");
            FurnitureActionTrigger.award(player, pair[0]);
            helper.assertTrue(player.getAdvancements().getOrStartProgress(holder).isDone(), pair[1] + " is done");
        }
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    @SuppressWarnings("removal")
    public static void newActionsInOnePointSevenGrantTheirAdvancements(GameTestHelper helper) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        for (String[] pair : new String[][] {{FurnitureActionTrigger.GOING_UP, "going_up"}, {FurnitureActionTrigger.PET_NAP, "cat_nap"},
                {FurnitureActionTrigger.BUSY_BEE, "busy_bee"}, {FurnitureActionTrigger.TEACHERS_PET, "teachers_pet"},
                {FurnitureActionTrigger.DOCTORS_ORDERS, "doctors_orders"}, {FurnitureActionTrigger.AHOY, "ahoy"}}) {
            AdvancementHolder holder = advancement(helper, pair[1]);
            helper.assertFalse(player.getAdvancements().getOrStartProgress(holder).isDone(), pair[1] + " not done before");
            FurnitureActionTrigger.award(player, pair[0]);
            helper.assertTrue(player.getAdvancements().getOrStartProgress(holder).isDone(), pair[1] + " is done");
        }
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 300)
    @SuppressWarnings("removal")
    public static void bakingCountsForTheCook(GameTestHelper helper) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, CafeFurniture.OVEN.get());
        ApplianceBlockEntity oven = (ApplianceBlockEntity) helper.getBlockEntity(pos);
        for (Item ingredient : List.of(Items.WHEAT, Items.SUGAR, Items.EGG, Items.MILK_BUCKET)) {
            oven.add(helper.getLevel(), new ItemStack(ingredient), player);
        }
        AdvancementHolder baked = advancement(helper, "fresh_from_the_oven");
        helper.assertFalse(player.getAdvancements().getOrStartProgress(baked).isDone(), "not before it's done");
        helper.succeedWhen(() -> helper.assertTrue(player.getAdvancements().getOrStartProgress(baked).isDone(), "baked"));
    }

    @GameTest(template = CoreGameTests.EMPTY)
    @SuppressWarnings("removal")
    public static void sleepingInATentMakesAHappyCamper(GameTestHelper helper) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        AdvancementHolder camper = advancement(helper, "happy_camper");
        BlockPos bed = new BlockPos(1, 1, 1);
        BlockPos tent = new BlockPos(4, 1, 4);
        helper.setBlock(bed, Blocks.RED_BED);
        helper.setBlock(tent, CampingFurniture.TENT.get(DyeColor.GREEN).get());
        Vec3 inBed = Vec3.atBottomCenterOf(helper.absolutePos(bed)).add(0, 0.5625, 0);
        player.setPos(inBed);
        CriteriaTriggers.SLEPT_IN_BED.trigger(player);
        helper.assertFalse(player.getAdvancements().getOrStartProgress(camper).isDone(), "a vanilla bed isn't a tent");
        player.setPos(Vec3.atBottomCenterOf(helper.absolutePos(tent)).add(0, 0.5625, 0));
        CriteriaTriggers.SLEPT_IN_BED.trigger(player);
        helper.assertTrue(player.getAdvancements().getOrStartProgress(camper).isDone(), "slept in a tent");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void itemTagsSortFurniture(GameTestHelper helper) {
        ItemStack nightstand = new ItemStack(BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get());
        ItemStack rustic = new ItemStack(StyleFurniture.get(Style.RUSTIC).bed().get(FurnitureWood.OAK).get());
        helper.assertTrue(nightstand.is(FurnitureTags.FURNITURE), "nightstand is furniture");
        helper.assertTrue(nightstand.is(FurnitureTags.room(Room.BEDROOM)), "nightstand is bedroom furniture");
        helper.assertFalse(nightstand.is(FurnitureTags.STYLES), "the classic nightstand has no style");
        helper.assertTrue(rustic.is(FurnitureTags.style(Style.RUSTIC)), "rustic bed is rustic");
        helper.assertTrue(rustic.is(FurnitureTags.room(Room.BEDROOM)), "rustic bed is bedroom furniture");
        for (Room room : Room.values()) {
            helper.assertTrue(BuiltInRegistries.ITEM.getTag(FurnitureTags.room(room)).map(tag -> tag.size() > 0).orElse(false),
                    room.id() + " has furniture for Home Sweet Home");
        }
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void catalogIsCraftedAndListsEverything(GameTestHelper helper) {
        CraftingInput input = CraftingInput.of(2, 1, List.of(new ItemStack(Items.BOOK), new ItemStack(Items.SPRUCE_PLANKS)));
        ItemStack crafted = helper.getLevel().getRecipeManager().getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel())
                .map(recipe -> recipe.value().assemble(input, helper.getLevel().registryAccess())).orElse(ItemStack.EMPTY);
        helper.assertTrue(crafted.is(Catalog.CATALOG.get()), "book and planks make a catalog, got " + crafted);

        List<CatalogEntries.Section> sections = CatalogEntries.sections();
        helper.assertValueEqual(sections.size(), Room.values().length + Style.values().length + 1, "sections");
        Set<Item> listed = new HashSet<>();
        for (CatalogEntries.Section section : sections) {
            helper.assertFalse(section.entries().isEmpty(), section.title().getString() + " has pieces");
            section.entries().forEach(entry -> entry.variants().forEach(stack -> listed.add(stack.getItem())));
        }
        ModItems.ITEMS.getEntries().forEach(holder -> helper.assertTrue(listed.contains(holder.value()),
                holder.getId() + " is in the catalog"));
        // Wood sets are one entry with all eleven woods.
        CatalogEntries.Entry nightstands = sections.get(Room.BEDROOM.ordinal()).entries().stream()
                .filter(entry -> entry.first().getItem() instanceof FurnitureBlockItem
                        && entry.variants().stream().anyMatch(stack -> stack.is(BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get().asItem())))
                .findFirst().orElseThrow(() -> new GameTestAssertException("no nightstand entry"));
        helper.assertTrue(nightstands.variants().size() >= FurnitureWood.values().length, "nightstands in every wood");
        helper.succeed();
    }
}
