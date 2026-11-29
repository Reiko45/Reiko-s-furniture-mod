package com.reiko45.furniture.lab;

import static com.reiko45.furniture.core.ShapeUtil.box;
import static com.reiko45.furniture.core.ShapeUtil.boxes;

import com.reiko45.furniture.core.ColorSet;
import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.WoodSet;
import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import com.reiko45.furniture.core.display.DisplayFurnitureBlock;
import com.reiko45.furniture.core.display.DisplaySlot;
import com.reiko45.furniture.kitchen.CounterBlock;
import java.util.List;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

/**
 * Lab and observatory: an alembic that brews potions, potion shelves, specimen jars, a lab bench, a
 * telescope to look through, a star chart, a moon calendar that follows the moon, a plasma lamp and a
 * microscope.
 */
public final class LabFurniture {
    private static final Room ROOM = Room.LAB;

    public static final DeferredBlock<AlembicBlock> ALEMBIC = FurnitureRegistry.register("alembic", ROOM,
            () -> new AlembicBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(0.5F).sound(SoundType.GLASS)
                    .lightLevel(state -> 1).noOcclusion()));
    public static final WoodSet<PotionShelfBlock> POTION_SHELF = FurnitureRegistry.woodSet("potion_shelf", ROOM,
            wood -> new PotionShelfBlock(wood.properties(), boxes(box(0, 1, 9, 16, 16, 16))));
    /** Something floating in colored liquid; right-click with anything to put it in the jar. */
    public static final ColorSet<DisplayFurnitureBlock> SPECIMEN_JAR = FurnitureRegistry.colorSet("specimen_jar", ROOM,
            color -> new DisplayFurnitureBlock(glass(color.getMapColor()), boxes(box(4, 0, 4, 12, 11.5, 12)),
                    List.of(new DisplaySlot(8, 2, 8, false, 0.38F))), false);
    /** Cupboards under a black worktop; lab benches form corners like kitchen counters. */
    public static final DeferredBlock<CounterBlock> LAB_BENCH = FurnitureRegistry.register("lab_bench", ROOM,
            () -> new CounterBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(2.0F).sound(SoundType.STONE).noOcclusion(),
                    3, boxes(box(0, 0, 0, 16, 16, 16))));
    public static final DeferredBlock<TelescopeBlock> TELESCOPE = FurnitureRegistry.register("telescope", ROOM,
            () -> new TelescopeBlock(metal(MapColor.GOLD), boxes(box(3, 0, 3, 13, 16, 13))));
    public static final DeferredBlock<com.reiko45.furniture.core.block.FurnitureBlock> STAR_CHART = FurnitureRegistry.register(
            "star_chart", ROOM, () -> new com.reiko45.furniture.core.block.FurnitureBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE).strength(0.5F).sound(SoundType.WOOD).noOcclusion().noCollission(),
                    boxes(box(0.5, 0.5, 15, 15.5, 15.5, 16))));
    public static final DeferredBlock<MoonCalendarBlock> MOON_CALENDAR = FurnitureRegistry.register("moon_calendar", ROOM,
            () -> new MoonCalendarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE).strength(0.5F).sound(SoundType.WOOD)
                    .noOcclusion().noCollission(), boxes(box(2, 2, 15, 14, 14, 16))));
    public static final DeferredBlock<PlasmaLampBlock> PLASMA_LAMP = FurnitureRegistry.register("plasma_lamp", ROOM,
            () -> new PlasmaLampBlock(glass(MapColor.COLOR_PURPLE).lightLevel(SwitchableFurnitureBlock.lightWhenOn(10)),
                    boxes(box(4, 0, 4, 12, 11, 12))));
    /** Put something under the lens (anything at all) to have a closer look. */
    public static final DeferredBlock<DisplayFurnitureBlock> MICROSCOPE = FurnitureRegistry.register("microscope", ROOM,
            () -> new DisplayFurnitureBlock(metal(MapColor.SNOW), boxes(box(4, 0, 3, 12, 13, 13)),
                    List.of(new DisplaySlot(8, 4.6F, 7, true, 0.25F))));

    private LabFurniture() {
    }

    public static void init() {
    }

    private static BlockBehaviour.Properties glass(MapColor color) {
        return BlockBehaviour.Properties.of().mapColor(color).strength(0.5F).sound(SoundType.GLASS).noOcclusion();
    }

    private static BlockBehaviour.Properties metal(MapColor color) {
        return BlockBehaviour.Properties.of().mapColor(color).strength(1.5F).sound(SoundType.METAL).noOcclusion();
    }
}
