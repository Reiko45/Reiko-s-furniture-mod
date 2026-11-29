package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.block.ConnectingTableBlock;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.entity.SeatEntity;
import com.reiko45.furniture.playground.PicnicTableBlock;
import com.reiko45.furniture.playground.PlaygroundBlockEntity;
import com.reiko45.furniture.playground.PlaygroundFurniture;
import com.reiko45.furniture.playground.SandboxBlock;
import com.reiko45.furniture.playground.SeesawBlock;
import com.reiko45.furniture.playground.SlideBlock;
import com.reiko45.furniture.playground.SwingBlock;
import com.reiko45.furniture.playground.TrampolineBlock;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for the playground and backyard. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class PlaygroundGameTests {
    private static void floor(GameTestHelper helper) {
        for (int x = 0; x < 8; x++) {
            for (int z = 0; z < 8; z++) {
                helper.setBlock(new BlockPos(x, 0, z), Blocks.STONE);
            }
        }
    }

    /** Places a piece facing {@code facing} the way an item would, extra parts included. */
    private static BlockState place(GameTestHelper helper, BlockPos pos, Block block, Direction facing) {
        BlockState state = block.defaultBlockState().setValue(FurnitureBlock.FACING, facing);
        helper.setBlock(pos, state);
        block.setPlacedBy(helper.getLevel(), helper.absolutePos(pos), state, null, new ItemStack(block));
        return state;
    }

    /** Seats a still pig: a villager would get up again, since without AI it has nothing to do. */
    private static Pig seated(GameTestHelper helper, BlockPos seat, double height) {
        Pig pig = helper.spawn(EntityType.PIG, seat.south(2));
        pig.setNoAi(true);
        helper.assertTrue(SeatEntity.sit(helper.getLevel(), helper.absolutePos(seat), height, pig), "sat down at " + seat);
        return pig;
    }

    /** Breaks a block the way a player's tool would, so it drops its loot. */
    private static void breakWithDrops(GameTestHelper helper, BlockPos pos) {
        helper.getLevel().destroyBlock(helper.absolutePos(pos), true);
    }

    private static int drops(GameTestHelper helper, Block block) {
        return helper.getLevel().getEntitiesOfClass(ItemEntity.class, new AABB(helper.absolutePos(BlockPos.ZERO)).inflate(10),
                item -> item.getItem().is(block.asItem())).stream().mapToInt(item -> item.getItem().getCount()).sum();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    @SuppressWarnings("removal")
    public static void trampolinesBounceHigherUpToALimit(GameTestHelper helper) {
        helper.assertTrue(Math.abs(TrampolineBlock.bounce(-0.5, true) - 0.62) < 1e-9, "a little higher than it landed");
        helper.assertValueEqual(TrampolineBlock.bounce(-3.0, true), TrampolineBlock.MAX_BOUNCE, "never above the limit");
        helper.assertTrue(TrampolineBlock.bounce(-0.5, false) < TrampolineBlock.bounce(-0.5, true), "items bounce less");

        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, PlaygroundFurniture.TRAMPOLINE.get(DyeColor.BLUE).get());
        TrampolineBlock trampoline = PlaygroundFurniture.TRAMPOLINE.get(DyeColor.BLUE).get();
        Pig pig = helper.spawn(EntityType.PIG, pos.above());
        float health = pig.getHealth();
        trampoline.fallOn(helper.getLevel(), helper.getBlockState(pos), helper.absolutePos(pos), pig, 12);
        helper.assertValueEqual(pig.getHealth(), health, "no fall damage");

        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        player.setDeltaMovement(0, -0.8, 0);
        trampoline.updateEntityAfterFallOn(helper.getLevel(), player);
        helper.assertTrue(player.getDeltaMovement().y > 0.8, "bounced up");
        player.setShiftKeyDown(true);
        player.setDeltaMovement(0, -0.8, 0);
        trampoline.updateEntityAfterFallOn(helper.getLevel(), player);
        helper.assertTrue(player.getDeltaMovement().y <= 0, "sneaking stops the bounce");
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void slidesPushYouDownAndBreakAsOne(GameTestHelper helper) {
        floor(helper);
        SlideBlock block = PlaygroundFurniture.SLIDE.get(DyeColor.RED).get();
        BlockPos back = new BlockPos(3, 1, 4);
        place(helper, back, block, Direction.NORTH);
        BlockPos front = back.north();
        helper.assertBlockProperty(front, SlideBlock.PART, SlideBlock.Part.FRONT);

        Pig pig = helper.spawn(EntityType.PIG, front.above());
        pig.setDeltaMovement(Vec3.ZERO);
        block.stepOn(helper.getLevel(), helper.absolutePos(front), helper.getBlockState(front), pig);
        helper.assertTrue(pig.getDeltaMovement().z < 0, "pushed north, down the chute");
        helper.assertTrue(block.isLadder(helper.getBlockState(back), helper.getLevel(), helper.absolutePos(back), pig), "the back is a ladder");

        breakWithDrops(helper, back);
        helper.assertBlockNotPresent(block, front);
        helper.runAfterDelay(2, () -> {
            helper.assertValueEqual(drops(helper, block), 1, "one slide dropped");
            helper.succeed();
        });
    }

    // Steps run in a sequence, and anything checked every tick is registered before it starts: adding
    // onEachTick or runAfterDelay callbacks from inside a callback can make the test run that callback twice.

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 200)
    public static void swingsSwingWhileSomeoneSits(GameTestHelper helper) {
        floor(helper);
        BlockPos pos = new BlockPos(3, 1, 3);
        SwingBlock block = PlaygroundFurniture.SWING.get(FurnitureWood.OAK).get();
        BlockState state = place(helper, pos, block, Direction.NORTH);
        helper.assertBlockPresent(block, pos.above());
        PlaygroundBlockEntity swing = helper.getBlockEntity(pos);
        Pig[] rider = {null};
        float[] most = {0};
        helper.onEachTick(() -> {
            if (rider[0] != null) {
                most[0] = Math.max(most[0], Math.abs(swing.angle()));
            }
        });
        helper.startSequence()
                .thenExecuteAfter(20, () -> {
                    helper.assertTrue(swing.angle() == 0F, "still with nobody on it: " + swing.angle());
                    rider[0] = seated(helper, pos, block.seatHeight());
                })
                .thenExecuteAfter(80, () -> {
                    helper.assertTrue(most[0] > 0.3F && most[0] <= SwingBlock.MAX_ANGLE + 1e-4F, "swinging: " + most[0]);
                    Vec3 offset = block.riderOffset(helper.getLevel(), helper.absolutePos(pos), state);
                    helper.assertTrue(offset.distanceTo(SwingBlock.offset(Direction.NORTH, swing.angle())) < 1e-6, "rider follows the seat");
                    rider[0].discard();
                })
                .thenSucceed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 200)
    public static void seesawsTipAndRock(GameTestHelper helper) {
        floor(helper);
        SeesawBlock block = PlaygroundFurniture.SEESAW.get(DyeColor.YELLOW).get();
        BlockPos main = new BlockPos(3, 1, 4);
        place(helper, main, block, Direction.NORTH);
        BlockPos other = main.north();
        helper.assertBlockProperty(other, SeesawBlock.MAIN, false);
        helper.assertBlockProperty(other, FurnitureBlock.FACING, Direction.SOUTH);
        PlaygroundBlockEntity seesaw = helper.getBlockEntity(main);
        helper.assertValueEqual(SeesawBlock.target(false, true, 0), -SeesawBlock.MAX_ANGLE, "tips towards the one rider");

        seated(helper, other, block.seatHeight());
        boolean[] two = {false};
        float[] range = {0, 0};
        helper.onEachTick(() -> {
            if (two[0]) {
                range[0] = Math.min(range[0], seesaw.angle());
                range[1] = Math.max(range[1], seesaw.angle());
            }
        });
        helper.startSequence()
                .thenExecuteAfter(30, () -> {
                    helper.assertTrue(seesaw.angle() < -0.3F, "the other end is down: " + seesaw.angle());
                    seated(helper, main, block.seatHeight());
                    two[0] = true;
                })
                .thenExecuteAfter(60, () -> {
                    helper.assertTrue(range[0] < -0.2F && range[1] > 0.2F, "rocks up and down with two: " + range[0] + ".." + range[1]);
                    breakWithDrops(helper, main);
                    helper.assertBlockNotPresent(block, other);
                })
                .thenExecuteAfter(2, () -> helper.assertValueEqual(drops(helper, block), 1, "one seesaw dropped"))
                .thenSucceed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void fountainsAndBirdBathsFillBottles(GameTestHelper helper) {
        for (BlockPos pos : List.of(new BlockPos(1, 1, 1), new BlockPos(4, 1, 1))) {
            helper.setBlock(pos, pos.getX() == 1 ? PlaygroundFurniture.GARDEN_FOUNTAIN.get() : PlaygroundFurniture.BIRD_BATH.get());
            Player player = helper.makeMockPlayer(GameType.SURVIVAL);
            player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.GLASS_BOTTLE));
            helper.useBlock(pos, player);
            ItemStack held = player.getMainHandItem();
            helper.assertTrue(held.is(Items.POTION) && held.get(DataComponents.POTION_CONTENTS).is(Potions.WATER), "a water bottle at " + pos);
        }
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void picnicTableSeatsYouOnTheBench(GameTestHelper helper) {
        floor(helper);
        BlockPos pos = new BlockPos(3, 1, 3);
        PicnicTableBlock block = PlaygroundFurniture.PICNIC_TABLE.get(FurnitureWood.BIRCH).get();
        helper.setBlock(pos, block.defaultBlockState().setValue(FurnitureBlock.FACING, Direction.NORTH));
        Villager villager = helper.spawn(EntityType.VILLAGER, pos.south(2));
        villager.setNoAi(true);
        helper.assertTrue(SeatEntity.sit(helper.getLevel(), helper.absolutePos(pos), block.seatHeight(), villager), "sat down");
        SeatEntity seat = (SeatEntity) villager.getVehicle();
        seat.positionRider(villager);
        BlockPos at = helper.absolutePos(pos);
        helper.assertTrue(Math.abs(villager.getZ() - (at.getZ() + 0.5 - PicnicTableBlock.BENCH)) < 1e-6, "on the front bench: " + villager.getZ());
        helper.assertValueEqual(villager.getYRot(), Direction.SOUTH.toYRot(), "facing the table");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void sandboxesJoinAndHoldACastle(GameTestHelper helper) {
        BlockPos a = new BlockPos(2, 1, 2);
        BlockPos b = new BlockPos(3, 1, 2);
        SandboxBlock block = PlaygroundFurniture.SANDBOX.get(FurnitureWood.SPRUCE).get();
        helper.setBlock(a, block);
        helper.setBlock(b, block);
        for (BlockPos pos : List.of(a, b)) {
            BlockPos at = helper.absolutePos(pos);
            helper.getLevel().setBlock(at, Block.updateFromNeighbourShapes(helper.getBlockState(pos), helper.getLevel(), at), Block.UPDATE_ALL);
        }
        helper.assertBlockProperty(a, ConnectingTableBlock.EAST, true);
        helper.assertBlockProperty(b, ConnectingTableBlock.WEST, true);
        helper.useBlock(a, helper.makeMockPlayer(GameType.SURVIVAL));
        helper.assertBlockProperty(a, SandboxBlock.CASTLE, true);
        helper.useBlock(a, helper.makeMockPlayer(GameType.SURVIVAL));
        helper.assertBlockProperty(a, SandboxBlock.CASTLE, false);
        helper.succeed();
    }
}
