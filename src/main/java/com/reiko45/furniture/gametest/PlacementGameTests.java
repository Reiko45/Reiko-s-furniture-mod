package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.bedroom.BedroomFurniture;
import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.item.FurnitureBlockItem;
import com.reiko45.furniture.core.placement.PieceLayout;
import com.reiko45.furniture.core.placement.Placement;
import com.reiko45.furniture.decor.DecorFurniture;
import com.reiko45.furniture.greenhouse.GreenhouseFurniture;
import com.reiko45.furniture.holiday.HolidayFurniture;
import com.reiko45.furniture.kids.KidsFurniture;
import com.reiko45.furniture.theater.TheaterFurniture;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for how pieces take up blocks when placed: the layout the preview and blueprints use. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
@SuppressWarnings("removal") // mock server players place the furniture
public class PlacementGameTests {
    /** Properties that say which block of a piece this is and which way it faces. */
    private static final List<Property<?>> SHAPE_PROPERTIES = List.of(BlockStateProperties.HORIZONTAL_FACING,
            BlockStateProperties.DOUBLE_BLOCK_HALF, BlockStateProperties.BED_PART);

    /** Places {@code block} facing {@code facing} at {@code pos} as its item would, and checks the layout matches. */
    private static void checkLayout(GameTestHelper helper, BlockPos pos, Block block, Direction facing) {
        BlockState state = block.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
        BlockPos absolute = helper.absolutePos(pos);
        helper.getLevel().setBlock(absolute, state, Block.UPDATE_ALL);
        block.setPlacedBy(helper.getLevel(), absolute, state, null, new ItemStack(block));
        List<PieceLayout.Part> parts = PieceLayout.parts(absolute, state);
        helper.assertTrue(PieceLayout.isMain(state), block + " is placed by its main block");
        for (PieceLayout.Part part : parts) {
            BlockState placed = helper.getLevel().getBlockState(part.pos());
            helper.assertTrue(placed.is(part.state().getBlock()), block + ": " + part.state().getBlock() + " at " + part.pos()
                    + " but found " + placed);
            for (Property<?> property : SHAPE_PROPERTIES) {
                if (placed.hasProperty(property)) {
                    helper.assertValueEqual(placed.getValue(property), part.state().getValue(property), block + " " + property.getName());
                }
            }
            helper.assertValueEqual(PieceLayout.isMain(placed), part == parts.get(0), block + " main block at " + part.pos());
        }
    }

    /** A click on face {@code face} of the block at {@code relative} (made solid if it is air) with {@code stack}. */
    private static BlockPlaceContext click(GameTestHelper helper, ServerPlayer player, BlockPos relative, Direction face, ItemStack stack) {
        if (helper.getBlockState(relative).isAir()) {
            helper.setBlock(relative, Blocks.STONE); // something solid to click on
        }
        player.setItemInHand(InteractionHand.MAIN_HAND, stack);
        BlockPos clicked = helper.absolutePos(relative);
        Vec3 at = Vec3.atCenterOf(clicked).relative(face, 0.5);
        return new BlockPlaceContext(player, InteractionHand.MAIN_HAND, stack, new BlockHitResult(at, face, clicked, false));
    }

