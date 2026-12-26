package dusk;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.IntSetting;
import io.eradicate.client.config.ConfigManager;
import net.minecraft.client.resources.sounds.SoundInstance;

/**
 * Shared state for the stream/dance HUD pieces: the currently looping dance
 * track and the dance it belongs to (driven by {@link Choreo#tick}), plus
 * settings persistence.
 */
public final class StreamHud {

    public static Dance last;
    public static SoundInstance sound;

    private StreamHud() {
    }

    public static void save() {
        ConfigManager.save();
    }

    /** Emote Music: loops a local track while dancing. */
    public static final class Songs extends Module {

        public final IntSetting level;

        public Songs() {
            super("Emote Music", "Loop a local track while dancing.", Category.EMODES);
            level = add(new IntSetting("Volume (%)", "Also follows the Jukebox volume.", 45, 0, 100));
        }

        @Override
        public boolean bindable() {
            return false;
        }

        @Override
        public void onEnable() {
            StreamHud.save();
        }

        @Override
        public void onDisable() {
            StreamHud.save();
        }
    }
}
