package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.entity.SeatEntity;
import com.reiko45.furniture.spa.DivingBoardBlock;
import com.reiko45.furniture.spa.HotTubBlock;
import com.reiko45.furniture.spa.SaunaHeaterBlock;
import com.reiko45.furniture.spa.SpaFurniture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for the spa and pool. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
@SuppressWarnings("removal") // mock server players sit in the tub and on the benches
public class SpaGameTests {
    @GameTest(template = CoreGameTests.EMPTY)
    public static void hotTubsJoinFillAndBubble(GameTestHelper helper) {
        BlockPos a = new BlockPos(1, 1, 1);
        BlockPos b = a.east();
        CoreGameTests.placeFacing(helper, a, SpaFurniture.HOT_TUB.get(), Direction.NORTH);
        CoreGameTests.placeFacing(helper, b, SpaFurniture.HOT_TUB.get(), Direction.NORTH);
        helper.assertBlockProperty(a, HotTubBlock.SIDES.get(Direction.EAST), true);
        helper.assertBlockProperty(b, HotTubBlock.SIDES.get(Direction.WEST), true);

        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.WATER_BUCKET));
        helper.useBlock(a, player);
        helper.assertBlockProperty(a, HotTubBlock.FILLED, true);
        helper.assertBlockProperty(b, HotTubBlock.FILLED, true);
        helper.assertTrue(player.getMainHandItem().is(Items.BUCKET), "the bucket is empty");

        player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
        player.setShiftKeyDown(true);
        helper.useBlock(b, player);
        helper.assertBlockProperty(a, HotTubBlock.BUBBLING, true);

        ServerPlayer sitter = helper.makeMockServerPlayerInLevel();
        sitter.moveTo(Vec3.atCenterOf(helper.absolutePos(a)));
        helper.assertTrue(SeatEntity.sit(helper.getLevel(), helper.absolutePos(a), 0.25, sitter), "sat in the tub");
        HotTubBlock.soothe(helper.getLevel(), helper.absolutePos(a));
        helper.assertTrue(sitter.hasEffect(MobEffects.REGENERATION), "a soothing soak");

        player.setShiftKeyDown(false);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.BUCKET));
        helper.useBlock(b, player);
        helper.assertBlockProperty(a, HotTubBlock.FILLED, false);
        helper.assertBlockProperty(a, HotTubBlock.BUBBLING, false);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void saunaSteamWarmsBenchSitters(GameTestHelper helper) {
        BlockPos heater = new BlockPos(1, 1, 1);
        BlockPos bench = new BlockPos(4, 1, 1);
        helper.setBlock(heater, SpaFurniture.SAUNA_HEATER.get());
        helper.setBlock(bench, SpaFurniture.SAUNA_BENCH.get(FurnitureWood.SPRUCE).get());
        ServerPlayer sitter = helper.makeMockServerPlayerInLevel();
        sitter.moveTo(Vec3.atCenterOf(helper.absolutePos(bench)));
        helper.assertTrue(SeatEntity.sit(helper.getLevel(), helper.absolutePos(bench), 0.5, sitter), "sat on the bench");

        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, PotionContents.createItemStack(Items.POTION, Potions.WATER));
        helper.useBlock(heater, player);
        helper.assertBlockProperty(heater, SaunaHeaterBlock.STEAM, 6);
        helper.assertTrue(player.getMainHandItem().is(Items.GLASS_BOTTLE), "the bottle is empty");
        helper.assertTrue(sitter.hasEffect(MobEffects.REGENERATION), "the steam is soothing");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void poolFloatsFloatAndBoardsBounce(GameTestHelper helper) {
        BlockState ring = SpaFurniture.POOL_FLOAT.get(DyeColor.ORANGE).get().defaultBlockState();
        helper.setBlock(new BlockPos(1, 1, 1), Blocks.WATER);
        helper.setBlock(new BlockPos(3, 1, 1), Blocks.STONE);
        helper.assertTrue(ring.canSurvive(helper.getLevel(), helper.absolutePos(new BlockPos(1, 2, 1))), "floats on water");
        helper.assertFalse(ring.canSurvive(helper.getLevel(), helper.absolutePos(new BlockPos(3, 2, 1))), "not on stone");

        BlockPos board = new BlockPos(5, 1, 5);
        CoreGameTests.placeFacing(helper, board, SpaFurniture.DIVING_BOARD.get(), Direction.NORTH);
        Pig pig = helper.spawn(EntityType.PIG, board.above());
        pig.setDeltaMovement(0, -0.5, 0);
        SpaFurniture.DIVING_BOARD.get().updateEntityAfterFallOn(helper.getLevel(), pig);
        helper.assertValueEqual(pig.getDeltaMovement().y, DivingBoardBlock.BOUNCE, "thrown up");
        helper.assertTrue(pig.getDeltaMovement().z < 0, "and out towards the tip");

        BlockPos ladder = new BlockPos(1, 1, 5);
        helper.setBlock(ladder, SpaFurniture.POOL_LADDER.get());
        helper.assertTrue(helper.getBlockState(ladder).isLadder(helper.getLevel(), helper.absolutePos(ladder), pig), "climbable");
        helper.succeed();
    }
}
