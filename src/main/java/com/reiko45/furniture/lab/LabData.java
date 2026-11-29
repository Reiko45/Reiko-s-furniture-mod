package com.reiko45.furniture.lab;

import static com.reiko45.furniture.lab.LabFurniture.ALEMBIC;
import static com.reiko45.furniture.lab.LabFurniture.LAB_BENCH;
import static com.reiko45.furniture.lab.LabFurniture.MICROSCOPE;
import static com.reiko45.furniture.lab.LabFurniture.MOON_CALENDAR;
import static com.reiko45.furniture.lab.LabFurniture.PLASMA_LAMP;
import static com.reiko45.furniture.lab.LabFurniture.POTION_SHELF;
import static com.reiko45.furniture.lab.LabFurniture.SPECIMEN_JAR;
import static com.reiko45.furniture.lab.LabFurniture.STAR_CHART;
import static com.reiko45.furniture.lab.LabFurniture.TELESCOPE;

import com.reiko45.furniture.core.FurnitureTags;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureBlockTagsProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import com.reiko45.furniture.kitchen.CounterBlock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BrewingStandBlock;
import net.neoforged.neoforge.client.model.generators.ModelFile;

/** Models, recipes, tags and texts for the lab and observatory. */
public class LabData implements RoomData {
    private static final Room ROOM = Room.LAB;
    /** Moon phases in vanilla's order: 0 is the full moon. */
    public static final List<String> MOON_PHASES = List.of("Full Moon", "Waning Gibbous", "Last Quarter", "Waning Crescent",
            "New Moon", "Waxing Crescent", "First Quarter", "Waxing Gibbous");

    private static String name(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }

    @Override
    public void models(FurnitureBlockStateProvider models) {
        alembic(models);
        models.woodFacing(POTION_SHELF, "potion_shelf");
        for (DyeColor color : DyeColor.values()) {
            Block jar = SPECIMEN_JAR.get(color).get();
            ModelFile model = models.colorModel(name(jar), models.template(SPECIMEN_JAR, "specimen_jar"), "liquid",
                    ResourceLocation.withDefaultNamespace("block/" + color.getName() + "_stained_glass"));
            models.facingBlock(jar, state -> model);
            models.blockItem(jar, models.modLoc("block/" + name(jar)));
        }
        labBench(models);
        models.singleFacing(TELESCOPE.get(), ROOM, "telescope");
        models.singleFacing(STAR_CHART.get(), ROOM, "star_chart");
        ModelFile[] moons = new ModelFile[8];
        for (int phase = 0; phase < 8; phase++) {
            moons[phase] = models.models().withExistingParent("moon_calendar_" + phase, models.template(ROOM, "moon_calendar"))
                    .texture("moon", models.modLoc("block/lab/moon_" + phase));
        }
        models.facingBlock(MOON_CALENDAR.get(), state -> moons[state.getValue(MoonCalendarBlock.PHASE)]);
        models.blockItem(MOON_CALENDAR.get(), models.modLoc("block/moon_calendar_0"));
        models.singleFacingLit(PLASMA_LAMP.get(), ROOM, "plasma_lamp");
        models.singleFacing(MICROSCOPE.get(), ROOM, "microscope");
    }

    /** The stand turned by facing, plus a small flask for each bottle in the stand (as the brewing stand shows its bottles). */
    private static void alembic(FurnitureBlockStateProvider models) {
        ModelFile base = models.existingTemplate(ROOM, "alembic_base");
        var builder = models.getMultipartBuilder(ALEMBIC.get());
        for (Direction facing : Direction.Plane.HORIZONTAL) {
            int y = FurnitureBlockStateProvider.yRot(facing);
            builder.part().modelFile(base).rotationY(y).addModel().condition(AlembicBlock.FACING, facing).end();
            for (int i = 0; i < 3; i++) {
                builder.part().modelFile(models.existingTemplate(ROOM, "alembic_bottle_" + i)).rotationY(y).addModel()
                        .condition(AlembicBlock.FACING, facing).condition(BrewingStandBlock.HAS_BOTTLE[i], true).end();
            }
        }
        models.blockItem(ALEMBIC.get(), models.template(ROOM, "alembic_item"));
    }

