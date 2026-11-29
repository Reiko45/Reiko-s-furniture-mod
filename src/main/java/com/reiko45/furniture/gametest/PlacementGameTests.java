package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.bedroom.BedroomFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.placement.PieceLayout;
import com.reiko45.furniture.decor.DecorFurniture;
import com.reiko45.furniture.greenhouse.GreenhouseFurniture;
import com.reiko45.furniture.holiday.HolidayFurniture;
import com.reiko45.furniture.kids.KidsFurniture;
import com.reiko45.furniture.theater.TheaterFurniture;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for how pieces take up blocks when placed: the layout the preview and blueprints use. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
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
