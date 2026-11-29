package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.FurnitureTags;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.display.DisplayBlockEntity;
import com.reiko45.furniture.core.lighting.Lighting;
import com.reiko45.furniture.lab.LabFurniture;
import com.reiko45.furniture.lab.MoonCalendarBlock;
import com.reiko45.furniture.lab.PotionShelfBlock;
import com.reiko45.furniture.lab.TelescopeBlock;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.BrewingStandMenu;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HopperBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BrewingStandBlockEntity;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for the lab and observatory. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class LabGameTests {
    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 600)
    public static void alembicsBrewLikeBrewingStands(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, LabFurniture.ALEMBIC.get());
        BrewingStandBlockEntity stand = helper.getBlockEntity(pos);
        helper.assertTrue(stand.getType() == BlockEntityType.BREWING_STAND, "a real brewing stand inside");
        stand.setItem(0, PotionContents.createItemStack(Items.POTION, Potions.WATER));
        stand.setItem(3, new ItemStack(Items.NETHER_WART));
        stand.setItem(4, new ItemStack(Items.BLAZE_POWDER));
        helper.succeedWhen(() -> helper.assertTrue(stand.getItem(0).get(DataComponents.POTION_CONTENTS).is(Potions.AWKWARD),
                "brewed an awkward potion"));
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 100)
    public static void hoppersFillAlembics(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, LabFurniture.ALEMBIC.get());
        helper.setBlock(pos.above(), Blocks.HOPPER.defaultBlockState().setValue(HopperBlock.FACING, Direction.DOWN));
        HopperBlockEntity hopper = helper.getBlockEntity(pos.above());
        hopper.setItem(0, new ItemStack(Items.NETHER_WART));
        BrewingStandBlockEntity stand = helper.getBlockEntity(pos);
        helper.succeedWhen(() -> helper.assertTrue(stand.getItem(3).is(Items.NETHER_WART), "the wart went in from the top"));
    }

    @GameTest(template = CoreGameTests.EMPTY)
    @SuppressWarnings("removal")
    public static void alembicsOpenTheBrewingScreen(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, LabFurniture.ALEMBIC.get());
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        helper.useBlock(pos, player);
        helper.assertTrue(player.containerMenu instanceof BrewingStandMenu, "the brewing screen opened");
        player.closeContainer();
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 40)
    public static void moonCalendarsFollowTheMoon(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        int tonight = helper.getLevel().getMoonPhase();
        helper.setBlock(pos, LabFurniture.MOON_CALENDAR.get().defaultBlockState().setValue(MoonCalendarBlock.PHASE, (tonight + 4) % 8));
        helper.succeedWhen(() -> helper.assertBlockProperty(pos, MoonCalendarBlock.PHASE, helper.getLevel().getMoonPhase()));
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void potionShelvesHoldBottles(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        PotionShelfBlock block = LabFurniture.POTION_SHELF.get(FurnitureWood.BIRCH).get();
        helper.setBlock(pos, block);
        helper.assertTrue(block.accepts(PotionContents.createItemStack(Items.SPLASH_POTION, Potions.HEALING))
                && block.accepts(new ItemStack(Items.GLASS_BOTTLE)) && block.accepts(new ItemStack(Items.HONEY_BOTTLE)), "bottles");
        helper.assertFalse(block.accepts(new ItemStack(Items.STICK)), "not sticks");
        DisplayBlockEntity shelf = helper.getBlockEntity(pos);
        for (int i = 0; i < 7; i++) {
            shelf.insert(PotionContents.createItemStack(Items.POTION, Potions.SWIFTNESS), null);
        }
        helper.assertValueEqual((int) shelf.getItems().stream().filter(stack -> !stack.isEmpty()).count(), 6, "six bottles");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void specimenJarsAndMicroscopesHoldOneThing(GameTestHelper helper) {
        BlockPos jar = new BlockPos(1, 1, 1);
        BlockPos microscope = new BlockPos(3, 1, 1);
        helper.setBlock(jar, LabFurniture.SPECIMEN_JAR.get(DyeColor.LIME).get());
        helper.setBlock(microscope, LabFurniture.MICROSCOPE.get());
        for (BlockPos pos : List.of(jar, microscope)) {
            DisplayBlockEntity display = helper.getBlockEntity(pos);
            helper.assertTrue(display.insert(new ItemStack(Items.SPIDER_EYE), null), "one thing goes in");
            helper.assertFalse(display.canInsert(new ItemStack(Items.SPIDER_EYE)), "only one");
        }
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void plasmaLampsAreLamps(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, LabFurniture.PLASMA_LAMP.get());
        BlockState state = helper.getBlockState(pos);
        helper.assertTrue(state.is(FurnitureTags.LAMPS) && Lighting.isLamp(state), "switches, panels and timers can work it");
        Lighting.toggle(helper.getLevel(), List.of(helper.absolutePos(pos)));
        helper.assertTrue(helper.getBlockState(pos).getLightEmission() > 0, "glows when on");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void labBenchesAreCupboards(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, LabFurniture.LAB_BENCH.get());
        helper.assertTrue(helper.getBlockEntity(pos) instanceof Container cupboard && cupboard.getContainerSize() == 27, "storage inside");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void telescopesNeedTheOpenSky(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, LabFurniture.TELESCOPE.get());
        helper.setBlock(pos.above(2), Blocks.STONE);
        helper.assertFalse(TelescopeBlock.canSeeStars(helper.getLevel(), helper.absolutePos(pos)), "no stars under a roof");
        helper.succeed();
    }
}
