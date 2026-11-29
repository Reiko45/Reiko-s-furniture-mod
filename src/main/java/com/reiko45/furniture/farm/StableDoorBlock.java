package com.reiko45.furniture.farm;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A stable door: a wooden door split across the middle. It opens like any door, and sneak + right-click
 * (with an empty hand) opens just the top half, so a horse can look out but not walk out. Both halves
 * share {@link #TOP_OPEN}: vanilla doors copy the other half's whole state whenever it changes.
 */
public class StableDoorBlock extends DoorBlock {
    public static final MapCodec<StableDoorBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BlockSetType.CODEC.fieldOf("block_set_type").forGetter(DoorBlock::type), propertiesCodec()
    ).apply(instance, StableDoorBlock::new));
    /** Only the top half is open (the door as a whole is closed). */
    public static final BooleanProperty TOP_OPEN = BooleanProperty.create("top_open");

    public StableDoorBlock(BlockSetType type, Properties properties) {
        super(type, properties);
        registerDefaultState(defaultBlockState().setValue(TOP_OPEN, false));
    }

    @Override
    public MapCodec<? extends DoorBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(TOP_OPEN);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!type().canOpenByHand()) {
            return InteractionResult.PASS;
        }
        BlockState next;
        boolean opening;
        if (player.isSecondaryUseActive() && !state.getValue(OPEN)) {
            next = state.cycle(TOP_OPEN);
            opening = next.getValue(TOP_OPEN);
        } else {
            next = state.cycle(OPEN).setValue(TOP_OPEN, false);
            opening = next.getValue(OPEN);
        }
        level.setBlock(pos, next, Block.UPDATE_CLIENTS | Block.UPDATE_IMMEDIATE);
        level.playSound(player, pos, opening ? type().doorOpen() : type().doorClose(), SoundSource.BLOCKS, 1.0F,
                level.getRandom().nextFloat() * 0.1F + 0.9F);
        level.gameEvent(player, opening ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, pos);
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    /** With only the top open, the top half is out of the way and the bottom half still keeps animals in. */
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        boolean topOpen = state.getValue(TOP_OPEN) && state.getValue(HALF) == DoubleBlockHalf.UPPER;
        return super.getShape(topOpen ? state.setValue(OPEN, true) : state, level, pos, context);
    }
}
