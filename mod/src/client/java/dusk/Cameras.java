package dusk;

import dev.sober.module.Module;
import dev.sober.modules.Freecam;
import dev.sober.modules.Freelook;
import net.minecraft.client.Minecraft;

/**
 * Registry for the two camera modules (Freelook and Freecam). Enabling one
 * cleanly exits the other, and the per-tick cleanup disables both when the
 * world unloads. Keybind toggling goes through the shared keybind system;
 * the original additionally polled raw keys here, which the port does not
 * duplicate (it would double-toggle).
 */
public final class Cameras {

    private static Freelook look;
    private static Freecam fly;

    private Cameras() {
    }

    public static Freelook look() {
        if (look == null) {
            look = new Freelook();
        }
        return look;
    }

    public static Freecam fly() {
        if (fly == null) {
            fly = new Freecam();
        }
        return fly;
    }

    /** Returns the singleton module instance matching the given class. */
    public static Module lookup(Class<?> clazz) {
        return clazz == Freelook.class ? look() : fly();
    }

    /** Enabling one camera module exits the other. */
    public static void exclusive(Module module) {
        if (module == fly()) {
            look().onGameLeft();
        } else if (fly().isActive()) {
            fly().onGameLeft();
        }
    }

    /** Per-tick cleanup: leaving the world disables both camera modes. */
    public static void tick(Minecraft mc) {
        if (mc.player != null && mc.level != null) {
            return;
        }
        if (fly().isActive()) {
            fly().onGameLeft();
        }
        if (look().isActive() || look().exiting()) {
            look().onGameLeft();
        }
    }
}
