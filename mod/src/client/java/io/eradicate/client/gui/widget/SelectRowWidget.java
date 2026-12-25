package io.eradicate.client.gui.widget;

import io.eradicate.client.gui.Draw;
import io.eradicate.client.gui.Theme;
import io.eradicate.client.module.Setting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.MouseButtonEvent;

import java.util.function.BooleanSupplier;

/**
 * A dropdown row: dark field with the current option and a chevron.
 * Left-click cycles forward, right-click cycles backward (wrapping).
 */
public final class SelectRowWidget extends RowWidget {

    private static final int FIELD_W = 132;
    private static final int FIELD_H = 18;

    private final Setting.EnumSetting setting;

    public SelectRowWidget(int x, int y, int w, int h, Setting.EnumSetting setting,
                           BooleanSupplier labelActive) {
        super(x, y, w, h, setting.getLabel(), labelActive);
        this.setting = setting;
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        int fx = getX() + getWidth() - FIELD_W - 2;
        int fy = getY() + (getHeight() - FIELD_H) / 2;
        drawLabel(graphics, fx - getX() - 10);

        boolean hover = isHovered();
        Draw.roundOutline(graphics, fx, fy, FIELD_W, FIELD_H, Theme.R_FIELD,
                hover ? Theme.LINE_2 : Theme.LINE, Theme.FIELD);
        var font = font();
        String current = Draw.trunc(font, setting.get(), FIELD_W - 26);
        Draw.text(graphics, font, current, fx + 7, fy + (FIELD_H - Theme.TEXT_H) / 2, labelColor());
        Draw.textRight(graphics, font, "\u25BE", fx + FIELD_W - 7, fy + (FIELD_H - Theme.TEXT_H) / 2, Theme.INK_3);
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        int fx = getX() + getWidth() - FIELD_W - 2;
        double mx = event.x();
        double my = event.y();
        if (mx >= fx - 4 && mx <= fx + FIELD_W + 4
                && my >= getY() && my <= getY() + getHeight()) {
            if (event.button() == 0) {
                setting.cycle(1);
                onChange.run();
            } else if (event.button() == 1) {
                setting.cycle(-1);
                onChange.run();
            }
        }
    }

    @Override
    public String hoverText() {
        return setting.getHelp();
    }
}
