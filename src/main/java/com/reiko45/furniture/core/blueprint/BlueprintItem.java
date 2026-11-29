package com.reiko45.furniture.core.blueprint;

import com.reiko45.furniture.core.placement.Placement;
import com.reiko45.furniture.core.registry.ModDataComponents;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.ToIntFunction;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

/**
 * A room blueprint. Empty, right-click two corners to copy the furniture between them (up to 16 blocks
 * each way). Filled, right-click to build that furniture again where you point, turned the way you face
 * (the "Turn Furniture" key turns it further), using the pieces in your inventory. Sneak and right-click
 * the air to clear it.
 */
public class BlueprintItem extends Item {
    /** Set by the client: how many of an item the player has, for the tooltip (-1 when unknown). */
    public static ToIntFunction<Item> inventoryCount = item -> -1;
    private static final int TOOLTIP_LINES = 8;

    public BlueprintItem(Properties properties) {
        super(properties);
    }

    /** Runs before the clicked block's own action, so clicking a cabinet copies or builds instead of opening it. */
    @Override
    public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) {
            return InteractionResult.PASS;
        }
        Level level = context.getLevel();
        Blueprint blueprint = stack.get(ModDataComponents.BLUEPRINT.get());
        if (blueprint != null) {
            if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {
                BlockPos anchor = new BlockPlaceContext(context).getClickedPos();
                Blueprints.BuildResult result = Blueprints.build(serverLevel, serverPlayer, blueprint, anchor,
                        blueprint.rotationFor(player.getDirection(), Placement.turn(player)));
                report(player, result);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        BlockPos clicked = context.getClickedPos();
        GlobalPos corner = stack.get(ModDataComponents.BLUEPRINT_CORNER.get());
        if (!level.isClientSide) {
            if (corner == null || !corner.dimension().equals(level.dimension())) {
                stack.set(ModDataComponents.BLUEPRINT_CORNER.get(), GlobalPos.of(level.dimension(), clicked));
                player.displayClientMessage(Component.translatable("message.reikos_furniture.blueprint_corner"), true);
            } else {
                stack.remove(ModDataComponents.BLUEPRINT_CORNER.get());
                if (!Blueprint.fits(corner.pos(), clicked)) {
                    player.displayClientMessage(Component.translatable("message.reikos_furniture.blueprint_too_big", Blueprint.MAX_SIZE), true);
                } else {
                    Blueprint copied = Blueprint.capture(level, corner.pos(), clicked, player.getDirection());
                    if (copied.pieceCount() == 0) {
                        player.displayClientMessage(Component.translatable("message.reikos_furniture.blueprint_empty"), true);
                    } else {
                        stack.set(ModDataComponents.BLUEPRINT.get(), copied);
                        player.displayClientMessage(Component.translatable("message.reikos_furniture.blueprint_copied", copied.pieceCount()), true);
                        level.playSound(null, clicked, SoundEvents.BOOK_PAGE_TURN, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                }
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    private static void report(Player player, Blueprints.BuildResult result) {
        MutableComponent message = Component.translatable("message.reikos_furniture.blueprint_built", result.built(), result.total());
        if (result.blocked() > 0) {
            message.append(" ").append(Component.translatable("message.reikos_furniture.blueprint_blocked", result.blocked()));
        }
        if (!result.missing().isEmpty()) {
            message.append(" ").append(Component.translatable("message.reikos_furniture.blueprint_missing", itemList(result.missing(), 4)));
        }
        player.displayClientMessage(message, false);
    }

    /** "2× Oak Chair, 1× White Sofa, …" with at most {@code max} items. */
    private static Component itemList(Map<Item, Integer> items, int max) {
        MutableComponent list = Component.empty();
        int shown = 0;
        for (Map.Entry<Item, Integer> entry : items.entrySet()) {
            if (shown == max) {
                list.append(", …");
                break;
            }
            if (shown > 0) {
                list.append(", ");
            }
            list.append(Component.translatable("item.reikos_furniture.room_blueprint.count", entry.getValue(), entry.getKey().getDescription()));
            shown++;
        }
        return list;
    }

    /** Sneak and right-click the air to clear the blueprint (or the first corner). */
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.isShiftKeyDown() && (stack.has(ModDataComponents.BLUEPRINT.get()) || stack.has(ModDataComponents.BLUEPRINT_CORNER.get()))) {
            if (!level.isClientSide) {
                stack.remove(ModDataComponents.BLUEPRINT.get());
                stack.remove(ModDataComponents.BLUEPRINT_CORNER.get());
                player.displayClientMessage(Component.translatable("message.reikos_furniture.blueprint_cleared"), true);
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
        }
        return InteractionResultHolder.pass(stack);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Blueprint blueprint = stack.get(ModDataComponents.BLUEPRINT.get());
        GlobalPos corner = stack.get(ModDataComponents.BLUEPRINT_CORNER.get());
        String key = "item.reikos_furniture.room_blueprint.";
        if (blueprint != null) {
            BlockPos size = blueprint.size();
            tooltip.add(Component.translatable(key + "pieces", blueprint.pieceCount(), size.getX(), size.getZ(), size.getY())
                    .withStyle(ChatFormatting.GRAY));
            List<Map.Entry<Item, Integer>> items = new ArrayList<>(blueprint.items().entrySet());
            for (int i = 0; i < items.size() && i < TOOLTIP_LINES; i++) {
                Item item = items.get(i).getKey();
                int need = items.get(i).getValue();
                int have = inventoryCount.applyAsInt(item);
                MutableComponent line = Component.translatable(key + "count", need, item.getDescription());
                if (have >= 0) {
                    line.append(" ").append(Component.translatable(key + "have", have)
                            .withStyle(have >= need ? ChatFormatting.GREEN : ChatFormatting.RED));
                }
                tooltip.add(line.withStyle(ChatFormatting.GRAY));
            }
            if (items.size() > TOOLTIP_LINES) {
                tooltip.add(Component.translatable(key + "more", items.size() - TOOLTIP_LINES).withStyle(ChatFormatting.GRAY));
            }
            tooltip.add(Component.translatable(key + "build").withStyle(ChatFormatting.DARK_GRAY));
        } else {
            if (corner != null) {
                tooltip.add(Component.translatable(key + "corner", corner.pos().getX(), corner.pos().getY(), corner.pos().getZ())
                        .withStyle(ChatFormatting.GRAY));
            }
            tooltip.add(Component.translatable(key + "empty").withStyle(ChatFormatting.DARK_GRAY));
        }
    }
}
