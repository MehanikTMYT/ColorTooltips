package org.yanbwe.colortooltips;

import org.yanbwe.colortooltips.compat.RarityCoreProxy;

public class RenderingContext {
    private static float opacity = 1.0f;
    public static float opacity() { return opacity; }
    public static void opacity(float value) { opacity = Math.clamp(value, 0.0f, 1.0f); }

    public static void startTooltipItemRendering() {
        RarityCoreProxy.startTooltipItemRendering();
    }

    public static void endTooltipItemRendering() {
        RarityCoreProxy.endTooltipItemRendering();
    }
}
