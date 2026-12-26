package dev.sober.gui;

import dev.sober.module.Category;
import dev.sober.module.Module;
import io.eradicate.client.gui.Draw;
import io.eradicate.client.gui.Theme;
import io.eradicate.client.module.ClientModule;
import io.eradicate.client.module.ModuleManager;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * The Configs panel: five saved module-switch profiles. The left column
 * lists the slots (the ON badge marks the active one); the right side
 * edits the selected slot's name and share prefix and offers the six
 * actions — Save, Turn on/off, Copy/Paste code (full {@code SOBER-1-}
 * or compact {@code ~} codes) and Clear prefix. Destructive overwrites
 * ask for a second click within 3.5 seconds. Drawn by the ClickGUI when
 * the Configs module is expanded on the Interface tab.
 */
public final class ConfigPanel extends Module {

    private record Button(int id, int x, int y, int w, int h) {
        boolean over(double mx, double my) {
            return mx >= x && mx < x + w && my >= y && my < y + h;
        }
    }

    private static final int SLOT_COUNT = 5;
    private static final int ID_SAVE = 6;
    private static final int ID_TURN = 7;
    private static final int ID_COPY_SHORT = 11;
    private static final int ID_PASTE = 9;
    private static final int ID_COPY_FULL = 8;
    private static final int ID_CLEAR_PREFIX = 12;
    private static final int ID_NAME_FIELD = 20;
    private static final int ID_PREFIX_FIELD = 21;
    private static final int[] ACTION_IDS = {ID_SAVE, ID_TURN, ID_COPY_SHORT, ID_PASTE, ID_COPY_FULL, ID_CLEAR_PREFIX};
    private static final Set<String> EXCLUDED_NAMES = Set.of("Auto Sell", "Auction Sniper", "Panic Order");
    private static final int ACCENT = 0xFF62ADFF;

    private static Profiles db;
    private static int selected;
    private static boolean editing;
    private static boolean codeField;
    private static boolean replaceName;
    private static String buffer = "";
    private static String msg = "";
    private static int confirm = 1;
    private static long until;
    private static final List<Button> buttons = new ArrayList<>();

    private static ConfigPanel instance;

    public ConfigPanel() {
        super("Configs", "Saved module switches", Category.CONFIG);
        instance = this;
    }

    // ------------------------------------------------------------------ state

    static boolean ready() {
        if (db != null) {
            return true;
        }
        try {
            db = new Profiles(FabricLoader.getInstance().getConfigDir()
                    .resolve("sober-module-slots.properties"));
            selected = Math.max(0, db.active);
            return true;
        } catch (Exception e) {
            msg = "Could not open saved profiles.";
            return false;
        }
    }

    public static void reset() {
        editing = false;
        msg = "";
        confirm = 1;
        buttons.clear();
    }

    static boolean typing() {
        return editing;
    }

    static String title(int slot) {
        if (!ready() || slot < 0 || slot >= SLOT_COUNT || db.slots[slot] == null) {
            return "";
        }
        return db.slots[slot].name();
    }

    static String alias() {
        return db.labels[selected];
    }

    private static boolean include(ClientModule module) {
        if (!(module instanceof Module sober)) {
            return false;
        }
        if (module instanceof MenuOptions) {
            return false;
        }
        if (sober.getSoberCategory() == Category.CONFIG) {
            return false;
        }
        return !EXCLUDED_NAMES.contains(module.getName());
    }

    static Set<String> snapshot() {
        Set<String> on = new TreeSet<>();
        for (ClientModule module : ModuleManager.modules()) {
            if (include(module) && ((Module) module).isActive()) {
                on.add(module.getName());
            }
        }
        return on;
    }

    static List<String> catalog() {
        Set<String> names = new TreeSet<>();
        for (ClientModule module : ModuleManager.modules()) {
            if (include(module)) {
                names.add(module.getName());
            }
        }
        return List.copyOf(names);
    }

    /** Applies a target set (off-pass first); returns a status line ("" on success). */
    static String apply(Set<String> target) {
        for (int pass = 0; pass <= 1; pass++) {
            boolean want = pass == 1;
            for (ClientModule module : ModuleManager.modules()) {
                if (!include(module) || target.contains(module.getName()) != want) {
                    continue;
                }
                Module sober = (Module) module;
                if (sober.isActive() != want) {
                    sober.setEnabled(want);
                }
            }
        }
        io.eradicate.client.config.ConfigManager.save();
        return snapshot().equals(target) ? "" : "Some modules unavailable. Check switches.";
    }

    // ------------------------------------------------------------------ editing

