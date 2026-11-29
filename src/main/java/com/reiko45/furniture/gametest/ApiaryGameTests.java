package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.apiary.ApiaryFurniture;
import com.reiko45.furniture.apiary.HoneyShelfBlock;
import com.reiko45.furniture.core.FurnitureTags;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.lighting.Lighting;
import com.reiko45.furniture.greenhouse.PlantHolderBlock;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.PoiTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for the apiary and candle shop. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class ApiaryGameTests {
    private static void feed(GameTestHelper helper, BlockPos pos, Player player, ItemStack... ingredients) {
        for (ItemStack ingredient : ingredients) {
            player.setItemInHand(InteractionHand.MAIN_HAND, ingredient);
            helper.useBlock(pos, player);
        }
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void hiveBoxesAreHomesForBees(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, ApiaryFurniture.HIVE_BOX.get(FurnitureWood.CHERRY).get());
        helper.assertTrue(helper.getBlockState(pos).is(BlockTags.BEEHIVES), "a beehive to the bees");
        BlockPos at = helper.absolutePos(pos);
        boolean home = helper.getLevel().getPoiManager().getInRange(type -> type.is(PoiTypeTags.BEE_HOME), at, 2, PoiManager.Occupancy.ANY)
                .anyMatch(poi -> poi.getPos().equals(at));
        helper.assertTrue(home, "bees looking for a home find it");
        BeehiveBlockEntity hive = helper.getBlockEntity(pos);
        Bee bee = helper.spawn(EntityType.BEE, pos.above(2));
        hive.addOccupant(bee);
        helper.assertValueEqual(hive.getOccupantCount(), 1, "a bee moved in");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void fullHiveBoxesFillBottles(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        BlockState full = ApiaryFurniture.HIVE_BOX.get(FurnitureWood.OAK).get().defaultBlockState()
                .setValue(BeehiveBlock.HONEY_LEVEL, BeehiveBlock.MAX_HONEY_LEVELS);
        helper.setBlock(pos, full);
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.GLASS_BOTTLE));
        helper.useBlock(pos, player);
        helper.assertTrue(player.getInventory().countItem(Items.HONEY_BOTTLE) == 1, "a bottle of honey");
        helper.assertBlockProperty(pos, BeehiveBlock.HONEY_LEVEL, 0);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 300)
    public static void theExtractorSpinsHoneyFromHoneycomb(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, ApiaryFurniture.HONEY_EXTRACTOR.get());
        feed(helper, pos, helper.makeMockPlayer(GameType.SURVIVAL), new ItemStack(Items.HONEYCOMB), new ItemStack(Items.HONEYCOMB),
                new ItemStack(Items.GLASS_BOTTLE));
        helper.succeedWhen(() -> helper.assertItemEntityPresent(Items.HONEY_BOTTLE, pos, 2.0));
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 300)
    public static void theCandleMakerDipsCandles(GameTestHelper helper) {
        BlockPos plain = new BlockPos(1, 1, 2);
        BlockPos colored = new BlockPos(5, 1, 2);
        helper.setBlock(plain, ApiaryFurniture.CANDLE_MAKER.get());
        helper.setBlock(colored, ApiaryFurniture.CANDLE_MAKER.get());
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        feed(helper, plain, player, new ItemStack(Items.HONEYCOMB), new ItemStack(Items.HONEYCOMB), new ItemStack(Items.STRING));
        feed(helper, colored, player, new ItemStack(Items.HONEYCOMB), new ItemStack(Items.STRING), new ItemStack(Items.RED_DYE));
        helper.succeedWhen(() -> {
            helper.assertItemEntityPresent(Items.CANDLE, plain, 1.5);
            helper.assertItemEntityPresent(Items.RED_CANDLE, colored, 1.5);
        });
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void shelvesAndCartsHoldTheRightThings(GameTestHelper helper) {
        HoneyShelfBlock shelf = ApiaryFurniture.HONEY_SHELF.get(FurnitureWood.OAK).get();
        for (ItemStack stack : List.of(new ItemStack(Items.HONEY_BOTTLE), new ItemStack(Items.HONEYCOMB), new ItemStack(Items.CANDLE),
                new ItemStack(Items.BLUE_CANDLE))) {
            helper.assertTrue(shelf.accepts(stack), "the shelf takes " + stack);
        }
        helper.assertFalse(shelf.accepts(new ItemStack(Items.STICK)), "not sticks");
        PlantHolderBlock cart = ApiaryFurniture.FLOWER_CART.get(FurnitureWood.OAK).get();
        helper.assertTrue(cart.accepts(new ItemStack(Items.POPPY)), "flowers in the cart");
        helper.assertFalse(cart.accepts(new ItemStack(Items.STICK)), "not sticks");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void candelabrasAreLamps(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, ApiaryFurniture.CANDELABRA.get());
        BlockState state = helper.getBlockState(pos);
        helper.assertTrue(state.is(FurnitureTags.LAMPS) && Lighting.isLamp(state), "switches, panels and timers can work it");
        Lighting.toggle(helper.getLevel(), List.of(helper.absolutePos(pos)));
        helper.assertTrue(helper.getBlockState(pos).getLightEmission() > 0, "lit");
        helper.succeed();
    }
}
