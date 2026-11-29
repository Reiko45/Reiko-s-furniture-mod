package com.reiko45.furniture.core.text;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.reiko45.furniture.core.block.FurnitureBlock;
import com.reiko45.furniture.core.block.SwitchableFurnitureBlock;
import com.reiko45.furniture.studio.CanvasRenderer;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FastColor;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

/** Client only: draws the text on neon signs, doormats, house number plates, shop signs and school boards. */
public class TextRenderer implements BlockEntityRenderer<TextBlockEntity> {
    /** Bright tube colors for each dye; black glows like a blacklight. */
    private static final int[] NEON = {0xFFFFFF, 0xFFA040, 0xFF50F0, 0x60E0FF, 0xFFF060, 0xA0FF40, 0xFF90C8, 0xB8C0C8, 0xE8E8E8,
            0x30FFF0, 0xC070FF, 0x5878FF, 0xFFB070, 0x40FF70, 0xFF4848, 0x9040FF};
    private static final int LINE_HEIGHT = 10;

    private final Font font;

    public TextRenderer(BlockEntityRendererProvider.Context context) {
        this.font = context.getFont();
    }

    public static int neonColor(DyeColor color) {
        return NEON[color.ordinal()];
    }

    @Override
    public void render(TextBlockEntity entity, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
        Level level = entity.getLevel();
        BlockState state = entity.getBlockState();
        if (level == null || !(state.getBlock() instanceof TextFurniture furniture)) {
            return;
        }
        pose.pushPose();
        CanvasRenderer.facingNorth(pose, state.getValue(FurnitureBlock.FACING));
        switch (furniture.textStyle()) {
            case NEON -> neon(entity, state, level, pose, buffers, light);
            case CHALK -> chalk(entity, state, level, furniture, pose, buffers, light);
            case PLATE -> {
                pose.translate(0.5F, 0.5F, 14.9F / 16);
                pose.mulPose(Axis.YP.rotationDegrees(180));
                draw(entity.lines(), pose, buffers, light, 0xE3B54A, null, 8.5F / 16, 1F / 40, false);
            }
            case MAT -> {
                pose.translate(0.5F, 1.05F / 16, 0.5F);
                pose.mulPose(Axis.YP.rotationDegrees(180));
                pose.mulPose(Axis.XP.rotationDegrees(-90));
                int color = matIsDark(state) ? 0xF2E8D2 : 0x2A2018;
                draw(entity.lines(), pose, buffers, light, color, null, 12F / 16, 1F / 80, false);
            }
            case HANGING -> {
                for (int side = 0; side < 2; side++) {
                    pose.pushPose();
                    pose.translate(side == 0 ? 8.8F / 16 : 7.2F / 16, 7.5F / 16, 9F / 16);
                    pose.mulPose(Axis.YP.rotationDegrees(side == 0 ? 90 : -90));
                    draw(entity.lines(), pose, buffers, light, 0xF5ECD5, 0x2B1D10, 11F / 16, 1F / 90, false);
                    pose.popPose();
                }
            }
        }
        pose.popPose();
    }

    private static boolean matIsDark(BlockState state) {
        float[] rgb = components(colorOf(state));
        return rgb[0] * 0.3F + rgb[1] * 0.59F + rgb[2] * 0.11F < 0.45F;
    }

    private static DyeColor colorOf(BlockState state) {
        for (DyeColor color : DyeColor.values()) {
            if (TextSigns.DOORMAT.get(color).get() == state.getBlock()) {
                return color;
            }
        }
        return DyeColor.WHITE;
    }

    private static float[] components(DyeColor color) {
        int rgb = color.getTextureDiffuseColor();
        return new float[] {FastColor.ARGB32.red(rgb) / 255F, FastColor.ARGB32.green(rgb) / 255F, FastColor.ARGB32.blue(rgb) / 255F};
    }

