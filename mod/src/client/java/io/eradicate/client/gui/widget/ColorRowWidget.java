package io.eradicate.client.gui.widget;

import io.eradicate.client.gui.Draw;
import io.eradicate.client.gui.Theme;
import io.eradicate.client.module.Setting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.MouseButtonEvent;

import java.util.function.BooleanSupplier;

/**
 * A colour row: label, the hex value, and a rounded swatch filled with the
 * current colour (catalogue alpha applied). Clicking the swatch asks the
 * screen to open the preset palette row beneath it.
 */
public final class ColorRowWidget extends RowWidget {

    private static final int SWATCH_W = 22;
    private static final int SWATCH_H = 18;

    private final Setting.ColorSetting setting;
    private final Runnable onPick;

    public ColorRowWidget(int x, int y, int w, int h, Setting.ColorSetting setting,
                          BooleanSupplier labelActive, Runnable onPick) {
        super(x, y, w, h, setting.getLabel(), labelActive);
        this.setting = setting;
        this.onPick = onPick;
    }

    private int swatchX() {
        return getX() + getWidth() - SWATCH_W - 2;
    }

    private int swatchY() {
        return getY() + (getHeight() - SWATCH_H) / 2;
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        var font = font();
        drawLabel(graphics, swatchX() - getX() - 44);
        int ty = getY() + (getHeight() - Theme.TEXT_H) / 2;
        Draw.textRight(graphics, font, setting.get(), swatchX() - 8, ty, Theme.INK_3);
        Draw.roundOutline(graphics, swatchX(), swatchY(), SWATCH_W, SWATCH_H, Theme.R_BADGE,
                isHovered() ? Theme.LINE_2 : Theme.LINE, setting.argb());
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0) {
            return;
        }
        double mx = event.x();
        double my = event.y();
        if (mx >= swatchX() - 4 && mx <= swatchX() + SWATCH_W + 4
                && my >= swatchY() - 3 && my <= swatchY() + SWATCH_H + 3) {
            onPick.run();
        }
    }

    @Override
    public String hoverText() {
        return setting.getHelp();
    }
}
