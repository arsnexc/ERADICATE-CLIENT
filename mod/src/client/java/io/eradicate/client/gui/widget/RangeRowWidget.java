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
 * A dual-thumb range row: one thin track, a white segment between the two
 * hollow knobs, and a "lo–hi" value badge. Clicking grabs the nearer knob;
 * dragging moves it with the same clamp/snap rules as the single slider.
 */
public final class RangeRowWidget extends RowWidget {

    private static final int LABEL_ZONE = 104;
    private static final int BADGE_H = 16;

    private final Setting.RangeSetting setting;
    private final IntSupplier bgColor;
    private int activeKnob = -1;

    public RangeRowWidget(int x, int y, int w, int h, Setting.RangeSetting setting,
                          BooleanSupplier labelActive, IntSupplier bgColor) {
        super(x, y, w, h, setting.getLabel(), labelActive);
        this.setting = setting;
        this.bgColor = bgColor;
    }

    private String formatted() {
        String unit = Format.unitFor(setting.getLabel(), setting.getMax());
        String lo = Format.number(setting.lo(), setting.getStep(), setting.getLabel(), setting.getMax());
        if (!unit.isEmpty() && lo.endsWith(unit)) {
            lo = lo.substring(0, lo.length() - unit.length());
        }
        return lo + "\u2013" + Format.number(setting.hi(), setting.getStep(), setting.getLabel(), setting.getMax());
    }

    private int badgeWidth(Font font) {
        return Math.max(48, Math.min(96, font.width(formatted()) + 12));
    }

    private int trackLeft() {
        return getX() + LABEL_ZONE;
    }

    private int trackRight(Font font) {
        return getX() + getWidth() - badgeWidth(font) - 8;
    }

    private double fractionOf(double v) {
        double range = setting.getMax() - setting.getMin();
        return range <= 0 ? 0 : (v - setting.getMin()) / range;
    }

    private void setKnobFromX(double mouseX, int knob) {
        Font font = font();
        int left = trackLeft();
        int right = Math.max(left + 1, trackRight(font));
        double frac = Math.max(0.0, Math.min(1.0, (mouseX - left) / (double) (right - left)));
        double v = setting.getMin() + frac * (setting.getMax() - setting.getMin());
        if (knob == 0) {
            setting.setLo(v);
        } else {
            setting.setHi(v);
        }
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        Font font = font();
        drawLabel(graphics, trackLeft() - getX() - 8);

        int left = trackLeft();
        int right = trackRight(font);
        int span = Math.max(0, right - left);
        int cy = getY() + getHeight() / 2;
        int loX = left + (int) Math.round(fractionOf(setting.lo()) * span);
        int hiX = left + (int) Math.round(fractionOf(setting.hi()) * span);

        Draw.roundRect(graphics, left, cy - 1, span, 3, 1, Theme.TRACK);
        if (hiX > loX) {
            graphics.fill(loX, cy - 1, hiX, cy + 2, Theme.INK);
        }
        int r = isHovered() ? 5 : 4;
        Draw.circle(graphics, loX, cy, r, Theme.INK);
        Draw.circle(graphics, loX, cy, 2, bgColor.getAsInt());
        Draw.circle(graphics, hiX, cy, r, Theme.INK);
        Draw.circle(graphics, hiX, cy, 2, bgColor.getAsInt());

        String text = formatted();
        int bw = badgeWidth(font);
        int bx = getX() + getWidth() - bw;
        int by = getY() + (getHeight() - BADGE_H) / 2;
        Draw.roundOutline(graphics, bx, by, bw, BADGE_H, Theme.R_BADGE, Theme.LINE, Theme.BADGE);
        Draw.textCentered(graphics, font, text, bx + bw / 2, by + (BADGE_H - Theme.TEXT_H) / 2, labelColor());
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0) {
            return;
        }
        Font font = font();
        int left = trackLeft();
        int span = Math.max(0, trackRight(font) - left);
        int loX = left + (int) Math.round(fractionOf(setting.lo()) * span);
        int hiX = left + (int) Math.round(fractionOf(setting.hi()) * span);
        activeKnob = Math.abs(event.x() - loX) <= Math.abs(event.x() - hiX) ? 0 : 1;
        setKnobFromX(event.x(), activeKnob);
    }

    @Override
    protected void onDrag(MouseButtonEvent event, double dragX, double dragY) {
        if (activeKnob >= 0) {
            setKnobFromX(event.x(), activeKnob);
        }
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        activeKnob = -1;
        onChange.run();
        return super.mouseReleased(event);
    }

    @Override
    public String hoverText() {
        return setting.getHelp();
    }
}