    private static boolean replace(int id) {
        long now = System.nanoTime();
        if (confirm == id && now < until) {
            return true;
        }
        confirm = id;
        until = now + 3_500_000_000L;
        msg = "Click again to replace this slot.";
        return false;
    }

    private static void startEdit(boolean prefix) {
        codeField = prefix;
        buffer = prefix ? alias() : title(selected);
        editing = true;
        replaceName = true;
    }

    private static void commit() {
        if (codeField) {
            String previous = alias();
            try {
                db.labels[selected] = buffer.isBlank() ? "" : PublicCodes.clean(buffer);
                db.write();
            } catch (Exception e) {
                db.labels[selected] = previous;
                msg = "Use 3-26 letters, digits, - or _";
                return;
            }
            editing = false;
            msg = "Code saved locally.";
            return;
        }
        String name = buffer.strip();
        Profiles.Slot slot = db.slots[selected];
        if (!Profiles.valid(name)) {
            msg = slot == null ? "Enter a name first." : "Use 3-26 letters, digits, - or _";
            return;
        }
        try {
            if (slot == null) {
                db.store(selected, new Profiles.Slot(name, snapshot()));
            } else {
                db.store(selected, new Profiles.Slot(name, slot.on()));
            }
        } catch (Exception e) {
            msg = "Could not save.";
            return;
        }
        editing = false;
        msg = "Name updated.";
    }

    private static void storeImport(String code, String name) throws IOException {
        Profiles.Slot slot;
        if (code.startsWith("~")) {
            slot = new Profiles.Slot(name.isEmpty() ? title(selected) : name,
                    PublicCodes.decode(catalog(), code));
        } else {
            slot = Profiles.parse(code);
            if (!name.isEmpty()) {
                slot = new Profiles.Slot(name, slot.on());
            }
        }
        String previousLabel = db.labels[selected];
        db.labels[selected] = name.isEmpty() ? previousLabel : name;
        try {
            db.store(selected, slot);
        } catch (IOException | RuntimeException e) {
            db.labels[selected] = previousLabel;
            throw e;
        }
        confirm = 1;
        msg = "Imported. Turn on to apply.";
    }

    // ------------------------------------------------------------------ input

    public static boolean click(double mouseX, double mouseY, int button, boolean doubled) {
        if (button != 0 || db == null) {
            return false;
        }
        for (Button hit : buttons) {
            if (!hit.over(mouseX, mouseY)) {
                continue;
            }
            int id = hit.id();
            msg = "";
            if (editing) {
                if (id == ID_NAME_FIELD) {
                    startEdit(false);
                    return true;
                }
                if (id == ID_PREFIX_FIELD) {
                    startEdit(true);
                    return true;
                }
                commit();
                if (editing || id != ID_SAVE) {
                    return true;
                }
            }
            if (id != confirm) {
                confirm = 1;
            }
            if (id < SLOT_COUNT) {
                selected = id;
                return true;
            }
            Profiles.Slot slot = db.slots[selected];
            try {
                switch (id) {
                    case ID_PREFIX_FIELD -> startEdit(true);
                    case ID_NAME_FIELD -> startEdit(false);
                    case ID_SAVE -> {
                        if (slot == null) {
                            codeField = false;
                            buffer = "";
                            editing = true;
                            replaceName = false;
                            msg = "Type a name and press Enter.";
                        } else {
                            if (selected != db.active && !replace(ID_SAVE)) {
                                break;
                            }
                            db.store(selected, new Profiles.Slot(slot.name(), snapshot()));
                            msg = "Current modules saved.";
                            confirm = 1;
                        }
                    }
                    case ID_TURN -> {
                        if (slot != null) {
                            msg = apply(db.toggle(selected, snapshot()));
                        }
                    }
                    case ID_COPY_FULL -> {
                        if (slot == null) {
                            break;
                        }
                        if (selected == db.active) {
                            slot = new Profiles.Slot(slot.name(), snapshot());
                            db.store(selected, slot);
                        }
                        String text = alias().isEmpty()
                                ? slot.code()
                                : PublicCodes.envelope(alias(), slot);
                        Minecraft.getInstance().keyboardHandler.setClipboard(text);
                        msg = "Code copied to clipboard.";
                    }
                    case ID_COPY_SHORT -> {
                        if (slot == null) {
                            break;
                        }
                        String code = "~" + PublicCodes.compact(catalog(), slot.on());
                        String text = alias().isEmpty() ? code : alias() + ":" + code;
                        Minecraft.getInstance().keyboardHandler.setClipboard(text);
                        msg = text.length() + " characters copied.";
                    }
                    case ID_PASTE -> {
                        if (selected == db.active) {
                            break;
                        }
                        String clip = Minecraft.getInstance().keyboardHandler.getClipboard().strip();
                        int colon = clip.indexOf(':');
                        String name = slot == null ? "" : slot.name();
                        String code = clip;
                        if (colon >= 0) {
                            try {
                                name = PublicCodes.clean(clip.substring(0, colon));
                            } catch (IllegalArgumentException ignored) {
                                name = slot == null ? "" : slot.name();
                            }
                            code = clip.substring(colon + 1);
                        }
                        if (slot != null && !replace(ID_PASTE)) {
                            break;
                        }
                        storeImport(code, name);
                    }
                    case ID_CLEAR_PREFIX -> {
                        buffer = "";
                        codeField = true;
                        commit();
                        msg = "Prefix cleared.";
                    }
                    default -> {
                    }
                }
            } catch (IllegalArgumentException e) {
                msg = "Invalid code or different build.";
            } catch (Exception e) {
                msg = "Could not complete action.";
            }
            return true;
        }
        return false;
    }

