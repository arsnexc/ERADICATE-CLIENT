package io.eradicate.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.eradicate.client.module.ClientModule;
import io.eradicate.client.module.ModuleManager;
import io.eradicate.client.module.Setting;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Persists every module's enabled state and setting values to
 * {@code config/eradicate-client.json} as
 * {@code {moduleId: {enabled, settings: {label: value}}}}. Keybinds are not
 * stored here: they live on {@code KeyMapping}s and vanilla persists those
 * in options.txt. Storage is hand-shaped JSON (not a reflected POJO), so a
 * new setting never requires touching this class.
 */
public final class ConfigManager {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String FILE_NAME = "eradicate-client.json";

    private ConfigManager() {
    }

    private static Path configPath() {
        return FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
    }

    public static void load() {
        Path path = configPath();
        if (!Files.exists(path)) {
            return;
        }

        JsonObject root;
        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            JsonElement parsed = JsonParser.parseReader(reader);
            if (parsed == null || !parsed.isJsonObject()) {
                return;
            }
            root = parsed.getAsJsonObject();
        } catch (IOException | RuntimeException e) {
            System.err.println("[eradicate] Failed to read " + FILE_NAME + ", keeping defaults: " + e);
            return;
        }

        for (ClientModule module : ModuleManager.modules()) {
            if (!root.has(module.getId()) || !root.get(module.getId()).isJsonObject()) {
                continue;
            }
            JsonObject moduleObj = root.getAsJsonObject(module.getId());

            if (moduleObj.has("enabled") && moduleObj.get("enabled").isJsonPrimitive()) {
                try {
                    boolean enabled = moduleObj.get("enabled").getAsBoolean();
                    if (module instanceof dev.sober.module.Module soberModule) {
                        soberModule.setEnabledSilently(enabled);
                    } else {
                        module.setEnabled(enabled);
                    }
                } catch (RuntimeException ignored) {
                    // Keep the seed/default state for malformed entries.
                }
            }

            if (!moduleObj.has("settings") || !moduleObj.get("settings").isJsonObject()) {
                continue;
            }
            JsonObject settingsObj = moduleObj.getAsJsonObject("settings");
            for (Setting<?> setting : module.getSettings()) {
                if (!settingsObj.has(setting.getLabel())) {
                    continue;
                }
                JsonElement raw = settingsObj.get(setting.getLabel());
                try {
                    if (setting instanceof Setting.BooleanSetting booleanSetting && raw.isJsonPrimitive()) {
                        booleanSetting.set(raw.getAsBoolean());
                    } else if (setting instanceof Setting.DoubleSetting doubleSetting && raw.isJsonPrimitive()) {
                        doubleSetting.set(raw.getAsDouble());
                    } else if (setting instanceof Setting.RangeSetting rangeSetting && raw.isJsonArray()) {
                        JsonArray pair = raw.getAsJsonArray();
                        if (pair.size() >= 2) {
                            rangeSetting.set(new double[]{pair.get(0).getAsDouble(), pair.get(1).getAsDouble()});
                        }
                    } else if (setting instanceof Setting.EnumSetting enumSetting && raw.isJsonPrimitive()) {
                        enumSetting.set(raw.getAsString());
                    } else if (setting instanceof Setting.ColorSetting colorSetting && raw.isJsonPrimitive()) {
                        colorSetting.setHex(raw.getAsString());
                    } else if (setting instanceof Setting.TextSetting textSetting && raw.isJsonPrimitive()) {
                        textSetting.set(raw.getAsString());
                    }
                    // KeySetting values are display labels only; the binding
                    // itself is restored from vanilla's options by KeyMapping.
                } catch (RuntimeException ignored) {
                    // Keep the catalogue default for malformed entries.
                }
            }
        }
    }

    public static void save() {
        JsonObject root = new JsonObject();
        for (ClientModule module : ModuleManager.modules()) {
            JsonObject moduleObj = new JsonObject();
            moduleObj.addProperty("enabled", module.isEnabled());

            JsonObject settingsObj = new JsonObject();
            for (Setting<?> setting : module.getSettings()) {
                String label = setting.getLabel();
                if (setting instanceof Setting.BooleanSetting booleanSetting) {
                    settingsObj.addProperty(label, booleanSetting.get());
                } else if (setting instanceof Setting.DoubleSetting doubleSetting) {
                    settingsObj.addProperty(label, doubleSetting.get());
                } else if (setting instanceof Setting.RangeSetting rangeSetting) {
                    JsonArray pair = new JsonArray();
                    pair.add(rangeSetting.lo());
                    pair.add(rangeSetting.hi());
                    settingsObj.add(label, pair);
                } else if (setting instanceof Setting.EnumSetting enumSetting) {
                    settingsObj.addProperty(label, enumSetting.get());
                } else if (setting instanceof Setting.ColorSetting colorSetting) {
                    settingsObj.addProperty(label, colorSetting.get());
                } else if (setting instanceof Setting.TextSetting textSetting) {
                    settingsObj.addProperty(label, textSetting.get());
                }
            }
            moduleObj.add("settings", settingsObj);
            root.add(module.getId(), moduleObj);
        }

        Path path = configPath();
        try (Writer writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            GSON.toJson(root, writer);
        } catch (IOException e) {
            System.err.println("[eradicate] Failed to save " + FILE_NAME + ": " + e);
        }
    }
}
