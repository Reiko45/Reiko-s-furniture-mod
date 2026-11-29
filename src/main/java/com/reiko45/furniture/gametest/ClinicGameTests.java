package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.clinic.ClinicFurniture;
import com.reiko45.furniture.core.FurnitureTags;
import com.reiko45.furniture.core.block.TallBlockHelper;
import com.reiko45.furniture.core.entity.SeatEntity;
import com.reiko45.furniture.core.lighting.Lighting;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for the clinic. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
@SuppressWarnings("removal") // mock server players lie in the beds
public class ClinicGameTests {
    private static void tick(ServerPlayer player) {
        ClinicFurniture.onPlayerTick(new PlayerTickEvent.Post(player));
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void medicalBedsHealHurtPatients(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, ClinicFurniture.MEDICAL_BED.get(DyeColor.LIGHT_BLUE).get());
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        helper.useBlock(pos, player);
        helper.assertTrue(player.getVehicle() instanceof SeatEntity && ClinicFurniture.inMedicalBed(player), "sitting up in bed");

        tick(player);
        helper.assertFalse(player.hasEffect(MobEffects.REGENERATION), "nothing for a healthy patient");
        player.setHealth(8);
        tick(player);
        helper.assertTrue(player.hasEffect(MobEffects.REGENERATION), "a hurt patient gets better");
        helper.assertValueEqual(player.getEffect(MobEffects.REGENERATION).getAmplifier(), 0, "Regeneration I");

        // Getting up ends the care: no more top-ups.
        player.stopRiding();
        player.removeAllEffects();
        tick(player);
        helper.assertFalse(player.hasEffect(MobEffects.REGENERATION), "nothing out of bed");
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void wheelchairsAreSeatsButNotBeds(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, ClinicFurniture.WHEELCHAIR.get());
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        helper.useBlock(pos, player);
        helper.assertTrue(player.getVehicle() instanceof SeatEntity, "sitting in the wheelchair");
        player.setHealth(8);
        tick(player);
        helper.assertFalse(ClinicFurniture.inMedicalBed(player) || player.hasEffect(MobEffects.REGENERATION), "no healing in a wheelchair");
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void villagersLeaveMedicalBedsToPatients(GameTestHelper helper) {
        helper.assertFalse(ClinicFurniture.MEDICAL_BED.get(DyeColor.WHITE).get().villagersSit(), "for patients only");
        helper.assertTrue(ClinicFurniture.WHEELCHAIR.get().villagersSit(), "anyone may sit in a wheelchair");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void xrayLightboxesAreLamps(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, ClinicFurniture.XRAY_LIGHTBOX.get());
        BlockState state = helper.getBlockState(pos);
        helper.assertTrue(state.is(FurnitureTags.LAMPS) && Lighting.isLamp(state), "switches, panels and timers can work it");
        Lighting.toggle(helper.getLevel(), List.of(helper.absolutePos(pos)));
        helper.assertTrue(helper.getBlockState(pos).getLightEmission() > 0, "the film lights up");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void screensAndIvStandsAreTwoTall(GameTestHelper helper) {
        BlockPos screen = new BlockPos(1, 1, 2);
        BlockPos stand = new BlockPos(4, 1, 2);
        for (var entry : List.of(java.util.Map.entry(screen, (Block) ClinicFurniture.PRIVACY_SCREEN.get(DyeColor.GREEN).get()),
                java.util.Map.entry(stand, (Block) ClinicFurniture.IV_STAND.get()))) {
            BlockPos pos = entry.getKey();
            Block block = entry.getValue();
            helper.setBlock(pos, block);
            block.setPlacedBy(helper.getLevel(), helper.absolutePos(pos), helper.getBlockState(pos), null, new ItemStack(block));
            helper.assertBlockPresent(block, pos.above());
            helper.assertBlockProperty(pos.above(), TallBlockHelper.HALF, DoubleBlockHalf.UPPER);
        }
        // Breaking the bottom takes the top with it.
        helper.setBlock(screen, Blocks.AIR);
        helper.assertBlockNotPresent(ClinicFurniture.PRIVACY_SCREEN.get(DyeColor.GREEN).get(), screen.above());
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void firstAidCabinetsStoreSupplies(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, ClinicFurniture.FIRST_AID_CABINET.get());
        helper.assertTrue(helper.getBlockEntity(pos) instanceof Container cabinet && cabinet.getContainerSize() == 9, "one row of storage");
        helper.succeed();
    }
}
