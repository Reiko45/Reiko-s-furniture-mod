package com.reiko45.furniture.gym;

import com.reiko45.furniture.core.ShapeUtil;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

/**
 * A punching bag hanging from the ceiling. Punch it (left-click) and it swings with a thud; ten punches
 * in a row give Haste.
 */
public class PunchingBagBlock extends FurnitureBlock {
    public static final BooleanProperty SWINGING = BooleanProperty.create("swinging");
    public static final int SWING_TICKS = 8;

    public PunchingBagBlock(Properties properties) {
        super(properties, ShapeUtil.boxes(ShapeUtil.box(4.5, 1, 4.5, 11.5, 16, 11.5)));
        registerDefaultState(defaultBlockState().setValue(SWINGING, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(SWINGING);
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return Block.canSupportCenter(level, pos.above(), Direction.DOWN);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor, LevelAccessor level, BlockPos pos,
                                     BlockPos neighborPos) {
        if (direction == Direction.UP && !canSurvive(state, level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, direction, neighbor, level, pos, neighborPos);
    }

    @Override
    protected void attack(BlockState state, Level level, BlockPos pos, Player player) {
        if (!level.isClientSide) {
            hit(level, pos, state, player);
        }
    }

    /** One punch: the bag swings and thuds, and it counts towards a workout. */
    public void hit(Level level, BlockPos pos, BlockState state, Player player) {
        level.setBlock(pos, state.setValue(SWINGING, true), Block.UPDATE_ALL);
        level.scheduleTick(pos, this, SWING_TICKS);
        level.playSound(null, pos, ModSounds.PUNCH_THUD.get(), SoundSource.BLOCKS, 1.0F, 0.9F + level.random.nextFloat() * 0.2F);
        if (player instanceof ServerPlayer serverPlayer) {
            Workouts.punch(serverPlayer);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(SWINGING)) {
            level.setBlock(pos, state.setValue(SWINGING, false), Block.UPDATE_ALL);
        }
    }
}
