package com.reiko45.furniture.core.text;

import static com.reiko45.furniture.core.ShapeUtil.box;
import static com.reiko45.furniture.core.ShapeUtil.boxes;

import com.reiko45.furniture.core.ColorSet;
import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.WoodSet;
import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import com.reiko45.furniture.core.registry.ModBlockEntities;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;

/** Furniture you write on: neon signs (decor), and doormats, house number plates and shop signs (outdoor). */
public final class TextSigns {
    public static final ColorSet<NeonSignBlock> NEON_SIGN = FurnitureRegistry.colorSet("neon_sign", Room.DECOR,
            color -> new NeonSignBlock(BlockBehaviour.Properties.of().mapColor(color.getMapColor()).strength(0.8F).sound(SoundType.GLASS)
                    .noOcclusion().lightLevel(SwitchableFurnitureBlock.lightWhenOn(9)), boxes(box(0, 2, 15, 16, 14, 16)), color), false);
    public static final ColorSet<TextFurnitureBlock> DOORMAT = FurnitureRegistry.colorSet("doormat", Room.OUTDOOR,
            color -> new TextFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).mapColor(color.getMapColor())
                    .strength(0.3F).noOcclusion(), boxes(box(1, 0, 3, 15, 1, 13)), 1, 16, TextFurniture.Style.MAT));
    public static final DeferredBlock<TextFurnitureBlock> HOUSE_NUMBER_PLATE = FurnitureRegistry.register("house_number_plate",
            Room.OUTDOOR, () -> new TextFurnitureBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(1.0F)
                    .sound(SoundType.STONE).noCollission().noOcclusion(), boxes(box(3, 5, 15, 13, 11, 16)), 1, 6, TextFurniture.Style.PLATE));
    public static final WoodSet<TextFurnitureBlock> SHOP_SIGN = FurnitureRegistry.woodSet("shop_sign", Room.OUTDOOR,
            wood -> new TextFurnitureBlock(wood.properties().noCollission().noOcclusion(), boxes(box(7, 3, 3, 9, 15, 16)), 2, 12,
                    TextFurniture.Style.HANGING));

    @SuppressWarnings("DataFlowIssue")
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TextBlockEntity>> TEXT_BLOCK_ENTITY =
            ModBlockEntities.BLOCK_ENTITIES.register("text", () -> BlockEntityType.Builder.of(TextBlockEntity::new,
                    ModBlockEntities.blocksOfType(TextFurniture.class)).build(null));

    private TextSigns() {
    }

    public static void init() {
    }

    /** Server side: a player wrote on a piece. The text of a row (neon signs, boards) goes on its first piece. */
    public static void edit(ServerPlayer player, BlockPos pos, List<String> lines) {
        Level level = player.level();
        if (!level.isLoaded(pos) || !player.canInteractWithBlock(pos, 4.0) || !level.mayInteract(player, pos)) {
            return;
        }
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof TextFurniture furniture)) {
            return;
        }
        List<String> clean = TextBlockEntity.clean(lines, furniture.textLines(), furniture.maxLength());
        if (state.getBlock() instanceof RowText) {
            BlockPos owner = RowText.owner(level, pos);
            for (BlockPos piece : RowText.row(level, owner, RowText.MAX_ROW)) {
                if (level.getBlockEntity(piece) instanceof TextBlockEntity text) {
                    text.setLines(piece.equals(owner) ? clean : List.of());
                }
            }
            if (!clean.isEmpty()) {
                FurnitureActionTrigger.award(player, state.getBlock() instanceof NeonSignBlock
                        ? FurnitureActionTrigger.BRIGHT_LIGHTS : FurnitureActionTrigger.TEACHERS_PET);
            }
        } else if (level.getBlockEntity(pos) instanceof TextBlockEntity text) {
            text.setLines(clean);
        }
    }
}
