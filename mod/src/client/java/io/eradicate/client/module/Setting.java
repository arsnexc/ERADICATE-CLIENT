package io.eradicate.client.module;

import net.minecraft.client.KeyMapping;

import java.util.List;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

/**
 * One typed setting on a module. The subclasses mirror the setting kinds of
 * the web catalogue (toggle / slider / range / select / color / text /
 * item / key) one-to-one, including the web UI's clamping rules: values are
 * finite-checked, snapped to the step grid, de-floated and clamped to
 * [min, max] on every write (see {@link #clampStep}).
 */
public abstract class Setting<T> {

    private final String label;
    private final String help;
    private String section;
    private final T defaultValue;
    protected T value;
    private BooleanSupplier visible = () -> true;
    private Consumer<? super T> onChanged;

    protected Setting(String label, String help, String section, T defaultValue) {
        this.label = label;
        this.help = help == null ? "" : help;
        this.section = section == null ? "" : section;
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }

    public String getLabel() {
        return label;
    }

    public String getHelp() {
        return help;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section == null ? "" : section;
    }

    /** Extra visibility gate (framework-level; the GUI shows every setting regardless). */
    public boolean isVisible() {
        return visible.getAsBoolean();
    }

    public void setVisible(BooleanSupplier visible) {
        this.visible = visible == null ? () -> true : visible;
    }

    public void setOnChanged(Consumer<? super T> onChanged) {
        this.onChanged = onChanged;
    }

    protected void fireChanged() {
        if (onChanged != null) {
            onChanged.accept(value);
        }
    }

    public T get() {
        return value;
    }

    public T getDefault() {
        return defaultValue;
    }

    /** Catalogue kind: toggle, slider, range, select, color, text, item or key. */
    public abstract String kind();

    public abstract void set(T newValue);

    public void reset() {
        this.value = defaultValue;
    }

    protected void setRaw(T newValue) {
        this.value = newValue;
    }

    /** Snap to the step grid anchored at min, de-float, then clamp into [min, max]. */
    public static double clampStep(double v, double min, double max, double step) {
        if (!Double.isFinite(v)) {
            v = min;
        }
        double s = step > 0 ? step : 1.0;
        double snapped = Math.round((v - min) / s) * s + min;
        snapped = Math.round(snapped * 1e4) / 1e4;
        return Math.max(min, Math.min(max, snapped));
    }

    public static final class BooleanSetting extends Setting<Boolean> {
        public BooleanSetting(String label, String help, String section, boolean def) {
            super(label, help, section, def);
        }

        @Override
        public String kind() {
            return "toggle";
        }

        @Override
        public void set(Boolean v) {
            setRaw(v != null && v);
        }
    }

    public static final class DoubleSetting extends Setting<Double> {
        private final double min;
        private final double max;
        private final double step;

        public DoubleSetting(String label, String help, String section, double def, double min, double max, double step) {
            super(label, help, section, clampStep(def, min, max, step));
            this.min = min;
            this.max = max;
            this.step = step;
        }

        public double getMin() {
            return min;
        }

        public double getMax() {
            return max;
        }

        public double getStep() {
            return step;
        }

        /** 0..1 position of the current value on the track. */
        public double fraction() {
            double range = max - min;
            return range <= 0 ? 0 : (get() - min) / range;
        }

        @Override
        public String kind() {
            return "slider";
        }

        @Override
        public void set(Double v) {
            setRaw(clampStep(v == null ? getDefault() : v.doubleValue(), min, max, step));
        }
    }

    public static final class RangeSetting extends Setting<double[]> {
        private final double min;
        private final double max;
        private final double step;

        public RangeSetting(String label, String help, String section, double lo, double hi, double min, double max, double step) {
            super(label, help, section, normalize(lo, hi, min, max, step));
            this.min = min;
            this.max = max;
            this.step = step;
            setRaw(getDefault().clone());
        }

        private static double[] normalize(double lo, double hi, double min, double max, double step) {
            double a = clampStep(lo, min, max, step);
            double b = clampStep(hi, min, max, step);
            if (a > b) {
                double t = a;
                a = b;
                b = t;
            }
            return new double[]{a, b};
        }

        public double getMin() {
            return min;
        }

        public double getMax() {
            return max;
        }

        public double getStep() {
            return step;
        }

        public double lo() {
            return get()[0];
        }

        public double hi() {
            return get()[1];
        }

        public void setLo(double v) {
            double[] next = get().clone();
            next[0] = clampStep(v, min, max, step);
            if (next[0] > next[1]) {
                next[0] = next[1];
            }
            setRaw(next);
        }

