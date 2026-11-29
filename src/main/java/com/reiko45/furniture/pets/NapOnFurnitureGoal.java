package com.reiko45.furniture.pets;

import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.block.FurnitureBedBlock;
import com.reiko45.furniture.core.config.FurnitureConfig;
import com.reiko45.furniture.core.entity.SeatEntity;
import com.reiko45.furniture.livingroom.SofaBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;

/**
 * An idle tamed cat or dog walks to a pet bed nearby (or, with the "Pets Use Furniture" setting on, a sofa or
 * a bed) and naps there for half a minute to a minute: cats curl up, dogs settle down. Pets don't wander off
 * from an owner who is around, don't take a seat someone sits on, and don't share a spot.
 */
public class NapOnFurnitureGoal extends MoveToBlockGoal {
    public static final int MIN_NAP = 600;
    public static final int EXTRA_NAP = 600;
    /** How far away an owner who is around may be. */
    public static final double OWNER_RANGE = 16;
    private final TamableAnimal pet;
    private int napTicks;
    private int napLength;
    private boolean napping;

    public NapOnFurnitureGoal(TamableAnimal pet) {
        super(pet, 1.0, 8, 2);
        this.pet = pet;
    }

    /** Whether {@code pos} is a free spot for {@code pet} to nap on; sofas and beds only when {@code furniture}. */
    public static boolean isNapSpot(LevelReader level, BlockPos pos, TamableAnimal pet, boolean furniture) {
        Block block = level.getBlockState(pos).getBlock();
        boolean spot = block instanceof PetBedBlock || furniture && (block instanceof SofaBlock || block instanceof FurnitureBedBlock);
        if (!spot || !level.isEmptyBlock(pos.above())) {
            return false;
        }
        if (level instanceof Level world) {
            if (SeatEntity.occupant(world, pos) != null) {
                return false; // somebody sits there
            }
            return world.getEntitiesOfClass(TamableAnimal.class, new AABB(pos).expandTowards(0, 1, 0), other -> other != pet).isEmpty();
        }
        return true;
    }

    private boolean ready() {
        LivingEntity owner = pet.getOwner();
        return pet.isTame() && !pet.isOrderedToSit() && pet.getTarget() == null && !pet.isPassenger()
                && (owner == null || owner.level() != pet.level() || owner.distanceTo(pet) <= OWNER_RANGE);
    }

    @Override
    public boolean canUse() {
        return ready() && super.canUse();
    }

    @Override
    public boolean canContinueToUse() {
        return napTicks < napLength && ready() && super.canContinueToUse();
    }

    @Override
    protected boolean isValidTarget(LevelReader level, BlockPos pos) {
        return isNapSpot(level, pos, pet, FurnitureConfig.petsUseFurniture());
    }

    /** Lie on the piece itself (a pet bed is low), not on top of the block above it. */
    @Override
    protected BlockPos getMoveToTarget() {
        return blockPos;
    }

    @Override
    public void start() {
        super.start();
        napTicks = 0;
        napLength = MIN_NAP + pet.getRandom().nextInt(EXTRA_NAP);
        napping = false;
    }

    @Override
    public void stop() {
        super.stop();
        pose(false);
    }

    @Override
    public void tick() {
        super.tick();
        boolean reached = isReachedTarget();
        pose(reached);
        if (reached) {
            napTicks++;
            if (!napping && pet.getOwner() instanceof ServerPlayer owner && owner.distanceTo(pet) <= OWNER_RANGE) {
                FurnitureActionTrigger.award(owner, FurnitureActionTrigger.PET_NAP);
            }
            napping = true;
        }
    }

    /** Cats curl up; dogs have no lying pose, so they sit. */
    private void pose(boolean resting) {
        if (pet instanceof Cat cat) {
            cat.setInSittingPose(false); // sitting shows over lying (vanilla's bed goal does the same)
            cat.setLying(resting);
        } else {
            pet.setInSittingPose(resting);
        }
    }
}
