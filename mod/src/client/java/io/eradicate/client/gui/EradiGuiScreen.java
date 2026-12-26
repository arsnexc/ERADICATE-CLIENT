package io.eradicate.client.gui;

import com.mojang.blaze3d.platform.InputConstants;
import io.eradicate.client.catalog.Category;
import io.eradicate.client.config.ConfigManager;
import io.eradicate.client.gui.widget.CardWidget;
import io.eradicate.client.gui.widget.ColorRowWidget;
import io.eradicate.client.gui.widget.KeyRowWidget;
import io.eradicate.client.gui.widget.LabelWidget;
import io.eradicate.client.gui.widget.PaletteWidget;
import io.eradicate.client.gui.widget.RailWidget;
import io.eradicate.client.gui.widget.RangeRowWidget;
import io.eradicate.client.gui.widget.RowWidget;
import io.eradicate.client.gui.widget.SelectRowWidget;
import io.eradicate.client.gui.widget.SliderRowWidget;
import io.eradicate.client.gui.widget.SwitchRowWidget;
import io.eradicate.client.module.ClientModule;
import io.eradicate.client.module.ModuleManager;
import io.eradicate.client.module.Setting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.CharacterEvent;
import dev.sober.gui.ConfigPanel;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;

/**
 * The redesigned Eradicate ClickGUI, in-game: a left icon rail (logo tile,
 * category tiles, close tile), a top bar with search and the current tab's
 * module count, and a scrolling two-column grid of module cards. Clicking a
 * card (or its pill switch) toggles the module; the chevron expands its
 * settings — every catalogue setting rendered with the control the web UI
 * uses for its kind — plus a keybind row. A footer line shows the hovered
 * module's description or setting help, like the web menu.
 *
 * <p>Layout is rebuilt from scratch on structural changes (tab, search,
 * expand, colour popover) while row widgets read their setting live, so
 * toggles and drags never need a rebuild. Scrolling shifts content widgets
 * and culls the ones outside the viewport instead of scissoring.
 */
public class EradiGuiScreen extends Screen {

    private static final int RAIL_W = 58;
    private static final int TOP_H = 52;
    private static final int FOOTER_H = 20;
    private static final int PAD = 12;
    private static final int GAP = 10;
    private static final int ROW_H = 23;
    private static final int SECTION_H = 17;
    private static final int CARD_PAD_IN = 10;
    private static final int EDIT_W = 132;

    /** A content widget plus its un-scrolled Y position. */
    private static final class ContentItem {
        private final AbstractWidget widget;
        private int baseY;

        private ContentItem(AbstractWidget widget, int baseY) {
            this.widget = widget;
            this.baseY = baseY;
        }
    }

    private int panelX;
    private int panelY;
    private int panelW;
    private int panelH;

    private Category tab = Category.COMBAT;
    private String query = "";
    private final Set<String> expanded = new HashSet<>();
    private int scrollY;
    private int maxScroll;

    private EditBox searchBox;
    private final List<RailWidget> railTiles = new ArrayList<>();
    private final List<Category> railCategories = new ArrayList<>();
    private final List<ContentItem> content = new ArrayList<>();

    private boolean dragging;
    private double dragGrabX;
    private double dragGrabY;

    private boolean configPanelVisible;
    private int cfgX;
    private int cfgY;
    private int cfgW;
    private int cfgH;

    private ClientModule bindingModule;
    private Setting.KeySetting bindingSetting;
    private KeyRowWidget bindingWidget;
    private Setting.ColorSetting colorPicker;

    private final Runnable saveAction = ConfigManager::save;

    public EradiGuiScreen() {
        super(Component.literal("Eradicate"));
    }

    // ------------------------------------------------------------------ init

