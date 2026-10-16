package org.yanbwe.colortooltips.util;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.util.ARGB;
import org.joml.Matrix3x2fc;
import org.joml.Vector2f;

/** Copies each quad at extraction time; no mutable render buffers cross frame boundaries. */
final class ExtractedQuadWriter {
    private final GuiGraphicsExtractor graphics;
    private final float[] x = new float[4], y = new float[4];
    private final int[] colors = new int[4];
    private int index;

    ExtractedQuadWriter(GuiGraphicsExtractor graphics) { this.graphics = graphics; }

    ExtractedQuadWriter addVertex(Matrix3x2fc pose, float x, float y, float ignoredZ) {
        Vector2f point = pose.transformPosition(x, y, new Vector2f());
        this.x[index] = point.x;
        this.y[index] = point.y;
        return this;
    }

    ExtractedQuadWriter setColor(float red, float green, float blue, float alpha) {
        colors[index++] = ARGB.colorFromFloat(alpha, red, green, blue);
        if (index == 4) {
            graphics.submitGuiElementRenderState(new Quad(x.clone(), y.clone(), colors.clone(), graphics.peekScissorStack()));
            index = 0;
        }
        return this;
    }

    private record Quad(float[] x, float[] y, int[] colors, ScreenRectangle scissorArea) implements GuiElementRenderState {
        @Override public RenderPipeline pipeline() { return RenderPipelines.GUI; }
        @Override public TextureSetup textureSetup() { return TextureSetup.noTexture(); }
        @Override public void buildVertices(VertexConsumer consumer) {
            for (int i = 0; i < 4; i++) consumer.addVertex(x[i], y[i], 0).setColor(colors[i]);
        }
        @Override public ScreenRectangle bounds() {
            float minX = x[0], maxX = x[0], minY = y[0], maxY = y[0];
            for (int i = 1; i < 4; i++) {
                minX = Math.min(minX, x[i]); maxX = Math.max(maxX, x[i]);
                minY = Math.min(minY, y[i]); maxY = Math.max(maxY, y[i]);
            }
            int left = (int)Math.floor(minX), top = (int)Math.floor(minY);
            ScreenRectangle bounds = new ScreenRectangle(left, top, (int)Math.ceil(maxX) - left, (int)Math.ceil(maxY) - top);
            return scissorArea == null ? bounds : scissorArea.intersection(bounds);
        }
    }
}
