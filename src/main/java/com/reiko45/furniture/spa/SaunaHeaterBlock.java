package com.reiko45.furniture.spa;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.entity.SeatEntity;
import com.reiko45.furniture.core.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

/**
 * A sauna stove with stones on top. Pour a water bottle (or a bucket) on the stones for half a minute of
 * steam; whoever sits on a sauna bench within {@link #RANGE} blocks meanwhile gets Regeneration.
 */
public class SaunaHeaterBlock extends FurnitureBlock {
    /** Steam left, in steps of {@link #STEP_TICKS}: six steps make half a minute. */
    public static final IntegerProperty STEAM = IntegerProperty.create("steam", 0, 6);
    public static final int STEP_TICKS = 100;
    public static final int RANGE = 4;

    public SaunaHeaterBlock(Properties properties) {
        super(properties, ShapeUtil.boxes(ShapeUtil.box(2, 0, 2, 14, 14, 14)));
        registerDefaultState(defaultBlockState().setValue(STEAM, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(STEAM);
    }

    private static boolean isWater(ItemStack stack) {
        if (stack.is(Items.WATER_BUCKET)) {
            return true;
        }
        PotionContents contents = stack.get(DataComponents.POTION_CONTENTS);
        return stack.is(Items.POTION) && contents != null && contents.is(Potions.WATER);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                              InteractionHand hand, BlockHitResult hit) {
        if (!isWater(stack)) {
            return super.useItemOn(stack, state, level, pos, player, hand, hit);
        }
        if (!level.isClientSide) {
            boolean wasSteaming = state.getValue(STEAM) > 0;
            level.setBlock(pos, state.setValue(STEAM, 6), Block.UPDATE_ALL);
            if (!wasSteaming) {
                level.scheduleTick(pos, this, STEP_TICKS);
            }
            level.playSound(null, pos, ModSounds.STEAM_HISS.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
            ItemStack empty = new ItemStack(stack.is(Items.WATER_BUCKET) ? Items.BUCKET : Items.GLASS_BOTTLE);
            player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, empty));
            warm(level, pos);
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int steam = state.getValue(STEAM);
        if (steam > 0) {
            warm(level, pos);
            level.setBlock(pos, state.setValue(STEAM, steam - 1), Block.UPDATE_ALL);
            if (steam > 1) {
                level.scheduleTick(pos, this, STEP_TICKS);
            }
        }
    }

    /** Gives everyone sitting on a sauna bench nearby Regeneration until the next step. */
    public static void warm(Level level, BlockPos pos) {
        for (BlockPos near : BlockPos.betweenClosed(pos.offset(-RANGE, -1, -RANGE), pos.offset(RANGE, 1, RANGE))) {
            if (level.getBlockState(near).getBlock() instanceof SaunaBenchBlock) {
                for (Player player : SeatEntity.sitters(level, near)) {
                    player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, STEP_TICKS + 20, 0, true, true));
                }
            }
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(STEAM) > 0) {
            level.addParticle(ParticleTypes.CLOUD, pos.getX() + 0.3 + random.nextDouble() * 0.4, pos.getY() + 0.95,
                    pos.getZ() + 0.3 + random.nextDouble() * 0.4, 0, 0.04, 0);
        }
        if (random.nextInt(6) == 0) {
            level.addParticle(ParticleTypes.SMALL_FLAME, pos.getX() + 0.5, pos.getY() + 0.35, pos.getZ() + 0.15, 0, 0, 0);
        }
    }
}
