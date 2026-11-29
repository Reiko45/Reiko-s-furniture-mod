package com.reiko45.furniture.core.smarthome;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

/**
 * A motion sensor: while a player or villager is within its range it switches its lamps on and gives
 * a redstone signal; {@link #STAY_ON} ticks after they leave, everything goes off again.
 */
public class MotionSensorBlockEntity extends LinkedDevicesBlockEntity {
    public static final int CHECK_TICKS = 10;
    public static final int STAY_ON = 200;

    private long lastSeen;

    public MotionSensorBlockEntity(BlockPos pos, BlockState state) {
        super(SmartHome.MOTION_SENSOR_BLOCK_ENTITY.get(), pos, state);
    }

    /** Whether someone that sets the sensor off is within range. */
    public static boolean detects(Level level, BlockPos pos, int range) {
        return !level.getEntitiesOfClass(LivingEntity.class, new AABB(pos).inflate(range),
                entity -> entity.isAlive() && (entity instanceof Player player && !player.isSpectator() || entity instanceof Villager)).isEmpty();
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, MotionSensorBlockEntity sensor) {
        if (level.getGameTime() % CHECK_TICKS == 0) {
            sensor.update(level, pos, state, level.getGameTime());
        }
    }

    /** Looks for someone and switches everything on, or off once nobody was seen for a while. */
    public void update(Level level, BlockPos pos, BlockState state, long now) {
        MotionSensorBlockEntity sensor = this;
        boolean powered = state.getValue(MotionSensorBlock.POWERED);
        if (detects(level, pos, state.getValue(MotionSensorBlock.RANGE))) {
            sensor.lastSeen = now;
            if (!powered) {
                MotionSensorBlock.setPowered(level, pos, state, true);
                sensor.devices().forEach(device -> Devices.set(level, device, true));
            }
        } else if (powered && now - sensor.lastSeen >= STAY_ON) {
            MotionSensorBlock.setPowered(level, pos, state, false);
            sensor.devices().forEach(device -> Devices.set(level, device, false));
        }
    }
}
