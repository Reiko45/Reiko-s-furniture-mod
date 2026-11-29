package com.reiko45.furniture.camping;

import com.reiko45.furniture.core.block.FurnitureBedBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A bed made of one color of cloth (a tent, a sleeping bag, a hammock): sleep in it and set your spawn
 * like any bed. Its color is its own, so a dye doesn't recolor it (sneak and right-click with a dye to
 * swap it for another color instead, as with other fabric furniture).
 */
public class CampBedBlock extends FurnitureBedBlock {
    public CampBedBlock(Properties properties, VoxelShape shape, DyeColor color) {
        super(properties, shape);
        registerDefaultState(defaultBlockState().setValue(COLOR, color));
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                              InteractionHand hand, BlockHitResult hit) {
        if (stack.getItem() instanceof DyeItem) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }
}
