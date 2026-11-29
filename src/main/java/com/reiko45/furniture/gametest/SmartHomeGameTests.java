package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.bedroom.BedroomFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import com.reiko45.furniture.core.block.TallBlockHelper;
import com.reiko45.furniture.core.lighting.Lighting;
import com.reiko45.furniture.core.smarthome.ControlPanelBlock;
import com.reiko45.furniture.core.smarthome.ControlPanelBlockEntity;
import com.reiko45.furniture.core.smarthome.Devices;
import com.reiko45.furniture.core.smarthome.LampTimerBlock;
import com.reiko45.furniture.core.smarthome.LampTimerBlockEntity;
import com.reiko45.furniture.core.smarthome.MotionSensorBlock;
import com.reiko45.furniture.core.smarthome.MotionSensorBlockEntity;
import com.reiko45.furniture.core.smarthome.SmartHome;
import com.reiko45.furniture.livingroom.CurtainBlock;
import com.reiko45.furniture.livingroom.LivingRoomFurniture;
import com.reiko45.furniture.livingroom.TvBlock;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for the control panel, lamp timer and motion sensor. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class SmartHomeGameTests {
    private static final BlockPos TV = new BlockPos(1, 1, 1);
    private static final BlockPos FLOOR_LAMP = new BlockPos(3, 1, 1);
    private static final BlockPos CURTAIN = new BlockPos(5, 1, 1);
    private static final BlockPos TABLE_LAMP = new BlockPos(1, 1, 4);

    private static void livingRoom(GameTestHelper helper) {
        helper.setBlock(TV, LivingRoomFurniture.TV.get());
        BlockState floorLamp = LivingRoomFurniture.FLOOR_LAMP.get(FurnitureWood.OAK).get().defaultBlockState();
        helper.setBlock(FLOOR_LAMP, floorLamp);
        helper.setBlock(FLOOR_LAMP.above(), floorLamp.setValue(TallBlockHelper.HALF, DoubleBlockHalf.UPPER));
        helper.setBlock(CURTAIN, LivingRoomFurniture.CURTAINS.get(DyeColor.RED).get());
        helper.setBlock(TABLE_LAMP, BedroomFurniture.TABLE_LAMP.get(FurnitureWood.OAK).get());
    }

    private static List<BlockPos> devices(GameTestHelper helper) {
        return List.of(helper.absolutePos(TV), helper.absolutePos(FLOOR_LAMP), helper.absolutePos(CURTAIN), helper.absolutePos(TABLE_LAMP));
    }

    private static boolean lit(GameTestHelper helper, BlockPos pos) {
        return helper.getBlockState(pos).getValue(SwitchableFurnitureBlock.LIT);
    }

    private static boolean open(GameTestHelper helper, BlockPos pos) {
        return helper.getBlockState(pos).getValue(CurtainBlock.OPEN);
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void scenesSetEveryKindOfDevice(GameTestHelper helper) {
        livingRoom(helper);
        List<BlockPos> devices = devices(helper);
        Devices.apply(helper.getLevel(), devices, Devices.Action.LIGHTS_ON);
        helper.assertTrue(lit(helper, FLOOR_LAMP) && lit(helper, FLOOR_LAMP.above()) && lit(helper, TABLE_LAMP), "both halves of the floor lamp");
        helper.assertFalse(lit(helper, TV), "the TV is not a light");

        Devices.apply(helper.getLevel(), devices, Devices.Action.MOVIE_NIGHT);
        helper.assertTrue(lit(helper, TV), "TV on for the movie");
        helper.assertValueEqual(helper.getBlockState(TV).getValue(TvBlock.CHANNEL), 1, "channel 1");
        helper.assertFalse(lit(helper, FLOOR_LAMP) || lit(helper, FLOOR_LAMP.above()) || lit(helper, TABLE_LAMP), "lights off");
        helper.assertFalse(open(helper, CURTAIN), "curtains closed");

        Devices.apply(helper.getLevel(), devices, Devices.Action.GOOD_MORNING);
        helper.assertTrue(open(helper, CURTAIN), "curtains open in the morning");
        helper.assertTrue(lit(helper, TV), "the morning scene leaves the TV alone");

        Devices.apply(helper.getLevel(), devices, Devices.Action.ALL_OFF);
        helper.assertFalse(lit(helper, TV), "all off");
        helper.assertTrue(open(helper, CURTAIN), "all off leaves the curtains");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    @SuppressWarnings("removal")
    public static void panelOnlyWorksWithinReach(GameTestHelper helper) {
        livingRoom(helper);
        BlockPos panelPos = new BlockPos(4, 2, 4);
        helper.setBlock(panelPos.below(), Blocks.STONE);
        helper.setBlock(panelPos, SmartHome.CONTROL_PANEL.get());
        ControlPanelBlockEntity panel = helper.getBlockEntity(panelPos);
        panel.setDevices(devices(helper));
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        BlockPos absolute = helper.absolutePos(panelPos);
        player.teleportTo(absolute.getX() + 40.5, absolute.getY(), absolute.getZ() + 0.5);
        ControlPanelBlock.press(player, absolute, Devices.Action.LIGHTS_ON);
        helper.assertFalse(lit(helper, TABLE_LAMP), "too far away to press the panel");
        player.teleportTo(absolute.getX() + 1.5, absolute.getY(), absolute.getZ() + 0.5);
        ControlPanelBlock.press(player, absolute, Devices.Action.LIGHTS_ON);
        helper.assertTrue(lit(helper, TABLE_LAMP), "pressed from close by");
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void timerFollowsTheHours(GameTestHelper helper) {
        BlockPos lamp = new BlockPos(1, 1, 1);
        BlockPos blinds = new BlockPos(3, 1, 1);
        BlockPos timerPos = new BlockPos(5, 1, 3);
        helper.setBlock(lamp, BedroomFurniture.TABLE_LAMP.get(FurnitureWood.OAK).get());
        helper.setBlock(blinds, LivingRoomFurniture.BLINDS.get(DyeColor.WHITE).get().defaultBlockState()
                .setValue(CurtainBlock.OPEN, true));
        helper.setBlock(timerPos, SmartHome.LAMP_TIMER.get());
        LampTimerBlockEntity timer = helper.getBlockEntity(timerPos);
        timer.setDevices(List.of(helper.absolutePos(lamp), helper.absolutePos(blinds)));
        BlockPos at = helper.absolutePos(timerPos);

        timer.update(helper.getLevel(), at, helper.getBlockState(timerPos), 12);
        helper.assertFalse(lit(helper, lamp), "off at noon");
        helper.assertTrue(open(helper, blinds), "blinds open at noon");
        timer.update(helper.getLevel(), at, helper.getBlockState(timerPos), 18);
        helper.assertTrue(lit(helper, lamp), "on at 18:00");
        helper.assertFalse(open(helper, blinds), "blinds close at 18:00");
        helper.assertBlockProperty(timerPos, LampTimerBlock.ACTIVE, true);

        // Switching the lamp off by hand sticks until the next change of hour window.
        helper.setBlock(lamp, helper.getBlockState(lamp).setValue(SwitchableFurnitureBlock.LIT, false));
        timer.update(helper.getLevel(), at, helper.getBlockState(timerPos), 23);
        helper.assertFalse(lit(helper, lamp), "manual switching is left alone");
        timer.update(helper.getLevel(), at, helper.getBlockState(timerPos), 6);
        helper.assertTrue(open(helper, blinds), "blinds open at 06:00");
        helper.assertBlockProperty(timerPos, LampTimerBlock.ACTIVE, false);

        helper.assertTrue(LampTimerBlockEntity.inWindow(2, 18, 6) && !LampTimerBlockEntity.inWindow(6, 18, 6)
                && LampTimerBlockEntity.inWindow(9, 8, 17) && !LampTimerBlockEntity.inWindow(5, 5, 5), "windows wrap past midnight");
        helper.assertValueEqual(LampTimerBlockEntity.hour(12000), 18, "day time 12000 is 18:00");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    @SuppressWarnings("removal")
    public static void motionSensorSeesPlayersAndTimesOut(GameTestHelper helper) {
        BlockPos lamp = new BlockPos(1, 1, 1);
        BlockPos sensorPos = new BlockPos(4, 2, 4);
        helper.setBlock(lamp, BedroomFurniture.TABLE_LAMP.get(FurnitureWood.OAK).get());
        helper.setBlock(sensorPos.relative(Direction.SOUTH), Blocks.STONE);
        helper.setBlock(sensorPos, SmartHome.MOTION_SENSOR.get().defaultBlockState().setValue(MotionSensorBlock.FACING, Direction.NORTH));
        MotionSensorBlockEntity sensor = helper.getBlockEntity(sensorPos);
        sensor.setDevices(List.of(helper.absolutePos(lamp)));
        BlockPos at = helper.absolutePos(sensorPos);

        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        player.teleportTo(at.getX() + 0.5, at.getY() - 1, at.getZ() - 1.5);
        sensor.update(helper.getLevel(), at, helper.getBlockState(sensorPos), 1000);
        helper.assertBlockProperty(sensorPos, MotionSensorBlock.POWERED, true);
        helper.assertTrue(lit(helper, lamp), "lamp on when someone is near");
        helper.assertValueEqual(helper.getLevel().getSignal(at, Direction.NORTH), 15, "redstone signal");
        helper.assertTrue(helper.getLevel().hasNeighborSignal(at.relative(Direction.SOUTH)), "it powers the block it is fixed to");

        player.teleportTo(at.getX() + 30, at.getY(), at.getZ());
        sensor.update(helper.getLevel(), at, helper.getBlockState(sensorPos), 1000 + MotionSensorBlockEntity.STAY_ON - 10);
        helper.assertTrue(lit(helper, lamp), "stays on for a while");
        sensor.update(helper.getLevel(), at, helper.getBlockState(sensorPos), 1000 + MotionSensorBlockEntity.STAY_ON);
        helper.assertFalse(lit(helper, lamp), "off once nobody was seen for ten seconds");
        helper.assertBlockProperty(sensorPos, MotionSensorBlock.POWERED, false);
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void devicesOutOfReachAreLeftOut(GameTestHelper helper) {
        BlockPos panelPos = new BlockPos(1, 1, 1);
        helper.setBlock(panelPos, SmartHome.CONTROL_PANEL.get());
        ControlPanelBlockEntity panel = helper.getBlockEntity(panelPos);
        BlockPos near = helper.absolutePos(new BlockPos(3, 1, 3));
        BlockPos far = helper.absolutePos(panelPos).offset(Lighting.MAX_DISTANCE + 5, 0, 0);
        helper.assertValueEqual(panel.setDevices(List.of(near, far)), 1, "one too far");
        helper.assertValueEqual(panel.devices(), List.of(near), "only the near one is kept");
        helper.assertFalse(Devices.set(helper.getLevel(), new BlockPos(29_000_000, 64, 29_000_000), true), "unloaded devices are skipped");
        helper.assertTrue(Devices.isDevice(LivingRoomFurniture.TV.get().defaultBlockState()), "the TV is a device");
        helper.assertTrue(Devices.isDevice(LivingRoomFurniture.BLINDS.get(DyeColor.RED).get().defaultBlockState()), "blinds are");
        helper.assertFalse(Devices.isTimed(LivingRoomFurniture.TV.get().defaultBlockState()), "timers don't work the TV");
        helper.assertFalse(Devices.isDevice(Blocks.STONE.defaultBlockState()), "stone isn't");
        helper.succeed();
    }
}
