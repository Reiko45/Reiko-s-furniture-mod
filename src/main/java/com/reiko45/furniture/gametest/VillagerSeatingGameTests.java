package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.bathroom.BathroomFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import com.reiko45.furniture.core.entity.SeatEntity;
import com.reiko45.furniture.dining.DiningFurniture;
import com.reiko45.furniture.gym.GymFurniture;
import com.reiko45.furniture.livingroom.LivingRoomFurniture;
import com.reiko45.furniture.villager.FurnitureMaker;
import com.reiko45.furniture.villager.VillagerSeating;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.schedule.Schedule;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for villagers sitting on the mod's furniture. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class VillagerSeatingGameTests {
    private static void floor(GameTestHelper helper) {
        for (int x = 0; x < 8; x++) {
            for (int z = 0; z < 8; z++) {
                helper.setBlock(new BlockPos(x, 0, z), Blocks.STONE);
            }
        }
    }

    private static BlockState chair(Direction facing) {
        return DiningFurniture.DINING_CHAIR.get(FurnitureWood.OAK).get().defaultBlockState().setValue(FurnitureBlock.FACING, facing);
    }

    @GameTest(template = CoreGameTests.EMPTY)
    @SuppressWarnings("removal")
    public static void villagersSitAtSeatHeightAndStandForPlayers(GameTestHelper helper) {
        floor(helper);
        BlockPos chairPos = new BlockPos(3, 1, 3);
        helper.setBlock(chairPos, chair(Direction.NORTH));
        Villager villager = helper.spawn(EntityType.VILLAGER, new BlockPos(3, 1, 1));
        villager.setNoAi(true);
        BlockPos at = helper.absolutePos(chairPos);
        helper.assertTrue(SeatEntity.sit(helper.getLevel(), at, 9 / 16.0, villager), "the villager sits down");
        helper.assertTrue(villager.getVehicle() instanceof SeatEntity, "riding the seat");
        helper.getLevel().getEntitiesOfClass(SeatEntity.class, new net.minecraft.world.phys.AABB(at)).forEach(seat -> seat.positionRider(villager));
        helper.assertTrue(Math.abs(villager.getY() - (at.getY() + 9 / 16.0 - 0.6)) < 0.01, "hips at the seat, not feet: " + villager.getY());
        helper.assertValueEqual(villager.getYRot(), Direction.NORTH.toYRot(), "faces the way the chair faces");

        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        helper.assertTrue(SeatEntity.sit(helper.getLevel(), at, 9 / 16.0, player), "the player takes the seat");
        helper.assertFalse(villager.isPassenger(), "the villager got up");
        helper.assertTrue(player.getVehicle() instanceof SeatEntity, "the player sits");
        helper.assertFalse(SeatEntity.sit(helper.getLevel(), at, 9 / 16.0, villager), "and a villager can't take it from a player");
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 400)
    public static void villagerWalksToAChairAndSits(GameTestHelper helper) {
        floor(helper);
        BlockPos chairPos = new BlockPos(5, 1, 5);
        helper.setBlock(chairPos, chair(Direction.NORTH));
        Villager villager = helper.spawn(EntityType.VILLAGER, new BlockPos(1, 1, 1));
        villager.getBrain().setSchedule(Schedule.EMPTY); // always idle, whatever the time of day
        helper.runAfterDelay(5, () -> helper.assertTrue(VillagerSeating.start(villager, helper.getLevel()), "found the chair"));
        helper.succeedWhen(() -> {
            helper.assertTrue(villager.getVehicle() instanceof SeatEntity, "sitting");
            helper.assertTrue(villager.blockPosition().closerThan(helper.absolutePos(chairPos), 1.5), "on the chair");
        });
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void tablesAndTvsMakeSeatsBetter(GameTestHelper helper) {
        floor(helper);
        BlockPos dining = new BlockPos(1, 1, 1);
        helper.setBlock(dining, chair(Direction.SOUTH));
        helper.setBlock(dining.south(), DiningFurniture.DINING_TABLE.get(FurnitureWood.OAK).get());
        BlockPos lonely = new BlockPos(6, 1, 1);
        helper.setBlock(lonely, chair(Direction.SOUTH));
        helper.assertTrue(VillagerSeating.nextToTable(helper.getLevel(), helper.absolutePos(dining)), "at the table");
        helper.assertFalse(VillagerSeating.nextToTable(helper.getLevel(), helper.absolutePos(lonely)), "no table");

        BlockPos sofa = new BlockPos(3, 1, 1);
        helper.setBlock(sofa, LivingRoomFurniture.SOFA.get(DyeColor.RED).get().defaultBlockState().setValue(FurnitureBlock.FACING, Direction.SOUTH));
        BlockPos tv = new BlockPos(3, 1, 5);
        helper.setBlock(tv, LivingRoomFurniture.TV.get().defaultBlockState().setValue(FurnitureBlock.FACING, Direction.NORTH));
        helper.assertFalse(VillagerSeating.facesLitTv(helper.getLevel(), helper.absolutePos(sofa)), "the TV is off");
        helper.setBlock(tv, helper.getBlockState(tv).setValue(SwitchableFurnitureBlock.LIT, true));
        helper.assertTrue(VillagerSeating.facesLitTv(helper.getLevel(), helper.absolutePos(sofa)), "watching TV");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void onlyChairsBenchesAndSofasCount(GameTestHelper helper) {
        helper.assertTrue(PoiTypes.forState(chair(Direction.NORTH)).map(type -> type.is(FurnitureMaker.SEAT_POI.getKey())).orElse(false),
                "dining chairs are seats");
        helper.assertTrue(PoiTypes.forState(LivingRoomFurniture.SOFA.get(DyeColor.BLUE).get().defaultBlockState()).isPresent(), "sofas too");
        helper.assertFalse(PoiTypes.forState(BathroomFurniture.TOILET.get().defaultBlockState()).isPresent(), "not the toilet");
        helper.assertFalse(PoiTypes.forState(GymFurniture.YOGA_MAT.get(DyeColor.BLUE).get().defaultBlockState()).isPresent(), "not yoga mats");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void turningTheSettingOffStandsVillagersUp(GameTestHelper helper) {
        floor(helper);
        BlockPos chairPos = new BlockPos(3, 1, 3);
        helper.setBlock(chairPos, chair(Direction.NORTH));
        Villager villager = helper.spawn(EntityType.VILLAGER, new BlockPos(3, 1, 1));
        villager.getBrain().setSchedule(Schedule.EMPTY);
        SeatEntity.sit(helper.getLevel(), helper.absolutePos(chairPos), 9 / 16.0, villager);
        VillagerSeating.tick(villager, helper.getLevel(), true);
        helper.assertTrue(villager.isPassenger(), "still sitting");
        VillagerSeating.tick(villager, helper.getLevel(), false);
        helper.assertFalse(villager.isPassenger(), "up again with the setting off");
        helper.succeed();
    }
}
