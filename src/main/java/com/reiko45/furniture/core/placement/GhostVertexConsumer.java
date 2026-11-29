package com.reiko45.furniture.core.placement;

import com.mojang.blaze3d.vertex.VertexConsumer;

/**
 * Client only: passes vertices on, but see-through and (for a blocked spot) tinted red. Only the basic
 * vertex methods are implemented, so block models pass their color through {@link #setColor} here.
 */
public class GhostVertexConsumer implements VertexConsumer {
    private final VertexConsumer target;
    private final float red;
    private final float green;
    private final float blue;
    private final float alpha;

    public GhostVertexConsumer(VertexConsumer target, float red, float green, float blue, float alpha) {
        this.target = target;
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.alpha = alpha;
    }

    @Override
    public VertexConsumer addVertex(float x, float y, float z) {
        target.addVertex(x, y, z);
        return this;
    }

    @Override
    public VertexConsumer setColor(int r, int g, int b, int a) {
        target.setColor((int) (r * red), (int) (g * green), (int) (b * blue), (int) (a * alpha));
        return this;
    }

    @Override
    public VertexConsumer setUv(float u, float v) {
        target.setUv(u, v);
        return this;
    }

    @Override
    public VertexConsumer setUv1(int u, int v) {
        target.setUv1(u, v);
        return this;
    }

    @Override
    public VertexConsumer setUv2(int u, int v) {
        target.setUv2(u, v);
        return this;
    }

    @Override
    public VertexConsumer setNormal(float x, float y, float z) {
        target.setNormal(x, y, z);
        return this;
    }
}