    public static boolean key(KeyEvent event) {
        if (!editing) {
            return false;
        }
        try {
            if (event.isEscape()) {
                editing = false;
                replaceName = false;
            } else if (event.key() == 259) { // backspace
                if (!buffer.isEmpty()) {
                    buffer = buffer.substring(0, buffer.length() - 1);
                }
            } else if (event.key() == 257 || event.key() == 335) { // enter / keypad enter
                commit();
            } else if ((event.modifiers() & 2) != 0) { // ctrl: clear the field
                buffer = "";
            }
        } catch (Exception e) {
            msg = "Could not save.";
        }
        return true;
    }

    public static boolean typed(CharacterEvent event) {
        if (!editing) {
            return false;
        }
        String s = event.codepointAsString();
        if (!s.matches("[a-zA-Z0-9 _.-]")) {
            return true;
        }
        if (replaceName) {
            buffer = "";
        }
        replaceName = false;
        if (buffer.length() < 26) {
            buffer += s;
        }
        return true;
    }

    // ------------------------------------------------------------------ drawing

    public static void draw(GuiGraphicsExtractor graphics, int x, int y, int w, int h,
                            int mouseX, int mouseY) {
        buttons.clear();
        Font font = Minecraft.getInstance().font;
        if (!ready()) {
            Draw.text(graphics, font, msg, x, y + 12, Theme.INK_3);
            return;
        }
        int gap = 4;
        int rowH = Math.max(24, Math.min(42, h / SLOT_COUNT));
        int colW = w * 34 / 100;
        SlotsDraw.drawSlots(graphics, font, x, y, colW, rowH, gap, mouseX);

        int panelX = x + colW + 8;
        int panelW = w - colW - 8;
        int panelH = SLOT_COUNT * rowH + (SLOT_COUNT - 1) * gap;
        Draw.roundOutline(graphics, panelX, y, panelW, panelH, 9, Theme.LINE_2, Theme.PANEL);
        int pad = 8;
        int innerX = panelX + pad;
        int innerW = panelW - pad * 2;

        // Name / Prefix field rows.
        int fieldH = 20;
        int nameY = y + pad;
        fieldRow(graphics, font, "Name", editing && !codeField ? buffer : title(selected),
                editing && !codeField, ID_NAME_FIELD, innerX, nameY, innerW, fieldH, mouseX, mouseY);
        int prefixY = nameY + fieldH + 6;
        fieldRow(graphics, font, "Prefix", editing && codeField ? buffer : alias(),
                editing && codeField, ID_PREFIX_FIELD, innerX, prefixY, innerW, fieldH, mouseX, mouseY);

        // Action grid (2 x 3).
        int gridY = prefixY + fieldH + 10;
        int between = 8;
        int btnW = (innerW - between) / 2;
        int btnH = Math.max(18, (panelH - (gridY - y) - 24) / 3);
        Profiles.Slot slot = db.slots[selected];
        for (int i = 0; i < ACTION_IDS.length; i++) {
            int id = ACTION_IDS[i];
            int bx = innerX + (i % 2) * (btnW + between);
            int by = gridY + (i / 2) * (btnH + between);
            String label = actionLabel(id, slot);
            boolean enabled = actionEnabled(id, slot);
            boolean confirming = confirm == id && System.nanoTime() < until;
            actionButton(graphics, font, id, label, bx, by, btnW, btnH, mouseX, enabled, confirming);
        }

        String line = msg.isEmpty() ? "Save a setup or import a code" : msg;
        int lineColor = msg.isEmpty() ? Theme.INK_4 : Theme.INK_3;
        Draw.text(graphics, font, Draw.trunc(font, line, innerW),
                innerX, y + panelH - 16, lineColor);
    }

