package com.reiko45.furniture.core.smarthome;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * A lamp timer: between its "on" and "off" hours (18:00 to 06:00 unless changed) it switches its lamps
 * on and closes its curtains and blinds; at the "off" hour it switches the lamps off and opens them. It
 * only acts when the hour comes round, so the lamps can still be switched by hand in between.
 */
public class LampTimerBlockEntity extends LinkedDevicesBlockEntity {
    public static final int DEFAULT_ON = 18;
    public static final int DEFAULT_OFF = 6;

    private int onHour = DEFAULT_ON;
    private int offHour = DEFAULT_OFF;
    /** Whether the timer was last "on"; null until it first acts (then it applies the current hour). */
    @Nullable
    private Boolean active;
    /** Devices that were not loaded when the timer acted, with what they should be (on or open). */
    private final Map<BlockPos, Boolean> pending = new LinkedHashMap<>();

    public LampTimerBlockEntity(BlockPos pos, BlockState state) {
        super(SmartHome.LAMP_TIMER_BLOCK_ENTITY.get(), pos, state);
    }

    public int onHour() {
        return onHour;
    }

    public int offHour() {
        return offHour;
    }

    /** Sets new hours (0-23); the timer then applies the current hour straight away. */
    public void setHours(int on, int off) {
        onHour = Mth.clamp(on, 0, 23);
        offHour = Mth.clamp(off, 0, 23);
        active = null;
        setChanged();
        if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    /** "18:00" */
    public static String time(int hour) {
        return String.format(java.util.Locale.ROOT, "%02d:00", hour);
    }

    /** The hour of the day (0-23) at a day time; day time 0 is 06:00. */
    public static int hour(long dayTime) {
        return (int) ((dayTime % 24000L / 1000L + 6) % 24);
    }

    /** Whether an hour is in the on window, which may wrap past midnight. Equal hours mean never. */
    public static boolean inWindow(int hour, int on, int off) {
        if (on == off) {
            return false;
        }
        return on < off ? hour >= on && hour < off : hour >= on || hour < off;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, LampTimerBlockEntity timer) {
        if (level.getGameTime() % 20 == 0) {
            timer.update(level, pos, state, hour(level.getDayTime()));
        }
    }

    /** Acts if the hour crossed into or out of the on window, and retries devices that weren't loaded. */
    public void update(Level level, BlockPos pos, BlockState state, int hour) {
        LampTimerBlockEntity timer = this;
        boolean in = inWindow(hour, timer.onHour, timer.offHour);
        if (timer.active == null || timer.active != in) {
            timer.active = in;
            timer.setChanged();
            timer.pending.clear();
            for (BlockPos device : timer.devices()) {
                Devices.Kind kind = level.isLoaded(device) ? Devices.kind(level.getBlockState(device)) : null;
                // Lights go on in the window; curtains and blinds close in it.
                boolean value = kind == Devices.Kind.COVERING ? !in : in;
                if (!level.isLoaded(device)) {
                    timer.pending.put(device, in);
                } else if (kind != null) {
                    Devices.set(level, device, value);
                }
            }
            if (state.getValue(LampTimerBlock.ACTIVE) != in) {
                level.setBlock(pos, state.setValue(LampTimerBlock.ACTIVE, in), Block.UPDATE_ALL);
            }
        } else if (!timer.pending.isEmpty()) {
            timer.pending.entrySet().removeIf(entry -> {
                if (!level.isLoaded(entry.getKey())) {
                    return false;
                }
                Devices.Kind kind = Devices.kind(level.getBlockState(entry.getKey()));
                if (kind != null) {
                    Devices.set(level, entry.getKey(), kind == Devices.Kind.COVERING ? !entry.getValue() : entry.getValue());
                }
                return true;
            });
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("OnHour", onHour);
        tag.putInt("OffHour", offHour);
        if (active != null) {
            tag.putBoolean("Active", active);
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        onHour = tag.contains("OnHour") ? Mth.clamp(tag.getInt("OnHour"), 0, 23) : DEFAULT_ON;
        offHour = tag.contains("OffHour") ? Mth.clamp(tag.getInt("OffHour"), 0, 23) : DEFAULT_OFF;
        active = tag.contains("Active") ? tag.getBoolean("Active") : null;
    }
}
