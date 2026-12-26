package dev.sober.module;

/**
 * Original client categories (titles as in the client). {@link #toOurs()}
 * maps them onto the six GUI tabs used by the redesigned interface.
 */
public enum Category {
    BASE_FINDING("Base Finding"),
    DONUT("Donut"),
    DONUT_MACROS("Donut"),
    COMBAT("Combat"),
    VISUALS("Visuals"),
    MOVEMENT("AC OFF"),
    CLIENT("Client"),
    CONFIG("Config"),
    EMODES("Emotes"),
    PLAYER("Player"),
    PACKS("Packs");

    public final String title;

    Category(String title) {
        this.title = title;
    }

    public io.eradicate.client.catalog.Category toOurs() {
        return switch (this) {
            case BASE_FINDING -> io.eradicate.client.catalog.Category.WORLD;
            case DONUT, DONUT_MACROS -> io.eradicate.client.catalog.Category.SERVER;
            case COMBAT -> io.eradicate.client.catalog.Category.COMBAT;
            case VISUALS -> io.eradicate.client.catalog.Category.VISUALS;
            case MOVEMENT -> io.eradicate.client.catalog.Category.MOVEMENT;
            case CLIENT, CONFIG, EMODES, PLAYER, PACKS -> io.eradicate.client.catalog.Category.INTERFACE;
        };
    }
}
