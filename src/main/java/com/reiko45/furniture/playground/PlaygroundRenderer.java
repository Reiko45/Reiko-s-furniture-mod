package com.reiko45.furniture.playground;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.reiko45.furniture.core.block.FurnitureBlock;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.client.model.data.ModelData;

/**
 * Client only: draws the moving parts, the swing's seat and the seesaw's plank, turned about their pivot.
 * Their models are render-only variants of the block's own states ({@code seat=true}, {@code plank=true}).
 */
public class PlaygroundRenderer implements BlockEntityRenderer<PlaygroundBlockEntity> {
    public PlaygroundRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(PlaygroundBlockEntity entity, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
        BlockState state = entity.getBlockState();
        Level level = entity.getLevel();
        float angle = entity.angle(partialTick);
        if (state.getBlock() instanceof SwingBlock) {
            // The seat hangs from the middle of the beam; a positive angle swings it forward.
            pose.pushPose();
            tilt(pose, state.getValue(FurnitureBlock.FACING), SwingBlock.PIVOT, 0.5F, angle);
            draw(state.setValue(SwingBlock.SEAT, true), pose, buffers, light, overlay);
            pose.popPose();
        } else if (state.getBlock() instanceof SeesawBlock && level != null) {
            half(state, angle, pose, buffers, light, overlay);
            BlockPos otherPos = entity.getBlockPos().relative(state.getValue(FurnitureBlock.FACING));
            BlockState other = level.getBlockState(otherPos);
            if (other.getBlock() instanceof SeesawBlock) {
                Direction facing = state.getValue(FurnitureBlock.FACING);
                pose.pushPose();
                pose.translate(facing.getStepX(), 0, facing.getStepZ());
                half(other, -angle, pose, buffers, LevelRenderer.getLightColor(level, otherPos), overlay);
                pose.popPose();
            }
        }
    }

    /** One half of the seesaw: its plank turns about the pivot at its front edge; a positive angle puts its seat down. */
    private static void half(BlockState state, float angle, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
        pose.pushPose();
        tilt(pose, state.getValue(FurnitureBlock.FACING), SeesawBlock.PIVOT, 0.0F, angle);
        draw(state.setValue(SeesawBlock.PLANK, true), pose, buffers, light, overlay);
        pose.popPose();
    }

    /**
     * Tilts by {@code angle} about a level axis running across the piece (east to west when it faces north),
     * through the pivot at height {@code pivotY} and {@code pivotZ} blocks back from its front when it faces
     * north. The models drawn afterwards are already turned to the block's facing by its blockstate, so only
     * the tilt is turned with it, not the model a second time.
     */
    private static void tilt(PoseStack pose, Direction facing, float pivotY, float pivotZ, float angle) {
        float yaw = -((facing.toYRot() + 180) % 360);
        pose.translate(0.5F, 0.0F, 0.5F);
        pose.mulPose(Axis.YP.rotationDegrees(yaw));
        pose.translate(0.0F, pivotY, pivotZ - 0.5F);
        pose.mulPose(Axis.XP.rotation(angle));
        pose.translate(0.0F, -pivotY, 0.5F - pivotZ);
        pose.mulPose(Axis.YP.rotationDegrees(-yaw));
        pose.translate(-0.5F, 0.0F, -0.5F);
    }

    private static void draw(BlockState variant, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
        BlockRenderDispatcher dispatcher = Minecraft.getInstance().getBlockRenderer();
        BakedModel model = dispatcher.getBlockModel(variant);
        VertexConsumer consumer = buffers.getBuffer(Sheets.cutoutBlockSheet());
        for (RenderType renderType : model.getRenderTypes(variant, RandomSource.create(42), ModelData.EMPTY)) {
            dispatcher.getModelRenderer().renderModel(pose.last(), consumer, variant, model, 1.0F, 1.0F, 1.0F, light, overlay,
                    ModelData.EMPTY, renderType);
        }
    }

    @Override
    public AABB getRenderBoundingBox(PlaygroundBlockEntity entity) {
        return new AABB(entity.getBlockPos()).inflate(2);
    }
}
