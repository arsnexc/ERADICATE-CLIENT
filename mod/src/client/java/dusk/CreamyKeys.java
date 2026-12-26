package dusk;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Keyboard press and release sounds. Plays synthesized switch clicks
 * (assets/soberkeys) on real key events; spacebar/enter/shift use the
 * deeper variants. Pitch can be bent and randomized per press.
 */
public final class CreamyKeys extends Module {

    private static CreamyKeys instance;

    private static final String[] FILES = {"creamy", "clacky", "thocky", "honey_creamy"};

    private final ModeSetting style;
    private final NumberSetting volume;
    private final NumberSetting release;
    private final NumberSetting pitch;
    private final NumberSetting variation;

    public CreamyKeys() {
        super("Creamy Keys", "Keyboard press and release sounds.", Category.VISUALS);
        style = addSetting(new ModeSetting("Sound style", "Creamy",
                "Creamy", "Clacky", "Thocky", "Honey Cream"));
        volume = addSetting(new NumberSetting("Keyboard volume (%)", 70.0f, 0.0f, 100.0f));
        release = addSetting(new NumberSetting("Release volume (%)", 85.0f, 0.0f, 100.0f));
        pitch = addSetting(new NumberSetting("Pitch (%)", 100.0f, 88.0f, 112.0f));
        variation = addSetting(new NumberSetting("Variation (%)", 2.0f, 0.0f, 8.0f));
        instance = this;
    }

    /** Called from the keyboard mixin for every key press/release. */
    public static void onKey(int key, int action) {
        CreamyKeys self = instance;
        if (self != null && self.isActive() && action >= 0 && action <= 1) {
            self.play(key, action);
        }
    }

    private void play(int key, int action) {
        Minecraft client = Minecraft.getInstance();
        if (client == null || client.getSoundManager() == null) {
            return;
        }
        ThreadLocalRandom random = ThreadLocalRandom.current();
        float vol;
        if (action == 1) {
            vol = volume.get() / 100.0f;
        } else {
            vol = volume.get() / 100.0f * release.get() / 100.0f;
        }
        if (vol <= 0.0f) {
            return;
        }
        boolean spacey = key == 32 || key == 257 || key == 335;
        int variant = spacey ? 10 + random.nextInt(3) : 1 + random.nextInt(9);
        String kind = action == 1 ? "press" : "release";
        String styleFile = FILES[styleIndex()];
        Identifier id = Identifier.fromNamespaceAndPath("soberkeys",
                styleFile + "/" + kind + "_" + variant);
        SoundEvent event = SoundEvent.createVariableRangeEvent(id);
        float p = pitch.get() / 100.0f
                * (1.0f + (random.nextFloat() * 2.0f - 1.0f) * variation.get() / 100.0f);
        client.getSoundManager().play(SimpleSoundInstance.forUI(event, p, vol));
    }

    private int styleIndex() {
        return switch (style.get()) {
            case "Clacky" -> 1;
            case "Thocky" -> 2;
            case "Honey Cream" -> 3;
            default -> 0;
        };
    }
}
