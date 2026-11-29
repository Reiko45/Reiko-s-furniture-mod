package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.camping.CampingFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.block.FurnitureBedBlock;
import com.reiko45.furniture.core.blockentity.FurnitureStorageBlockEntity;
import com.reiko45.furniture.core.lighting.Lighting;
import com.reiko45.furniture.kitchen.StoveBlockEntity;
import com.reiko45.furniture.outdoor.GrillBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for camping and the cabin. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class CampingGameTests {
    @GameTest(template = CoreGameTests.EMPTY)
    public static void tentsAreBedsThatKeepTheirColor(GameTestHelper helper) {
        BlockPos foot = new BlockPos(2, 1, 2);
        Block tent = CampingFurniture.TENT.get(DyeColor.GREEN).get();
        BlockState state = tent.defaultBlockState().setValue(BedBlock.FACING, Direction.NORTH);
        helper.getLevel().setBlock(helper.absolutePos(foot), state, Block.UPDATE_ALL);
        tent.setPlacedBy(helper.getLevel(), helper.absolutePos(foot), state, null, new ItemStack(tent));
        helper.assertBlockProperty(foot.north(), BedBlock.PART, BedPart.HEAD);
        helper.assertBlockProperty(foot, FurnitureBedBlock.COLOR, DyeColor.GREEN);
        helper.assertTrue(helper.getBlockState(foot).isBed(helper.getLevel(), helper.absolutePos(foot), null), "you can sleep in it");

        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.RED_DYE));
        helper.useBlock(foot, player);
        helper.assertBlockProperty(foot, FurnitureBedBlock.COLOR, DyeColor.GREEN);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void cabinPiecesWorkLikeTheirKitchenAndGardenCousins(GameTestHelper helper) {
        BlockPos grill = new BlockPos(1, 1, 1);
        helper.setBlock(grill, CampingFurniture.CAMPFIRE_GRILL.get());
        helper.assertTrue(helper.getBlockEntity(grill) instanceof GrillBlockEntity, "the campfire grill cooks like the grill");
        BlockPos stove = new BlockPos(3, 1, 1);
        helper.setBlock(stove, CampingFurniture.WOOD_STOVE.get());
        helper.assertTrue(helper.getBlockEntity(stove) instanceof StoveBlockEntity, "the wood stove works like the stove");

        BlockPos cooler = new BlockPos(5, 1, 1);
        helper.setBlock(cooler, CampingFurniture.COOLER.get(DyeColor.BLUE).get());
        FurnitureStorageBlockEntity box = helper.getBlockEntity(cooler);
        helper.assertValueEqual(box.getContainerSize(), 9, "one row");

        helper.assertTrue(Lighting.isLamp(CampingFurniture.LANTERN_POST.get(FurnitureWood.SPRUCE).get().defaultBlockState()),
                "a light switch can work the lantern post");
        helper.succeed();
    }
}
