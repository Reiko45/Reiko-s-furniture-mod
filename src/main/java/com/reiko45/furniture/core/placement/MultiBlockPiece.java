package com.reiko45.furniture.core.placement;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

/**
 * A piece that puts more blocks into the world than a tall piece or a bed does (a bunk bed with its top
 * bunks, the 3 by 2 projector screen). Its {@code setPlacedBy} places exactly {@link #extraParts}, so
 * the placement preview and room blueprints know every block it needs.
 */
public interface MultiBlockPiece {
    /** The blocks the piece adds when its main block {@code state} is placed at {@code main} (not the main block). */
    List<PieceLayout.Part> extraParts(BlockPos main, BlockState state);

    /** Whether {@code state} is the block the item places (the others are added around it). */
    boolean isMainPart(BlockState state);
}
