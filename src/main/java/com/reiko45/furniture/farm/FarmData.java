package com.reiko45.furniture.farm;

import static com.reiko45.furniture.farm.FarmFurniture.BUTTER;
import static com.reiko45.furniture.farm.FarmFurniture.BUTTER_CHURN;
import static com.reiko45.furniture.farm.FarmFurniture.FEEDING_TROUGH;
import static com.reiko45.furniture.farm.FarmFurniture.MILK_CAN;
import static com.reiko45.furniture.farm.FarmFurniture.NESTING_BOX;
import static com.reiko45.furniture.farm.FarmFurniture.SADDLE_RACK;
import static com.reiko45.furniture.farm.FarmFurniture.STABLE_DOOR;
import static com.reiko45.furniture.farm.FarmFurniture.STRAW_BALE;
import static com.reiko45.furniture.farm.FarmFurniture.WATER_TROUGH;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureBlockTagsProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import com.reiko45.furniture.kitchen.appliance.ApplianceBlock;
import com.reiko45.furniture.kitchen.appliance.ApplianceRecipe;
import com.reiko45.furniture.kitchen.appliance.ApplianceType;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.properties.DoorHingeSide;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;

/** Models, recipes, tags and texts for the farm and stable. */
public class FarmData implements RoomData {
    private static final Room ROOM = Room.FARM;

    private static String name(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }

    @Override
    public void models(FurnitureBlockStateProvider models) {
        for (FurnitureWood wood : FurnitureWood.values()) {
            FeedingTroughBlock trough = FEEDING_TROUGH.get(wood).get();
            ModelFile body = models.woodModel(name(trough) + "_body", models.template(FEEDING_TROUGH, "feeding_trough_body"), wood);
            ModelFile end = models.woodModel(name(trough) + "_end", models.template(FEEDING_TROUGH, "feeding_trough_end"), wood);
            trough(models, trough, body, end);
            models.woodItem(trough, models.template(FEEDING_TROUGH, "feeding_trough_item"), wood);

            stableDoor(models, STABLE_DOOR.get(wood).get(), wood);
        }
        models.woodFacing(SADDLE_RACK, "saddle_rack");
        models.woodFacing(NESTING_BOX, "nesting_box");
        models.singleFacing(WATER_TROUGH.get(), ROOM, "water_trough");
        models.singleFacing(STRAW_BALE.get(), ROOM, "straw_bale");

        ModelFile can = models.existingTemplate(ROOM, "milk_can");
        models.facingBlock(MILK_CAN.get(), state -> can, MilkCanBlock.MILK);
        models.blockItem(MILK_CAN.get(), models.template(ROOM, "milk_can"));

        ModelFile churn = models.existingTemplate(ROOM, "butter_churn");
        ModelFile churning = models.existingTemplate(ROOM, "butter_churn_on");
        models.facingBlock(BUTTER_CHURN.get(), state -> state.getValue(ApplianceBlock.RUNNING) ? churning : churn);
        models.blockItem(BUTTER_CHURN.get(), models.template(ROOM, "butter_churn"));

        models.itemModels().basicItem(BUTTER.get());
    }

    /** The trough itself, plus an end board on each side that doesn't join another trough. */
    private static void trough(FurnitureBlockStateProvider models, FeedingTroughBlock block, ModelFile body, ModelFile end) {
        var builder = models.getMultipartBuilder(block);
        for (Direction facing : Direction.Plane.HORIZONTAL) {
            int y = FurnitureBlockStateProvider.yRot(facing);
            builder.part().modelFile(body).rotationY(y).addModel().condition(FeedingTroughBlock.FACING, facing).end();
            builder.part().modelFile(end).rotationY(y).addModel()
                    .condition(FeedingTroughBlock.FACING, facing).condition(FeedingTroughBlock.LEFT, false).end();
            builder.part().modelFile(end).rotationY((y + 180) % 360).addModel()
                    .condition(FeedingTroughBlock.FACING, facing).condition(FeedingTroughBlock.RIGHT, false).end();
        }
    }

