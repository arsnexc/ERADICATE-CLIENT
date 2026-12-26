package dev.sober.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Player friend list persisted to {@code config/eradicate/friends.json}.
 * Names are stored case-insensitively keyed by lowercase, preserving the
 * display casing of the first add. Used by KillAura's Ignore Friends.
 */
public final class FriendStore {

    private static final FriendStore INSTANCE = new FriendStore();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Pattern VALID_NAME = Pattern.compile("^[A-Za-z0-9_]{3,16}$");

    private final Map<String, String> friends = new LinkedHashMap<>();
    private boolean loaded;

    private FriendStore() {
    }

    public static FriendStore getInstance() {
        return INSTANCE;
    }

    public synchronized void reset() {
        friends.clear();
        loaded = false;
    }

    public static boolean isValidName(String name) {
        return name != null && VALID_NAME.matcher(name).matches();
    }

    public synchronized boolean isFriend(String name) {
        ensureLoaded();
        return name != null && friends.containsKey(name.toLowerCase(Locale.ROOT));
    }

    public synchronized List<String> all() {
        ensureLoaded();
        return List.copyOf(friends.values());
    }

    public synchronized boolean add(String name) {
        ensureLoaded();
        if (name == null) {
            return false;
        }
        String trimmed = name.trim();
        if (!isValidName(trimmed)
                || friends.putIfAbsent(trimmed.toLowerCase(Locale.ROOT), trimmed) != null) {
            return false;
        }
        save();
        return true;
    }

    public synchronized boolean remove(String name) {
        ensureLoaded();
        if (name == null || friends.remove(name.toLowerCase(Locale.ROOT)) == null) {
            return false;
        }
        save();
        return true;
    }

    public synchronized void replaceAll(Collection<String> names) {
        ensureLoaded();
        friends.clear();
        for (String name : names) {
            if (name == null) {
                continue;
            }
            String trimmed = name.trim();
            if (isValidName(trimmed)) {
                friends.putIfAbsent(trimmed.toLowerCase(Locale.ROOT), trimmed);
            }
        }
        save();
    }

    private void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        friends.clear();
        Path path = path();
        if (!Files.isRegularFile(path, new LinkOption[0])) {
            return;
        }
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
            if (!root.has("friends") || !root.get("friends").isJsonArray()) {
                return;
            }
            for (var element : root.getAsJsonArray("friends")) {
                if (!element.isJsonPrimitive()) {
                    continue;
                }
                String name = element.getAsString().trim();
                if (isValidName(name)) {
                    friends.putIfAbsent(name.toLowerCase(Locale.ROOT), name);
                }
            }
        } catch (IOException | RuntimeException e) {
            friends.clear();
        }
    }

    private void save() {
        JsonObject root = new JsonObject();
        root.addProperty("version", 1);
        var array = new com.google.gson.JsonArray();
        for (String name : new ArrayList<>(friends.values())) {
            array.add(name);
        }
        root.add("friends", array);
        Path path = path();
        Path temp = path.resolveSibling(path.getFileName() + ".tmp");
        try {
            Files.createDirectories(path.getParent());
            try (BufferedWriter writer = Files.newBufferedWriter(temp)) {
                GSON.toJson(root, writer);
            }
            Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            // Friends simply stay unsaved this session.
        }
    }

    private static Path path() {
        return FabricLoader.getInstance().getConfigDir().resolve("eradicate").resolve("friends.json");
    }
}
