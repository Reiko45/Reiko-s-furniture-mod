package com.reiko45.furniture.core.block;

import com.reiko45.furniture.core.entity.SeatEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Furniture you can sit on by right-clicking it with an empty hand. */
public class SeatBlock extends FurnitureBlock {
    private final double seatHeight;
    private final boolean villagersSit;

    /**
     * @param seatHeight height of the seat surface in pixels (0-16)
     */
    public SeatBlock(Properties properties, VoxelShape northShape, double seatHeight) {
        this(properties, northShape, seatHeight, true);
    }

    /** @param villagersSit whether villagers sit on it (not on yoga mats, massage tables or kids' chairs) */
    public SeatBlock(Properties properties, VoxelShape northShape, double seatHeight, boolean villagersSit) {
        super(properties, northShape);
        this.seatHeight = seatHeight;
        this.villagersSit = villagersSit;
    }

    /** Whether villagers sit down on this seat when they have time (see VillagerSeating). */
    public boolean villagersSit() {
        return villagersSit;
    }

    /** Height of the seat surface in blocks. */
    public double seatHeight() {
        return seatHeight / 16.0;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
                                               BlockHitResult hit) {
        if (player.isPassenger() || player.isSecondaryUseActive()) {
            return InteractionResult.PASS;
        }
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }
        return SeatEntity.sit(level, pos, seatHeight(), player) ? InteractionResult.CONSUME : InteractionResult.PASS;
    }
}
