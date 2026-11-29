package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.elevator.Elevators;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for the elevators. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class ElevatorGameTests {
    private static void elevator(GameTestHelper helper, BlockPos pos, DyeColor color) {
        helper.setBlock(pos, Elevators.ELEVATOR.get(color).get());
    }

    /** A player standing on top of the block at {@code pos}. */
    @SuppressWarnings("removal")
    private static ServerPlayer standingOn(GameTestHelper helper, BlockPos pos) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        Vec3 at = Vec3.atBottomCenterOf(helper.absolutePos(pos.above()));
        player.moveTo(at.x, at.y, at.z);
        player.setOnGround(true);
        return player;
    }

    private static void done(GameTestHelper helper, ServerPlayer player) {
        helper.getLevel().getServer().getPlayerList().remove(player);
    }

    private static void assertStandingOn(GameTestHelper helper, ServerPlayer player, BlockPos pos, String message) {
        helper.assertValueEqual(player.getY(), (double) helper.absolutePos(pos).getY() + 1, message);
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void elevatorsGoUpToTheNextOne(GameTestHelper helper) {
        BlockPos bottom = new BlockPos(2, 1, 2);
        BlockPos top = new BlockPos(2, 6, 2);
        elevator(helper, bottom, DyeColor.WHITE);
        elevator(helper, top, DyeColor.RED); // any color will do
        ServerPlayer player = standingOn(helper, bottom);
        helper.assertTrue(Elevators.ride(player, true), "rode up");
        assertStandingOn(helper, player, top, "on the top elevator");
        done(helper, player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void elevatorsSkipOnesWithNoRoomOnTop(GameTestHelper helper) {
        BlockPos bottom = new BlockPos(2, 1, 2);
        BlockPos blocked = new BlockPos(2, 4, 2);
        BlockPos top = new BlockPos(2, 8, 2);
        elevator(helper, bottom, DyeColor.BLUE);
        elevator(helper, blocked, DyeColor.BLUE);
        helper.setBlock(blocked.above(2), Blocks.STONE);
        elevator(helper, top, DyeColor.BLUE);
        ServerPlayer player = standingOn(helper, bottom);
        helper.assertTrue(Elevators.ride(player, true), "rode up");
        assertStandingOn(helper, player, top, "past the one with a ceiling too low");
        done(helper, player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void sneakingOnAnElevatorGoesDown(GameTestHelper helper) {
        BlockPos bottom = new BlockPos(2, 1, 2);
        BlockPos top = new BlockPos(2, 6, 2);
        elevator(helper, bottom, DyeColor.LIME);
        elevator(helper, top, DyeColor.LIME);
        ServerPlayer player = standingOn(helper, top);
        player.setShiftKeyDown(false);
        Elevators.onPlayerTick(new PlayerTickEvent.Post(player));
        assertStandingOn(helper, player, top, "standing still");
        player.setShiftKeyDown(true);
        Elevators.onPlayerTick(new PlayerTickEvent.Post(player));
        assertStandingOn(helper, player, bottom, "down when sneaking starts");
        done(helper, player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void jumpingOnAnElevatorGoesUp(GameTestHelper helper) {
        BlockPos bottom = new BlockPos(2, 1, 2);
        BlockPos top = new BlockPos(2, 6, 2); // the template is five high: keep clear of its top edge
        elevator(helper, bottom, DyeColor.ORANGE);
        elevator(helper, top, DyeColor.ORANGE);
        ServerPlayer player = standingOn(helper, bottom);
        NeoForge.EVENT_BUS.post(new LivingEvent.LivingJumpEvent(player));
        assertStandingOn(helper, player, top, "the jump took the player up");
        done(helper, player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void onlyElevatorsGoAnywhere(GameTestHelper helper) {
        BlockPos stone = new BlockPos(2, 1, 2);
        helper.setBlock(stone, Blocks.STONE);
        elevator(helper, new BlockPos(2, 5, 2), DyeColor.GRAY);
        ServerPlayer player = standingOn(helper, stone);
        helper.assertFalse(Elevators.ride(player, true), "not standing on an elevator");
        BlockPos lone = new BlockPos(4, 1, 4);
        elevator(helper, lone, DyeColor.GRAY);
        ServerPlayer other = standingOn(helper, lone);
        helper.assertFalse(Elevators.ride(other, true), "no elevator above to go to");
        done(helper, player);
        done(helper, other);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 60)
    public static void elevatorsWaitABitBetweenRides(GameTestHelper helper) {
        BlockPos bottom = new BlockPos(2, 1, 2);
        BlockPos top = new BlockPos(2, 6, 2);
        elevator(helper, bottom, DyeColor.PINK);
        elevator(helper, top, DyeColor.PINK);
        ServerPlayer player = standingOn(helper, bottom);
        helper.assertTrue(Elevators.ride(player, true), "first ride");
        helper.assertFalse(Elevators.ride(player, false), "not straight back down");
        helper.runAfterDelay(Elevators.COOLDOWN + 1, () -> {
            helper.assertTrue(Elevators.ride(player, false), "down again after a moment");
            assertStandingOn(helper, player, bottom, "back at the bottom");
            done(helper, player);
            helper.succeed();
        });
    }
}
