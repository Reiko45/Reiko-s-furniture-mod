package com.reiko45.furniture;

import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.mojang.logging.LogUtils;
import com.reiko45.furniture.bar.BarFurniture;
import com.reiko45.furniture.bathroom.BathroomFurniture;
import com.reiko45.furniture.bedroom.BedroomFurniture;
import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.config.FurnitureConfig;
import com.reiko45.furniture.core.modded.ModdedWoodPack;
import com.reiko45.furniture.core.modded.ModdedWoods;
import com.reiko45.furniture.core.registry.ModBlockEntities;
import com.reiko45.furniture.core.registry.ModBlocks;
import com.reiko45.furniture.core.registry.ModCreativeTab;
import com.reiko45.furniture.core.registry.ModDataComponents;
import com.reiko45.furniture.core.registry.ModEntities;
import com.reiko45.furniture.core.registry.ModItems;
import com.reiko45.furniture.core.registry.ModMenus;
import com.reiko45.furniture.core.registry.ModRecipes;
import com.reiko45.furniture.core.registry.ModSounds;
import com.reiko45.furniture.core.tool.Tools;
import com.reiko45.furniture.core.workbench.Workbench;
import com.reiko45.furniture.datagen.DataGenerators;
import com.reiko45.furniture.decor.DecorFurniture;
import com.reiko45.furniture.dining.DiningFurniture;
import com.reiko45.furniture.gameroom.GameRoomFurniture;
import com.reiko45.furniture.garage.GarageFurniture;
import com.reiko45.furniture.library.LibraryFurniture;
import com.reiko45.furniture.kids.KidsFurniture;
import com.reiko45.furniture.kitchen.KitchenFurniture;
import com.reiko45.furniture.laundry.LaundryFurniture;
import com.reiko45.furniture.livingroom.LivingRoomFurniture;
import com.reiko45.furniture.music.MusicFurniture;
import com.reiko45.furniture.nursery.NurseryFurniture;
import com.reiko45.furniture.greenhouse.GreenhouseFurniture;
import com.reiko45.furniture.theater.TheaterFurniture;
import com.reiko45.furniture.studio.StudioFurniture;
import com.reiko45.furniture.holiday.HolidayFurniture;
import com.reiko45.furniture.material.MaterialFurniture;
import com.reiko45.furniture.styles.StyleFurniture;
import com.reiko45.furniture.core.catalog.Catalog;
import com.reiko45.furniture.core.lighting.Lighting;
import com.reiko45.furniture.core.mail.Mail;
import com.reiko45.furniture.core.network.ModNetwork;
import com.reiko45.furniture.office.OfficeFurniture;
import com.reiko45.furniture.outdoor.OutdoorFurniture;
import com.reiko45.furniture.pets.PetFurniture;
import com.reiko45.furniture.villager.FurnitureMaker;
import com.reiko45.furniture.villager.VillageWorkshops;
import com.reiko45.furniture.core.repaint.Repaint;
import com.reiko45.furniture.core.stain.Stains;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.items.wrapper.InvWrapper;
import org.slf4j.Logger;

/**
 * Entry point of Reiko's Furniture.
 * <p>
 * The furniture is split into room sections. Each room lives in its own package
 * ({@code bedroom}, {@code kitchen}, {@code dining}, {@code livingroom}) and registers
 * its pieces through {@link FurnitureRegistry}. Shared building blocks (seats, storage,
 * lamps, tables, ...) live in {@code core}.
 */
