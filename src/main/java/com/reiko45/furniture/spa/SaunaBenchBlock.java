package com.reiko45.furniture.spa;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.block.SeatBlock;

/** A slatted sauna bench. Sitting on one near a steaming sauna heater gives Regeneration. */
public class SaunaBenchBlock extends SeatBlock {
    public SaunaBenchBlock(Properties properties) {
        super(properties, ShapeUtil.boxes(ShapeUtil.box(0, 0, 2, 16, 8, 14)), 8);
    }
}
