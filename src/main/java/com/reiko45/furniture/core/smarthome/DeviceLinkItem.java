package com.reiko45.furniture.core.smarthome;

import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.item.FurnitureBlockItem;
import com.reiko45.furniture.core.lighting.Lighting;
import com.reiko45.furniture.core.registry.ModDataComponents;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * The item of a block that controls other furniture: sneak and right-click a device to link it (or
 * unlink it), then place the block. Up to {@link Lighting#MAX_LAMPS} devices within
 * {@link Lighting#MAX_DISTANCE} blocks.
 */
public class DeviceLinkItem extends FurnitureBlockItem {
    private final Predicate<BlockState> linkable;
    private final String messages;
    private final String tooltip;

    /**
     * @param messages the message key prefix: {@code lamp} (lamp_linked, lamp_unlinked, switch_full) or
     *                 {@code device} (device_linked, device_unlinked, device_full)
     */
    public DeviceLinkItem(Block block, Properties properties, @Nullable Room room, Predicate<BlockState> linkable, String messages,
                          String tooltip) {
        super(block, properties, room);
        this.linkable = linkable;
        this.messages = messages;
        this.tooltip = tooltip;
    }

    public boolean canLink(BlockState state) {
        return linkable.test(state);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        Level level = context.getLevel();
        BlockState state = level.getBlockState(context.getClickedPos());
        if (player != null && player.isSecondaryUseActive() && canLink(state)) {
            if (!level.isClientSide) {
                link(context.getItemInHand(), Lighting.lampPos(state, context.getClickedPos()), player);
                level.playSound(null, context.getClickedPos(), SoundEvents.STONE_BUTTON_CLICK_ON, SoundSource.BLOCKS, 0.4F, 1.5F);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        return super.useOn(context);
    }

    /** Adds the device to the item's list, or takes it off if it is already linked. */
    public void link(ItemStack stack, BlockPos device, @Nullable Player player) {
        List<BlockPos> devices = new ArrayList<>(stack.getOrDefault(ModDataComponents.LINKED_LAMPS.get(), List.of()));
        String message;
        if (devices.remove(device)) {
            message = messages + "_unlinked";
        } else if (devices.size() >= Lighting.MAX_LAMPS) {
            message = messages.equals("lamp") ? "switch_full" : messages + "_full";
        } else {
            devices.add(device.immutable());
            message = messages + "_linked";
        }
        if (devices.isEmpty()) {
            stack.remove(ModDataComponents.LINKED_LAMPS.get());
        } else {
            stack.set(ModDataComponents.LINKED_LAMPS.get(), List.copyOf(devices));
        }
        if (player != null) {
            player.displayClientMessage(Component.translatable("message.reikos_furniture." + message, devices.size(), Lighting.MAX_LAMPS),
                    true);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        super.appendHoverText(stack, context, lines, flag);
        int linked = stack.getOrDefault(ModDataComponents.LINKED_LAMPS.get(), List.of()).size();
        lines.add(Component.translatable(tooltip, linked).withStyle(ChatFormatting.GRAY));
    }
}
