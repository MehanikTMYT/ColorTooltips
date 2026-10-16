package org.yanbwe.colortooltips.mixin;
import net.minecraft.client.renderer.state.gui.GuiItemRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.yanbwe.colortooltips.RenderingContext;
import org.yanbwe.colortooltips.util.TooltipItemOpacity;
@Mixin(GuiItemRenderState.class)
public abstract class GuiItemRenderStateMixin implements TooltipItemOpacity {
    @Unique private float colorTooltips$opacity = 1.0f;
    @Inject(method = "<init>", at = @At("RETURN"))
    private void colorTooltips$captureOpacity(CallbackInfo ci) { colorTooltips$opacity = RenderingContext.opacity(); }
    @Override public float colorTooltips$opacity() { return colorTooltips$opacity; }
}
