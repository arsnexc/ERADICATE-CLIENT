package io.eradicate.client.catalog;

import java.util.Locale;

/** Module categories, in rail order. Ids match the catalogue's category strings. */
public enum Category {
    COMBAT("Combat"),
    MOVEMENT("Movement"),
    VISUALS("Visuals"),
    WORLD("World"),
    SERVER("Server"),
    INTERFACE("Interface");

    private final String display;

    Category(String display) {
        this.display = display;
    }

    public String display() {
        return display;
    }

    public String id() {
        return name().toLowerCase(Locale.ROOT);
    }

    public static Category fromId(String id) {
        if (id != null) {
            for (Category category : values()) {
                if (category.name().equalsIgnoreCase(id)) {
                    return category;
                }
            }
        }
        return INTERFACE;
    }
}
