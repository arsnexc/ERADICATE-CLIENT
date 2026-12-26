package dev.sober.modules;

import com.mojang.blaze3d.platform.InputConstants;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ModeSetting;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.SectionPos;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.glfw.GLFW;

import java.util.HashMap;
import java.util.Map;

/**
 * Automatically walks (or backs/lefts/rights) by holding the direction key
 * down. Optionally disables itself on manual movement input or when your Y
 * changes, and refuses to walk into unloaded chunks. Not persisted across
 * restarts in the original.
 */
public final class AutoWalk extends Module {

    private final ModeSetting direction;
    private final BooleanSetting disableOnInput;
    private final BooleanSetting disableOnY;
    private final BooleanSetting waitForChunks;

    private final Map<KeyMapping, Boolean> previouslyDown = new HashMap<>();

    public AutoWalk() {
        super("Auto Walk", "Automatically walks forward.", Category.MOVEMENT);
        direction = addSetting("simple-direction", new ModeSetting("Simple Direction", "Forwards", "Forwards", "Backwards", "Left", "Right"));
        disableOnInput = addSetting("disable-on-input", new BooleanSetting("Disable On Input", false));
        disableOnY = addSetting("disable-on-y-change", new BooleanSetting("Disable On Y Change", false));
        waitForChunks = addSetting("no-unloaded-chunks", new BooleanSetting("No Unloaded Chunks", true));
        direction.onChange(() -> {
            if (isEnabled()) {
                releaseKeys();
            }
        });
    }

    @Override
    public void onDisable() {
        releaseKeys();
    }

    private KeyMapping keyFor() {
        return switch (direction.get()) {
            case "Backwards" -> mc.options.keyDown;
            case "Left" -> mc.options.keyLeft;
            case "Right" -> mc.options.keyRight;
            default -> mc.options.keyUp;
        };
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.level == null || mc.options == null) {
            return;
        }
        if (disableOnY.get() && mc.player.getY() != mc.player.yo) {
            setEnabled(false);
            return;
        }
        if (waitForChunks.get()) {
            Vec3 look = mc.player.getViewVector(1.0f);
            int chunkX = SectionPos.blockToSectionCoord(mc.player.getX() + look.x * 2.0);
            int chunkZ = SectionPos.blockToSectionCoord(mc.player.getZ() + look.z * 2.0);
            if (!mc.level.getChunkSource().hasChunk(chunkX, chunkZ)) {
                pollDisableInput();
                return;
            }
        }
        keyFor().setDown(true);
        pollDisableInput();
    }

    /** Physical press edges of movement keys disable AutoWalk mid-walk. */
    private void pollDisableInput() {
        if (!disableOnInput.get() || mc.gui.screen() != null) {
            return;
        }
        KeyMapping[] keys = {mc.options.keyUp, mc.options.keyDown, mc.options.keyLeft,
                mc.options.keyRight, mc.options.keyShift, mc.options.keyJump};
        for (KeyMapping mapping : keys) {
            boolean downNow = isPhysicallyDown(mapping);
            boolean before = previouslyDown.getOrDefault(mapping, Boolean.FALSE);
            previouslyDown.put(mapping, downNow);
            if (downNow && !before) {
                setEnabled(false);
                return;
            }
        }
    }

    private static boolean isPhysicallyDown(KeyMapping mapping) {
        if (mapping.isUnbound()) {
            return false;
        }
        InputConstants.Key key = net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper.getBoundKeyOf(mapping);
        if (key.getType() == InputConstants.Type.KEYSYM) {
            return InputConstants.isKeyDown(mc.getWindow(), key.getValue());
        }
        if (key.getType() == InputConstants.Type.MOUSE) {
            return GLFW.glfwGetMouseButton(mc.getWindow().handle(), key.getValue()) == GLFW.GLFW_PRESS;
        }
        return mapping.isDown();
    }

    private static void releaseKeys() {
        if (mc.options == null || mc.gui.screen() != null) {
            return;
        }
        mc.options.keyUp.setDown(false);
        mc.options.keyDown.setDown(false);
        mc.options.keyLeft.setDown(false);
        mc.options.keyRight.setDown(false);
    }
}
