package com.reiko45.furniture.farm;

import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.display.DisplayBlockEntity;
import com.reiko45.furniture.core.display.DisplayFurnitureBlock;
import com.reiko45.furniture.core.display.DisplaySlot;
import com.reiko45.furniture.core.registry.ModBlockEntities;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * A nesting box: chickens close by lay their eggs in it instead of on the ground (up to 16 eggs). Take
 * them out with an empty hand.
 */
public class NestingBoxBlock extends DisplayFurnitureBlock {
    public static final int INTERVAL = 20;
    /** A chicken this close to laying lays in the box; checking every {@link #INTERVAL} ticks catches every egg. */
    public static final int ABOUT_TO_LAY = INTERVAL;
    public static final int MAX_EGGS = 16;

    public NestingBoxBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape, List.of(new DisplaySlot(8, 3F, 8F, false, 0.3F)));
    }

    /** Only chickens put eggs in. */
    @Override
    public boolean accepts(ItemStack stack) {
        return false;
    }

    @Override
    public int maxPerSlot() {
        return MAX_EGGS;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        boolean eggs = level.getBlockEntity(pos) instanceof DisplayBlockEntity box && !box.isEmpty();
        InteractionResult result = super.useWithoutItem(state, level, pos, player, hit);
        if (eggs && !level.isClientSide) {
            FurnitureActionTrigger.award(player, FurnitureActionTrigger.FARM_FRESH);
        }
        return result;
    }

    @Override
    @Nullable
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide || type != ModBlockEntities.DISPLAY.get()) {
            return null;
        }
        return (lvl, pos, st, box) -> collect((ServerLevel) lvl, pos, (DisplayBlockEntity) box);
    }

    private static void collect(ServerLevel level, BlockPos pos, DisplayBlockEntity box) {
        if (level.getGameTime() % INTERVAL != 0) {
            return;
        }
        ItemStack egg = new ItemStack(Items.EGG);
        for (Chicken chicken : level.getEntitiesOfClass(Chicken.class, new AABB(pos).inflate(3, 2, 3),
                hen -> hen.isAlive() && !hen.isBaby() && !hen.isChickenJockey() && hen.eggTime <= ABOUT_TO_LAY)) {
            if (!box.canInsert(egg)) {
                return; // full: the rest lay on the ground as usual
            }
            chicken.eggTime = chicken.getRandom().nextInt(6000) + 6000;
            box.insert(egg.copy(), null);
            level.playSound(null, pos, SoundEvents.CHICKEN_EGG, SoundSource.NEUTRAL, 1.0F,
                    (level.random.nextFloat() - level.random.nextFloat()) * 0.2F + 1.0F);
            chicken.gameEvent(GameEvent.ENTITY_PLACE);
        }
    }
}
