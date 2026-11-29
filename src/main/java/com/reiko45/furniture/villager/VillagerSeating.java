package com.reiko45.furniture.villager;

import com.google.common.collect.ImmutableSet;
import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.block.ConnectingTableBlock;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.block.SeatBlock;
import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import com.reiko45.furniture.core.config.FurnitureConfig;
import com.reiko45.furniture.core.entity.SeatEntity;
import com.reiko45.furniture.core.registry.ModBlocks;
import com.reiko45.furniture.livingroom.TvBlock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.WalkTarget;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiRecord;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.schedule.Activity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import org.jetbrains.annotations.Nullable;

/**
 * Villagers use furniture: when they have time (their idle and meeting hours), grown-up villagers now
 * and then walk to one of the mod's chairs, benches or sofas nearby and sit down for half a minute to a
 * minute and a half. At meeting time they prefer seats at a table, and in the evening seats facing a TV
 * that is on. They get up when they have something else to do, when they are hurt, or when a player
 * wants the seat. The {@code villagers_use_furniture} setting turns it off.
 */
public final class VillagerSeating {
    public static final int SEARCH_RANGE = 16;
    /** For seats in chunks saved before 1.6.0, which villagers' points of interest don't know about yet. */
    private static final int SCAN_RANGE = 8;
    private static final int SCAN_EVERY = 2400;
    private static final int GIVE_UP_TICKS = 600;
    private static final int MIN_SIT = 600;
    private static final int EXTRA_SIT = 1200;
    /** Checked once a second while a villager has time: on average it sits down within 12 seconds. */
    private static final int CHANCE = 12;

    private static final Map<Villager, Plan> PLANS = new WeakHashMap<>();
    private static final Map<Villager, Long> LAST_SCAN = new WeakHashMap<>();
    private static final Map<GlobalPos, Reservation> RESERVED = new HashMap<>();

    private record Reservation(UUID villager, long until) {
    }

    /** Where a villager is going to sit, where it stands to get there, and when it gives up or gets up. */
    private static final class Plan {
        final BlockPos seat;
        final BlockPos stand;
        final long giveUpAt;
        boolean sitting;
        long standUpAt;

        Plan(BlockPos seat, BlockPos stand, long giveUpAt) {
            this.seat = seat;
            this.stand = stand;
            this.giveUpAt = giveUpAt;
        }
    }

    private VillagerSeating() {
    }

    /** Every state of the seats villagers use, for their point of interest type. */
    public static ImmutableSet<BlockState> seatStates() {
        ImmutableSet.Builder<BlockState> states = ImmutableSet.builder();
        for (var holder : ModBlocks.BLOCKS.getEntries()) {
            if (holder.get() instanceof SeatBlock seat && seat.villagersSit()) {
                states.addAll(seat.getStateDefinition().getPossibleStates());
            }
        }
        return states.build();
    }

