package dev.sober.combat;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.Entity;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

/**
 * Combat macro dispatcher/registry. Modules self-register into
 * {@link #modules} on construction; {@link #fire} fans an event out to the
 * active, allowed modules and reports whether any cancelled it. The
 * original also persisted combat settings to its own file and drove ticks
 * from the client tick event — here the shared config and the SoberModule
 * bridges cover both.
 */
public final class Combat {

    public static final List<SoberModule> modules = new ArrayList<>();

    private Combat() {
    }

    @SuppressWarnings("unchecked")
    public static <T extends SoberModule> T find(Class<T> type) {
        for (SoberModule module : modules) {
            if (type.isInstance(module)) {
                return type.cast(module);
            }
        }
        return null;
    }

    public static boolean standing() {
        StaticHitBoxesModule module = find(StaticHitBoxesModule.class);
        return module != null && module.isEnabled();
    }

    public static boolean optimize() {
        CrystalOptimizerModule module = find(CrystalOptimizerModule.class);
        return module != null && module.isEnabled();
    }

    public static void margin(Entity entity, CallbackInfoReturnable<?> callback) {
        HitBoxModule module = find(HitBoxModule.class);
        if (module == null || !module.isEnabled()) {
            return;
        }
        Action action = new Action();
        action.entity = entity;
        action.callback = callback;
        module.margin(action);
    }

    public static boolean pressed(int code) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.gui.screen() != null || code < 0) {
            return false;
        }
        if (code >= 1000) {
            return GLFW.glfwGetMouseButton(mc.getWindow().handle(), code - 1000) == GLFW.GLFW_PRESS;
        }
        if (code < 8) {
            return GLFW.glfwGetMouseButton(mc.getWindow().handle(), code) == GLFW.GLFW_PRESS;
        }
        return GLFW.glfwGetKey(mc.getWindow().handle(), code) == GLFW.GLFW_PRESS;
    }

    public static boolean world() {
        Minecraft mc = Minecraft.getInstance();
        return mc.player != null && mc.level != null && mc.gameMode != null && !mc.isPaused();
    }

    public static boolean fire(String event) {
        if (!world()) {
            return false;
        }
        Action action = new Action();
        for (SoberModule module : modules) {
            if (!module.isEnabled() || !allowed(module, event)) {
                continue;
            }
            switch (event) {
                case "attack" -> module.attack(action);
                case "use" -> module.use(action);
                case "mine" -> module.mine(action);
                case "pop" -> module.pop(action);
                case "tick" -> module.tick(action);
                case "frame" -> module.frame(action);
                default -> module.packet(action);
            }
        }
        return action.cancelled;
    }

    public static boolean allowed(SoberModule module, String event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.gui.screen() == null || event.equals("pop")) {
            return true;
        }
        return mc.gui.screen() instanceof InventoryScreen
                && (module instanceof AutoInvTotemModule || module instanceof HoverTotemModule);
    }
}
