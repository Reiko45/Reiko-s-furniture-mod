package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import net.minecraft.core.BlockPos;
import com.reiko45.furniture.core.entity.SeatEntity;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.bedroom.BedroomFurniture;
import com.reiko45.furniture.livingroom.LivingRoomFurniture;
import com.reiko45.furniture.pets.NapOnFurnitureGoal;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import com.reiko45.furniture.core.display.DisplayBlockEntity;
import com.reiko45.furniture.pets.PetFurniture;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/** Tests for the pet corner. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class PetGameTests {
    private static void floor(GameTestHelper helper) {
        for (int x = 0; x < 8; x++) {
            for (int z = 0; z < 8; z++) {
                helper.setBlock(new BlockPos(x, 0, z), Blocks.STONE);
            }
        }
    }

    private static Wolf tamedWolf(GameTestHelper helper, BlockPos pos) {
        Wolf wolf = helper.spawn(EntityType.WOLF, pos);
        wolf.setTame(true, true);
        return wolf;
    }

    /** A wolf tamed by a player standing nearby (a tamed wolf whose owner isn't around just sits). */
    private static Wolf ownedWolf(GameTestHelper helper, BlockPos pos, ServerPlayer owner) {
        owner.moveTo(helper.absoluteVec(Vec3.atBottomCenterOf(pos)));
        Wolf wolf = helper.spawn(EntityType.WOLF, pos);
        wolf.tame(owner);
        return wolf;
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void feedingBowlHoldsAStackOfFood(GameTestHelper helper) {
        BlockPos pos = new BlockPos(1, 1, 1);
        helper.setBlock(pos, PetFurniture.FEEDING_BOWL.get(DyeColor.RED).get());
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.DIRT, 4));
        helper.useBlock(pos, player);
        DisplayBlockEntity bowl = helper.getBlockEntity(pos);
        helper.assertTrue(bowl.isEmpty(), "dirt isn't pet food");

        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.BEEF, 20));
        for (int i = 0; i < 20; i++) {
            helper.useBlock(pos, player);
        }
        helper.assertValueEqual(bowl.getItems().get(0).getCount(), 16, "the bowl holds 16");
        helper.assertValueEqual(player.getMainHandItem().getCount(), 4, "four beef left over");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 200)
    public static void hurtPetsEatFromTheBowl(GameTestHelper helper) {
        floor(helper);
        BlockPos pos = new BlockPos(1, 1, 1);
        helper.setBlock(pos, PetFurniture.FEEDING_BOWL.get(DyeColor.BLUE).get());
        DisplayBlockEntity bowl = helper.getBlockEntity(pos);
        bowl.insert(new ItemStack(Items.COOKED_COD, 3), null);
        bowl.insert(new ItemStack(Items.COOKED_COD, 3), null);
        Wolf wolf = tamedWolf(helper, new BlockPos(4, 1, 4));
        wolf.setHealth(5);
        helper.succeedWhen(() -> {
            helper.assertTrue(wolf.getHealth() > 5, "the wolf should have healed");
            helper.assertValueEqual(bowl.getItems().get(0).getCount(), 1, "one fish eaten");
        });
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void catsTreatPetBedsAsBeds(GameTestHelper helper) {
        helper.assertTrue(PetFurniture.PET_BED.get(DyeColor.WHITE).get().defaultBlockState().is(BlockTags.BEDS), "pet bed");
        helper.assertFalse(PetFurniture.FEEDING_BOWL.get(DyeColor.WHITE).get().defaultBlockState().is(BlockTags.BEDS), "bowl");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 400)
    @SuppressWarnings("removal") // the only way to have a real owner in the level on 1.21.1
    public static void tamedWolvesRestOnPetBeds(GameTestHelper helper) {
        floor(helper);
        BlockPos bed = new BlockPos(6, 1, 6);
        helper.setBlock(bed, PetFurniture.PET_BED.get(DyeColor.RED).get());
        ServerPlayer owner = helper.makeMockServerPlayerInLevel();
        Wolf wolf = ownedWolf(helper, new BlockPos(1, 1, 1), owner);
        helper.succeedWhen(() -> {
            helper.assertTrue(wolf.blockPosition().equals(helper.absolutePos(bed)), "the wolf should be on the bed");
            helper.assertTrue(wolf.isInSittingPose(), "the wolf should lie down");
            helper.getLevel().getServer().getPlayerList().remove(owner);
        });
    }

    /** A cat tamed by a player standing nearby. */
    private static Cat ownedCat(GameTestHelper helper, BlockPos pos, ServerPlayer owner) {
        owner.moveTo(helper.absoluteVec(Vec3.atBottomCenterOf(pos)));
        Cat cat = helper.spawn(EntityType.CAT, pos);
        cat.tame(owner);
        return cat;
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 800)
    @SuppressWarnings("removal")
    public static void catsCurlUpOnPetBeds(GameTestHelper helper) {
        floor(helper);
        BlockPos bed = new BlockPos(6, 1, 6);
        helper.setBlock(bed, PetFurniture.PET_BED.get(DyeColor.BLUE).get());
        ServerPlayer owner = helper.makeMockServerPlayerInLevel();
        Cat cat = ownedCat(helper, new BlockPos(1, 1, 1), owner);
        helper.succeedWhen(() -> {
            helper.assertTrue(cat.blockPosition().equals(helper.absolutePos(bed)), "the cat should be in the pet bed");
            helper.assertTrue(cat.isLying(), "the cat should curl up");
            helper.getLevel().getServer().getPlayerList().remove(owner);
        });
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 800)
    @SuppressWarnings("removal")
    public static void catsNapOnSofas(GameTestHelper helper) {
        floor(helper);
        BlockPos sofa = new BlockPos(6, 1, 6);
        helper.setBlock(sofa, LivingRoomFurniture.SOFA.get(DyeColor.GREEN).get().defaultBlockState()
                .setValue(FurnitureBlock.FACING, Direction.NORTH));
        ServerPlayer owner = helper.makeMockServerPlayerInLevel();
        Cat cat = ownedCat(helper, new BlockPos(1, 1, 1), owner);
        helper.succeedWhen(() -> {
            helper.assertTrue(cat.blockPosition().equals(helper.absolutePos(sofa)), "the cat should be on the sofa");
            helper.assertTrue(cat.isLying(), "the cat should curl up");
            helper.getLevel().getServer().getPlayerList().remove(owner);
        });
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void sofasAndBedsOnlyWithTheSetting(GameTestHelper helper) {
        BlockPos petBed = new BlockPos(1, 1, 1);
        BlockPos sofa = new BlockPos(3, 1, 1);
        BlockPos bed = new BlockPos(5, 1, 1);
        helper.setBlock(petBed, PetFurniture.PET_BED.get(DyeColor.RED).get());
        helper.setBlock(sofa, LivingRoomFurniture.SOFA.get(DyeColor.RED).get());
        helper.setBlock(bed, BedroomFurniture.BED.get(FurnitureWood.OAK).get());
        Wolf wolf = tamedWolf(helper, new BlockPos(1, 1, 6));
        var level = helper.getLevel();
        for (boolean furniture : new boolean[] {true, false}) {
            helper.assertTrue(NapOnFurnitureGoal.isNapSpot(level, helper.absolutePos(petBed), wolf, furniture), "pet beds always");
            helper.assertValueEqual(NapOnFurnitureGoal.isNapSpot(level, helper.absolutePos(sofa), wolf, furniture), furniture, "sofas");
            helper.assertValueEqual(NapOnFurnitureGoal.isNapSpot(level, helper.absolutePos(bed), wolf, furniture), furniture, "beds");
        }
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void takenSpotsAreLeftAlone(GameTestHelper helper) {
        BlockPos sofa = new BlockPos(2, 1, 2);
        BlockPos petBed = new BlockPos(5, 1, 2);
        helper.setBlock(sofa, LivingRoomFurniture.SOFA.get(DyeColor.GRAY).get());
        helper.setBlock(petBed, PetFurniture.PET_BED.get(DyeColor.GRAY).get());
        Villager villager = helper.spawn(EntityType.VILLAGER, new BlockPos(2, 1, 5));
        villager.setNoAi(true);
        helper.assertTrue(SeatEntity.sit(helper.getLevel(), helper.absolutePos(sofa), 0.5, villager), "the villager sits");
        Wolf napper = tamedWolf(helper, petBed);
        Wolf other = tamedWolf(helper, new BlockPos(5, 1, 6));
        helper.assertFalse(NapOnFurnitureGoal.isNapSpot(helper.getLevel(), helper.absolutePos(sofa), other, true), "someone sits there");
        helper.assertFalse(NapOnFurnitureGoal.isNapSpot(helper.getLevel(), helper.absolutePos(petBed), other, true), "another pet naps there");
        helper.assertTrue(NapOnFurnitureGoal.isNapSpot(helper.getLevel(), helper.absolutePos(petBed), napper, true), "but it's still the napper's");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY, timeoutTicks = 300)
    @SuppressWarnings("removal")
    public static void petsToldToSitStayPut(GameTestHelper helper) {
        floor(helper);
        BlockPos bed = new BlockPos(6, 1, 6);
        helper.setBlock(bed, PetFurniture.PET_BED.get(DyeColor.LIME).get());
        ServerPlayer owner = helper.makeMockServerPlayerInLevel();
        Wolf wolf = ownedWolf(helper, new BlockPos(1, 1, 1), owner);
        wolf.setOrderedToSit(true);
        BlockPos start = wolf.blockPosition();
        helper.runAfterDelay(250, () -> {
            helper.assertTrue(wolf.blockPosition().equals(start), "the wolf stayed where it was told to sit");
            helper.getLevel().getServer().getPlayerList().remove(owner);
            helper.succeed();
        });
    }
}
