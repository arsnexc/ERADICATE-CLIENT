// === dev/sober/gui/SettingsPane   (dev/sober/gui/SettingsPane.class)
final class SettingsPane extends java/lang/Object {
    private static final float NAME;
    private static final float VALUE;
    private static final float SMALL;
    private static final int PICKER_H;
    private static final Set OPEN_COLORS;
    private final class_437 host;
    private final class_310 client;
    private final List hits;
    private final Map animations;
    private final Map pressedAt;
    private Module module;
    private boolean preview;
    private float scroll;
    private float scrollTarget;
    private float content;
    private float view;
    private int boxX;
    private int boxY;
    private int boxW;
    private int boxH;
    private float opacity;
    private float delta;
    private SettingsPane$Hit dragging;
    private Setting editing;
    private String editBuffer;
    private Setting invalidSetting;
    private float hexX;
    private float hexW;
    private long invalidUntil;
    private boolean binding;
    private KeySetting keyBinding;
    private long swallowUntil;
    private boolean renaming;
    private String renameBuffer;
    private boolean typingCode;
    private String codeText;
    private Setting focused;
    private long focusedAt;
    private float focusOffset;
    private String tooltip;
    private Object hoverKey;
    static final SettingsPane$Palette DARK;
    private SettingsPane$Palette pal;
    private static final float TILE;
    private static final float TILE_GAP;
    private static final String CONFIG_NOTE;
    private static final String CONFIG_NOTE_TEXT;
    
    private int accent() {
            // stack=1 locals=1 len=2
        return dev/sober/gui/Theme.accent();
    }
    
     void palette(SettingsPane$Palette settingsPanePalette) {
            // stack=2 locals=2 len=4
        this.pal = settingsPanePalette;
        return;
    }
    
