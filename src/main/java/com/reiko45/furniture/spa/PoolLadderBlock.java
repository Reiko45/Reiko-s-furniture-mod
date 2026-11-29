package com.reiko45.furniture.spa;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.block.FurnitureBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/** A steel pool ladder. Hang it on the side of a block (it faces away from it); climb it like a ladder, also under water. */
public class PoolLadderBlock extends FurnitureBlock {
    public PoolLadderBlock(Properties properties) {
        super(properties, ShapeUtil.boxes(ShapeUtil.box(1, 0, 12, 15, 16, 16)));
    }

    /** Clicking the side of a block hangs the ladder on it; clicking the ground stands it in front of you. */
    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state != null && context.getClickedFace().getAxis().isHorizontal()) {
            state = state.setValue(FACING, context.getClickedFace());
        }
        return state;
    }

    @Override
    public boolean isLadder(BlockState state, LevelReader level, BlockPos pos, LivingEntity entity) {
        return true;
    }
}
