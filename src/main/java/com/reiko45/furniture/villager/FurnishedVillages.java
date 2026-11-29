package com.reiko45.furniture.villager;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.block.FurnitureBedBlock;
import com.reiko45.furniture.core.registry.ModBlocks;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.neoforged.neoforge.common.world.poi.ExtendPoiTypesEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Furniture in villages: the mod's beds count as villagers' homes (as vanilla beds do), and the
 * {@link FurnishProcessor} that furnishes vanilla houses as they are built.
 */
public final class FurnishedVillages {
    public static final DeferredRegister<StructureProcessorType<?>> PROCESSORS =
            DeferredRegister.create(Registries.STRUCTURE_PROCESSOR, ReikosFurniture.MODID);
    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<FurnishProcessor>> FURNISH =
            PROCESSORS.register("furnish", () -> () -> FurnishProcessor.CODEC);

    private FurnishedVillages() {
    }

    /** Mod bus: the head of every mod bed (bunk beds, tents and the rest included) is a home, like a vanilla bed's. */
    public static void onExtendPoiTypes(ExtendPoiTypesEvent event) {
        Set<BlockState> heads = new HashSet<>();
        for (Holder<?> holder : ModBlocks.BLOCKS.getEntries()) {
            if (holder.value() instanceof FurnitureBedBlock bed) {
                for (BlockState state : bed.getStateDefinition().getPossibleStates()) {
                    if (state.getValue(BedBlock.PART) == BedPart.HEAD) {
                        heads.add(state);
                    }
                }
            }
        }
        event.addStatesToPoi(PoiTypes.HOME, heads);
    }
}
