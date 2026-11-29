package com.reiko45.furniture.farm;

import com.reiko45.furniture.core.block.FurnitureBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A milk can that keeps up to four buckets of milk: pour a milk bucket in, or fill an empty bucket from it.
 * A comparator reads how full it is.
 */
public class MilkCanBlock extends FurnitureBlock {
    public static final int CAPACITY = 4;
    public static final IntegerProperty MILK = IntegerProperty.create("milk", 0, CAPACITY);

    public MilkCanBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape);
        registerDefaultState(defaultBlockState().setValue(MILK, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(MILK);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                              InteractionHand hand, BlockHitResult hit) {
        int milk = state.getValue(MILK);
        if (stack.is(Items.MILK_BUCKET) && milk < CAPACITY) {
            return pour(level, pos, state.setValue(MILK, milk + 1), player, hand, stack, new ItemStack(Items.BUCKET),
                    SoundEvents.BUCKET_EMPTY, GameEvent.FLUID_PLACE);
        }
        if (stack.is(Items.BUCKET) && milk > 0) {
            return pour(level, pos, state.setValue(MILK, milk - 1), player, hand, stack, new ItemStack(Items.MILK_BUCKET),
                    SoundEvents.BUCKET_FILL, GameEvent.FLUID_PICKUP);
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }

    private static ItemInteractionResult pour(Level level, BlockPos pos, BlockState next, Player player, InteractionHand hand,
                                              ItemStack used, ItemStack result, SoundEvent sound,
                                              net.minecraft.core.Holder<GameEvent> event) {
        if (!level.isClientSide) {
            player.awardStat(Stats.ITEM_USED.get(used.getItem()));
            player.setItemInHand(hand, ItemUtils.createFilledResult(used, player, result));
            level.setBlock(pos, next, Block.UPDATE_ALL);
            level.playSound(null, pos, sound, SoundSource.BLOCKS, 1.0F, 1.0F);
            level.gameEvent(player, event, pos);
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
        return state.getValue(MILK) * 15 / CAPACITY;
    }
}
