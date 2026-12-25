package io.eradicate.client.gui.widget;

import io.eradicate.client.gui.Draw;
import io.eradicate.client.gui.Theme;
import io.eradicate.client.module.Setting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * The colour preset strip that opens under a colour row (the in-game
 * counterpart of the web swatch popover): preset chips on the left, the
 * current chip ringed, click to apply — applying closes the strip. Exact
 * hex typing lives in the field the screen places beside this strip.
 */
public final class PaletteWidget extends AbstractWidget {

    public static final List<String> PRESETS = List.of(
            "#ffffff", "#d0d0d0", "#8a8a8a", "#5a5a5a", "#262626", "#000000",
            "#ff5555", "#ffaa3c", "#55ff55", "#55ffff", "#5555ff", "#b08cf0", "#ff55ff");

    private static final int CHIP = 14;
    private static final int GAP = 3;

    private final Setting.ColorSetting setting;
    private final Runnable onPicked;

    public PaletteWidget(int x, int y, int w, int h, Setting.ColorSetting setting, Runnable onPicked) {
        super(x, y, w, h, Component.literal("Colour presets"));
        this.setting = setting;
        this.onPicked = onPicked;
    }

    public static int stripWidth() {
        return PRESETS.size() * CHIP + (PRESETS.size() - 1) * GAP;
    }

    private int chipX(int i) {
        return getX() + i * (CHIP + GAP);
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        int cy = getY() + (getHeight() - CHIP) / 2;
        String current = setting.get();
        for (int i = 0; i < PRESETS.size(); i++) {
            String hex = PRESETS.get(i);
            int argb = 0xFF000000 | Integer.parseInt(hex.substring(1), 16);
            int x = chipX(i);
            Draw.roundRect(graphics, x, cy, CHIP, CHIP, 4, argb);
            Draw.rectOutline(graphics, x, cy, CHIP, CHIP, Theme.LINE);
            if (hex.equalsIgnoreCase(current)) {
                Draw.rectOutline(graphics, x - 2, cy - 2, CHIP + 4, CHIP + 4, Theme.INK);
            }
        }
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0) {
            return;
        }
        double mx = event.x();
        double my = event.y();
        int cy = getY() + (getHeight() - CHIP) / 2;
        if (my < cy - 2 || my > cy + CHIP + 2) {
            return;
        }
        for (int i = 0; i < PRESETS.size(); i++) {
            int x = chipX(i);
            if (mx >= x - 1 && mx <= x + CHIP + 1) {
                setting.setHex(PRESETS.get(i));
                onPicked.run();
                return;
            }
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
        output.add(NarratedElementType.TITLE, getMessage());
    }
}
