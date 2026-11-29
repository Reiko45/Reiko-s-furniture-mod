package com.reiko45.furniture.core.network;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.catalog.CatalogCrafting;
import com.reiko45.furniture.core.catalog.CatalogShopping;
import com.reiko45.furniture.core.mail.MailboxMenu;
import com.reiko45.furniture.core.placement.Placement;
import com.reiko45.furniture.core.smarthome.ControlPanelBlock;
import com.reiko45.furniture.core.smarthome.Devices;
import com.reiko45.furniture.core.smarthome.LampTimerBlock;
import com.reiko45.furniture.core.text.TextSigns;
import com.reiko45.furniture.studio.EaselBlock;
import com.reiko45.furniture.studio.Painting;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

/** The mod's network messages. Handlers run on the main thread. */
public final class ModNetwork {
    private ModNetwork() {
    }

    /** Client to server: send the parcel in the open mailbox screen to the named player. */
    public record SendMail(String recipient) implements CustomPacketPayload {
        public static final Type<SendMail> TYPE = new Type<>(ReikosFurniture.id("send_mail"));
        public static final StreamCodec<RegistryFriendlyByteBuf, SendMail> STREAM_CODEC =
                ByteBufCodecs.stringUtf8(64).<RegistryFriendlyByteBuf>cast().map(SendMail::new, SendMail::recipient);

        @Override
        public Type<SendMail> type() {
            return TYPE;
        }

        static void handle(SendMail message, IPayloadContext context) {
            if (context.player() instanceof ServerPlayer player && player.containerMenu instanceof MailboxMenu menu) {
                menu.send(player, message.recipient());
            }
        }
    }

    /** Client to server: craft a piece from the catalog (once, or as many as possible). */
    public record CatalogCraft(ResourceLocation recipe, boolean all) implements CustomPacketPayload {
        public static final Type<CatalogCraft> TYPE = new Type<>(ReikosFurniture.id("catalog_craft"));
        public static final StreamCodec<RegistryFriendlyByteBuf, CatalogCraft> STREAM_CODEC = StreamCodec.composite(
                ResourceLocation.STREAM_CODEC, CatalogCraft::recipe, ByteBufCodecs.BOOL, CatalogCraft::all, CatalogCraft::new);

        @Override
        public Type<CatalogCraft> type() {
            return TYPE;
        }

        static void handle(CatalogCraft message, IPayloadContext context) {
            if (context.player() instanceof ServerPlayer player) {
                CatalogCrafting.craft(player, message.recipe(), message.all());
            }
        }
    }

    /** Client to server: the pixels painted on the canvas on an easel, and a title to sign it with (or ""). */
    public record PaintCanvas(BlockPos easel, String pixels, String title) implements CustomPacketPayload {
        public static final Type<PaintCanvas> TYPE = new Type<>(ReikosFurniture.id("paint_canvas"));
        public static final StreamCodec<RegistryFriendlyByteBuf, PaintCanvas> STREAM_CODEC = StreamCodec.composite(
                BlockPos.STREAM_CODEC, PaintCanvas::easel,
                ByteBufCodecs.stringUtf8(Painting.SIZE * Painting.SIZE), PaintCanvas::pixels,
                ByteBufCodecs.stringUtf8(Painting.MAX_TITLE * 4), PaintCanvas::title,
                PaintCanvas::new);

        @Override
        public Type<PaintCanvas> type() {
            return TYPE;
        }

        static void handle(PaintCanvas message, IPayloadContext context) {
            EaselBlock.paint(context.player(), message.easel(), message.pixels(), message.title());
        }
    }

    /** Client to server: how far the player has turned the furniture they are about to place (quarter turns). */
    public record SetPlacementTurn(int turns) implements CustomPacketPayload {
        public static final Type<SetPlacementTurn> TYPE = new Type<>(ReikosFurniture.id("placement_turn"));
        public static final StreamCodec<RegistryFriendlyByteBuf, SetPlacementTurn> STREAM_CODEC =
                ByteBufCodecs.BYTE.<RegistryFriendlyByteBuf>cast().map(b -> new SetPlacementTurn(b), m -> (byte) m.turns());

        @Override
        public Type<SetPlacementTurn> type() {
            return TYPE;
        }

        static void handle(SetPlacementTurn message, IPayloadContext context) {
            if (context.player() instanceof ServerPlayer player) {
                Placement.setTurn(player, message.turns());
            }
        }
    }

