package io.eradicate.client.module;

import io.eradicate.client.catalog.Category;
import net.minecraft.client.KeyMapping;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * One catalogue module: identity, description, enabled state, its settings
 * and its keybind. Instances are created by the generated
 * the module registry (Modules).
 */
public class ClientModule {

    private final String id;
    private final String name;
    private final Category category;
    private final String description;
    private final List<Setting<?>> settings;
    private boolean enabled;
    private KeyMapping keyMapping;

    public ClientModule(String id, String name, String categoryId, String description, List<Setting<?>> settings) {
        this.id = id;
        this.name = name;
        this.category = Category.fromId(categoryId);
        this.description = description == null ? "" : description;
        this.settings = settings == null ? new ArrayList<>() : new ArrayList<>(settings);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public List<Setting<?>> getSettings() {
        return Collections.unmodifiableList(settings);
    }

    public void addSetting(Setting<?> setting) {
        settings.add(setting);
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void toggle() {
        this.enabled = !this.enabled;
    }

    public KeyMapping getKeyMapping() {
        return keyMapping;
    }

    public void setKeyMapping(KeyMapping keyMapping) {
        this.keyMapping = keyMapping;
    }

    /**
     * Per-tick hook, called by {@link ModuleManager#tickAll()}. This build
     * ships the redesigned UI shell (ClickGUI, keybinds, HUD widgets and
     * config persistence); individual module behaviour hooks in here as
     * they are ported.
     */
    public void tick() {
    }
}
