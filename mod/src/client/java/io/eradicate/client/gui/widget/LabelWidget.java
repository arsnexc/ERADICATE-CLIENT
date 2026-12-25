package io.eradicate.client.gui.widget;

import io.eradicate.client.gui.Draw;
import io.eradicate.client.gui.Theme;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;

import java.util.function.Supplier;

/**
 * An inert text block: a setting label beside a text field, or a small-caps
 * section header inside an expanded card (with a hairline trailing off,
 * like the web sections). Colour is supplied per frame so labels can follow
 * the module's enabled state.
 */
public final class LabelWidget extends AbstractWidget {

    private final String text;
    private final Supplier<Integer> color;
    private final boolean section;

    public LabelWidget(int x, int y, int w, int h, String text, Supplier<Integer> color, boolean section) {
        super(x, y, w, h, Component.literal(text));
        this.text = text;
        this.color = color;
        this.section = section;
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        Font font = Minecraft.getInstance().font;
        int ty = getY() + (getHeight() - Theme.TEXT_H) / 2;
        String shown = Draw.trunc(font, text, getWidth());
        Draw.text(graphics, font, shown, getX() + 2, ty, color.get());
        if (section) {
            int lineX = getX() + 2 + font.width(shown) + 7;
            if (lineX < getX() + getWidth() - 2) {
                graphics.fill(lineX, getY() + getHeight() / 2, getX() + getWidth() - 2,
                        getY() + getHeight() / 2 + 1, Theme.HAIR);
            }
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
        output.add(NarratedElementType.TITLE, getMessage());
    }
}