    private void well(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float, float float2) {
            // stack=9 locals=9 len=35
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, dev/sober/gui/MenuKit.alpha(dev/sober/gui/MenuKit.lerp(this.pal.soft(), this.pal.softHover(), float), float2));
        dev/sober/gui/Smooth.outline(class_332, int, int2, int3, int4, int5, dev/sober/gui/MenuKit.alpha(dev/sober/gui/MenuKit.lerp(this.pal.line(), this.pal.lineHover(), float), float2));
        return;
    }
    
    private void toggle(class_332 class_332, float float, float float2, float float3, float float4, float float5) {
            // stack=10 locals=15 len=175
        i7 = java/lang/Math.round(float);
        i8 = java/lang/Math.round(float2);
        i9 = java/lang/Math.round(float3);
        i10 = java/lang/Math.round(float4);
        if (this.pal.toggleOn() == 0) goto L46;
        goto L50;
          L46:
          L50:
        i11 = this.accent();
        if (this.pal.glow() == 0) goto L114;
        if (Float.compare(float5, 0.009999999776482582) <= 0) goto L114;
        dev/sober/gui/Smooth.glow(class_332, i7 + i9 / 2, i8 + i10 / 2, java/lang/Math.round((float) i9 * 0.75), this.c(dev/sober/gui/MenuKit.withAlpha(i11, java/lang/Math.round(85.0 * float5))));
          L114:
        dev/sober/gui/Smooth.rect(class_332, i7, i8, i9, i10, i10 / 2, this.c(dev/sober/gui/MenuKit.lerp(this.pal.toggleOff(), i11, float5)));
        if (this.pal.dark() == 0) goto L195;
        if (Float.compare(float5, 0.9900000095367432) >= 0) goto L195;
        dev/sober/gui/Smooth.outline(class_332, i7, i8, i9, i10, i10 / 2, this.c(dev/sober/gui/MenuKit.alpha(587202559, 1.0f - float5)));
          L195:
        i12 = i10 - 4;
        i13 = java/lang/Math.round((float) i7 + 2 + (float) i9 - i12 - 4 * float5);
        i14 = i11 >> 16 & 255 * 3 + i11 >> 8 & 255 * 6 + i11 & 255 / 10;
        dev/sober/gui/Smooth.rect(class_332, i13, i8 + 3, i12, i12, i12 / 2, this.c(939524096));
        if (i14 <= 205) goto L313;
        goto L314;
          L313:
          L314:
        dev/sober/gui/Smooth.rect(i13, i8 + 2, i12, i12, i12 / 2, this, 1.c(dev/sober/gui/MenuKit.lerp(-15395042, 1, float5)));
        return;
    }
    
     void <init>(class_437 class_437) {
            // stack=3 locals=2 len=45
        super();
        this.client = net/minecraft/class_310.method_1551();
        new java/util/ArrayList();
        this.hits = new java/util/ArrayList();
        new java/util/HashMap();
        this.animations = new java/util/HashMap();
        new java/util/HashMap();
        this.pressedAt = new java/util/HashMap();
        this.preview = 1;
        this.opacity = 1.0f;
        this.editBuffer = '';
        this.renameBuffer = '';
        this.codeText = '';
        this.focusOffset = -1.0;
        this.pal = dev/sober/gui/SettingsPane.DARK;
        this.host = class_437;
        return;
    }
    
     Module module() {
            // stack=1 locals=1 len=3
        return this.module;
    }
    
     void show(Module module) {
            // stack=2 locals=2 len=28
        if (module == this.module) goto L48;
        this.commit();
        this.module = module;
        this.scroll = 0.0f;
        this.scrollTarget = 0.0f;
        this.focused = null;
        this.focusOffset = -1.0;
        this.binding = 0;
        this.keyBinding = null;
          L48:
        return;
    }
    
     void preview(boolean boolean) {
            // stack=2 locals=2 len=4
        this.preview = boolean;
        return;
    }
    
     void bindNow() {
            // stack=2 locals=1 len=11
        if (this.module == null) goto L22;
        if (dev/sober/gui/MenuFace.binding(this.module) == 0) goto L22;
        this.binding = 1;
          L22:
        return;
    }
    
     boolean binding() {
            // stack=1 locals=1 len=3
        return this.binding;
    }
    
     void focus(Setting setting) {
            // stack=3 locals=2 len=10
        this.focused = setting;
        this.focusedAt = java/lang/System.currentTimeMillis();
        this.focusOffset = -1.0;
        return;
    }
    
     String tooltip() {
            // stack=1 locals=1 len=3
        return this.tooltip;
    }
    
     Object hoverKey() {
            // stack=1 locals=1 len=3
        return this.hoverKey;
    }
    
     boolean typing() {
            // stack=1 locals=1 len=25
        if ((this.module instanceof dev/sober/gui/ConfigPanel) == 0) goto L14;
        return dev/sober/gui/ConfigPanel.typing();
          L14:
        if (this.editing != null) goto L49;
        if (this.renaming != 0) goto L49;
        if (this.typingCode != 0) goto L49;
        if (this.binding != 0) goto L49;
        if (this.keyBinding == null) goto L53;
          L49:
        goto L54;
          L53:
          L54:
        return 0;
    }
    
     boolean contains(double double, double double2) {
            // stack=4 locals=5 len=34
        if (Double.compare(double, (double) this.boxX) < 0) goto L54;
        if (Double.compare(double2, (double) this.boxY) < 0) goto L54;
        if (Double.compare(double, (double) this.boxX + this.boxW) >= 0) goto L54;
        if (Double.compare(double2, (double) this.boxY + this.boxH) >= 0) goto L54;
        goto L55;
          L54:
          L55:
        return 0;
    }
    
     float contentHeight() {
            // stack=1 locals=1 len=3
        return this.content;
    }
    
    private float anim(String s, Object object, boolean boolean, float float) {
            // stack=4 locals=7 len=37
        new dev/sober/gui/SettingsPane$Key(s, object);
        o5 = new dev/sober/gui/SettingsPane$Key(s, object);
        if (boolean == 0) goto L25;
        goto L26;
          L25:
          L26:
        if (boolean == 0) goto L48;
        goto L49;
          L48:
          L49:
        f6 = dev/sober/gui/MenuKit.approach(1.0f, 0.0f, float, this.delta);
        this.animations.put(o5, java/lang/Float.valueOf(f6));
        return f6;
    }
    
    private float press(Object object) {
            // stack=6 locals=3 len=22
        o2 = ((java/lang/Long) this.pressedAt.get(object));
        if (o2 != null) goto L22;
        goto L41;
          L22:
          L41:
        return java/lang/Math.max(0.0f, 1.0f - (float) java/lang/System.nanoTime() - o2.longValue() / 210000000.0);
    }
    
    private int c(int int) {
            // stack=2 locals=2 len=5
        return dev/sober/gui/MenuKit.alpha(int, this.opacity);
    }
    
    private void text(class_332 class_332, String s, float float, float float2, float float3, int int, boolean boolean) {
            // stack=7 locals=8 len=11
        dev/sober/gui/MenuKit.text(class_332, s, float, float2, float3, this.c(int), boolean);
        return;
    }
    
    private void rect(class_332 class_332, float float, float float2, float float3, float float4, int int, int int2) {
            // stack=8 locals=8 len=15
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(float), java/lang/Math.round(float2), java/lang/Math.round(float3), java/lang/Math.round(float4), int, this.c(int2));
        return;
    }
    
    private void outline(class_332 class_332, float float, float float2, float float3, float float4, int int, int int2) {
            // stack=8 locals=8 len=15
        dev/sober/gui/Smooth.outline(class_332, java/lang/Math.round(float), java/lang/Math.round(float2), java/lang/Math.round(float3), java/lang/Math.round(float4), int, this.c(int2));
        return;
    }
    
    private void hit(SettingsPane$Kind settingsPaneKind, float float, float float2, float float3, float float4, Object object, int int) {
            // stack=10 locals=12 len=42
        f8 = (float) this.boxY;
        f9 = (float) this.boxY + this.boxH;
        f10 = java/lang/Math.max(float2, f8);
        f11 = java/lang/Math.min(float2 + float4, f9);
        if (Float.compare(f11, f10) <= 0) goto L78;
        new dev/sober/gui/SettingsPane$Hit(settingsPaneKind, float, f10, float3, f11 - f10, object, int);
        this.hits.add(new dev/sober/gui/SettingsPane$Hit(settingsPaneKind, float, f10, float3, f11 - f10, object, int));
          L78:
        return;
    }
    
    private SettingsPane$Hit hitAt(double double, double double2) {
            // stack=5 locals=6 len=27
        i5 = this.hits.size() - 1;
          L13:
        if (i5 < 0) goto L61;
        if (((dev/sober/gui/SettingsPane$Hit) this.hits.get(i5)).contains(double, double2) == 0) goto L55;
        return ((dev/sober/gui/SettingsPane$Hit) this.hits.get(i5));
          L55:
        i5 += 255;
        goto L13;
          L61:
        return null;
    }
    
    private void hover(Object object, String s) {
            // stack=2 locals=3 len=7
        this.hoverKey = object;
        this.tooltip = s;
        return;
    }
    
    private List visibleSettings() {
            // stack=2 locals=4 len=31
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        if (this.module != null) goto L17;
        return o1;
          L17:
        o2 = dev/sober/gui/MenuFace.rows(this.module).iterator();
          L30:
        if (o2.hasNext() == 0) goto L67;
        o3 = ((dev/sober/setting/Setting) o2.next());
        if (o3.isVisible() == 0) goto L64;
        o1.add(o3);
          L64:
        goto L30;
          L67:
        return o1;
    }
    
    private float rowHeight(Setting setting) {
            // stack=7 locals=4 len=32
        if ((setting instanceof dev/sober/setting/IntSetting) == 0) goto L12;
        goto L15;
          L12:
          L15:
        f2 = 22.0;
        if ((setting instanceof dev/sober/setting/ColorSetting) == 0) goto L65;
        o3 = ((dev/sober/setting/ColorSetting) setting);
        new dev/sober/gui/SettingsPane$Key('picker', o3);
        f2 = f2 + 76.0 * ((java/lang/Float) this.animations.getOrDefault(new dev/sober/gui/SettingsPane$Key('picker', o3), java/lang/Float.valueOf(0.0f))).floatValue();
          L65:
        return f2;
    }
    
    private boolean grouped(List list) {
            // stack=2 locals=5 len=28
        o2 = null;
        o3 = list.iterator();
          L9:
        if (o3.hasNext() == 0) goto L59;
        o4 = ((dev/sober/setting/Setting) o3.next());
        if (o2 != null) goto L42;
        o2 = o4.getGroup();
        goto L56;
          L42:
        if (o2.equals(o4.getGroup()) != 0) goto L56;
        return 1;
          L56:
        goto L9;
          L59:
        return 0;
    }
    
     void render(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6, float float, float float2) {
            // stack=10 locals=33 len=911
        if ((this.module instanceof dev/sober/gui/ConfigPanel) == 0) goto L29;
        dev/sober/gui/ConfigPanel.draw(class_332, int, int2, int3, int4, int5, int6, float, float2);
        return;
          L29:
        this.opacity = float;
        this.delta = float2;
        this.boxX = int;
        this.boxY = int2;
        this.boxW = int3;
        this.boxH = int4;
        this.hits.clear();
        this.tooltip = null;
        this.hoverKey = null;
        if (this.module == null) goto L1800;
        if (Float.compare(float, 0.009999999776482582) <= 0) goto L1800;
        this.view = (float) int4;
        i10 = this.contains((double) int5, (double) int6);
        if (i10 == 0) goto L126;
        goto L129;
          L126:
          L129:
        i11 = -10000;
        if (i10 == 0) goto L141;
        goto L144;
          L141:
          L144:
        i12 = -10000;
        o13 = this.visibleSettings();
        i14 = this.grouped(o13);
        i15 = 0;
        o18 = this.module;
        if ((o18 instanceof dev/sober/module/Status) == 0) goto L199;
        o17 = ((dev/sober/module/Status) o18);
        goto L202;
          L199:
          L202:
        o16 = java/util/List.of();
        if (i15 == 0) goto L213;
        goto L220;
          L213:
          L220:
        o17 = dev/sober/gui/MenuKit.presetCount(this.module);
        if (this.preview == 0) goto L243;
        if (dev/sober/gui/ModulePreview.supports(this.module) == 0) goto L243;
        goto L244;
          L243:
          L244:
        o18 = 0;
        if (o18 == 0) goto L269;
        goto L270;
          L269:
          L270:
        f19 = 0.0f;
        f20 = 0.0f;
        if (o18 == 0) goto L291;
        f20 = f20 + f19 + 5.0;
          L291:
        if (i15 == 0) goto L307;
        f20 = f20 + this.configHeight(int3);
          L307:
        if (o16.isEmpty() != 0) goto L342;
        f20 = f20 + 16.0 + (float) o16.size() * 32.0 + 6.0;
          L342:
        if (o17 <= 0) goto L367;
        f20 = f20 + 16.0 + this.presetRowsHeight(int3, o17) + 4.0;
          L367:
        o21 = null;
        f22 = -1.0;
        o23 = o13.iterator();
          L383:
        if (o23.hasNext() == 0) goto L465;
        o24 = ((dev/sober/setting/Setting) o23.next());
        if (i14 == 0) goto L438;
        if (o24.getGroup().equals(o21) != 0) goto L438;
        o21 = o24.getGroup();
        f20 = f20 + 18.0;
          L438:
        if (o24 != this.focused) goto L451;
        f22 = f20;
          L451:
        f20 = f20 + this.rowHeight(o24);
        goto L383;
          L465:
        if (dev/sober/gui/MenuFace.binding(this.module) == 0) goto L482;
        f20 = f20 + 30.0;
          L482:
        f32 = dusk/SkinLayout.trim(this.module.name, f19, f20, int4);
        f19 = f19 - f32;
        this.content = f20 - f32;
        if (this.focused == null) goto L563;
        if (Float.compare(f22, 0.0f) < 0) goto L563;
        if (Float.compare(this.focusOffset, 0.0f) >= 0) goto L563;
        this.focusOffset = f22;
        this.scrollTarget = java/lang/Math.max(0.0f, f22 - (float) int4 * 0.30000001192092896);
          L563:
        this.scrollTarget = java/lang/Math.max(0.0f, java/lang/Math.min(this.scrollTarget, java/lang/Math.max(0.0f, this.content - this.view)));
        this.scroll = dev/sober/gui/MenuKit.approach(this.scroll, this.scrollTarget, 16.0, float2);
        class_332.method_44379(int - 6, int2, int + int3 + 6, int2 + int4);
        o23 = (float) int2 - this.scroll;
        if (o18 == 0) goto L765;
        if (Float.compare(o23 + f19, (float) int2) < 0) goto L754;
        if (Float.compare(o23, (float) int2 + int4) > 0) goto L754;
        dev/sober/gui/ScrollPreview.draw(class_332, this.module, (float) int, o23, (float) int3, f19, float);
        o24 = dev/sober/gui/ModulePreview.subtitle(this.module);
        if (o24.isEmpty() == 0) goto L709;
        goto L716;
          L709:
          L716:
        o25 = [lambda: makeConcatWithConstants(o24)];
        dev/sober/gui/MenuKit.chip(class_332, dev/sober/gui/MenuKit.fit(o25, (float) int3 - 24, 0.6200000047683716, 1), (float) int + 6, o23 + f19 - 17.0, 0.6200000047683716, float);
          L754:
        o23 = o23 + f19 + 5.0;
          L765:
        if (i15 == 0) goto L786;
        o23 = this.drawConfigs(class_332, int, o23, int3, i11, i12);
          L786:
        if (o16.isEmpty() != 0) goto L1327;
        o25 = this.module;
        if ((o25 instanceof dev/sober/module/Status) == 0) goto L1327;
        o24 = ((dev/sober/module/Status) o25);
        this.text(class_332, dev/sober/gui/MenuKit.label(o24.statusTitle()), (float) int + 2, o23 + 3.0, 0.6200000047683716, this.pal.faint(), 1);
        o23 = o23 + 16.0;
        o25 = 0;
          L863:
        if (o25 >= o16.size()) goto L1306;
        o26 = ((dev/sober/module/Status$Row) o16.get(o25));
        f27 = o23 + (float) o25 * 32.0;
        if (Float.compare(f27 + 28.0, (float) int2) < 0) goto L1300;
        if (Float.compare(f27, (float) int2 + int4) > 0) goto L1300;
        if (i11 < int) goto L965;
        if (i11 >= int + int3) goto L965;
        if (Float.compare((float) i12, f27) < 0) goto L965;
        if (Float.compare((float) i12, f27 + 28.0) >= 0) goto L965;
        goto L966;
          L965:
          L966:
        i28 = 0;
        f29 = this.anim('status', [lambda: makeConcatWithConstants(this.module.name, o25)], i28, 12.0);
        this.well(class_332, int, java/lang/Math.round(f27), int3, 28, 7, f29, float);
        f30 = this.press([lambda: makeConcatWithConstants(o25)]);
        if (Float.compare(f30, 0.0f) <= 0) goto L1070;
        this.rect(class_332, (float) int, f27, (float) int3, 28.0, 7, dev/sober/gui/MenuKit.withAlpha(this.accent(), java/lang/Math.round(60.0 * f30)));
          L1070:
        f31 = dev/sober/gui/MenuKit.width(o26.badge(), 0.6200000047683716, 1) + 10.0;
        this.rect(class_332, (float) int + int3 - 6 - f31, f27 + 8.0, f31, 12.0, 6, o26.badgeColor());
        this.text(class_332, o26.badge(), (float) int + int3 - 1 - f31, f27 + 10.0, 0.6200000047683716, 1, 1);
        this.text(class_332, dev/sober/gui/MenuKit.fit(o26.title(), (float) int3 - f31 - 22.0, 0.7400000095367432, 1), (float) int + 7, f27 + 4.0, 0.7400000095367432, this.pal.text(), 1);
        this.text(class_332, dev/sober/gui/MenuKit.fit(o26.detail(), (float) int3 - f31 - 22.0, 0.6200000047683716, 0), (float) int + 7, f27 + 16.0, 0.6200000047683716, dev/sober/gui/MenuKit.lerp(this.pal.muted(), this.accent(), f29), 0);
        this.hit(dev/sober/gui/SettingsPane$Kind.STATUS, (float) int, f27, (float) int3, 28.0, o26.link(), o25);
        if (i28 == 0) goto L1300;
        this.hover([lambda: makeConcatWithConstants(o25)], o24.statusDescription());
          L1300:
        o25 += 1;
        goto L863;
          L1306:
        o23 = o23 + (float) o16.size() * 32.0 + 6.0;
          L1327:
        if (o17 <= 0) goto L1393;
        this.text(class_332, dev/sober/gui/MenuFace.header(this.module), (float) int + 2, o23 + 3.0, 0.6200000047683716, this.pal.faint(), 1);
        o23 = o23 + 16.0;
        o23 = this.drawPresets(class_332, int, o23, int3, o17, i11, i12) + 4.0;
          L1393:
        o21 = null;
        o24 = o13.iterator();
          L1405:
        if (o24.hasNext() == 0) goto L1569;
        o25 = ((dev/sober/setting/Setting) o24.next());
        if (i14 == 0) goto L1513;
        if (o25.getGroup().equals(o21) != 0) goto L1513;
        o21 = o25.getGroup();
        if (Float.compare(o23 + 18.0, (float) int2) < 0) goto L1505;
        if (Float.compare(o23, (float) int2 + int4) > 0) goto L1505;
        this.text(class_332, dev/sober/gui/MenuKit.label(o21), (float) int + 2, o23 + 6.0, 0.6200000047683716, this.pal.faint(), 1);
          L1505:
        o23 = o23 + 18.0;
          L1513:
        o26 = this.rowHeight(o25);
        if (Float.compare(o23 + o26, (float) int2) < 0) goto L1559;
        if (Float.compare(o23, (float) int2 + int4) > 0) goto L1559;
        this.drawSetting(class_332, o25, int, o23, int3, i11, i12);
          L1559:
        o23 = o23 + o26;
        goto L1405;
          L1569:
        if (dev/sober/gui/MenuFace.binding(this.module) == 0) goto L1626;
        if (Float.compare(o23 + 30.0, (float) int2) < 0) goto L1619;
        if (Float.compare(o23, (float) int2 + int4) > 0) goto L1619;
        this.drawBind(class_332, int, o23 + 6.0, int3, i11, i12);
          L1619:
        o23 = o23 + 30.0;
          L1626:
        if (o13.isEmpty() == 0) goto L1698;
        if (o17 != 0) goto L1698;
        if (i15 != 0) goto L1698;
        if (o16.isEmpty() == 0) goto L1698;
        if (o18 != 0) goto L1698;
        if (dev/sober/gui/MenuFace.binding(this.module) != 0) goto L1698;
        this.text(class_332, 'No settings', (float) int + 2, (float) int2 + 6, 0.7400000095367432, this.pal.muted(), 0);
          L1698:
        class_332.method_44380();
        if (Float.compare(this.content, this.view + 1.0f) <= 0) goto L1800;
        o24 = (float) int4 - 4.0;
        o25 = java/lang/Math.max(18.0, o24 * this.view / this.content);
        o26 = (float) int2 + 2.0f + o24 - o25 * this.scroll / java/lang/Math.max(1.0f, this.content - this.view);
        this.rect(class_332, (float) int + int3 + 3, o26, 2.0f, o25, 1, this.pal.lineHover());
          L1800:
        return;
    }
    
    private int tileColumns(int int) {
            // stack=3 locals=2 len=10
        return java/lang/Math.max(1, (int) (float) int + 4.0 / 34.0);
    }
    
    private float presetRowsHeight(int int, int int2) {
            // stack=4 locals=7 len=70
        if (dev/sober/gui/MenuKit.presetIcons(this.module) == 0) goto L31;
        return (float) int2 + this.tileColumns(int) - 1 / this.tileColumns(int) * 34.0;
          L31:
        f3 = 0.0f;
        f4 = 1.0f;
        i5 = 0;
          L39:
        if (i5 >= int2) goto L110;
        f6 = java/lang/Math.min((float) int, dev/sober/gui/NamedPresets.width(dev/sober/gui/MenuKit.presetName(this.module, i5), 0.7400000095367432, 1) + 16.0);
        if (Float.compare(f3, 0.0f) <= 0) goto L95;
        if (Float.compare(f3 + f6, (float) int) <= 0) goto L95;
        f4 = f4 + 1.0f;
        f3 = 0.0f;
          L95:
        f3 = f3 + f6 + 2.0;
        i5 += 1;
        goto L39;
          L110:
        return f4 * 19.0;
    }
    
    private float drawTiles(class_332 class_332, int int, float float, int int2, int int3, int int4, int int5) {
            // stack=10 locals=18 len=240
        i8 = this.tileColumns(int2);
        f9 = (float) int + (float) int2 - (float) i8 * 34.0 - 4.0 / 2.0f;
        i10 = this.accent();
        i11 = 0;
          L38:
        if (i11 >= int3) goto L459;
        f12 = f9 + (float) i11 % i8 * 34.0;
        f13 = float + (float) i11 / i8 * 34.0;
        if (Float.compare(f13 + 30.0, (float) this.boxY) < 0) goto L453;
        if (Float.compare(f13, (float) this.boxY + this.boxH) > 0) goto L453;
        i14 = dev/sober/gui/MenuKit.presetActive(this.module, i11);
        if (Float.compare((float) int4, f12) < 0) goto L161;
        if (Float.compare((float) int4, f12 + 30.0) >= 0) goto L161;
        if (Float.compare((float) int5, f13) < 0) goto L161;
        if (Float.compare((float) int5, f13 + 30.0) >= 0) goto L161;
        goto L162;
          L161:
          L162:
        i15 = 0;
        f16 = this.anim('preset', [lambda: makeConcatWithConstants(this.module.name, i11)], i15, 14.0);
        f17 = this.anim('presetOn', [lambda: makeConcatWithConstants(this.module.name, i11)], i14, 14.0);
        this.rect(class_332, f12, f13, 30.0, 30.0, 7, dev/sober/gui/MenuKit.lerp(this.pal.soft(), this.pal.softHover(), f16));
        if (Float.compare(f17, 0.009999999776482582) <= 0) goto L343;
        if (this.pal.glow() == 0) goto L318;
        dev/sober/gui/Smooth.glow(class_332, java/lang/Math.round(f12 + 15.0), java/lang/Math.round(f13 + 15.0), java/lang/Math.round(21.0), this.c(dev/sober/gui/MenuKit.withAlpha(i10, java/lang/Math.round(48.0 * f17))));
          L318:
        this.outline(class_332, f12, f13, 30.0, 30.0, 7, dev/sober/gui/MenuKit.alpha(i10, f17));
        goto L371;
          L343:
        this.outline(class_332, f12, f13, 30.0, 30.0, 7, dev/sober/gui/MenuKit.alpha(this.pal.line(), 0.6000000238418579));
          L371:
        dev/sober/gui/MenuKit.presetItem(class_332, dev/sober/gui/MenuKit.presetIcon(this.module, i11), f12 + 15.0, f13 + 15.0 - f16, 22.0 + 2.0f * f16);
        this.hit(dev/sober/gui/SettingsPane$Kind.PRESET, f12, f13, 30.0, 30.0, this.module, i11);
        if (i15 == 0) goto L453;
        this.hover([lambda: makeConcatWithConstants(i11)], dev/sober/gui/MenuKit.presetName(this.module, i11));
          L453:
        i11 += 1;
        goto L38;
          L459:
        return float + (float) int3 + i8 - 1 / i8 * 34.0;
    }
    
    private float drawPresets(class_332 class_332, int int, float float, int int2, int int3, int int4, int int5) {
            // stack=10 locals=20 len=249
        if (dev/sober/gui/MenuKit.presetIcons(this.module) == 0) goto L26;
        return this.drawTiles(class_332, int, float, int2, int3, int4, int5);
          L26:
        f8 = 0.0f;
        f9 = 0.0f;
        i10 = this.accent();
        i11 = 0;
          L41:
        if (i11 >= int3) goto L498;
        o12 = dev/sober/gui/MenuKit.presetName(this.module, i11);
        f13 = java/lang/Math.min((float) int2, dev/sober/gui/NamedPresets.width(o12, 0.7400000095367432, 1) + 16.0);
        if (Float.compare(f8, 0.0f) <= 0) goto L109;
        if (Float.compare(f8 + f13, (float) int2) <= 0) goto L109;
        f8 = 0.0f;
        f9 = f9 + 19.0;
          L109:
        f14 = (float) int + f8;
        f15 = float + f9;
        i16 = dev/sober/gui/MenuKit.presetActive(this.module, i11);
        if (Float.compare((float) int4, f14) < 0) goto L180;
        if (Float.compare((float) int4, f14 + f13) >= 0) goto L180;
        if (Float.compare((float) int5, f15) < 0) goto L180;
        if (Float.compare((float) int5, f15 + 17.0) >= 0) goto L180;
        goto L181;
          L180:
          L181:
        i17 = 0;
        f18 = this.anim('preset', [lambda: makeConcatWithConstants(this.module.name, i11)], i17, 14.0);
        f19 = this.anim('presetOn', [lambda: makeConcatWithConstants(this.module.name, i11)], i16, 14.0);
        if (this.pal.glow() == 0) goto L307;
        if (Float.compare(f19, 0.009999999776482582) <= 0) goto L307;
        dev/sober/gui/Smooth.glow(class_332, java/lang/Math.round(f14 + f13 / 2.0f), java/lang/Math.round(f15 + 8.5), java/lang/Math.round(f13 * 0.6000000238418579), this.c(dev/sober/gui/MenuKit.withAlpha(i10, java/lang/Math.round(64.0 * f19))));
          L307:
        this.rect(class_332, f14, f15, f13, 17.0, 8, dev/sober/gui/MenuKit.lerp(dev/sober/gui/MenuKit.lerp(this.pal.soft(), this.pal.softHover(), f18), i10, f19));
        if (Float.compare(f19, 0.9900000095367432) >= 0) goto L387;
        this.outline(class_332, f14, f15, f13, 17.0, 8, dev/sober/gui/MenuKit.alpha(this.pal.line(), 1.0f - f19));
          L387:
        dev/sober/gui/NamedPresets.label(this, class_332, dev/sober/gui/NamedPresets.fit(o12, f13 - 12.0, 0.7400000095367432, 1), f14 + 8.0, f15 + 5.0, 0.7400000095367432, dev/sober/gui/MenuKit.lerp(this.pal.text(), -15069650, f19), 1);
        this.hit(dev/sober/gui/SettingsPane$Kind.PRESET, f14, f15, f13, 17.0, this.module, i11);
        if (i17 == 0) goto L481;
        this.hover([lambda: makeConcatWithConstants(i11)], dev/sober/gui/MenuKit.presetDescription(this.module));
          L481:
        f8 = f8 + f13 + 2.0;
        i11 += 1;
        goto L41;
          L498:
        return float + f9 + 19.0;
    }
    
    private void drawSetting(class_332 class_332, Setting setting, int int, float float, int int2, int int3, int int4) {
            // stack=10 locals=28 len=978
        if ((setting instanceof dev/sober/setting/ColorSetting) == 0) goto L38;
        o9 = ((dev/sober/setting/ColorSetting) setting);
        goto L39;
          L38:
          L39:
        f8 = 0.0f;
        if ((setting instanceof dev/sober/setting/IntSetting) == 0) goto L53;
        goto L56;
          L53:
          L56:
        o9 = 22.0;
        f10 = o9 + 76.0 * f8;
        if (int3 < int - 4) goto L113;
        if (int3 >= int + int2 + 4) goto L113;
        if (Float.compare((float) int4, float) < 0) goto L113;
        if (Float.compare((float) int4, float + o9) >= 0) goto L113;
        goto L114;
          L113:
          L114:
        i11 = 0;
        f12 = this.anim('setting', setting, i11, 12.0);
        if (Float.compare(f12, 0.009999999776482582) > 0) goto L147;
        if (Float.compare(f8, 0.009999999776482582) <= 0) goto L189;
          L147:
        this.rect(class_332, (float) int - 4, float + 1.0f, (float) int2 + 8, f10 - 2.0f, 7, dev/sober/gui/MenuKit.alpha(this.pal.hover(), java/lang/Math.max(f12, f8)));
          L189:
        f13 = this.press(setting);
        if (Float.compare(f13, 0.0f) <= 0) goto L244;
        this.rect(class_332, (float) int - 4, float + 1.0f, (float) int2 + 8, o9 - 2.0f, 7, dev/sober/gui/MenuKit.withAlpha(this.accent(), java/lang/Math.round(50.0 * f13)));
          L244:
        if (setting != this.focused) goto L370;
        f14 = (float) java/lang/System.currentTimeMillis() - this.focusedAt / 1000.0;
        f15 = java/lang/Math.max(0.0f, 1.0f - f14 / 1.600000023841858);
        if (Float.compare(f15, 0.0f) <= 0) goto L370;
        this.rect(class_332, (float) int - 4, float + 1.0f, (float) int2 + 8, o9 - 2.0f, 7, dev/sober/gui/MenuKit.withAlpha(this.accent(), java/lang/Math.round(70.0 * f15)));
        this.outline(class_332, (float) int - 4, float + 1.0f, (float) int2 + 8, o9 - 2.0f, 7, dev/sober/gui/MenuKit.withAlpha(this.accent(), java/lang/Math.round(200.0 * f15)));
          L370:
        if (i11 == 0) goto L384;
        this.hover(setting, setting.description);
          L384:
        f14 = this.accent();
        f15 = (float) int + int2;
        if ((setting instanceof dev/sober/setting/IntSetting) == 0) goto L830;
        o16 = ((dev/sober/setting/IntSetting) setting);
        o17 = o16.display();
        f18 = dev/sober/gui/MenuKit.width(o17, 0.7400000095367432, 1);
        this.text(class_332, dev/sober/gui/MenuKit.fit(setting.name, (float) int2 - f18 - 10.0, 0.800000011920929, 1), (float) int, float + 4.0, 0.800000011920929, this.pal.text(), 1);
        if (this.pal.dark() == 0) goto L508;
        goto L510;
          L508:
          L510:
        class_332.text(o17, f15 - f18, float + 4.5, 0.7400000095367432, dev/sober/gui/MenuKit.lerp(f14, 1, 0.44999998807907104), f14, 1);
        f19 = (float) ((java/lang/Integer) o16.get()).intValue() - o16.min / (float) java/lang/Math.max(1, o16.max - o16.min);
        new dev/sober/gui/SettingsPane$Key('slider', setting);
        o20 = new dev/sober/gui/SettingsPane$Key('slider', setting);
        f21 = dev/sober/gui/MenuKit.approach(((java/lang/Float) this.animations.getOrDefault(o20, java/lang/Float.valueOf(f19))).floatValue(), f19, 20.0, this.delta);
        this.animations.put(o20, java/lang/Float.valueOf(f21));
        f22 = float + 19.0;
        this.rect(class_332, (float) int, f22, (float) int2, 3.0, 1, this.pal.track());
        if (Float.compare(f21, 0.0f) <= 0) goto L682;
        this.rect(class_332, (float) int, f22, java/lang/Math.max(3.0, (float) int2 * f21), 3.0, 1, f14);
          L682:
        f23 = (float) int + (float) int2 * f21;
        if (this.pal.glow() == 0) goto L734;
        dev/sober/gui/Smooth.glow(class_332, java/lang/Math.round(f23), java/lang/Math.round(f22 + 1.5), 9, this.c(dev/sober/gui/MenuKit.withAlpha(f14, 96)));
          L734:
        this.rect(class_332, f23 - 4.0, f22 - 2.5, 8.0, 8.0, 4, this.pal.knob());
        if (this.pal.dark() != 0) goto L804;
        this.outline(class_332, f23 - 4.0, f22 - 2.5, 8.0, 8.0, 4, this.pal.lineHover());
          L804:
        this.hit(dev/sober/gui/SettingsPane$Kind.SETTING, (float) int - 4, float, (float) int2 + 8, o9, setting, 0);
        goto L1979;
          L830:
        o17 = (float) int2 * 0.5600000023841858 - (float) (setting instanceof dev/sober/setting/StringSetting) | (setting instanceof dev/sober/setting/ItemSetting) * 0.10999999940395355;
        this.text(class_332, dev/sober/gui/MenuKit.fit(setting.name, o17, 0.800000011920929, 1), (float) int, float + 7.0, 0.800000011920929, this.pal.text(), 1);
        if ((setting instanceof dev/sober/setting/BoolSetting) == 0) goto L954;
        f18 = ((dev/sober/setting/BoolSetting) setting);
        o20 = this.anim('bool', setting, ((java/lang/Boolean) f18.get()).booleanValue(), 15.0);
        this.toggle(class_332, f15 - 22.0, float + 5.5, 22.0, 11.0, o20);
        goto L1923;
          L954:
        if ((setting instanceof dev/sober/setting/ColorSetting) == 0) goto L1429;
        f19 = ((dev/sober/setting/ColorSetting) setting);
        if (this.editing != setting) goto L979;
        goto L980;
          L979:
          L980:
        o20 = 0;
        if (o20 == 0) goto L999;
        goto L1004;
          L999:
          L1004:
        f21 = f19.display();
        this.hexW = java/lang/Math.max(dev/sober/gui/MenuKit.width('#DDDDDD|', 0.7400000095367432, 0), dev/sober/gui/MenuKit.width(f21, 0.7400000095367432, 0)) + 10.0;
        this.hexX = f15 - 18.0 - this.hexW;
        if (Float.compare((float) int3, this.hexX) < 0) goto L1101;
        if (Float.compare((float) int3, this.hexX + this.hexW) >= 0) goto L1101;
        if (Float.compare((float) int4, float) < 0) goto L1101;
        if (Float.compare((float) int4, float + o9) >= 0) goto L1101;
        goto L1102;
          L1101:
          L1102:
        f22 = 0;
        if (this.invalidSetting != setting) goto L1127;
        // lcmp java/lang/System.currentTimeMillis() <=> this.invalidUntil
        if (cmp >= 0) goto L1127;
        goto L1128;
          L1127:
          L1128:
        f23 = 0;
        if (f22 != 0) goto L1145;
        if (o20 == 0) goto L1149;
          L1145:
        goto L1150;
          L1149:
          L1150:
        f24 = 'hex'.anim(setting, 1, 0, 14.0);
        if (f23 == 0) goto L1188;
        goto L1207;
          L1188:
          L1207:
        class_332.rect(this.hexX, float + 4.0, this.hexW, 14.0, 5, -9819600, dev/sober/gui/MenuKit.lerp(this.pal.soft(), this.pal.softHover(), f24));
        if (o20 == 0) goto L1245;
        goto L1264;
          L1245:
          L1264:
        class_332.outline(this.hexX, float + 4.0, this.hexW, 14.0, 5, dev/sober/gui/MenuKit.withAlpha(f14, 192), dev/sober/gui/MenuKit.lerp(this.pal.line(), this.pal.lineHover(), f24));
        if (o20 == 0) goto L1302;
        goto L1309;
          L1302:
          L1309:
        class_332.text(f21, this.hexX + 5.0, float + 7.5, 0.7400000095367432, this.pal.text(), this.pal.muted(), 0);
        if (f22 == 0) goto L1334;
        this.hover([lambda: makeConcatWithConstants(setting.name)], 'Click and type a color code like #FF0000.');
          L1334:
        this.rect(class_332, f15 - 12.0, float + 5.0, 12.0, 12.0, 4, ((dev/sober/render/Color) f19.get()).packed() | -16777216);
        this.outline(class_332, f15 - 12.0, float + 5.0, 12.0, 12.0, 4, this.pal.lineHover());
        if (Float.compare(f8, 0.009999999776482582) <= 0) goto L1426;
        this.drawPicker(class_332, f19, int, float, int2, f8);
          L1426:
        goto L1923;
          L1429:
        if ((setting instanceof dev/sober/setting/StringSetting) != 0) goto L1443;
        if ((setting instanceof dev/sober/setting/ItemSetting) == 0) goto L1447;
          L1443:
        goto L1448;
          L1447:
          L1448:
        o20 = 0;
        if (this.editing != setting) goto L1462;
        goto L1463;
          L1462:
          L1463:
        f21 = 0;
        if (f21 == 0) goto L1501;
        f22 = [lambda: makeConcatWithConstants(dev/sober/gui/MenuKit.tail(this.editBuffer, (float) int2 * 0.5199999809265137 - 14.0, 0.7400000095367432, 0))];
        goto L1581;
          L1501:
        if (this.keyBinding != setting) goto L1517;
        f22 = 'Press a key';
        goto L1581;
          L1517:
        if ((setting instanceof dev/sober/setting/BlockListSetting) == 0) goto L1575;
        f23 = ((dev/sober/setting/BlockListSetting) setting);
        if (((java/util/Set) f23.get()).isEmpty() == 0) goto L1552;
        goto L1570;
          L1552:
          L1570:
        f22 = [lambda: makeConcatWithConstants(((java/util/Set) f23.get()).size())];
        goto L1581;
          L1575:
        f22 = setting.display();
          L1581:
        if (o20 == 0) goto L1602;
        goto L1637;
          L1602:
        if ((setting instanceof dev/sober/setting/EnumSetting) == 0) goto L1630;
        goto L1633;
          L1630:
          L1633:
          L1637:
        f23 = java/lang/Math.min(dev/sober/gui/MenuKit.width(f22, 0.7400000095367432, 1), 22.0 + 14.0);
        f24 = f15 - f23;
        if (f21 == 0) goto L1666;
        // lcmp java/lang/System.currentTimeMillis() <=> this.invalidUntil
        if (cmp >= 0) goto L1666;
        goto L1667;
          L1666:
          L1667:
        i25 = 0;
        if (i11 != 0) goto L1684;
        if (f21 == 0) goto L1688;
          L1684:
        goto L1689;
          L1688:
          L1689:
        f26 = 'pill'.anim(setting, 1, 0, 14.0);
        if (i25 == 0) goto L1725;
        goto L1744;
          L1725:
          L1744:
        class_332.rect(f24, float + 2.0, f23, 18.0, 6, -9819600, dev/sober/gui/MenuKit.lerp(this.pal.soft(), this.pal.softHover(), f26));
        if (f21 == 0) goto L1780;
        goto L1799;
          L1780:
          L1799:
        class_332.outline(f24, float + 2.0, f23, 18.0, 6, dev/sober/gui/MenuKit.withAlpha(f14, 192), dev/sober/gui/MenuKit.lerp(this.pal.line(), this.pal.lineHover(), f26));
        if ((setting instanceof dev/sober/setting/EnumSetting) == 0) goto L1819;
        goto L1822;
          L1819:
          L1822:
        if (o20 != 0) goto L1834;
        goto L1835;
          L1834:
          L1835:
        o27 = dev/sober/gui/MenuKit.fit(20.0 - 10.0, 0.7400000095367432, 1, 0);
        if (o20 != 0) goto L1874;
        goto L1875;
          L1874:
          L1875:
        class_332.text(o27, f24 + 6.0, float + 7.5, 0.7400000095367432, this.pal.text(), 1, 0);
        if ((setting instanceof dev/sober/setting/EnumSetting) == 0) goto L1923;
        dev/sober/gui/Icons.draw(class_332, dev/sober/gui/Icons$Icon.CHEVRON, java/lang/Math.round(f15 - 12.0), java/lang/Math.round(float + 7.0), 8, this.c(this.pal.muted()));
          L1923:
        this.hit(dev/sober/gui/SettingsPane$Kind.SETTING, (float) int - 4, float, (float) int2 + 8, o9, setting, 0);
        if ((setting instanceof dev/sober/setting/ColorSetting) == 0) goto L1979;
        this.hit(dev/sober/gui/SettingsPane$Kind.HEX, this.hexX, float + 3.0, this.hexW, 16.0, setting, 0);
          L1979:
        return;
    }
    
    private void drawPicker(class_332 class_332, ColorSetting colorSetting, int int, float float, int int2, float float2) {
            // stack=10 locals=25 len=308
        f7 = this.opacity;
        this.opacity = f7 * float2;
        o8 = colorSetting.hsv();
        i9 = 60;
        i10 = int + 4;
        i11 = java/lang/Math.round(float + 26.0);
        dev/sober/gui/ColorWheel.draw(class_332, i10, i11, i9, o8[2], this.opacity);
        d12 = (double) o8[0] * 3.141592653589793 * 2.0;
        d14 = (double) o8[1] * (double) i9 / 2.0 - 1.0;
        i16 = i10 + i9 / 2 + (int) java/lang/Math.round(java/lang/Math.cos(d12) * d14);
        i17 = i11 + i9 / 2 + (int) java/lang/Math.round(java/lang/Math.sin(d12) * d14);
        dev/sober/gui/Smooth.circle(class_332, i16, i17, 4, this.c(1));
        dev/sober/gui/Smooth.circle(class_332, i16, i17, 3, this.c(-16777216 | dev/sober/render/Color.fromHsv(o8[0], o8[1], 1.0f, 255).packed()));
        if (Float.compare(float2, 0.949999988079071) <= 0) goto L214;
        this.hit(dev/sober/gui/SettingsPane$Kind.WHEEL, (float) i10, (float) i11, (float) i9, (float) i9, colorSetting, 0);
          L214:
        i18 = i10 + i9 + 12;
        i19 = int + int2 - 4 - i18;
        i20 = 0;
          L238:
        if (i20 >= 2) goto L558;
        i21 = i11 + 12 + i20 * 26;
        if (i20 != 0) goto L268;
        goto L282;
          L268:
          L282:
        i22 = ((dev/sober/render/Color) colorSetting.get()).packed() & 16777215;
        if (i20 != 0) goto L313;
        goto L323;
          L313:
          L323:
        i23 = dev/sober/render/Color.fromHsv(o8[0], o8[1], 1.0f, 255).packed() | ((dev/sober/render/Color) colorSetting.get()).packed();
        if (i20 != 0) goto L339;
        goto L342;
          L339:
          L342:
        class_332.text('Brightness', 'Alpha', (float) i18, (float) i21 - 10, 0.6200000047683716, this.pal.muted(), 0);
        dev/sober/gui/Smooth.horizontalGradient(class_332, i18 + 3, i21, i18 + i19 - 3, i21 + 6, this.c(i22), this.c(i23));
        dev/sober/gui/Smooth.rect(class_332, i18, i21, 6, 6, 3, this.c(i22));
        dev/sober/gui/Smooth.rect(class_332, i18 + i19 - 6, i21, 6, 6, 3, this.c(i23));
        if (i20 != 0) goto L454;
        goto L469;
          L454:
          L469:
        f24 = (float) ((dev/sober/render/Color) colorSetting.get()).a() / 255.0;
        dev/sober/gui/Smooth.circle(class_332, i18 + java/lang/Math.round((float) i19 * f24), i21 + 3, 5, this.c(this.pal.text()));
        if (Float.compare(float2, 0.949999988079071) <= 0) goto L552;
        if (i20 != 0) goto L524;
        goto L527;
          L524:
          L527:
        dev/sober/gui/SettingsPane$Kind.BRIGHTNESS.hit(dev/sober/gui/SettingsPane$Kind.ALPHA, (float) i18 - 4, (float) i21 - 4, (float) i19 + 8, 14.0, colorSetting, i20);
          L552:
        i20 += 1;
        goto L238;
          L558:
        this.opacity = f7;
        return;
    }
    
    private void drawBind(class_332 class_332, int int, float float, int int2, int int3, int int4) {
            // stack=10 locals=12 len=209
        if (int3 < int - 4) goto L43;
        if (int3 >= int + int2 + 4) goto L43;
        if (Float.compare((float) int4, float) < 0) goto L43;
        if (Float.compare((float) int4, float + 20.0) >= 0) goto L43;
        goto L44;
          L43:
          L44:
        i7 = 0;
        if (i7 != 0) goto L66;
        if (this.binding == 0) goto L70;
          L66:
        goto L71;
          L70:
          L71:
        f8 = 'bindRow'.anim(this.module, 1, 0, 12.0);
        if (Float.compare(f8, 0.009999999776482582) <= 0) goto L120;
        this.rect(class_332, (float) int - 4, float, (float) int2 + 8, 20.0, 7, dev/sober/gui/MenuKit.alpha(this.pal.hover(), f8));
          L120:
        this.text(class_332, 'Keybind', (float) int, float + 6.0, 0.800000011920929, this.pal.text(), 1);
        if (this.binding == 0) goto L158;
        goto L168;
          L158:
          L168:
        o9 = dev/sober/gui/MenuKit.keyName(this.module.getKey());
        f10 = java/lang/Math.min((float) int2 * 0.5, dev/sober/gui/MenuKit.width(o9, 0.7400000095367432, 1) + 14.0);
        i11 = this.accent();
        if (this.binding == 0) goto L237;
        goto L256;
          L237:
          L256:
        class_332.rect((float) int + int2 - f10, float + 2.0f, f10, 16.0, 6, dev/sober/gui/MenuKit.withAlpha(i11, 80), dev/sober/gui/MenuKit.lerp(this.pal.soft(), this.pal.softHover(), f8));
        if (this.binding == 0) goto L297;
        goto L304;
          L297:
          L304:
        class_332.outline((float) int + int2 - f10, float + 2.0f, f10, 16.0, 6, dev/sober/gui/MenuKit.withAlpha(i11, 208), this.pal.line());
        this.text(class_332, dev/sober/gui/MenuKit.fit(o9, f10 - 10.0, 0.7400000095367432, 1), (float) int + int2 - f10 + 7.0, float + 6.5, 0.7400000095367432, this.pal.text(), 1);
        this.hit(dev/sober/gui/SettingsPane$Kind.BIND, (float) int - 4, float, (float) int2 + 8, 20.0, this.module, 0);
        if (i7 == 0) goto L394;
        this.hover('bind', 'Click, then press a key. Escape or Delete removes the bind.');
          L394:
        return;
    }
    
    private float configHeight(int int) {
            // stack=5 locals=2 len=17
        return 368.0 + (float) dev/sober/gui/MenuKit.wrap('Imported configs never change Auction Sniper, Auto Sell or Panic Order, because they send commands.', (float) int - 20, 0.6000000238418579, 0).size() * 9.0 + 8.0;
    }
    
    private void sectionHeader(class_332 class_332, String s, int int, float float) {
            // stack=8 locals=5 len=17
        this.text(class_332, s, (float) int + 10, float + 2.0f, 0.5600000023841858, this.pal.muted(), 0);
        return;
    }
    
    private void group(class_332 class_332, int int, float float, int int2, float float2) {
            // stack=8 locals=6 len=23
        this.rect(class_332, (float) int, float, (float) int2, float2, 10, 1025252382);
        this.rect(class_332, (float) int, float, (float) int2, float2, 10, 268435455);
        return;
    }
    
    private float drawConfigs(class_332 class_332, int int, float float, int int2, int int3, int int4) {
            // stack=12 locals=25 len=821
        o7 = ((dev/sober/module/Module) this.module);
        i8 = 0;
        i9 = dev/sober/gui/Theme.accent();
        i10 = -13577896;
        i11 = -47814;
        f12 = float;
        this.sectionHeader(class_332, 'MY CONFIGS', int, f12);
        f12 = f12 + 12.0;
        f13 = 26.0;
        this.group(class_332, int, f12, int2, f13 * 5.0);
        i14 = 0;
          L76:
        if (i14 >= 5) goto L834;
        f15 = f12 + (float) i14 * f13;
        if (int3 < int) goto L133;
        if (int3 >= int + int2) goto L133;
        if (Float.compare((float) int4, f15) < 0) goto L133;
        if (Float.compare((float) int4, f15 + f13) >= 0) goto L133;
        goto L134;
          L133:
          L134:
        i16 = 0;
        f17 = this.anim('cslot', java/lang/Integer.valueOf(i14), i16, 12.0);
        if (Float.compare(f17, 0.009999999776482582) <= 0) goto L202;
        this.rect(class_332, (float) int + 2, f15 + 1.0f, (float) int2 - 4, f13 - 2.0f, 8, dev/sober/gui/MenuKit.withAlpha(16777215, java/lang/Math.round(18.0 * f17)));
          L202:
        f18 = this.press([lambda: makeConcatWithConstants(i14)]);
        if (Float.compare(f18, 0.0f) <= 0) goto L261;
        this.rect(class_332, (float) int + 2, f15 + 1.0f, (float) int2 - 4, f13 - 2.0f, 8, dev/sober/gui/MenuKit.withAlpha(16777215, java/lang/Math.round(40.0 * f18)));
          L261:
        if (dev/sober/ConfigSlots.active() != i14) goto L273;
        goto L274;
          L273:
          L274:
        i19 = 0;
        i20 = dev/sober/ConfigSlots.empty(i14);
        if (i19 == 0) goto L293;
        goto L306;
          L293:
        if (i20 == 0) goto L304;
        goto L306;
          L304:
          L306:
        i21 = i9;
        this.rect(class_332, (float) int + 9, f15 + 6.0, 14.0, 14.0, 4, i21);
        if (i20 == 0) goto L345;
        goto L348;
          L345:
          L348:
        dev/sober/gui/Icons.draw(dev/sober/gui/Icons$Icon.PLUS, dev/sober/gui/Icons$Icon.COLUMNS, int + 12, java/lang/Math.round(f15 + 9.0), 8, this.c(1));
        f22 = (float) int + 31;
        if (this.renaming == 0) goto L481;
        if (i14 != i8) goto L481;
        f23 = (float) java/lang/Math.min(170, int2 - 90);
        this.rect(class_332, f22 - 3.0, f15 + 3.0, f23, 12.0, 4, 872415231);
        this.text(class_332, [lambda: makeConcatWithConstants(dev/sober/gui/MenuKit.tail(this.renameBuffer, f23 - 10.0, 0.7200000286102295, 0))], f22, f15 + 5.0, 0.7200000286102295, this.pal.text(), 0);
        goto L538;
          L481:
        if (i20 == 0) goto L527;
        goto L534;
          L527:
          L534:
        class_332.text(dev/sober/gui/MenuKit.fit(dev/sober/ConfigSlots.name(i14), (float) int2 - 110, 0.7200000286102295, 0), f22, f15 + 4.5, 0.7200000286102295, this.pal.muted(), this.pal.text(), 0);
          L538:
        this.text(class_332, dev/sober/gui/MenuKit.fit(null, (float) int2 - 110, 0.5799999833106995, 0), f22, f15 + 15.5, 0.5799999833106995, this.pal.muted(), 0);
        f23 = (float) int + int2 - 12;
        if (i14 != i8) goto L717;
        i24 = this.c(i9);
        new prim array[0] = f23 - 9.0;
        new prim array[1] = f23 - 5.5;
        new prim array[2] = f23 + 1.0f;
        new prim array[0] = f15 + 13.0;
        new prim array[1] = f15 + 16.5;
        new prim array[2] = f15 + 9.5;
        new prim array[0] = 1.600000023841858;
        new prim array[1] = 1.600000023841858;
        new prim array[2] = 1.600000023841858;
        new prim array[0] = i24;
        new prim array[1] = i24;
        new prim array[2] = i24;
        dev/sober/gui/Smooth.polyline(new prim array, 3, new prim array, 3, new prim array, 3);
        f23 = f23 - 18.0;
          L717:
        if (i19 == 0) goto L757;
        i24 = dev/sober/gui/MenuKit.width('In use', 0.6200000047683716, 0);
        this.text(class_332, 'In use', f23 - i24, f15 + 9.5, 0.6200000047683716, i10, 0);
          L757:
        if (i14 >= 4) goto L790;
        this.rect(class_332, f22, f15 + f13 - 1.0f, (float) int + int2 - f22, 1.0f, 0, 536870911);
          L790:
        this.hit(dev/sober/gui/SettingsPane$Kind.CONFIG_SLOT, (float) int, f15, (float) int2, f13, null, i14);
        if (i16 == 0) goto L828;
        this.hover([lambda: makeConcatWithConstants(i14)], 'Tap to select this config. Double tap to rename it.');
          L828:
        i14 += 1;
        goto L76;
          L834:
        f12 = f12 + f13 * 5.0 + 14.0;
        this.sectionHeader(class_332, 'IMPORT', int, f12);
        f12 = f12 + 12.0;
        this.group(class_332, int, f12, int2, 24.0);
        i14 = dev/sober/gui/MenuKit.width('Import', 0.6600000262260437, 1) + 20.0;
        f15 = (float) int2 - i14;
        if (this.codeText.length() <= 60) goto L932;
        goto L949;
          L932:
          L949:
        i16 = dev/sober/gui/MenuKit.tail(this.codeText, f15 - 20.0, 0.6600000262260437, 0);
        if (this.codeText.isEmpty() == 0) goto L982;
        goto L984;
          L982:
          L984:
        if (this.codeText.isEmpty() == 0) goto L1018;
        goto L1025;
          L1018:
          L1025:
        dev/sober/gui/MenuKit.fit('Paste a code, or leave empty to use the clipboard', f15 - 20.0, 0.6600000262260437, 0).text(i16, (float) int + 10, f12 + 8.0, 0.6600000262260437, this.pal.muted(), this.pal.text(), 0);
        if (this.typingCode == 0) goto L1125;
        f17 = (float) 0.5 + 0.5 * java/lang/Math.cos((double) java/lang/System.currentTimeMillis() / 530.0 * 3.141592653589793);
        if (this.codeText.isEmpty() == 0) goto L1081;
        goto L1090;
          L1081:
          L1090:
        f18 = 0.0f + dev/sober/gui/MenuKit.width(i16, 0.6600000262260437, 0);
        this.rect(class_332, f18, f12 + 6.0, 1.0f, 11.0, 0, dev/sober/gui/MenuKit.withAlpha(i9, java/lang/Math.round(255.0 * f17)));
          L1125:
        this.hit(dev/sober/gui/SettingsPane$Kind.CONFIG_CODE, (float) int, f12, f15, 24.0, null, 0);
        this.actionText(class_332, 'Import', (float) int + f15, f12, i14, 24.0, 5, i9, 1, int3, int4);
        f12 = f12 + 38.0;
        this.sectionHeader(class_332, 'ACTIONS', int, f12);
        f12 = f12 + 12.0;
        f17 = 22.0;
        this.group(class_332, int, f12, int2, f17 * 5.0);
        f18 = 0;
        /* new java/lang/String[] */
        new array[0] = 'Save to This Config';
        new array[1] = 'Load This Config';
        new array[2] = 'Share Code';
        if (this.renaming == 0) goto L1262;
        goto L1265;
          L1262:
          L1265:
        3['Done Renaming'] = 'Rename';
        if (f18 == 0) goto L1279;
        goto L1282;
          L1279:
          L1282:
        4['Tap Again to Delete'] = 'Delete Config';
        i19 = new array;
        new prim array[0] = 0;
        new prim array[1] = 1;
        new prim array[2] = 2;
        new prim array[3] = 3;
        new prim array[4] = 4;
        i20 = new prim array;
        i21 = 0;
          L1313:
        if (i21 >= 5) goto L1412;
        f22 = f12 + (float) i21 * f17;
        if (i21 != 4) goto L1362;
        goto L1364;
          L1362:
          L1364:
        class_332.actionText(i19[i21], (float) int, f22, (float) int2, f17, i20[i21], i11, i9, 0, int3, int4);
        if (i21 >= 4) goto L1406;
        this.rect(class_332, (float) int + 10, f22 + f17 - 1.0f, (float) int2 - 10, 1.0f, 0, 536870911);
          L1406:
        i21 += 1;
        goto L1313;
          L1412:
        f12 = f12 + f17 * 5.0 + 12.0;
        this.drawSetting(class_332, null, int, f12, int2, int3, int4);
        f12 = f12 + 26.0;
        i21 = dev/sober/gui/MenuKit.wrap('Imported configs never change Auction Sniper, Auto Sell or Panic Order, because they send commands.', (float) int2 - 20, 0.6000000238418579, 0).iterator();
          L1475:
        if (i21.hasNext() == 0) goto L1533;
        f22 = ((java/lang/String) i21.next());
        this.text(class_332, f22, (float) int + 10, f12, 0.6000000238418579, this.pal.faint(), 0);
        f12 = f12 + 9.0;
        goto L1475;
          L1533:
        return f12 + 8.0;
    }
    
    private void actionText(class_332 class_332, String s, float float, float float2, float float3, float float4, int int, int int2, boolean boolean, int int3, int int4) {
            // stack=10 locals=18 len=159
        if (Float.compare((float) int3, float) < 0) goto L44;
        if (Float.compare((float) int3, float + float3) >= 0) goto L44;
        if (Float.compare((float) int4, float2) < 0) goto L44;
        if (Float.compare((float) int4, float2 + float4) >= 0) goto L44;
        goto L45;
          L44:
          L45:
        i12 = 0;
        f13 = this.anim('caction', java/lang/Integer.valueOf(int), i12, 12.0);
        if (Float.compare(f13, 0.009999999776482582) <= 0) goto L112;
        this.rect(class_332, float + 2.0f, float2 + 1.0f, float3 - 4.0, float4 - 2.0f, 8, dev/sober/gui/MenuKit.withAlpha(16777215, java/lang/Math.round(16.0 * f13)));
          L112:
        f14 = this.press([lambda: makeConcatWithConstants(int)]);
        if (Float.compare(f14, 0.0f) <= 0) goto L170;
        this.rect(class_332, float + 2.0f, float2 + 1.0f, float3 - 4.0, float4 - 2.0f, 8, dev/sober/gui/MenuKit.withAlpha(16777215, java/lang/Math.round(40.0 * f14)));
          L170:
        o15 = dev/sober/gui/MenuKit.fit(s, float3 - 16.0, 0.6800000071525574, boolean);
        f16 = dev/sober/gui/MenuKit.width(o15, 0.6800000071525574, boolean);
        if (boolean == 0) goto L216;
        goto L221;
          L216:
          L221:
        f17 = float + 10.0;
        this.text(class_332, o15, f17, float2 + float4 - 7.0 / 2.0f, 0.6800000071525574, dev/sober/gui/MenuKit.lerp(int2, 1, 0.25 * f13), boolean);
        this.hit(dev/sober/gui/SettingsPane$Kind.CONFIG_ACTION, float, float2, float3, float4, null, int);
        if (i12 == 0) goto L297;
        this.hover([lambda: makeConcatWithConstants(int)], null[int]);
          L297:
        return;
    }
    
    private void configButton(class_332 class_332, String s, float float, float float2, float float3, float float4, int int, int int2, int int3) {
            // stack=10 locals=19 len=196
        if (Float.compare((float) int2, float) < 0) goto L44;
        if (Float.compare((float) int2, float + float3) >= 0) goto L44;
        if (Float.compare((float) int3, float2) < 0) goto L44;
        if (Float.compare((float) int3, float2 + float4) >= 0) goto L44;
        goto L45;
          L44:
          L45:
        i10 = 0;
        f11 = this.anim('caction', java/lang/Integer.valueOf(int), i10, 12.0);
        o12 = ((dev/sober/module/Module) this.module);
        if (int != 4) goto L92;
        if (0 == 0) goto L92;
        goto L93;
          L92:
          L93:
        i13 = 0;
        if (int != 1) goto L105;
        goto L106;
          L105:
          L106:
        i14 = 0;
        i15 = this.accent();
        if (i13 == 0) goto L125;
        goto L154;
          L125:
        if (i14 == 0) goto L135;
        goto L154;
          L135:
          L154:
        i16 = dev/sober/gui/MenuKit.lerp(this.pal.soft(), this.pal.softHover(), f11);
        this.rect(class_332, float, float2, float3, float4, 7, i16);
        if (i13 != 0) goto L182;
        if (i14 == 0) goto L219;
          L182:
        if (Float.compare(f11, 0.009999999776482582) <= 0) goto L219;
        this.rect(class_332, float, float2, float3, float4, 7, dev/sober/gui/MenuKit.withAlpha(16777215, java/lang/Math.round(36.0 * f11)));
          L219:
        f17 = this.press([lambda: makeConcatWithConstants(int)]);
        if (Float.compare(f17, 0.0f) <= 0) goto L268;
        this.rect(class_332, float, float2, float3, float4, 7, dev/sober/gui/MenuKit.withAlpha(16777215, java/lang/Math.round(50.0 * f17)));
          L268:
        if (i13 == 0) goto L279;
        goto L280;
          L279:
          L280:
        o18 = dev/sober/gui/MenuKit.fit(s, float3 - 6.0, 0.6200000047683716, 1);
        if (i14 != 0) goto L327;
        if (i13 == 0) goto L331;
          L327:
        goto L350;
          L331:
        if (int != 4) goto L343;
        goto L350;
          L343:
          L350:
        dev/sober/gui/MenuKit.centered(float + float3 / 2.0f, float2 + float4 - 6.0 / 2.0f, 0.6200000047683716, this, 1, -47814.c(this.pal.text()), 1);
        this.hit(dev/sober/gui/SettingsPane$Kind.CONFIG_ACTION, float, float2, float3, float4, null, int);
        if (i10 == 0) goto L394;
        this.hover([lambda: makeConcatWithConstants(int)], null[int]);
          L394:
        return;
    }
    
    private void startRename() {
            // stack=2 locals=1 len=15
        this.renaming = 1;
        this.renameBuffer = dev/sober/ConfigSlots.name(0);
        this.typingCode = 0;
        return;
    }
    
    private void commitRename() {
            // stack=2 locals=3 len=20
        this.renaming = 0;
        o2 = this.module;
        if (0 == 0) goto L29;
        o1 = ((dev/sober/module/Module) o2);
          L29:
        return;
    }
    
    private void configAction(int int) {
            // stack=2 locals=4 len=46
        o3 = this.module;
        if (0 == 0) goto L80;
        o2 = ((dev/sober/module/Module) o3);
        if (int != 3) goto L42;
        if (this.renaming == 0) goto L35;
        this.commitRename();
        goto L80;
          L35:
        this.startRename();
        goto L80;
          L42:
        if (int != 5) goto L69;
        this.codeText = '';
        this.typingCode = 0;
        goto L74;
          L69:
          L74:
        dev/sober/SoberClient.CONFIG.save();
          L80:
        return;
    }
    
     void commit() {
            // stack=2 locals=1 len=23
        if (this.editing == null) goto L11;
        this.commitEdit();
          L11:
        if (this.renaming == 0) goto L22;
        this.commitRename();
          L22:
        this.binding = 0;
        this.keyBinding = null;
        this.typingCode = 0;
        this.dragging = null;
        return;
    }
    
    private void commitEdit() {
            // stack=5 locals=5 len=66
        o4 = this.editing;
        if ((o4 instanceof dev/sober/setting/ItemSetting) == 0) goto L48;
        o1 = ((dev/sober/setting/ItemSetting) o4);
        if (o1.setFromId(this.editBuffer) != 0) goto L129;
        this.invalidUntil = java/lang/System.currentTimeMillis() + 600;
        this.editing = null;
        return;
          L48:
        o4 = this.editing;
        if ((o4 instanceof dev/sober/setting/StringSetting) == 0) goto L82;
        o2 = ((dev/sober/setting/StringSetting) o4);
        o2.set(this.editBuffer.trim());
        goto L129;
          L82:
        o4 = this.editing;
        if ((o4 instanceof dev/sober/setting/ColorSetting) == 0) goto L129;
        o3 = ((dev/sober/setting/ColorSetting) o4);
        if (o3.setHex(this.editBuffer) != 0) goto L129;
        this.invalidSetting = o3;
        this.invalidUntil = java/lang/System.currentTimeMillis() + 600;
          L129:
        this.editing = null;
        dev/sober/SoberClient.CONFIG.save();
        return;
    }
    
     boolean click(double double, double double2, int int, boolean boolean) {
            // stack=6 locals=9 len=221
        if ((this.module instanceof dev/sober/gui/ConfigPanel) == 0) goto L20;
        return dev/sober/gui/ConfigPanel.click(double, double2, int, boolean);
          L20:
        if (this.contains(double, double2) == 0) goto L38;
        goto L39;
          L38:
          L39:
        o7 = null;
        if (this.editing == null) goto L69;
        if (o7 == null) goto L65;
        if (o7.target() == this.editing) goto L69;
          L65:
        this.commitEdit();
          L69:
        if (this.binding == 0) goto L97;
        if (o7 == null) goto L92;
        if (o7.kind() == dev/sober/gui/SettingsPane$Kind.BIND) goto L97;
          L92:
        this.binding = 0;
          L97:
        if (this.keyBinding == null) goto L126;
        if (o7 == null) goto L121;
        if (o7.target() == this.keyBinding) goto L126;
          L121:
        this.keyBinding = null;
          L126:
        if (this.renaming == 0) goto L162;
        if (o7 == null) goto L158;
        if (o7.kind() != dev/sober/gui/SettingsPane$Kind.CONFIG_ACTION) goto L158;
        if (o7.index() == 3) goto L162;
          L158:
        this.commitRename();
          L162:
        if (o7 == null) goto L178;
        if (o7.kind() == dev/sober/gui/SettingsPane$Kind.CONFIG_CODE) goto L183;
          L178:
        this.typingCode = 0;
          L183:
        if (this.contains(double, double2) != 0) goto L194;
        return 0;
          L194:
        if (o7 != null) goto L201;
        return 1;
          L201:
        switch (o7.kind().ordinal()) {
          // (switch bodies unparsed)
        }
          L268:
        this.clickSetting(o7, double, int);
        goto L563;
          L280:
        o8 = ((dev/sober/setting/ColorSetting) o7.target());
        if (int != 1) goto L315;
        o8.reset();
        this.editing = null;
        dev/sober/SoberClient.CONFIG.save();
        goto L339;
          L315:
        if (this.editing == o8) goto L339;
        this.editing = o8;
        this.editBuffer = o8.display();
          L339:
        dev/sober/gui/UiSounds.click();
        goto L563;
          L345:
        dev/sober/gui/MenuKit.selectPreset(((dev/sober/module/Module) o7.target()), o7.index());
        dev/sober/gui/UiSounds.click();
        dev/sober/SoberClient.CONFIG.save();
        goto L563;
          L373:
        this.pressedAt.put([lambda: makeConcatWithConstants(o7.index())], java/lang/Long.valueOf(java/lang/System.nanoTime()));
        dev/sober/gui/UiSounds.click();
        dev/sober/gui/MenuKit.openLink(((java/lang/String) o7.target()));
        goto L563;
          L416:
        if (this.binding != 0) goto L428;
        goto L429;
          L428:
          L429:
        1.binding = 0;
        dev/sober/gui/UiSounds.click();
        goto L563;
          L438:
        this.dragging = o7;
        this.updateDrag(o7, double, double2);
        goto L563;
          L455:
        o7.index();
        this.pressedAt.put([lambda: makeConcatWithConstants(o7.index())], java/lang/Long.valueOf(java/lang/System.nanoTime()));
        dev/sober/gui/UiSounds.click();
        if (boolean == 0) goto L508;
        this.startRename();
          L508:
        dev/sober/SoberClient.CONFIG.save();
        goto L563;
          L517:
        this.pressedAt.put([lambda: makeConcatWithConstants(o7.index())], java/lang/Long.valueOf(java/lang/System.nanoTime()));
        dev/sober/gui/UiSounds.click();
        this.configAction(o7.index());
        goto L563;
          L558:
        this.typingCode = 1;
          L563:
        return 1;
    }
    
    private void clickSetting(SettingsPane$Hit settingsPaneHit, double double, int int) {
            // stack=6 locals=12 len=163
        o5 = ((dev/sober/setting/Setting) settingsPaneHit.target());
        this.pressedAt.put(o5, java/lang/Long.valueOf(java/lang/System.nanoTime()));
        if ((o5 instanceof dev/sober/setting/BoolSetting) == 0) goto L64;
        o6 = ((dev/sober/setting/BoolSetting) o5);
        o6.toggle();
        dev/sober/gui/UiSounds.toggle(((java/lang/Boolean) o6.get()).booleanValue());
        goto L374;
          L64:
        if ((o5 instanceof dev/sober/setting/IntSetting) == 0) goto L87;
        this.dragging = settingsPaneHit;
        this.updateDrag(settingsPaneHit, double, 0.0);
        goto L374;
          L87:
        if ((o5 instanceof dev/sober/setting/EnumSetting) == 0) goto L124;
        o7 = ((dev/sober/setting/EnumSetting) o5);
        if (int == 1) goto L114;
        goto L115;
          L114:
          L115:
        1.cycle(0);
        dev/sober/gui/UiSounds.click();
        goto L374;
          L124:
        if ((o5 instanceof dev/sober/setting/ColorSetting) == 0) goto L169;
        o8 = ((dev/sober/setting/ColorSetting) o5);
        if (dev/sober/gui/SettingsPane.OPEN_COLORS.remove(o8) != 0) goto L163;
        dev/sober/gui/SettingsPane.OPEN_COLORS.add(o8);
          L163:
        dev/sober/gui/UiSounds.click();
        goto L374;
          L169:
        if ((o5 instanceof dev/sober/setting/BlockListSetting) == 0) goto L208;
        o9 = ((dev/sober/setting/BlockListSetting) o5);
        dev/sober/gui/UiSounds.click();
        new dev/sober/gui/BlockPickerScreen(this.host, o9);
        this.client.method_1507(new dev/sober/gui/BlockPickerScreen(this.host, o9));
        return;
          L208:
        if ((o5 instanceof dev/sober/setting/ItemSetting) == 0) goto L260;
        o9 = ((dev/sober/setting/ItemSetting) o5);
        if (int != 1) goto L242;
        o9.reset();
        this.editing = null;
        goto L374;
          L242:
        this.editing = o9;
        this.editBuffer = o9.id();
        goto L374;
          L260:
        if ((o5 instanceof dev/sober/setting/KeySetting) == 0) goto L320;
        o10 = ((dev/sober/setting/KeySetting) o5);
        if (int != 1) goto L295;
        o10.bind(1);
        this.keyBinding = null;
        goto L314;
          L295:
        if (this.keyBinding != o10) goto L309;
        goto L311;
          L309:
          L311:
        null.keyBinding = o10;
          L314:
        dev/sober/gui/UiSounds.click();
        goto L374;
          L320:
        if ((o5 instanceof dev/sober/setting/StringSetting) == 0) goto L374;
        o11 = ((dev/sober/setting/StringSetting) o5);
        if (int != 1) goto L356;
        o11.set('');
        this.editing = null;
        goto L374;
          L356:
        this.editing = o11;
        this.editBuffer = ((java/lang/String) o11.get());
          L374:
        dev/sober/SoberClient.CONFIG.save();
        return;
    }
    
    private void updateDrag(SettingsPane$Hit settingsPaneHit, double double, double double2) {
            // stack=8 locals=12 len=140
        o8 = settingsPaneHit.target();
        if ((o8 instanceof dev/sober/setting/IntSetting) == 0) goto L96;
        o6 = ((dev/sober/setting/IntSetting) o8);
        o8 = settingsPaneHit.x() + 4.0;
        f9 = settingsPaneHit.w() - 8.0;
        d10 = java/lang/Math.max(0.0, java/lang/Math.min(1.0, double - (double) o8 / (double) f9));
        o6.set(java/lang/Integer.valueOf((int) java/lang/Math.round((double) o6.min + d10 * (double) o6.max - o6.min)));
        goto L277;
          L96:
        o8 = settingsPaneHit.target();
        if ((o8 instanceof dev/sober/setting/ColorSetting) == 0) goto L277;
        o7 = ((dev/sober/setting/ColorSetting) o8);
        if (settingsPaneHit.kind() != dev/sober/gui/SettingsPane$Kind.WHEEL) goto L196;
        o8 = dev/sober/gui/ColorWheel.pick(double, double2, java/lang/Math.round(settingsPaneHit.x()), java/lang/Math.round(settingsPaneHit.y()), java/lang/Math.round(settingsPaneHit.w()));
        f9 = o7.hsv()[2];
        if (Float.compare(f9, 0.05000000074505806) >= 0) goto L188;
        goto L190;
          L188:
          L190:
        o8[0].setHsv(o8[1], 1.0f, f9);
        goto L277;
          L196:
        o8 = java/lang/Math.max(0.0, java/lang/Math.min(1.0, double - (double) settingsPaneHit.x() + 4.0 / (double) settingsPaneHit.w() - 8.0));
        if (settingsPaneHit.kind() != dev/sober/gui/SettingsPane$Kind.BRIGHTNESS) goto L262;
        d10 = o7.hsv();
        o7.setHsv(d10[0], d10[1], (float) o8);
        goto L277;
          L262:
        o7.setAlpha((int) java/lang/Math.round(o8 * 255.0));
          L277:
        return;
    }
    
     boolean drag(double double, double double2) {
            // stack=6 locals=5 len=13
        if (this.dragging != null) goto L9;
        return 0;
          L9:
        this.updateDrag(this.dragging, double, double2);
        return 1;
    }
    
     boolean release() {
            // stack=2 locals=1 len=12
        if (this.dragging != null) goto L9;
        return 0;
          L9:
        this.dragging = null;
        dev/sober/SoberClient.CONFIG.save();
        return 1;
    }
    
     boolean scroll(double double, double double2, double double3, boolean boolean, boolean boolean2) {
            // stack=6 locals=13 len=74
        if (this.contains(double, double2) == 0) goto L144;
        if (this.module == null) goto L144;
        if (Double.compare(double3, 0.0) <= 0) goto L27;
        goto L28;
          L27:
          L28:
        i9 = 1;
        o10 = this.hitAt(double, double2);
        if (boolean == 0) goto L106;
        if (o10 == null) goto L106;
        o12 = o10.target();
        if ((o12 instanceof dev/sober/setting/IntSetting) == 0) goto L106;
        o11 = ((dev/sober/setting/IntSetting) o12);
        if (boolean2 == 0) goto L95;
        goto L96;
          L95:
          L96:
        ((java/lang/Integer) o11.get()).intValue().set(java/lang/Integer.valueOf(i9 + 10 * 1));
        return 1;
          L106:
        this.scrollTarget = java/lang/Math.max(0.0f, java/lang/Math.min(java/lang/Math.max(0.0f, this.content - this.view), this.scrollTarget - (float) i9 * 34.0));
        return 1;
          L144:
        return 0;
    }
    
     boolean key(class_11908 class_11908) {
            // stack=5 locals=4 len=259
        if ((this.module instanceof dev/sober/gui/ConfigPanel) == 0) goto L15;
        return dev/sober/gui/ConfigPanel.key(class_11908);
          L15:
        i2 = class_11908.comp_4795();
        if (this.binding == 0) goto L109;
        if (this.module == null) goto L109;
        if (i2 == 256) goto L63;
        if (i2 == 259) goto L63;
        if (i2 == 261) goto L63;
        goto L64;
          L63:
          L64:
        i2.setKey(1);
        if (this.module.getKey() < 0) goto L81;
        goto L82;
          L81:
          L82:
        dev/sober/gui/UiSounds.keybind(0);
        this.binding = 0;
        this.swallowUntil = java/lang/System.currentTimeMillis() + 150;
        dev/sober/SoberClient.CONFIG.save();
        return 1;
          L109:
        if (this.keyBinding != null) goto L627;
        if (this.renaming == 0) goto L294;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (class_11908.method_75377() == 0) goto L292;
        o3 = [lambda: makeConcatWithConstants(this.renameBuffer, this.client.field_1774.method_1460().replace('\n', '').replace('\r', ''))];
        if (o3.length() <= 32) goto L239;
        goto L240;
          L239:
          L240:
        o3.substring(0, 32).renameBuffer = o3;
        goto L292;
        this.renaming = 0;
        goto L292;
        this.commitRename();
        goto L292;
        if (this.renameBuffer.isEmpty() != 0) goto L292;
        this.renameBuffer = this.renameBuffer.substring(0, this.renameBuffer.length() - 1);
          L292:
        return 1;
          L294:
        if (this.typingCode == 0) goto L479;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (class_11908.method_75377() == 0) goto L477;
        o3 = [lambda: makeConcatWithConstants(this.codeText, this.client.field_1774.method_1460().replace('\r', '').replace(10, 32).replace(9, 32))];
        if (o3.length() <= 200000) goto L423;
        goto L424;
          L423:
          L424:
        o3.substring(0, 200000).codeText = o3;
        goto L477;
        this.typingCode = 0;
        goto L477;
        this.configAction(5);
        goto L477;
        if (this.codeText.isEmpty() != 0) goto L477;
        this.codeText = this.codeText.substring(0, this.codeText.length() - 1);
          L477:
        return 1;
          L479:
        if (this.editing == null) goto L625;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (class_11908.method_75377() == 0) goto L623;
        this.editBuffer = [lambda: makeConcatWithConstants(this.editBuffer, this.client.field_1774.method_1460().replace('\n', '').replace('\r', ''))];
        goto L623;
        this.commitEdit();
        goto L623;
        if (this.editBuffer.isEmpty() != 0) goto L623;
        this.editBuffer = this.editBuffer.substring(0, this.editBuffer.length() - 1);
          L623:
        return 1;
          L625:
        return 0;
          L627:
        if (i2 == 256) goto L660;
        if (i2 == 259) goto L656;
        if (i2 == 261) goto L656;
        goto L657;
          L656:
          L657:
        i2.bind(1);
          L660:
        if (((java/lang/Integer) this.keyBinding.get()).intValue() < 0) goto L680;
        goto L681;
          L680:
          L681:
        dev/sober/gui/UiSounds.keybind(0);
        this.keyBinding = null;
        this.swallowUntil = java/lang/System.currentTimeMillis() + 150;
        dev/sober/SoberClient.CONFIG.save();
        return 1;
    }
    
     boolean typed(class_11905 class_11905) {
            // stack=4 locals=3 len=102
        if ((this.module instanceof dev/sober/gui/ConfigPanel) == 0) goto L15;
        return dev/sober/gui/ConfigPanel.typed(class_11905);
          L15:
        // lcmp java/lang/System.currentTimeMillis() <=> this.swallowUntil
        if (cmp >= 0) goto L33;
        this.swallowUntil = 0L;
        return 1;
          L33:
        if (this.renaming == 0) goto L71;
        if (this.renameBuffer.length() >= 32) goto L69;
        this.renameBuffer = [lambda: makeConcatWithConstants(this.renameBuffer, class_11905.method_74226())];
          L69:
        return 1;
          L71:
        if (this.typingCode == 0) goto L110;
        if (this.codeText.length() >= 200000) goto L108;
        this.codeText = [lambda: makeConcatWithConstants(this.codeText, class_11905.method_74226())];
          L108:
        return 1;
          L110:
        if (this.editing == null) goto L205;
        o2 = class_11905.method_74226();
        if ((this.editing instanceof dev/sober/setting/ColorSetting) == 0) goto L177;
        if (this.editBuffer.length() >= 9) goto L203;
        if (o2.matches('[#0-9a-fA-FxX]') == 0) goto L203;
        this.editBuffer = [lambda: makeConcatWithConstants(this.editBuffer, o2.toUpperCase(java/util/Locale.ROOT))];
        goto L203;
          L177:
        if (this.editBuffer.length() >= 100) goto L203;
        this.editBuffer = [lambda: makeConcatWithConstants(this.editBuffer, o2)];
          L203:
        return 1;
          L205:
        if (this.binding != 0) goto L219;
        if (this.keyBinding == null) goto L223;
          L219:
        goto L224;
          L223:
          L224:
        return 0;
    }
    
    static void <clinit>() {
            // stack=17 locals=0 len=24
        new java/util/HashSet();
        dev/sober/gui/SettingsPane.OPEN_COLORS = new java/util/HashSet();
        new dev/sober/gui/SettingsPane$Palette(1, -855051, -4012338, -6906969, 385875967, 687865855, 620756991, 1023410175, 654311423, 251658239, -855051, 1023410175, 0, 1, 0);
        dev/sober/gui/SettingsPane.DARK = new dev/sober/gui/SettingsPane$Palette(1, -855051, -4012338, -6906969, 385875967, 687865855, 620756991, 1023410175, 654311423, 251658239, -855051, 1023410175, 0, 1, 0);
        return;
    }
}
