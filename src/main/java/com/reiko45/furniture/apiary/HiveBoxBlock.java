package com.reiko45.furniture.apiary;

import com.mojang.serialization.MapCodec;
import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A beekeeper's hive box: stacked wooden boxes under a roof. Bees live in it just like in a beehive (it is
 * one underneath: the vanilla block entity, the bees' home point of interest and the beehive tag), so it
 * fills with honey, and shears or a glass bottle take it out when it's full.
 */
public class HiveBoxBlock extends BeehiveBlock {
    public static final MapCodec<HiveBoxBlock> CODEC = simpleCodec(HiveBoxBlock::new);
    private static final VoxelShape SHAPE = Block.box(1, 0, 1, 15, 14, 15);

    public HiveBoxBlock(Properties properties) {
        super(properties);
    }

    @Override
    @SuppressWarnings("unchecked")
    public MapCodec<BeehiveBlock> codec() {
        return (MapCodec<BeehiveBlock>) (MapCodec<?>) CODEC;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    /** Harvesting a full hive box counts for the Busy Bee advancement. */
    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                              InteractionHand hand, BlockHitResult hit) {
        boolean full = state.getValue(HONEY_LEVEL) >= MAX_HONEY_LEVELS;
        ItemInteractionResult result = super.useItemOn(stack, state, level, pos, player, hand, hit);
        if (full && !level.isClientSide && level.getBlockState(pos).getValue(HONEY_LEVEL) < MAX_HONEY_LEVELS) {
            FurnitureActionTrigger.award(player, FurnitureActionTrigger.BUSY_BEE);
        }
        return result;
    }
}
