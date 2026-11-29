package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.gym.BasketballHoopBlock;
import com.reiko45.furniture.gym.GymFurniture;
import com.reiko45.furniture.gym.PunchingBagBlock;
import com.reiko45.furniture.gym.Workouts;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for the gym and sports room. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
@SuppressWarnings("removal") // mock server players work out
public class GymGameTests {
    @GameTest(template = CoreGameTests.EMPTY)
    public static void workoutsGiveABuffThenNeedARest(GameTestHelper helper) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        helper.assertFalse(Workouts.exercise(player, Workouts.Kind.TREADMILL, Workouts.WORKOUT_TICKS - 1, Workouts.WORKOUT_TICKS), "not yet");
        helper.assertTrue(Workouts.exercise(player, Workouts.Kind.TREADMILL, 1, Workouts.WORKOUT_TICKS), "ten seconds of running");
        helper.assertTrue(player.hasEffect(MobEffects.MOVEMENT_SPEED), "Speed");
        helper.assertTrue(Workouts.resting(player), "resting now");
        helper.assertFalse(Workouts.exercise(player, Workouts.Kind.BIKE, Workouts.WORKOUT_TICKS, Workouts.WORKOUT_TICKS), "no workout while resting");
        helper.assertFalse(player.hasEffect(MobEffects.JUMP), "no Jump Boost yet");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void punchingBagSwingsAndCountsPunches(GameTestHelper helper) {
        BlockPos bag = new BlockPos(2, 2, 2);
        helper.setBlock(bag.above(), Blocks.STONE);
        helper.setBlock(bag, GymFurniture.PUNCHING_BAG.get(DyeColor.RED).get());
        PunchingBagBlock block = GymFurniture.PUNCHING_BAG.get(DyeColor.RED).get();
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        for (int i = 0; i < Workouts.PUNCHES; i++) {
            block.hit(helper.getLevel(), helper.absolutePos(bag), helper.getBlockState(bag), player);
        }
        helper.assertBlockProperty(bag, PunchingBagBlock.SWINGING, true);
        helper.assertTrue(player.hasEffect(MobEffects.DIG_SPEED), "ten punches give Haste");

        helper.setBlock(bag.above(), Blocks.AIR);
        helper.assertBlockNotPresent(block, bag);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void hoopScoresThroughTheNetNotOffTheBoard(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 2, 2);
        // Hung on a wall to the north, the hoop faces south.
        BlockState hoop = GymFurniture.BASKETBALL_HOOP.get().defaultBlockState().setValue(BasketballHoopBlock.FACING, Direction.SOUTH);
        helper.setBlock(pos, hoop);
        BlockPos absolute = helper.absolutePos(pos);
        Vec3 net = new Vec3(absolute.getX() + 0.5, absolute.getY() + 0.4, absolute.getZ() + 0.35);
        Vec3 board = new Vec3(absolute.getX() + 0.5, absolute.getY() + 0.7, absolute.getZ() + 0.05);
        helper.assertTrue(BasketballHoopBlock.scores(hoop, absolute, net), "through the net");
        helper.assertFalse(BasketballHoopBlock.scores(hoop, absolute, board), "off the backboard");

        GymFurniture.BASKETBALL_HOOP.get().score(helper.getLevel(), absolute, hoop);
        helper.assertBlockProperty(pos, BasketballHoopBlock.POWERED, true);
        helper.succeed();
    }
}
