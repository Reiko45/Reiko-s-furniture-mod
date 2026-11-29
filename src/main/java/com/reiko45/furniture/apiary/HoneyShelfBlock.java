package com.reiko45.furniture.apiary;

import com.reiko45.furniture.core.display.DisplayFurnitureBlock;
import com.reiko45.furniture.core.display.DisplaySlot;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A shop shelf on the wall for honey and candles: three on each of its two shelves. */
public class HoneyShelfBlock extends DisplayFurnitureBlock {
    public HoneyShelfBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape, shelfSlots());
    }

    private static List<DisplaySlot> shelfSlots() {
        List<DisplaySlot> slots = new ArrayList<>();
        for (float y : new float[] {9F, 2F}) {
            for (float x : new float[] {3.5F, 8F, 12.5F}) {
                slots.add(new DisplaySlot(x, y, 12.5F, false, 0.36F));
            }
        }
        return slots;
    }

    @Override
    public boolean accepts(ItemStack stack) {
        return stack.is(Items.HONEY_BOTTLE) || stack.is(Items.HONEYCOMB) || stack.is(Items.HONEY_BLOCK) || stack.is(Items.HONEYCOMB_BLOCK)
                || stack.is(ItemTags.CANDLES);
    }

    @Override
    public int maxPerSlot() {
        return 4;
    }
}
