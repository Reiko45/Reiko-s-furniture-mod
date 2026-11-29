package com.reiko45.furniture.lab;

import com.mojang.serialization.MapCodec;
import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.BrewingStandMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BrewingStandBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BrewingStandBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.event.brewing.PlayerBrewedPotionEvent;

/**
 * An alembic: a brewing stand dressed up as a chemistry set. It is a real brewing stand underneath (the
 * vanilla block entity and screen), so every potion mix works, blaze powder fuels it and hoppers fill it.
 * Its own screen title says "Alembic".
 */
public class AlembicBlock extends BrewingStandBlock {
    public static final MapCodec<AlembicBlock> CODEC = simpleCodec(AlembicBlock::new);
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    private static final VoxelShape SHAPE = Block.box(1, 0, 1, 15, 14, 15);

    public AlembicBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH));
    }

    @Override
    @SuppressWarnings("unchecked")
    public MapCodec<BrewingStandBlock> codec() {
        return (MapCodec<BrewingStandBlock>) (MapCodec<?>) CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof BrewingStandBlockEntity stand) {
            player.openMenu(new SimpleMenuProvider((id, inventory, p) -> new Menu(id, inventory, stand, stand.dataAccess),
                    Component.translatable(getDescriptionId())));
            player.awardStat(Stats.INTERACT_WITH_BREWINGSTAND);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    /** Bubbles in the flask while there are bottles to brew. */
    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        boolean bottles = state.getValue(HAS_BOTTLE[0]) || state.getValue(HAS_BOTTLE[1]) || state.getValue(HAS_BOTTLE[2]);
        if (bottles && random.nextInt(3) == 0) {
            level.addParticle(ParticleTypes.BUBBLE_POP, pos.getX() + 0.4 + random.nextDouble() * 0.2, pos.getY() + 0.8,
                    pos.getZ() + 0.4 + random.nextDouble() * 0.2, 0, 0.02, 0);
        }
        if (bottles && random.nextInt(8) == 0) {
            level.addParticle(ParticleTypes.SMOKE, pos.getX() + 0.5, pos.getY() + 0.9, pos.getZ() + 0.5, 0, 0.01, 0);
        }
    }

    /** Taking a brewed potion out of an alembic counts for the Mad Scientist advancement. */
    public static void onPotionBrewed(PlayerBrewedPotionEvent event) {
        if (event.getEntity().containerMenu instanceof Menu) {
            FurnitureActionTrigger.award(event.getEntity(), FurnitureActionTrigger.MAD_SCIENTIST);
        }
    }

    /** The vanilla brewing screen, opened from an alembic (only the server knows the difference). */
    static class Menu extends BrewingStandMenu {
        Menu(int id, Inventory inventory, Container stand, ContainerData data) {
            super(id, inventory, stand, data);
        }
    }
}
