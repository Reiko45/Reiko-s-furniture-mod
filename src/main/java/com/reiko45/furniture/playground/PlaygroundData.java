package com.reiko45.furniture.playground;

import static com.reiko45.furniture.playground.PlaygroundFurniture.BIRD_BATH;
import static com.reiko45.furniture.playground.PlaygroundFurniture.GARDEN_FOUNTAIN;
import static com.reiko45.furniture.playground.PlaygroundFurniture.GARDEN_GNOME;
import static com.reiko45.furniture.playground.PlaygroundFurniture.PICNIC_TABLE;
import static com.reiko45.furniture.playground.PlaygroundFurniture.SANDBOX;
import static com.reiko45.furniture.playground.PlaygroundFurniture.SEESAW;
import static com.reiko45.furniture.playground.PlaygroundFurniture.SLIDE;
import static com.reiko45.furniture.playground.PlaygroundFurniture.SWING;
import static com.reiko45.furniture.playground.PlaygroundFurniture.TRAMPOLINE;

import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.block.ConnectingTableBlock;
import com.reiko45.furniture.core.block.TallBlockHelper;
import com.reiko45.furniture.datagen.FurnitureBlockStateProvider;
import com.reiko45.furniture.datagen.FurnitureRecipeProvider;
import com.reiko45.furniture.datagen.RoomData;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.neoforged.neoforge.client.model.generators.ModelFile;

/** Models, recipes and texts for the playground and backyard. */
public class PlaygroundData implements RoomData {
    private static final Room ROOM = Room.PLAYGROUND;

    private static String name(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }

    @Override
    public void models(FurnitureBlockStateProvider models) {
        for (FurnitureWood wood : FurnitureWood.values()) {
            // The swing: frame below and above, and the seat (drawn moving by the renderer).
            Block swing = SWING.get(wood).get();
            ModelFile lower = models.woodModel(name(swing) + "_lower", models.template(SWING, "swing_lower"), wood);
            ModelFile upper = models.woodModel(name(swing) + "_upper", models.template(SWING, "swing_upper"), wood);
            ModelFile seat = models.woodModel(name(swing) + "_seat", models.template(SWING, "swing_seat"), wood);
            models.facingBlock(swing, state -> state.getValue(SwingBlock.SEAT) ? seat : TallBlockHelper.isUpper(state) ? upper : lower);
            models.woodItem(swing, models.template(SWING, "swing_item"), wood);

            // The sandbox: sand, corner posts and side boards only around the outside, and a castle.
            Block sandbox = SANDBOX.get(wood).get();
            ModelFile base = models.woodModel(name(sandbox) + "_base", models.template(SANDBOX, "sandbox_base"), wood);
            ModelFile post = models.woodModel(name(sandbox) + "_post", models.template(SANDBOX, "sandbox_post"), wood);
            ModelFile side = models.woodModel(name(sandbox) + "_side", models.template(SANDBOX, "sandbox_side"), wood);
            ModelFile castle = models.existingTemplate(ROOM, "sandbox_castle");
            sandbox(models, sandbox, base, post, side, castle);
            models.woodItem(sandbox, models.template(SANDBOX, "sandbox_item"), wood);
        }
        models.woodFacing(PICNIC_TABLE, "picnic_table");

        for (DyeColor color : DyeColor.values()) {
            ResourceLocation paint = FurnitureBlockStateProvider.concreteTexture(color);
            ResourceLocation wool = ResourceLocation.withDefaultNamespace("block/" + color.getName() + "_wool");

            Block slide = SLIDE.get(color).get();
            ModelFile back = models.colorModel(name(slide) + "_back", models.template(SLIDE, "slide_back"), "color", paint);
            ModelFile front = models.colorModel(name(slide) + "_front", models.template(SLIDE, "slide_front"), "color", paint);
            models.facingBlock(slide, state -> state.getValue(SlideBlock.PART) == SlideBlock.Part.BACK ? back : front);
            models.itemModels().withExistingParent(name(slide), models.template(SLIDE, "slide_item")).texture("color", paint);

            Block trampoline = TRAMPOLINE.get(color).get();
            models.tableBlock(trampoline,
                    models.colorModel(name(trampoline) + "_top", models.template(TRAMPOLINE, "trampoline_top"), "wool", wool),
                    models.colorModel(name(trampoline) + "_leg", models.template(TRAMPOLINE, "trampoline_leg"), "wool", wool));
            models.itemModels().withExistingParent(name(trampoline), models.template(TRAMPOLINE, "trampoline_item")).texture("wool", wool);

            Block seesaw = SEESAW.get(color).get();
            ModelFile stand = models.colorModel(name(seesaw) + "_stand", models.template(SEESAW, "seesaw_stand"), "color", paint);
            ModelFile end = models.colorModel(name(seesaw) + "_end", models.template(SEESAW, "seesaw_end"), "color", paint);
            ModelFile plank = models.colorModel(name(seesaw) + "_plank", models.template(SEESAW, "seesaw_plank"), "color", paint);
            models.facingBlock(seesaw, state -> state.getValue(SeesawBlock.PLANK) ? plank : state.getValue(SeesawBlock.MAIN) ? stand : end);
            models.itemModels().withExistingParent(name(seesaw), models.template(SEESAW, "seesaw_item")).texture("color", paint);

            Block gnome = GARDEN_GNOME.get(color).get();
            ModelFile gnomeModel = models.colorModel(name(gnome), models.template(GARDEN_GNOME, "garden_gnome"), "color", paint);
            models.facingBlock(gnome, state -> gnomeModel);
            models.blockItem(gnome, models.modLoc("block/" + name(gnome)));
        }
        models.singleFacing(GARDEN_FOUNTAIN.get(), ROOM, "garden_fountain");
        models.singleFacing(BIRD_BATH.get(), ROOM, "bird_bath");
    }

