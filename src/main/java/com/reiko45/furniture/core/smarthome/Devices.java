package com.reiko45.furniture.core.smarthome;

import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import com.reiko45.furniture.core.block.WindowCoveringBlock;
import com.reiko45.furniture.core.lighting.LightSwitchBlock;
import com.reiko45.furniture.core.lighting.LightSwitchBlockEntity;
import com.reiko45.furniture.core.lighting.Lighting;
import com.reiko45.furniture.livingroom.CurtainBlock;
import com.reiko45.furniture.livingroom.TvBlock;
import com.reiko45.furniture.theater.ProjectorBlock;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * The furniture a control panel, lamp timer or motion sensor can work: lights, screens (the TV and the
 * projector), window coverings (curtains, blinds and shutters) and light switches (which stand for
 * their own lamps). Devices in chunks that aren't loaded are skipped, never loaded.
 */
public final class Devices {
    public enum Kind { LIGHT, SCREEN, COVERING, SWITCH }

    /** What a control panel does: whole categories, or a scene. */
    public enum Action {
        LIGHTS_ON, LIGHTS_OFF, SCREENS_ON, SCREENS_OFF, OPEN, CLOSE, MOVIE_NIGHT, GOOD_MORNING, GOOD_NIGHT, ALL_OFF;

        public boolean isScene() {
            return ordinal() >= MOVIE_NIGHT.ordinal();
        }

        /** What the action does to a device of a kind: on/open, off/closed, or nothing (null). */
        @Nullable
        Boolean target(Kind kind) {
            boolean light = kind == Kind.LIGHT || kind == Kind.SWITCH;
            return switch (this) {
                case LIGHTS_ON -> light ? Boolean.TRUE : null;
                case LIGHTS_OFF -> light ? Boolean.FALSE : null;
                case SCREENS_ON -> kind == Kind.SCREEN ? Boolean.TRUE : null;
                case SCREENS_OFF -> kind == Kind.SCREEN ? Boolean.FALSE : null;
                case OPEN -> kind == Kind.COVERING ? Boolean.TRUE : null;
                case CLOSE -> kind == Kind.COVERING ? Boolean.FALSE : null;
                case MOVIE_NIGHT -> kind == Kind.SCREEN ? Boolean.TRUE : Boolean.FALSE;
                case GOOD_MORNING -> kind == Kind.SCREEN ? null : kind == Kind.COVERING ? Boolean.TRUE : Boolean.FALSE;
                case GOOD_NIGHT -> Boolean.FALSE;
                case ALL_OFF -> kind == Kind.COVERING ? null : Boolean.FALSE;
            };
        }
    }

    private Devices() {
    }

    @Nullable
    public static Kind kind(BlockState state) {
        Block block = state.getBlock();
        if (block instanceof LightSwitchBlock) {
            return Kind.SWITCH;
        }
        if (block instanceof TvBlock || block instanceof ProjectorBlock) {
            return Kind.SCREEN;
        }
        if (block instanceof CurtainBlock || block instanceof WindowCoveringBlock) {
            return Kind.COVERING;
        }
        return Lighting.isLamp(state) ? Kind.LIGHT : null;
    }

    public static boolean isDevice(BlockState state) {
        return kind(state) != null;
    }

    /** Lamps and coverings: what a lamp timer can work. */
    public static boolean isTimed(BlockState state) {
        Kind kind = kind(state);
        return kind == Kind.LIGHT || kind == Kind.SWITCH || kind == Kind.COVERING;
    }

    /** Lamps and light switches: what a motion sensor can work. */
    public static boolean isLight(BlockState state) {
        Kind kind = kind(state);
        return kind == Kind.LIGHT || kind == Kind.SWITCH;
    }

    /**
     * Switches a device on (lights, screens) or opens it (coverings), or the other way. Returns false if
     * its chunk isn't loaded (so the caller can try again later); a device that is gone counts as done.
     */
    public static boolean set(Level level, BlockPos pos, boolean on) {
        if (!level.isLoaded(pos)) {
            return false;
        }
        BlockState state = level.getBlockState(pos);
        Kind kind = kind(state);
        if (kind == null) {
            return true;
        }
        switch (kind) {
            case LIGHT, SCREEN -> {
                if (state.getBlock() instanceof SwitchableFurnitureBlock switchable) {
                    switchable.switchTo(level, pos, state, on);
                } else {
                    Lighting.setLit(level, pos, on);
                }
            }
            case COVERING -> {
                if (state.getBlock() instanceof CurtainBlock curtain) {
                    curtain.setOpen(level, pos, state, on);
                } else if (state.getBlock() instanceof WindowCoveringBlock covering) {
                    covering.setOpen(level, pos, state, on);
                }
            }
            case SWITCH -> {
                if (level.getBlockEntity(pos) instanceof LightSwitchBlockEntity lightSwitch) {
                    if (lightSwitch.autoLink()) {
                        lightSwitch.linkNearby(level);
                    }
                    for (BlockPos lamp : lightSwitch.lamps()) {
                        if (level.isLoaded(lamp)) {
                            Lighting.setLit(level, lamp, on);
                        }
                    }
                    level.setBlock(pos, state.setValue(LightSwitchBlock.ON, on), Block.UPDATE_ALL);
                }
            }
        }
        return true;
    }

    /** Applies a control panel action to the devices. Returns how many devices it worked. */
    public static int apply(Level level, List<BlockPos> devices, Action action) {
        int worked = 0;
        for (BlockPos pos : devices) {
            if (!level.isLoaded(pos)) {
                continue;
            }
            Kind kind = kind(level.getBlockState(pos));
            Boolean target = kind == null ? null : action.target(kind);
            if (target != null && set(level, pos, target)) {
                worked++;
            }
        }
        return worked;
    }
}
