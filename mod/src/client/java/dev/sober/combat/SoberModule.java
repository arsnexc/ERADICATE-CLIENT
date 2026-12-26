package dev.sober.combat;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BlockListSetting;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.ItemSetting;
import dev.sober.setting.KeySetting;
import dev.sober.setting.StringSetting;
import dev.sober.render.Render3D;
import io.eradicate.client.module.Setting;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Base class for the combat macros. Registers setting helpers used by the
 * combat modules (flags, keys, items, text, choices, blocks, scaled
 * numbers and ranges) and bridges the framework tick/render hooks to the
 * per-module {@code tick/frame/pop/attack/use/mine/margin/packet} actions.
 * Numbers are stored as scaled ints (factor = round(1/step)) exactly like
 * the original.
 */
public abstract class SoberModule extends Module {

    public StringSetting excluded;

    /** Scaled-int slider: value = slider / factor. */
    public record NumberOption(IntSetting slider, int factor) {
        public double getDoubleValue() {
            return slider.intValue() / (double) factor;
        }

        public int getIntValue() {
            return (int) getDoubleValue();
        }
    }

    /** A pair of scaled-int sliders sampled uniformly between the two. */
    public record RangeOption(NumberOption a, NumberOption b) {
        public double sampleDouble() {
            double lo = a.getDoubleValue();
            double hi = b.getDoubleValue();
            return lo + ThreadLocalRandom.current().nextDouble() * (hi - lo);
        }

        public int sampleInt() {
            int lo = a.getIntValue();
            int hi = b.getIntValue();
            return ThreadLocalRandom.current().nextInt(Math.min(lo, hi), Math.max(lo, hi) + 1);
        }
    }

    protected SoberModule(String name, String description) {
        super(name, description, Category.COMBAT);
        Combat.modules.add(this);
    }

    /** True when this player is on the module's comma-separated skip list. */
    public boolean skip(Player player) {
        if (excluded == null || excluded.get() == null) {
            return false;
        }
        String name = player.getName().getString();
        for (String entry : excluded.get().split(",")) {
            if (entry.trim().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    protected <T extends Setting> T option(T setting) {
        return add(setting);
    }

    protected BoolSetting flag(String name, boolean def) {
        return option(new BoolSetting(name, name, def));
    }

    protected KeySetting key(String name, int code) {
        return option(new KeySetting(name, "Hold to activate. Default 1 means right mouse.", code));
    }

    protected ItemSetting item(String name, Item def) {
        return option(new ItemSetting(name, "Choose an item", def));
    }

    protected BlockListSetting blocks(String name) {
        return option(new BlockListSetting(name, "Allow normal mining for these blocks"));
    }

    /**
     * The setting's bound key as a code in the combat encoding: mouse
     * buttons are 0-7 (1 = right mouse, the default), keyboard keys are
     * GLFW key codes. Falls back to the setting's default code.
     */
    protected int keyCode(KeySetting setting) {
        var mapping = setting.getKeyMapping();
        if (mapping != null) {
            var bound = net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper.getBoundKeyOf(mapping);
            if (bound != null) {
                return bound.getValue();
            }
        }
        return setting.getDefaultKeyCode();
    }

    protected StringSetting text(String name) {
        String description = name.equals("Skip players") ? "Comma-separated player names" : name;
        return option(new StringSetting(name, description, ""));
    }

    protected <E extends Enum<E>> EnumSetting<E> choice(String name, E def) {
        return option(new EnumSetting<>(name, name, def));
    }

    protected NumberOption number(String name, double min, double max, double def, double step) {
        int factor = (int) Math.round(1.0 / step);
        int lo = (int) Math.round(min * factor);
        int hi = (int) Math.round(max * factor);
        int value = Math.max(lo, Math.min(hi, (int) Math.round(def * factor)));
        IntSetting slider = option(new IntSetting(name, "", value, lo, hi));
        return new NumberOption(slider, factor);
    }

    protected RangeOption range(String name, double max, double step, double defA, double defB) {
        NumberOption a = number(name + " A", 0.0, max, defA, step);
        NumberOption b = number(name + " B", 0.0, max, defB, step);
        return new RangeOption(a, b);
    }

    // --- framework bridges -------------------------------------------------

    @Override
    public final void onTick() {
        tick(new Action());
    }

    @Override
    public void onRender(Render3D render3D) {
        frame(new Action());
    }

    // --- module hooks (overridden by macros) -------------------------------

    public void tick(Action action) {
    }

    public void frame(Action action) {
    }

    public void pop(Action action) {
    }

    public void attack(Action action) {
    }

    public void use(Action action) {
    }

    public void mine(Action action) {
    }

    public void margin(Action action) {
    }

    public void packet(Action action) {
    }
}
