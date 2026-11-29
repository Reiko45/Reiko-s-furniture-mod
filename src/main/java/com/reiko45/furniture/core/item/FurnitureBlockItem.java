package com.reiko45.furniture.core.item;

import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.Style;
import com.reiko45.furniture.core.placement.PieceLayout;
import com.reiko45.furniture.core.placement.Placement;
import com.reiko45.furniture.core.placement.TurnedPlaceContext;
import com.reiko45.furniture.core.registry.ModDataComponents;
import com.reiko45.furniture.core.repaint.Repaint;
import com.reiko45.furniture.core.stain.Stains;
import java.util.List;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.jetbrains.annotations.Nullable;

/** Block item that shows which room section the furniture belongs to (if any), and its style. */
public class FurnitureBlockItem extends BlockItem {
    private final Room room;
    @Nullable
    private final Style style;

    public FurnitureBlockItem(Block block, Properties properties, @Nullable Room room) {
        this(block, properties, room, null);
    }

    public FurnitureBlockItem(Block block, Properties properties, @Nullable Room room, @Nullable Style style) {
        super(block, properties);
        this.room = room;
        this.style = style;
    }

    /** The furniture style, or null for classic pieces. */
    @Nullable
    public Style style() {
        return style;
    }

    @Nullable
    public Room room() {
        return room;
    }

    /** What placing the item would put where: every block of the piece, and whether something is in the way. */
    public record Preview(List<PieceLayout.Part> parts, boolean blocked) {
    }

    /** The player's turn (the "Turn Furniture" key) turns the piece before it is placed. */
    @Override
    @Nullable
    public BlockPlaceContext updatePlacementContext(BlockPlaceContext context) {
        int turns = Placement.turn(context.getPlayer());
        return turns == 0 ? context : new TurnedPlaceContext(context, Placement.rotation(turns));
    }

    /**
     * What {@link #place} would put into the world for {@code context}, worked out the same way, or null
     * when nothing can go there at all. A blocked preview (another block or an entity in the way) shows
     * the piece as it would face.
     */
    @Nullable
    public Preview preview(BlockPlaceContext context) {
        if (!context.canPlace()) {
            return null;
        }
        BlockPlaceContext turned = updatePlacementContext(context);
        if (turned == null) {
            return null;
        }
        BlockState state = getPlacementState(turned);
        boolean blocked = state == null;
        if (state == null) {
            state = getBlock().getStateForPlacement(turned);
        }
        if (state == null) {
            state = getBlock().defaultBlockState();
            if (state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
                state = state.setValue(BlockStateProperties.HORIZONTAL_FACING, turned.getHorizontalDirection().getOpposite());
            }
        }
        return new Preview(PieceLayout.parts(turned.getClickedPos(), state), blocked);
    }

    /** Where the preview should show the piece for a player looking at {@code hit} (pieces placed on water look further). */
    public net.minecraft.world.phys.BlockHitResult previewTarget(net.minecraft.world.entity.player.Player player,
                                                                 net.minecraft.world.phys.BlockHitResult hit) {
        return hit;
    }

    /** A stained item stains the piece it places; an unstained one clears any stain left at that spot. */
    @Override
    public InteractionResult place(BlockPlaceContext context) {
        DyeColor stain = context.getItemInHand().get(ModDataComponents.STAIN.get());
        InteractionResult result = super.place(context);
        if (result.consumesAction() && !context.getLevel().isClientSide && Repaint.isWooden(getBlock())) {
            Stains.setPiece(context.getLevel(), context.getClickedPos(), stain);
        }
        return result;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        if (room != null) {
            tooltip.add(Component.translatable(room.translationKey()).withStyle(ChatFormatting.GRAY));
        }
        if (style != null) {
            tooltip.add(Component.translatable(style.translationKey()).withStyle(ChatFormatting.GOLD));
        }
        DyeColor stain = stack.get(ModDataComponents.STAIN.get());
        if (stain != null) {
            tooltip.add(Component.translatable("item.reikos_furniture.stain",
                    Component.translatable("color.minecraft." + stain.getName())).withStyle(ChatFormatting.GRAY));
        }
    }
}
