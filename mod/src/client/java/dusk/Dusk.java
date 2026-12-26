package dusk;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ColorSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.ClientAsset;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/**
 * The Dusk visual reskins: Custom Glint, Custom Sky, Custom Totems,
 * Custom Pearls, Custom Skins and Custom Weapons (Custom Name Tags is
 * {@link Plates}). One {@link Visual} module class is instantiated per
 * catalogue entry with its own variant list, like the original.
 *
 * <p>Item reskins swap the model id in {@code ItemModelResolver} to
 * generated {@code eradicate:item/...} models whose textures are produced
 * by {@code tools/gen-dusk-assets.py}; the glint reskin swaps the foil
 * render types' texture; the skin reskin overrides your own
 * {@code PlayerSkin}; the sky reskin draws a coloured dome (with stars
 * and meteors) over the vanilla sky.</p>
 */
public final class Dusk {

    public static final int GLINT = 0;
    public static final int SKY = 1;
    public static final int TOTEM = 2;
    public static final int PEARL = 3;
    public static final int SKIN = 5;
    public static final int WEAPON = 6;

    static final boolean[] enabled = new boolean[7];
    static final int[] modes = new int[7];
    static final Visual[] visuals = new Visual[7];

    private static final PlayerSkin[] SKIN_CACHE = new PlayerSkin[3];

    private static final String[] GLINT_MODES = {"All items", "Swords only", "No glint"};
    private static final String[] SKY_VARIANTS = {
            "Winter Veil", "Andromeda", "Solar Parade", "Aurora Fjord", "Peach Sorbet",
            "Blood Eclipse", "Jade Tempest", "Sakura Moon", "Ocean of Stars", "Golden Hour"};
    private static final String[] TOTEM_VARIANTS = {
            "Rose Eclipse", "Frostbite", "Deep Sea", "Black Gold", "Dusk Rose",
            "Pink Lemonade", "Blue Ice", "Snow Ghost", "Ruby Glow", "Lavender",
            "Lilac Dawn", "Hot Pink", "Amethyst", "Garnet", "Purple", "Orchid",
            "Sky Blue", "Sapphire", "Copper", "Blush", "Ocean", "Emerald", "Aqua",
            "Magenta", "Peach", "Honey", "Ember", "Purple Haze", "Bubblegum",
            "Cotton Candy", "Glacier", "Rainbow Eyes", "Moonstone", "Sunburst",
            "Gold Mask", "Holiday", "Shadow Iris", "Dark Ruby"};
    private static final String[] PEARL_VARIANTS = {
            "P03", "P04", "P09", "P10", "P12", "P13", "P18", "P20",
            "P23", "P27", "P33", "P40", "P42", "P63", "P75"};
    private static final String[] SKIN_VARIANTS = {"Nightfall", "Solar", "Glacier"};
    private static final String[] WEAPON_VARIANTS = {"Amethyst", "Sunfire", "Frost"};

    /** Enchantment glint finishes: display label + generated texture file stem. */
    enum Finish {
        Aqua("Aqua", "aqua"),
        BorealisXXVI("Borealis XXVI", "borealis_xxvi"),
        Copper("Copper", "copper"),
        Fancy("Fancy", "fancy"),
        Fire("Fire", "fire"),
        Galaxy("Galaxy", "galaxy"),
        Gamma("Gamma", "gamma"),
        Golden("Golden", "golden"),
        Ice("Ice", "ice"),
        Jade("Jade", "jade"),
        Mirror("Mirror", "mirror"),
        Pink("Pink", "pink"),
        PurpleDefault("Purple Default", "purple_default"),
        Rainbow("Rainbow", "rainbow"),
        ScarletCrimson("Scarlet Crimson", "scarlet_crimson"),
        Shockblue("Shockblue", "shockblue"),
        Summer("Summer", "summer"),
        Sunset("Sunset", "sunset");

        final String label;
        final String file;

