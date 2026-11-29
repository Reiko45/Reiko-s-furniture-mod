package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.cafe.CafeFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.display.DisplayBlockEntity;
import com.reiko45.furniture.farm.FarmFurniture;
import com.reiko45.furniture.farm.FeedingTroughBlock;
import com.reiko45.furniture.farm.MilkCanBlock;
import com.reiko45.furniture.farm.NestingBoxBlock;
import com.reiko45.furniture.farm.SaddleRackBlock;
import com.reiko45.furniture.farm.StableDoorBlock;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for the farm and stable. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class FarmGameTests {
    private static void floor(GameTestHelper helper) {
        for (int x = 0; x < 8; x++) {
            for (int z = 0; z < 8; z++) {
                helper.setBlock(new BlockPos(x, 0, z), Blocks.STONE);
            }
        }
    }

    /** A fenced pen on the floor, so animals with their AI on stay close. */
    private static void pen(GameTestHelper helper) {
        floor(helper);
        for (int i = 0; i < 8; i++) {
            for (BlockPos pos : List.of(new BlockPos(i, 1, 0), new BlockPos(i, 1, 7), new BlockPos(0, 1, i), new BlockPos(7, 1, i))) {
                helper.setBlock(pos, Blocks.OAK_FENCE);
            }
        }
    }

    private static DisplayBlockEntity trough(GameTestHelper helper, BlockPos pos, int wheat) {
        helper.setBlock(pos, FarmFurniture.FEEDING_TROUGH.get(FurnitureWood.OAK).get().defaultBlockState()
                .setValue(FurnitureBlock.FACING, Direction.NORTH));
        DisplayBlockEntity trough = helper.getBlockEntity(pos);
        ItemStack food = new ItemStack(Items.WHEAT, 64);
        for (int i = 0; i < wheat; i++) {
            trough.insert(food, null);
        }
        return trough;
    }

    private static int count(DisplayBlockEntity display) {
        return display.getItems().get(0).getCount();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void troughsTakeFarmFoodAndJoin(GameTestHelper helper) {
        FeedingTroughBlock block = FarmFurniture.FEEDING_TROUGH.get(FurnitureWood.OAK).get();
        helper.assertTrue(block.accepts(new ItemStack(Items.WHEAT)) && block.accepts(new ItemStack(Items.CARROT))
                && block.accepts(new ItemStack(Items.WHEAT_SEEDS)) && block.accepts(new ItemStack(Items.GOLDEN_CARROT)), "farm food");
        helper.assertFalse(block.accepts(new ItemStack(Items.STICK)) || block.accepts(new ItemStack(Items.BEEF)), "not sticks or meat");

        DisplayBlockEntity trough = trough(helper, new BlockPos(2, 1, 2), 70);
        helper.assertValueEqual(count(trough), 64, "a stack at most");
        helper.assertFalse(trough.canInsert(new ItemStack(Items.WHEAT)), "full");

        BlockPos east = new BlockPos(3, 1, 2);
        helper.setBlock(east, FarmFurniture.FEEDING_TROUGH.get(FurnitureWood.SPRUCE).get().defaultBlockState()
                .setValue(FurnitureBlock.FACING, Direction.NORTH));
        BlockPos at = helper.absolutePos(east);
        helper.getLevel().setBlock(at, Block.updateFromNeighbourShapes(helper.getBlockState(east), helper.getLevel(), at), Block.UPDATE_ALL);
        helper.assertBlockProperty(new BlockPos(2, 1, 2), FeedingTroughBlock.RIGHT, true);
        helper.assertBlockProperty(east, FeedingTroughBlock.LEFT, true);
        helper.assertBlockProperty(east, FeedingTroughBlock.RIGHT, false);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 200)
    public static void hurtAnimalsHealAtTheTrough(GameTestHelper helper) {
        floor(helper);
        DisplayBlockEntity trough = trough(helper, new BlockPos(3, 1, 3), 5);
        Cow cow = helper.spawn(EntityType.COW, new BlockPos(3, 1, 5));
        cow.setNoAi(true);
        cow.setHealth(4);
        helper.succeedWhen(() -> {
            helper.assertTrue(cow.getHealth() > 4, "healed: " + cow.getHealth());
            helper.assertValueEqual(count(trough), 4, "ate one wheat");
        });
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 800)
    public static void twoCowsAtATroughBreedAndThenWait(GameTestHelper helper) {
        pen(helper);
        trough(helper, new BlockPos(3, 1, 3), 10);
        helper.spawn(EntityType.COW, new BlockPos(2, 1, 5));
        helper.spawn(EntityType.COW, new BlockPos(5, 1, 5));
        AABB pen = new AABB(helper.absolutePos(BlockPos.ZERO)).expandTowards(8, 3, 8);
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(helper.getLevel().getEntitiesOfClass(Cow.class, pen, Cow::isBaby).size() == 1,
                        "a calf was born"))
                .thenIdle(120)
                .thenExecute(() -> {
                    List<Cow> grownUps = helper.getLevel().getEntitiesOfClass(Cow.class, pen, cow -> !cow.isBaby());
                    helper.assertValueEqual(grownUps.size(), 2, "two parents");
                    for (Cow parent : grownUps) {
                        helper.assertFalse(parent.isInLove(), "no second round before the wait is over");
                        helper.assertTrue(parent.getAge() > 0, "waiting to breed again");
                    }
                })
                .thenSucceed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 200)
    public static void aLoneCowDoesNotEmptyTheTrough(GameTestHelper helper) {
        floor(helper);
        DisplayBlockEntity trough = trough(helper, new BlockPos(3, 1, 3), 5);
        Cow cow = helper.spawn(EntityType.COW, new BlockPos(3, 1, 5));
        cow.setNoAi(true);
        helper.runAfterDelay(100, () -> {
            helper.assertFalse(cow.isInLove(), "nobody to breed with");
            helper.assertValueEqual(count(trough), 5, "no food used");
            helper.succeed();
        });
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void onlyTamedHorsesBreedFromTheTrough(GameTestHelper helper) {
        floor(helper);
        Horse horse = helper.spawn(EntityType.HORSE, new BlockPos(3, 1, 3));
        horse.setNoAi(true);
        horse.setHealth(horse.getMaxHealth());
        ItemStack golden = new ItemStack(Items.GOLDEN_CARROT);
        helper.assertFalse(FeedingTroughBlock.canBreed(horse, golden), "not a wild horse");
        horse.setTamed(true);
        helper.assertTrue(FeedingTroughBlock.canBreed(horse, golden), "a tamed horse, with a golden carrot");
        helper.assertFalse(FeedingTroughBlock.canBreed(horse, new ItemStack(Items.WHEAT)), "wheat only heals");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 100)
    public static void hensLayInTheNestingBox(GameTestHelper helper) {
        floor(helper);
        BlockPos pos = new BlockPos(3, 1, 3);
        helper.setBlock(pos, FarmFurniture.NESTING_BOX.get(FurnitureWood.OAK).get());
        DisplayBlockEntity box = helper.getBlockEntity(pos);
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.EGG));
        helper.useBlock(pos, player);
        helper.assertTrue(box.isEmpty() && player.getMainHandItem().is(Items.EGG), "players can't put eggs in");

        Chicken hen = helper.spawn(EntityType.CHICKEN, new BlockPos(3, 1, 5));
        hen.setNoAi(true);
        // Lays in 25 ticks: the box looks every 20 ticks, so it always gets the egg first.
        hen.eggTime = NestingBoxBlock.ABOUT_TO_LAY + 5;
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertValueEqual(count(box), 1, "one egg in the box"))
                .thenExecute(() -> {
                    helper.assertTrue(hen.eggTime > 1000, "the hen starts over");
                    helper.assertItemEntityNotPresent(Items.EGG, pos, 4.0);
                    Player farmer = helper.makeMockPlayer(GameType.SURVIVAL);
                    helper.useBlock(pos, farmer);
                    helper.assertTrue(farmer.getInventory().countItem(Items.EGG) == 1 && box.isEmpty(), "the egg taken out");
                })
                .thenSucceed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 300)
    public static void theChurnMakesButter(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, FarmFurniture.BUTTER_CHURN.get());
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.MILK_BUCKET));
        helper.useBlock(pos, player);
        helper.succeedWhen(() -> {
            helper.assertItemEntityPresent(FarmFurniture.BUTTER.get(), pos, 2.0);
            helper.assertItemEntityPresent(Items.BUCKET, pos, 2.0);
        });
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 300)
    public static void croissantsCanBeMadeWithButter(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, CafeFurniture.OVEN.get());
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        for (ItemStack ingredient : List.of(new ItemStack(Items.WHEAT), new ItemStack(Items.WHEAT), new ItemStack(FarmFurniture.BUTTER.get()))) {
            player.setItemInHand(InteractionHand.MAIN_HAND, ingredient);
            helper.useBlock(pos, player);
        }
        helper.succeedWhen(() -> helper.assertItemEntityPresent(CafeFurniture.CROISSANT.get(), pos, 2.0));
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void stableDoorsOpenTheTopHalfOnItsOwn(GameTestHelper helper) {
        floor(helper);
        StableDoorBlock door = FarmFurniture.STABLE_DOOR.get(FurnitureWood.OAK).get();
        BlockPos lower = new BlockPos(3, 1, 3);
        BlockPos upper = lower.above();
        BlockState state = door.defaultBlockState().setValue(DoorBlock.FACING, Direction.NORTH);
        helper.setBlock(lower, state);
        door.setPlacedBy(helper.getLevel(), helper.absolutePos(lower), state, null, new ItemStack(door));
        helper.assertTrue(helper.getBlockState(lower).is(BlockTags.WOODEN_DOORS), "a wooden door");

        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setShiftKeyDown(true);
        helper.useBlock(lower, player);
        for (BlockPos half : List.of(lower, upper)) {
            helper.assertBlockProperty(half, StableDoorBlock.TOP_OPEN, true);
            helper.assertBlockProperty(half, DoorBlock.OPEN, false);
        }
        var level = helper.getLevel();
        AABB bottom = helper.getBlockState(lower).getCollisionShape(level, helper.absolutePos(lower)).bounds();
        AABB top = helper.getBlockState(upper).getCollisionShape(level, helper.absolutePos(upper)).bounds();
        helper.assertTrue(bottom.minZ > 0.5, "the bottom half still closes the doorway: " + bottom);
        helper.assertTrue(top.maxZ - top.minZ > 0.5, "the top half swung open: " + top);

        player.setShiftKeyDown(false);
        helper.useBlock(upper, player);
        for (BlockPos half : List.of(lower, upper)) {
            helper.assertBlockProperty(half, DoorBlock.OPEN, true);
            helper.assertBlockProperty(half, StableDoorBlock.TOP_OPEN, false);
        }
        level.destroyBlock(helper.absolutePos(lower), true);
        helper.assertBlockNotPresent(door, upper);
        helper.runAfterDelay(2, () -> {
            int doors = level.getEntitiesOfClass(ItemEntity.class, new AABB(helper.absolutePos(lower)).inflate(3),
                    item -> item.getItem().is(door.asItem())).stream().mapToInt(item -> item.getItem().getCount()).sum();
            helper.assertValueEqual(doors, 1, "one door dropped");
            helper.succeed();
        });
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void saddleRacksHoldTackInItsPlace(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, FarmFurniture.SADDLE_RACK.get(FurnitureWood.OAK).get());
        DisplayBlockEntity rack = helper.getBlockEntity(pos);
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        for (ItemStack tack : List.of(new ItemStack(Items.LEAD), new ItemStack(Items.SADDLE), new ItemStack(Items.IRON_HORSE_ARMOR))) {
            player.setItemInHand(InteractionHand.MAIN_HAND, tack);
            helper.useBlock(pos, player);
        }
        helper.assertTrue(rack.getItems().get(SaddleRackBlock.SADDLE).is(Items.SADDLE), "the saddle on the arm");
        helper.assertTrue(rack.getItems().get(SaddleRackBlock.ARMOR).is(Items.IRON_HORSE_ARMOR), "the armor on its hook");
        helper.assertTrue(rack.getItems().get(SaddleRackBlock.LEAD).is(Items.LEAD), "the lead on its hook");
        helper.assertFalse(rack.canInsert(new ItemStack(Items.SADDLE)), "one saddle");
        helper.assertFalse(FarmFurniture.SADDLE_RACK.get(FurnitureWood.OAK).get().accepts(new ItemStack(Items.STICK)), "no sticks");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void milkCansKeepFourBuckets(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, FarmFurniture.MILK_CAN.get());
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        for (int i = 1; i <= MilkCanBlock.CAPACITY + 1; i++) {
            player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.MILK_BUCKET));
            helper.useBlock(pos, player);
        }
        helper.assertBlockProperty(pos, MilkCanBlock.MILK, MilkCanBlock.CAPACITY);
        helper.assertTrue(player.getMainHandItem().is(Items.MILK_BUCKET), "the fifth bucket doesn't fit");
        BlockState can = helper.getBlockState(pos);
        helper.assertValueEqual(can.getAnalogOutputSignal(helper.getLevel(), helper.absolutePos(pos)), 15, "full signal");
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.BUCKET));
        helper.useBlock(pos, player);
        helper.assertTrue(player.getMainHandItem().is(Items.MILK_BUCKET), "milk back out");
        helper.assertBlockProperty(pos, MilkCanBlock.MILK, MilkCanBlock.CAPACITY - 1);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void waterTroughsFillBottles(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, FarmFurniture.WATER_TROUGH.get());
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.GLASS_BOTTLE));
        helper.useBlock(pos, player);
        ItemStack held = player.getMainHandItem();
        helper.assertTrue(held.is(Items.POTION) && held.get(DataComponents.POTION_CONTENTS).is(Potions.WATER), "a water bottle");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void strawBalesAreSeatsThatBurn(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, FarmFurniture.STRAW_BALE.get());
        helper.assertTrue(FarmFurniture.STRAW_BALE.get().villagersSit(), "villagers may sit on it");
        helper.assertTrue(helper.getBlockState(pos).getFlammability(helper.getLevel(), helper.absolutePos(pos), Direction.UP) > 0,
                "it catches fire");
        helper.succeed();
    }
}