@Mod(ReikosFurniture.MODID)
public class ReikosFurniture {
    public static final String MODID = "reikos_furniture";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ReikosFurniture(IEventBus modBus, ModContainer container) {
        // Settings first: the startup file decides whether modded woods are registered.
        FurnitureConfig.register(container);

        // Room sections, in the order they appear in the creative tab.
        BedroomFurniture.init();
        KitchenFurniture.init();
        DiningFurniture.init();
        LivingRoomFurniture.init();
        BathroomFurniture.init();
        OfficeFurniture.init();
        OutdoorFurniture.init();
        KidsFurniture.init();
        LaundryFurniture.init();
        MusicFurniture.init();
        GameRoomFurniture.init();
        PetFurniture.init();
        DecorFurniture.init();
        GarageFurniture.init();
        LibraryFurniture.init();
        BarFurniture.init();
        NurseryFurniture.init();
        GreenhouseFurniture.init();
        TheaterFurniture.init();
        StudioFurniture.init();
        HolidayFurniture.init();
        MaterialFurniture.init();
        com.reiko45.furniture.cafe.CafeFurniture.init();
        com.reiko45.furniture.spa.SpaFurniture.init();
        com.reiko45.furniture.camping.CampingFurniture.init();
        com.reiko45.furniture.gym.GymFurniture.init();
        com.reiko45.furniture.playground.PlaygroundFurniture.init();
        com.reiko45.furniture.farm.FarmFurniture.init();
        com.reiko45.furniture.lab.LabFurniture.init();
        com.reiko45.furniture.apiary.ApiaryFurniture.init();
        com.reiko45.furniture.school.SchoolFurniture.init();
        com.reiko45.furniture.clinic.ClinicFurniture.init();
        com.reiko45.furniture.harbor.HarborFurniture.init();
        StyleFurniture.init();
        Workbench.init();
        Tools.init();
        com.reiko45.furniture.core.blueprint.Blueprints.init();
        Catalog.init();
        Lighting.init();
        com.reiko45.furniture.core.smarthome.SmartHome.init();
        com.reiko45.furniture.core.elevator.Elevators.init();
        com.reiko45.furniture.core.text.TextSigns.init();
        Mail.init();

        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modBus);
        ModEntities.ENTITIES.register(modBus);
        ModCreativeTab.TABS.register(modBus);
        ModMenus.MENUS.register(modBus);
        ModSounds.SOUNDS.register(modBus);
        ModRecipes.TYPES.register(modBus);
        ModRecipes.SERIALIZERS.register(modBus);
        ModDataComponents.COMPONENTS.register(modBus);
        FurnitureActionTrigger.TRIGGERS.register(modBus);
        Stains.ATTACHMENT_TYPES.register(modBus);
        com.reiko45.furniture.core.placement.Placement.ATTACHMENT_TYPES.register(modBus);
        com.reiko45.furniture.gym.Workouts.ATTACHMENT_TYPES.register(modBus);
        modBus.addListener(ModNetwork::register);
        FurnitureMaker.POI_TYPES.register(modBus);
        FurnitureMaker.PROFESSIONS.register(modBus);
        com.reiko45.furniture.villager.FurnishedVillages.PROCESSORS.register(modBus);
        modBus.addListener(com.reiko45.furniture.villager.FurnishedVillages::onExtendPoiTypes);
        modBus.addListener(com.reiko45.furniture.apiary.ApiaryFurniture::onExtendPoiTypes);

        modBus.addListener(this::commonSetup);
        modBus.addListener(ReikosFurniture::registerCapabilities);
        modBus.addListener(DataGenerators::gatherData);
        modBus.addListener(ReikosFurniture::addBlockEntityBlocks);
        // Furniture in other mods' woods.
        modBus.addListener(ModdedWoods::onRegister);
        modBus.addListener(ModdedWoods::onAddBlockEntityBlocks);
        modBus.addListener(ModdedWoodPack::onAddPackFinders);
        NeoForge.EVENT_BUS.addListener(PetFurniture::onEntityJoin);
        NeoForge.EVENT_BUS.addListener(com.reiko45.furniture.villager.VillagerSeating::onEntityTick);
        NeoForge.EVENT_BUS.addListener(com.reiko45.furniture.lab.AlembicBlock::onPotionBrewed);
        NeoForge.EVENT_BUS.addListener(com.reiko45.furniture.core.elevator.Elevators::onJump);
        NeoForge.EVENT_BUS.addListener(com.reiko45.furniture.core.elevator.Elevators::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(FurnitureMaker::addTrades);
        NeoForge.EVENT_BUS.addListener(VillageWorkshops::onServerAboutToStart);
        NeoForge.EVENT_BUS.addListener(Repaint::onRightClickBlock);
        NeoForge.EVENT_BUS.addListener(com.reiko45.furniture.gym.Workouts::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(com.reiko45.furniture.clinic.ClinicFurniture::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(Stains::onBlockDrops);
        NeoForge.EVENT_BUS.addListener(Stains::onBreak);
        NeoForge.EVENT_BUS.addListener(Stains::onNeighborNotify);
        NeoForge.EVENT_BUS.addListener(Stains::onServerTick);
    }

    /** Record players use the vanilla jukebox block entity, so music discs and comparators work as usual. */
    private static void addBlockEntityBlocks(BlockEntityTypeAddBlocksEvent event) {
        event.modify(BlockEntityType.JUKEBOX, MusicFurniture.RECORD_PLAYER.all().stream().map(block -> (Block) block.get()).toArray(Block[]::new));
        // The chalkboard is a sign with its own look.
        event.modify(BlockEntityType.SIGN, BarFurniture.CHALKBOARD.get());
        // The alembic is a brewing stand with its own look.
        event.modify(BlockEntityType.BREWING_STAND, com.reiko45.furniture.lab.LabFurniture.ALEMBIC.get());
        // Hive boxes are beehives with their own look (other mods' woods join through ModdedWoods).
        event.modify(BlockEntityType.BEEHIVE, com.reiko45.furniture.apiary.ApiaryFurniture.HIVE_BOX.all().stream()
                .map(block -> (Block) block.get()).toArray(Block[]::new));
    }

    /** Lets hoppers and pipes from other mods move items in and out of storage furniture (not the safe). */
    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.STORAGE.get(), (storage, side) -> new InvWrapper(storage));
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, KitchenFurniture.TRASH_CAN_BLOCK_ENTITY.get(), (trash, side) -> new InvWrapper(trash));
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, LaundryFurniture.LAUNDRY_MACHINE_BLOCK_ENTITY.get(), (machine, side) -> new InvWrapper(machine));
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(FurnitureRegistry::registerFlammability);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