        Finish(String label, String file) {
            this.label = label;
            this.file = file;
        }

        static String[] labels() {
            Finish[] values = values();
            String[] labels = new String[values.length];
            for (int i = 0; i < values.length; i++) {
                labels[i] = values[i].label;
            }
            return labels;
        }
    }

    private Dusk() {
    }

    // ------------------------------------------------------------- module factory

    static Visual visual(int index) {
        return visuals[index];
    }

    static boolean active(int index) {
        Visual v = visuals[index];
        return v != null && v.isActive();
    }

    static int mode(int index) {
        Visual v = visuals[index];
        if (v == null) {
            return 0;
        }
        int m = List.of(v.variants).indexOf(v.style.get());
        return m < 0 ? 0 : m;
    }

    // ------------------------------------------------------------- item models

    /** Swaps a vanilla totem/pearl/sword model id for the generated reskin. */
    public static Identifier swapItemModel(Identifier id) {
        if (id == null || !"minecraft".equals(id.getNamespace())) {
            return id;
        }
        String path = id.getPath();
        if (path.equals("item/totem_of_undying") && active(TOTEM)) {
            return Identifier.fromNamespaceAndPath("eradicate",
                    "item/totem_%02d".formatted(mode(TOTEM)));
        }
        if (path.equals("item/ender_pearl") && active(PEARL)) {
            return Identifier.fromNamespaceAndPath("eradicate",
                    "item/pearl_%02d".formatted(mode(PEARL)));
        }
        if (path.startsWith("item/") && path.endsWith("_sword") && active(WEAPON)) {
            return Identifier.fromNamespaceAndPath("eradicate",
                    "item/sword_%d".formatted(mode(WEAPON)));
        }
        return id;
    }

    // ------------------------------------------------------------- glint

    static boolean isSword(ItemStack stack) {
        var key = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return key != null && key.getPath().endsWith("_sword");
    }

    /** Whether the enchantment foil may render on this stack under Custom Glint. */
    public static boolean glintAllowed(ItemStack stack) {
        Visual g = visuals[GLINT];
        if (g == null || !g.isActive()) {
            return true;
        }
        String apply = g.style.get();
        if (apply.equals("No glint")) {
            return false;
        }
        if (g.enchantedOnly != null && g.enchantedOnly.get()
                && !stack.isEnchanted() && stack.getItem() != Items.ENCHANTED_BOOK) {
            return false;
        }
        return !apply.equals("Swords only") || isSword(stack);
    }

    /** The selected finish's glint texture, or null when Custom Glint is off. */
    public static Identifier glintTexture() {
        Visual g = visuals[GLINT];
        if (g == null || !g.isActive() || g.finish == null) {
            return null;
        }
        int idx = List.of(Finish.labels()).indexOf(g.finish.get());
        if (idx < 0) {
            idx = Finish.Galaxy.ordinal();
        }
        if (g.style.get().equals("No glint")) {
            return null;
        }
        return Identifier.fromNamespaceAndPath("eradicate",
                "textures/misc/glint_" + Finish.values()[idx].file + ".png");
    }

    // ------------------------------------------------------------- skins

    /** Replacement skin for the local player, or null when Custom Skins is off. */
    public static PlayerSkin skinOverride(AbstractClientPlayer player) {
        if (!active(SKIN)) {
            return null;
        }
        int variant = mode(SKIN);
        PlayerSkin cached = SKIN_CACHE[variant];
        if (cached != null) {
            return cached;
        }
        Identifier id = Identifier.fromNamespaceAndPath("eradicate", "entity/skin_" + variant);
        PlayerSkin skin = new PlayerSkin(
                new ClientAsset.ResourceTexture(id), null, null, player.getSkin().model(), true);
        SKIN_CACHE[variant] = skin;
        return skin;
    }

    // ------------------------------------------------------------- sky state

    public static boolean skyHideClouds() {
        Visual v = visuals[SKY];
        return v != null && v.isActive()
                && v.skyClouds != null && !v.skyClouds.get();
    }

