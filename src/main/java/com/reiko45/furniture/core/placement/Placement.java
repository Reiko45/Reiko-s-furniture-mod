package com.reiko45.furniture.core.placement;

import com.reiko45.furniture.ReikosFurniture;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Rotation;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.jetbrains.annotations.Nullable;

/**
 * Turning furniture before placing it. Each player has a turn (0 to 3 quarter turns clockwise) that the
 * "Turn Furniture" key changes; it is sent to the server, so the piece is placed the way the preview
 * shows it. It isn't saved: it starts straight again after joining or respawning.
 */
public final class Placement {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, ReikosFurniture.MODID);

    /** Quarter turns clockwise, 0 to 3. Not saved. */
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> TURN = ATTACHMENT_TYPES.register("placement_turn",
            () -> AttachmentType.builder(() -> 0).build());

    private Placement() {
    }

    /** The player's turn (0 for no player, as when a machine places a block). */
    public static int turn(@Nullable Player player) {
        return player == null ? 0 : player.getData(TURN) & 3;
    }

    /** Sets the player's turn (server side from the client's message, or on the client itself). */
    public static void setTurn(Player player, int turns) {
        player.setData(TURN, turns & 3);
    }

    public static Rotation rotation(int turns) {
        return Rotation.values()[turns & 3];
    }
}