    private static String actionLabel(int id, Profiles.Slot slot) {
        return switch (id) {
            case ID_SAVE -> editing ? "Done" : (slot == null ? "Save current" : "Save changes");
            case ID_TURN -> selected == db.active ? "Turn off" : "Turn on";
            case ID_COPY_SHORT -> "Copy short";
            case ID_PASTE -> "Paste code";
            case ID_COPY_FULL -> "Copy full";
            case ID_CLEAR_PREFIX -> "Clear prefix";
            default -> "";
        };
    }

    private static boolean actionEnabled(int id, Profiles.Slot slot) {
        return switch (id) {
            case ID_SAVE -> true;
            case ID_TURN, ID_COPY_SHORT -> slot != null;
            case ID_PASTE -> selected != db.active;
            case ID_COPY_FULL -> slot != null && !alias().isEmpty();
            case ID_CLEAR_PREFIX -> !alias().isEmpty();
            default -> true;
        };
    }

    private static void fieldRow(GuiGraphicsExtractor graphics, Font font, String label,
                                 String value, boolean activeField, int id,
                                 int x, int y, int w, int h, int mouseX, int mouseY) {
        Draw.text(graphics, font, label, x, y + (h - 9) / 2, Theme.INK_3);
        int labelW = font.width(label) + 8;
        int bx = x + labelW;
        int bw = w - labelW;
        buttons.add(new Button(id, bx, y, bw, h));
        boolean hover = mouseX >= bx && mouseX < bx + bw && mouseY >= y && mouseY < y + h;
        Draw.roundOutline(graphics, bx, y, bw, h, 6,
                activeField ? ACCENT : (hover ? Theme.LINE_2 : Theme.HAIR),
                Theme.FIELD);
        String shown = value.isEmpty() ? "—" : value;
        if (activeField) {
            boolean blink = (System.currentTimeMillis() / 500) % 2 == 0;
            shown = value + (blink ? "_" : " ");
        }
        Draw.text(graphics, font, Draw.trunc(font, shown, bw - 12), bx + 6, y + (h - 9) / 2, Theme.INK);
    }

    private static void actionButton(GuiGraphicsExtractor graphics, Font font, int id, String label,
                                     int x, int y, int w, int h, int mouseX, boolean enabled,
                                     boolean confirming) {
        buttons.add(new Button(id, x, y, w, h));
        boolean hover = enabled && mouseX >= x && mouseX < x + w;
        int border = confirming ? ACCENT : (hover ? Theme.LINE_2 : Theme.HAIR);
        Draw.roundOutline(graphics, x, y, w, h, 7, border, enabled ? Theme.FIELD : Theme.PANEL);
        int color = !enabled ? Theme.INK_4 : (confirming ? ACCENT : Theme.INK);
        Draw.text(graphics, font, Draw.trunc(font, label, w - 12),
                x + 8, y + (h - 9) / 2, color);
    }

    /** Slot column rendering (kept in a nested helper to bound the outer class). */
    private static final class SlotsDraw {
        static void drawSlots(GuiGraphicsExtractor graphics, Font font, int x, int y, int colW,
                              int rowH, int gap, int mouseX) {
            for (int i = 0; i < SLOT_COUNT; i++) {
                int ry = y + i * (rowH + gap);
                buttons.add(new Button(i, x, ry, colW, rowH));
                boolean isSelected = i == selected;
                boolean isActive = i == db.active;
                Draw.roundOutline(graphics, x, ry, colW, rowH, 7,
                        isSelected ? ACCENT : Theme.HAIR,
                        isSelected ? Theme.FIELD : Theme.PANEL);
                int badge = Math.min(24, rowH - 8);
                int bx = x + 6;
                int by = ry + (rowH - badge) / 2;
                if (isActive) {
                    Draw.roundRect(graphics, bx, by, badge, badge, 5, ACCENT);
                    String on = "ON";
                    Draw.text(graphics, font, on, bx + (badge - font.width(on)) / 2,
                            by + (badge - 9) / 2, 0xFF0B1220);
                } else {
                    Draw.roundOutline(graphics, bx, by, badge, badge, 5, Theme.LINE_2, Theme.PANEL);
                    String num = Integer.toString(i + 1);
                    Draw.text(graphics, font, num, bx + (badge - font.width(num)) / 2,
                            by + (badge - 9) / 2, Theme.INK_3);
                }
                String label = title(i);
                if (!label.isEmpty()) {
                    int tx = bx + badge + 8;
                    Draw.text(graphics, font, Draw.trunc(font, label, colW - badge - 22),
                            tx, ry + (rowH - 9) / 2, isSelected ? Theme.INK : Theme.INK_3);
                }
            }
        }
    }
}
