package io.eradicate.client.gui.widget;

import io.eradicate.client.gui.Draw;
import io.eradicate.client.gui.Theme;
import io.eradicate.client.module.ClientModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/**
 * A module card: the measured web card anatomy — name (white when on, dimmed
 * when off), a one-line dimmed description, the pill switch at the top right
 * and a small chevron under it that expands the settings. Clicking the card
 * or its switch toggles the module; the chevron (or right-click) expands.
 * The card shell uses the sharper module radius, not the chrome radius.
 */
public final class CardWidget extends AbstractWidget {

    public static final int HEADER_H = 42;
    private static final int PAD = 10;
    private static final int SWITCH_W = 34;
    private static final int SWITCH_H = 18;

    private final ClientModule module;
    private final boolean expanded;
    private final Runnable onToggleModule;
    private final Runnable onToggleExpand;

    public CardWidget(int x, int y, int w, int h, ClientModule module, boolean expanded,
                      Runnable onToggleModule, Runnable onToggleExpand) {
        super(x, y, w, h, Component.literal(module.getName()));
        this.module = module;
        this.expanded = expanded;
        this.onToggleModule = onToggleModule;
        this.onToggleExpand = onToggleExpand;
    }

    public ClientModule getModule() {
        return module;
    }

    private int switchX() {
        return getX() + getWidth() - PAD - SWITCH_W;
    }

    private int switchY() {
        return getY() + 7;
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        Font font = Minecraft.getInstance().font;
        boolean on = module.isEnabled();
        int fill = on ? Theme.CARD_ON : Theme.CARD;
        int border = isHovered() ? Theme.LINE_2 : Theme.CARD_LINE;
        Draw.roundOutline(graphics, getX(), getY(), getWidth(), getHeight(), Theme.R_CARD, border, fill);

        int textRoom = getWidth() - PAD * 2 - SWITCH_W - 12;
        String name = Draw.trunc(font, module.getName(), textRoom);
        Draw.text(graphics, font, name, getX() + PAD, getY() + 8, on ? Theme.INK : Theme.INK_3);
        String desc = Draw.trunc(font, module.getDescription(), getWidth() - PAD * 2 - 16);
        Draw.text(graphics, font, desc, getX() + PAD, getY() + 23, Theme.INK_4);

        int sx = switchX();
        int sy = switchY();
        Draw.pill(graphics, sx, sy, SWITCH_W, SWITCH_H, on ? Theme.INK : Theme.TRACK);
        int r = 5;
        int cx = on ? sx + SWITCH_W - 4 - r : sx + 4 + r;
        Draw.circle(graphics, cx, sy + SWITCH_H / 2, r, on ? Theme.ON_ACCENT : Theme.THUMB_OFF);

        String chevron = expanded ? "\u25B4" : "\u25BE";
        Draw.textRight(graphics, font, chevron, getX() + getWidth() - PAD - 1, getY() + 29, Theme.INK_4);
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        double mx = event.x();
        double my = event.y();
        if (event.button() == 1) {
            onToggleExpand.run();
            return;
        }
        if (event.button() != 0) {
            return;
        }
        // Chevron zone under the switch expands/collapses.
        if (mx >= getX() + getWidth() - 30 && my >= getY() + 24 && my <= getY() + HEADER_H) {
            onToggleExpand.run();
            return;
        }
        // Everywhere else on the card toggles the module.
        onToggleModule.run();
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
        output.add(NarratedElementType.TITLE, getMessage());
    }
}
