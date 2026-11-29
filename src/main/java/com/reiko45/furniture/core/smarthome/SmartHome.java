package com.reiko45.furniture.core.smarthome;

import static com.reiko45.furniture.core.ShapeUtil.box;
import static com.reiko45.furniture.core.ShapeUtil.boxes;

import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.registry.ModBlockEntities;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Smart home controls (in the decor section): a control panel that works lights, screens and window
 * coverings from one place, a lamp timer and a motion sensor. Link devices the same way as with a light
 * switch: sneak and right-click them with the item, then place it.
 */
public final class SmartHome {
    public static final DeferredBlock<ControlPanelBlock> CONTROL_PANEL = FurnitureRegistry.register("control_panel", Room.DECOR,
            () -> new ControlPanelBlock(properties().lightLevel(state -> 4), boxes(box(3, 3, 15, 13, 13, 16))),
            (block, room) -> new DeviceLinkItem(block, new Item.Properties(), room, Devices::isDevice, "device",
                    "item.reikos_furniture.control_panel.tooltip"));
    public static final DeferredBlock<LampTimerBlock> LAMP_TIMER = FurnitureRegistry.register("lamp_timer", Room.DECOR,
            () -> new LampTimerBlock(properties(), boxes(box(5, 4, 15, 11, 12, 16))),
            (block, room) -> new DeviceLinkItem(block, new Item.Properties(), room, Devices::isTimed, "device",
                    "item.reikos_furniture.lamp_timer.tooltip"));
    public static final DeferredBlock<MotionSensorBlock> MOTION_SENSOR = FurnitureRegistry.register("motion_sensor", Room.DECOR,
            () -> new MotionSensorBlock(properties(), boxes(box(5.5, 7, 13.5, 10.5, 13, 16))),
            (block, room) -> new DeviceLinkItem(block, new Item.Properties(), room, Devices::isLight, "device",
                    "item.reikos_furniture.motion_sensor.tooltip"));

    @SuppressWarnings("DataFlowIssue")
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ControlPanelBlockEntity>> CONTROL_PANEL_BLOCK_ENTITY =
            ModBlockEntities.BLOCK_ENTITIES.register("control_panel", () -> BlockEntityType.Builder.of(ControlPanelBlockEntity::new,
                    CONTROL_PANEL.get()).build(null));
    @SuppressWarnings("DataFlowIssue")
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LampTimerBlockEntity>> LAMP_TIMER_BLOCK_ENTITY =
            ModBlockEntities.BLOCK_ENTITIES.register("lamp_timer", () -> BlockEntityType.Builder.of(LampTimerBlockEntity::new,
                    LAMP_TIMER.get()).build(null));
    @SuppressWarnings("DataFlowIssue")
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MotionSensorBlockEntity>> MOTION_SENSOR_BLOCK_ENTITY =
            ModBlockEntities.BLOCK_ENTITIES.register("motion_sensor", () -> BlockEntityType.Builder.of(MotionSensorBlockEntity::new,
                    MOTION_SENSOR.get()).build(null));

    private SmartHome() {
    }

    public static void init() {
    }

    private static BlockBehaviour.Properties properties() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).strength(0.5F).sound(SoundType.STONE).noCollission().noOcclusion();
    }
}
