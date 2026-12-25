package io.eradicate.client.gui.widget;

import io.eradicate.client.gui.Draw;
import io.eradicate.client.gui.Format;
import io.eradicate.client.gui.Theme;
import io.eradicate.client.module.Setting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.MouseButtonEvent;

import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;

/**
 * A numeric slider row: label, thin 3px track with a white fill and a
 * hollow knob, and an auto-width value badge at the right — the measured
 * web slider, including its clamping/snapping behaviour. The config is
 * saved on release, not on every drag step.
 */
public final class SliderRowWidget extends RowWidget {

    private static final int LABEL_ZONE = 104;
    private static final int BADGE_H = 16;

    private final Setting.DoubleSetting setting;
    private final IntSupplier bgColor;

    public SliderRowWidget(int x, int y, int w, int h, Setting.DoubleSetting setting,
                           BooleanSupplier labelActive, IntSupplier bgColor) {
        super(x, y, w, h, setting.getLabel(), labelActive);
        this.setting = setting;
        this.bgColor = bgColor;
    }

    private String formatted(Font font) {
        return Format.number(setting.get(), setting.getStep(), setting.getLabel(), setting.getMax());
    }

    private int badgeWidth(Font font) {
        return Math.max(38, Math.min(78, font.width(formatted(font)) + 12));
    }

    private int trackLeft() {
        return getX() + LABEL_ZONE;
    }

    private int trackRight(Font font) {
        return getX() + getWidth() - badgeWidth(font) - 8;
    }

    private void setFromX(double mouseX) {
        Font font = font();
        int left = trackLeft();
        int right = Math.max(left + 1, trackRight(font));
        double frac = Math.max(0.0, Math.min(1.0, (mouseX - left) / (double) (right - left)));
        setting.set(setting.getMin() + frac * (setting.getMax() - setting.getMin()));
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        Font font = font();
        drawLabel(graphics, trackLeft() - getX() - 8);

        int left = trackLeft();
        int right = trackRight(font);
        int cy = getY() + getHeight() / 2;
        double frac = setting.fraction();

        // Track, white fill, hollow knob.
        Draw.roundRect(graphics, left, cy - 1, Math.max(0, right - left), 3, 1, Theme.TRACK);
        int fillW = (int) Math.round(frac * Math.max(0, right - left));
        if (fillW > 0) {
            Draw.roundRect(graphics, left, cy - 1, fillW, 3, 1, Theme.INK);
        }
        int knobX = left + fillW;
        int r = isHovered() ? 5 : 4;
        Draw.circle(graphics, knobX, cy, r, Theme.INK);
        Draw.circle(graphics, knobX, cy, 2, bgColor.getAsInt());

        // Auto-width value badge.
        String text = formatted(font);
        int bw = badgeWidth(font);
        int bx = getX() + getWidth() - bw;
        int by = getY() + (getHeight() - BADGE_H) / 2;
        Draw.roundOutline(graphics, bx, by, bw, BADGE_H, Theme.R_BADGE, Theme.LINE, Theme.BADGE);
        Draw.textCentered(graphics, font, text, bx + bw / 2, by + (BADGE_H - Theme.TEXT_H) / 2, labelColor());
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == 0) {
            setFromX(event.x());
        }
    }

    @Override
    protected void onDrag(MouseButtonEvent event, double dragX, double dragY) {
        setFromX(event.x());
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        onChange.run();
        return super.mouseReleased(event);
    }

    @Override
    public String hoverText() {
        return setting.getHelp();
    }
}
