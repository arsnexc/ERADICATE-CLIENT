package io.eradicate.client.gui.widget;

import io.eradicate.client.catalog.Category;
import io.eradicate.client.gui.Draw;
import io.eradicate.client.gui.Theme;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/**
 * One left-rail tile: a drawn glyph (no font glyphs involved) for either a
 * category tab or, with a null category, the close button at the rail foot.
 * The active tile is filled with the glyph in white; idle glyphs sit in the
 * dimmest ink, brightening on hover — the web rail's exact behaviour.
 */
public final class RailWidget extends AbstractWidget {

    private final Category category;
    private boolean selected;
    private final Runnable onPress;

    public RailWidget(int x, int y, int size, Category category, boolean selected, Runnable onPress) {
        super(x, y, size, size, Component.literal(category == null ? "Close" : category.display()));
        this.category = category;
        this.selected = selected;
        this.onPress = onPress;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    private Draw.Glyph glyphKind() {
        if (category == null) {
            return Draw.Glyph.CLOSE;
        }
        return switch (category) {
            case COMBAT -> Draw.Glyph.SWORDS;
            case MOVEMENT -> Draw.Glyph.WIND;
            case VISUALS -> Draw.Glyph.EYE;
            case WORLD -> Draw.Glyph.GRID;
            case SERVER -> Draw.Glyph.SERVER;
            case INTERFACE -> Draw.Glyph.SLIDERS;
        };
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        boolean hover = isHovered();
        if (selected) {
            Draw.roundOutline(graphics, getX(), getY(), getWidth(), getHeight(), 10, Theme.LINE_2, Theme.FIELD);
        } else if (hover) {
            Draw.roundRect(graphics, getX(), getY(), getWidth(), getHeight(), 10, Theme.HOVER);
        }
        int color = selected ? Theme.INK : hover ? Theme.INK_2 : Theme.INK_4;
        Draw.glyph(graphics, glyphKind(), getX() + getWidth() / 2, getY() + getHeight() / 2, 8, color);
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == 0) {
            onPress.run();
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
        output.add(NarratedElementType.TITLE, getMessage());
    }
}
