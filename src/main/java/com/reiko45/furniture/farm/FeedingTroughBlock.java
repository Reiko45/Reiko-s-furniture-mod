package com.reiko45.furniture.farm;

import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.display.DisplayBlockEntity;
import com.reiko45.furniture.core.display.DisplayFurnitureBlock;
import com.reiko45.furniture.core.display.DisplaySlot;
import com.reiko45.furniture.core.registry.ModBlockEntities;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.animal.horse.Donkey;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * A feeding trough: fill it with what farm animals eat (up to a stack). Troughs side by side join into
 * one long trough. Every couple of seconds one animal nearby that eats the food has some: a hurt animal
 * heals, and a grown-up animal with a partner nearby falls in love, so they breed as if a player had
 * fed them (with the usual wait before they can breed again).
 */
public class FeedingTroughBlock extends DisplayFurnitureBlock {
    /** Joined on the west side of a north-facing trough (the left of the model). */
    public static final BooleanProperty LEFT = BooleanProperty.create("left");
    /** Joined on the east side of a north-facing trough. */
    public static final BooleanProperty RIGHT = BooleanProperty.create("right");
    public static final int INTERVAL = 40;
    public static final double RANGE = 6;
    /** How far away a partner may be for the trough to put an animal in the mood. */
    public static final double PARTNER_RANGE = 8;
    public static final float HEAL = 2;
    /** Food for farm animals (other animals' food, like meat for wolves, goes in the pet bowl). */
    private static final List<TagKey<Item>> FOOD = List.of(ItemTags.COW_FOOD, ItemTags.SHEEP_FOOD, ItemTags.PIG_FOOD,
            ItemTags.CHICKEN_FOOD, ItemTags.GOAT_FOOD, ItemTags.HORSE_FOOD, ItemTags.LLAMA_FOOD, ItemTags.RABBIT_FOOD, ItemTags.CAMEL_FOOD);

    public FeedingTroughBlock(Properties properties, VoxelShape northShape) {
        super(properties, northShape, List.of(new DisplaySlot(8, 5.6F, 8, true, 0.55F)));
        registerDefaultState(defaultBlockState().setValue(LEFT, false).setValue(RIGHT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LEFT, RIGHT);
    }

    @Override
    public boolean accepts(ItemStack stack) {
        return FOOD.stream().anyMatch(stack::is);
    }

    @Override
    public int maxPerSlot() {
        return 64;
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return state == null ? null : connect(state, context.getLevel(), context.getClickedPos());
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
                                     LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        return connect(super.updateShape(state, direction, neighborState, level, pos, neighborPos), level, pos);
    }

    private static BlockState connect(BlockState state, BlockGetter level, BlockPos pos) {
        Direction facing = state.getValue(FACING);
        return state.setValue(LEFT, joins(state, level.getBlockState(pos.relative(facing.getCounterClockWise()))))
                .setValue(RIGHT, joins(state, level.getBlockState(pos.relative(facing.getClockWise()))));
    }

    /** Troughs of any wood join when they face the same way. */
    private static boolean joins(BlockState state, BlockState other) {
        return other.getBlock() instanceof FeedingTroughBlock && other.getValue(FACING) == state.getValue(FACING);
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        return mirror == Mirror.NONE ? mirrored : mirrored.setValue(LEFT, state.getValue(RIGHT)).setValue(RIGHT, state.getValue(LEFT));
    }

    @Override
    @Nullable
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide || type != ModBlockEntities.DISPLAY.get()) {
            return null;
        }
        return (lvl, pos, st, trough) -> feed((ServerLevel) lvl, pos, (DisplayBlockEntity) trough);
    }

    private static void feed(ServerLevel level, BlockPos pos, DisplayBlockEntity trough) {
        if (level.getGameTime() % INTERVAL != 0) {
            return;
        }
        ItemStack food = trough.getItems().get(0);
        if (food.isEmpty()) {
            return;
        }
        List<Animal> eaters = level.getEntitiesOfClass(Animal.class, new AABB(pos).inflate(RANGE),
                animal -> animal.isAlive() && animal.isFood(food));
        for (Animal animal : eaters) {
            if (animal.getHealth() < animal.getMaxHealth()) {
                animal.heal(HEAL);
                eat(level, pos, trough, food);
                return;
            }
        }
        for (Animal animal : eaters) {
            if (canBreed(animal, food) && hasPartner(level, animal, food)) {
                animal.setInLove(null);
                eat(level, pos, trough, food);
                for (ServerPlayer player : level.getEntitiesOfClass(ServerPlayer.class, new AABB(pos).inflate(16))) {
                    FurnitureActionTrigger.award(player, FurnitureActionTrigger.FEEDING_TIME);
                }
                return;
            }
        }
    }

    /**
     * Whether this food from the trough would put the animal in the mood. Grown-ups that haven't bred lately
     * can be; horses and donkeys only when tamed, healthy and given a golden carrot or apple, as when a
     * player feeds them. Llamas, camels and mules only eat to heal.
     */
    public static boolean canBreed(Animal animal, ItemStack food) {
        if (animal.getAge() != 0 || !animal.canFallInLove()) {
            return false;
        }
        if (animal instanceof AbstractHorse horse) {
            return (horse instanceof Horse || horse instanceof Donkey) && horse.isTamed() && horse.getHealth() >= horse.getMaxHealth()
                    && (food.is(Items.GOLDEN_CARROT) || food.is(Items.GOLDEN_APPLE) || food.is(Items.ENCHANTED_GOLDEN_APPLE));
        }
        return true;
    }

    /** Another animal of the same kind nearby that is (or could get) in the mood too, so food isn't wasted on a lone one. */
    private static boolean hasPartner(ServerLevel level, Animal animal, ItemStack food) {
        return !level.getEntitiesOfClass(Animal.class, animal.getBoundingBox().inflate(PARTNER_RANGE),
                other -> other != animal && other.getClass() == animal.getClass() && other.isAlive()
                        && (other.isInLove() || canBreed(other, food))).isEmpty();
    }

    private static void eat(ServerLevel level, BlockPos pos, DisplayBlockEntity trough, ItemStack food) {
        level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, food.copyWithCount(1)), pos.getX() + 0.5, pos.getY() + 0.4,
                pos.getZ() + 0.5, 6, 0.25, 0.05, 0.15, 0.02);
        level.playSound(null, pos, SoundEvents.GENERIC_EAT, SoundSource.NEUTRAL, 0.8F, 1.0F);
        trough.shrink(0);
    }
}