    @Override
    protected void init() {
        List<GuiEventListener> stale = new ArrayList<>(children());
        for (GuiEventListener child : stale) {
            removeWidget(child);
        }
        content.clear();
        bindingWidget = null;

        panelW = Math.min(760, Math.max(260, width - 24));
        panelH = Math.min(480, Math.max(210, height - 24));
        if (panelX == 0 && panelY == 0) {
            panelX = (width - panelW) / 2;
            panelY = (height - panelH) / 2;
        }
        panelX = clamp(panelX, 0, Math.max(0, width - panelW));
        panelY = clamp(panelY, 0, Math.max(0, height - panelH));

        buildChrome();
        rebuildContent();
    }

    private void refreshRailSelection() {
        for (int i = 0; i < railTiles.size(); i++) {
            railTiles.get(i).setSelected(railCategories.get(i) == tab);
        }
    }

    private void buildChrome() {
        int tileSize = 40;
        int step = 48;
        int startY = panelY + 60;
        int usedH = Category.values().length * step - 8;
        int avail = panelH - 60 - 56;
        if (usedH > avail) {
            step = Math.max(36, avail / Category.values().length);
            tileSize = Math.min(40, step - 8);
        }
        int tileX = panelX + (RAIL_W - tileSize) / 2;
        railTiles.clear();
        railCategories.clear();
        int i = 0;
        for (Category category : Category.values()) {
            Category cat = category;
            RailWidget tile = new RailWidget(tileX, startY + i * step, tileSize, cat, cat == tab, () -> {
                if (tab != cat) {
                    tab = cat;
                    refreshRailSelection();
                    scrollY = 0;
                    rebuildContent();
                }
            });
            railTiles.add(tile);
            railCategories.add(cat);
            addRenderableWidget(tile);
            i++;
        }
        RailWidget close = new RailWidget(tileX, panelY + panelH - 48, tileSize, null, false, this::onClose);
        addRenderableWidget(close);

        int searchW = Math.max(90, panelW - RAIL_W - 24 - 176);
        searchBox = new EditBox(font, panelX + RAIL_W + 12, panelY + (TOP_H - 22) / 2, searchW, 22,
                Component.literal("Search modules"));
        searchBox.setMaxLength(48);
        searchBox.setValue(query);
        searchBox.setResponder(text -> {
            query = text == null ? "" : text;
            scrollY = 0;
            rebuildContent();
        });
        addRenderableWidget(searchBox);
    }

