package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.entity.SeatEntity;
import com.reiko45.furniture.core.text.RowText;
import com.reiko45.furniture.core.text.TextBlockEntity;
import com.reiko45.furniture.core.text.TextSigns;
import com.reiko45.furniture.school.AbacusBlock;
import com.reiko45.furniture.school.BoardBlock;
import com.reiko45.furniture.school.SchoolBellBlock;
import com.reiko45.furniture.school.SchoolFurniture;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for the classroom and school. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
@SuppressWarnings("removal") // mock server players write on the boards
public class SchoolGameTests {
    /** Three boards facing north at x = 1, 2, 3: the row starts at x = 3 (the viewer's left). */
    private static final List<BlockPos> ROW = List.of(new BlockPos(1, 2, 2), new BlockPos(2, 2, 2), new BlockPos(3, 2, 2));

    private static void place(GameTestHelper helper, List<BlockPos> positions, List<Block> blocks) {
        for (int i = 0; i < positions.size(); i++) {
            helper.setBlock(positions.get(i), blocks.get(i).defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, Direction.NORTH));
        }
        for (BlockPos pos : positions) {
            BlockPos at = helper.absolutePos(pos);
            helper.getLevel().setBlock(at, Block.updateFromNeighbourShapes(helper.getBlockState(pos), helper.getLevel(), at), Block.UPDATE_ALL);
        }
    }

    private static List<String> lines(GameTestHelper helper, BlockPos pos) {
        return ((TextBlockEntity) helper.getBlockEntity(pos)).lines();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void boardsJoinAndTheFirstKeepsTheText(GameTestHelper helper) {
        Block board = SchoolFurniture.BLACKBOARD.get();
        place(helper, ROW, List.of(board, board, board));
        BlockPos first = helper.absolutePos(ROW.get(2));
        helper.assertValueEqual(RowText.owner(helper.getLevel(), helper.absolutePos(ROW.get(0))), first, "the row starts on the viewer's left");
        helper.assertValueEqual(RowText.row(helper.getLevel(), first, RowText.MAX_ROW).size(), 3, "three boards in the row");

        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        BlockPos at = helper.absolutePos(ROW.get(1));
        player.teleportTo(at.getX() + 0.5, at.getY() - 1, at.getZ() - 1.5);
        TextSigns.edit(player, helper.absolutePos(ROW.get(0)), List.of("Today: fractions", "2 + 2 = 4", "Homework p. 12", "a fourth line"));
        helper.assertValueEqual(lines(helper, ROW.get(2)), List.of("Today: fractions", "2 + 2 = 4", "Homework p. 12"),
                "three lines on the first board");
        helper.assertValueEqual(lines(helper, ROW.get(0)), List.of(), "nothing on the others");

        // Wiping out the first board hands the text on to the next one.
        helper.setBlock(ROW.get(2), Blocks.AIR);
        helper.assertValueEqual(lines(helper, ROW.get(1)), List.of("Today: fractions", "2 + 2 = 4", "Homework p. 12"), "text moved along");
        helper.assertBlockProperty(ROW.get(1), RowText.LEFT, false);
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void onlyTheSameKindOfBoardJoins(GameTestHelper helper) {
        place(helper, ROW, List.of(SchoolFurniture.BLACKBOARD.get(), SchoolFurniture.WHITEBOARD.get(), TextSigns.NEON_SIGN.get(DyeColor.RED).get()));
        for (BlockPos pos : ROW) {
            helper.assertBlockProperty(pos, RowText.LEFT, false);
            helper.assertBlockProperty(pos, RowText.RIGHT, false);
        }
        helper.assertTrue(SchoolFurniture.BLACKBOARD.get().textLines() == BoardBlock.LINES
                && SchoolFurniture.WHITEBOARD.get().textColor() != SchoolFurniture.BLACKBOARD.get().textColor(), "chalk and marker");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void schoolBellsRingOnRedstone(GameTestHelper helper) {
        BlockPos bell = new BlockPos(2, 2, 2);
        helper.setBlock(bell, SchoolFurniture.SCHOOL_BELL.get());
        helper.assertBlockProperty(bell, SchoolBellBlock.POWERED, false);
        helper.setBlock(bell.east(), Blocks.REDSTONE_BLOCK);
        helper.assertBlockProperty(bell, SchoolBellBlock.POWERED, true);
        helper.setBlock(bell.east(), Blocks.AIR);
        helper.assertBlockProperty(bell, SchoolBellBlock.POWERED, false);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void abacusBeadsSlide(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, SchoolFurniture.ABACUS.get());
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        for (int step : List.of(1, 2, 3, 0)) {
            helper.useBlock(pos, player);
            helper.assertBlockProperty(pos, AbacusBlock.STEP, step);
        }
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void schoolDesksSeatAPupil(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, SchoolFurniture.SCHOOL_DESK.get(FurnitureWood.SPRUCE).get());
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        helper.useBlock(pos, player);
        helper.assertTrue(player.getVehicle() instanceof SeatEntity, "sitting at the desk");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void desksAndCubbiesStoreThings(GameTestHelper helper) {
        BlockPos desk = new BlockPos(1, 1, 2);
        BlockPos cubby = new BlockPos(3, 1, 2);
        helper.setBlock(desk, SchoolFurniture.TEACHERS_DESK.get(FurnitureWood.OAK).get());
        helper.setBlock(cubby, SchoolFurniture.CUBBY_SHELF.get(DyeColor.YELLOW).get());
        for (BlockPos pos : List.of(desk, cubby)) {
            helper.assertTrue(helper.getBlockEntity(pos) instanceof Container storage && storage.getContainerSize() > 0, "storage inside");
        }
        helper.succeed();
    }
}
