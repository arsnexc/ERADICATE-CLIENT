package dev.sober.gui;

/**
 * Font families and weights offered by the GUI. The original ships real font
 * files per family/weight; this port declares the same catalogue and uses the
 * vanilla font for rendering, so {@code Minecraft} and {@code Unifont} (the
 * entries without a bundled file, {@code key == null}) behave like every other
 * entry for visibility purposes.
 */
public final class Fonts {

    private Fonts() {
    }

    public enum Family {
        Geist("Geist", "geist", 0.98f),
        Ubuntu("Ubuntu", "ubuntu", 1.0f),
        Xuong("Xuong", "xuong", 1.0f),
        Inter("Inter", "inter", 0.96f),
        Roboto("Roboto", "roboto", 0.985f),
        Montserrat("Montserrat", "montserrat", 0.98f),
        SourceSans("Source Sans", "sourcesans", 1.06f),
        Nunito("Nunito", "nunito", 1.015f),
        Isometra("Isometra", "isometra", 0.87f),
        RobotoMono("Roboto Mono", "robotomono", 0.985f),
        Consolas("Consolas", "consolas", 1.075f),
        EduQLDHand("Edu QLD Hand", "eduqldhand", 1.02f),
        BlackOpsOne("Black Ops One", "blackopsone", 1.03f),
        Caveat("Caveat", "caveat", 1.25f),
        Minecraft("Minecraft", null, 1.0f),
        Unifont("Unifont", null, 1.0f);

        private final String title;
        private final String key;
        private final float widthScale;

        Family(String title, String key, float widthScale) {
            this.title = title;
            this.key = key;
            this.widthScale = widthScale;
        }

        public String title() {
            return title;
        }

        /** Bundled-file key, or null for the built-in fonts. */
        public String key() {
            return key;
        }

        public float widthScale() {
            return widthScale;
        }

        @Override
        public String toString() {
            return title;
        }
    }

    public enum Weight {
        Regular,
        Medium,
        Bold,
        Black
    }
}
