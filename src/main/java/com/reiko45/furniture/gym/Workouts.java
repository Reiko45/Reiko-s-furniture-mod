package com.reiko45.furniture.gym;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.entity.SeatEntity;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.jetbrains.annotations.Nullable;

/**
 * Working out. Ten seconds on the treadmill, the exercise bike or the weight bench, or ten punches on a
 * punching bag, give a buff for a minute; then the player needs a minute's rest before the next workout.
 */
public final class Workouts {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, ReikosFurniture.MODID);

    public static final int WORKOUT_TICKS = 200;
    public static final int BUFF_TICKS = 1200;
    public static final int REST_TICKS = 1200;
    public static final int PUNCHES = 10;
    /** Punches only count while they come at most this far apart. */
    public static final int PUNCH_GAP_TICKS = 60;

    /** The kinds of workout and the buff each gives. */
    public enum Kind {
        TREADMILL(MobEffects.MOVEMENT_SPEED), BIKE(MobEffects.JUMP), WEIGHTS(MobEffects.DAMAGE_BOOST), PUNCHING_BAG(MobEffects.DIG_SPEED);

        private final Holder<MobEffect> effect;

        Kind(Holder<MobEffect> effect) {
            this.effect = effect;
        }

        public Holder<MobEffect> effect() {
            return effect;
        }
    }

    /** One player's workout so far (not saved: a workout is started again after rejoining). */
    public static final class State {
        @Nullable
        Kind kind;
        int progress;
        long lastPunch;
        long restUntil;
        long lastMessage;
    }

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<State>> STATE = ATTACHMENT_TYPES.register("workout",
            () -> AttachmentType.builder(State::new).build());

    private Workouts() {
    }

    /** Whether the player is still resting from the last workout. */
    public static boolean resting(ServerPlayer player) {
        return player.level().getGameTime() < player.getData(STATE).restUntil;
    }

    /**
     * Counts {@code amount} towards a workout of {@code kind} ({@code goal} in total); switching kinds starts
     * again. Returns true when this finished the workout.
     */
    public static boolean exercise(ServerPlayer player, Kind kind, int amount, int goal) {
        State state = player.getData(STATE);
        long now = player.level().getGameTime();
        if (resting(player)) {
            if (now - state.lastMessage > 100) {
                state.lastMessage = now;
                player.displayClientMessage(Component.translatable("message.reikos_furniture.workout_rest"), true);
            }
            return false;
        }
        if (state.kind != kind) {
            state.kind = kind;
            state.progress = 0;
        }
        state.progress += amount;
        if (state.progress >= goal) {
            state.kind = null;
            state.progress = 0;
            state.restUntil = now + BUFF_TICKS + REST_TICKS;
            player.addEffect(new MobEffectInstance(kind.effect(), BUFF_TICKS, 0));
            player.displayClientMessage(Component.translatable("message.reikos_furniture.workout_done",
                    Component.translatable(kind.effect().value().getDescriptionId())), true);
            FurnitureActionTrigger.award(player, FurnitureActionTrigger.WORKOUT);
            return true;
        }
        if (now - state.lastMessage >= 20) {
            state.lastMessage = now;
            player.displayClientMessage(Component.translatable("message.reikos_furniture.workout_progress", state.progress * 100 / goal), true);
        }
        return false;
    }

    /** A punch on a punching bag; punches far apart start the count again. Returns true when it finished the workout. */
    public static boolean punch(ServerPlayer player) {
        State state = player.getData(STATE);
        long now = player.level().getGameTime();
        if (state.kind == Kind.PUNCHING_BAG && now - state.lastPunch > PUNCH_GAP_TICKS) {
            state.progress = 0;
        }
        state.lastPunch = now;
        return exercise(player, Kind.PUNCHING_BAG, 1, PUNCHES);
    }

    /** Game bus: sitting on a bike or bench, or standing on a running treadmill, counts as working out. */
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.isSpectator()) {
            return;
        }
        if (player.getVehicle() instanceof SeatEntity seat) {
            Block block = player.level().getBlockState(seat.blockPosition()).getBlock();
            if (block instanceof ExerciseBikeBlock) {
                exercise(player, Kind.BIKE, 1, WORKOUT_TICKS);
            } else if (block instanceof WeightBenchBlock) {
                exercise(player, Kind.WEIGHTS, 1, WORKOUT_TICKS);
            }
            return;
        }
        BlockState below = player.level().getBlockState(player.getOnPos());
        if (player.onGround() && below.getBlock() instanceof TreadmillBlock && below.getValue(TreadmillBlock.LIT)) {
            exercise(player, Kind.TREADMILL, 1, WORKOUT_TICKS);
        }
    }
}
