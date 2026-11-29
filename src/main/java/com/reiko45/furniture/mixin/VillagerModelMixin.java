package com.reiko45.furniture.mixin;

import com.reiko45.furniture.core.entity.SeatEntity;
import net.minecraft.client.model.VillagerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Villagers sitting on the mod's furniture bend their legs, like players do (the vanilla model never sits). */
@Mixin(VillagerModel.class)
public abstract class VillagerModelMixin {
    @Shadow
    @Final
    private ModelPart rightLeg;
    @Shadow
    @Final
    private ModelPart leftLeg;

    @Inject(method = "setupAnim", at = @At("TAIL"))
    private void reikosFurniture$sit(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
                                     float headPitch, CallbackInfo info) {
        if (entity.getVehicle() instanceof SeatEntity) {
            rightLeg.xRot = -1.4137167F;
            rightLeg.yRot = 0.31415927F;
            leftLeg.xRot = -1.4137167F;
            leftLeg.yRot = -0.31415927F;
        }
    }
}