    /** The first sign of a row draws the row's text across all its signs. */
    private void neon(TextBlockEntity entity, BlockState state, Level level, PoseStack pose, MultiBufferSource buffers, int light) {
        if (state.getValue(NeonSignBlock.LEFT)) {
            return; // not the first sign of its row
        }
        List<BlockPos> row = NeonSignBlock.row(level, entity.getBlockPos(), NeonSignBlock.MAX_ROW);
        List<String> lines = NeonSignBlock.text(level, row);
        if (lines.isEmpty()) {
            return;
        }
        int count = row.size();
        // The row runs to the viewer's right, which is -x when the sign is turned to face north.
        pose.translate(1 - count / 2F, 0.5F, 14.85F / 16);
        pose.mulPose(Axis.YP.rotationDegrees(180));
        boolean lit = state.getValue(SwitchableFurnitureBlock.LIT);
        int color = neonColor(((NeonSignBlock) state.getBlock()).color());
        draw(lines, pose, buffers, lit ? LightTexture.FULL_BRIGHT : light, lit ? color : shade(color, 0.35F), lit ? shade(color, 0.45F) : null,
                count - 0.15F, 1F / 32, lit);
    }

    /** The first board of a row draws the row's text across all its boards, in chalk or marker, without glowing. */
    private void chalk(TextBlockEntity entity, BlockState state, Level level, TextFurniture furniture, PoseStack pose,
                       MultiBufferSource buffers, int light) {
        if (state.getValue(RowText.LEFT)) {
            return; // not the first board of its row
        }
        List<BlockPos> row = RowText.row(level, entity.getBlockPos(), RowText.MAX_ROW);
        List<String> lines = RowText.text(level, row);
        if (lines.isEmpty()) {
            return;
        }
        int count = row.size();
        pose.translate(1 - count / 2F, 8.5F / 16, 14.9F / 16); // above the chalk tray
        pose.mulPose(Axis.YP.rotationDegrees(180));
        draw(lines, pose, buffers, light, furniture.textColor(), null, count - 0.3F, 1F / 48, false);
    }

    private static int shade(int rgb, float factor) {
        return FastColor.ARGB32.color(255, (int) (FastColor.ARGB32.red(rgb) * factor), (int) (FastColor.ARGB32.green(rgb) * factor),
                (int) (FastColor.ARGB32.blue(rgb) * factor));
    }

    /**
     * Draws the lines centred on the current origin, in a plane facing +z (towards the viewer), scaled
     * down to fit {@code width} blocks but no bigger than {@code maxScale} blocks per font pixel.
     */
    private void draw(List<String> lines, PoseStack pose, MultiBufferSource buffers, int light, int color, Integer outline, float width,
                      float maxScale, boolean glow) {
        int widest = 1;
        for (String line : lines) {
            widest = Math.max(widest, font.width(line));
        }
        float scale = Math.min(maxScale, width / widest);
        pose.scale(scale, -scale, scale);
        float top = -lines.size() * LINE_HEIGHT / 2F + 1;
        for (int i = 0; i < lines.size(); i++) {
            FormattedCharSequence text = Component.literal(lines.get(i)).getVisualOrderText();
            float x = -font.width(text) / 2F;
            float y = top + i * LINE_HEIGHT;
            int argb = 0xFF000000 | color;
            if (outline != null) {
                font.drawInBatch8xOutline(text, x, y, argb, 0xFF000000 | outline, pose.last().pose(), buffers, glow ? LightTexture.FULL_BRIGHT : light);
            } else {
                font.drawInBatch(text, x, y, argb, false, pose.last().pose(), buffers, Font.DisplayMode.POLYGON_OFFSET, 0, light);
            }
        }
    }

    @Override
    public AABB getRenderBoundingBox(TextBlockEntity entity) {
        return new AABB(entity.getBlockPos()).inflate(NeonSignBlock.MAX_ROW, 1, NeonSignBlock.MAX_ROW);
    }

    @Override
    public boolean shouldRenderOffScreen(TextBlockEntity entity) {
        return true;
    }
}
