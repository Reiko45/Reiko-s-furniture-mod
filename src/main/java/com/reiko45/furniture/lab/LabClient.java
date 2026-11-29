package com.reiko45.furniture.lab;

import com.mojang.blaze3d.systems.RenderSystem;
import com.reiko45.furniture.ReikosFurniture;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.CalculatePlayerTurnEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ComputeFovModifierEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RenderHandEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import org.jetbrains.annotations.Nullable;

/**
 * Client only: looking through a telescope. While looking, the view zooms in like a spyglass (closer
 * still), the scope's dark edge is drawn, the hand is hidden and the mouse turns slowly. It stops when the
 * player moves, sneaks, gets hurt, opens a screen or the telescope is gone.
 */
public final class LabClient {
    /** How far the view zooms in (a spyglass is 0.1 as well, but held in the hand). */
    public static final float ZOOM = 0.1F;
    /** The pitch the view tilts up to when you start looking (negative is up). */
    public static final float LOOK_UP = -35F;
    private static final ResourceLocation SCOPE = ResourceLocation.withDefaultNamespace("textures/misc/spyglass_scope.png");
    @Nullable
    private static BlockPos telescope;
    private static Vec3 standingAt = Vec3.ZERO;

    private LabClient() {
    }

    static void lookThrough(BlockPos pos) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            telescope = pos.immutable();
            standingAt = player.position();
            // Look up past the telescope (it stands below eye height) at the sky; zoomed in, its own tube
            // would otherwise fill the view.
            player.setXRot(Math.min(player.getXRot(), LOOK_UP));
            player.xRotO = player.getXRot();
        }
    }

    public static boolean isLooking() {
        return telescope != null;
    }

    public static void onClientTick(ClientTickEvent.Post event) {
        if (telescope == null) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null || minecraft.screen != null || player.isShiftKeyDown() || player.hurtTime > 0
                || player.position().distanceToSqr(standingAt) > 0.01
                || !(minecraft.level.getBlockState(telescope).getBlock() instanceof TelescopeBlock)) {
            telescope = null;
        }
    }

    public static void onComputeFov(ComputeFovModifierEvent event) {
        if (isLooking()) {
            event.setNewFovModifier(ZOOM);
        }
    }

    /** An eighth of the usual turn, like a spyglass (the turn grows with the cube of this setting). */
    public static void onPlayerTurn(CalculatePlayerTurnEvent event) {
        if (isLooking()) {
            event.setMouseSensitivity(event.getMouseSensitivity() / 2 - 1.0 / 6);
        }
    }

    public static void onRenderHand(RenderHandEvent event) {
        if (isLooking()) {
            event.setCanceled(true);
        }
    }

    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.CAMERA_OVERLAYS, ReikosFurniture.id("telescope"), LabClient::renderScope);
    }

    /** The spyglass's round view with black all around it, as vanilla draws it for a spyglass. */
    private static void renderScope(GuiGraphics graphics, DeltaTracker delta) {
        if (!isLooking() || !Minecraft.getInstance().options.getCameraType().isFirstPerson()) {
            return;
        }
        int width = graphics.guiWidth();
        int height = graphics.guiHeight();
        float side = Math.min(width, height);
        int size = Mth.floor(side * Math.min(width / side, height / side));
        int left = (width - size) / 2;
        int top = (height - size) / 2;
        RenderSystem.enableBlend();
        graphics.blit(SCOPE, left, top, -90, 0.0F, 0.0F, size, size, size, size);
        RenderSystem.disableBlend();
        graphics.fill(RenderType.guiOverlay(), 0, top + size, width, height, -90, 0xFF000000);
        graphics.fill(RenderType.guiOverlay(), 0, 0, width, top, -90, 0xFF000000);
        graphics.fill(RenderType.guiOverlay(), 0, top, left, top + size, -90, 0xFF000000);
        graphics.fill(RenderType.guiOverlay(), left + size, top, width, top + size, -90, 0xFF000000);
    }
}