    /** The lab bench uses the stone counter's shapes with white cupboards and a black worktop. */
    private static void labBench(FurnitureBlockStateProvider models) {
        Map<String, ModelFile> files = new HashMap<>();
        for (String variant : List.of("", "_open", "_inner", "_outer_left", "_outer_left_open", "_outer_right", "_outer_right_open")) {
            files.put(variant, models.models().withExistingParent("lab_bench" + variant, models.template(Room.STONE, "counter" + variant))
                    .texture("handle", models.modLoc("block/style/wrought_iron"))
                    .texture("side", ResourceLocation.withDefaultNamespace("block/white_concrete"))
                    .texture("top", ResourceLocation.withDefaultNamespace("block/black_concrete")));
        }
        models.facingBlock(LAB_BENCH.get(), state -> {
            boolean open = state.getValue(CounterBlock.OPEN);
            return switch (state.getValue(CounterBlock.SHAPE)) {
                case STRAIGHT -> files.get(open ? "_open" : "");
                case INNER -> files.get("_inner");
                case OUTER_LEFT -> files.get(open ? "_outer_left_open" : "_outer_left");
                case OUTER_RIGHT -> files.get(open ? "_outer_right_open" : "_outer_right");
            };
        });
        models.blockItem(LAB_BENCH.get(), models.modLoc("block/lab_bench"));
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BREWING, ALEMBIC.get()).requires(Items.BREWING_STAND).requires(Items.GLASS_BOTTLE)
                .requires(Items.COPPER_INGOT).unlockedBy("has_brewing_stand", FurnitureRecipeProvider.hasItem(Items.BREWING_STAND)).save(output);
        recipes.woodShaped(output, POTION_SHELF, 1, wood -> Map.of('B', Ingredient.of(Items.GLASS_BOTTLE)), "SSS", "B B", "SSS");
        for (DyeColor color : DyeColor.values()) {
            Item dye = BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(color.getName() + "_dye"));
            recipes.shaped(SPECIMEN_JAR.get(color).get(), 1, " N ", "GDG", "GGG").define('N', Items.IRON_NUGGET).define('G', Items.GLASS_PANE)
                    .define('D', dye).unlockedBy("has_glass_pane", FurnitureRecipeProvider.hasItem(Items.GLASS_PANE)).save(output);
        }
        recipes.shaped(LAB_BENCH.get(), 1, "BBB", "WCW", "WWW").define('B', Items.BLACK_CONCRETE).define('W', Items.WHITE_CONCRETE)
                .define('C', Items.CHEST).unlockedBy("has_chest", FurnitureRecipeProvider.hasItem(Items.CHEST)).save(output);
        recipes.shaped(TELESCOPE.get(), 1, "GYG", "I I").define('G', Items.GOLD_INGOT).define('Y', Items.SPYGLASS).define('I', Items.IRON_INGOT)
                .unlockedBy("has_spyglass", FurnitureRecipeProvider.hasItem(Items.SPYGLASS)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, STAR_CHART.get()).requires(Items.PAPER).requires(Items.PAPER)
                .requires(Items.LAPIS_LAZULI).requires(Items.GLOWSTONE_DUST)
                .unlockedBy("has_paper", FurnitureRecipeProvider.hasItem(Items.PAPER)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, MOON_CALENDAR.get()).requires(Items.ITEM_FRAME).requires(Items.CLOCK)
                .unlockedBy("has_clock", FurnitureRecipeProvider.hasItem(Items.CLOCK)).save(output);
        recipes.shaped(PLASMA_LAMP.get(), 1, "GGG", "GAG", " I ").define('G', Items.GLASS).define('A', Items.AMETHYST_SHARD)
                .define('I', Items.IRON_INGOT).unlockedBy("has_amethyst_shard", FurnitureRecipeProvider.hasItem(Items.AMETHYST_SHARD)).save(output);
        recipes.shaped(MICROSCOPE.get(), 1, " G ", " I ", "III").define('G', Items.GLASS_PANE).define('I', Items.IRON_INGOT)
                .unlockedBy("has_glass_pane", FurnitureRecipeProvider.hasItem(Items.GLASS_PANE)).save(output);
    }

    @Override
    public void tags(FurnitureBlockTagsProvider tags) {
        tags.tagFor(FurnitureTags.LAMPS).add(PLASMA_LAMP.get());
    }

    @Override
    public void translations(BiConsumer<String, String> add) {
        add.accept("message.reikos_furniture.moon_phase", "The moon tonight: %s");
        for (int phase = 0; phase < MOON_PHASES.size(); phase++) {
            add.accept("message.reikos_furniture.moon_phase." + phase, MOON_PHASES.get(phase));
        }
    }
}