    // ------------------------------------------------------------- the module

    public static final class Visual extends Module {

        final int index;
        final String[] variants;
        final ModeSetting style;

        // Glint (index 0)
        ModeSetting finish;
        NumberSetting glintSpeed;
        NumberSetting glintStrength;
        BooleanSetting enchantedOnly;

        // Sky (index 1)
        BooleanSetting skyAnimations;
        NumberSetting skySpeed;
        BooleanSetting skyStars;
        BooleanSetting skyClouds;
        NumberSetting skyBrightness;
        private double skyTime;
        private long skyPrevNanos;

        public Visual(int index, String title, String description, String[] variants) {
            super(title, description, Category.VISUALS);
            this.index = index;
            this.variants = variants;
            style = addSetting(new ModeSetting("Style", variants[0], variants));
            style.onChange(() -> modes[index] = mode(index));
            if (index == GLINT) {
                finish = addSetting(new ModeSetting("Glint", "Galaxy", Finish.labels()));
                glintSpeed = addSetting(new NumberSetting("Glint Speed", 100.0f, 0.0f, 200.0f));
                glintStrength = addSetting(new NumberSetting("Glint Strength", 100.0f, 0.0f, 100.0f));
                enchantedOnly = addSetting(new BooleanSetting("Enchanted Only", false));
            }
            if (index == SKY) {
                styleVisibleLabel("Style");
                skyAnimations = addSetting(new BooleanSetting("Animations", true));
                skySpeed = addSetting(new NumberSetting("Speed", 100.0f, 0.0f, 300.0f));
                skyStars = addSetting(new BooleanSetting("Shooting Stars", true));
                skyClouds = addSetting(new BooleanSetting("Minecraft Clouds", false));
                skyBrightness = addSetting(new NumberSetting("Brightness", 100.0f, 0.0f, 200.0f));
            }
            visuals[index] = this;
            modes[index] = 0;
        }

        private void styleVisibleLabel(String unused) {
            // The sky Style setting already exists; kept for parity with the
            // original constructor order (style added before motion options).
        }

        @Override
        public boolean bindable() {
            return false;
        }

        @Override
        public void onEnable() {
            enabled[index] = true;
            modes[index] = mode(index);
        }

        @Override
        public void onDisable() {
            enabled[index] = false;
        }

        @Override
        public void onTick() {
            if (index != SKY) {
                return;
            }
            long now = System.nanoTime();
            if (skyPrevNanos != 0 && skyAnimations.get()) {
                long dt = now - skyPrevNanos;
                if (dt > 0 && dt < 1_000_000_000L) {
                    skyTime += dt * 1.0e-11 * skySpeed.get();
                }
            }
            skyPrevNanos = now;
        }

        @Override
        public void onRender(Render3D render) {
            if (index == SKY && isActive()) {
                renderSkyDome(render);
            }
        }

        // Sky dome palettes: {zenith, horizon, sun} per variant.
        private static final int[][] SKY_PALETTES = {
                {0x73, 0x9E, 0xD9, 0xD1, 0xE6, 0xFA, 0xEAF6FF},
                {0x1A, 0x14, 0x47, 0x59, 0x40, 0x8C, 0xE879F9},
                {0x40, 0x73, 0xF2, 0xFF, 0xBF, 0x73, 0xFFD700},
                {0x0D, 0x33, 0x4D, 0x4C, 0xCC, 0xA6, 0x5EEAD4},
                {0x8C, 0x99, 0xF2, 0xFF, 0xCC, 0xA6, 0xFFB59E},
                {0x40, 0x0D, 0x1F, 0xBF, 0x33, 0x26, 0xFF5340},
                {0x14, 0x59, 0x4D, 0x73, 0xD9, 0x99, 0x6EE7B7},
                {0x4C, 0x40, 0x80, 0xF2, 0xB3, 0xC7, 0xFBCFE8},
                {0x05, 0x1A, 0x59, 0x33, 0x73, 0xBF, 0x67E8F9},
                {0x59, 0x73, 0xD9, 0xFF, 0xD1, 0x80, 0xFFD166},
        };