    /** A player standing in a corner, looking south. */
    private static ServerPlayer playerInCorner(GameTestHelper helper) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        BlockPos corner = helper.absolutePos(new BlockPos(7, 1, 0));
        player.moveTo(corner.getX() + 0.5, corner.getY(), corner.getZ() + 0.5, 0.0F, 30.0F);
        return player;
    }

    private static void clearArea(GameTestHelper helper) {
        for (BlockPos pos : BlockPos.betweenClosed(0, 1, 1, 7, 4, 7)) {
            helper.setBlock(pos, Blocks.AIR);
        }
    }

    /** For one piece of every kind and every turn: what the preview shows is exactly what gets placed. */
    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 400)
    public static void turnedPlacementMatchesPreview(GameTestHelper helper) {
        Map<Class<?>, FurnitureBlockItem> kinds = new LinkedHashMap<>();
        for (DeferredBlock<?> holder : FurnitureRegistry.rooms().keySet()) {
            if (holder.get().asItem() instanceof FurnitureBlockItem item) {
                kinds.putIfAbsent(holder.get().getClass(), item);
            }
        }
        ServerPlayer player = playerInCorner(helper);
        int checked = 0;
        for (FurnitureBlockItem item : kinds.values()) {
            for (int turns = 0; turns < 4; turns++) {
                clearArea(helper);
                Placement.setTurn(player, turns);
                BlockPlaceContext context = click(helper, player, new BlockPos(3, 0, 3), Direction.UP, new ItemStack(item));
                FurnitureBlockItem.Preview preview = item.preview(context);
                if (preview == null) {
                    continue; // pieces that only go on walls or ceilings
                }
                boolean placed = item.place(context).consumesAction();
                helper.assertValueEqual(placed, !preview.blocked(), item + " turned " + turns + " placed as the preview said");
                if (!placed) {
                    continue;
                }
                for (PieceLayout.Part part : preview.parts()) {
                    BlockState world = helper.getLevel().getBlockState(part.pos());
                    helper.assertTrue(world.is(part.state().getBlock()), item + " turned " + turns + ": expected " + part.state()
                            + " at " + part.pos() + ", found " + world);
                    for (Property<?> property : SHAPE_PROPERTIES) {
                        if (world.hasProperty(property) && part.state().hasProperty(property)) {
                            helper.assertValueEqual(world.getValue(property), part.state().getValue(property),
                                    item + " turned " + turns + " " + property.getName());
                        }
                    }
                }
                checked++;
            }
        }
        helper.assertTrue(checked > 200, "checked " + checked + " placements");
        clearArea(helper);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void turningTurnsThePlacedPiece(GameTestHelper helper) {
        ServerPlayer player = playerInCorner(helper); // looking south: pieces face north
        FurnitureBlockItem nightstand = (FurnitureBlockItem) BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get().asItem();
        Direction[] expected = {Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST};
        for (int turns = 0; turns < 4; turns++) {
            BlockPos pos = new BlockPos(1 + turns, 0, 3);
            Placement.setTurn(player, turns);
            nightstand.place(click(helper, player, pos, Direction.UP, new ItemStack(nightstand)));
            helper.assertBlockProperty(pos.above(), BlockStateProperties.HORIZONTAL_FACING, expected[turns]);
        }
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void turnedBedChecksTurnedHeadRoom(GameTestHelper helper) {
        ServerPlayer player = playerInCorner(helper);
        FurnitureBlockItem bed = (FurnitureBlockItem) BedroomFurniture.BED.get(FurnitureWood.OAK).get().asItem();
        BlockPos foot = new BlockPos(3, 1, 3);
        // Turned a quarter, the head goes west of the foot (looking south, the head would go south).
        helper.setBlock(foot.west(), Blocks.STONE);
        helper.setBlock(foot.south().below(), Blocks.STONE);
        Placement.setTurn(player, 1);
        BlockPlaceContext blocked = click(helper, player, foot.below(), Direction.UP, new ItemStack(bed));
        helper.assertTrue(bed.preview(blocked).blocked(), "the preview shows the head has no room");
        helper.assertFalse(bed.place(blocked).consumesAction(), "the bed isn't placed");
        Placement.setTurn(player, 0);
        helper.assertTrue(bed.place(click(helper, player, foot.below(), Direction.UP, new ItemStack(bed))).consumesAction(),
                "unturned, the head goes south and there is room");
        helper.assertBlockProperty(foot.south(), BlockStateProperties.BED_PART, net.minecraft.world.level.block.state.properties.BedPart.HEAD);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void wallPiecesIgnoreTheTurn(GameTestHelper helper) {
        ServerPlayer player = playerInCorner(helper);
        BlockPos wall = new BlockPos(3, 2, 3);
        helper.setBlock(wall, Blocks.STONE);
        Placement.setTurn(player, 2);
        FurnitureBlockItem lights = (FurnitureBlockItem) HolidayFurniture.WARM_STRING_LIGHTS.get().asItem();
        lights.place(click(helper, player, wall, Direction.SOUTH, new ItemStack(lights)));
        helper.assertBlockProperty(wall.south(), BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void turnStaysInRange(GameTestHelper helper) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        Placement.setTurn(player, 7);
        helper.assertValueEqual(Placement.turn(player), 3, "turn");
        Placement.setTurn(player, -1);
        helper.assertValueEqual(Placement.turn(player), 3, "turn");
        helper.assertValueEqual(Placement.turn(null), 0, "no player");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void pieceLayoutMatchesPlacement(GameTestHelper helper) {
        checkLayout(helper, new BlockPos(1, 1, 1), BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get(), Direction.NORTH);
        checkLayout(helper, new BlockPos(3, 1, 1), BedroomFurniture.WARDROBE.get(FurnitureWood.OAK).get(), Direction.EAST);
        checkLayout(helper, new BlockPos(5, 1, 1), BedroomFurniture.BED.get(FurnitureWood.OAK).get(), Direction.SOUTH);
        checkLayout(helper, new BlockPos(1, 1, 4), KidsFurniture.BUNK_BED.get(FurnitureWood.BIRCH).get(), Direction.WEST);
        checkLayout(helper, new BlockPos(3, 1, 4), DecorFurniture.FRENCH_DOOR.get(FurnitureWood.OAK).get(), Direction.NORTH);
        checkLayout(helper, new BlockPos(5, 1, 4), GreenhouseFurniture.GARDEN_SHED_CABINET.get(FurnitureWood.SPRUCE).get(), Direction.NORTH);
        checkLayout(helper, new BlockPos(7, 1, 4), HolidayFurniture.CHRISTMAS_TREE.get(), Direction.NORTH);
        checkLayout(helper, new BlockPos(5, 1, 7), TheaterFurniture.PROJECTOR_SCREEN.get(), Direction.NORTH);
        helper.succeed();
    }
}
