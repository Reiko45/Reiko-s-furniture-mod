package com.reiko45.furniture.core.elevator;

import net.minecraft.world.level.block.Block;

/**
 * An elevator: stand on it and jump to go up to the next elevator above, or sneak to go down to the
 * next one below (any color, up to {@link Elevators#RANGE} blocks away, with room to stand on top).
 */
public class ElevatorBlock extends Block {
    public ElevatorBlock(Properties properties) {
        super(properties);
    }
}
