package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import com.reiko45.furniture.core.repaint.Repaint;
import com.reiko45.furniture.core.text.NeonSignBlock;
import com.reiko45.furniture.core.text.TextBlockEntity;
import com.reiko45.furniture.core.text.TextSigns;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for neon signs, doormats, house number plates and shop signs. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
@SuppressWarnings("removal") // mock server players write on the signs
public class TextSignGameTests {
    /** Three red signs facing north at x = 1, 2, 3: the row starts at x = 3 (the viewer's left). */
    private static final List<BlockPos> ROW = List.of(new BlockPos(1, 2, 2), new BlockPos(2, 2, 2), new BlockPos(3, 2, 2));

    private static void placeRow(GameTestHelper helper, DyeColor color) {
        BlockState sign = TextSigns.NEON_SIGN.get(color).get().defaultBlockState().setValue(NeonSignBlock.FACING, Direction.NORTH);
        for (BlockPos pos : ROW) {
            helper.setBlock(pos, sign);
        }
        for (BlockPos pos : ROW) {
            BlockPos at = helper.absolutePos(pos);
            helper.getLevel().setBlock(at, Block.updateFromNeighbourShapes(helper.getBlockState(pos), helper.getLevel(), at), Block.UPDATE_ALL);
        }
    }

    private static ServerPlayer writer(GameTestHelper helper, BlockPos near) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        BlockPos at = helper.absolutePos(near);
        player.teleportTo(at.getX() + 0.5, at.getY() - 1, at.getZ() - 1.5);
        return player;
    }

    private static List<String> lines(GameTestHelper helper, BlockPos pos) {
        return ((TextBlockEntity) helper.getBlockEntity(pos)).lines();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void neonSignsJoinAndTheFirstKeepsTheText(GameTestHelper helper) {
        placeRow(helper, DyeColor.RED);
        BlockPos first = helper.absolutePos(ROW.get(2));
        helper.assertValueEqual(NeonSignBlock.owner(helper.getLevel(), helper.absolutePos(ROW.get(0))), first, "the row starts on the viewer's left");
        helper.assertValueEqual(NeonSignBlock.row(helper.getLevel(), first, NeonSignBlock.MAX_ROW).size(), 3, "three signs in the row");

        ServerPlayer player = writer(helper, ROW.get(1));
        TextSigns.edit(player, helper.absolutePos(ROW.get(0)), List.of("OPEN 24/7", "  Reiko's Diner  ", "third line is dropped"));
        helper.assertValueEqual(lines(helper, ROW.get(2)), List.of("OPEN 24/7", "Reiko's Diner"), "text on the first sign");
        helper.assertValueEqual(lines(helper, ROW.get(0)), List.of(), "nothing on the others");

        // Breaking the first sign hands its text to the next one, which now starts the row.
        helper.setBlock(ROW.get(2), Blocks.AIR);
        helper.assertValueEqual(lines(helper, ROW.get(1)), List.of("OPEN 24/7", "Reiko's Diner"), "text moved along");
        helper.assertBlockProperty(ROW.get(1), NeonSignBlock.LEFT, false);
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void dyeingRecolorsTheWholeRowAndKeepsTheText(GameTestHelper helper) {
        placeRow(helper, DyeColor.RED);
        ServerPlayer player = writer(helper, ROW.get(1));
        TextSigns.edit(player, helper.absolutePos(ROW.get(1)), List.of("Bar"));
        Repaint.apply(helper.getLevel(), helper.absolutePos(ROW.get(0)), TextSigns.NEON_SIGN.get(DyeColor.BLUE).get());
        for (BlockPos pos : ROW) {
            helper.assertBlockPresent(TextSigns.NEON_SIGN.get(DyeColor.BLUE).get(), pos);
        }
        helper.assertValueEqual(lines(helper, ROW.get(2)), List.of("Bar"), "text kept");
        helper.assertBlockProperty(ROW.get(1), NeonSignBlock.LEFT, true);
        helper.assertBlockProperty(ROW.get(1), NeonSignBlock.RIGHT, true);
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void redstoneSwitchesTheWholeRow(GameTestHelper helper) {
        placeRow(helper, DyeColor.LIME);
        helper.setBlock(ROW.get(0).below(), Blocks.REDSTONE_BLOCK);
        for (BlockPos pos : ROW) {
            helper.assertBlockProperty(pos, SwitchableFurnitureBlock.LIT, true);
        }
        helper.setBlock(ROW.get(0).below(), Blocks.AIR);
        for (BlockPos pos : ROW) {
            helper.assertBlockProperty(pos, SwitchableFurnitureBlock.LIT, false);
        }
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void textIsCheckedOnTheServer(GameTestHelper helper) {
        BlockPos mat = new BlockPos(2, 1, 2);
        BlockPos plate = new BlockPos(4, 2, 2);
        BlockPos sign = new BlockPos(6, 2, 2);
        helper.setBlock(mat, TextSigns.DOORMAT.get(DyeColor.BROWN).get());
        helper.setBlock(plate, TextSigns.HOUSE_NUMBER_PLATE.get());
        helper.setBlock(sign, TextSigns.SHOP_SIGN.get(FurnitureWood.SPRUCE).get());
        ServerPlayer player = writer(helper, plate);
        TextSigns.edit(player, helper.absolutePos(mat), List.of("WELCOME HOME, FRIENDS", "second"));
        helper.assertValueEqual(lines(helper, mat), List.of("WELCOME HOME, FR"), "one line of up to 16 letters");
        TextSigns.edit(player, helper.absolutePos(plate), List.of("1234567"));
        helper.assertValueEqual(lines(helper, plate), List.of("123456"), "up to 6 on the plate");
        TextSigns.edit(player, helper.absolutePos(sign), List.of("Bakery", "Open"));
        helper.assertValueEqual(lines(helper, sign), List.of("Bakery", "Open"), "two lines on the shop sign");

        player.teleportTo(player.getX() + 30, player.getY(), player.getZ());
        TextSigns.edit(player, helper.absolutePos(sign), List.of("Too far"));
        helper.assertValueEqual(lines(helper, sign), List.of("Bakery", "Open"), "too far away to write");
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }
}