    /** Client to server: change the favorites or the shopping list of the catalog in hand. */
    public record CatalogListEdit(CatalogShopping.Action action, ResourceLocation item, int amount) implements CustomPacketPayload {
        public static final Type<CatalogListEdit> TYPE = new Type<>(ReikosFurniture.id("catalog_list_edit"));
        public static final StreamCodec<RegistryFriendlyByteBuf, CatalogListEdit> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.idMapper(i -> CatalogShopping.Action.values()[Math.floorMod(i, CatalogShopping.Action.values().length)],
                        CatalogShopping.Action::ordinal), CatalogListEdit::action,
                ResourceLocation.STREAM_CODEC, CatalogListEdit::item,
                ByteBufCodecs.VAR_INT, CatalogListEdit::amount,
                CatalogListEdit::new);

        @Override
        public Type<CatalogListEdit> type() {
            return TYPE;
        }

        static void handle(CatalogListEdit message, IPayloadContext context) {
            if (context.player() instanceof ServerPlayer player) {
                CatalogShopping.edit(player, message.action(), message.item(), message.amount());
            }
        }
    }

    /** Client to server: a button on a control panel's screen. */
    public record SmartHomeAction(BlockPos panel, Devices.Action action) implements CustomPacketPayload {
        public static final Type<SmartHomeAction> TYPE = new Type<>(ReikosFurniture.id("smart_home_action"));
        public static final StreamCodec<RegistryFriendlyByteBuf, SmartHomeAction> STREAM_CODEC = StreamCodec.composite(
                BlockPos.STREAM_CODEC, SmartHomeAction::panel,
                ByteBufCodecs.idMapper(i -> Devices.Action.values()[Math.floorMod(i, Devices.Action.values().length)],
                        Devices.Action::ordinal), SmartHomeAction::action,
                SmartHomeAction::new);

        @Override
        public Type<SmartHomeAction> type() {
            return TYPE;
        }

        static void handle(SmartHomeAction message, IPayloadContext context) {
            if (context.player() instanceof ServerPlayer player) {
                ControlPanelBlock.press(player, message.panel(), message.action());
            }
        }
    }

    /** Client to server: new hours for a lamp timer. */
    public record SetTimer(BlockPos timer, int on, int off) implements CustomPacketPayload {
        public static final Type<SetTimer> TYPE = new Type<>(ReikosFurniture.id("set_timer"));
        public static final StreamCodec<RegistryFriendlyByteBuf, SetTimer> STREAM_CODEC = StreamCodec.composite(
                BlockPos.STREAM_CODEC, SetTimer::timer, ByteBufCodecs.VAR_INT, SetTimer::on, ByteBufCodecs.VAR_INT, SetTimer::off,
                SetTimer::new);

        @Override
        public Type<SetTimer> type() {
            return TYPE;
        }

        static void handle(SetTimer message, IPayloadContext context) {
            if (context.player() instanceof ServerPlayer player) {
                LampTimerBlock.setHours(player, message.timer(), message.on(), message.off());
            }
        }
    }

    /** Client to server: the text written on a neon sign, doormat, house number plate or shop sign. */
    public record EditText(BlockPos pos, List<String> lines) implements CustomPacketPayload {
        public static final Type<EditText> TYPE = new Type<>(ReikosFurniture.id("edit_text"));
        public static final StreamCodec<RegistryFriendlyByteBuf, EditText> STREAM_CODEC = StreamCodec.composite(
                BlockPos.STREAM_CODEC, EditText::pos,
                ByteBufCodecs.stringUtf8(256).apply(ByteBufCodecs.list(4)), EditText::lines,
                EditText::new);

        @Override
        public Type<EditText> type() {
            return TYPE;
        }

        static void handle(EditText message, IPayloadContext context) {
            if (context.player() instanceof ServerPlayer player) {
                TextSigns.edit(player, message.pos(), message.lines());
            }
        }
    }

    /** Mod bus listener. */
    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(SendMail.TYPE, SendMail.STREAM_CODEC, SendMail::handle);
        registrar.playToServer(CatalogCraft.TYPE, CatalogCraft.STREAM_CODEC, CatalogCraft::handle);
        registrar.playToServer(PaintCanvas.TYPE, PaintCanvas.STREAM_CODEC, PaintCanvas::handle);
        registrar.playToServer(SetPlacementTurn.TYPE, SetPlacementTurn.STREAM_CODEC, SetPlacementTurn::handle);
        registrar.playToServer(CatalogListEdit.TYPE, CatalogListEdit.STREAM_CODEC, CatalogListEdit::handle);
        registrar.playToServer(SmartHomeAction.TYPE, SmartHomeAction.STREAM_CODEC, SmartHomeAction::handle);
        registrar.playToServer(SetTimer.TYPE, SetTimer.STREAM_CODEC, SetTimer::handle);
        registrar.playToServer(EditText.TYPE, EditText.STREAM_CODEC, EditText::handle);
    }
}
