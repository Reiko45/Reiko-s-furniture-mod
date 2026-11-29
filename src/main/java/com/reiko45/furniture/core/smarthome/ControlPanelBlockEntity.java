package com.reiko45.furniture.core.smarthome;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

/** The devices a control panel works. */
public class ControlPanelBlockEntity extends LinkedDevicesBlockEntity {
    public ControlPanelBlockEntity(BlockPos pos, BlockState state) {
        super(SmartHome.CONTROL_PANEL_BLOCK_ENTITY.get(), pos, state);
    }
}
