package org.yanbwe.colortooltips.mixin;

import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.yanbwe.colortooltips.client.TooltipEventHandler;

@Mixin(value = GuiGraphicsExtractor.class, priority = 1001)
public abstract class GuiGraphicsMixin {
    @Inject(method = "tooltip(Lnet/minecraft/client/gui/Font;Ljava/util/List;IILnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;Lnet/minecraft/resources/Identifier;Lnet/minecraft/world/item/ItemStack;)V", at = @At("HEAD"), cancellable = true)
    private void colorTooltips$tooltip(Font font, List<ClientTooltipComponent> components, int x, int y,
            ClientTooltipPositioner positioner, Identifier style, ItemStack stack, CallbackInfo ci) {
        if (TooltipEventHandler.renderCustomTooltip((GuiGraphicsExtractor)(Object)this, font, components, x, y, positioner, stack)) ci.cancel();
    }

    @Inject(method = "extractDeferredElements", at = @At("TAIL"))
    private void colorTooltips$endFrame(int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        TooltipEventHandler.endFrame((GuiGraphicsExtractor)(Object)this, mouseX, mouseY);
    }

    @org.spongepowered.asm.mixin.injection.ModifyVariable(
        method = "text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;IIIZ)V",
        at = @At("HEAD"), argsOnly = true, ordinal = 2)
    private int colorTooltips$textOpacity(int color) {
        return net.minecraft.util.ARGB.multiplyAlpha(color, org.yanbwe.colortooltips.RenderingContext.opacity());
    }
}
