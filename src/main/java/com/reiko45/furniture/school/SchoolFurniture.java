package com.reiko45.furniture.school;

import static com.reiko45.furniture.core.ShapeUtil.box;
import static com.reiko45.furniture.core.ShapeUtil.boxes;

import com.reiko45.furniture.core.ColorSet;
import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.WoodSet;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.block.FurnitureStorageBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

/**
 * Classroom and school: blackboards and whiteboards to write on, school desks, teacher's desks, cubby
 * shelves, an abacus, a school bell that rings on redstone, a pencil cup and an ABC poster.
 */
public final class SchoolFurniture {
    private static final Room ROOM = Room.SCHOOL;
    /** Chalk on the blackboard, blue marker on the whiteboard. */
    public static final int CHALK = 0xF0F0E8;
    public static final int MARKER = 0x2A4CB0;

    public static final DeferredBlock<BoardBlock> BLACKBOARD = FurnitureRegistry.register("blackboard", ROOM,
            () -> new BoardBlock(board(MapColor.COLOR_BLACK), boxes(box(0, 1, 14.5, 16, 15, 16)), CHALK));
    public static final DeferredBlock<BoardBlock> WHITEBOARD = FurnitureRegistry.register("whiteboard", ROOM,
            () -> new BoardBlock(board(MapColor.SNOW), boxes(box(0, 1, 14.5, 16, 15, 16)), MARKER));
    public static final WoodSet<SchoolDeskBlock> SCHOOL_DESK = FurnitureRegistry.woodSet("school_desk", ROOM,
            wood -> new SchoolDeskBlock(wood.properties(), boxes(box(1, 0, 1, 15, 12, 8), box(2, 0, 8, 14, 7, 15), box(2, 7, 14, 14, 15, 15))));
    public static final WoodSet<FurnitureStorageBlock> TEACHERS_DESK = FurnitureRegistry.woodSet("teachers_desk", ROOM,
            wood -> new FurnitureStorageBlock(wood.properties(), 2, boxes(box(0, 0, 1, 16, 15, 16))));
    public static final ColorSet<FurnitureStorageBlock> CUBBY_SHELF = FurnitureRegistry.colorSet("cubby_shelf", ROOM,
            color -> new FurnitureStorageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(color.getMapColor())
                    .noOcclusion(), 2, boxes(box(0, 0, 1, 16, 16, 16))));
    public static final DeferredBlock<AbacusBlock> ABACUS = FurnitureRegistry.register("abacus", ROOM,
            () -> new AbacusBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(0.8F).sound(SoundType.WOOD).noOcclusion(),
                    boxes(box(1, 0, 6, 15, 12, 10))));
    public static final DeferredBlock<SchoolBellBlock> SCHOOL_BELL = FurnitureRegistry.register("school_bell", ROOM,
            () -> new SchoolBellBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(1.0F).sound(SoundType.METAL)
                    .noOcclusion(), boxes(box(4, 4, 12, 12, 12, 16))));
    public static final DeferredBlock<FurnitureBlock> PENCIL_CUP = FurnitureRegistry.register("pencil_cup", ROOM,
            () -> new FurnitureBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_RED).strength(0.5F).sound(SoundType.DECORATED_POT)
                    .noOcclusion(), boxes(box(6, 0, 6, 10, 9, 10))));
    public static final DeferredBlock<FurnitureBlock> ABC_POSTER = FurnitureRegistry.register("abc_poster", ROOM,
            () -> new FurnitureBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.3F).sound(SoundType.WOOL)
                    .noOcclusion().noCollission(), boxes(box(1, 1, 15.5, 15, 15, 16))));

    private SchoolFurniture() {
    }

    public static void init() {
    }

    private static BlockBehaviour.Properties board(MapColor color) {
        return BlockBehaviour.Properties.of().mapColor(color).strength(1.0F).sound(SoundType.WOOD).noOcclusion();
    }
}
