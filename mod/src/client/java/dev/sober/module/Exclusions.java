package dev.sober.module;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Retired-module blocklist from the original client: classes under
 * {@code dev.sober.modules.} whose simple name is in {@link #names} are
 * never added to the registry and can never be enabled (they are kept in
 * {@link #retired} for lookup instead).
 */
public final class Exclusions {

    static final Set<String> names = Set.of(
            "UnshadedBlocks", "RealisticWater", "RenderDistanceToggle", "McLaren",
            "MainMenu", "ActivityInspector", "AmethystBypass", "BedrockVoidESP",
            "BlockEntityESP", "SkeletonESP", "SuspiciousESP", "JetSki", "AntiTrap");

    static final Map<Class<?>, Module> retired = new HashMap<>();

    private Exclusions() {
    }

    static boolean blocked(Module module) {
        String className = module.getClass().getName();
        String prefix = "dev.sober.modules.";
        return className.startsWith(prefix) && names.contains(className.substring(prefix.length()));
    }

    static boolean add(List<Module> list, Module module) {
        if (!blocked(module)) {
            return list.add(module);
        }
        retired.put(module.getClass(), module);
        return false;
    }

    static Module lookup(Class<?> type) {
        return retired.get(type);
    }

    static boolean allow(boolean want, Module module) {
        return want && !blocked(module);
    }
}
