package com.reiko45.furniture.lab;

import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.block.FurnitureBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A brass telescope on a tripod. Right-click to look through it: the view zooms in like a spyglass until
 * you move, sneak or open a screen. At night it tells you the moon's phase.
 */
public class TelescopeBlock extends FurnitureBlock {
    public TelescopeBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape);
    }

    /** Night, and nothing between the telescope and the sky. */
    public static boolean canSeeStars(Level level, BlockPos pos) {
        long time = level.getDayTime() % 24000;
        return level.dimensionType().hasSkyLight() && !level.dimensionType().hasFixedTime() && time >= 13000 && time <= 23000
                && level.canSeeSky(pos.above());
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.isClientSide) {
            LabClient.lookThrough(pos);
        } else if (canSeeStars(level, pos)) {
            player.displayClientMessage(Component.translatable("message.reikos_furniture.moon_phase",
                    Component.translatable("message.reikos_furniture.moon_phase." + level.getMoonPhase())), true);
            FurnitureActionTrigger.award(player, FurnitureActionTrigger.STARGAZER);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
