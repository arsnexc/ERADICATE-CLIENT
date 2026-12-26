package io.eradicate.client.module;

import com.mojang.blaze3d.platform.InputConstants;
import io.eradicate.client.catalog.Category;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/** Owns the module registry: the generated catalogue, keybind registration and lookup. */
public final class ModuleManager {

    /** Controls-screen group every Eradicate bind appears under. */
    public static final KeyMapping.Category KEY_CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath("eradicate", "general"));

    /**
     * Modules enabled on first run (no saved config yet): the HUD widgets that
     * make the client visible, plus two combat modules so the default Combat
     * tab opens on live cards — the same seed as the web interface.
     */
    private static final Set<String> SEED_ENABLED = Set.of(
            "watermark", "module-list", "fps", "ping", "tps", "coordinates", "clock",
            "auto-totem", "aim-assist");

    private static final List<ClientModule> MODULES;
    private static final Map<String, ClientModule> BY_ID = new LinkedHashMap<>();

    static {
        List<ClientModule> built = Modules.all();
        for (ClientModule module : built) {
            BY_ID.put(module.getId(), module);
        }
        MODULES = List.copyOf(built);
    }

    private ModuleManager() {
    }

    public static List<ClientModule> modules() {
        return MODULES;
    }

    public static ClientModule byId(String id) {
        return id == null ? null : BY_ID.get(id.toLowerCase(Locale.ROOT));
    }

    public static boolean isEnabled(String id) {
        ClientModule module = byId(id);
        return module != null && module.isEnabled();
    }

    /** Applies the first-run enabled set. Config load runs after this and overrides it. */
    public static void applySeedDefaults() {
        for (String id : SEED_ENABLED) {
            ClientModule module = BY_ID.get(id);
            if (module != null) {
                module.setEnabled(true);
            }
        }
    }

    /** Modules in one category, optionally filtered by a case-insensitive name/description search. */
    public static List<ClientModule> inCategory(Category category, String query) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        List<ClientModule> out = new ArrayList<>();
        for (ClientModule module : MODULES) {
            if (module.getCategory() != category) {
                continue;
            }
            if (!q.isEmpty()
                    && !module.getName().toLowerCase(Locale.ROOT).contains(q)
                    && !module.getDescription().toLowerCase(Locale.ROOT).contains(q)) {
                continue;
            }
            out.add(module);
        }
        return out;
    }

    public static int countIn(Category category) {
        int count = 0;
        for (ClientModule module : MODULES) {
            if (module.getCategory() == category) {
                count++;
            }
        }
        return count;
    }

    /**
     * Creates one {@link KeyMapping} per module (its toggle bind) and one per
     * key-kind setting. All start unbound; vanilla persists the player's
     * choices in options.txt.
     */
    public static void registerKeybinds() {
        for (ClientModule module : MODULES) {
            String slug = module.getId().replace('-', '_');
            KeyMapping mapping = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                    "key.eradicate.toggle_" + slug,
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_UNKNOWN,
                    KEY_CATEGORY));
            module.setKeyMapping(mapping);

            int index = 0;
            for (Setting<?> setting : module.getSettings()) {
                if (setting instanceof Setting.KeySetting keySetting) {
                    int defaultCode = keySetting.getDefaultKeyCode();
                    KeyMapping keyMapping = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                            "key.eradicate." + slug + "_key_" + index,
                            InputConstants.Type.KEYSYM,
                            defaultCode >= 0 ? defaultCode : GLFW.GLFW_KEY_UNKNOWN,
                            KEY_CATEGORY));
                    keySetting.setKeyMapping(keyMapping);
                }
                index++;
            }
        }
    }

    public static void tickAll() {
        for (ClientModule module : MODULES) {
            module.tick();
        }
    }

    /** Dispatches the world-space render hook to every active sober module. */
    public static void renderAll(dev.sober.render.Render3D render3D) {
        for (ClientModule module : MODULES) {
            if (module instanceof dev.sober.module.Module sober && sober.isActive()) {
                sober.onRender(render3D);
            }
        }
    }
}
