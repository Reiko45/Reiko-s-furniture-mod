package com.reiko45.furniture.clinic;

import com.reiko45.furniture.core.block.SeatBlock;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A medical bed with the head end raised: right-click to sit up in it. While you sit in it hurt, it gives
 * Regeneration (see {@link ClinicFurniture#onPlayerTick}). Villagers leave it for the patients.
 */
public class MedicalBedBlock extends SeatBlock {
    public MedicalBedBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape, 8, false);
    }
}
