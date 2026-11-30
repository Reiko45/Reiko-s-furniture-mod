package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.FurnitureTags;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.entity.SeatEntity;
import com.reiko45.furniture.core.lighting.Lighting;
import com.reiko45.furniture.harbor.HarborFurniture;
import com.reiko45.furniture.harbor.PortholeBlock;
import com.reiko45.furniture.library.GlobeBlock;
import com.reiko45.furniture.office.SafeBlockEntity;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for the ship cabin and harbor. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class HarborGameTests {
    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 400)
    public static void shipsWheelsSpinAndStop(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, HarborFurniture.SHIPS_WHEEL.get(FurnitureWood.SPRUCE).get());
        helper.useBlock(pos, helper.makeMockPlayer(GameType.SURVIVAL));
        helper.assertBlockProperty(pos, GlobeBlock.SPEED, 3);
        helper.startSequence()
                .thenExecuteAfter(3, () -> helper.assertFalse(helper.getBlockState(pos).getValue(GlobeBlock.ANGLE) == 0, "it turned"))
                .thenWaitUntil(() -> helper.assertBlockProperty(pos, GlobeBlock.SPEED, 0))
                .thenSucceed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void treasureChestsOnlyOpenForTheirOwner(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, HarborFurniture.TREASURE_CHEST.get());
        helper.assertTrue(helper.getBlockEntity(pos) instanceof SafeBlockEntity, "a safe inside");
        SafeBlockEntity chest = helper.getBlockEntity(pos);
        Player owner = helper.makeMockPlayer(GameType.SURVIVAL);
        Player stranger = helper.makeMockPlayer(GameType.SURVIVAL);
        HarborFurniture.TREASURE_CHEST.get().setPlacedBy(helper.getLevel(), helper.absolutePos(pos), helper.getBlockState(pos), owner,
                new ItemStack(HarborFurniture.TREASURE_CHEST.get()));
        helper.assertTrue(chest.canAccess(owner), "the owner can open it");
        helper.assertFalse(chest.canAccess(stranger), "others can't");
        helper.assertValueEqual(chest.getContainerSize(), 27, "three rows of loot");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void portholesSwingOpen(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, HarborFurniture.PORTHOLE.get());
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        helper.useBlock(pos, player);
        helper.assertBlockProperty(pos, PortholeBlock.OPEN, true);
        helper.useBlock(pos, player);
        helper.assertBlockProperty(pos, PortholeBlock.OPEN, false);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void shipLanternsAreLamps(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, HarborFurniture.SHIP_LANTERN.get());
        BlockState state = helper.getBlockState(pos);
        helper.assertTrue(state.is(FurnitureTags.LAMPS) && Lighting.isLamp(state), "switches, panels and timers can work it");
        Lighting.toggle(helper.getLevel(), List.of(helper.absolutePos(pos)));
        helper.assertTrue(helper.getBlockState(pos).getLightEmission() > 0, "lit");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void captainsChairsSeatTheCaptain(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, HarborFurniture.CAPTAINS_CHAIR.get(FurnitureWood.DARK_OAK).get());
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        helper.useBlock(pos, player);
        helper.assertTrue(player.getVehicle() instanceof SeatEntity, "sitting in the chair");
        helper.succeed();
    }
}
