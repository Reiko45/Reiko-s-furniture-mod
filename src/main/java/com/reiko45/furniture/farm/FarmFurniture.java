package com.reiko45.furniture.farm;

import static com.reiko45.furniture.core.ShapeUtil.box;
import static com.reiko45.furniture.core.ShapeUtil.boxes;

import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.WoodSet;
import com.reiko45.furniture.core.block.SeatBlock;
import com.reiko45.furniture.core.registry.ModItems;
import com.reiko45.furniture.decor.DecorFurniture;
import com.reiko45.furniture.kitchen.appliance.ApplianceBlock;
import com.reiko45.furniture.kitchen.appliance.ApplianceType;
import com.reiko45.furniture.playground.WaterBasinBlock;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

/**
 * Farm and stable: feeding troughs that feed (and match up) the animals, a water trough, straw bales to sit
 * on, saddle racks, stable doors whose top half opens on its own, nesting boxes the hens lay in, a butter
 * churn and a milk can.
 */
public final class FarmFurniture {
    private static final Room ROOM = Room.FARM;

    public static final WoodSet<FeedingTroughBlock> FEEDING_TROUGH = FurnitureRegistry.woodSet("feeding_trough", ROOM,
            wood -> new FeedingTroughBlock(wood.properties(), boxes(box(0, 0, 2, 16, 8, 14))));
    public static final DeferredBlock<WaterBasinBlock> WATER_TROUGH = FurnitureRegistry.register("water_trough", ROOM,
            () -> new WaterBasinBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(2.0F).sound(SoundType.STONE)
                    .noOcclusion(), boxes(box(0, 0, 2, 16, 9, 14)), false));
    public static final DeferredBlock<SeatBlock> STRAW_BALE = FurnitureRegistry.register("straw_bale", ROOM,
            () -> new SeatBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).noOcclusion(), boxes(box(0, 0, 2, 16, 10, 14)), 10));
    public static final WoodSet<SaddleRackBlock> SADDLE_RACK = FurnitureRegistry.woodSet("saddle_rack", ROOM,
            wood -> new SaddleRackBlock(wood.properties(), boxes(box(2, 1, 14.75, 14, 15, 16), box(5.5, 7, 7, 10.5, 10, 14.75))));
    public static final WoodSet<StableDoorBlock> STABLE_DOOR = FurnitureRegistry.woodSet("stable_door", ROOM,
            wood -> new StableDoorBlock(DecorFurniture.blockSetType(wood), wood.properties()));
    public static final WoodSet<NestingBoxBlock> NESTING_BOX = FurnitureRegistry.woodSet("nesting_box", ROOM,
            wood -> new NestingBoxBlock(wood.properties(), boxes(box(1, 0, 1, 15, 12, 15))));
    /** Churns a bucket of milk into butter. */
    public static final DeferredBlock<ApplianceBlock> BUTTER_CHURN = FurnitureRegistry.register("butter_churn", ROOM,
            () -> new ApplianceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(1.5F).sound(SoundType.WOOD)
                    .noOcclusion(), boxes(box(4, 0, 4, 12, 12, 12), box(7, 12, 7, 9, 16, 9)), ApplianceType.CHURN));
    public static final DeferredBlock<MilkCanBlock> MILK_CAN = FurnitureRegistry.register("milk_can", ROOM,
            () -> new MilkCanBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(1.5F).sound(SoundType.METAL)
                    .noOcclusion(), boxes(box(4.5, 0, 4.5, 11.5, 12, 11.5), box(5.5, 12, 5.5, 10.5, 14, 10.5))));

    public static final DeferredItem<Item> BUTTER = ModItems.ITEMS.register("butter", () -> new Item(new Item.Properties()
            .food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build())));

    static {
        FurnitureRegistry.flammable(STRAW_BALE, 60, 20); // like a hay bale
        FurnitureRegistry.flammable(BUTTER_CHURN, 5, 20);
    }

    private FarmFurniture() {
    }

    public static void init() {
    }
}
