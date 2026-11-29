package com.reiko45.furniture;

import com.reiko45.furniture.bar.ChalkboardBlock;
import com.reiko45.furniture.bathroom.BathroomFurniture;
import com.reiko45.furniture.core.blueprint.BlueprintItem;
import com.reiko45.furniture.core.blueprint.Blueprints;
import com.reiko45.furniture.core.display.DisplayRenderer;
import com.reiko45.furniture.core.mail.Mail;
import com.reiko45.furniture.core.mail.MailboxScreen;
import com.reiko45.furniture.core.placement.PlacementClient;
import com.reiko45.furniture.core.registry.ModBlockEntities;
import com.reiko45.furniture.core.registry.ModDataComponents;
import com.reiko45.furniture.core.registry.ModEntities;
import com.reiko45.furniture.core.registry.ModMenus;
import com.reiko45.furniture.core.stain.StainClient;
import com.reiko45.furniture.core.stain.Stains;
import com.reiko45.furniture.core.tool.Tools;
import com.reiko45.furniture.core.workbench.WorkbenchScreen;
import com.reiko45.furniture.livingroom.LivingRoomFurniture;
import com.reiko45.furniture.livingroom.WallClockRenderer;
import com.reiko45.furniture.nursery.AquariumRenderer;
import com.reiko45.furniture.nursery.BirdCageRenderer;
import com.reiko45.furniture.nursery.NurseryFurniture;
import com.reiko45.furniture.playground.PlaygroundFurniture;
import com.reiko45.furniture.playground.PlaygroundRenderer;
import com.reiko45.furniture.outdoor.GrillRenderer;
import com.reiko45.furniture.outdoor.OutdoorFurniture;
import com.reiko45.furniture.studio.CanvasItemRenderer;
import com.reiko45.furniture.studio.CanvasRenderer;
import com.reiko45.furniture.studio.StudioFurniture;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

/** Client-only setup. */
@Mod(value = ReikosFurniture.MODID, dist = Dist.CLIENT)
public class ReikosFurnitureClient {
    public ReikosFurnitureClient(IEventBus modBus, ModContainer container) {
        // Settings screen in the Mods list.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        modBus.addListener(ReikosFurnitureClient::registerRenderers);
        modBus.addListener(ReikosFurnitureClient::clientSetup);
        modBus.addListener(ReikosFurnitureClient::registerScreens);
        modBus.addListener(ReikosFurnitureClient::registerBlockColors);
        modBus.addListener(ReikosFurnitureClient::registerItemExtensions);
        // Wood stain: tints on stained pieces and items.
        Stains.clientListener = StainClient::onChanged;
        modBus.addListener(StainClient::registerBlockColors);
        modBus.addListener(StainClient::registerItemColors);
        NeoForge.EVENT_BUS.addListener(StainClient::onChunkUnload);
        NeoForge.EVENT_BUS.addListener(StainClient::onLevelUnload);
        // Turning furniture before placing it, and the placement preview.
        modBus.addListener(PlacementClient::registerKeys);
        NeoForge.EVENT_BUS.addListener(PlacementClient::onClientTick);
        // Looking through a telescope.
        modBus.addListener(com.reiko45.furniture.lab.LabClient::registerGuiLayers);
        NeoForge.EVENT_BUS.addListener(com.reiko45.furniture.lab.LabClient::onClientTick);
        NeoForge.EVENT_BUS.addListener(com.reiko45.furniture.lab.LabClient::onComputeFov);
        NeoForge.EVENT_BUS.addListener(com.reiko45.furniture.lab.LabClient::onPlayerTurn);
        NeoForge.EVENT_BUS.addListener(com.reiko45.furniture.lab.LabClient::onRenderHand);
        NeoForge.EVENT_BUS.addListener(PlacementClient::onRenderLevel);
        BlueprintItem.inventoryCount = item -> {
            var player = net.minecraft.client.Minecraft.getInstance().player;
            return player == null ? -1 : player.getInventory().countItem(item);
        };
    }

    private static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
        // Bathtub water takes the biome's water color, like a cauldron.
        event.register((state, level, pos, tintIndex) -> level != null && pos != null
                ? BiomeColors.getAverageWaterColor(level, pos) : 0x3F76E4, BathroomFurniture.BATHTUB.get(),
                com.reiko45.furniture.spa.SpaFurniture.HOT_TUB.get(), PlaygroundFurniture.GARDEN_FOUNTAIN.get(),
                PlaygroundFurniture.BIRD_BATH.get(), com.reiko45.furniture.farm.FarmFurniture.WATER_TROUGH.get());
    }

    /** The canvas item draws its painting. */
    private static void registerItemExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(new IClientItemExtensions() {
            private CanvasItemRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (renderer == null) {
                    renderer = new CanvasItemRenderer(); // made late: the game's renderers don't exist yet at registration
                }
                return renderer;
            }
        }, StudioFurniture.CANVAS.get().asItem());
    }

    private static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenus.WORKBENCH.get(), WorkbenchScreen::new);
        event.register(Mail.MENU.get(), MailboxScreen::new);
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(NurseryFurniture.AQUARIUM_BLOCK_ENTITY.get(), AquariumRenderer::new);
        event.registerBlockEntityRenderer(NurseryFurniture.BIRD_CAGE_BLOCK_ENTITY.get(), BirdCageRenderer::new);
        // The seat entity is invisible; players just appear to sit on the block.
        event.registerEntityRenderer(ModEntities.SEAT.get(), NoopRenderer::new);
        // Food lying on the grill.
        event.registerBlockEntityRenderer(OutdoorFurniture.GRILL_BLOCK_ENTITY.get(), GrillRenderer::new);
        // Items on shelves, plates and cutting boards, and the wall clock dial.
        event.registerBlockEntityRenderer(ModBlockEntities.DISPLAY.get(), DisplayRenderer::new);
        event.registerBlockEntityRenderer(LivingRoomFurniture.WALL_CLOCK_BLOCK_ENTITY.get(), WallClockRenderer::new);
        // Paintings on canvases hung on walls.
        event.registerBlockEntityRenderer(StudioFurniture.CANVAS_BLOCK_ENTITY.get(), CanvasRenderer::new);
        event.registerBlockEntityRenderer(com.reiko45.furniture.core.text.TextSigns.TEXT_BLOCK_ENTITY.get(),
                com.reiko45.furniture.core.text.TextRenderer::new);
        // The swinging seat of the swing and the seesaw's planks.
        event.registerBlockEntityRenderer(PlaygroundFurniture.PLAYGROUND_BLOCK_ENTITY.get(), PlaygroundRenderer::new);
    }

    /** The moving dolly shows a crate on it while it carries furniture. */
    private static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemProperties.register(Tools.MOVING_DOLLY.get(), ReikosFurniture.id("loaded"),
                    (stack, level, entity, seed) -> stack.has(ModDataComponents.CARRIED_FURNITURE.get()) ? 1.0F : 0.0F);
            ItemProperties.register(Blueprints.ROOM_BLUEPRINT.get(), ReikosFurniture.id("filled"),
                    (stack, level, entity, seed) -> stack.has(ModDataComponents.BLUEPRINT.get()) ? 1.0F : 0.0F);
            // The chalkboard's sign texture.
            Sheets.addWoodType(ChalkboardBlock.TYPE);
        });
    }
}
