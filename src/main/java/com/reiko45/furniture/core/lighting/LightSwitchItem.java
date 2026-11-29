package com.reiko45.furniture.core.lighting;

import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.smarthome.DeviceLinkItem;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

/** The light switch item: sneak and right-click lamps to link or unlink them, then place the switch. */
public class LightSwitchItem extends DeviceLinkItem {
    public LightSwitchItem(Block block, Properties properties, @Nullable Room room) {
        super(block, properties, room, Lighting::isLamp, "lamp", "item.reikos_furniture.light_switch.tooltip");
    }

    /** Adds the lamp to the switch's list, or takes it off if it is already linked. */
    public static void linkLamp(ItemStack stack, BlockPos lamp, @Nullable Player player) {
        ((LightSwitchItem) Lighting.LIGHT_SWITCH.get().asItem()).link(stack, lamp, player);
    }
}
