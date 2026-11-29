package com.reiko45.furniture.playground;

import static com.reiko45.furniture.core.ShapeUtil.box;
import static com.reiko45.furniture.core.ShapeUtil.boxes;

import com.reiko45.furniture.core.ColorSet;
import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.WoodSet;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.registry.ModBlockEntities;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Playground and backyard: a swing that swings, a slide, a trampoline, a sandbox, a seesaw, a garden
 * fountain and a bird bath, a picnic table and garden gnomes.
 */
public final class PlaygroundFurniture {
    private static final Room ROOM = Room.PLAYGROUND;

    public static final WoodSet<SwingBlock> SWING = FurnitureRegistry.woodSet("swing", ROOM,
            wood -> new SwingBlock(wood.properties().noOcclusion(),
                    boxes(box(0, 0, 6, 2, 16, 10), box(14, 0, 6, 16, 16, 10), box(3, 4, 6, 13, 7, 10)),
                    boxes(box(0, 0, 6, 2, 16, 10), box(14, 0, 6, 16, 16, 10), box(0, 13, 7, 16, 15, 9))));
    public static final ColorSet<SlideBlock> SLIDE = FurnitureRegistry.colorSet("slide", ROOM,
            color -> new SlideBlock(BlockBehaviour.Properties.of().mapColor(color.getMapColor()).strength(1.5F).sound(SoundType.STONE)
                    .noOcclusion()), false);
    public static final ColorSet<TrampolineBlock> TRAMPOLINE = FurnitureRegistry.colorSet("trampoline", ROOM,
            color -> new TrampolineBlock(BlockBehaviour.Properties.of().mapColor(color.getMapColor()).strength(1.0F).sound(SoundType.WOOL)
                    .noOcclusion(), boxes(box(0, 9, 0, 16, 11, 16)), boxes(box(0, 0, 0, 2, 9, 2))), false);
    public static final WoodSet<SandboxBlock> SANDBOX = FurnitureRegistry.woodSet("sandbox", ROOM,
            wood -> new SandboxBlock(wood.properties().noOcclusion(), boxes(box(0, 0, 0, 16, 5, 16)), boxes(box(0, 0, 0, 2, 7, 2))));
    public static final ColorSet<SeesawBlock> SEESAW = FurnitureRegistry.colorSet("seesaw", ROOM,
            color -> new SeesawBlock(BlockBehaviour.Properties.of().mapColor(color.getMapColor()).strength(1.5F).sound(SoundType.METAL)
                    .noOcclusion(), boxes(box(5, 0, 0, 11, 9, 16))), false);
    public static final DeferredBlock<WaterBasinBlock> GARDEN_FOUNTAIN = FurnitureRegistry.register("garden_fountain", ROOM,
            () -> new WaterBasinBlock(stone(), boxes(box(1, 0, 1, 15, 8, 15), box(6, 8, 6, 10, 15, 10)), true));
    public static final DeferredBlock<WaterBasinBlock> BIRD_BATH = FurnitureRegistry.register("bird_bath", ROOM,
            () -> new WaterBasinBlock(stone(), boxes(box(5, 0, 5, 11, 10, 11), box(2, 10, 2, 14, 13, 14)), false));
    public static final WoodSet<PicnicTableBlock> PICNIC_TABLE = FurnitureRegistry.woodSet("picnic_table", ROOM,
            wood -> new PicnicTableBlock(wood.properties().noOcclusion(),
                    boxes(box(0, 0, 0, 16, 7.5, 4), box(0, 0, 4, 16, 12.5, 12), box(0, 0, 12, 16, 7.5, 16))));
    public static final ColorSet<FurnitureBlock> GARDEN_GNOME = FurnitureRegistry.colorSet("garden_gnome", ROOM,
            color -> new FurnitureBlock(BlockBehaviour.Properties.of().mapColor(color.getMapColor()).strength(0.8F).sound(SoundType.STONE)
                    .noOcclusion(), boxes(box(5, 0, 5, 11, 12, 11))), false);

    @SuppressWarnings("DataFlowIssue")
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PlaygroundBlockEntity>> PLAYGROUND_BLOCK_ENTITY =
            ModBlockEntities.BLOCK_ENTITIES.register("playground", () -> BlockEntityType.Builder.of(PlaygroundBlockEntity::new,
                    ModBlockEntities.blocksOfType(PlaygroundBlockEntity.Moving.class)).build(null));

    private PlaygroundFurniture() {
    }

    public static void init() {
    }

    private static BlockBehaviour.Properties stone() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(2.0F).sound(SoundType.STONE).noOcclusion();
    }
}
