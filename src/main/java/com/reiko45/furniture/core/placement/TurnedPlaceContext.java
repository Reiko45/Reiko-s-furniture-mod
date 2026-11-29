package com.reiko45.furniture.core.placement;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.phys.BlockHitResult;

/**
 * A placement in which the player seems to face a quarter turn (or more) further round. Pieces work out
 * which way they face, where their other halves go and how they join from
 * {@link #getHorizontalDirection()}, so turning that one direction turns the whole placement. Pieces that
 * hang on the face that was clicked (wall lights, doorbells) don't use it, and aren't turned.
 */
public class TurnedPlaceContext extends BlockPlaceContext {
    private final Rotation rotation;

    public TurnedPlaceContext(BlockPlaceContext original, Rotation rotation) {
        super(original.getLevel(), original.getPlayer(), original.getHand(), original.getItemInHand(), hitResult(original));
        this.rotation = rotation;
    }

    /** The click the original placement came from: on the block clicked, or on the one being replaced. */
    private static BlockHitResult hitResult(BlockPlaceContext original) {
        BlockPos clicked = original.replacingClickedOnBlock()
                ? original.getClickedPos() : original.getClickedPos().relative(original.getClickedFace().getOpposite());
        return new BlockHitResult(original.getClickLocation(), original.getClickedFace(), clicked, original.isInside());
    }

    @Override
    public Direction getHorizontalDirection() {
        Direction direction = super.getHorizontalDirection();
        // Called by the constructor too, before the rotation is set.
        return rotation == null ? direction : rotation.rotate(direction);
    }
}
