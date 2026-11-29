package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.cafe.CafeFurniture;
import com.reiko45.furniture.cafe.StandMixerBlock;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.blockentity.FurnitureStorageBlockEntity;
import com.reiko45.furniture.core.display.DisplayFurnitureBlock;
import com.reiko45.furniture.livingroom.LivingRoomFurniture;
import com.reiko45.furniture.livingroom.SofaBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for the café and bakery. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class CafeGameTests {
    private static void feed(GameTestHelper helper, BlockPos pos, Player player, ItemStack... ingredients) {
        for (ItemStack ingredient : ingredients) {
            player.setItemInHand(InteractionHand.MAIN_HAND, ingredient);
            helper.useBlock(pos, player);
        }
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 300)
    public static void ovenBakesACakeAndGivesTheBucketBack(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, CafeFurniture.OVEN.get());
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        feed(helper, pos, player, new ItemStack(Items.WHEAT), new ItemStack(Items.SUGAR), new ItemStack(Items.EGG),
                new ItemStack(Items.MILK_BUCKET));
        helper.succeedWhen(() -> helper.assertItemEntityPresent(Items.CAKE, pos, 2.0));
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 300)
    public static void iceCreamMakerChurnsIceCream(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, CafeFurniture.ICE_CREAM_MAKER.get());
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        feed(helper, pos, player, new ItemStack(Items.SNOWBALL), new ItemStack(Items.MILK_BUCKET), new ItemStack(Items.SUGAR),
                new ItemStack(Items.MELON_SLICE));
        helper.succeedWhen(() -> helper.assertItemEntityPresent(CafeFurniture.MELON_ICE_CREAM.get(), pos, 2.0));
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void boothSeatsJoinBoothsNotSofas(GameTestHelper helper) {
        BlockPos left = new BlockPos(1, 1, 1);
        CoreGameTests.placeFacing(helper, left, CafeFurniture.BOOTH_SEAT.get(DyeColor.RED).get(), Direction.NORTH);
        CoreGameTests.placeFacing(helper, left.east(), CafeFurniture.BOOTH_SEAT.get(DyeColor.BLUE).get(), Direction.NORTH);
        helper.assertTrue(helper.getBlockState(left).getValue(SofaBlock.PART) != SofaBlock.Part.SINGLE, "two booth seats join");

        BlockPos alone = new BlockPos(1, 1, 4);
        CoreGameTests.placeFacing(helper, alone, CafeFurniture.BOOTH_SEAT.get(DyeColor.RED).get(), Direction.NORTH);
        CoreGameTests.placeFacing(helper, alone.east(), LivingRoomFurniture.SOFA.get(DyeColor.RED).get(), Direction.NORTH);
        helper.assertValueEqual(helper.getBlockState(alone).getValue(SofaBlock.PART), SofaBlock.Part.SINGLE, "a booth seat next to a sofa");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void displaysAndTill(GameTestHelper helper) {
        DisplayFurnitureBlock caseBlock = CafeFurniture.CAKE_DISPLAY_CASE.get(FurnitureWood.OAK).get();
        helper.assertValueEqual(caseBlock.slots().size(), 3, "the case shows three");
        helper.assertValueEqual(CafeFurniture.CAKE_STAND.get().slots().size(), 1, "the stand shows one");

        BlockPos till = new BlockPos(2, 1, 2);
        helper.setBlock(till, CafeFurniture.CASH_REGISTER.get());
        FurnitureStorageBlockEntity drawer = helper.getBlockEntity(till);
        helper.assertValueEqual(drawer.getContainerSize(), 9, "one row in the drawer");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = StandMixerBlock.RUN_TICKS + 40)
    public static void standMixerRunsForAWhile(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, CafeFurniture.STAND_MIXER.get(DyeColor.LIGHT_BLUE).get());
        helper.useBlock(pos, helper.makeMockPlayer(GameType.SURVIVAL));
        helper.assertBlockProperty(pos, StandMixerBlock.RUNNING, true);
        helper.runAfterDelay(StandMixerBlock.RUN_TICKS + 5, () -> {
            helper.assertBlockProperty(pos, StandMixerBlock.RUNNING, false);
            helper.succeed();
        });
    }
}
