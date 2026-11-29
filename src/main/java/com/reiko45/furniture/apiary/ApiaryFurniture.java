package com.reiko45.furniture.apiary;

import static com.reiko45.furniture.core.ShapeUtil.box;
import static com.reiko45.furniture.core.ShapeUtil.boxes;

import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.WoodSet;
import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import com.reiko45.furniture.core.display.DisplaySlot;
import com.reiko45.furniture.greenhouse.PlantHolderBlock;
import com.reiko45.furniture.kitchen.appliance.ApplianceBlock;
import com.reiko45.furniture.kitchen.appliance.ApplianceType;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.common.world.poi.ExtendPoiTypesEvent;
import net.neoforged.neoforge.registries.DeferredBlock;

/**
 * Apiary and candle shop: hive boxes that bees live in, a honey extractor, a candle maker, shelves for honey
 * and candles, a flower cart, a candelabra and a bee smoker.
 */
public final class ApiaryFurniture {
    private static final Room ROOM = Room.APIARY;

    public static final WoodSet<HiveBoxBlock> HIVE_BOX = FurnitureRegistry.woodSet("hive_box", ROOM,
            wood -> new HiveBoxBlock(wood.properties().strength(0.6F).sound(SoundType.WOOD)));
    public static final WoodSet<PlantHolderBlock> FLOWER_CART = FurnitureRegistry.woodSet("flower_cart", ROOM,
            wood -> new PlantHolderBlock(wood.properties(), boxes(box(0, 0, 2, 16, 9, 14)),
                    List.of(DisplaySlot.plant(3.5F, 9, 8, 0.7F), DisplaySlot.plant(8, 9, 8, 0.7F), DisplaySlot.plant(12.5F, 9, 8, 0.7F))));
    public static final WoodSet<HoneyShelfBlock> HONEY_SHELF = FurnitureRegistry.woodSet("honey_shelf", ROOM,
            wood -> new HoneyShelfBlock(wood.properties(), boxes(box(0, 1, 9, 16, 16, 16))));
    /** Spins honey out of honeycomb into a bottle. */
    public static final DeferredBlock<ApplianceBlock> HONEY_EXTRACTOR = FurnitureRegistry.register("honey_extractor", ROOM,
            () -> new ApplianceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(1.5F).sound(SoundType.METAL)
                    .noOcclusion(), boxes(box(3, 0, 3, 13, 14, 13)), ApplianceType.HONEY_EXTRACTOR));
    /** Dips candles from honeycomb and string; add a dye for a colored one. */
    public static final DeferredBlock<ApplianceBlock> CANDLE_MAKER = FurnitureRegistry.register("candle_maker", ROOM,
            () -> new ApplianceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(1.5F).sound(SoundType.WOOD)
                    .noOcclusion(), boxes(box(1, 0, 3, 15, 12, 13)), ApplianceType.CANDLE_MAKER));
    public static final DeferredBlock<CandelabraBlock> CANDELABRA = FurnitureRegistry.register("candelabra", ROOM,
            () -> new CandelabraBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).strength(1.0F).sound(SoundType.METAL)
                    .noOcclusion().lightLevel(SwitchableFurnitureBlock.lightWhenOn(12)), boxes(box(3, 0, 6, 13, 15, 10))));
    public static final DeferredBlock<BeeSmokerBlock> BEE_SMOKER = FurnitureRegistry.register("bee_smoker", ROOM,
            () -> new BeeSmokerBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(1.0F).sound(SoundType.METAL)
                    .noOcclusion(), boxes(box(5, 0, 4, 11, 12, 12))));

    static {
        FurnitureRegistry.flammable(CANDLE_MAKER, 5, 20);
    }

    private ApiaryFurniture() {
    }

    public static void init() {
    }

    /** Mod bus: hive boxes (every wood, other mods' too) are homes bees look for, like beehives. */
    public static void onExtendPoiTypes(ExtendPoiTypesEvent event) {
        for (Block block : BuiltInRegistries.BLOCK) {
            if (block instanceof HiveBoxBlock) {
                event.addBlockToPoi(PoiTypes.BEEHIVE, block);
            }
        }
    }
}
