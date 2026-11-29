package com.reiko45.furniture.clinic;

import static com.reiko45.furniture.core.ShapeUtil.box;
import static com.reiko45.furniture.core.ShapeUtil.boxes;

import com.reiko45.furniture.core.ColorSet;
import com.reiko45.furniture.core.FurnitureRegistry;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.advancement.FurnitureActionTrigger;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.block.FurnitureStorageBlock;
import com.reiko45.furniture.core.block.SeatBlock;
import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import com.reiko45.furniture.core.block.TallFurnitureBlock;
import com.reiko45.furniture.core.entity.SeatEntity;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.registries.DeferredBlock;

/**
 * Clinic: medical beds that heal whoever sits up in them, privacy screens, a first-aid cabinet, an X-ray
 * lightbox, an IV stand, a wheelchair, an eye chart and a doctor's scale.
 */
public final class ClinicFurniture {
    private static final Room ROOM = Room.CLINIC;
    /** How often a patient's Regeneration is topped up (ticks); it lasts a little longer than this. */
    public static final int CARE_INTERVAL = 40;
    private static final int REGENERATION_TICKS = 60;
    /** Patients who were hurt when they got into bed, so getting well can be told apart from arriving well. */
    private static final Map<Player, Boolean> PATIENTS = new WeakHashMap<>();

    public static final ColorSet<MedicalBedBlock> MEDICAL_BED = FurnitureRegistry.colorSet("medical_bed", ROOM,
            color -> new MedicalBedBlock(BlockBehaviour.Properties.of().mapColor(color.getMapColor()).strength(1.5F).sound(SoundType.METAL)
                    .noOcclusion(), boxes(box(0, 0, 0, 16, 9, 16), box(0, 0, 13, 16, 15, 16))), false);
    /** Two blocks tall: three cloth panels to draw around a bed. */
    public static final ColorSet<TallFurnitureBlock> PRIVACY_SCREEN = FurnitureRegistry.colorSet("privacy_screen", ROOM,
            color -> new TallFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).mapColor(color.getMapColor())
                    .strength(0.8F).noOcclusion(), boxes(box(0, 0, 7, 16, 16, 9)), boxes(box(0, 0, 7, 16, 15, 9))));
    public static final DeferredBlock<FurnitureStorageBlock> FIRST_AID_CABINET = FurnitureRegistry.register("first_aid_cabinet", ROOM,
            () -> new FurnitureStorageBlock(metal(MapColor.SNOW), 1, boxes(box(2, 2, 11, 14, 14, 16))));
    /** A lamp like any other, so switches, panels and timers work it. */
    public static final DeferredBlock<SwitchableFurnitureBlock> XRAY_LIGHTBOX = FurnitureRegistry.register("xray_lightbox", ROOM,
            () -> new SwitchableFurnitureBlock(metal(MapColor.COLOR_LIGHT_GRAY).lightLevel(SwitchableFurnitureBlock.lightWhenOn(9)),
                    boxes(box(1, 1.5, 14, 15, 14, 16))));
    public static final DeferredBlock<TallFurnitureBlock> IV_STAND = FurnitureRegistry.register("iv_stand", ROOM,
            () -> new TallFurnitureBlock(metal(MapColor.METAL), boxes(box(3, 0, 3, 13, 2.5, 13), box(7, 0, 7, 9, 16, 9)),
                    boxes(box(7, 0, 7, 9, 12, 9), box(2.5, 4, 7, 12, 11.5, 9))));
    public static final DeferredBlock<SeatBlock> WHEELCHAIR = FurnitureRegistry.register("wheelchair", ROOM,
            () -> new SeatBlock(metal(MapColor.COLOR_BLUE), boxes(box(0, 0, 0.5, 16, 8, 16), box(1, 0, 12, 15, 16, 16)), 7.5));
    public static final DeferredBlock<FurnitureBlock> EYE_CHART = FurnitureRegistry.register("eye_chart", ROOM,
            () -> new FurnitureBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.5F).sound(SoundType.WOOD)
                    .noOcclusion().noCollission(), boxes(box(2, 0, 15, 14, 16, 16))));
    public static final DeferredBlock<FurnitureBlock> DOCTORS_SCALE = FurnitureRegistry.register("doctors_scale", ROOM,
            () -> new FurnitureBlock(metal(MapColor.SNOW), boxes(box(3, 0, 2, 13, 2.5, 14), box(3, 2, 11.5, 13, 16, 14))));

    private ClinicFurniture() {
    }

    public static void init() {
    }

    private static BlockBehaviour.Properties metal(MapColor color) {
        return BlockBehaviour.Properties.of().mapColor(color).strength(1.5F).sound(SoundType.METAL).noOcclusion();
    }

    /** Whether the player is sitting up in a medical bed. */
    public static boolean inMedicalBed(Player player) {
        return player.getVehicle() instanceof SeatEntity seat
                && player.level().getBlockState(seat.blockPosition()).getBlock() instanceof MedicalBedBlock;
    }

    /**
     * Game bus: a hurt player sitting up in a medical bed gets Regeneration I, topped up every couple of
     * seconds while they stay; getting well there counts for Doctor's Orders.
     */
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.isSpectator()) {
            return;
        }
        if (!inMedicalBed(player)) {
            PATIENTS.remove(player);
            return;
        }
        if (player.getHealth() < player.getMaxHealth()) {
            PATIENTS.put(player, true);
            if (player.tickCount % CARE_INTERVAL == 0 || !player.hasEffect(MobEffects.REGENERATION)) {
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, REGENERATION_TICKS, 0, true, true));
            }
        } else if (PATIENTS.remove(player) != null) {
            FurnitureActionTrigger.award(player, FurnitureActionTrigger.DOCTORS_ORDERS);
        }
    }
}
