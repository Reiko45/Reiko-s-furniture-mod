package com.reiko45.furniture.gym;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.block.SeatBlock;

/** An exercise bike: sit on it for a ten-second workout that gives Jump Boost. */
public class ExerciseBikeBlock extends SeatBlock {
    public ExerciseBikeBlock(Properties properties) {
        super(properties, ShapeUtil.boxes(ShapeUtil.box(4, 0, 1, 12, 10, 15), ShapeUtil.box(5, 10, 1, 11, 15, 4)), 10);
    }

    /** Villagers don't sit here. */
    @Override
    public boolean villagersSit() {
        return false;
    }
}
