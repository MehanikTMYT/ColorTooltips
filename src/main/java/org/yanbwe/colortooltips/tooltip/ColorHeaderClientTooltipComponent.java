package org.yanbwe.colortooltips.tooltip;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.MultiBufferSource;
import org.joml.Matrix4f;

public class ColorHeaderClientTooltipComponent implements ClientTooltipComponent {
    private final ColorHeaderComponent headerComponent;

    public ColorHeaderClientTooltipComponent(ColorHeaderComponent headerComponent) {
        this.headerComponent = headerComponent;
    }

    public ColorHeaderComponent getHeaderComponent() {
        return this.headerComponent;
    }

    @Override
    public int getWidth(Font font) {
        return this.headerComponent.getWidth(font);
    }

    @Override
    public int getHeight(Font font) {
        return this.headerComponent.getHeight();
    }

    @Override
    public void extractText(GuiGraphicsExtractor graphics, Font font, int x, int y) {
        this.headerComponent.drawText(font, x, y, graphics);
    }

    @Override
    public void extractImage(Font font, int x, int y, int width, int height, GuiGraphicsExtractor graphics) {
        this.headerComponent.drawItems(font, x, y, graphics);
    }
}