        private void renderSkyDome(Render3D render) {
            Minecraft client = Minecraft.getInstance();
            ClientLevel level = client.level;
            if (level == null || client.gameRenderer == null) {
                return;
            }
            CameraRenderState camera = ((io.eradicate.client.mixin.GameRenderStateAccessor) client.gameRenderer)
                    .eradicate$getGameRenderState().levelRenderState.cameraRenderState;
            if (!camera.initialized) {
                return;
            }
            Vec3 center = camera.pos;
            int variant = mode(SKY) % SKY_PALETTES.length;
            int[] p = SKY_PALETTES[variant];
            Color zenith = new Color(p[0], p[1], p[2], 255);
            Color horizon = new Color(p[3], p[4], p[5], 255);
            Color sunTint = new Color(p[6] >> 16 & 255, p[6] >> 8 & 255, p[6] & 255, 255);

            double dayTime = level.getDayTime() % 24000L + (filteredPartial(client));
            double sunAng = dayTime / 24000.0 * Math.PI * 2.0;
            double elev = Math.sin(sunAng);
            Vec3 sunDir = new Vec3(Math.cos(sunAng), Math.sin(sunAng), 0.35).normalize();
            double brightness = skyBrightness == null ? 1.0 : skyBrightness.get() / 100.0;
            double dayFactor = 0.22 + 0.78 * Math.max(0.0, Math.min(1.0, elev * 1.6 + 0.35));
            double phase = skyAnimations != null && skyAnimations.get() ? skyTime : 0.0;

            double radius = 360.0;
            int lonSteps = 24;
            int latSteps = 10;
            for (int lat = 0; lat < latSteps; lat++) {
                double lat1 = Math.toRadians(-80.0 + lat * 16.0);
                double lat2 = Math.toRadians(-80.0 + (lat + 1) * 16.0);
                for (int lon = 0; lon < lonSteps; lon++) {
                    double lon1 = Math.toRadians(lon * 360.0 / lonSteps) + phase * 0.01;
                    double lon2 = Math.toRadians((lon + 1) * 360.0 / lonSteps) + phase * 0.01;
                    Vec3 d1 = dir(lon1, lat1);
                    Vec3 d2 = dir(lon2, lat1);
                    Vec3 d3 = dir(lon2, lat2);
                    Vec3 d4 = dir(lon1, lat2);
                    Vec3 mid = d1.add(d3).scale(0.5).normalize();
                    double t = Math.max(0.0, Math.min(1.0, (Math.sin((lat1 + lat2) / 2) + 1.0) / 2.0));
                    Color c = horizon.lerp(zenith, Math.pow(t, 1.4));
                    double glow = Math.pow(Math.max(0.0, mid.dot(sunDir)), 5.0);
                    c = c.lerp(sunTint, glow * 0.75);
                    double twilight = Math.max(0.0, 1.0 - Math.abs(elev) * 4.0);
                    c = c.lerp(new Color(255, 140, 80, 255), twilight * 0.25 * Math.max(0.0, mid.dot(sunDir) * .5 + .5));
                    int shade = (int) Math.round(255 * dayFactor * brightness);
                    Color cc = new Color(
                            Math.min(255, c.r() * shade / 255),
                            Math.min(255, c.g() * shade / 255),
                            Math.min(255, c.b() * shade / 255), 255);
                    render.quad(
                            center.x + d4.x * radius, center.y + d4.y * radius, center.z + d4.z * radius,
                            center.x + d3.x * radius, center.y + d3.y * radius, center.z + d3.z * radius,
                            center.x + d2.x * radius, center.y + d2.y * radius, center.z + d2.z * radius,
                            center.x + d1.x * radius, center.y + d1.y * radius, center.z + d1.z * radius,
                            cc);
                }
            }

            double darkness = Math.max(0.0, Math.min(1.0, -elev * 2.0 + 0.3));
            if (darkness > 0.02) {
                for (int i = 0; i < 130; i++) {
                    double h1 = hash01(i * 12.9898);
                    double h2 = hash01(i * 78.233);
                    double theta = h1 * Math.PI * 2.0 + phase * 0.01;
                    double y = -0.05 + h2 * 1.0;
                    double rh = Math.sqrt(Math.max(0.0, 1.0 - y * y));
                    Vec3 d = new Vec3(Math.cos(theta) * rh, y, Math.sin(theta) * rh);
                    double tw = 0.55 + 0.45 * Math.sin(System.currentTimeMillis() * 0.002 + i * 1.7);
                    Color star = new Color(255, 255, 255,
                            (int) (180 * darkness * tw * brightness));
                    render.billboardGlow(
                            center.x + d.x * radius * 0.98,
                            center.y + d.y * radius * 0.98,
                            center.z + d.z * radius * 0.98,
                            0.8, star, star.scaleAlpha(0.35), 4);
                }
                if (skyStars != null && skyStars.get()) {
                    drawMeteors(render, center, radius, dayFactor, brightness);
                }
            }
        }

