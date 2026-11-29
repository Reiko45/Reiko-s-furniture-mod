package com.reiko45.furniture.lab;

import com.reiko45.furniture.core.display.DisplayFurnitureBlock;
import com.reiko45.furniture.core.display.DisplaySlot;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A wall shelf for potions and other bottles: three on each of its two shelves. */
public class PotionShelfBlock extends DisplayFurnitureBlock {
    public PotionShelfBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape, bottles());
    }

    private static List<DisplaySlot> bottles() {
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
        return stack.getItem() instanceof PotionItem || stack.is(Items.GLASS_BOTTLE) || stack.is(Items.HONEY_BOTTLE)
                || stack.is(Items.EXPERIENCE_BOTTLE) || stack.is(Items.DRAGON_BREATH) || stack.is(Items.OMINOUS_BOTTLE);
    }
}
