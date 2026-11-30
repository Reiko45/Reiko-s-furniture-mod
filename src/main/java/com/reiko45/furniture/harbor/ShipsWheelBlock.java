package com.reiko45.furniture.harbor;

import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.registry.ModSounds;
import com.reiko45.furniture.library.GlobeBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A ship's wheel on a post. Right-click to spin it: like a globe, it turns in 22.5 degree steps and slowly
 * comes to a stop. Its eight spokes look the same every other step, so two models show it turning.
 */
public class ShipsWheelBlock extends GlobeBlock {
    public ShipsWheelBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide) {
            FurnitureActionTrigger.award(player, FurnitureActionTrigger.AHOY);
        }
        return super.useWithoutItem(state, level, pos, player, hit);
    }

    @Override
    protected SoundEvent spinSound() {
        return ModSounds.SHIPS_WHEEL.get();
    }
}
