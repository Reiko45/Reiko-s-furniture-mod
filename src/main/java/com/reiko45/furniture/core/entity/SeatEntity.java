package com.reiko45.furniture.core.entity;

import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.block.SeatBlock;
import com.reiko45.furniture.core.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.DismountHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * Invisible entity a player rides while sitting on a {@link SeatBlock}. It removes itself as soon as
 * nobody is sitting on it or the seat block is gone.
 */
public class SeatEntity extends Entity {
    public SeatEntity(EntityType<? extends SeatEntity> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    private SeatEntity(Level level, BlockPos pos, double height) {
        this(ModEntities.SEAT.get(), level);
        setPos(pos.getX() + 0.5, pos.getY() + height, pos.getZ() + 0.5);
    }

    /** The players sitting on the seat at {@code pos}. */
    public static java.util.List<Player> sitters(Level level, BlockPos pos) {
        java.util.List<Player> players = new java.util.ArrayList<>();
        for (SeatEntity seat : level.getEntitiesOfClass(SeatEntity.class, new AABB(pos))) {
            for (net.minecraft.world.entity.Entity passenger : seat.getPassengers()) {
                if (passenger instanceof Player player) {
                    players.add(player);
                }
            }
        }
        return players;
    }

    /** Whoever sits on the seat at {@code pos}, if anyone. */
    @Nullable
    public static Entity occupant(Level level, BlockPos pos) {
        for (SeatEntity seat : level.getEntitiesOfClass(SeatEntity.class, new AABB(pos))) {
            if (!seat.getPassengers().isEmpty()) {
                return seat.getPassengers().get(0);
            }
        }
        return null;
    }

    /**
     * Seats a player or a villager on the block at {@code pos}. A villager gets up for a player who wants
     * the seat; otherwise only one may sit on each seat.
     *
     * @param height seat height in blocks above the bottom of the block
     * @return true if they are now sitting
     */
    public static boolean sit(Level level, BlockPos pos, double height, LivingEntity sitter) {
        for (SeatEntity seat : level.getEntitiesOfClass(SeatEntity.class, new AABB(pos))) {
            Entity occupant = seat.getPassengers().isEmpty() ? null : seat.getPassengers().get(0);
            if (occupant == null || !(sitter instanceof Player) || occupant instanceof Player) {
                return false; // somebody is already sitting here
            }
            occupant.stopRiding();
            seat.discard();
        }
        SeatEntity seat = new SeatEntity(level, pos, height);
        level.addFreshEntity(seat);
        if (!sitter.startRiding(seat)) {
            seat.discard();
            return false;
        }
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && (getPassengers().isEmpty()
                || !(level().getBlockState(blockPosition()).getBlock() instanceof SeatBlock))) {
            ejectPassengers();
            discard();
        }
    }

    /**
     * Where the rider sits: players have their hips at the seat already; other riders (villagers) are
     * lowered by as much, so their hips are at the seat too rather than their feet.
     */
    @Override
    protected Vec3 getPassengerAttachmentPoint(Entity passenger, EntityDimensions dimensions, float partialTick) {
        Vec3 point = new Vec3(0, -0.6, 0).add(passenger.getVehicleAttachmentPoint(this));
        BlockState state = level().getBlockState(blockPosition());
        return state.getBlock() instanceof SeatBlock seat ? point.add(seat.riderOffset(level(), blockPosition(), state)) : point;
    }

    /** Mobs sitting down face the way the seat faces. */
    @Override
    protected void positionRider(Entity passenger, MoveFunction callback) {
        super.positionRider(passenger, callback);
        BlockState state = level().getBlockState(blockPosition());
        if (passenger instanceof Mob mob && state.getBlock() instanceof SeatBlock seat && state.hasProperty(FurnitureBlock.FACING)) {
            float yaw = seat.sitterFacing(state).toYRot();
            mob.setYRot(yaw);
            mob.setYBodyRot(yaw);
            mob.setYHeadRot(yaw + Mth.clamp(Mth.wrapDegrees(mob.getYHeadRot() - yaw), -75F, 75F));
        }
    }

    @Override
    public Vec3 getDismountLocationForPassenger(LivingEntity passenger) {
        BlockPos pos = blockPosition();
        BlockState state = level().getBlockState(pos);
        Direction front = state.hasProperty(FurnitureBlock.FACING) ? state.getValue(FurnitureBlock.FACING) : Direction.NORTH;
        // Stand up in front of the seat if possible, otherwise to the side or behind it.
        for (Direction dir : new Direction[] {front, front.getClockWise(), front.getCounterClockWise(), front.getOpposite()}) {
            Vec3 spot = DismountHelper.findSafeDismountLocation(passenger.getType(), level(), pos.relative(dir), false);
            if (spot != null) {
                return spot;
            }
        }
        return super.getDismountLocationForPassenger(passenger);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
    }
}
