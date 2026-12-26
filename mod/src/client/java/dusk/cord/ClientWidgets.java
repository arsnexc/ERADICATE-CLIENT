package dusk.cord;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.StringSetting;
import io.eradicate.client.config.ConfigManager;
import io.eradicate.client.module.ClientModule;
import io.eradicate.client.module.ModuleManager;
import io.eradicate.client.module.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.minecraft.sounds.SoundEvents;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The dusk HUD widgets: glass HUD tiles (the {@code HUD} master module with
 * its flags, tiles and layout presets) plus the standalone CPS / FPS /
 * Coordinates / Keyboard widgets and the Input Sounds module.
 *
 * <p>The original ClientWidgets owns the widgets, samples clicks and keys
 * from Fabric mouse/keyboard callbacks, persists widget layout (percent,
 * anchors) to a properties file and renders draggable glass panels. This
 * port keeps the module/settings surface and the sampling behaviour — clicks
 * and gameplay-key edges are polled per client tick in {@link #tick()} — and
 * renders the measured values through the shared HUD text layer; widget
 * geometry (rx/ry/percent) is carried but the free-drag editor is not.
 */
public final class ClientWidgets {

    public static ClientWidgets active;

    boolean ready;

    public final Hud hud;
    public final Frames fps;
    public final Position coords;
    public final Clicks cps;
    public final Keyboard keyboard;
    public final Creamy creamy;

    private final List<Widget> widgets = new ArrayList<>();

    // sampling state -------------------------------------------------------
    private final Deque<Long> leftClicks = new ArrayDeque<>();
    private final Deque<Long> rightClicks = new ArrayDeque<>();
    private boolean wasAttack;
    private boolean wasUse;
    private boolean wasJump;
    private boolean wasShift;
    private boolean wasSprint;
    private boolean wasUp;
    private boolean wasDown;
    private boolean wasLeft;
    private boolean wasRight;
    private int frameTicks;
    private int sampledFps;
    private long fpsWindowStart = System.currentTimeMillis();

    public ClientWidgets() {
        hud = new Hud();
        fps = new Frames();
        coords = new Position();
        cps = new Clicks();
        keyboard = new Keyboard();
        creamy = new Creamy();
        widgets.add(hud);
        widgets.add(fps);
        widgets.add(coords);
        widgets.add(cps);
        widgets.add(keyboard);
        widgets.add(creamy);
        active = this;
        ready = true;
    }

    public List<Widget> all() {
        return widgets;
    }

    void save() {
        if (!ready) {
            return;
        }
        ConfigManager.save();
    }

    void clear(Widget widget) {
        if (widget == cps) {
            leftClicks.clear();
            rightClicks.clear();
        }
    }

    /** Per-tick sampling: click counting, FPS sampling, input sounds, key states. */
    public static void tick() {
        if (active != null) {
            active.sample();
        }
    }

    private void sample() {
        Minecraft mc = Minecraft.getInstance();
        // FPS window, counted regardless of any module.
        frameTicks++;
        long now = System.currentTimeMillis();
        if (now - fpsWindowStart >= 1000) {
            sampledFps = frameTicks;
            frameTicks = 0;
            fpsWindowStart = now;
        }
        if (mc.player == null || mc.options == null) {
            return;
        }
        boolean attack = mc.options.keyAttack.isDown();
        boolean use = mc.options.keyUse.isDown();
        boolean jump = mc.options.keyJump.isDown();
        boolean shift = mc.options.keyShift.isDown();
        boolean sprint = mc.options.keySprint.isDown();
        boolean up = mc.options.keyUp.isDown();
        boolean down = mc.options.keyDown.isDown();
        boolean left = mc.options.keyLeft.isDown();
        boolean right = mc.options.keyRight.isDown();

        if (attack && !wasAttack && cps.isEnabled()) {
            leftClicks.addLast(now);
        }
        if (use && !wasUse && cps.isEnabled()) {
            rightClicks.addLast(now);
        }
        prune(leftClicks, now);
        prune(rightClicks, now);

        boolean screenOpen = mc.gui.screen() != null;
        if (!screenOpen && creamy.isEnabled()) {
            if (attack && !wasAttack) {
                creamy.buttons.getEnum().play(creamy.mouseVolume.intValue());
            }
            if (use && !wasUse) {
                creamy.buttons.getEnum().play(creamy.mouseVolume.intValue());
            }
            if (jump && !wasJump || shift && !wasShift || sprint && !wasSprint
                    || up && !wasUp || down && !wasDown || left && !wasLeft || right && !wasRight) {
                creamy.keys.getEnum().play(creamy.volume.intValue());
            }
        }

        wasAttack = attack;
        wasUse = use;
        wasJump = jump;
        wasShift = shift;
        wasSprint = sprint;
        wasUp = up;
        wasDown = down;
        wasLeft = left;
        wasRight = right;
    }

    private static void prune(Deque<Long> clicks, long now) {
        while (!clicks.isEmpty() && now - clicks.peekFirst() > 1000) {
            clicks.pollFirst();
        }
    }

    public static int cpsLeft() {
        return active == null ? 0 : active.leftClicks.size();
    }

    public static int cpsRight() {
        return active == null ? 0 : active.rightClicks.size();
    }

    public static int sampledFps() {
        return active == null ? 0 : active.sampledFps;
    }

    /** Held gameplay keys for the Keyboard widget, e.g. "W A SPACE". */
    public static String keyboardLine() {
        if (active == null) {
            return "";
        }
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options == null) {
            return "";
        }
        StringBuilder out = new StringBuilder();
        appendKey(out, mc.options.keyUp);
        appendKey(out, mc.options.keyLeft);
        appendKey(out, mc.options.keyDown);
        appendKey(out, mc.options.keyRight);
        appendKey(out, mc.options.keyJump);
        appendKey(out, mc.options.keyShift);
        appendKey(out, mc.options.keySprint);
        return out.toString().trim();
    }

    private static void appendKey(StringBuilder out, KeyMapping mapping) {
        if (mapping.isDown()) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(mapping.getTranslatedKeyMessage().getString());
        }
    }

    // ------------------------------------------------------------------ base

    /**
     * Base of every dusk widget: draggable geometry (relative anchors,
     * percent size, scale) plus the shared Opacity setting — every widget
     * except Input Sounds gets one.
     */
    public static abstract class Widget extends Module {
        public double rx = -1.0;
        public double ry = -1.0;
        public int percent = 100;
        public float scale = 1.0f;
        public final IntSetting opacity;
        public int x;
        public int y;
        public int width;
        public int height;

        protected Widget(String name, String description) {
            super(name, description, Category.CLIENT);
            if (!"Input Sounds".equals(name)) {
                opacity = add(new IntSetting("Opacity", "Glass background only, as a percentage of HUD glass", 100, 0, 100));
                opacity.setOnChanged(v -> {
                    if (active != null) {
                        active.save();
                    }
                });
            } else {
                opacity = null;
            }
        }

        protected Widget(String id, String name, String description) {
            super(id, name, description, Category.CLIENT);
            if (!"Input Sounds".equals(name)) {
                opacity = add(new IntSetting("Opacity", "Glass background only, as a percentage of HUD glass", 100, 0, 100));
                opacity.setOnChanged(v -> {
                    if (active != null) {
                        active.save();
                    }
                });
            } else {
                opacity = null;
            }
        }

        /** Glass alpha 0..255: HUD "All glass" percentage times this widget's Opacity. */
        public int alpha() {
            int glass = 55;
            if (ModuleManager.byId("hud") instanceof Hud hudModule) {
                glass = hudModule.glass.intValue();
            }
            int own = opacity != null ? opacity.intValue() : 100;
            return Math.max(0, Math.min(255, Math.round(glass * own * 0.0255f)));
        }

        public boolean contains(int mx, int my) {
            return mx >= x && mx < x + width && my >= y && my < y + height;
        }

        @Override
        public void onEnable() {
            if (active != null) {
                active.save();
            }
        }

        @Override
        public void onDisable() {
            if (active != null) {
                active.clear(this);
                active.save();
            }
        }
    }

    // ------------------------------------------------------------- widgets

    /** CPS counter widget. */
    public static final class Clicks extends Widget {
        public Clicks() {
            super("CPS", "Left and right clicks in the last second.");
        }
    }

    /** FPS counter widget (dusk's own, alongside the sc-tier FPS module). */
    public static final class Frames extends Widget {
        public Frames() {
            super("fps-interface", "FPS", "Show frames per second.");
        }
    }

    /** Coordinates widget (dusk's own). */
    public static final class Position extends Widget {
        public Position() {
            super("coordinates-interface", "Coordinates", "Show your current block X Y Z.");
        }
    }

    /** Movement-keys widget: binds held during gameplay. */
    public static final class Keyboard extends Widget {
        public Keyboard() {
            super("Keyboard", "Movement binds and keys held in gameplay only.");
        }
    }

    /** Input Sounds: honey key and mouse click sounds ("Creamy Keys takes priority" there). */
    public static final class Creamy extends Widget {
        public final EnumSetting<ClickSound> keys;
        public final IntSetting volume;
        public final EnumSetting<ClickSound> buttons;
        public final IntSetting mouseVolume;

        public Creamy() {
            super("Input Sounds", "Honey keys and mouse clicks. Creamy Keys takes priority for keyboard sounds.");
            group("Keyboard");
            keys = add(new EnumSetting<>("Key sound", "Choose a key sound or Off", ClickSound.Honey));
            volume = add(new IntSetting("Key volume", "Keyboard volume", 35, 0, 100));
            group("Mouse");
            buttons = add(new EnumSetting<>("Mouse sound", "Left, right and middle clicks or Off", ClickSound.Mouse));
            mouseVolume = add(new IntSetting("Mouse volume", "Mouse volume", 35, 0, 100));

            volume.setOnChanged(v -> {
                if (active != null) {
                    active.save();
                }
            });
            mouseVolume.setOnChanged(v -> {
                if (active != null) {
                    active.save();
                }
            });
            keys.setOnChanged(v -> {
                if (active != null) {
                    active.save();
                }
                keys.getEnum().play(volume.intValue());
            });
            buttons.setOnChanged(v -> {
                if (active != null) {
                    active.save();
                }
                buttons.getEnum().play(mouseVolume.intValue());
            });
        }
    }

    // ------------------------------------------------------------------- HUD

    /** Glass style for all widgets. */
    public enum Style {
        Night,
        Pearl
    }

    /** Starting-layout presets for the HUD. */
    public enum Preset {
        Custom,
        Clean,
        Combat,
        Explore
    }

    /** Notification chime. */
    public enum Tone {
        Soft,
        Click,
        Honey
    }

    /**
     * The HUD master module: glass style/opacity for every widget plus the
     * flag/tile matrix (overview, equipment, radar, staff list, toggle
     * notices) and the layout presets that switch tile sets wholesale.
     */
    public static final class Hud extends Widget {
        public final EnumSetting<Style> style;
        public final BoolSetting refract;
        public final IntSetting glass;
        public final List<String> rows = new ArrayList<>();
        public int widest;
        public final Map<String, BoolSetting> tiles = new LinkedHashMap<>();
        public final Map<String, Setting<?>> flags = new LinkedHashMap<>();
        public boolean changing;
        public IntSetting range;
        public IntSetting linger;
        public IntSetting staffLimit;
        public IntSetting duration;
        public IntSetting level;
        public StringSetting names;
        public EnumSetting<Preset> preset;
        public EnumSetting<Tone> tone;

        public Hud() {
            super("HUD", "Choose Clean, Combat or Explore. Open chat to drag or scroll over widgets to resize.");
            refract = add(new BoolSetting("Liquid Glass", "Refract the world through all widget backgrounds", true));
            style = add(new EnumSetting<>("Glass", "Style for all widgets", Style.Night));
            glass = add(new IntSetting("All glass", "Background opacity for all widgets", 55, 0, 100));
            refract.setOnChanged(v -> {
                if (active != null) {
                    active.save();
                }
            });
            glass.setOnChanged(v -> {
                if (active != null) {
                    active.save();
                }
            });
            style.setOnChanged(v -> {
                if (active != null) {
                    active.save();
                }
            });
            setup();
        }

        <T extends Setting<?>> T opt(T setting) {
            add(setting);
            setting.setOnChanged(v -> {
                if (!changing && active != null) {
                    active.save();
                }
            });
            return setting;
        }

        BoolSetting flag(String name, boolean def) {
            BoolSetting setting = opt(new BoolSetting(name, "Whether to show " + name + ".", def));
            flags.put(name, setting);
            return setting;
        }

        public boolean yes(String name) {
            return flags.get(name) instanceof BoolSetting setting && setting.get();
        }

        void tile(String name) {
            tiles.put(name, flag(name, false));
        }

        /** A tile shows only while the HUD module itself is on and its flag is set. */
        public boolean tileActive(String name) {
            return isEnabled() && yes(name);
        }

        void setup() {
            group("Quick setup");
            preset = opt(new EnumSetting<>("Layout", "Choose a starting layout. Open chat to drag and scroll.", Preset.Custom));
            preset.setOnChanged(v -> applyPreset(preset.getEnum()));
            BoolSetting resetLayout = flag("Reset layout", false);
            resetLayout.setOnChanged(v -> {
                if (active == null || !active.ready || !resetLayout.get() || changing) {
                    return;
                }
                changing = true;
                resetPositions();
                resetLayout.set(false);
                changing = false;
                active.save();
            });
            flag("Chat editing", true);
            flag("Snap edges", true);

            group("Overview");
            flag("Module list", true);
            flag("Watermark", true);
            tile("Info line");
            flag("Ping", true);
            flag("Server", false);
            flag("Clock", true);
            tile("Speed");
            tile("TPS");
            tile("Region");
            tile("Hotkeys");

            group("Equipment");
            tile("Armor");
            tile("Inventory");
            flag("Empty slots", true);
            tile("Target");
            flag("Include mobs", true);
            linger = opt(new IntSetting("Target linger", "Seconds after looking away", 3, 0, 10));
            tile("Keystrokes");
            flag("Key background", true);

            group("Radar");
            tile("Radar");
            range = opt(new IntSetting("Range", "Radius in blocks", 64, 16, 192));
            flag("Rotate", true);
            flag("Players", true);
            flag("Mobs", false);
            flag("Chunk grid", true);
            flag("Radar glass", true);

            group("Player list");
            tile("Staff list");
            names = opt(new StringSetting("Staff names", "Comma separated names in the player list", ""));
            staffLimit = opt(new IntSetting("Rows", "Maximum names", 4, 1, 10));
            flag("Staff alerts", false);
            tile("Staff live");

            group("Notifications");
            tile("Toggle island");
            duration = opt(new IntSetting("Seconds", "Notice duration", 3, 1, 10));
            flag("Sound", false);
            tone = opt(new EnumSetting<>("Chime", "Notification sound", Tone.Soft));
            level = opt(new IntSetting("Volume", "Chime volume", 30, 0, 100));
        }

        public void resetPositions() {
            if (active == null) {
                return;
            }
            for (Widget widget : active.all()) {
                widget.rx = -1.0;
                widget.ry = -1.0;
                widget.percent = widget == active.keyboard ? 85 : 100;
            }
        }

        /**
         * Applies a layout preset: turns on its tile/widget set, hides the
         * watermark, resets positions and enables the HUD module. The exact
         * name sets were in switch bodies the decompiler left unparsed; the
         * sets below are reconstructed from the preset purposes.
         */
        void applyPreset(Preset value) {
            if (active == null || !active.ready || changing || value == Preset.Custom) {
                return;
            }
            changing = true;
            Set<String> on = switch (value) {
                case Clean -> Set.of("Info line", "Ping", "Clock");
                case Combat -> Set.of("Info line", "Ping", "Clock", "Target", "Keystrokes", "Hotkeys", "CPS", "Keyboard", "FPS");
                case Explore -> Set.of("Info line", "Clock", "Radar", "Inventory", "Region", "Coordinates");
                case Custom -> Set.of();
            };
            for (String tileName : tiles.keySet()) {
                tiles.get(tileName).set(on.contains(tileName));
            }
            for (Widget widget : List.of(active.fps, active.coords, active.cps, active.keyboard)) {
                widget.setEnabledSilently(on.contains(widget.getName()));
            }
            if (flags.get("Reset layout") instanceof BoolSetting reset) {
                reset.set(false);
            }
            if (flags.get("Watermark") instanceof BoolSetting watermark) {
                watermark.set(false);
            }
            resetPositions();
            setEnabledSilently(true);
            changing = false;
            active.save();
        }
    }

    // ------------------------------------------------------------ click sound

    /**
     * Input click sounds. The original registers {@code sobercord:<path>}
     * sound events from bundled audio; this port carries the same paths and
     * plays a vanilla UI click pitched per sound, at the setting's volume —
     * the bundled samples are not part of this build.
     */
    public enum ClickSound {
        Off(""),
        Honey("honey"),
        Original("creamy"),
        Creamy("soft"),
        V3("v3"),
        Typing("typing"),
        Spacebar("spacebar"),
        Mouse("mouse");

        private final String path;

        ClickSound(String path) {
            this.path = path;
        }

        public String path() {
            return path;
        }

        public void play(int volumePercent) {
            if (path.isEmpty() || volumePercent <= 0) {
                return;
            }
            Minecraft mc = Minecraft.getInstance();
            if (mc == null || mc.player == null) {
                return;
            }
            float pitch = switch (this) {
                case Honey -> 0.8f;
                case Original -> 1.0f;
                case Creamy -> 1.1f;
                case V3 -> 1.2f;
                case Typing -> 1.35f;
                case Spacebar -> 0.7f;
                case Mouse -> 1.45f;
                case Off -> 1.0f;
            };
            mc.player.playSound(SoundEvents.UI_BUTTON_CLICK.value(), volumePercent / 100.0f, pitch);
        }
    }
}
