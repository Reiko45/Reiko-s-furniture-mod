package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.bedroom.BedroomFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.blockentity.FurnitureStorageBlockEntity;
import com.reiko45.furniture.core.blueprint.Blueprint;
import com.reiko45.furniture.core.blueprint.Blueprints;
import com.reiko45.furniture.core.mail.Mail;
import com.reiko45.furniture.core.mail.MailboxBlockEntity;
import com.reiko45.furniture.core.stain.Stains;
import com.reiko45.furniture.kids.KidsFurniture;
import com.reiko45.furniture.livingroom.LivingRoomFurniture;
import com.reiko45.furniture.livingroom.SofaBlock;
import com.reiko45.furniture.office.OfficeFurniture;
import com.reiko45.furniture.office.SafeBlockEntity;
import io.netty.buffer.Unpooled;
import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for room blueprints: copying furniture and building it again. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
@SuppressWarnings("removal") // mock server players build the blueprints
public class BlueprintGameTests {
    private static void put(GameTestHelper helper, BlockPos pos, Block block, Direction facing) {
        BlockState state = block.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
        BlockPos absolute = helper.absolutePos(pos);
        helper.getLevel().setBlock(absolute, state, Block.UPDATE_ALL);
        block.setPlacedBy(helper.getLevel(), absolute, state, null, new ItemStack(block));
    }

    private static Blueprint copy(GameTestHelper helper, BlockPos a, BlockPos b) {
        return Blueprint.capture(helper.getLevel(), helper.absolutePos(a), helper.absolutePos(b), Direction.NORTH);
    }

