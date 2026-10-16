package org.yanbwe.colortooltips.mixin;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.GuiItemAtlas;
import net.minecraft.client.renderer.state.gui.GuiItemRenderState;
import net.minecraft.util.ARGB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.yanbwe.colortooltips.util.TooltipItemOpacity;
@Mixin(GuiRenderer.class)
public abstract class GuiRendererMixin {
    @ModifyConstant(method = "submitBlitFromItemAtlas", constant = @Constant(intValue = -1))
    private int colorTooltips$itemOpacity(int color, GuiItemRenderState state, GuiItemAtlas.SlotView slot) {
        float opacity = ((TooltipItemOpacity)(Object)state).colorTooltips$opacity();
        return ARGB.colorFromFloat(opacity, opacity, opacity, opacity);
    }
}
