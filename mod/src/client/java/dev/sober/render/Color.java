package dev.sober.render;

/**
 * RGBA colour value used across the ported GUI code, packed as ARGB ints at
 * the borders. Components are clamped to 0..255 on construction.
 */
public record Color(int r, int g, int b, int a) {

    public Color {
        r = clamp(r);
        g = clamp(g);
        b = clamp(b);
        a = clamp(a);
    }

    private static int clamp(int v) {
        return v < 0 ? 0 : Math.min(v, 255);
    }

    /** Packed ARGB ({@code 0xAARRGGBB}). */
    public int packed() {
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    public int argb() {
        return packed();
    }

    public static Color fromPacked(int argb) {
        return new Color((argb >> 16) & 255, (argb >> 8) & 255, argb & 255, (argb >>> 24) & 255);
    }

    public java.awt.Color toAwt() {
        return new java.awt.Color(r, g, b, a);
    }

    public static Color fromAwt(java.awt.Color color) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }
}