        private float filteredPartial(Minecraft client) {
            return 0.0f;
        }

        private static double hash01(double n) {
            double s = Math.sin(n) * 43758.5453;
            return s - Math.floor(s);
        }

        private static Vec3 dir(double lon, double lat) {
            double cl = Math.cos(lat);
            return new Vec3(Math.cos(lon) * cl, Math.sin(lat), Math.sin(lon) * cl);
        }

        private void drawMeteors(Render3D render, Vec3 center, double radius,
                                 double dayFactor, double brightness) {
            for (int i = 0; i < 2; i++) {
                double cycle = (skyTime / 9.0 + i * 0.37) % 1.0;
                if (cycle > 0.14) {
                    continue;
                }
                double life = cycle / 0.14;
                double theta = i * 2.4 + life * 0.9 + 0.7;
                double y = 0.55 - life * 0.5;
                double rh = Math.sqrt(Math.max(0.0, 1.0 - y * y));
                Vec3 head = new Vec3(Math.cos(theta) * rh, y, Math.sin(theta) * rh);
                Vec3 tail = head.add(new Vec3(-0.25, 0.10, -0.12)).normalize();
                int alpha = (int) (220 * (1.0 - life) * brightness);
                if (alpha <= 0) {
                    continue;
                }
                render.line(
                        center.x + tail.x * radius * 0.97,
                        center.y + tail.y * radius * 0.97,
                        center.z + tail.z * radius * 0.97,
                        center.x + head.x * radius * 0.97,
                        center.y + head.y * radius * 0.97,
                        center.z + head.z * radius * 0.97,
                        new Color(255, 255, 255, alpha));
            }
        }
    }

    /** The six Dusk$Visual instances (index 4 is Plates, registered separately). */
    public static void registerAll(java.util.List<io.eradicate.client.module.ClientModule> out) {
        out.add(new Visual(GLINT, "Custom Glint",
                "Choose which items show an enchantment shimmer.", GLINT_MODES));
        out.add(new Visual(SKY, "Custom Sky",
                "Choose a sky color or a panoramic scene.", SKY_VARIANTS));
        out.add(new Visual(TOTEM, "Custom Totems",
                "Choose a totem design.", TOTEM_VARIANTS));
        out.add(new Visual(PEARL, "Custom Pearls",
                "Choose an ender pearl design.", PEARL_VARIANTS));
        out.add(new Visual(SKIN, "Custom Skins",
                "Change your own skin on this client.", SKIN_VARIANTS));
        out.add(new Visual(WEAPON, "Custom Weapons",
                "Choose a sword design.", WEAPON_VARIANTS));
    }
}
