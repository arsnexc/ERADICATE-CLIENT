package dev.sober.modules.sc;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.IntSetting;

/**
 * Base for the glass HUD widget modules: layout anchor state (edge position,
 * scale, corner flags) persisted by the original HUD editor, plus the shared
 * "Style" group with the liquid-glass strength setting.
 */
public abstract class ScWidget extends Module {

    float edgeX;
    float edgeY;
    float scale;
    boolean right;
    boolean bottom;
    boolean placed;
    float w;
    float h;
    public final int defaultX;
    public final int defaultY;
    public final boolean defaultRight;
    public final boolean defaultBottom;
    protected IntSetting glass;

    protected ScWidget(String name, String description, int defaultX, int defaultY,
                       boolean defaultRight, boolean defaultBottom) {
        this(name, description, Category.CLIENT, defaultX, defaultY, defaultRight, defaultBottom);
    }

    protected ScWidget(String name, String description, Category category, int defaultX, int defaultY,
                       boolean defaultRight, boolean defaultBottom) {
        super(name, description, category);
        this.scale = 1.0f;
        this.defaultX = defaultX;
        this.defaultY = defaultY;
        this.defaultRight = defaultRight;
        this.defaultBottom = defaultBottom;
    }

    protected final void style() {
        group("Style");
        glass = add(new IntSetting("Glass", "How strong the liquid glass is, in percent.", 90, 10, 100));
    }

    float glassStrength() {
        if (glass == null) {
            return 0.9f;
        }
        return glass.intValue() / 100.0f;
    }

    void resetLayout() {
        edgeX = defaultX;
        edgeY = defaultY;
        right = defaultRight;
        bottom = defaultBottom;
        scale = 1.0f;
        placed = true;
    }

    @Override
    public boolean showInHud() {
        return false;
    }
}
