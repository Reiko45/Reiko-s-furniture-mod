package com.reiko45.furniture.villager;

import com.mojang.datafixers.util.Pair;
import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.config.FurnitureConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;

/**
 * The mod's buildings in villages. At every server start it adds the furniture maker's workshop, two
 * furnished houses and a furniture store to the house pools of the five vanilla village types (how often
 * is set in the common config; 0 leaves one out), and gives the vanilla houses the
 * {@link FurnishProcessor}, which swaps their beds, tables and chairs for the mod's furniture.
 */
public final class VillageWorkshops {
    /** The village types; each has {@code minecraft:village/<type>/houses} and our {@code village/<type>/...} buildings. */
    public static final List<String> VILLAGES = List.of("plains", "desert", "savanna", "snowy", "taiga");
    /** The wood each village type's houses are furnished in (as its workshop uses). */
    public static final Map<String, String> WOODS = Map.of("plains", "oak", "desert", "jungle", "savanna", "acacia",
            "snowy", "spruce", "taiga", "spruce");

    private VillageWorkshops() {
    }

    public static ResourceLocation template(String village) {
        return building(village, "furniture_workshop");
    }

    public static ResourceLocation building(String village, String name) {
        return ReikosFurniture.id("village/" + village + "/" + name);
    }

    public static ResourceLocation pool(String village) {
        return ResourceLocation.withDefaultNamespace("village/" + village + "/houses");
    }

    /** Game bus listener. The pools are data, loaded fresh for every world, so this runs at each server start. */
    public static void onServerAboutToStart(ServerAboutToStartEvent event) {
        RegistryAccess registries = event.getServer().registryAccess();
        int houses = FurnitureConfig.furnishedHouseWeight();
        Map<String, Integer> buildings = new LinkedHashMap<>();
        buildings.put("furniture_workshop", FurnitureConfig.villageWorkshopWeight());
        buildings.put("furnished_house_1", houses);
        buildings.put("furnished_house_2", houses);
        buildings.put("furniture_store", FurnitureConfig.furnitureStoreWeight());
        addToPools(registries, buildings);
        if (FurnitureConfig.furnishVanillaHouses()) {
            furnishVanillaHouses(registries);
        }
    }

    /** Adds each building (by name, with its weight; 0 leaves it out) to every village type's house pool. */
    static void addToPools(RegistryAccess registries, Map<String, Integer> buildings) {
        Registry<StructureTemplatePool> pools = registries.registryOrThrow(Registries.TEMPLATE_POOL);
        Holder<StructureProcessorList> noProcessors = registries.registryOrThrow(Registries.PROCESSOR_LIST)
                .getHolderOrThrow(ResourceKey.create(Registries.PROCESSOR_LIST, ResourceLocation.withDefaultNamespace("empty")));
        for (String village : VILLAGES) {
            StructureTemplatePool pool = pools.get(pool(village));
            if (pool == null) {
                ReikosFurniture.LOGGER.warn("No village house pool {}, no furniture buildings there", pool(village));
                continue;
            }
            List<Pair<StructurePoolElement, Integer>> raw = new ArrayList<>(pool.rawTemplates);
            buildings.forEach((name, weight) -> {
                if (weight <= 0) {
                    return;
                }
                StructurePoolElement element = StructurePoolElement.legacy(building(village, name).toString(), noProcessors)
                        .apply(StructureTemplatePool.Projection.RIGID);
                // The pool picks from `templates`, which has each piece once per point of weight.
                for (int i = 0; i < weight; i++) {
                    pool.templates.add(element);
                }
                raw.add(Pair.of(element, weight));
            });
            pool.rawTemplates = raw;
        }
    }

    /** Adds the furnishing processor (in the village's wood) to every vanilla house of the five village types. */
    static void furnishVanillaHouses(RegistryAccess registries) {
        Registry<StructureTemplatePool> pools = registries.registryOrThrow(Registries.TEMPLATE_POOL);
        for (String village : VILLAGES) {
            StructureTemplatePool pool = pools.get(pool(village));
            if (pool == null) {
                continue;
            }
            for (Pair<StructurePoolElement, Integer> entry : pool.rawTemplates) {
                if (entry.getFirst() instanceof SinglePoolElement single && single.template.left()
                        .map(location -> location.getNamespace().equals("minecraft")).orElse(false)) {
                    List<StructureProcessor> processors = new ArrayList<>(single.processors.value().list());
                    if (processors.stream().noneMatch(FurnishProcessor.class::isInstance)) {
                        processors.add(new FurnishProcessor(WOODS.get(village)));
                        single.processors = Holder.direct(new StructureProcessorList(processors));
                    }
                }
            }
        }
    }
}
