package com.reiko45.furniture.harbor;

import static com.reiko45.furniture.core.ShapeUtil.box;
import static com.reiko45.furniture.core.ShapeUtil.boxes;

import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.WoodSet;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.block.SeatBlock;
import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

/**
 * Ship cabin and harbor: a ship's wheel to spin, captain's chairs, a treasure chest only its owner can open,
 * a porthole, a ship's lantern, an anchor, a lifebuoy, a rope coil, a ship in a bottle and a sea chart.
 */
public final class HarborFurniture {
    private static final Room ROOM = Room.HARBOR;

    public static final WoodSet<ShipsWheelBlock> SHIPS_WHEEL = FurnitureRegistry.woodSet("ships_wheel", ROOM,
            wood -> new ShipsWheelBlock(wood.properties(), boxes(box(5, 0, 6, 11, 11, 12), box(0.5, 2, 3.5, 15.5, 16, 5.5))));
    public static final WoodSet<SeatBlock> CAPTAINS_CHAIR = FurnitureRegistry.woodSet("captains_chair", ROOM,
            wood -> new SeatBlock(wood.properties(), boxes(box(1, 0, 1.5, 15, 10.5, 14.5), box(1, 0, 13, 15, 16, 15.5)), 10));
    /** Only the player who placed it can open or break it, like a safe. */
    public static final DeferredBlock<TreasureChestBlock> TREASURE_CHEST = FurnitureRegistry.register("treasure_chest", ROOM,
            () -> new TreasureChestBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).strength(5.0F, 1200.0F)
                    .sound(SoundType.WOOD).noOcclusion(), boxes(box(1, 0, 1.5, 15, 14.5, 14.5))));
    public static final DeferredBlock<PortholeBlock> PORTHOLE = FurnitureRegistry.register("porthole", ROOM,
            () -> new PortholeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CUT_COPPER).noOcclusion(), boxes(box(0, 0, 6, 16, 16, 10))));
    /** A lamp like any other, so switches, panels and timers work it. */
    public static final DeferredBlock<SwitchableFurnitureBlock> SHIP_LANTERN = FurnitureRegistry.register("ship_lantern", ROOM,
            () -> new SwitchableFurnitureBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(1.5F)
                    .sound(SoundType.LANTERN).noOcclusion().lightLevel(SwitchableFurnitureBlock.lightWhenOn(14)),
                    boxes(box(4, 0, 4, 12, 12, 12))));
    public static final DeferredBlock<FurnitureBlock> ANCHOR = FurnitureRegistry.register("anchor", ROOM,
            () -> new FurnitureBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0F).sound(SoundType.ANVIL)
                    .noOcclusion(), boxes(box(2, 0, 7, 14, 16, 9))));
    public static final DeferredBlock<FurnitureBlock> LIFEBUOY = FurnitureRegistry.register("lifebuoy", ROOM,
            () -> new FurnitureBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.5F).sound(SoundType.WOOL)
                    .noOcclusion().noCollission(), boxes(box(2, 2, 14, 14, 14, 16))));
    public static final DeferredBlock<FurnitureBlock> ROPE_COIL = FurnitureRegistry.register("rope_coil", ROOM,
            () -> new FurnitureBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.5F).sound(SoundType.WOOL)
                    .noOcclusion(), boxes(box(2, 0, 2, 14, 4.5, 14))));
    public static final DeferredBlock<FurnitureBlock> SHIP_IN_A_BOTTLE = FurnitureRegistry.register("ship_in_a_bottle", ROOM,
            () -> new FurnitureBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(0.5F).sound(SoundType.GLASS)
                    .noOcclusion(), boxes(box(1, 0, 5.5, 15, 8, 10.5))));
    public static final DeferredBlock<FurnitureBlock> SEA_CHART = FurnitureRegistry.register("sea_chart", ROOM,
            () -> new FurnitureBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(0.5F).sound(SoundType.WOOD)
                    .noOcclusion().noCollission(), boxes(box(0.5, 0.5, 15, 15.5, 15.5, 16))));

    static {
        FurnitureRegistry.flammable(ROPE_COIL, 30, 60);
        FurnitureRegistry.flammable(LIFEBUOY, 30, 60);
    }

    private HarborFurniture() {
    }

    public static void init() {
    }
}
