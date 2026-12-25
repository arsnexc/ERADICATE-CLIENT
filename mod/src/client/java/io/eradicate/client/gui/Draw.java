package io.eradicate.client.gui;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/**
 * Flat drawing primitives for the redesigned UI. The 26.2 extractor has no
 * rounded fills, so rounded corners are built row-by-row (each row gets the
 * corner cut the circle equation dictates) and outlines are drawn as a
 * border-coloured shape with a fill-coloured shape inset by one pixel.
 * Scissoring is deliberately never used (it has crash history on 26.x).
 */
public final class Draw {

    private Draw() {
    }

    public static void roundRect(GuiGraphicsExtractor g, int x, int y, int w, int h, int r, int color) {
        if (w <= 0 || h <= 0) {
            return;
        }
        r = Math.max(0, Math.min(r, Math.min(w, h) / 2));
        if (r == 0) {
            g.fill(x, y, x + w, y + h, color);
            return;
        }
        for (int dy = 0; dy < h; dy++) {
            int d = Math.min(dy, h - 1 - dy);
            int cut = 0;
            if (d < r) {
                double rr = r - d - 0.5;
                double inset = Math.sqrt(Math.max(0.0, (double) r * r - rr * rr));
                cut = (int) Math.ceil(r - inset);
            }
            g.fill(x + cut, y + dy, x + w - cut, y + dy + 1, color);
        }
    }

    /** Border-coloured rounded rect with the fill inset by one pixel. */
    public static void roundOutline(GuiGraphicsExtractor g, int x, int y, int w, int h, int r, int border, int fill) {
        roundRect(g, x, y, w, h, r, border);
        if (w > 2 && h > 2) {
            roundRect(g, x + 1, y + 1, w - 2, h - 2, Math.max(0, r - 1), fill);
        }
    }

    public static void pill(GuiGraphicsExtractor g, int x, int y, int w, int h, int color) {
        roundRect(g, x, y, w, h, h / 2, color);
    }

    /** Filled circle of radius r around (cx, cy); spans (2r+1) x (2r+1). */
    public static void circle(GuiGraphicsExtractor g, int cx, int cy, int r, int color) {
        if (r < 0) {
            return;
        }
        for (int dy = -r; dy <= r; dy++) {
            int half = (int) Math.floor(Math.sqrt(Math.max(0, r * r - dy * dy)));
            g.fill(cx - half, cy + dy, cx + half + 1, cy + dy + 1, color);
        }
    }

    /** 1px axis-aligned rectangle outline. */
    public static void rectOutline(GuiGraphicsExtractor g, int x, int y, int w, int h, int color) {
        if (w <= 0 || h <= 0) {
            return;
        }
        g.fill(x, y, x + w, y + 1, color);
        g.fill(x, y + h - 1, x + w, y + h, color);
        g.fill(x, y, x + 1, y + h, color);
        g.fill(x + w - 1, y, x + w, y + h, color);
    }

    /** Thick straight line between two points, drawn as sampled square stamps. */
    public static void line(GuiGraphicsExtractor g, int x1, int y1, int x2, int y2, int t, int color) {
        int steps = Math.max(Math.abs(x2 - x1), Math.abs(y2 - y1));
        if (steps == 0) {
            g.fill(x1, y1, x1 + t, y1 + t, color);
            return;
        }
        int off = t / 2;
        for (int i = 0; i <= steps; i++) {
            int px = x1 + (x2 - x1) * i / steps - off;
            int py = y1 + (y2 - y1) * i / steps - off;
            g.fill(px, py, px + t, py + t, color);
        }
    }

    // ---- text helpers (the vanilla font is 9px tall) ----

    public static void text(GuiGraphicsExtractor g, Font font, String s, int x, int y, int color) {
        g.text(font, s, x, y, color, false);
    }

    public static void textShadow(GuiGraphicsExtractor g, Font font, String s, int x, int y, int color) {
        g.text(font, s, x, y, color, true);
    }

    public static void textCentered(GuiGraphicsExtractor g, Font font, String s, int cx, int y, int color) {
        g.text(font, s, cx - font.width(s) / 2, y, color, false);
    }

    public static void textRight(GuiGraphicsExtractor g, Font font, String s, int rightX, int y, int color) {
        g.text(font, s, rightX - font.width(s), y, color, false);
    }

