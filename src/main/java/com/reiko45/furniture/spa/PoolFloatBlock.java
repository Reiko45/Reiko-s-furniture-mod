package com.reiko45.furniture.spa;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.block.SeatBlock;
import com.reiko45.furniture.core.item.FurnitureBlockItem;
import com.reiko45.furniture.core.Room;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/** An inflatable pool ring. It floats on still water, like a lily pad, and you can sit on it. */
public class PoolFloatBlock extends SeatBlock {
    public PoolFloatBlock(Properties properties) {
        super(properties, ShapeUtil.boxes(ShapeUtil.box(1, 0, 1, 15, 3, 15)), 2);
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        FluidState below = level.getFluidState(pos.below());
        return below.is(Fluids.WATER) && below.isSource() && level.getFluidState(pos).isEmpty();
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor, LevelAccessor level, BlockPos pos,
                                     BlockPos neighborPos) {
        if (direction == Direction.DOWN && !canSurvive(state, level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, direction, neighbor, level, pos, neighborPos);
    }

    /** The float's item: it is put down on the water you look at, like a lily pad. */
    public static class FloatItem extends FurnitureBlockItem {
        public FloatItem(Block block, Room room) {
            super(block, new Item.Properties(), room);
        }

        @Override
        public InteractionResult useOn(UseOnContext context) {
            return InteractionResult.PASS;
        }

        @Override
        public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            BlockHitResult water = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
            InteractionResult result = super.useOn(new UseOnContext(player, hand, water.withPosition(water.getBlockPos().above())));
            return new InteractionResultHolder<>(result, player.getItemInHand(hand));
        }

        /** The preview shows the float on the water looked at, not on the bottom of the pool. */
        @Override
        public BlockHitResult previewTarget(Player player, BlockHitResult hit) {
            BlockHitResult water = getPlayerPOVHitResult(player.level(), player, ClipContext.Fluid.SOURCE_ONLY);
            return water.getType() == HitResult.Type.MISS ? hit : water.withPosition(water.getBlockPos().above());
        }
    }

    /** Villagers don't sit here. */
    @Override
    public boolean villagersSit() {
        return false;
    }
}
