package io.eradicate.client.module;

import java.util.ArrayList;
import java.util.List;

/**
 * Registry of the ported module classes, in the original client's
 * registration order (catalogue order). Each entry is a real module class
 * reconstructed from the client — settings, defaults and behaviour come
 * from the class itself. {@code tools/modgen.py} reports parity between
 * this registry and {@code ui/src/data/modules.json}.
 */
public final class Modules {

    private Modules() {
    }

    public static List<ClientModule> all() {
        List<ClientModule> out = new ArrayList<>();
        out.add(new dev.sober.modules.AutoTool());
        return out;
    }
}
