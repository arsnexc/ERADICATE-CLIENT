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

import java.util.function.BooleanSupplier;

/**
 * Base for one settings row: a label on the left, a control on the right,
 * and the setting's help text available for the screen footer on hover.
 * Label ink follows the module state (bright inside an enabled module,
 * dimmed inside a disabled one), matching the web cards.
 */
public abstract class RowWidget extends AbstractWidget {

    protected final String label;
    protected final BooleanSupplier labelActive;
    protected Runnable onChange = () -> {
    };

    protected RowWidget(int x, int y, int w, int h, String label, BooleanSupplier labelActive) {
        super(x, y, w, h, Component.literal(label));
        this.label = label;
        this.labelActive = labelActive;
    }

    public RowWidget onChange(Runnable onChange) {
        this.onChange = onChange == null ? () -> {
        } : onChange;
        return this;
    }

    protected Font font() {
        return Minecraft.getInstance().font;
    }

    protected int labelColor() {
        return labelActive != null && !labelActive.getAsBoolean() ? Theme.INK_3 : Theme.INK_2;
    }

    /** Draws the row label at the widget's left edge, vertically centred, truncated to maxWidth. */
    protected void drawLabel(GuiGraphicsExtractor graphics, int maxWidth) {
        Font font = font();
        int y = getY() + (getHeight() - Theme.TEXT_H) / 2;
        Draw.text(graphics, font, Draw.trunc(font, label, maxWidth), getX() + 2, y, labelColor());
    }

    /** Help text for the screen footer while this row is hovered. */
    public String hoverText() {
        return "";
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
        output.add(NarratedElementType.TITLE, getMessage());
    }
}