        public void setHi(double v) {
            double[] next = get().clone();
            next[1] = clampStep(v, min, max, step);
            if (next[1] < next[0]) {
                next[1] = next[0];
            }
            setRaw(next);
        }

        @Override
        public String kind() {
            return "range";
        }

        @Override
        public void set(double[] v) {
            if (v == null || v.length < 2) {
                return;
            }
            setRaw(normalize(v[0], v[1], min, max, step));
        }
    }

    public static final class EnumSetting extends Setting<String> {
        private final List<String> options;

        public EnumSetting(String label, String help, String section, String def, List<String> options) {
            super(label, help, section,
                    options != null && options.contains(def) ? def
                            : options != null && !options.isEmpty() ? options.get(0) : def);
            this.options = options == null ? List.of() : List.copyOf(options);
        }

        public List<String> getOptions() {
            return options;
        }

        /** Move one step through the options, wrapping at both ends (dir is +1 or -1). */
        public void cycle(int dir) {
            if (options.isEmpty()) {
                return;
            }
            int i = options.indexOf(get());
            i = ((i < 0 ? 0 : i) + dir) % options.size();
            if (i < 0) {
                i += options.size();
            }
            setRaw(options.get(i));
        }

        @Override
        public String kind() {
            return "select";
        }

        @Override
        public void set(String v) {
            if (v != null && (options.isEmpty() || options.contains(v))) {
                setRaw(v);
            }
        }
    }

    public static final class ColorSetting extends Setting<String> {
        private final double alpha;

        public ColorSetting(String label, String help, String section, String defHex, double alpha) {
            super(label, help, section, normalizeHex(defHex));
            this.alpha = Math.max(0.0, Math.min(1.0, alpha));
        }

        /** Normalizes "#rrggbb" / "rrggbb" (any case) to lowercase "#rrggbb"; anything else becomes white. */
        public static String normalizeHex(String hex) {
            if (hex == null) {
                return "#ffffff";
            }
            String h = hex.trim().toLowerCase(Locale.ROOT);
            if (h.startsWith("#")) {
                h = h.substring(1);
            }
            if (h.length() == 6) {
                boolean ok = true;
                for (int i = 0; i < h.length(); i++) {
                    if ("0123456789abcdef".indexOf(h.charAt(i)) < 0) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    return "#" + h;
                }
            }
            return "#ffffff";
        }

        public double getAlpha() {
            return alpha;
        }

        /** The setting colour as ARGB, with the catalogue alpha applied. */
        public int argb() {
            String h = normalizeHex(get());
            int rgb = Integer.parseInt(h.substring(1), 16);
            int a = (int) Math.round(alpha * 255.0);
            return (a << 24) | rgb;
        }

        public void setHex(String hex) {
            setRaw(normalizeHex(hex));
        }

        @Override
        public String kind() {
            return "color";
        }

        @Override
        public void set(String v) {
            setHex(v);
        }
    }

    public static final class TextSetting extends Setting<String> {
        private final String placeholder;
        private final boolean item;

        public TextSetting(String label, String help, String section, String def, String placeholder, boolean item) {
            super(label, help, section, def == null ? "" : def);
            this.placeholder = placeholder == null ? "" : placeholder;
            this.item = item;
        }

        public String getPlaceholder() {
            return placeholder;
        }

        public boolean isItem() {
            return item;
        }

        @Override
        public String kind() {
            return item ? "item" : "text";
        }

        @Override
        public void set(String v) {
            setRaw(v == null ? "" : v);
        }
    }

    /**
     * A keybind declared by a module itself. The value is only a cached display
     * label; the real binding lives on the attached {@link KeyMapping}, which
     * vanilla persists in options.txt. The mapping is created and attached by
     * {@link ModuleManager#registerKeybinds()}.
     */
    public static final class KeySetting extends Setting<String> {
        private KeyMapping keyMapping;
        private final int defaultKeyCode;

        public KeySetting(String label, String help, String section, String def) {
            this(label, help, section, def, -1);
        }

        public KeySetting(String label, String help, String section, String def, int defaultKeyCode) {
            super(label, help, section, def == null ? "" : def);
            this.defaultKeyCode = defaultKeyCode;
        }

        /** GLFW key code the bind starts with, or -1 for unbound. */
        public int getDefaultKeyCode() {
            return defaultKeyCode;
        }

        public KeyMapping getKeyMapping() {
            return keyMapping;
        }

        public void setKeyMapping(KeyMapping keyMapping) {
            this.keyMapping = keyMapping;
        }

        @Override
        public String kind() {
            return "key";
        }

        @Override
        public void set(String v) {
            setRaw(v == null ? "" : v);
        }
    }
}
