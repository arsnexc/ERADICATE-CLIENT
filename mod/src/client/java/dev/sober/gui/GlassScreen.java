package dev.sober.gui;

/**
 * Holder for the glass menu screen's options enum. The screen itself lives in
 * the shared GUI ({@code EradiGuiScreen}); this port only needs the
 * {@link Open} mode the Click GUI settings reference.
 */
public final class GlassScreen {

    private GlassScreen() {
    }

    /** How a module's settings open from the menu. */
    public enum Open {
        INLINE,
        SIDE,
        POPOVER,
        PAGE
    }
}