    /**
     * Stable doors follow the vanilla door layout like the French door: the closed model is turned by facing,
     * and opening turns it a further quarter. The top half also turns when only the top is open. The door
     * looks the same from both sides, so the hinge side needs no model of its own.
     */
    private static void stableDoor(FurnitureBlockStateProvider models, StableDoorBlock door, FurnitureWood wood) {
        String name = name(door);
        ModelFile bottom = models.woodModel(name + "_bottom", models.template(STABLE_DOOR, "stable_door_bottom"), wood);
        ModelFile top = models.woodModel(name + "_top", models.template(STABLE_DOOR, "stable_door_top"), wood);
        models.getVariantBuilder(door).forAllStatesExcept(state -> {
            Direction facing = state.getValue(DoorBlock.FACING);
            boolean upper = state.getValue(DoorBlock.HALF) == DoubleBlockHalf.UPPER;
            boolean open = state.getValue(DoorBlock.OPEN) || upper && state.getValue(StableDoorBlock.TOP_OPEN);
            boolean leftHinge = state.getValue(DoorBlock.HINGE) == DoorHingeSide.LEFT;
            int y = switch (facing) {
                case SOUTH -> 90;
                case WEST -> 180;
                case NORTH -> 270;
                default -> 0;
            };
            if (open) {
                y = (y + (leftHinge ? 90 : 270)) % 360;
            }
            return ConfiguredModel.builder().modelFile(upper ? top : bottom).rotationY(y).build();
        }, DoorBlock.POWERED);
        models.woodItem(door, models.template(STABLE_DOOR, "stable_door_item"), wood);
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        Map<Character, Ingredient> stick = Map.of('T', Ingredient.of(Items.STICK));
        recipes.woodShaped(output, FEEDING_TROUGH, 2, wood -> Map.of(), "P P", "SSS");
        recipes.woodShaped(output, SADDLE_RACK, 1, wood -> stick, "TPT", "T T");
        recipes.woodShaped(output, STABLE_DOOR, 2, wood -> stick, "PP", "TT", "PP");
        recipes.woodShaped(output, NESTING_BOX, 1, wood -> Map.of('W', Ingredient.of(Items.WHEAT)), "P P", "PWP");
        recipes.shaped(WATER_TROUGH.get(), 1, "S S", "SSS").define('S', Items.STONE)
                .unlockedBy("has_stone", FurnitureRecipeProvider.hasItem(Items.STONE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, STRAW_BALE.get(), 2).requires(Items.HAY_BLOCK).requires(Items.STRING)
                .unlockedBy("has_hay_block", FurnitureRecipeProvider.hasItem(Items.HAY_BLOCK)).save(output);
        recipes.shaped(BUTTER_CHURN.get(), 1, " T ", "P P", "PIP").define('T', Items.STICK).define('P', ItemTags.PLANKS)
                .define('I', Items.IRON_INGOT).unlockedBy("has_milk_bucket", FurnitureRecipeProvider.hasItem(Items.MILK_BUCKET)).save(output);
        recipes.shaped(MILK_CAN.get(), 1, " N ", "I I", "III").define('N', Items.IRON_NUGGET).define('I', Items.IRON_INGOT)
                .unlockedBy("has_milk_bucket", FurnitureRecipeProvider.hasItem(Items.MILK_BUCKET)).save(output);

        // Butter from the churn; the bucket comes back.
        output.accept(ReikosFurniture.id("appliance/butter"), new ApplianceRecipe(ApplianceType.CHURN.id(),
                List.of(Ingredient.of(Items.MILK_BUCKET)), new ItemStack(BUTTER.get(), 2), 100), null);
    }

    @Override
    public void tags(FurnitureBlockTagsProvider tags) {
        STABLE_DOOR.all().forEach(door -> tags.tagFor(BlockTags.WOODEN_DOORS).add(door.get()));
    }

    @Override
    public void translations(BiConsumer<String, String> add) {
        add.accept(BUTTER.get().getDescriptionId(), "Butter");
    }
}
