package com.reiko45.furniture.gametest;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.bedroom.BedroomFurniture;
import com.reiko45.furniture.camping.CampingFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.block.FurnitureBedBlock;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.workbench.Workbench;
import com.reiko45.furniture.dining.DiningFurniture;
import com.reiko45.furniture.villager.FurnishProcessor;
import com.reiko45.furniture.villager.VillageWorkshops;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate.StructureBlockInfo;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Tests for furnished villages: mod beds as homes, furnishing vanilla houses, and the new buildings. */
@GameTestHolder(ReikosFurniture.MODID)
@PrefixGameTestTemplate(false)
public class FurnishedVillageGameTests {
    @GameTest(template = CoreGameTests.EMPTY)
    public static void modBedsAreVillagerHomes(GameTestHelper helper) {
        for (FurnitureBedBlock bed : List.of(BedroomFurniture.BED.get(FurnitureWood.OAK).get(), CampingFurniture.TENT.get(DyeColor.RED).get())) {
            BlockState head = bed.defaultBlockState().setValue(BedBlock.PART, BedPart.HEAD);
            BlockState foot = bed.defaultBlockState().setValue(BedBlock.PART, BedPart.FOOT);
            helper.assertTrue(PoiTypes.forState(head).map(type -> type.is(PoiTypes.HOME)).orElse(false), bed + " head is a home");
            helper.assertTrue(PoiTypes.forState(foot).isEmpty(), bed + " foot is not");
            helper.assertTrue(head.is(BlockTags.BEDS), bed + " is a bed to villagers");
        }
        helper.succeed();
    }

