package com.reiko45.furniture.cafe;

import static com.reiko45.furniture.core.ShapeUtil.box;
import static com.reiko45.furniture.core.ShapeUtil.boxes;

import com.reiko45.furniture.core.ColorSet;
import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.WoodSet;
import com.reiko45.furniture.core.block.FurnitureStorageBlock;
import com.reiko45.furniture.core.block.SeatBlock;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.display.DisplayFurnitureBlock;
import com.reiko45.furniture.core.display.DisplaySlot;
import com.reiko45.furniture.core.registry.ModItems;
import com.reiko45.furniture.core.registry.ModSounds;
import com.reiko45.furniture.kitchen.appliance.ApplianceBlock;
import com.reiko45.furniture.kitchen.appliance.ApplianceType;
import java.util.List;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

/**
 * Café and bakery: an oven and an ice cream maker (both appliances), cake display cases and bakery
 * shelves that show what is put in them, a cash register, booth seats that join up, bistro tables and
 * chairs, a cake stand and stand mixers; and the pastries and ice cream they make.
 */
public final class CafeFurniture {
    private static final Room ROOM = Room.CAFE;

    /** Bakes bread, cookies, cakes, pies and pastries. */
    public static final DeferredBlock<ApplianceBlock> OVEN = FurnitureRegistry.register("oven", ROOM,
            () -> new ApplianceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(2.0F)
                    .sound(SoundType.METAL).noOcclusion().lightLevel(state -> state.getValue(ApplianceBlock.RUNNING) ? 7 : 0),
                    boxes(box(0, 0, 0.5, 16, 16, 16)), ApplianceType.OVEN));

    /** Churns ice cream in three flavors. */
    public static final DeferredBlock<ApplianceBlock> ICE_CREAM_MAKER = FurnitureRegistry.register("ice_cream_maker", ROOM,
            () -> new ApplianceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(1.5F)
                    .sound(SoundType.METAL).noOcclusion(), boxes(box(3, 0, 3, 13, 14, 13)), ApplianceType.ICE_CREAM_MAKER));

    /** A glass counter that shows three cakes or pastries. */
    public static final WoodSet<DisplayFurnitureBlock> CAKE_DISPLAY_CASE = FurnitureRegistry.woodSet("cake_display_case", ROOM,
            wood -> new DisplayFurnitureBlock(wood.properties().noOcclusion(), boxes(box(0, 0, 1, 16, 16, 16)), List.of(
                    new DisplaySlot(3.5F, 8.5F, 8.5F, false, 0.4F),
                    new DisplaySlot(8, 8.5F, 8.5F, false, 0.4F),
                    new DisplaySlot(12.5F, 8.5F, 8.5F, false, 0.4F))));

    /** A wall shelf with a basket rim, for three loaves. */
    public static final WoodSet<DisplayFurnitureBlock> BAKERY_SHELF = FurnitureRegistry.woodSet("bakery_shelf", ROOM,
            wood -> new DisplayFurnitureBlock(wood.properties(), boxes(box(0, 4, 7, 16, 12, 16)), List.of(
                    new DisplaySlot(3.5F, 6, 11.5F, false, 0.35F),
                    new DisplaySlot(8, 6, 11.5F, false, 0.35F),
                    new DisplaySlot(12.5F, 6, 11.5F, false, 0.35F))));

    /** A till with a drawer of nine slots that rings as it opens. */
    public static final DeferredBlock<FurnitureStorageBlock> CASH_REGISTER = FurnitureRegistry.register("cash_register", ROOM,
            () -> new FurnitureStorageBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(1.5F)
                    .sound(SoundType.METAL).noOcclusion(), 1, boxes(box(3, 0, 3, 13, 9, 13))) {
                @Override
                public SoundEvent openSound() {
                    return ModSounds.CASH_REGISTER.get();
                }
            });

    /** High-backed booth seats; they join each other (not sofas) into long or L-shaped booths. */
    public static final ColorSet<BoothSeatBlock> BOOTH_SEAT = FurnitureRegistry.colorSet("booth_seat", ROOM,
            color -> new BoothSeatBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).mapColor(color.getMapColor())
                    .strength(0.8F).noOcclusion()));

    /** A small round table on one leg. */
    public static final WoodSet<FurnitureBlock> BISTRO_TABLE = FurnitureRegistry.woodSet("bistro_table", ROOM,
            wood -> new FurnitureBlock(wood.properties(), boxes(box(2, 13, 2, 14, 14.5, 14), box(7, 0, 7, 9, 13, 9), box(4, 0, 4, 12, 1, 12))));

    /** A light café chair with a metal frame. */
    public static final WoodSet<SeatBlock> BISTRO_CHAIR = FurnitureRegistry.woodSet("bistro_chair", ROOM,
            wood -> new SeatBlock(wood.properties(), boxes(box(3, 0, 3, 13, 8, 13), box(3, 8, 11.5, 13, 16, 13)), 8));

    /** A tiered cake stand under a glass dome; shows one cake or pastry. */
    public static final DeferredBlock<DisplayFurnitureBlock> CAKE_STAND = FurnitureRegistry.register("cake_stand", ROOM,
            () -> new DisplayFurnitureBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.5F)
                    .sound(SoundType.GLASS).noOcclusion(), boxes(box(3, 0, 3, 13, 10, 13)),
                    List.of(new DisplaySlot(8, 3.5F, 8, false, 0.45F))));

    /** A stand mixer: right-click to run it for a few seconds. */
    public static final ColorSet<StandMixerBlock> STAND_MIXER = FurnitureRegistry.colorSet("stand_mixer", ROOM,
            color -> new StandMixerBlock(BlockBehaviour.Properties.of().mapColor(color.getMapColor()).strength(1.0F)
                    .sound(SoundType.METAL).noOcclusion()), false);

    public static final DeferredItem<Item> CROISSANT = food("croissant", 5, 0.5F);
    public static final DeferredItem<Item> CUPCAKE = food("cupcake", 4, 0.4F);
    public static final DeferredItem<Item> BERRY_MUFFIN = food("berry_muffin", 5, 0.5F);
    public static final DeferredItem<Item> CHOCOLATE_ICE_CREAM = food("chocolate_ice_cream", 4, 0.3F);
    public static final DeferredItem<Item> BERRY_ICE_CREAM = food("berry_ice_cream", 4, 0.3F);
    public static final DeferredItem<Item> MELON_ICE_CREAM = food("melon_ice_cream", 4, 0.3F);

    private CafeFurniture() {
    }

    public static void init() {
    }

    private static DeferredItem<Item> food(String name, int nutrition, float saturation) {
        return ModItems.ITEMS.register(name, () -> new Item(new Item.Properties()
                .food(new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build())));
    }
}