    /** Truncates with an ellipsis so the result fits maxWidth pixels. */
    public static String trunc(Font font, String s, int maxWidth) {
        if (s == null || maxWidth <= 0) {
            return "";
        }
        if (font.width(s) <= maxWidth) {
            return s;
        }
        String ellipsis = "\u2026";
        int room = maxWidth - font.width(ellipsis);
        if (room <= 0) {
            return "";
        }
        int end = s.length();
        while (end > 0 && font.width(s.substring(0, end)) > room) {
            end--;
        }
        return s.substring(0, end) + ellipsis;
    }

    /** A centred small-caps-feeling label: text drawn twice 1px apart reads as faux-bold. */
    public static void textFakeBold(GuiGraphicsExtractor g, Font font, String s, int x, int y, int color) {
        g.text(font, s, x, y, color, false);
        g.text(font, s, x + 1, y, color, false);
    }

    // ---- rail glyphs (drawn, so no font coverage risk) ----

    public enum Glyph {
        SWORDS, WIND, EYE, GRID, SERVER, SLIDERS, CLOSE
    }

    /** Draws a rail glyph centred on (cx, cy); s is the half-size in pixels. */
    public static void glyph(GuiGraphicsExtractor g, Glyph kind, int cx, int cy, int s, int color) {
        switch (kind) {
            case SWORDS -> {
                line(g, cx - s, cy - s, cx + s, cy + s, 2, color);
                line(g, cx + s, cy - s, cx - s, cy + s, 2, color);
                g.fill(cx - s - 1, cy + s - 3, cx - s + 3, cy + s - 2, color);
                g.fill(cx + s - 2, cy + s - 3, cx + s + 2, cy + s - 2, color);
            }
            case WIND -> {
                int[] widths = {s * 2, (s * 2) - 4, (s * 2) - 2};
                for (int i = 0; i < 3; i++) {
                    int y = cy - s + 2 + i * (s - 1);
                    int x1 = cx - s;
                    int x2 = x1 + widths[i];
                    line(g, x1, y, x2, y, 2, color);
                    line(g, x2, y, x2, y + 3, 2, color);
                }
            }
            case EYE -> {
                int rx = s;
                int ry = Math.max(2, s * 2 / 3);
                for (int i = 0; i <= 24; i++) {
                    double a = (i / 24.0) * Math.PI * 2.0;
                    int px = cx + (int) Math.round(Math.cos(a) * rx);
                    int py = cy + (int) Math.round(Math.sin(a) * ry);
                    g.fill(px - 1, py - 1, px + 1, py + 1, color);
                }
                circle(g, cx, cy, 2, color);
            }
            case GRID -> {
                int cell = s - 1;
                int gap = 3;
                int x0 = cx - cell - gap / 2;
                int y0 = cy - cell - gap / 2;
                for (int r = 0; r < 2; r++) {
                    for (int c = 0; c < 2; c++) {
                        g.fill(x0 + c * (cell + gap), y0 + r * (cell + gap),
                                x0 + c * (cell + gap) + cell, y0 + r * (cell + gap) + cell, color);
                    }
                }
            }
            case SERVER -> {
                int w = s * 2;
                int boxH = 5;
                int gap = 3;
                int y = cy - (boxH * 3 + gap * 2) / 2;
                for (int i = 0; i < 3; i++) {
                    rectOutline(g, cx - s, y + i * (boxH + gap), w, boxH, color);
                    g.fill(cx - s + 3, y + i * (boxH + gap) + 2, cx - s + 5, y + i * (boxH + gap) + 3, color);
                }
            }
            case SLIDERS -> {
                int[] knobAt = {cx - 3, cx + 4, cx - 1};
                for (int i = 0; i < 3; i++) {
                    int y = cy - s + 2 + i * (s - 1);
                    line(g, cx - s, y, cx + s, y, 2, color);
                    g.fill(knobAt[i] - 2, y - 2, knobAt[i] + 3, y + 3, color);
                }
            }
            case CLOSE -> {
                line(g, cx - s + 2, cy - s + 2, cx + s - 2, cy + s - 2, 2, color);
                line(g, cx + s - 2, cy - s + 2, cx - s + 2, cy + s - 2, 2, color);
            }
        }
    }
}
