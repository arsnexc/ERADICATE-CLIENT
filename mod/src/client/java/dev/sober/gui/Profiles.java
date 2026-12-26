package dev.sober.gui;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Base64;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.TreeSet;

/**
 * The five saved module-switch profiles ("slots") behind the Configs
 * panel, persisted to {@code sober-module-slots.properties}. A slot code
 * is {@code SOBER-1-} + base64url(name + "\n" + sorted module names).
 * Toggling a slot on swaps the current set into the previously active
 * slot (or the "Previous" stash) and returns the set to apply.
 */
final class Profiles {

    static final String PREFIX = "SOBER-1-";
    static final int SLOT_COUNT = 5;

    /** One saved setup: a display name and the set of module names switched on. */
    record Slot(String name, Set<String> on) {
        Slot {
            on = Set.copyOf(on);
        }

        String code() {
            String body = name + "\n" + String.join("\n", new TreeSet<>(on));
            return PREFIX + Base64.getUrlEncoder().withoutPadding()
                    .encodeToString(body.getBytes(StandardCharsets.UTF_8));
        }
    }

    final Path file;
    final String[] labels = {"", "", "", "", ""};
    final Slot[] slots = new Slot[SLOT_COUNT];
    Slot before;
    int active = -1;

    static boolean valid(String s) {
        return s.matches("[a-zA-Z0-9 _.-]{1,26}") && !s.isBlank();
    }

    static Slot parse(String s) {
        if (!s.startsWith(PREFIX) || s.length() > 32000) {
            throw new IllegalArgumentException("bad profile code");
        }
        String body = new String(Base64.getUrlDecoder().decode(s.substring(PREFIX.length())),
                StandardCharsets.UTF_8);
        String[] lines = body.split("\n", -1);
        if (lines.length < 2 || lines.length > 513 || !valid(lines[0])) {
            throw new IllegalArgumentException("bad profile body");
        }
        Set<String> on = new TreeSet<>();
        for (int i = 1; i < lines.length; i++) {
            String line = lines[i];
            if (line.isEmpty() && lines.length == 2) {
                continue;
            }
            if (line.isBlank() || line.length() > 160
                    || line.chars().anyMatch(Character::isISOControl) || !on.add(line)) {
                throw new IllegalArgumentException("bad profile line");
            }
        }
        return new Slot(lines[0], on);
    }

    Profiles(Path file) throws IOException {
        this.file = file;
        if (!Files.exists(file)) {
            return;
        }
        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(file)) {
            props.load(in);
        }
        for (int i = 0; i < SLOT_COUNT; i++) {
            String key = "slot" + i;
            if (props.containsKey(key)) {
                slots[i] = parse(props.getProperty(key));
            }
        }
        for (int i = 0; i < SLOT_COUNT; i++) {
            labels[i] = props.getProperty("label" + i, "");
        }
        active = Integer.parseInt(props.getProperty("active", "-1"));
        if (active >= 0) {
            before = parse(props.getProperty("before"));
            if (active >= SLOT_COUNT || slots[active] == null) {
                throw new IOException("active slot missing");
            }
        }
    }

    void write() throws IOException {
        Properties props = new Properties();
        for (int i = 0; i < SLOT_COUNT; i++) {
            if (slots[i] != null) {
                props.setProperty("slot" + i, slots[i].code());
            }
        }
        for (int i = 0; i < SLOT_COUNT; i++) {
            props.setProperty("label" + i, labels[i]);
        }
        if (active >= 0) {
            props.setProperty("active", Integer.toString(active));
            props.setProperty("before", before.code());
        }
        if (file.getParent() != null) {
            Files.createDirectories(file.getParent());
        }
        Path tmp = Files.createTempFile("sober-slots", ".tmp");
        try {
            try (OutputStream out = Files.newOutputStream(tmp)) {
                props.store(out, "Sober module profiles");
            }
            try {
                Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException e) {
                Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(tmp);
        }
    }

    void store(int index, Slot slot) throws IOException {
        Slot previous = slots[index];
        slots[index] = slot;
        try {
            write();
        } catch (IOException | RuntimeException e) {
            slots[index] = previous;
            throw e;
        }
    }

    /**
     * Toggles slot {@code index} against the current live set: the current
     * set is stashed (into the previously active slot, or "Previous"),
     * and the set to apply is returned (the slot's own set when turning
     * on, the stashed previous set when turning back off).
     */
    Set<String> toggle(int index, Set<String> current) throws IOException {
        Slot slot = Objects.requireNonNull(slots[index]);
        int prevActive = active;
        Slot prevBefore = before;
        Slot prevActiveSlot = prevActive >= 0 ? slots[prevActive] : null;
        Slot result;
        if (prevActive == index) {
            slots[index] = new Slot(slot.name(), current);
            active = -1;
            result = before;
            before = null;
        } else {
            if (prevActive >= 0) {
                slots[prevActive] = new Slot(slots[prevActive].name(), current);
            } else {
                before = new Slot("Previous", current);
            }
            active = index;
            result = slot;
        }
        try {
            write();
        } catch (IOException | RuntimeException e) {
            before = prevBefore;
            active = prevActive;
            if (prevActive >= 0) {
                slots[prevActive] = prevActiveSlot;
            }
            throw e;
        }
        return result.on();
    }
}