    private static StructureBlockInfo info(BlockPos pos, BlockState state) {
        return new StructureBlockInfo(pos, state, null);
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void furnishingSwapsOnlyBedsTablesAndChairs(GameTestHelper helper) {
        List<StructureBlockInfo> original = new ArrayList<>();
        original.add(info(new BlockPos(0, 0, 0), Blocks.RED_BED.defaultBlockState().setValue(BedBlock.FACING, Direction.NORTH).setValue(BedBlock.PART, BedPart.HEAD)));
        original.add(info(new BlockPos(0, 0, 1), Blocks.RED_BED.defaultBlockState().setValue(BedBlock.FACING, Direction.NORTH).setValue(BedBlock.PART, BedPart.FOOT)));
        original.add(info(new BlockPos(3, 0, 0), Blocks.OAK_FENCE.defaultBlockState()));
        original.add(info(new BlockPos(3, 1, 0), Blocks.OAK_PRESSURE_PLATE.defaultBlockState()));
        original.add(info(new BlockPos(4, 0, 0), Blocks.OAK_STAIRS.defaultBlockState().setValue(StairBlock.FACING, Direction.EAST)));
        original.add(info(new BlockPos(6, 0, 0), Blocks.OAK_STAIRS.defaultBlockState()));
        original.add(info(new BlockPos(8, 0, 0), Blocks.CHEST.defaultBlockState()));
        original.add(info(new BlockPos(9, 0, 0), Blocks.LECTERN.defaultBlockState()));
        // Where they will be built: somewhere else in the world.
        List<StructureBlockInfo> placed = original.stream().map(i -> info(i.pos().offset(100, 64, 100), i.state())).toList();

        FurnishProcessor processor = new FurnishProcessor("birch");
        List<StructureBlockInfo> out = processor.finalizeProcessing(helper.getLevel(), BlockPos.ZERO, BlockPos.ZERO, original, placed,
                new StructurePlaceSettings());
        helper.assertTrue(out.get(0).state().is(BedroomFurniture.BED.get(FurnitureWood.BIRCH).get()), "the bed is a birch bed");
        helper.assertValueEqual(out.get(0).state().getValue(FurnitureBedBlock.COLOR), DyeColor.RED, "with a red blanket");
        helper.assertValueEqual(out.get(1).state().getValue(BedBlock.PART), BedPart.FOOT, "foot stays the foot");
        helper.assertTrue(out.get(2).state().is(DiningFurniture.DINING_TABLE.get(FurnitureWood.BIRCH).get()), "fence and plate make a table");
        helper.assertTrue(out.get(3).state().isAir(), "the plate is gone");
        helper.assertTrue(out.get(4).state().is(DiningFurniture.DINING_CHAIR.get(FurnitureWood.BIRCH).get()), "stairs by the table are a chair");
        helper.assertValueEqual(out.get(4).state().getValue(FurnitureBlock.FACING), Direction.WEST, "facing the table");
        helper.assertTrue(out.get(5).state().is(Blocks.OAK_STAIRS), "stairs away from a table stay stairs");
        helper.assertTrue(out.get(6).state().getBlock() instanceof ChestBlock, "chests stay");
        helper.assertTrue(out.get(7).state().is(Blocks.LECTERN), "job sites stay");
        helper.assertValueEqual(out.get(0).pos(), placed.get(0).pos(), "built where it was going to be");
        List<StructureBlockInfo> again = processor.finalizeProcessing(helper.getLevel(), BlockPos.ZERO, BlockPos.ZERO, original, placed,
                new StructurePlaceSettings());
        for (int i = 0; i < out.size(); i++) {
            helper.assertValueEqual(again.get(i).state(), out.get(i).state(), "the same every time");
        }
        helper.succeed();
    }

    /** Builds a real vanilla house the way a village does (through its pool piece) high above the test, and looks inside. */
    @GameTest(template = CoreGameTests.EMPTY)
    public static void builtVanillaHouseHasModBeds(GameTestHelper helper) {
        var level = helper.getLevel();
        StructureTemplatePool pool = level.registryAccess().registryOrThrow(Registries.TEMPLATE_POOL).get(VillageWorkshops.pool("plains"));
        ResourceLocation house = ResourceLocation.withDefaultNamespace("village/plains/houses/plains_small_house_1");
        SinglePoolElement element = pool.rawTemplates.stream().map(pair -> pair.getFirst())
                .filter(e -> e instanceof SinglePoolElement single && single.template.left().map(house::equals).orElse(false))
                .map(SinglePoolElement.class::cast).findFirst().orElseThrow();
        BlockPos at = helper.absolutePos(BlockPos.ZERO).above(80);
        Vec3i size = element.getSize(level.getStructureManager(), Rotation.NONE);
        BoundingBox box = BoundingBox.fromCorners(at, at.offset(size.getX() - 1, size.getY() - 1, size.getZ() - 1));
        element.place(level.getStructureManager(), level, level.structureManager(), level.getChunkSource().getGenerator(), at, at,
                Rotation.NONE, box, level.random, LiquidSettings.APPLY_WATERLOGGING, false);
        int modBeds = 0;
        int vanillaBeds = 0;
        for (BlockPos pos : BlockPos.betweenClosed(box.minX(), box.minY(), box.minZ(), box.maxX(), box.maxY(), box.maxZ())) {
            BlockState state = level.getBlockState(pos);
            if (state.getBlock() instanceof FurnitureBedBlock) {
                modBeds++;
            } else if (state.getBlock() instanceof BedBlock) {
                vanillaBeds++;
            }
        }
        // Tidy up afterwards (not while counting: clearing one half of a bed takes the other half with it).
        for (BlockPos pos : BlockPos.betweenClosed(box.minX(), box.minY(), box.minZ(), box.maxX(), box.maxY(), box.maxZ())) {
            level.setBlock(pos, Blocks.AIR.defaultBlockState(),
                    net.minecraft.world.level.block.Block.UPDATE_CLIENTS | net.minecraft.world.level.block.Block.UPDATE_KNOWN_SHAPE);
        }
        helper.assertTrue(modBeds >= 2, "the house's bed is the mod's (" + modBeds + " blocks)");
        helper.assertValueEqual(vanillaBeds, 0, "no vanilla beds left");
        helper.succeed();
    }

    @GameTest(template = CoreGameTests.EMPTY)
    public static void villagesHaveTheNewBuildingsAndFurnishedHouses(GameTestHelper helper) {
        var pools = helper.getLevel().registryAccess().registryOrThrow(Registries.TEMPLATE_POOL);
        var ops = helper.getLevel().registryAccess().createSerializationContext(NbtOps.INSTANCE);
        for (String village : VillageWorkshops.VILLAGES) {
            StructureTemplatePool pool = pools.get(VillageWorkshops.pool(village));
            helper.assertTrue(pool != null, village + " houses");
            List<String> templates = pool.rawTemplates.stream().map(pair -> pair.getFirst().toString()).toList();
            for (String building : List.of("furnished_house_1", "furnished_house_2", "furniture_store")) {
                helper.assertTrue(templates.stream().anyMatch(t -> t.contains(VillageWorkshops.building(village, building).toString())),
                        village + " has a " + building);
                StructureTemplate template = helper.getLevel().getStructureManager().get(VillageWorkshops.building(village, building)).orElse(null);
                helper.assertTrue(template != null, village + " " + building + " loads");
                helper.assertValueEqual(template.filterBlocks(BlockPos.ZERO, new StructurePlaceSettings(), Blocks.JIGSAW).size(), 2,
                        village + " " + building + " jigsaws");
            }
            StructureTemplate store = helper.getLevel().getStructureManager().get(VillageWorkshops.building(village, "furniture_store")).orElseThrow();
            helper.assertFalse(store.filterBlocks(BlockPos.ZERO, new StructurePlaceSettings(), Workbench.BLOCK.get()).isEmpty(),
                    village + " store has a workbench");

            SinglePoolElement furnished = pool.rawTemplates.stream().map(pair -> pair.getFirst())
                    .filter(element -> element instanceof SinglePoolElement single && single.processors.value().list().stream()
                            .anyMatch(FurnishProcessor.class::isInstance))
                    .map(SinglePoolElement.class::cast).findFirst().orElse(null);
            helper.assertTrue(furnished != null, village + " vanilla houses are furnished");
            // Built pieces are saved with their processors, so the processor must save and load.
            Tag saved = StructurePoolElement.CODEC.encodeStart(ops, furnished).getOrThrow();
            StructurePoolElement loaded = StructurePoolElement.CODEC.parse(ops, saved).getOrThrow();
            helper.assertTrue(loaded instanceof SinglePoolElement single && single.processors.value().list().stream()
                    .anyMatch(FurnishProcessor.class::isInstance), village + " furnished house saves and loads");
        }
        helper.succeed();
    }
}
