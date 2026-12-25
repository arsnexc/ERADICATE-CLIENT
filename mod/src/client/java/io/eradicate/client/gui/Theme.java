package io.eradicate.client.gui;

/**
 * The redesigned ClickGUI palette and geometry, ported 1:1 from the web
 * interface tokens (ui/src/styles/tokens.css): near-black surfaces only,
 * hierarchy carried by ink level, white as the only accent. Module cards
 * use the sharper {@link #R_CARD} radius; chrome uses {@link #R_CHROME}.
 */
public final class Theme {

    private Theme() {
    }

    // Surfaces (measured greys from the reference UI)
    public static final int BG = 0xFF0E0E0E;
    public static final int PANEL = 0xFF111111;
    public static final int CARD = 0xFF121212;
    public static final int CARD_ON = 0xFF131313;
    public static final int CARD_HI = 0xFF151515;
    public static final int FIELD = 0xFF181818;
    public static final int BADGE = 0xFF131313;
    public static final int TRACK = 0xFF272727;
    public static final int THUMB_OFF = 0xFF5A5A5A;
    public static final int LINE = 0xFF1D1D1D;
    public static final int LINE_2 = 0xFF2A2A2A;
    public static final int HAIR = 0xFF1A1A1A;
    public static final int CARD_LINE = 0xFF161616;

    // Ink ramp
    public static final int INK = 0xFFFFFFFF;
    public static final int INK_2 = 0xFFD0D0D0;
    public static final int INK_3 = 0xFF8A8A8A;
    public static final int INK_4 = 0xFF5A5A5A;
    public static final int ON_ACCENT = 0xFF000000;

    // Overlays
    public static final int SCREEN_DIM = 0xB3080808;
    public static final int HOVER = 0x14FFFFFF;

    // Geometry (game pixels; the web values at the same panel scale)
    public static final int R_CHROME = 8;
    public static final int R_CARD = 6;
    public static final int R_FIELD = 5;
    public static final int R_BADGE = 4;
    public static final int TEXT_H = 9; // vanilla font line height
}
