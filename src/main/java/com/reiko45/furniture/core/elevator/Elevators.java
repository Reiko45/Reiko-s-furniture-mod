package com.reiko45.furniture.core.elevator;

import com.reiko45.furniture.core.ColorSet;
import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.registry.ModSounds;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import org.jetbrains.annotations.Nullable;

/**
 * Elevators in sixteen colors. The server notices a player's jump (it sees them leave the ground going
 * up) and their sneaking (the client tells it when sneaking starts), so no packets of our own are needed.
 */
public final class Elevators {
    /** How far the next elevator may be. */
    public static final int RANGE = 32;
    /** Ticks before the same player can ride again (a jump and a landing can follow quickly). */
    public static final int COOLDOWN = 10;

    public static final ColorSet<ElevatorBlock> ELEVATOR = FurnitureRegistry.colorSet("elevator", Room.DECOR,
            color -> new ElevatorBlock(BlockBehaviour.Properties.of().mapColor(color.getMapColor()).strength(0.8F)
                    .sound(SoundType.WOOL)), false);

    private static final Map<ServerPlayer, Long> LAST_RIDE = new WeakHashMap<>();
    private static final Map<ServerPlayer, Boolean> WAS_SNEAKING = new WeakHashMap<>();

    private Elevators() {
    }

    public static void init() {
    }

    /** Game bus: jumping on an elevator goes up. */
    public static void onJump(LivingEvent.LivingJumpEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            ride(player, true);
        }
    }

    /** Game bus: starting to sneak on an elevator goes down. */
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            boolean sneaking = player.isShiftKeyDown();
            boolean was = Boolean.TRUE.equals(WAS_SNEAKING.put(player, sneaking));
            if (sneaking && !was && player.onGround()) {
                ride(player, false);
            }
        }
    }

    /** Takes the player to the next elevator up or down, if they stand on one and there is one to go to. */
    public static boolean ride(ServerPlayer player, boolean up) {
        if (player.isSpectator() || player.isPassenger()) {
            return false;
        }
        ServerLevel level = player.serverLevel();
        BlockPos from = standingOn(player);
        if (from == null) {
            return false;
        }
        long now = level.getGameTime();
        Long last = LAST_RIDE.get(player);
        if (last != null && now - last < COOLDOWN) {
            return false;
        }
        BlockPos to = destination(level, from, up);
        if (to == null) {
            return false;
        }
        LAST_RIDE.put(player, now);
        player.teleportTo(player.getX(), to.getY() + 1, player.getZ());
        player.resetFallDistance();
        level.playSound(null, from, ModSounds.ELEVATOR.get(), SoundSource.BLOCKS, 0.6F, up ? 1.1F : 0.9F);
        level.playSound(null, to, ModSounds.ELEVATOR.get(), SoundSource.BLOCKS, 0.6F, up ? 1.1F : 0.9F);
        FurnitureActionTrigger.award(player, FurnitureActionTrigger.GOING_UP);
        return true;
    }

    /**
     * The elevator the player stands on, or null. Worked out from the position rather than the block vanilla
     * remembers the player standing on, which stays the old one after a teleport until the player moves.
     */
    @Nullable
    private static BlockPos standingOn(ServerPlayer player) {
        Level level = player.level();
        BlockPos below = BlockPos.containing(player.getX(), player.getY() - 0.2, player.getZ());
        if (level.getBlockState(below).getBlock() instanceof ElevatorBlock) {
            return below;
        }
        BlockPos support = player.getOnPos().atY(below.getY()); // standing on the edge of it
        return level.getBlockState(support).getBlock() instanceof ElevatorBlock ? support : null;
    }

    /** The nearest elevator above or below {@code from} with room for a player on top, or null. */
    @Nullable
    public static BlockPos destination(Level level, BlockPos from, boolean up) {
        for (int i = 1; i <= RANGE; i++) {
            BlockPos pos = up ? from.above(i) : from.below(i);
            if (level.isOutsideBuildHeight(pos)) {
                return null;
            }
            if (level.getBlockState(pos).getBlock() instanceof ElevatorBlock && roomOnTop(level, pos)) {
                return pos;
            }
        }
        return null;
    }

    private static boolean roomOnTop(Level level, BlockPos elevator) {
        for (int i = 1; i <= 2; i++) {
            BlockPos pos = elevator.above(i);
            if (!level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
