package com.reiko45.furniture.villager;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.reiko45.furniture.bedroom.BedroomFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.block.FurnitureBedBlock;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.dining.DiningFurniture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate.StructureBlockInfo;
import org.jetbrains.annotations.Nullable;

/**
 * Furnishes a vanilla village house as it is built, in the village's wood: vanilla beds become the mod's
 * beds (same color; villagers sleep in them), a fence with a pressure plate on it becomes a dining table,
 * and wooden stairs next to that table become dining chairs facing it. Nothing else is touched (job
 * sites, chests and the rest stay as they are). It only looks at the house's own blocks, so the result
 * is the same in every chunk the house is built in.
 */
public class FurnishProcessor extends StructureProcessor {
    public static final MapCodec<FurnishProcessor> CODEC = Codec.STRING.fieldOf("wood").xmap(FurnishProcessor::new, p -> p.wood);

    private final String wood;

    public FurnishProcessor(String wood) {
        this.wood = wood;
    }

    private FurnitureWood furnitureWood() {
        for (FurnitureWood candidate : FurnitureWood.values()) {
            if (candidate.id().equals(wood)) {
                return candidate;
            }
        }
        return FurnitureWood.OAK;
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return FurnishedVillages.FURNISH.get();
    }

    private static boolean vanilla(BlockState state) {
        return BuiltInRegistries.BLOCK.getKey(state.getBlock()).getNamespace().equals("minecraft");
    }

    private static StructureBlockInfo with(StructureBlockInfo info, BlockState state) {
        return new StructureBlockInfo(info.pos(), state, null);
    }

    /**
     * {@code original} holds the house's blocks where they are in the template, {@code processed} the same
     * blocks (in the same order) as they will be built. States are still as in the template, not yet
     * turned, so the new pieces are given template directions too.
     */
    @Override
    public List<StructureBlockInfo> finalizeProcessing(ServerLevelAccessor level, BlockPos offset, BlockPos pos,
                                                       List<StructureBlockInfo> original, List<StructureBlockInfo> processed,
                                                       StructurePlaceSettings settings) {
        FurnitureWood wood = furnitureWood();
        Map<BlockPos, Integer> at = new HashMap<>();
        for (int i = 0; i < original.size(); i++) {
            at.put(original.get(i).pos(), i);
        }
        List<StructureBlockInfo> out = new ArrayList<>(processed);
        Set<Integer> tables = new HashSet<>();
        for (int i = 0; i < out.size(); i++) {
            BlockState state = out.get(i).state();
            if (state.getBlock() instanceof BedBlock bed && vanilla(state)) {
                out.set(i, with(out.get(i), BedroomFurniture.BED.get(wood).get().defaultBlockState()
                        .setValue(BedBlock.FACING, state.getValue(BedBlock.FACING)).setValue(BedBlock.PART, state.getValue(BedBlock.PART))
                        .setValue(FurnitureBedBlock.COLOR, bed.getColor())));
            } else if (state.is(BlockTags.WOODEN_FENCES) && vanilla(state)) {
                Integer above = at.get(original.get(i).pos().above());
                if (above != null && out.get(above).state().is(BlockTags.WOODEN_PRESSURE_PLATES)) {
                    out.set(i, with(out.get(i), DiningFurniture.DINING_TABLE.get(wood).get().defaultBlockState()));
                    out.set(above, with(out.get(above), Blocks.AIR.defaultBlockState()));
                    tables.add(i);
                }
            }
        }
        for (int i = 0; i < out.size(); i++) {
            BlockState state = out.get(i).state();
            if (state.is(BlockTags.WOODEN_STAIRS) && vanilla(state) && state.getValue(StairBlock.HALF) == Half.BOTTOM) {
                Direction toTable = tableNextTo(original.get(i).pos(), at, tables);
                if (toTable != null) {
                    out.set(i, with(out.get(i), DiningFurniture.DINING_CHAIR.get(wood).get().defaultBlockState()
                            .setValue(FurnitureBlock.FACING, toTable)));
                }
            }
        }
        return out;
    }

    @Nullable
    private static Direction tableNextTo(BlockPos pos, Map<BlockPos, Integer> at, Set<Integer> tables) {
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            Integer index = at.get(pos.relative(direction));
            if (index != null && tables.contains(index)) {
                return direction;
            }
        }
        return null;
    }
}