    // ------------------------------------------------------------- rendering

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, width, height, Theme.SCREEN_DIM);

        Draw.roundOutline(graphics, panelX, panelY, panelW, panelH, 10, Theme.LINE_2, Theme.PANEL);
        graphics.fill(panelX + RAIL_W, panelY + 8, panelX + RAIL_W + 1, panelY + panelH - 8, Theme.HAIR);
        graphics.fill(panelX + RAIL_W, panelY + TOP_H, panelX + panelW - 8, panelY + TOP_H + 1, Theme.HAIR);
        graphics.fill(panelX, panelY + panelH - FOOTER_H, panelX + panelW, panelY + panelH - FOOTER_H + 1, Theme.HAIR);

        // Logo tile at the rail head.
        int tile = 40;
        int lx = panelX + (RAIL_W - tile) / 2;
        Draw.roundOutline(graphics, lx, panelY + 10, tile, tile, 10, Theme.LINE_2, Theme.FIELD);
        String logo = "\u00E6";
        Draw.textFakeBold(graphics, font, logo, panelX + RAIL_W / 2 - font.width(logo) / 2 - 1,
                panelY + 10 + (tile - Theme.TEXT_H) / 2, Theme.INK);

        // Top-bar stats at the right edge.
        String stats = tab.display() + " \u00B7 " + ModuleManager.countIn(tab) + " modules";
        Draw.textRight(graphics, font, stats, panelX + panelW - 12,
                panelY + (TOP_H - Theme.TEXT_H) / 2, Theme.INK_4);

        super.extractRenderState(graphics, mouseX, mouseY, partialTick);

        // Search placeholder (the field is empty exactly when query is).
        if (query.isEmpty() && searchBox != null) {
            Draw.text(graphics, font, "Search modules\u2026", searchBox.getX() + 7,
                    searchBox.getY() + (searchBox.getHeight() - Theme.TEXT_H) / 2, Theme.INK_4);
        }

        if (configPanelVisible) {
            ConfigPanel.draw(graphics, cfgX, cfgY, cfgW, cfgH, mouseX, mouseY);
        }

        // Scrollbar thumb.
        if (maxScroll > 0) {
            int viewH = panelH - TOP_H - FOOTER_H;
            int thumbH = Math.max(18, viewH * viewH / (viewH + maxScroll));
            int thumbY = panelY + TOP_H + (viewH - thumbH) * scrollY / Math.max(1, maxScroll);
            Draw.pill(graphics, panelX + panelW - 5, thumbY, 3, thumbH, Theme.THUMB_OFF);
        }

        // Footer: hovered module description / setting help.
        String hover = hoverText(mouseX, mouseY);
        if (!hover.isEmpty()) {
            Draw.text(graphics, font, Draw.trunc(font, hover, panelW - RAIL_W - 24),
                    panelX + RAIL_W + 12, panelY + panelH - FOOTER_H + (FOOTER_H - Theme.TEXT_H) / 2, Theme.INK_3);
        }
    }

    private String hoverText(int mouseX, int mouseY) {
        for (int i = content.size() - 1; i >= 0; i--) {
            AbstractWidget widget = content.get(i).widget;
            if (!widget.visible) {
                continue;
            }
            if (mouseX >= widget.getX() && mouseX <= widget.getX() + widget.getWidth()
                    && mouseY >= widget.getY() && mouseY <= widget.getY() + widget.getHeight()) {
                if (widget instanceof CardWidget card) {
                    return card.getModule().getDescription();
                }
                if (widget instanceof RowWidget row) {
                    String help = row.hoverText();
                    if (!help.isEmpty()) {
                        return help;
                    }
                }
            }
        }
        return "";
    }

    // --------------------------------------------------------------- content

    private void addContent(AbstractWidget widget, int baseY) {
        content.add(new ContentItem(widget, baseY));
        addRenderableWidget(widget);
    }

    private void rebuildContent() {
        for (ContentItem item : content) {
            removeWidget(item.widget);
        }
        content.clear();
        bindingWidget = null;

        int innerX = panelX + RAIL_W + PAD;
        int innerW = panelW - RAIL_W - PAD * 2;
        int top0 = panelY + TOP_H + PAD;
        ClientModule configsModule = ModuleManager.byId("configs");
        boolean wantPanel = tab == Category.INTERFACE && expanded.contains("configs")
                && configsModule != null
                && (query.isEmpty() || configsModule.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)));
        if (wantPanel) {
            int cardH = buildCard(configsModule, innerX, top0, innerW, true);
            configPanelVisible = true;
            cfgX = innerX;
            cfgY = top0 + cardH + GAP;
            cfgW = innerW;
            cfgH = Math.max(80, panelY + panelH - FOOTER_H - PAD - cfgY);
            maxScroll = 0;
            scrollY = 0;
            applyScroll();
            return;
        }
        if (configPanelVisible) {
            configPanelVisible = false;
            ConfigPanel.reset();
        }
        int cols = innerW >= 430 ? 2 : 1;
        int colW = (innerW - GAP * (cols - 1)) / cols;
        int top = panelY + TOP_H + PAD;
        int[] colH = new int[cols];

        for (ClientModule module : ModuleManager.inCategory(tab, query)) {
            int col = 0;
            for (int i = 1; i < cols; i++) {
                if (colH[i] < colH[col]) {
                    col = i;
                }
            }
            int x = innerX + col * (colW + GAP);
            int y = top + colH[col];
            int h = buildCard(module, x, y, colW, expanded.contains(module.getId()));
            colH[col] += h + GAP;
        }

        int total = 0;
        for (int h : colH) {
            total = Math.max(total, h);
        }
        int viewH = panelH - TOP_H - FOOTER_H;
        maxScroll = Math.max(0, total - GAP + PAD - viewH);
        scrollY = clamp(scrollY, 0, maxScroll);
        applyScroll();
    }

    private int cardHeight(ClientModule module, boolean expandedCard) {
        int h = CardWidget.HEADER_H;
        if (!expandedCard) {
            return h;
        }
        h += 4;
        String lastSection = null;
        for (Setting<?> setting : module.getSettings()) {
            String section = setting.getSection();
            if (!section.isEmpty() && !section.equals(lastSection)) {
                h += SECTION_H;
            }
            lastSection = section;
            h += ROW_H;
            if (setting instanceof Setting.ColorSetting colorSetting && colorSetting == colorPicker) {
                h += ROW_H;
            }
        }
        h += ROW_H + 6; // keybind row + bottom padding
        return h;
    }

    private int buildCard(ClientModule module, int x, int y, int w, boolean expandedCard) {
        int h = cardHeight(module, expandedCard);
        BooleanSupplier active = module::isEnabled;
        IntSupplier cardBg = () -> module.isEnabled() ? Theme.CARD_ON : Theme.CARD;

        CardWidget card = new CardWidget(x, y, w, h, module, expandedCard,
                () -> {
                    module.toggle();
                    ConfigManager.save();
                },
                () -> toggleExpand(module));
        addContent(card, y);
        if (!expandedCard) {
            return h;
        }

        int innerW = w - CARD_PAD_IN * 2;
        int rowX = x + CARD_PAD_IN;
        int cy = y + CardWidget.HEADER_H + 4;
        String lastSection = null;

        for (Setting<?> setting : module.getSettings()) {
            String section = setting.getSection();
            if (!section.isEmpty() && !section.equals(lastSection)) {
                LabelWidget header = new LabelWidget(rowX, cy, innerW, SECTION_H,
                        section.toUpperCase(Locale.ROOT), () -> Theme.INK_4, true);
                addContent(header, cy);
                cy += SECTION_H;
            }
            lastSection = section;

            if (setting instanceof Setting.BooleanSetting booleanSetting) {
                addContent(new SwitchRowWidget(rowX, cy, innerW, ROW_H, booleanSetting, active)
                        .onChange(saveAction), cy);
            } else if (setting instanceof Setting.DoubleSetting doubleSetting) {
                addContent(new SliderRowWidget(rowX, cy, innerW, ROW_H, doubleSetting, active, cardBg)
                        .onChange(saveAction), cy);
            } else if (setting instanceof Setting.RangeSetting rangeSetting) {
                addContent(new RangeRowWidget(rowX, cy, innerW, ROW_H, rangeSetting, active, cardBg)
                        .onChange(saveAction), cy);
            } else if (setting instanceof Setting.EnumSetting enumSetting) {
                addContent(new SelectRowWidget(rowX, cy, innerW, ROW_H, enumSetting, active)
                        .onChange(saveAction), cy);
            } else if (setting instanceof Setting.ColorSetting colorSetting) {
                addContent(new ColorRowWidget(rowX, cy, innerW, ROW_H, colorSetting, active,
                        () -> openColorPicker(colorSetting)), cy);
                if (colorSetting == colorPicker) {
                    int paletteY = cy + ROW_H;
                    PaletteWidget palette = new PaletteWidget(rowX + 2, paletteY + 2,
                            PaletteWidget.stripWidth(), ROW_H - 4, colorSetting, () -> {
                        colorPicker = null;
                        ConfigManager.save();
                        rebuildContent();
                    });
                    addContent(palette, paletteY + 2);
                    EditBox hexBox = new EditBox(font, rowX + PaletteWidget.stripWidth() + 10, paletteY + 1, 78, ROW_H - 2,
                            Component.literal("Hex"));
                    hexBox.setMaxLength(8);
                    hexBox.setValue(colorSetting.get());
                    hexBox.setResponder(text -> {
                        String parsed = parseHex(text);
                        if (parsed != null) {
                            colorSetting.setHex(parsed);
                            ConfigManager.save();
                        }
                    });
                    addContent(hexBox, paletteY + 1);
                    cy += ROW_H;
                }
            } else if (setting instanceof Setting.TextSetting textSetting) {
                LabelWidget label = new LabelWidget(rowX, cy, innerW - EDIT_W - 8, ROW_H,
                        textSetting.getLabel(),
                        () -> module.isEnabled() ? Theme.INK_2 : Theme.INK_3, false);
                addContent(label, cy);
                EditBox field = new EditBox(font, rowX + innerW - EDIT_W, cy + 1, EDIT_W, ROW_H - 2,
                        Component.literal(textSetting.getLabel()));
                field.setMaxLength(256);
                field.setValue(textSetting.get());
                field.setResponder(textSetting::set);
                // Text fields save on close/stop rather than per keystroke.
                addContent(field, cy + 1);
            } else if (setting instanceof Setting.KeySetting keySetting) {
                KeyRowWidget row = new KeyRowWidget(rowX, cy, innerW, ROW_H, keySetting.getLabel(),
                        () -> keyLabel(keySetting.getKeyMapping()), active);
                row.setOnArm(() -> armSettingBind(keySetting, row));
                row.setOnClear(() -> {
                    if (keySetting.getKeyMapping() != null) {
                        clearKey(keySetting.getKeyMapping());
                    }
                    if (bindingSetting == keySetting) {
                        clearBinding();
                    }
                });
                if (bindingSetting == keySetting) {
                    row.setArmed(true);
                    bindingWidget = row;
                }
                addContent(row, cy);
            }
            cy += ROW_H;
        }

        // The module's own keybind closes the expanded card.
        KeyRowWidget bindRow = new KeyRowWidget(rowX, cy, innerW, ROW_H, "Keybind",
                () -> keyLabel(module.getKeyMapping()), active);
        bindRow.setOnArm(() -> armModuleBind(module, bindRow));
        bindRow.setOnClear(() -> {
            if (module.getKeyMapping() != null) {
                clearKey(module.getKeyMapping());
            }
            if (bindingModule == module) {
                clearBinding();
            }
        });
        if (bindingModule == module) {
            bindRow.setArmed(true);
            bindingWidget = bindRow;
        }
        addContent(bindRow, cy);

        return h;
    }

    private void applyScroll() {
        int viewTop = panelY + TOP_H;
        int viewBottom = panelY + panelH - FOOTER_H;
        for (ContentItem item : content) {
            int yy = item.baseY - scrollY;
            item.widget.setY(yy);
            item.widget.visible = yy + item.widget.getHeight() > viewTop && yy < viewBottom;
        }
    }

    private void toggleExpand(ClientModule module) {
        if (!expanded.remove(module.getId())) {
            expanded.add(module.getId());
        }
        rebuildContent();
    }

    private void openColorPicker(Setting.ColorSetting setting) {
        colorPicker = colorPicker == setting ? null : setting;
        rebuildContent();
    }

    private static String parseHex(String text) {
        if (text == null) {
            return null;
        }
        String h = text.trim();
        if (h.startsWith("#")) {
            h = h.substring(1);
        }
        if (h.length() != 6) {
            return null;
        }
        for (int i = 0; i < h.length(); i++) {
            char c = h.charAt(i);
            boolean ok = (c >= '0' && c <= '9') || (c >= 'a' && c <= 'f') || (c >= 'A' && c <= 'F');
            if (!ok) {
                return null;
            }
        }
        return "#" + h.toLowerCase(Locale.ROOT);
    }

    // --------------------------------------------------------------- binding

    private void armModuleBind(ClientModule module, KeyRowWidget widget) {
        clearBinding();
        bindingModule = module;
        bindingSetting = null;
        bindingWidget = widget;
        widget.setArmed(true);
    }

    private void armSettingBind(Setting.KeySetting setting, KeyRowWidget widget) {
        clearBinding();
        bindingSetting = setting;
        bindingModule = null;
        bindingWidget = widget;
        widget.setArmed(true);
    }

    private void clearBinding() {
        if (bindingWidget != null) {
            bindingWidget.setArmed(false);
        }
        bindingWidget = null;
        bindingModule = null;
        bindingSetting = null;
    }

    private KeyMapping bindingMapping() {
        if (bindingSetting != null) {
            return bindingSetting.getKeyMapping();
        }
        return bindingModule == null ? null : bindingModule.getKeyMapping();
    }

    private static void applyKey(KeyMapping mapping, InputConstants.Key key) {
        mapping.setKey(key);
        KeyMapping.resetMapping();
        Minecraft.getInstance().options.save();
    }

    private static void clearKey(KeyMapping mapping) {
        applyKey(mapping, InputConstants.UNKNOWN);
    }

    private static String keyLabel(KeyMapping mapping) {
        if (mapping == null) {
            return "\u2014";
        }
        String label = mapping.getTranslatedKeyMessage().getString();
        if (label == null || label.isBlank() || label.equalsIgnoreCase("Unbound")) {
            return "\u2014";
        }
        return label;
    }

    // ----------------------------------------------------------------- input

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubled) {
        if (bindingModule != null || bindingSetting != null) {
            KeyMapping mapping = bindingMapping();
            if (mapping != null) {
                if (event.button() == 1) {
                    clearKey(mapping);
                } else {
                    applyKey(mapping, InputConstants.Type.MOUSE.getOrCreate(event.button()));
                }
            }
            clearBinding();
            return true;
        }
        if (configPanelVisible && ConfigPanel.click(event.x(), event.y(), event.button(), doubled)) {
            return true;
        }
        if (event.button() == 0 && isInDragArea(event.x(), event.y())) {
            dragging = true;
            dragGrabX = event.x() - panelX;
            dragGrabY = event.y() - panelY;
            return true;
        }
        return super.mouseClicked(event, doubled);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (bindingModule != null || bindingSetting != null) {
            KeyMapping mapping = bindingMapping();
            if (mapping != null) {
                if (event.isEscape()) {
                    clearKey(mapping);
                } else {
                    applyKey(mapping, InputConstants.getKey(event));
                }
            }
            clearBinding();
            return true;
        }
        if (configPanelVisible && ConfigPanel.key(event)) {
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (configPanelVisible && ConfigPanel.typed(event)) {
            return true;
        }
        return super.charTyped(event);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (dragging) {
            int newX = clamp((int) event.x() - (int) dragGrabX, 0, Math.max(0, width - panelW));
            int newY = clamp((int) event.y() - (int) dragGrabY, 0, Math.max(0, height - panelH));
            int dx = newX - panelX;
            int dy = newY - panelY;
            if (dx != 0 || dy != 0) {
                panelX = newX;
                panelY = newY;
                for (var child : children()) {
                    if (child instanceof AbstractWidget widget) {
                        widget.setX(widget.getX() + dx);
                        widget.setY(widget.getY() + dy);
                    }
                }
                for (ContentItem item : content) {
                    item.baseY += dy;
                }
            }
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        dragging = false;
        return super.mouseReleased(event);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        boolean overContent = mouseX >= panelX + RAIL_W && mouseX <= panelX + panelW
                && mouseY >= panelY + TOP_H && mouseY <= panelY + panelH - FOOTER_H;
        if (overContent && maxScroll > 0) {
            int next = clamp(this.scrollY + (int) Math.round(-scrollY * 30), 0, maxScroll);
            if (next != this.scrollY) {
                this.scrollY = next;
                applyScroll();
            }
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    private boolean isInDragArea(double x, double y) {
        if (y < panelY || y > panelY + TOP_H || x < panelX + RAIL_W || x > panelX + panelW) {
            return false;
        }
        if (searchBox != null
                && x >= searchBox.getX() - 6 && x <= searchBox.getX() + searchBox.getWidth() + 6) {
            return false;
        }
        return true;
    }

    @Override
    public void onClose() {
        clearBinding();
        ConfigManager.save();
        super.onClose();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