    /** Multipart sandbox: like a table (posts on open corners), plus a board along each open side. */
    private static void sandbox(FurnitureBlockStateProvider models, Block block, ModelFile base, ModelFile post, ModelFile side,
                                ModelFile castle) {
        var builder = models.getMultipartBuilder(block);
        builder.part().modelFile(base).addModel().end();
        BooleanProperty[] sides = {ConnectingTableBlock.NORTH, ConnectingTableBlock.EAST, ConnectingTableBlock.SOUTH, ConnectingTableBlock.WEST};
        for (int i = 0; i < 4; i++) {
            builder.part().modelFile(side).rotationY(i * 90).addModel().condition(sides[i], false).end();
            builder.part().modelFile(post).rotationY(i * 90).addModel()
                    .condition(sides[i], false).condition(sides[(i + 3) % 4], false).end();
        }
        builder.part().modelFile(castle).addModel().condition(SandboxBlock.CASTLE, true).end();
    }

    @Override
    public void recipes(FurnitureRecipeProvider recipes, RecipeOutput output) {
        recipes.woodShaped(output, SWING, 1, wood -> Map.of('C', Ingredient.of(Items.CHAIN)), "L L", "C C", "S S");
        recipes.woodShaped(output, SANDBOX, 1, wood -> Map.of('D', Ingredient.of(Items.SAND)), "P P", "DDD");
        recipes.woodShaped(output, PICNIC_TABLE, 1, wood -> Map.of(), "SSS", "PSP");
        for (DyeColor color : DyeColor.values()) {
            Item concrete = item(color.getName() + "_concrete");
            Item wool = item(color.getName() + "_wool");
            recipes.shaped(SLIDE.get(color).get(), 1, "  C", " CC", "III").define('C', concrete).define('I', Items.IRON_INGOT)
                    .unlockedBy("has_concrete", FurnitureRecipeProvider.hasItem(concrete)).save(output);
            recipes.shaped(TRAMPOLINE.get(color).get(), 1, "WWW", "B B").define('W', wool).define('B', Items.SLIME_BALL)
                    .unlockedBy("has_slime_ball", FurnitureRecipeProvider.hasItem(Items.SLIME_BALL)).save(output);
            recipes.shaped(SEESAW.get(color).get(), 1, "CIC", " I ").define('C', concrete).define('I', Items.IRON_INGOT)
                    .unlockedBy("has_concrete", FurnitureRecipeProvider.hasItem(concrete)).save(output);
            recipes.shaped(GARDEN_GNOME.get(color).get(), 1, "W", "T", "T").define('W', wool).define('T', Items.TERRACOTTA)
                    .unlockedBy("has_terracotta", FurnitureRecipeProvider.hasItem(Items.TERRACOTTA)).save(output);
        }
        recipes.shaped(GARDEN_FOUNTAIN.get(), 1, "S S", "SWS", "SSS").define('S', Items.STONE_BRICKS).define('W', Items.WATER_BUCKET)
                .unlockedBy("has_stone_bricks", FurnitureRecipeProvider.hasItem(Items.STONE_BRICKS)).save(output);
        recipes.shaped(BIRD_BATH.get(), 1, "SWS", " S ").define('S', Items.STONE).define('W', Items.WATER_BUCKET)
                .unlockedBy("has_stone", FurnitureRecipeProvider.hasItem(Items.STONE)).save(output);
    }

    private static Item item(String name) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(name));
    }

    @Override
    public void translations(BiConsumer<String, String> add) {
    }
}
