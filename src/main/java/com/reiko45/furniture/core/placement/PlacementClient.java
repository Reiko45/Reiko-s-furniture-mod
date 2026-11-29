package com.reiko45.furniture.core.placement;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.reiko45.furniture.core.blueprint.Blueprint;
import com.reiko45.furniture.core.blueprint.BlueprintItem;
import com.reiko45.furniture.core.blueprint.Blueprints;
import com.reiko45.furniture.core.config.FurnitureConfig;
import com.reiko45.furniture.core.registry.ModDataComponents;
import java.util.ArrayList;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.world.phys.AABB;
import com.reiko45.furniture.core.item.FurnitureBlockItem;
import com.reiko45.furniture.core.network.ModNetwork;
import java.util.List;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

/**
 * Client only: the "Turn Furniture" key, and the see-through preview of the piece in hand where it would
 * be placed (red when something is in the way).
 */
public final class PlacementClient {
    public static final String CATEGORY = "key.categories.reikos_furniture";
    public static final KeyMapping TURN_KEY = new KeyMapping("key.reikos_furniture.turn", KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_R, CATEGORY);

    /** The turn this client has chosen; the player's own copy is kept in step with it (and the server's). */
    private static int turns;

    private PlacementClient() {
    }

    /** Mod bus. */
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(TURN_KEY);
    }

    /** Game bus: the key, and keeping the player's turn (here and on the server) in step. */
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null) {
            return;
        }
        while (TURN_KEY.consumeClick()) {
            if (placingHand(player) != null || player.getMainHandItem().has(ModDataComponents.BLUEPRINT.get()) || Placement.turn(player) != 0) {
                turns = (turns + (player.isShiftKeyDown() ? 3 : 1)) & 3;
                player.displayClientMessage(Component.translatable("message.reikos_furniture.turned", turns * 90), true);
            }
        }
        if (Placement.turn(player) != turns) {
            Placement.setTurn(player, turns);
            PacketDistributor.sendToServer(new ModNetwork.SetPlacementTurn(turns));
        }
    }

    /** The hand holding furniture that a right-click would place, if any. */
    @Nullable
    private static InteractionHand placingHand(LocalPlayer player) {
        if (player.getMainHandItem().getItem() instanceof FurnitureBlockItem) {
            return InteractionHand.MAIN_HAND;
        }
        return player.getMainHandItem().isEmpty() && player.getOffhandItem().getItem() instanceof FurnitureBlockItem
                ? InteractionHand.OFF_HAND : null;
    }

    /** Game bus: draws the preview after the world's see-through blocks. */
    public static void onRenderLevel(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS || !FurnitureConfig.placementPreview()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null || !player.mayBuild() || minecraft.options.hideGui
                || !(minecraft.hitResult instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) {
            return;
        }
        ItemStack held = player.getMainHandItem();
        if (held.getItem() instanceof BlueprintItem) {
            renderBlueprint(event, player, held, hit);
            return;
        }
        InteractionHand hand = placingHand(player);
        if (hand == null) {
            return;
        }
        ItemStack stack = player.getItemInHand(hand);
        FurnitureBlockItem item = (FurnitureBlockItem) stack.getItem();
        FurnitureBlockItem.Preview preview = item.preview(new BlockPlaceContext(player, hand, stack, item.previewTarget(player, hit)));
        if (preview != null) {
            render(event.getPoseStack(), event.getCamera().getPosition(), preview.parts(), preview.blocked());
        }
    }

    /** A filled blueprint shows all its furniture where it would be built; an empty one the box being copied. */
    private static void renderBlueprint(RenderLevelStageEvent event, LocalPlayer player, ItemStack stack, BlockHitResult hit) {
        Vec3 camera = event.getCamera().getPosition();
        Blueprint blueprint = stack.get(ModDataComponents.BLUEPRINT.get());
        if (blueprint != null) {
            BlockPos anchor = new BlockPlaceContext(player, InteractionHand.MAIN_HAND, stack, hit).getClickedPos();
            List<PieceLayout.Part> fits = new ArrayList<>();
            List<PieceLayout.Part> blocked = new ArrayList<>();
            for (Blueprint.Piece piece : blueprint.layout(anchor, blueprint.rotationFor(player.getDirection(), Placement.turn(player)))) {
                if (player.level().getBlockState(piece.pos()).is(piece.state().getBlock())) {
                    continue; // already built there
                }
                (Blueprints.fits(player.level(), player, piece) ? fits : blocked).addAll(PieceLayout.parts(piece.pos(), piece.state()));
            }
            render(event.getPoseStack(), camera, fits, false);
            render(event.getPoseStack(), camera, blocked, true);
            return;
        }
        GlobalPos corner = stack.get(ModDataComponents.BLUEPRINT_CORNER.get());
        if (corner != null && corner.dimension().equals(player.level().dimension())) {
            boolean fitsOnBlueprint = Blueprint.fits(corner.pos(), hit.getBlockPos());
            AABB box = AABB.encapsulatingFullBlocks(corner.pos(), hit.getBlockPos()).inflate(0.002).move(-camera.x, -camera.y, -camera.z);
            MultiBufferSource.BufferSource buffers = Minecraft.getInstance().renderBuffers().bufferSource();
            LevelRenderer.renderLineBox(event.getPoseStack(), buffers.getBuffer(RenderType.lines()), box,
                    fitsOnBlueprint ? 0.3F : 1.0F, fitsOnBlueprint ? 0.6F : 0.2F, fitsOnBlueprint ? 1.0F : 0.2F, 1.0F);
            buffers.endBatch(RenderType.lines());
        }
    }

    /** Draws the blocks see-through, red if {@code blocked}. */
    public static void render(PoseStack poseStack, Vec3 camera, List<PieceLayout.Part> parts, boolean blocked) {
        Minecraft minecraft = Minecraft.getInstance();
        MultiBufferSource.BufferSource buffers = minecraft.renderBuffers().bufferSource();
        VertexConsumer ghost = new GhostVertexConsumer(buffers.getBuffer(RenderType.translucent()),
                1.0F, blocked ? 0.35F : 1.0F, blocked ? 0.35F : 1.0F, FurnitureConfig.previewOpacity());
        BlockRenderDispatcher dispatcher = minecraft.getBlockRenderer();
        for (PieceLayout.Part part : parts) {
            BlockState state = part.state();
            if (state.getRenderShape() != RenderShape.MODEL) {
                continue;
            }
            BakedModel model = dispatcher.getBlockModel(state);
            poseStack.pushPose();
            poseStack.translate(part.pos().getX() - camera.x, part.pos().getY() - camera.y, part.pos().getZ() - camera.z);
            // Multipart models only give the quads of their own render types, so ask for each of those.
            for (RenderType renderType : model.getRenderTypes(state, RandomSource.create(42), ModelData.EMPTY)) {
                dispatcher.getModelRenderer().renderModel(poseStack.last(), ghost, state, model, 1.0F, 1.0F, 1.0F,
                        LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, ModelData.EMPTY, renderType);
            }
            poseStack.popPose();
        }
        buffers.endBatch(RenderType.translucent());
    }
}
