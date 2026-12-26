package dev.sober.module;

import dev.sober.gui.Notifications;
import dev.sober.render.Render3D;
import dev.sober.util.Chat;
import io.eradicate.client.module.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;

import java.util.List;
import java.util.Locale;

/**
 * The original client's module base class, rebuilt on the redesigned UI's
 * module model: same constructor shape (name, description, category), the
 * same {@code add(...)} / {@code group(...)} setting registration, the same
 * lifecycle hooks (onEnable/onDisable/onTick/onRender/onChunkLoad/
 * onBlockUpdate/onGameLeft/onEntitySpawn), exclusions gating and toggle
 * notifications. The GUI-facing state (enabled flag, settings list,
 * keybind) lives in the shared {@link io.eradicate.client.module.ClientModule}
 * base so the ClickGUI, HUD and config work unchanged.
 */
public abstract class Module extends io.eradicate.client.module.ClientModule {

    protected static Minecraft mc;

    private final Category soberCategory;
    private String currentGroup = "General";
    private long enabledAt;
    private int key = -1;

    static {
        mc = Minecraft.getInstance();
    }

    protected Module(String name, String description, Category category) {
        this(slug(name), name, description, category);
    }

    /** For the handful of modules whose catalogue id is not the name slug. */
    protected Module(String id, String name, String description, Category category) {
        super(id, name, category.toOurs().id(), description, List.of());
        this.soberCategory = category;
    }

    /** Catalogue id for a module name: lowercase, runs of non-alphanumerics collapsed to '-'. */
    static String slug(String name) {
        String s = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "-");
        s = s.replaceAll("^-+", "").replaceAll("-+$", "");
        return s.replaceAll("-+", "-");
    }

    public static void bindClient() {
        if (mc == null) {
            mc = Minecraft.getInstance();
        }
    }

    protected void group(String group) {
        this.currentGroup = group;
    }

    /** Registers a setting under the current group and returns it for fluent chaining. */
    protected <S extends Setting<?>> S add(S setting) {
        setting.setSection(currentGroup);
        addSetting(setting);
        return setting;
    }

    public Category getSoberCategory() {
        return soberCategory;
    }

    public boolean isActive() {
        return Exclusions.allow(isEnabled(), this);
    }

    @Override
    public void toggle() {
        setEnabled(!isEnabled());
    }

    @Override
    public void setEnabled(boolean want) {
        boolean allowed = Exclusions.allow(want, this);
        if (isEnabled() == allowed) {
            return;
        }
        super.setEnabled(allowed);
        if (allowed) {
            enabledAt = System.currentTimeMillis();
            onEnable();
        } else {
            onDisable();
        }
        Notifications.toggled(this);
    }

    /** Sets the flag without hooks or notifications (config load path). */
    public void setEnabledSilently(boolean want) {
        super.setEnabled(Exclusions.allow(want, this));
    }

    /** Ease-out cubic progress since enable, over 600ms. */
    public float fadeIn() {
        float f = Math.min(1.0f, (System.currentTimeMillis() - enabledAt) / 600.0f);
        float inv = 1.0f - f;
        return 1.0f - inv * inv * inv;
    }

    public int getKey() {
        return key;
    }

    public void setKey(int key) {
        this.key = key;
    }

    public String getInfoString() {
        return null;
    }

    public boolean showInHud() {
        return true;
    }

    public boolean bindable() {
        return true;
    }

    // ------------------------------------------------------------------ hooks

    public void onEnable() {
    }

    public void onDisable() {
    }

    public void onTick() {
    }

    public void onRender(Render3D render3D) {
    }

    public void onChunkLoad(LevelChunk chunk) {
    }

    public void onBlockUpdate(BlockPos pos, BlockState oldState, BlockState newState) {
    }

    public void onGameLeft() {
    }

    public boolean onEntitySpawn(Entity entity) {
        return false;
    }

    /** ClientModule tick entry: only active modules tick. */
    @Override
    public final void tick() {
        if (isActive()) {
            onTick();
        }
    }

    // ------------------------------------------------------------------ chat

    protected final void info(String format, Object... args) {
        Chat.info(getName(), String.format(format, args));
    }

    protected final void warning(String format, Object... args) {
        Chat.warning(getName(), String.format(format, args));
    }

    protected final void error(String format, Object... args) {
        Chat.error(getName(), String.format(format, args));
    }

    /** Registers a lite setting's built GUI setting (BusModule-style). */
    public final <T extends dev.sober.setting.lite.LiteSetting> T addSetting(String id, T setting) {
        add(setting.build());
        return setting;
    }

    public final <T extends dev.sober.setting.lite.LiteSetting> T addSetting(T setting) {
        return addSetting(setting.name(), setting);
    }
}