    /** Game bus listener. */
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (event.getEntity() instanceof Villager villager && villager.level() instanceof ServerLevel level) {
            tick(villager, level, FurnitureConfig.villagersUseFurniture());
        }
    }

    public static void tick(Villager villager, ServerLevel level, boolean enabled) {
        long now = level.getGameTime();
        if (villager.getVehicle() instanceof SeatEntity seat) {
            seated(villager, level, seat, now, enabled);
            return;
        }
        Plan plan = PLANS.get(villager);
        if (plan != null) {
            walking(villager, level, plan, now, enabled);
            return;
        }
        if (enabled && (villager.getId() + now) % 20 == 0 && hasTime(villager) && villager.getRandom().nextInt(CHANCE) == 0) {
            start(villager, level);
        }
    }

    /** Whether the villager is free to sit down: grown up, in its idle or meeting hours, not busy or hurt. */
    static boolean hasTime(Villager villager) {
        return !villager.isBaby() && canStay(villager) && !villager.isTrading() && !villager.isPassenger() && villager.onGround();
    }

    /** Whether a sitting villager may stay seated. */
    private static boolean canStay(Villager villager) {
        Optional<Activity> activity = villager.getBrain().getActiveNonCoreActivity();
        return activity.isPresent() && (activity.get() == Activity.IDLE || activity.get() == Activity.MEET)
                && villager.hurtTime == 0 && !villager.isSleeping();
    }

    /** Picks a seat and starts walking there. Returns whether it found one. */
    public static boolean start(Villager villager, ServerLevel level) {
        long now = level.getGameTime();
        RESERVED.values().removeIf(reservation -> reservation.until() < now);
        BlockPos seat = choose(villager, level, now);
        BlockPos stand = seat == null ? null : standingSpot(level, seat);
        if (stand == null) {
            return false;
        }
        Plan plan = new Plan(seat, stand, now + GIVE_UP_TICKS);
        PLANS.put(villager, plan);
        RESERVED.put(GlobalPos.of(level.dimension(), seat), new Reservation(villager.getUUID(), now + GIVE_UP_TICKS + 40));
        villager.getBrain().eraseMemory(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
        villager.getBrain().setMemory(MemoryModuleType.WALK_TARGET, new WalkTarget(stand, 0.5F, 0));
        return true;
    }

    private static void walking(Villager villager, ServerLevel level, Plan plan, long now, boolean enabled) {
        Brain<Villager> brain = villager.getBrain();
        BlockState state = level.getBlockState(plan.seat);
        boolean stuck = brain.getMemory(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE).map(since -> now - since > 100).orElse(false);
        if (!enabled || now > plan.giveUpAt || stuck || !canStay(villager) || !(state.getBlock() instanceof SeatBlock seat)
                || SeatEntity.occupant(level, plan.seat) != null) {
            end(villager, level, plan);
            return;
        }
        Vec3 center = Vec3.atBottomCenterOf(plan.seat);
        double dx = villager.getX() - center.x;
        double dz = villager.getZ() - center.z;
        if (dx * dx + dz * dz < 1.6 * 1.6 && Math.abs(villager.getY() - plan.seat.getY()) < 1.2) {
            brain.eraseMemory(MemoryModuleType.WALK_TARGET);
            brain.eraseMemory(MemoryModuleType.PATH);
            if (SeatEntity.sit(level, plan.seat, seat.seatHeight(), villager)) {
                plan.sitting = true;
                plan.standUpAt = now + MIN_SIT + villager.getRandom().nextInt(EXTRA_SIT);
                for (ServerPlayer player : level.getEntitiesOfClass(ServerPlayer.class, new AABB(plan.seat).inflate(16))) {
                    FurnitureActionTrigger.award(player, FurnitureActionTrigger.VILLAGER_SAT);
                }
            } else {
                end(villager, level, plan);
            }
            return;
        }
        // Other behaviours sometimes send the villager somewhere else; point it back at the seat.
        if (now % 20 == 0 && brain.getMemory(MemoryModuleType.WALK_TARGET)
                .map(target -> !target.getTarget().currentBlockPosition().equals(plan.stand)).orElse(true)) {
            brain.setMemory(MemoryModuleType.WALK_TARGET, new WalkTarget(plan.stand, 0.5F, 0));
        }
    }

    private static void seated(Villager villager, ServerLevel level, SeatEntity seat, long now, boolean enabled) {
        Brain<Villager> brain = villager.getBrain();
        brain.eraseMemory(MemoryModuleType.WALK_TARGET);
        brain.eraseMemory(MemoryModuleType.PATH);
        brain.eraseMemory(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
        villager.getNavigation().stop();
        Plan plan = PLANS.get(villager);
        if (plan == null || !plan.sitting) {
            // Loaded while sitting, or seated some other way: sit for a while from now.
            plan = new Plan(seat.blockPosition(), seat.blockPosition(), now);
            plan.sitting = true;
            plan.standUpAt = now + MIN_SIT + villager.getRandom().nextInt(EXTRA_SIT);
            PLANS.put(villager, plan);
        }
        if (!enabled || now >= plan.standUpAt || !canStay(villager)) {
            villager.stopRiding();
            end(villager, level, plan);
        }
    }

    private static void end(Villager villager, ServerLevel level, Plan plan) {
        PLANS.remove(villager);
        RESERVED.remove(GlobalPos.of(level.dimension(), plan.seat));
        if (!plan.sitting) {
            villager.getBrain().getMemory(MemoryModuleType.WALK_TARGET)
                    .filter(target -> target.getTarget().currentBlockPosition().equals(plan.stand))
                    .ifPresent(target -> villager.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET));
        }
    }

    /** The best free seat nearby, or null. */
    @Nullable
    static BlockPos choose(Villager villager, ServerLevel level, long now) {
        BlockPos origin = villager.blockPosition();
        PoiManager poi = level.getPoiManager();
        List<BlockPos> seats = poi.getInRange(type -> type.is(FurnitureMaker.SEAT_POI.getKey()), origin, SEARCH_RANGE,
                PoiManager.Occupancy.ANY).map(PoiRecord::getPos).toList();
        if (seats.isEmpty()) {
            seats = scan(villager, level, now);
        }
        boolean meeting = villager.getBrain().getActiveNonCoreActivity().filter(activity -> activity == Activity.MEET).isPresent();
        long time = level.getDayTime() % 24000L;
        boolean evening = time >= 11000L && time < 12000L;
        BlockPos best = null;
        double bestScore = Double.MAX_VALUE;
        for (BlockPos seat : seats) {
            if (!free(level, seat, villager, now) || standingSpot(level, seat) == null) {
                continue;
            }
            double score = Math.sqrt(seat.distSqr(origin)) + villager.getRandom().nextDouble() * 4;
            if (meeting && nextToTable(level, seat)) {
                score -= 12;
            }
            if (evening && facesLitTv(level, seat)) {
                score -= 16;
            }
            if (score < bestScore) {
                bestScore = score;
                best = seat;
            }
        }
        return best;
    }

    /** Seats placed before 1.6.0 aren't points of interest yet: look for them now and then, and add them. */
    private static List<BlockPos> scan(Villager villager, ServerLevel level, long now) {
        Long last = LAST_SCAN.get(villager);
        if (last != null && now - last < SCAN_EVERY) {
            return List.of();
        }
        LAST_SCAN.put(villager, now);
        List<BlockPos> found = new java.util.ArrayList<>();
        BlockPos origin = villager.blockPosition();
        PoiManager poi = level.getPoiManager();
        for (BlockPos pos : BlockPos.betweenClosed(origin.offset(-SCAN_RANGE, -3, -SCAN_RANGE), origin.offset(SCAN_RANGE, 3, SCAN_RANGE))) {
            if (level.getBlockState(pos).getBlock() instanceof SeatBlock seat && seat.villagersSit()) {
                BlockPos seatPos = pos.immutable();
                if (!poi.existsAtPosition(FurnitureMaker.SEAT_POI.getKey(), seatPos)) {
                    poi.add(seatPos, FurnitureMaker.SEAT_POI);
                }
                found.add(seatPos);
            }
        }
        return found;
    }

    /** Nobody sits there and no other villager is on its way. */
    static boolean free(ServerLevel level, BlockPos seat, Villager villager, long now) {
        if (!(level.getBlockState(seat).getBlock() instanceof SeatBlock block) || !block.villagersSit()
                || SeatEntity.occupant(level, seat) != null) {
            return false;
        }
        Reservation reservation = RESERVED.get(GlobalPos.of(level.dimension(), seat));
        return reservation == null || reservation.until() < now || reservation.villager().equals(villager.getUUID());
    }

    /** A free spot next to the seat to walk to: in front if possible, then the sides, then behind. */
    @Nullable
    static BlockPos standingSpot(ServerLevel level, BlockPos seat) {
        BlockState state = level.getBlockState(seat);
        Direction front = state.hasProperty(FurnitureBlock.FACING) ? state.getValue(FurnitureBlock.FACING) : Direction.NORTH;
        for (Direction side : new Direction[] {front, front.getClockWise(), front.getCounterClockWise(), front.getOpposite()}) {
            BlockPos spot = seat.relative(side);
            if (level.getBlockState(spot).getCollisionShape(level, spot).isEmpty()
                    && level.getBlockState(spot.above()).getCollisionShape(level, spot.above()).isEmpty()
                    && !level.getBlockState(spot.below()).getCollisionShape(level, spot.below()).isEmpty()) {
                return spot;
            }
        }
        return null;
    }

    /** Whether a table stands next to the seat. */
    public static boolean nextToTable(ServerLevel level, BlockPos seat) {
        for (Direction side : Direction.Plane.HORIZONTAL) {
            if (level.getBlockState(seat.relative(side)).getBlock() instanceof ConnectingTableBlock) {
                return true;
            }
        }
        return false;
    }

    /** Whether a TV that is on stands up to 8 blocks in front of the seat, facing it. */
    public static boolean facesLitTv(ServerLevel level, BlockPos seat) {
        BlockState state = level.getBlockState(seat);
        if (!state.hasProperty(FurnitureBlock.FACING)) {
            return false;
        }
        Direction front = state.getValue(FurnitureBlock.FACING);
        for (int ahead = 1; ahead <= 8; ahead++) {
            for (int side = -1; side <= 1; side++) {
                for (int up = 0; up <= 1; up++) {
                    BlockState tv = level.getBlockState(seat.relative(front, ahead).relative(front.getClockWise(), side).above(up));
                    if (tv.getBlock() instanceof TvBlock && tv.getValue(SwitchableFurnitureBlock.LIT)
                            && tv.getValue(FurnitureBlock.FACING) == front.getOpposite()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
