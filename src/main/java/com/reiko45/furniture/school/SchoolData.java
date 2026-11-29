package com.reiko45.furniture.school;

import static com.reiko45.furniture.school.SchoolFurniture.ABACUS;
import static com.reiko45.furniture.school.SchoolFurniture.ABC_POSTER;
import static com.reiko45.furniture.school.SchoolFurniture.BLACKBOARD;
import static com.reiko45.furniture.school.SchoolFurniture.CUBBY_SHELF;
import static com.reiko45.furniture.school.SchoolFurniture.PENCIL_CUP;
import static com.reiko45.furniture.school.SchoolFurniture.SCHOOL_BELL;
import static com.reiko45.furniture.school.SchoolFurniture.SCHOOL_DESK;
import static com.reiko45.furniture.school.SchoolFurniture.TEACHERS_DESK;
import static com.reiko45.furniture.school.SchoolFurniture.WHITEBOARD;

import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.text.RowText;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import java.util.Map;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ModelFile;

/** Models and recipes for the classroom and school. */
public class SchoolData implements RoomData {
    private static final Room ROOM = Room.SCHOOL;

    private static String name(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }

    @Override
    public void models(FurnitureBlockStateProvider models) {
        board(models, BLACKBOARD.get(), "minecraft:block/black_concrete", "minecraft:block/oak_planks");
        board(models, WHITEBOARD.get(), "minecraft:block/white_concrete", "minecraft:block/light_gray_concrete");
        models.woodFacing(SCHOOL_DESK, "school_desk");
        models.woodFacingOpenable(TEACHERS_DESK, "teachers_desk");
        models.colorFacingOpenable(CUBBY_SHELF, "cubby_shelf");
        ModelFile[] abacus = new ModelFile[4];
        for (int step = 0; step < 4; step++) {
            abacus[step] = models.existingTemplate(ROOM, "abacus_" + step);
        }
        models.facingBlock(ABACUS.get(), state -> abacus[state.getValue(AbacusBlock.STEP)]);
        models.blockItem(ABACUS.get(), models.template(ROOM, "abacus_0"));
        models.singleFacing(SCHOOL_BELL.get(), ROOM, "school_bell");
        models.singleFacing(PENCIL_CUP.get(), ROOM, "pencil_cup");
        models.singleFacing(ABC_POSTER.get(), ROOM, "abc_poster");
    }

    /** The board, plus a frame end on each side that doesn't join another board. */
    private static void board(FurnitureBlockStateProvider models, BoardBlock block, String board, String frame) {
        String name = name(block);
        ModelFile body = models.models().withExistingParent(name, models.template(ROOM, "board"))
                .texture("board", ResourceLocation.parse(board)).texture("frame", ResourceLocation.parse(frame));
        ModelFile left = models.models().withExistingParent(name + "_left", models.template(ROOM, "board_left"))
                .texture("frame", ResourceLocation.parse(frame));
        ModelFile right = models.models().withExistingParent(name + "_right", models.template(ROOM, "board_right"))
                .texture("frame", ResourceLocation.parse(frame));
        var builder = models.getMultipartBuilder(block);
        for (Direction facing : Direction.Plane.HORIZONTAL) {
            int y = FurnitureBlockStateProvider.yRot(facing);
            builder.part().modelFile(body).rotationY(y).addModel().condition(BoardBlock.FACING, facing).end();
            builder.part().modelFile(left).rotationY(y).addModel().condition(BoardBlock.FACING, facing).condition(RowText.LEFT, false).end();
            builder.part().modelFile(right).rotationY(y).addModel().condition(BoardBlock.FACING, facing).condition(RowText.RIGHT, false).end();
        }
        models.itemModels().withExistingParent(name, models.template(ROOM, "board_item"))
                .texture("board", ResourceLocation.parse(board)).texture("frame", ResourceLocation.parse(frame));
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        recipes.shaped(BLACKBOARD.get(), 1, "PPP", "PBP", "PPP").define('P', ItemTags.PLANKS).define('B', Items.BLACK_CONCRETE)
                .unlockedBy("has_black_concrete", FurnitureRecipeProvider.hasItem(Items.BLACK_CONCRETE)).save(output);
        recipes.shaped(WHITEBOARD.get(), 1, "III", "IWI", "III").define('I', Items.IRON_NUGGET).define('W', Items.WHITE_CONCRETE)
                .unlockedBy("has_white_concrete", FurnitureRecipeProvider.hasItem(Items.WHITE_CONCRETE)).save(output);
        Map<Character, Ingredient> iron = Map.of('I', Ingredient.of(Items.IRON_INGOT));
        recipes.woodShaped(output, SCHOOL_DESK, 1, wood -> iron, "SS", "IP");
        recipes.woodShaped(output, TEACHERS_DESK, 1, wood -> Map.of('C', Ingredient.of(Items.CHEST)), "SSS", "PCP", "P P");
        for (DyeColor color : DyeColor.values()) {
            Item wool = item(color.getName() + "_wool");
            recipes.shaped(CUBBY_SHELF.get(color).get(), 1, "PPP", "WCW").define('P', ItemTags.PLANKS).define('W', wool).define('C', Items.CHEST)
                    .unlockedBy("has_chest", FurnitureRecipeProvider.hasItem(Items.CHEST)).save(output);
        }
        recipes.shaped(ABACUS.get(), 1, "TTT", "CCC", "TTT").define('T', Items.STICK).define('C', Items.CLAY_BALL)
                .unlockedBy("has_clay_ball", FurnitureRecipeProvider.hasItem(Items.CLAY_BALL)).save(output);
        recipes.shaped(SCHOOL_BELL.get(), 1, " T ", "IGI").define('T', Items.STICK).define('I', Items.IRON_INGOT).define('G', Items.GOLD_NUGGET)
                .unlockedBy("has_gold_nugget", FurnitureRecipeProvider.hasItem(Items.GOLD_NUGGET)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, PENCIL_CUP.get()).requires(Items.FLOWER_POT).requires(Items.STICK)
                .requires(Items.YELLOW_DYE).unlockedBy("has_flower_pot", FurnitureRecipeProvider.hasItem(Items.FLOWER_POT)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ABC_POSTER.get()).requires(Items.PAPER).requires(Items.PAPER)
                .requires(Items.RED_DYE).requires(Items.BLUE_DYE).unlockedBy("has_paper", FurnitureRecipeProvider.hasItem(Items.PAPER)).save(output);
    }

    private static Item item(String name) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(name));
    }
}
