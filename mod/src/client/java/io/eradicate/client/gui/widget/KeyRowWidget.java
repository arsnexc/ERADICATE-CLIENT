package io.eradicate.client.gui.widget;

import io.eradicate.client.gui.Draw;
import io.eradicate.client.gui.Theme;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.MouseButtonEvent;

import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

/**
 * A keybind row: label plus a box showing the bound key (or an em dash when
 * unbound). Left-click arms the row — the screen captures the next keypress
 * or mouse button — and right-click clears the bind, like the web menu.
 */
public final class KeyRowWidget extends RowWidget {

    private static final int BOX_W = 118;
    private static final int BOX_H = 18;

    private final Supplier<String> keyLabel;
    private boolean armed;
    private Runnable onArm = () -> {
    };
    private Runnable onClear = () -> {
    };

    public KeyRowWidget(int x, int y, int w, int h, String label, Supplier<String> keyLabel,
                        BooleanSupplier labelActive) {
        super(x, y, w, h, label, labelActive);
        this.keyLabel = keyLabel;
    }

    public void setOnArm(Runnable onArm) {
        this.onArm = onArm == null ? () -> {
        } : onArm;
    }

    public void setOnClear(Runnable onClear) {
        this.onClear = onClear == null ? () -> {
        } : onClear;
    }

    public void setArmed(boolean armed) {
        this.armed = armed;
    }

    public boolean isArmed() {
        return armed;
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        int bx = getX() + getWidth() - BOX_W - 2;
        int by = getY() + (getHeight() - BOX_H) / 2;
        drawLabel(graphics, bx - getX() - 10);

        var font = font();
        int ty = by + (BOX_H - Theme.TEXT_H) / 2;
        if (armed) {
            Draw.roundRect(graphics, bx, by, BOX_W, BOX_H, Theme.R_FIELD, Theme.INK);
            Draw.textCentered(graphics, font, "press key\u2026", bx + BOX_W / 2, ty, Theme.ON_ACCENT);
        } else {
            Draw.roundOutline(graphics, bx, by, BOX_W, BOX_H, Theme.R_FIELD,
                    isHovered() ? Theme.LINE_2 : Theme.LINE, Theme.FIELD);
            String text = Draw.trunc(font, keyLabel.get(), BOX_W - 14);
            Draw.textCentered(graphics, font, text, bx + BOX_W / 2, ty, labelColor());
        }
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        int bx = getX() + getWidth() - BOX_W - 2;
        double mx = event.x();
        double my = event.y();
        if (mx < bx - 4 || mx > bx + BOX_W + 4 || my < getY() || my > getY() + getHeight()) {
            return;
        }
        if (event.button() == 0) {
            onArm.run();
        } else if (event.button() == 1) {
            onClear.run();
        }
    }
}
