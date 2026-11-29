package com.reiko45.furniture.gym;

import static com.reiko45.furniture.core.ShapeUtil.box;
import static com.reiko45.furniture.core.ShapeUtil.boxes;

import com.reiko45.furniture.core.ColorSet;
import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.WoodSet;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.block.SeatBlock;
import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import com.reiko45.furniture.core.block.TallStorageFurnitureBlock;
import com.reiko45.furniture.core.display.DisplayFurnitureBlock;
import com.reiko45.furniture.core.display.DisplaySlot;
import java.util.List;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

/**
 * Gym and sports: a treadmill, an exercise bike, a weight bench and punching bags to work out on, yoga
 * mats, a dumbbell rack, sports lockers, trophies and a trophy shelf, and a basketball hoop.
 */
public final class GymFurniture {
    private static final Room ROOM = Room.GYM;

    public static final DeferredBlock<TreadmillBlock> TREADMILL = FurnitureRegistry.register("treadmill", ROOM,
            () -> new TreadmillBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(2.0F).sound(SoundType.METAL)
                    .noOcclusion().lightLevel(SwitchableFurnitureBlock.lightWhenOn(3))));
    public static final DeferredBlock<ExerciseBikeBlock> EXERCISE_BIKE = FurnitureRegistry.register("exercise_bike", ROOM,
            () -> new ExerciseBikeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(2.0F).sound(SoundType.METAL)
                    .noOcclusion()));
    public static final DeferredBlock<WeightBenchBlock> WEIGHT_BENCH = FurnitureRegistry.register("weight_bench", ROOM,
            () -> new WeightBenchBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(2.0F).sound(SoundType.METAL)
                    .noOcclusion()));
    public static final ColorSet<PunchingBagBlock> PUNCHING_BAG = FurnitureRegistry.colorSet("punching_bag", ROOM,
            color -> new PunchingBagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).mapColor(color.getMapColor())
                    .strength(1.5F).noOcclusion()));
    public static final ColorSet<SeatBlock> YOGA_MAT = FurnitureRegistry.colorSet("yoga_mat", ROOM,
            color -> new SeatBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).mapColor(color.getMapColor())
                    .strength(0.2F).noOcclusion(), boxes(box(1, 0, 0, 15, 1, 16)), 1, false));
    public static final DeferredBlock<FurnitureBlock> DUMBBELL_RACK = FurnitureRegistry.register("dumbbell_rack", ROOM,
            () -> new FurnitureBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(2.0F).sound(SoundType.METAL)
                    .noOcclusion(), boxes(box(1, 0, 4, 15, 10, 12))));
    /** Two blocks tall, three rows of storage. */
    public static final ColorSet<TallStorageFurnitureBlock> SPORTS_LOCKER = FurnitureRegistry.colorSet("sports_locker", ROOM,
            color -> new TallStorageFurnitureBlock(BlockBehaviour.Properties.of().mapColor(color.getMapColor()).strength(2.0F)
                    .sound(SoundType.METAL).noOcclusion(), 3, boxes(box(1, 0, 1, 15, 16, 16)), boxes(box(1, 0, 1, 15, 16, 16))), false);
    public static final DeferredBlock<FurnitureBlock> GOLD_TROPHY = trophy("gold_trophy", MapColor.GOLD);
    public static final DeferredBlock<FurnitureBlock> SILVER_TROPHY = trophy("silver_trophy", MapColor.METAL);
    public static final DeferredBlock<FurnitureBlock> BRONZE_TROPHY = trophy("bronze_trophy", MapColor.COLOR_ORANGE);
    public static final WoodSet<DisplayFurnitureBlock> TROPHY_SHELF = FurnitureRegistry.woodSet("trophy_shelf", ROOM,
            wood -> new DisplayFurnitureBlock(wood.properties(), boxes(box(0, 3, 9, 16, 5, 16), box(0, 3, 15, 16, 14, 16)), List.of(
                    new DisplaySlot(3.5F, 5, 12, false, 0.35F),
                    new DisplaySlot(8, 5, 12, false, 0.35F),
                    new DisplaySlot(12.5F, 5, 12, false, 0.35F))));
    public static final DeferredBlock<BasketballHoopBlock> BASKETBALL_HOOP = FurnitureRegistry.register("basketball_hoop", ROOM,
            () -> new BasketballHoopBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(1.5F).sound(SoundType.METAL)
                    .noOcclusion()));

    private GymFurniture() {
    }

    public static void init() {
    }

    private static DeferredBlock<FurnitureBlock> trophy(String name, MapColor color) {
        return FurnitureRegistry.register(name, ROOM, () -> new FurnitureBlock(BlockBehaviour.Properties.of().mapColor(color).strength(1.0F)
                .sound(SoundType.METAL).noOcclusion(), boxes(box(5, 0, 5, 11, 13, 11))));
    }
}
