package io.eradicate.client.gui.widget;

import io.eradicate.client.gui.Draw;
import io.eradicate.client.gui.Theme;
import io.eradicate.client.module.Setting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.MouseButtonEvent;

import java.util.function.BooleanSupplier;

/**
 * A toggle row: thin pill switch on the right — white track with a black
 * thumb when on, dark track with a grey thumb when off — exactly the
 * measured web switch.
 */
public final class SwitchRowWidget extends RowWidget {

    private static final int PILL_W = 34;
    private static final int PILL_H = 18;

    private final Setting.BooleanSetting setting;

    public SwitchRowWidget(int x, int y, int w, int h, Setting.BooleanSetting setting,
                           BooleanSupplier labelActive) {
        super(x, y, w, h, setting.getLabel(), labelActive);
        this.setting = setting;
    }

    private int pillX() {
        return getX() + getWidth() - PILL_W - 2;
    }

    private int pillY() {
        return getY() + (getHeight() - PILL_H) / 2;
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        drawLabel(graphics, pillX() - getX() - 10);
        boolean on = setting.get();
        int px = pillX();
        int py = pillY();
        Draw.pill(graphics, px, py, PILL_W, PILL_H, on ? Theme.INK : Theme.TRACK);
        int r = 5;
        int cx = on ? px + PILL_W - 4 - r : px + 4 + r;
        Draw.circle(graphics, cx, py + PILL_H / 2, r, on ? Theme.ON_ACCENT : Theme.THUMB_OFF);
        if (isHovered()) {
            Draw.pill(graphics, px, py, PILL_W, PILL_H, Theme.HOVER);
        }
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0) {
            return;
        }
        double mx = event.x();
        double my = event.y();
        if (mx >= pillX() - 4 && mx <= pillX() + PILL_W + 4
                && my >= pillY() - 3 && my <= pillY() + PILL_H + 3) {
            setting.set(!setting.get());
            onChange.run();
        }
    }

    @Override
    public String hoverText() {
        return setting.getHelp();
    }
}
