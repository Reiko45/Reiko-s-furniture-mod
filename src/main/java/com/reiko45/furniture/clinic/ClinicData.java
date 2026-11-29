package com.reiko45.furniture.clinic;

import static com.reiko45.furniture.clinic.ClinicFurniture.DOCTORS_SCALE;
import static com.reiko45.furniture.clinic.ClinicFurniture.EYE_CHART;
import static com.reiko45.furniture.clinic.ClinicFurniture.FIRST_AID_CABINET;
import static com.reiko45.furniture.clinic.ClinicFurniture.IV_STAND;
import static com.reiko45.furniture.clinic.ClinicFurniture.MEDICAL_BED;
import static com.reiko45.furniture.clinic.ClinicFurniture.PRIVACY_SCREEN;
import static com.reiko45.furniture.clinic.ClinicFurniture.WHEELCHAIR;
import static com.reiko45.furniture.clinic.ClinicFurniture.XRAY_LIGHTBOX;

import com.reiko45.furniture.core.FurnitureTags;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureBlockTagsProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;

/** Models, recipes and tags for the clinic. */
public class ClinicData implements RoomData {
    private static final Room ROOM = Room.CLINIC;

    @Override
    public void models(FurnitureBlockStateProvider models) {
        models.colorFacing(MEDICAL_BED, "medical_bed");
        for (DyeColor color : DyeColor.values()) {
            Block screen = PRIVACY_SCREEN.get(color).get();
            String name = BuiltInRegistries.BLOCK.getKey(screen).getPath();
            models.tallBlock(screen, models.woolModel(name + "_lower", models.template(PRIVACY_SCREEN, "privacy_screen_lower"), color),
                    models.woolModel(name + "_upper", models.template(PRIVACY_SCREEN, "privacy_screen_upper"), color));
            models.woolItem(PRIVACY_SCREEN, color, "privacy_screen_item");
        }
        models.singleFacingOpenable(FIRST_AID_CABINET.get(), ROOM, "first_aid_cabinet");
        models.singleFacingLit(XRAY_LIGHTBOX.get(), ROOM, "xray_lightbox");
        models.tallBlock(IV_STAND.get(), models.existingTemplate(ROOM, "iv_stand_lower"), models.existingTemplate(ROOM, "iv_stand_upper"));
        models.blockItem(IV_STAND.get(), models.template(ROOM, "iv_stand_item"));
        models.singleFacing(WHEELCHAIR.get(), ROOM, "wheelchair");
        models.singleFacing(EYE_CHART.get(), ROOM, "eye_chart");
        models.singleFacing(DOCTORS_SCALE.get(), ROOM, "doctors_scale");
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        for (DyeColor color : DyeColor.values()) {
            Item wool = item(color.getName() + "_wool");
            recipes.shaped(MEDICAL_BED.get(color).get(), 1, "WSS", "III").define('W', wool).define('S', Items.WHITE_WOOL)
                    .define('I', Items.IRON_INGOT).unlockedBy("has_wool", FurnitureRecipeProvider.hasItem(wool)).save(output);
            recipes.shaped(PRIVACY_SCREEN.get(color).get(), 1, "BWB", "BWB").define('B', Items.IRON_BARS).define('W', wool)
                    .unlockedBy("has_wool", FurnitureRecipeProvider.hasItem(wool)).save(output);
        }
        recipes.shaped(FIRST_AID_CABINET.get(), 1, "WRW", "WCW").define('W', Items.WHITE_CONCRETE).define('R', Items.RED_DYE)
                .define('C', Items.CHEST).unlockedBy("has_chest", FurnitureRecipeProvider.hasItem(Items.CHEST)).save(output);
        recipes.shaped(XRAY_LIGHTBOX.get(), 1, "NBN", "NGN").define('N', Items.IRON_NUGGET).define('B', Items.BONE)
                .define('G', Items.GLOWSTONE_DUST).unlockedBy("has_bone", FurnitureRecipeProvider.hasItem(Items.BONE)).save(output);
        recipes.shaped(IV_STAND.get(), 1, "B", "R", "I").define('B', Items.GLASS_BOTTLE).define('R', Items.IRON_BARS)
                .define('I', Items.IRON_INGOT).unlockedBy("has_glass_bottle", FurnitureRecipeProvider.hasItem(Items.GLASS_BOTTLE)).save(output);
        recipes.shaped(WHEELCHAIR.get(), 1, "I  ", "IWW", "I I").define('I', Items.IRON_INGOT).define('W', Items.BLUE_WOOL)
                .unlockedBy("has_iron_ingot", FurnitureRecipeProvider.hasItem(Items.IRON_INGOT)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, EYE_CHART.get()).requires(Items.PAPER).requires(Items.PAPER)
                .requires(Items.INK_SAC).unlockedBy("has_paper", FurnitureRecipeProvider.hasItem(Items.PAPER)).save(output);
        recipes.shaped(DOCTORS_SCALE.get(), 1, "I", "I", "H").define('I', Items.IRON_INGOT).define('H', Items.HEAVY_WEIGHTED_PRESSURE_PLATE)
                .unlockedBy("has_iron_ingot", FurnitureRecipeProvider.hasItem(Items.IRON_INGOT)).save(output);
    }

    @Override
    public void tags(FurnitureBlockTagsProvider tags) {
        tags.tagFor(FurnitureTags.LAMPS).add(XRAY_LIGHTBOX.get());
    }

    private static Item item(String name) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(name));
    }
}
