package com.reiko45.furniture.core.smarthome;

import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.lighting.Lighting;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import java.util.function.BiConsumer;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.client.model.generators.ModelFile;

/** Models, recipes and texts for the smart home blocks. */
public class SmartHomeData implements RoomData {
    @Override
    public void models(FurnitureBlockStateProvider models) {
        models.singleFacing(SmartHome.CONTROL_PANEL.get(), Room.DECOR, "control_panel");
        ModelFile timer = models.existingTemplate(Room.DECOR, "lamp_timer");
        ModelFile timerOn = models.existingTemplate(Room.DECOR, "lamp_timer_on");
        models.facingBlock(SmartHome.LAMP_TIMER.get(), state -> state.getValue(LampTimerBlock.ACTIVE) ? timerOn : timer);
        models.blockItem(SmartHome.LAMP_TIMER.get(), models.template(Room.DECOR, "lamp_timer"));
        ModelFile sensor = models.existingTemplate(Room.DECOR, "motion_sensor");
        ModelFile sensorOn = models.existingTemplate(Room.DECOR, "motion_sensor_on");
        models.facingBlock(SmartHome.MOTION_SENSOR.get(), state -> state.getValue(MotionSensorBlock.POWERED) ? sensorOn : sensor,
                MotionSensorBlock.RANGE);
        models.blockItem(SmartHome.MOTION_SENSOR.get(), models.template(Room.DECOR, "motion_sensor"));
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, SmartHome.CONTROL_PANEL.get())
                .requires(Lighting.LIGHT_SWITCH.get()).requires(Items.GLASS_PANE).requires(Items.COMPARATOR)
                .unlockedBy("has_light_switch", FurnitureRecipeProvider.hasItem(Lighting.LIGHT_SWITCH.get())).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, SmartHome.LAMP_TIMER.get())
                .requires(Lighting.LIGHT_SWITCH.get()).requires(Items.CLOCK)
                .unlockedBy("has_light_switch", FurnitureRecipeProvider.hasItem(Lighting.LIGHT_SWITCH.get())).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, SmartHome.MOTION_SENSOR.get())
                .requires(Lighting.LIGHT_SWITCH.get()).requires(Items.OBSERVER)
                .unlockedBy("has_light_switch", FurnitureRecipeProvider.hasItem(Lighting.LIGHT_SWITCH.get())).save(output);
    }

    @Override
    public void translations(BiConsumer<String, String> add) {
        add.accept("item.reikos_furniture.control_panel.tooltip", "Sneak and right-click lamps, TVs, projectors, curtains, blinds"
                + " and light switches to link them (%s linked)");
        add.accept("item.reikos_furniture.lamp_timer.tooltip", "Sneak and right-click lamps, curtains and blinds to link them (%s linked)");
        add.accept("item.reikos_furniture.motion_sensor.tooltip", "Sneak and right-click lamps to link them (%s linked)");
        add.accept("message.reikos_furniture.device_linked", "Linked (%s of %s)");
        add.accept("message.reikos_furniture.device_unlinked", "Unlinked (%s of %s)");
        add.accept("message.reikos_furniture.device_full", "This already works %s of %s devices");
        add.accept("message.reikos_furniture.devices_too_far", "%s of the linked devices are more than %s blocks away and were left out");
        add.accept("message.reikos_furniture.panel_empty", "Nothing is linked to this panel yet");
        add.accept("message.reikos_furniture.sensor_range", "Motion sensor range: %s blocks");
        add.accept("smarthome.reikos_furniture.lights", "Lights (%s)");
        add.accept("smarthome.reikos_furniture.screens", "TV & projector (%s)");
        add.accept("smarthome.reikos_furniture.coverings", "Curtains & blinds (%s)");
        add.accept("smarthome.reikos_furniture.on", "On");
        add.accept("smarthome.reikos_furniture.off", "Off");
        add.accept("smarthome.reikos_furniture.open", "Open");
        add.accept("smarthome.reikos_furniture.close", "Close");
        add.accept("smarthome.reikos_furniture.scenes", "Scenes");
        add.accept("smarthome.reikos_furniture.movie_night", "Movie Night");
        add.accept("smarthome.reikos_furniture.good_morning", "Good Morning");
        add.accept("smarthome.reikos_furniture.good_night", "Good Night");
        add.accept("smarthome.reikos_furniture.all_off", "All Off");
        add.accept("smarthome.reikos_furniture.on_at", "Lights on at %s");
        add.accept("smarthome.reikos_furniture.off_at", "Lights off at %s");
        add.accept("smarthome.reikos_furniture.timer_hint", "Linked curtains and blinds close when the lights go on and open when they"
                + " go off.");
        add.accept("tooltip.reikos_furniture.devices", "Devices linked: %s");
        add.accept("tooltip.reikos_furniture.timer", "On from %s to %s");
        add.accept("tooltip.reikos_furniture.sensor_range", "Range: %s blocks");
    }
}
