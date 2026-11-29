package com.reiko45.furniture.farm;

import com.reiko45.furniture.core.display.DisplayFurnitureBlock;
import com.reiko45.furniture.core.display.DisplaySlot;
import java.util.List;
import net.minecraft.world.item.AnimalArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A saddle rack on the wall: a saddle on its arm, horse armor on one hook and a lead on the other. */
public class SaddleRackBlock extends DisplayFurnitureBlock {
    public static final int SADDLE = 0;
    public static final int ARMOR = 1;
    public static final int LEAD = 2;

    public SaddleRackBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape, List.of(
                new DisplaySlot(8, 5.5F, 6.6F, false, 0.5F),        // the saddle, hanging over the end of the arm
                new DisplaySlot(3.5F, 1.8F, 12.2F, false, 0.4F),    // horse armor on the left hook
                new DisplaySlot(12.5F, 2.2F, 12.2F, false, 0.34F))); // a lead on the right hook
    }

    @Override
    public boolean accepts(ItemStack stack) {
        return slotFor(stack) >= 0;
    }

    @Override
    public int slotFor(ItemStack stack) {
        if (stack.is(Items.SADDLE)) {
            return SADDLE;
        }
        if (stack.getItem() instanceof AnimalArmorItem armor && armor.getBodyType() == AnimalArmorItem.BodyType.EQUESTRIAN) {
            return ARMOR;
        }
        return stack.is(Items.LEAD) ? LEAD : -1;
    }
}
