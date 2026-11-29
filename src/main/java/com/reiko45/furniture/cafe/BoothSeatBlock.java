package com.reiko45.furniture.cafe;

import com.reiko45.furniture.livingroom.SofaBlock;
import net.minecraft.world.level.block.Block;

/** A booth seat: a sofa with a high back that only joins other booth seats. */
public class BoothSeatBlock extends SofaBlock {
    public BoothSeatBlock(Properties properties) {
        super(properties, 8, null);
    }

    @Override
    public boolean joins(Block other) {
        return other instanceof BoothSeatBlock;
    }
}
