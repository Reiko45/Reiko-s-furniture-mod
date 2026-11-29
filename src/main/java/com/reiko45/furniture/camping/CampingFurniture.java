package com.reiko45.furniture.camping;

import static com.reiko45.furniture.core.ShapeUtil.box;
import static com.reiko45.furniture.core.ShapeUtil.boxes;

import com.reiko45.furniture.core.ColorSet;
import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.WoodSet;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.block.FurnitureStorageBlock;
import com.reiko45.furniture.core.block.SeatBlock;
import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import com.reiko45.furniture.kitchen.StoveBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

/**
 * Camping and cabin: tents, sleeping bags and hammocks to sleep in, camp chairs, log benches and rocking
 * chairs, a campfire grill and a wood stove, coolers, lantern posts, firewood racks and mounted antlers.
 */
public final class CampingFurniture {
    private static final Room ROOM = Room.CAMPING;

    public static final ColorSet<CampBedBlock> TENT = FurnitureRegistry.colorSet("tent", ROOM,
            color -> new CampBedBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).mapColor(color.getMapColor())
                    .strength(0.5F).noOcclusion(), boxes(box(0, 0, 0, 16, 10, 16)), color));
    public static final ColorSet<CampBedBlock> SLEEPING_BAG = FurnitureRegistry.colorSet("sleeping_bag", ROOM,
            color -> new CampBedBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).mapColor(color.getMapColor())
                    .strength(0.3F).noOcclusion(), boxes(box(1, 0, 0, 15, 3, 16)), color));
    public static final ColorSet<CampBedBlock> HAMMOCK = FurnitureRegistry.colorSet("hammock", ROOM,
            color -> new CampBedBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).mapColor(color.getMapColor())
                    .strength(0.5F).noOcclusion(), boxes(box(1, 0, 0, 15, 10, 16)), color));

    public static final ColorSet<SeatBlock> CAMP_CHAIR = FurnitureRegistry.colorSet("camp_chair", ROOM,
            color -> new SeatBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).mapColor(color.getMapColor()).strength(0.5F)
                    .noOcclusion(), boxes(box(2, 0, 2, 14, 7, 14), box(2, 7, 12, 14, 16, 14)), 7));
    public static final WoodSet<SeatBlock> LOG_BENCH = FurnitureRegistry.woodSet("log_bench", ROOM,
            wood -> new SeatBlock(wood.properties(), boxes(box(0, 0, 4, 16, 7, 12)), 7));
    public static final WoodSet<SeatBlock> ROCKING_CHAIR = FurnitureRegistry.woodSet("rocking_chair", ROOM,
            wood -> new SeatBlock(wood.properties(), boxes(box(2, 0, 1, 14, 8, 15), box(2, 8, 12.5, 14, 16, 14.5)), 8));

    /** Cooks four pieces of raw food on the grate, like the grill. */
    public static final DeferredBlock<CampfireGrillBlock> CAMPFIRE_GRILL = FurnitureRegistry.register("campfire_grill", ROOM,
            () -> new CampfireGrillBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(2.0F).sound(SoundType.STONE)
                    .noOcclusion().lightLevel(SwitchableFurnitureBlock.lightWhenOn(13))));
    /** Works like the kitchen stove (fuel, cooks food) and glows while it burns. */
    public static final DeferredBlock<StoveBlock> WOOD_STOVE = FurnitureRegistry.register("wood_stove", ROOM,
            () -> new StoveBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(3.5F).sound(SoundType.METAL)
                    .noOcclusion().lightLevel(SwitchableFurnitureBlock.lightWhenOn(13))));

    public static final ColorSet<FurnitureStorageBlock> COOLER = FurnitureRegistry.colorSet("cooler", ROOM,
            color -> new FurnitureStorageBlock(BlockBehaviour.Properties.of().mapColor(color.getMapColor()).strength(1.0F)
                    .sound(SoundType.METAL).noOcclusion(), 1, boxes(box(1, 0, 3, 15, 10, 13))), false);
    public static final WoodSet<SwitchableFurnitureBlock> LANTERN_POST = FurnitureRegistry.woodSet("lantern_post", ROOM,
            wood -> new SwitchableFurnitureBlock(wood.properties().lightLevel(SwitchableFurnitureBlock.lightWhenOn(14)),
                    boxes(box(6, 0, 6, 10, 16, 10))));
    public static final WoodSet<FurnitureBlock> FIREWOOD_RACK = FurnitureRegistry.woodSet("firewood_rack", ROOM,
            wood -> new FurnitureBlock(wood.properties(), boxes(box(0, 0, 3, 16, 14, 13))));
    public static final DeferredBlock<FurnitureBlock> MOUNTED_ANTLERS = FurnitureRegistry.register("mounted_antlers", ROOM,
            () -> new FurnitureBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(0.8F).sound(SoundType.WOOD)
                    .noCollission(), boxes(box(1, 3, 12, 15, 15, 16))));

    private CampingFurniture() {
    }

    public static void init() {
    }
}
