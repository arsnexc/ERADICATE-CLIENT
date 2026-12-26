package dev.sober.combat;

/** When a totem macro should refill the offhand. */
public enum TotemMode {
    ALWAYS("Always"),
    ON_POP("On Pop");

    private final String label;

    TotemMode(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
