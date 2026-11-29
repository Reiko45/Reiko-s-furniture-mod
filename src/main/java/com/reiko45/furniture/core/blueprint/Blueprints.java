package com.reiko45.furniture.core.blueprint;

import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.placement.PieceLayout;
import com.reiko45.furniture.core.registry.ModDataComponents;
import com.reiko45.furniture.core.registry.ModItems;
import com.reiko45.furniture.core.repaint.Repaint;
import com.reiko45.furniture.core.stain.Stains;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.neoforged.neoforge.common.util.BlockSnapshot;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.Nullable;

/** The room blueprint item, and building the furniture copied onto one. */
public final class Blueprints {
    public static final DeferredItem<BlueprintItem> ROOM_BLUEPRINT = ModItems.ITEMS.register("room_blueprint",
            () -> new BlueprintItem(new Item.Properties().stacksTo(1)));

    private Blueprints() {
    }

    public static void init() {
    }

    /** What building a blueprint did: pieces built, out of how many, how many had no room, and what was missing. */
    public record BuildResult(int built, int total, int blocked, Map<Item, Integer> missing) {
    }

    /**
     * Whether {@code piece} can go where it is: every block of it is free (air, water, grass...), nothing
     * is standing there, and the player may build there.
     */
    public static boolean fits(Level level, Player player, Blueprint.Piece piece) {
        for (PieceLayout.Part part : PieceLayout.parts(piece.pos(), piece.state())) {
            if (!level.isInWorldBounds(part.pos()) || !level.getWorldBorder().isWithinBounds(part.pos())
                    || !level.getBlockState(part.pos()).canBeReplaced() || !level.mayInteract(player, part.pos())
                    || !level.isUnobstructed(part.state(), part.pos(), CollisionContext.empty())) {
                return false;
            }
        }
        return piece.state().canSurvive(level, piece.pos());
    }

    /**
     * Builds the blueprint turned by {@code rotation} with its bottom centred on {@code anchor}. In
     * survival each piece takes its item from the inventory (and a stain takes a dye); pieces that don't
     * fit or that the player has no item for are skipped. The builder owns any safes and mailboxes.
     */
    public static BuildResult build(ServerLevel level, ServerPlayer player, Blueprint blueprint, BlockPos anchor, Rotation rotation) {
        boolean free = player.hasInfiniteMaterials();
        List<Blueprint.Piece> pieces = blueprint.layout(anchor, rotation);
        Map<Item, Integer> missing = new LinkedHashMap<>();
        List<BlockPos> placed = new ArrayList<>();
        int blocked = 0;
        for (Blueprint.Piece piece : pieces) {
            BlockState state = piece.state();
            if (!Blueprint.isFurniture(state) || !player.mayBuild() || !fits(level, player, piece)) {
                blocked++;
                continue;
            }
            Item item = state.getBlock().asItem();
            ItemStack used;
            if (free) {
                used = new ItemStack(item);
            } else {
                int slot = findSlot(player.getInventory(), item, piece.stain());
                if (slot < 0) {
                    missing.merge(item, 1, Integer::sum);
                    continue;
                }
                used = player.getInventory().getItem(slot).split(1);
            }
            BlockPos pos = piece.pos();
            BlockSnapshot snapshot = BlockSnapshot.create(level.dimension(), level, pos);
            BlockState placedState = state.hasProperty(BlockStateProperties.WATERLOGGED)
                    ? state.setValue(BlockStateProperties.WATERLOGGED, level.getFluidState(pos).getType() == Fluids.WATER) : state;
            level.setBlock(pos, placedState, Block.UPDATE_ALL);
            if (EventHooks.onBlockPlace(player, snapshot, Direction.UP)) {
                // Not allowed here (a land claim, for example): put it back as it was.
                snapshot.restore(Block.UPDATE_ALL);
                if (!free) {
                    player.getInventory().placeItemBackInInventory(used);
                }
                blocked++;
                continue;
            }
            state.getBlock().setPlacedBy(level, pos, placedState, player, used);
            BlockEntity entity = level.getBlockEntity(pos);
            if (entity != null) {
                // As when placing the item by hand: a present keeps its gifts, a canvas its painting.
                entity.applyComponentsFromItemStack(used);
                entity.setChanged();
            }
            if (Repaint.isWooden(state.getBlock())) {
                DyeColor itemStain = used.get(ModDataComponents.STAIN.get());
                DyeColor stain = piece.stain() != null && (free || Objects.equals(itemStain, piece.stain()) || takeDye(player.getInventory(), piece.stain()))
                        ? piece.stain() : itemStain;
                Stains.setPiece(level, pos, stain);
            }
            placed.add(pos);
        }
        // Sofas, counters and tables join up with the pieces built next to them.
        for (BlockPos pos : placed) {
            BlockState now = level.getBlockState(pos);
            BlockState joined = Block.updateFromNeighbourShapes(now, level, pos);
            if (joined != now && !joined.isAir()) {
                level.setBlock(pos, joined, Block.UPDATE_ALL);
            }
        }
        if (!placed.isEmpty()) {
            level.playSound(null, anchor, SoundEvents.WOOD_PLACE, SoundSource.BLOCKS, 1.0F, 0.9F);
            FurnitureActionTrigger.award(player, FurnitureActionTrigger.BLUEPRINT);
        }
        return new BuildResult(placed.size(), pieces.size(), blocked, missing);
    }

    /** A stack of {@code item}, preferably one with the same stain; -1 if there is none. */
    private static int findSlot(Inventory inventory, Item item, @Nullable DyeColor stain) {
        int any = -1;
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (stack.is(item)) {
                if (Objects.equals(stack.get(ModDataComponents.STAIN.get()), stain)) {
                    return slot;
                }
                if (any < 0) {
                    any = slot;
                }
            }
        }
        return any;
    }

    private static boolean takeDye(Inventory inventory, DyeColor color) {
        Item dye = DyeItem.byColor(color);
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            if (inventory.getItem(slot).is(dye)) {
                inventory.getItem(slot).shrink(1);
                return true;
            }
        }
        return false;
    }
}