    private static ServerPlayer player(GameTestHelper helper, GameType mode) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        player.setGameMode(mode);
        player.moveTo(helper.absolutePos(new BlockPos(7, 1, 7)).getCenter());
        return player;
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void capturesOnlyMainParts(GameTestHelper helper) {
        put(helper, new BlockPos(0, 1, 0), BedroomFurniture.WARDROBE.get(FurnitureWood.OAK).get(), Direction.NORTH);
        put(helper, new BlockPos(1, 1, 0), BedroomFurniture.BED.get(FurnitureWood.OAK).get(), Direction.SOUTH);
        put(helper, new BlockPos(3, 1, 0), KidsFurniture.BUNK_BED.get(FurnitureWood.OAK).get(), Direction.SOUTH);
        put(helper, new BlockPos(0, 1, 3), BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get(), Direction.NORTH);
        Stains.setPiece(helper.getLevel(), helper.absolutePos(new BlockPos(0, 1, 3)), DyeColor.RED);
        helper.setBlock(new BlockPos(2, 1, 3), Blocks.CHEST); // not furniture: left out

        Blueprint blueprint = copy(helper, new BlockPos(0, 1, 0), new BlockPos(4, 3, 3));
        helper.assertValueEqual(blueprint.pieceCount(), 4, "pieces (one per piece, not per block)");
        helper.assertValueEqual(blueprint.size(), new BlockPos(5, 3, 4), "size");
        helper.assertValueEqual(blueprint.items().get(BedroomFurniture.BED.get(FurnitureWood.OAK).get().asItem()), 1, "one bed");
        List<Blueprint.Piece> pieces = blueprint.layout(BlockPos.ZERO, Rotation.NONE);
        helper.assertTrue(pieces.stream().anyMatch(piece -> piece.stain() == DyeColor.RED), "the stain is kept");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void blueprintCodecsRoundTrip(GameTestHelper helper) {
        put(helper, new BlockPos(0, 1, 0), BedroomFurniture.NIGHTSTAND.get(FurnitureWood.BIRCH).get(), Direction.EAST);
        put(helper, new BlockPos(1, 1, 0), LivingRoomFurniture.SOFA.get(DyeColor.BLUE).get(), Direction.NORTH);
        Stains.setPiece(helper.getLevel(), helper.absolutePos(new BlockPos(0, 1, 0)), DyeColor.LIME);
        Blueprint blueprint = copy(helper, new BlockPos(0, 1, 0), new BlockPos(2, 1, 1));

        Tag saved = Blueprint.CODEC.encodeStart(helper.getLevel().registryAccess().createSerializationContext(NbtOps.INSTANCE), blueprint).getOrThrow();
        Blueprint loaded = Blueprint.CODEC.parse(helper.getLevel().registryAccess().createSerializationContext(NbtOps.INSTANCE), saved).getOrThrow();
        helper.assertValueEqual(loaded, blueprint, "saved and loaded");

        RegistryFriendlyByteBuf buffer = new RegistryFriendlyByteBuf(Unpooled.buffer(), helper.getLevel().registryAccess());
        Blueprint.STREAM_CODEC.encode(buffer, blueprint);
        helper.assertValueEqual(Blueprint.STREAM_CODEC.decode(buffer), blueprint, "sent over the network");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void buildsTurnedAndJoined(GameTestHelper helper) {
        // Two sofas side by side, facing north.
        put(helper, new BlockPos(0, 1, 0), LivingRoomFurniture.SOFA.get(DyeColor.RED).get(), Direction.NORTH);
        put(helper, new BlockPos(1, 1, 0), LivingRoomFurniture.SOFA.get(DyeColor.RED).get(), Direction.NORTH);
        Blueprint blueprint = copy(helper, new BlockPos(0, 1, 0), new BlockPos(1, 1, 0));

        // Built a quarter turn clockwise: they face east, one behind the other along z.
        BlockPos anchor = new BlockPos(5, 1, 4);
        Blueprints.BuildResult result = Blueprints.build(helper.getLevel(), player(helper, GameType.CREATIVE), blueprint,
                helper.absolutePos(anchor), Rotation.CLOCKWISE_90);
        helper.assertValueEqual(result.built(), 2, "built");
        for (Blueprint.Piece piece : blueprint.layout(helper.absolutePos(anchor), Rotation.CLOCKWISE_90)) {
            BlockState state = helper.getLevel().getBlockState(piece.pos());
            helper.assertTrue(state.is(LivingRoomFurniture.SOFA.get(DyeColor.RED).get()), "a sofa at " + piece.pos());
            helper.assertValueEqual(state.getValue(BlockStateProperties.HORIZONTAL_FACING), Direction.EAST, "facing");
            helper.assertTrue(state.getValue(SofaBlock.PART) != SofaBlock.Part.SINGLE, "the sofas joined up");
        }
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void survivalTakesItemsAndReportsMissing(GameTestHelper helper) {
        put(helper, new BlockPos(0, 1, 0), BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get(), Direction.NORTH);
        put(helper, new BlockPos(1, 1, 0), BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get(), Direction.NORTH);
        Blueprint blueprint = copy(helper, new BlockPos(0, 1, 0), new BlockPos(1, 1, 0));
        ServerPlayer player = player(helper, GameType.SURVIVAL);
        player.getInventory().clearContent();
        player.getInventory().add(new ItemStack(BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get(), 1));

        Blueprints.BuildResult result = Blueprints.build(helper.getLevel(), player, blueprint, helper.absolutePos(new BlockPos(4, 1, 4)), Rotation.NONE);
        helper.assertValueEqual(result.built(), 1, "built the one it had");
        helper.assertValueEqual(result.missing().get(BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get().asItem()), 1, "one missing");
        helper.assertValueEqual(player.getInventory().countItem(BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get().asItem()), 0, "used up");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void blockedSpotKeepsTheItem(GameTestHelper helper) {
        put(helper, new BlockPos(0, 1, 0), BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get(), Direction.NORTH);
        Blueprint blueprint = copy(helper, new BlockPos(0, 1, 0), new BlockPos(0, 1, 0));
        ServerPlayer player = player(helper, GameType.SURVIVAL);
        player.getInventory().clearContent();
        player.getInventory().add(new ItemStack(BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get(), 1));
        BlockPos anchor = new BlockPos(4, 1, 4);
        helper.setBlock(anchor, Blocks.STONE);

        Blueprints.BuildResult result = Blueprints.build(helper.getLevel(), player, blueprint, helper.absolutePos(anchor), Rotation.NONE);
        helper.assertValueEqual(result.built(), 0, "built");
        helper.assertValueEqual(result.blocked(), 1, "blocked");
        helper.assertValueEqual(player.getInventory().countItem(BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get().asItem()), 1, "kept");
        helper.assertBlockPresent(Blocks.STONE, anchor);
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void builderOwnsSafesAndMailboxes(GameTestHelper helper) {
        BlockPos safe = new BlockPos(0, 1, 0);
        BlockPos mailbox = new BlockPos(1, 1, 0);
        put(helper, safe, OfficeFurniture.SAFE.get(), Direction.NORTH);
        put(helper, mailbox, Mail.MAILBOX.get(FurnitureWood.OAK).get(), Direction.NORTH);
        helper.<MailboxBlockEntity>getBlockEntity(mailbox).setOwner(UUID.randomUUID(), "Someone Else");
        Blueprint blueprint = copy(helper, safe, mailbox);

        ServerPlayer builder = player(helper, GameType.CREATIVE);
        BlockPos anchor = new BlockPos(5, 1, 4);
        Blueprints.build(helper.getLevel(), builder, blueprint, helper.absolutePos(anchor), Rotation.NONE);
        for (Blueprint.Piece piece : blueprint.layout(helper.absolutePos(anchor), Rotation.NONE)) {
            var entity = helper.getLevel().getBlockEntity(piece.pos());
            if (entity instanceof SafeBlockEntity built) {
                helper.assertTrue(built.canAccess(builder), "the builder owns the safe");
            } else if (entity instanceof MailboxBlockEntity built) {
                helper.assertValueEqual(built.owner(), builder.getUUID(), "the builder owns the mailbox");
            } else {
                helper.fail("expected a safe or a mailbox at " + piece.pos() + ", found " + entity);
            }
        }
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void doesNotCopyContents(GameTestHelper helper) {
        BlockPos nightstand = new BlockPos(0, 1, 0);
        put(helper, nightstand, BedroomFurniture.NIGHTSTAND.get(FurnitureWood.OAK).get(), Direction.NORTH);
        helper.<FurnitureStorageBlockEntity>getBlockEntity(nightstand).setItem(0, new ItemStack(Items.DIAMOND, 5));
        Blueprint blueprint = copy(helper, nightstand, nightstand);
        BlockPos anchor = new BlockPos(4, 1, 4);
        Blueprints.build(helper.getLevel(), player(helper, GameType.CREATIVE), blueprint, helper.absolutePos(anchor), Rotation.NONE);
        FurnitureStorageBlockEntity built = helper.getBlockEntity(anchor);
        helper.assertTrue(built.isEmpty(), "the copy is empty");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void buildsOnlyTheModsBlocks(GameTestHelper helper) {
        Blueprint forged = new Blueprint(new BlockPos(1, 1, 1), Direction.NORTH, List.of(Blocks.COMMAND_BLOCK.defaultBlockState()), List.of(0));
        Blueprints.BuildResult result = Blueprints.build(helper.getLevel(), player(helper, GameType.CREATIVE), forged,
                helper.absolutePos(new BlockPos(4, 1, 4)), Rotation.NONE);
        helper.assertValueEqual(result.built(), 0, "built");
        helper.assertBlockNotPresent(Blocks.COMMAND_BLOCK, new BlockPos(4, 1, 4));
        helper.assertFalse(Blueprint.fits(BlockPos.ZERO, new BlockPos(16, 0, 0)), "17 blocks wide is too big");
        helper.assertTrue(Blueprint.fits(BlockPos.ZERO, new BlockPos(15, 15, 15)), "16 each way fits");
        helper.succeed();
    }
}
