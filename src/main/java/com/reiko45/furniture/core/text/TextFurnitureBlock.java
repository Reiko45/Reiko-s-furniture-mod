package com.reiko45.furniture.core.text;

import com.reiko45.furniture.core.block.FurnitureBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * A doormat, house number plate or shop sign: the text editor opens when it is placed and when it is
 * right-clicked with an empty hand.
 */
public class TextFurnitureBlock extends FurnitureBlock implements EntityBlock, TextFurniture {
    private final int lines;
    private final int maxLength;
    private final Style style;

    public TextFurnitureBlock(Properties properties, VoxelShape northShape, int lines, int maxLength, Style style) {
        super(properties, northShape);
        this.lines = lines;
        this.maxLength = maxLength;
        this.style = style;
    }

    @Override
    public int textLines() {
        return lines;
    }

    @Override
    public int maxLength() {
        return maxLength;
    }

    @Override
    public Style textStyle() {
        return style;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.isClientSide) {
            TextClient.openEditor(level, pos);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (level.isClientSide && placer instanceof Player) {
            TextClient.openEditorFor(level, pos, placer);
        }
    }

    @Override
    @Nullable
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TextBlockEntity(pos, state);
    }
}
