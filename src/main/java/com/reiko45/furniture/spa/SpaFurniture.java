package com.reiko45.furniture.spa;

import static com.reiko45.furniture.core.ShapeUtil.box;
import static com.reiko45.furniture.core.ShapeUtil.boxes;

import com.reiko45.furniture.core.ColorSet;
import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.WoodSet;
import com.reiko45.furniture.core.block.SeatBlock;
import com.reiko45.furniture.core.block.TallFurnitureBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

/**
 * Spa and pool: hot tubs that join and bubble, a sauna heater with benches, massage tables, a pool ladder,
 * a diving board, sun loungers, beach umbrellas and pool floats.
 */
public final class SpaFurniture {
    private static final Room ROOM = Room.SPA;

    public static final DeferredBlock<HotTubBlock> HOT_TUB = FurnitureRegistry.register("hot_tub", ROOM,
            () -> new HotTubBlock(BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).strength(1.5F)
                    .sound(SoundType.STONE).noOcclusion()));

    public static final DeferredBlock<SaunaHeaterBlock> SAUNA_HEATER = FurnitureRegistry.register("sauna_heater", ROOM,
            () -> new SaunaHeaterBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(2.0F)
                    .sound(SoundType.STONE).noOcclusion().lightLevel(state -> state.getValue(SaunaHeaterBlock.STEAM) > 0 ? 6 : 3)));

    public static final WoodSet<SaunaBenchBlock> SAUNA_BENCH = FurnitureRegistry.woodSet("sauna_bench", ROOM,
            wood -> new SaunaBenchBlock(wood.properties()));

    public static final ColorSet<SeatBlock> MASSAGE_TABLE = FurnitureRegistry.colorSet("massage_table", ROOM,
            color -> new SeatBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).mapColor(color.getMapColor()).strength(0.8F)
                    .noOcclusion(), boxes(box(1, 0, 0, 15, 11, 16)), 11, false));

    public static final DeferredBlock<PoolLadderBlock> POOL_LADDER = FurnitureRegistry.register("pool_ladder", ROOM,
            () -> new PoolLadderBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(1.5F)
                    .sound(SoundType.METAL).noOcclusion()));

    public static final DeferredBlock<DivingBoardBlock> DIVING_BOARD = FurnitureRegistry.register("diving_board", ROOM,
            () -> new DivingBoardBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(1.0F)
                    .sound(SoundType.WOOD).noOcclusion()));

    public static final ColorSet<SeatBlock> SUN_LOUNGER = FurnitureRegistry.colorSet("sun_lounger", ROOM,
            color -> new SeatBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).mapColor(color.getMapColor()).strength(0.8F)
                    .noOcclusion(), boxes(box(2, 0, 0, 14, 7, 16), box(2, 7, 10, 14, 14, 16)), 6));

    /** Two blocks tall: a pole, and the canopy above. */
    public static final ColorSet<TallFurnitureBlock> PARASOL = FurnitureRegistry.colorSet("parasol", ROOM,
            color -> new TallFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).mapColor(color.getMapColor())
                    .strength(0.8F).noOcclusion(), boxes(box(5, 0, 5, 11, 2, 11), box(7, 2, 7, 9, 16, 9)),
                    boxes(box(7, 0, 7, 9, 9, 9), box(0, 9, 0, 16, 11, 16))));

    /** Floats on still water; sit on it. */
    public static final ColorSet<PoolFloatBlock> POOL_FLOAT = FurnitureRegistry.colorSet("pool_float", ROOM,
            color -> new PoolFloatBlock(BlockBehaviour.Properties.of().mapColor(color.getMapColor()).strength(0.3F)
                    .sound(SoundType.WOOL).noOcclusion()), false, PoolFloatBlock.FloatItem::new);

    private SpaFurniture() {
    }

    public static void init() {
    }
}
