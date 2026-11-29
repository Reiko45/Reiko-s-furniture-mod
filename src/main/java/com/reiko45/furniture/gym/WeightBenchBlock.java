package com.reiko45.furniture.gym;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.block.SeatBlock;

/** A weight bench with a barbell: sit (lie) on it for a ten-second workout that gives Strength. */
public class WeightBenchBlock extends SeatBlock {
    public WeightBenchBlock(Properties properties) {
        super(properties, ShapeUtil.boxes(ShapeUtil.box(4, 0, 0, 12, 7, 16), ShapeUtil.box(0, 7, 12, 16, 15, 16)), 7);
    }

    /** Villagers don't sit here. */
    @Override
    public boolean villagersSit() {
        return false;
    }
}
