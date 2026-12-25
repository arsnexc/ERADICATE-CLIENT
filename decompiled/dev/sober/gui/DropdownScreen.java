// === dev/sober/gui/DropdownScreen   (dev/sober/gui/DropdownScreen.class)
final class DropdownScreen extends net/minecraft/class_437 implements dev/sober/gui/ModuleMenu {
    private static final int CANVAS_W;
    private static final int CANVAS_H;
    private static final int PANEL_W;
    private static final int GAP;
    private static final int HEADER_H;
    private static final int BAR_H;
    private static final int ROW_H;
    private static final int ROW_STEP;
    private static final int PAD;
    private static final int PICKER_H;
    private static final int BAR_W;
    private static final int PILL_H;
    private static final int TOP_SPACE;
    private static final int POPUP_H;
    private static final int GROUP_H;
    private static final int TILE;
    private static final int TILE_GAP;
    private static final int LINK;
    private static final ExactImage LOGO;
    private static final ExactImage WORDMARK;
    private static final String[] BOTTOM;
    private static final int PANEL_BASE;
    private static final int CARD_BASE;
    private static final int CARD_HOVER_BASE;
    private static final int SUB_BASE;
    private static final int SUB_HOVER_BASE;
    private static final int BORDER_BASE;
    private static final int TEXT_BASE;
    private static final int MUTED_BASE;
    private static final int VALUE_BASE;
    private static int PANEL;
    private static int CARD;
    private static int CARD_HOVER;
    private static int SUB;
    private static int SUB_HOVER;
    private static int BORDER;
    private static int TEXT;
    private static int MUTED;
    private static int ACCENT;
    private static int VALUE;
    private static final Gson GSON;
    private static final Path FILE;
    private static final EnumMap PANELS;
    private static final List ORDER;
    private static final List HOME;
    private static final Set EXPANDED;
    private static final Set OPEN_COLORS;
    private final Map animations;
    private final Map timed;
    private Supplier skin;
    private long frame;
    private final Map pressedAt;
    private final List hits;
    private String search;
    private final TypedText searchText;
    private boolean searching;
    private DropdownScreen$Panel draggingPanel;
    private float grabX;
    private float grabY;
    private double pressX;
    private double pressY;
    private boolean panelMoved;
    private DropdownScreen$Hit dragging;
    private Setting editing;
    private String editBuffer;
    private long invalidUntil;
    private Setting invalidSetting;
    private Module binding;
    private KeySetting keyBinding;
    private long swallowUntil;
    private long lastFrame;
    private float delta;
    private float openProgress;
    private final long openedAt;
    private float alpha;
    private boolean closing;
    private float renderScale;
    private float scaleShown;
    private Object hoveredKey;
    private long hoverStart;
    private String tooltip;
    private boolean configOpen;
    private float popupOpen;
    private int popupX;
    private int popupY;
    private boolean renaming;
    private String renameBuffer;
    private static final int GLASS_VEIL;
    
    static void resetLayout() {
            // stack=4 locals=3 len=42
        f0 = dev/sober/gui/DropdownScreen.layoutLeft(dev/sober/gui/DropdownScreen.HOME.size());
        i1 = 0;
          L14:
        if (i1 >= dev/sober/gui/DropdownScreen.HOME.size()) goto L78;
        o2 = ((dev/sober/gui/DropdownScreen$Panel) dev/sober/gui/DropdownScreen.HOME.get(i1));
        o2.x = f0 + (float) i1 * 178;
        o2.y = 76.0;
        o2.collapsed = 0;
        o2.scrollTarget = 0.0f;
        o2.scroll = 0.0f;
        i1 += 1;
        goto L14;
          L78:
        dev/sober/gui/DropdownScreen.EXPANDED.clear();
        dev/sober/gui/DropdownScreen.OPEN_COLORS.clear();
        return;
    }
    
    private static float layoutLeft(int int) {
            // stack=3 locals=1 len=11
        return (float) 1386 - int * 178 + 12 / 2.0f;
    }
    
    private static float layoutWidth(int int) {
            // stack=2 locals=1 len=7
        return (float) int * 178 - 12;
    }
    
     void <init>() {
            // stack=3 locals=1 len=54
        super(net/minecraft/class_2561.method_43470('SoberClient'));
        new java/util/HashMap();
        this.animations = new java/util/HashMap();
        new java/util/HashMap();
        this.timed = new java/util/HashMap();
        this.frame = java/lang/System.nanoTime();
        new java/util/HashMap();
        this.pressedAt = new java/util/HashMap();
        new java/util/ArrayList();
        this.hits = new java/util/ArrayList();
        this.search = '';
        new dev/sober/gui/TypedText();
        this.searchText = new dev/sober/gui/TypedText();
        this.editBuffer = '';
        this.lastFrame = java/lang/System.nanoTime();
        this.openedAt = java/lang/System.nanoTime();
        this.renderScale = 1.0f;
        this.scaleShown = -1.0;
        this.renameBuffer = '';
        return;
    }
    
     boolean method_25421() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     void method_25432() {
            // stack=1 locals=1 len=4
        dev/sober/SoberClient.CONFIG.save();
        dev/sober/gui/DropdownScreen.save();
        return;
    }
    
     void method_25419() {
            // stack=2 locals=1 len=21
        if (this.closing != 0) goto L42;
        if (this.editing == null) goto L18;
        this.commitEdit();
          L18:
        if (this.renaming == 0) goto L29;
        this.commitRename();
          L29:
        this.binding = null;
        this.closing = 1;
        dev/sober/gui/UiSounds.close();
          L42:
        return;
    }
    
    private static MenuOptions options() {
            // stack=2 locals=0 len=5
        return ((dev/sober/gui/MenuOptions) dev/sober/SoberClient.MODULES.get(class dev/sober/gui/MenuOptions));
    }
    
    private static Module configs() {
            // stack=2 locals=0 len=5
        return ((dev/sober/module/Module) dev/sober/SoberClient.MODULES.get(class dev/sober/module/Module));
    }
    
    private static int withAlpha(int int, int int2) {
            // stack=3 locals=2 len=14
        return java/lang/Math.max(0, java/lang/Math.min(255, int2)) & 255 << 24 | int & 16777215;
    }
    
    private static int lerp(int int, int int2, float float) {
            // stack=4 locals=11 len=96
        float = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float));
        i3 = int >>> 24;
        i4 = int >> 16 & 255;
        i5 = int >> 8 & 255;
        i6 = int & 255;
        i7 = int2 >>> 24;
        i8 = int2 >> 16 & 255;
        i9 = int2 >> 8 & 255;
        i10 = int2 & 255;
        return (int) (float) i3 + (float) i7 - i3 * float << 24 | (int) (float) i4 + (float) i8 - i4 * float << 16 | (int) (float) i5 + (float) i9 - i5 * float << 8 | (int) (float) i6 + (float) i10 - i6 * float;
    }
    
    private int col(int int) {
            // stack=3 locals=2 len=11
        return dev/sober/gui/DropdownScreen.withAlpha(int, java/lang/Math.round((float) int >>> 24 * this.alpha));
    }
    
    private static void palette() {
            // stack=1 locals=0 len=46
        dev/sober/gui/DropdownScreen.PANEL = dev/sober/gui/Theme.fill(-401270497);
        dev/sober/gui/DropdownScreen.CARD = dev/sober/gui/Theme.tint(201326591);
        dev/sober/gui/DropdownScreen.CARD_HOVER = dev/sober/gui/Theme.tint(385875967);
        dev/sober/gui/DropdownScreen.SUB = dev/sober/gui/Theme.tint(150994943);
        dev/sober/gui/DropdownScreen.SUB_HOVER = dev/sober/gui/Theme.tint(318767103);
        dev/sober/gui/DropdownScreen.BORDER = dev/sober/gui/Theme.tint(956301311);
        dev/sober/gui/DropdownScreen.TEXT = dev/sober/gui/Theme.textTint(-1184016);
        if (dev/sober/gui/Theme.liquidGlass() == 0) goto L68;
        goto L70;
          L68:
          L70:
        dev/sober/gui/DropdownScreen.MUTED = dev/sober/gui/Theme.textTint(-6052178);
        dev/sober/gui/DropdownScreen.ACCENT = dev/sober/gui/Theme.accent();
        dev/sober/gui/DropdownScreen.VALUE = dev/sober/gui/Theme.tint(352321535);
        if (dev/sober/gui/Theme.liquidGlass() == 0) goto L125;
        dev/sober/gui/DropdownScreen.CARD = 486539263;
        dev/sober/gui/DropdownScreen.CARD_HOVER = 822083583;
        dev/sober/gui/DropdownScreen.SUB = 318767103;
        dev/sober/gui/DropdownScreen.SUB_HOVER = 620756991;
        dev/sober/gui/DropdownScreen.BORDER = 1090519039;
          L125:
        return;
    }
    
    private int panel(int int) {
            // stack=3 locals=2 len=16
        return dev/sober/gui/DropdownScreen.withAlpha(int, java/lang/Math.round((float) int >>> 24 * ((java/lang/Integer) dev/sober/gui/DropdownScreen.options().glassOpacity.get()).intValue() / 100.0));
    }
    
    private float approach(float float, float float2, float float3) {
            // stack=5 locals=5 len=30
        f4 = float + float2 - float * 1.0f - (float) java/lang/Math.exp((double) (-this.delta) * float3 * dev/sober/gui/Theme.animationSpeed());
        if (Float.compare(java/lang/Math.abs(f4 - float2), 0.0020000000949949026) >= 0) goto L44;
        goto L46;
          L44:
          L46:
        return f4;
    }
    
    private static int millis(String s) {
            // stack=2 locals=3 len=49
        o1 = s;
        i2 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o1.equals('open') == 0) goto L132;
        i2 = 0;
        goto L132;
        if (o1.equals('bool') == 0) goto L132;
        i2 = 1;
        goto L132;
        if (o1.equals('switch') == 0) goto L132;
        i2 = 2;
        goto L132;
        if (o1.equals('expand') == 0) goto L132;
        i2 = 3;
        goto L132;
        if (o1.equals('picker') == 0) goto L132;
        i2 = 4;
          L132:
        switch (i2) {
          // (switch bodies unparsed)
        }
          L168:
        goto L183;
          L174:
        goto L183;
          L180:
          L183:
        return 300;
    }
    
    private static boolean eased(String s) {
            // stack=2 locals=3 len=40
        o1 = s;
        i2 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o1.equals('open') == 0) goto L109;
        i2 = 0;
        goto L109;
        if (o1.equals('expand') == 0) goto L109;
        i2 = 1;
        goto L109;
        if (o1.equals('picker') == 0) goto L109;
        i2 = 2;
        goto L109;
        if (o1.equals('match') == 0) goto L109;
        i2 = 3;
          L109:
        switch (i2) {
          // (switch bodies unparsed)
        }
          L140:
        goto L145;
          L144:
          L145:
        return 0;
    }
    
    private float anim(String s, Object object, boolean boolean) {
            // stack=5 locals=7 len=73
        new dev/sober/gui/DropdownScreen$Key(s, object);
        o4 = new dev/sober/gui/DropdownScreen$Key(s, object);
        if (boolean == 0) goto L19;
        goto L20;
          L19:
          L20:
        f5 = 0.0f;
        o6 = ((dev/sober/gui/DropdownScreen$Timed) this.timed.get(o4));
        if (o6 != null) goto L71;
        new dev/sober/gui/DropdownScreen$Timed(f5);
        o6 = new dev/sober/gui/DropdownScreen$Timed(f5);
        this.timed.put(o4, o6);
        goto L150;
          L71:
        if (Float.compare(o6.target, f5) == 0) goto L150;
        o6.from = o6.at(this.frame);
        o6.target = f5;
        o6.start = this.frame;
        o6.duration = (long) java/lang/Math.round((float) (long) dev/sober/gui/DropdownScreen.millis(s) * 1000000 / java/lang/Math.max(0.05000000074505806, dev/sober/gui/Theme.animationSpeed()));
        o6.eased = dev/sober/gui/DropdownScreen.eased(s);
          L150:
        return o6.at(this.frame);
    }
    
    private float value(String s, Object object) {
            // stack=5 locals=4 len=19
        new dev/sober/gui/DropdownScreen$Key(s, object);
        o3 = ((dev/sober/gui/DropdownScreen$Timed) this.timed.get(new dev/sober/gui/DropdownScreen$Key(s, object)));
        if (o3 != null) goto L30;
        goto L38;
          L30:
          L38:
        return o3.at(this.frame);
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
    
    private float fitScale() {
            // stack=3 locals=1 len=12
        return java/lang/Math.min((float) this.field_22789 / 1386.0, (float) this.field_22790 / 780.0);
    }
    
    private float baseScale() {
            // stack=3 locals=1 len=23
        if (Float.compare(this.scaleShown, 0.0f) >= 0) goto L29;
        this.scaleShown = (float) ((java/lang/Integer) dev/sober/gui/DropdownScreen.options().guiScale.get()).intValue();
          L29:
        return java/lang/Math.max(0.20000000298023224, this.fitScale() * this.scaleShown / 100.0);
    }
    
    private boolean previewingScale() {
            // stack=2 locals=1 len=13
        if (this.dragging == null) goto L27;
        if (this.dragging.target() != dev/sober/gui/DropdownScreen.options().guiScale) goto L27;
        goto L28;
          L27:
          L28:
        return 0;
    }
    
    private void drawScalePreview(class_332 class_332) {
            // stack=10 locals=29 len=318
        f2 = this.anim('scalepreview', dev/sober/gui/DropdownScreen.options().guiScale, this.previewingScale());
        if (Float.compare(f2, 0.009999999776482582) <= 0) goto L622;
        i3 = ((java/lang/Integer) dev/sober/gui/DropdownScreen.options().guiScale.get()).intValue();
        f4 = java/lang/Math.max(0.20000000298023224, this.fitScale() * (float) i3 / 100.0);
        f5 = 1386.0 * f4;
        f6 = 780.0 * f4;
        f7 = (float) this.field_22789 - f5 / 2.0f;
        f8 = (float) this.field_22790 - f6 / 2.0f;
        f9 = this.alpha;
        this.alpha = f9 * f2;
        this.rect(class_332, f7, f8, f5, f6, 8, dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.ACCENT, 20));
        i10 = 7;
        i11 = 5;
        i12 = java/lang/Math.round(f7);
        i13 = java/lang/Math.round(f8);
        i14 = java/lang/Math.round(f7 + f5);
        i15 = java/lang/Math.round(f8 + f6);
        i16 = this.col(dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.ACCENT, 230));
        i17 = i12;
          L198:
        if (i17 >= i14) goto L266;
        class_332.method_25294(i17, i13, java/lang/Math.min(i14, i17 + i10), i13 + 1, i16);
        class_332.method_25294(i17, i15 - 1, java/lang/Math.min(i14, i17 + i10), i15, i16);
        i17 = i17 + i10 + i11;
        goto L198;
          L266:
        i17 = i13;
          L270:
        if (i17 >= i15) goto L338;
        class_332.method_25294(i12, i17, i12 + 1, java/lang/Math.min(i15, i17 + i10), i16);
        class_332.method_25294(i14 - 1, i17, i14, java/lang/Math.min(i15, i17 + i10), i16);
        i17 = i17 + i10 + i11;
        goto L270;
          L338:
        i17 = (double) this.field_22787.method_22683().method_4495();
        o19 = [lambda: makeConcatWithConstants(i3)];
        o20 = [lambda: makeConcatWithConstants(java/lang/Math.round((double) f5 * i17), java/lang/Math.round((double) f6 * i17))];
        f21 = 30.0;
        f22 = 9.0;
        f23 = dev/sober/gui/CrispText.width(o19, dev/sober/gui/DropdownScreen.menuFont(1), dev/sober/gui/DropdownScreen.menuEm(f21), 0.0f);
        f24 = dev/sober/gui/CrispText.width(o20, dev/sober/gui/DropdownScreen.menuFont(0), dev/sober/gui/DropdownScreen.menuEm(f22), 0.0f);
        f25 = java/lang/Math.max(f23, f24) + 36.0;
        f26 = 58.0;
        f27 = (float) this.field_22789 / 2.0f;
        f28 = (float) this.field_22790 / 2.0f;
        this.rect(class_332, f27 - f25 / 2.0f, f28 - f26 / 2.0f, f25, f26, 12, dev/sober/gui/DropdownScreen.withAlpha(1316380, 216));
        dev/sober/gui/CrispText.draw(class_332, o19, dev/sober/gui/DropdownScreen.menuFont(1), f27 - f23 / 2.0f, f28 + 6.0, dev/sober/gui/DropdownScreen.menuEm(f21), 0.0f, this.col(1));
        dev/sober/gui/CrispText.draw(class_332, o20, dev/sober/gui/DropdownScreen.menuFont(0), f27 - f24 / 2.0f, f28 + 20.0, dev/sober/gui/DropdownScreen.menuEm(f22), 0.0f, this.col(dev/sober/gui/DropdownScreen.withAlpha(16777215, 168)));
        dev/sober/gui/CrispText.draw(class_332, 'New size', dev/sober/gui/DropdownScreen.menuFont(0), (float) i12 + 8, (float) i13 + 14, dev/sober/gui/DropdownScreen.menuEm(f22), 0.0f, this.col(dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.ACCENT, 240)));
        this.alpha = f9;
          L622:
        return;
    }
    
    private float viewLeft() {
            // stack=4 locals=1 len=11
        return 693.0 - (float) this.field_22789 / 2.0f * this.baseScale();
    }
    
    private float viewRight() {
            // stack=4 locals=1 len=11
        return 693.0 + (float) this.field_22789 / 2.0f * this.baseScale();
    }
    
    private float viewTop() {
            // stack=4 locals=1 len=11
        return 390.0 - (float) this.field_22790 / 2.0f * this.baseScale();
    }
    
    private float viewBottom() {
            // stack=4 locals=1 len=11
        return 390.0 + (float) this.field_22790 / 2.0f * this.baseScale();
    }
    
    private double uiX(double double) {
            // stack=6 locals=3 len=14
        return double - (double) this.field_22789 / 2.0 / (double) this.renderScale + 693.0;
    }
    
    private double uiY(double double) {
            // stack=6 locals=3 len=14
        return double - (double) this.field_22790 / 2.0 / (double) this.renderScale + 390.0;
    }
    
    private void rect(class_332 class_332, float float, float float2, float float3, float float4, int int, int int2) {
            // stack=8 locals=8 len=19
        if (int2 >>> 24 == 0) goto L38;
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(float), java/lang/Math.round(float2), java/lang/Math.round(float3), java/lang/Math.round(float4), int, this.col(int2));
          L38:
        return;
    }
    
    private void glass(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=8 locals=8 len=35
        if (dev/sober/gui/Theme.liquidGlass() == 0) goto L47;
        dev/sober/gui/Smooth.liquid(class_332, int, int2, int3, int4, int5, this.alpha, 1);
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, dev/sober/gui/MenuKit.alpha(-2146825716, this.alpha));
        goto L65;
          L47:
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, this.col(int6));
          L65:
        return;
    }
    
    private void text(class_332 class_332, String s, int int, int int2, int int3) {
            // stack=7 locals=6 len=40
        if (dev/sober/gui/Theme.menuCrisp() == 0) goto L27;
        dev/sober/gui/ScreenStyle.crisp(class_332, s, (float) int, (float) int2, 1.0f, this.col(int3), 0);
        goto L73;
          L27:
        if (dev/sober/gui/Theme.smoothFont(s) == 0) goto L51;
        dev/sober/gui/SdfText.draw(class_332, s, int, int2, this.col(int3));
        goto L73;
          L51:
        class_332.method_51439(this.field_22793, dev/sober/gui/Theme.text(s), int, int2, this.col(int3), 0);
          L73:
        return;
    }
    
    private int textWidth(String s) {
            // stack=3 locals=2 len=22
        if (dev/sober/gui/Theme.menuCrisp() == 0) goto L18;
        return (int) java/lang/Math.ceil((double) dev/sober/gui/ScreenStyle.crispWidth(s, 1.0f, 0));
          L18:
        if (dev/sober/gui/Theme.smoothFont(s) == 0) goto L32;
        goto L43;
          L32:
          L43:
        return this.field_22793.method_27525(dev/sober/gui/Theme.text(s));
    }
    
    private String fit(String s, int int) {
            // stack=4 locals=3 len=33
        if (int >= 12) goto L10;
        return '';
          L10:
        if (this.textWidth(s) > int) goto L21;
        return s;
          L21:
        if (s.isEmpty() != 0) goto L57;
        if (this.textWidth([lambda: makeConcatWithConstants(s)]) <= int) goto L57;
        s = s.substring(0, s.length() - 1);
        goto L21;
          L57:
        return [lambda: makeConcatWithConstants(s)];
    }
    
    private String tail(String s, int int) {
            // stack=2 locals=3 len=15
          L0:
        if (s.isEmpty() != 0) goto L25;
        if (this.textWidth(s) <= int) goto L25;
        s = s.substring(1);
        goto L0;
          L25:
        return s;
    }
    
    private void icon(class_332 class_332, Category category, int int, int int2, int int3) {
            // stack=15 locals=7 len=42
        switch (dev/sober/gui/DropdownScreen$1.$SwitchMap$dev$sober$module$Category[category.ordinal()]) {
          // (switch bodies unparsed)
        }
          L52:
        goto L97;
          L58:
        goto L97;
          L64:
        goto L97;
          L70:
        goto L97;
          L76:
        goto L97;
          L82:
        goto L97;
          L88:
        goto L97;
          L94:
          L97:
        o6 = 'lock';
        class_332.method_25293(dev/sober/gui/MenuKit.ICON_PIPELINE, net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(o6)]), int, int2, 0.0f, 0.0f, int3, int3, 128, 128, 128, 128, this.col(1));
        return;
    }
    
    private void brand(class_332 class_332, int int, int int2, int int3) {
            // stack=7 locals=5 len=11
        dev/sober/gui/Smooth.brand(class_332, int, int2, int3, this.renderScale, this.col(1));
        return;
    }
    
    private void hit(DropdownScreen$Kind dropdownScreenKind, float float, float float2, float float3, float float4, Object object, int int) {
            // stack=10 locals=8 len=15
        new dev/sober/gui/DropdownScreen$Hit(dropdownScreenKind, float, float2, float3, float4, object, int);
        this.hits.add(new dev/sober/gui/DropdownScreen$Hit(dropdownScreenKind, float, float2, float3, float4, object, int));
        return;
    }
    
    private void clippedHit(DropdownScreen$Kind dropdownScreenKind, float float, float float2, float float3, float float4, Object object, int int, float float5, float float6) {
            // stack=10 locals=12 len=31
        f10 = java/lang/Math.max(float2, float5);
        f11 = java/lang/Math.min(float2 + float4, float6);
        if (Float.compare(f11, f10) <= 0) goto L59;
        new dev/sober/gui/DropdownScreen$Hit(dropdownScreenKind, float, f10, float3, f11 - f10, object, int);
        this.hits.add(new dev/sober/gui/DropdownScreen$Hit(dropdownScreenKind, float, f10, float3, f11 - f10, object, int));
          L59:
        return;
    }
    
    private DropdownScreen$Hit hitAt(double double, double double2) {
            // stack=5 locals=6 len=27
        i5 = this.hits.size() - 1;
          L13:
        if (i5 < 0) goto L61;
        if (((dev/sober/gui/DropdownScreen$Hit) this.hits.get(i5)).contains(double, double2) == 0) goto L55;
        return ((dev/sober/gui/DropdownScreen$Hit) this.hits.get(i5));
          L55:
        i5 += 255;
        goto L13;
          L61:
        return null;
    }
    
    private static boolean inside(double double, double double2, float float, float float2, float float3, float float4) {
            // stack=4 locals=8 len=28
        if (Double.compare(double, (double) float) < 0) goto L42;
        if (Double.compare(double2, (double) float2) < 0) goto L42;
        if (Double.compare(double, (double) float + float3) >= 0) goto L42;
        if (Double.compare(double2, (double) float2 + float4) >= 0) goto L42;
        goto L43;
          L42:
          L43:
        return 0;
    }
    
    private float sinceOpen() {
            // stack=4 locals=1 len=8
        return (float) java/lang/System.nanoTime() - this.openedAt / 1000000000.0;
    }
    
    private static float quint(float float) {
            // stack=3 locals=2 len=22
        float = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float));
        f1 = 1.0f - float;
        return 1.0f - f1 * f1 * f1 * f1 * f1;
    }
    
    private void chevron(class_332 class_332, float float, float float2, float float3, float float4, int int) {
            // stack=6 locals=8 len=27
        o7 = class_332.method_51448();
        o7.pushMatrix();
        o7.translate(float, float2);
        o7.rotate(float4);
        dev/sober/gui/Smooth.triangle(class_332, 0.0f, 0.0f, float3, this.col(int));
        o7.popMatrix();
        return;
    }
    
    private int pillWidth(String s) {
            // stack=4 locals=2 len=11
        return java/lang/Math.round(dev/sober/gui/CrispText.width(s, dev/sober/gui/DropdownScreen.menuFont(1), dev/sober/gui/DropdownScreen.menuEm(8.0), 0.5)) + 40;
    }
    
    private float topY() {
            // stack=2 locals=1 len=5
        return this.viewTop() + 16.0;
    }
    
    private float bottomY() {
            // stack=2 locals=1 len=7
        return this.viewBottom() - 22.0 - 12.0;
    }
    
    private String[] bottomLabels() {
            // stack=5 locals=1 len=25
        /* new java/lang/String[] */
        new array[0] = dev/sober/gui/DropdownScreen.BOTTOM[0];
        new array[1] = dev/sober/gui/DropdownScreen.BOTTOM[1];
        new array[2] = 'LAYOUT';
        new array[3] = dev/sober/gui/DropdownScreen.BOTTOM[2];
        return new array;
    }
    
    private int bottomWidth() {
            // stack=3 locals=7 len=36
        i1 = 0;
        o2 = this.bottomLabels();
        o3 = this.bottomLabels();
        i4 = o3.length;
        i5 = 0;
          L16:
        if (i5 >= i4) goto L44;
        o6 = o3[i5];
        i1 = i1 + this.pillWidth(o6);
        i5 += 1;
        goto L16;
          L44:
        return i1 + o2.length - 1 * 6;
    }
    
    private float barLeft() {
            // stack=1 locals=1 len=4
        return dev/sober/gui/DropdownScreen.layoutLeft(dev/sober/gui/DropdownScreen.PANELS.size());
    }
    
    private float barWidth() {
            // stack=1 locals=1 len=4
        return dev/sober/gui/DropdownScreen.layoutWidth(dev/sober/gui/DropdownScreen.PANELS.size());
    }
    
    private boolean inBars(double double, double double2) {
            // stack=8 locals=5 len=30
        if (dev/sober/gui/DropdownScreen.inside(double, double2, this.barLeft(), this.topY(), this.barWidth(), 34.0) == 0) goto L27;
        goto L55;
          L27:
          L55:
        return dev/sober/gui/DropdownScreen.inside(double, double2, 693.0 - (float) this.bottomWidth() / 2.0f, this.bottomY(), (float) this.bottomWidth(), 22.0);
    }
    
    private void spaced(class_332 class_332, String s, float float, float float2, float float3, int int) {
            // stack=9 locals=7 len=14
        dev/sober/gui/CrispText.draw(class_332, s, dev/sober/gui/DropdownScreen.menuFont(1), float, float2, dev/sober/gui/DropdownScreen.menuEm(float3), 0.5, this.col(int));
        return;
    }
    
    private static String menuFont(boolean boolean) {
            // stack=1 locals=1 len=3
        return dev/sober/gui/Theme.crispFile(boolean);
    }
    
    private static float menuEm(float float) {
            // stack=2 locals=1 len=4
        return float * dev/sober/gui/Theme.crispScale();
    }
    
    private void zeroPanel(class_332 class_332, float float, float float2, float float3, float float4, int int, int int2, int int3) {
            // stack=8 locals=9 len=71
        if (dev/sober/gui/Theme.liquidGlass() == 0) goto L71;
        dev/sober/gui/Smooth.liquid(class_332, java/lang/Math.round(float), java/lang/Math.round(float2), java/lang/Math.round(float3), java/lang/Math.round(float4), int, this.alpha, 1);
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(float), java/lang/Math.round(float2), java/lang/Math.round(float3), java/lang/Math.round(float4), int, dev/sober/gui/MenuKit.alpha(-2146825716, this.alpha));
        goto L148;
          L71:
        dev/sober/gui/MenuKit.shadow(class_332, java/lang/Math.round(float), java/lang/Math.round(float2), java/lang/Math.round(float3), java/lang/Math.round(float4), int, this.alpha * 0.8500000238418579);
        this.rect(class_332, float, float2, float3, float4, int, int2);
        dev/sober/gui/Smooth.outline(class_332, java/lang/Math.round(float), java/lang/Math.round(float2), java/lang/Math.round(float3), java/lang/Math.round(float4), int, this.col(int3));
          L148:
        return;
    }
    
    private static int groupCount(Module module) {
            // stack=2 locals=5 len=27
        i1 = 0;
        o2 = null;
        o3 = dev/sober/gui/DropdownScreen.visibleSettings(module).iterator();
          L14:
        if (o3.hasNext() == 0) goto L58;
        o4 = ((dev/sober/setting/Setting) o3.next());
        if (o4.getGroup().equals(o2) != 0) goto L55;
        o2 = o4.getGroup();
        i1 += 1;
          L55:
        goto L14;
          L58:
        return i1;
    }
    
    private List all(Category category) {
            // stack=2 locals=5 len=26
        new java/util/ArrayList();
        o2 = new java/util/ArrayList();
        o3 = dev/sober/SoberClient.MODULES.all().iterator();
          L20:
        if (o3.hasNext() == 0) goto L59;
        o4 = ((dev/sober/module/Module) o3.next());
        if (o4.category != category) goto L56;
        o2.add(o4);
          L56:
        goto L20;
          L59:
        return o2;
    }
    
    private boolean matches(Module module) {
            // stack=3 locals=2 len=18
        if (this.search.isEmpty() != 0) goto L36;
        if (module.name.toLowerCase(java/util/Locale.ROOT).contains(this.search.toLowerCase(java/util/Locale.ROOT)) == 0) goto L40;
          L36:
        goto L41;
          L40:
          L41:
        return 0;
    }
    
    private List modules(Category category) {
            // stack=2 locals=5 len=27
        new java/util/ArrayList();
        o2 = new java/util/ArrayList();
        o3 = this.all(category).iterator();
          L19:
        if (o3.hasNext() == 0) goto L58;
        o4 = ((dev/sober/module/Module) o3.next());
        if (this.matches(o4) == 0) goto L55;
        o2.add(o4);
          L55:
        goto L19;
          L58:
        return o2;
    }
    
    private static List visibleSettings(Module module) {
            // stack=2 locals=4 len=25
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        o2 = module.getSettings().iterator();
          L18:
        if (o2.hasNext() == 0) goto L53;
        o3 = ((dev/sober/setting/Setting) o2.next());
        if (o3.isVisible() == 0) goto L50;
        o1.add(o3);
          L50:
        goto L18;
          L53:
        return o1;
    }
    
    private float settingHeight(Setting setting) {
            // stack=5 locals=3 len=22
        if ((setting instanceof dev/sober/setting/IntSetting) == 0) goto L11;
        return 28.0;
          L11:
        if ((setting instanceof dev/sober/setting/ColorSetting) == 0) goto L42;
        o2 = ((dev/sober/setting/ColorSetting) setting);
        goto L45;
          L42:
          L45:
        return 20.0;
    }
    
    private static int tileColumns() {
            // stack=2 locals=0 len=4
        return java/lang/Math.max(1, 5);
    }
    
    private static int tileRows(int int) {
            // stack=2 locals=1 len=8
        return int + dev/sober/gui/DropdownScreen.tileColumns() - 1 / dev/sober/gui/DropdownScreen.tileColumns();
    }
    
    private float settingsHeight(Module module) {
            // stack=4 locals=8 len=96
        f2 = 4.0;
        if ((module instanceof dev/sober/module/Status) == 0) goto L47;
        o3 = ((dev/sober/module/Status) module);
        i4 = ((dev/sober/module/Status) module).statusRows().size();
        if (((dev/sober/module/Status) module).statusRows().size() <= 0) goto L47;
        f2 = f2 + (float) 16 + i4 * 30 + 3;
          L47:
        i5 = dev/sober/gui/MenuKit.presetCount(module);
        if (dev/sober/gui/MenuKit.presetCount(module) <= 0) goto L84;
        if (dev/sober/gui/MenuKit.presetIcons(module) == 0) goto L84;
        f2 = f2 + (float) 15 + dev/sober/gui/DropdownScreen.tileRows(i5) * 27 + 3;
        goto L103;
          L84:
        if (i5 <= 0) goto L103;
        f2 = f2 + (float) 15 + i5 * 20 + 3;
          L103:
        o6 = dev/sober/gui/DropdownScreen.visibleSettings(module).iterator();
          L114:
        if (o6.hasNext() == 0) goto L148;
        o7 = ((dev/sober/setting/Setting) o6.next());
        f2 = f2 + this.settingHeight(o7);
        goto L114;
          L148:
        f2 = f2 + (float) 13 * dev/sober/gui/DropdownScreen.groupCount(module);
        if (module.bindable() == 0) goto L172;
        f2 = f2 + 20.0;
          L172:
        return f2 + 2.0f;
    }
    
    private float moduleHeight(Module module) {
            // stack=5 locals=2 len=13
        return 21.0 + this.settingsHeight(module) + 4.0 * this.value('expand', module);
    }
    
    private float rowHeight(Module module) {
            // stack=4 locals=2 len=9
        return this.moduleHeight(module) * this.value('match', module);
    }
    
    private void clampPanel(DropdownScreen$Panel dropdownScreenPanel) {
            // stack=6 locals=2 len=43
        dropdownScreenPanel.x = java/lang/Math.clamp(dropdownScreenPanel.x, this.viewLeft() + 2.0f, java/lang/Math.max(this.viewLeft() + 2.0f, this.viewRight() - 166.0 - 2.0f));
        dropdownScreenPanel.y = java/lang/Math.clamp(dropdownScreenPanel.y, this.viewTop() + 76.0, java/lang/Math.max(this.viewTop() + 76.0, this.viewBottom() - 34.0 - 22.0 - 30.0));
        return;
    }
    
    private void front(DropdownScreen$Panel dropdownScreenPanel) {
            // stack=2 locals=2 len=9
        dev/sober/gui/DropdownScreen.ORDER.remove(dropdownScreenPanel);
        dev/sober/gui/DropdownScreen.ORDER.add(dropdownScreenPanel);
        return;
    }
    
     void method_25420(class_332 class_332, int int, int int2, float float) {
            // stack=9 locals=8 len=88
        if (this.field_22787.field_1687 != null) goto L22;
        this.method_25420(class_332, int, int2, float);
        goto L195;
          L22:
        if (((java/lang/Boolean) dev/sober/gui/DropdownScreen.options().blur.get()).booleanValue() == 0) goto L44;
        class_332.method_71278();
          L44:
        if (dev/sober/gui/Theme.liquidGlass() == 0) goto L85;
        goto L86;
          L85:
          L86:
        i5 = java/lang/Math.round(0.44999998807907104 * 1.0f);
        class_332.method_25294(0, 0, this.field_22789, this.field_22790, dev/sober/gui/DropdownScreen.withAlpha(526861, i5));
        if (dev/sober/gui/Theme.liquidGlass() == 0) goto L195;
        f6 = (float) ((java/lang/Integer) dev/sober/gui/DropdownScreen.options().glassTint.get()).intValue() / 100.0 * this.alpha;
        i7 = dev/sober/gui/Theme.glassTint();
        class_332.method_25296(0, 0, this.field_22789, this.field_22790, dev/sober/gui/DropdownScreen.withAlpha(i7, java/lang/Math.round(80.0 * f6)), dev/sober/gui/DropdownScreen.withAlpha(656912, java/lang/Math.round(112.0 * f6)));
          L195:
        return;
    }
    
     void method_25394(class_332 class_332, int int, int int2, float float) {
            // stack=6 locals=21 len=313
        dev/sober/gui/DropdownScreen.palette();
        l5 = java/lang/System.nanoTime();
        this.delta = java/lang/Math.min(0.05999999865889549, (float) l5 - this.lastFrame / 1000000000.0);
        this.lastFrame = l5;
        this.frame = l5;
        if (this.closing == 0) goto L59;
        goto L60;
          L59:
          L60:
        if (this.closing == 0) goto L73;
        goto L76;
          L73:
          L76:
        this.openProgress.openProgress = 0.0f.approach(1.0f, 11.0, 6.5);
        if (this.closing == 0) goto L111;
        if (Float.compare(this.openProgress, 0.02500000037252903) >= 0) goto L111;
        this.field_22787.method_1507(null);
        goto L619;
          L111:
        this.alpha = 1.0f - (float) java/lang/Math.pow((double) 1.0f - this.openProgress, 3.0);
        if (Float.compare(this.scaleShown, 0.0f) >= 0) goto L160;
        this.scaleShown = (float) ((java/lang/Integer) dev/sober/gui/DropdownScreen.options().guiScale.get()).intValue();
          L160:
        if (this.previewingScale() != 0) goto L198;
        this.scaleShown = this.approach(this.scaleShown, (float) ((java/lang/Integer) dev/sober/gui/DropdownScreen.options().guiScale.get()).intValue(), 11.0);
          L198:
        f7 = this.baseScale();
        this.renderScale = this.baseScale();
        this.hits.clear();
        this.tooltip = null;
        o8 = class_332.method_51448();
        o8.pushMatrix();
        o8.translate((float) this.field_22789 / 2.0f, (float) this.field_22790 / 2.0f);
        o8.scale(f7, f7);
        o8.translate(-693.0, -390.0);
        i9 = (int) java/lang/Math.round(this.uiX((double) int));
        i10 = (int) java/lang/Math.round(this.uiY((double) int2));
        o11 = this.topPanel((double) i9, (double) i10);
        i12 = 1;
        new java/util/ArrayList(dev/sober/gui/DropdownScreen.ORDER);
        o13 = new java/util/ArrayList(dev/sober/gui/DropdownScreen.ORDER).iterator();
          L331:
        if (o13.hasNext() == 0) goto L553;
        o14 = ((dev/sober/gui/DropdownScreen$Panel) o13.next());
        this.clampPanel(o14);
        if (i12 != 0) goto L368;
        class_332.method_71048();
          L368:
        i12 = 0;
        if (o14 == o11) goto L387;
        if (this.draggingPanel != o14) goto L391;
          L387:
        goto L392;
          L391:
          L392:
        i15 = 0;
        f16 = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, this.sinceOpen() - (float) o14.category.ordinal() * 0.07500000298023224 / 0.949999988079071));
        f17 = f16 - 1.0f;
        f18 = 1.0f + 2.0999999046325684 * f17 * f17 * f17 + 1.100000023841858 * f17 * f17;
        f19 = dev/sober/gui/DropdownScreen.quint(f16 * 1.5);
        f20 = this.alpha;
        this.alpha = f20 * f19;
        o8.pushMatrix();
        o8.translate(0.0f, 54.0 * 1.0f - f18);
        if (i15 == 0) goto L519;
        goto L522;
          L519:
          L522:
        if (i15 == 0) goto L532;
        goto L535;
          L532:
          L535:
        o14.drawPanel(i9, -2147483648, i10, -2147483648);
        o8.popMatrix();
        this.alpha = f20;
        goto L331;
          L553:
        class_332.method_71048();
        this.drawTopBar(class_332, i9, i10);
        this.drawBottomBar(class_332, i9, i10);
        this.drawConfigPopup(class_332, i9, i10);
        o8.popMatrix();
        class_332.method_71048();
        this.drawScalePreview(class_332);
        class_332.method_71048();
        dev/sober/gui/Notifications.render(class_332, 1);
        class_332.method_71048();
        this.drawTooltip(class_332, int, int2);
          L619:
        dusk/gifts/Custom.tab(class_332, int, int2);
        return;
    }
    
    private DropdownScreen$Panel topPanel(double double, double double2) {
            // stack=9 locals=7 len=57
        if (this.inBars(double, double2) == 0) goto L11;
        return null;
          L11:
        if (Float.compare(this.popupOpen, 0.5) <= 0) goto L48;
        if (dev/sober/gui/DropdownScreen.inside(double, double2, (float) this.popupX, (float) this.popupY, 436.0, 254.0) == 0) goto L48;
        return null;
          L48:
        i5 = dev/sober/gui/DropdownScreen.ORDER.size() - 1;
          L60:
        if (i5 < 0) goto L121;
        o6 = ((dev/sober/gui/DropdownScreen$Panel) dev/sober/gui/DropdownScreen.ORDER.get(i5));
        if (dev/sober/gui/DropdownScreen.inside(double, double2, o6.x, o6.y, 166.0, java/lang/Math.max(34.0, o6.height)) == 0) goto L115;
        return o6;
          L115:
        i5 += 255;
        goto L60;
          L121:
        return null;
    }
    
    private void drawPanel(class_332 class_332, DropdownScreen$Panel dropdownScreenPanel, int int, int int2) {
            // stack=11 locals=32 len=625
        o5 = this.all(dropdownScreenPanel.category);
        i6 = 0;
        o7 = o5.iterator();
          L22:
        if (o7.hasNext() == 0) goto L192;
        o8 = ((dev/sober/module/Module) o7.next());
        i9 = this.matches(o8);
        if (i9 == 0) goto L60;
        i6 += 1;
          L60:
        this.anim('match', o8, i9);
        i10 = dev/sober/gui/DropdownScreen.EXPANDED.contains(o8);
        this.anim('expand', o8, i10);
        if (i10 != 0) goto L117;
        if (Float.compare(this.value('expand', o8), 0.009999999776482582) < 0) goto L189;
          L117:
        o11 = o8.getSettings().iterator();
          L129:
        if (o11.hasNext() == 0) goto L189;
        o12 = ((dev/sober/setting/Setting) o11.next());
        if ((o12 instanceof dev/sober/setting/ColorSetting) == 0) goto L186;
        o13 = ((dev/sober/setting/ColorSetting) o12);
        this.anim('picker', o13, dev/sober/gui/DropdownScreen.OPEN_COLORS.contains(o13));
          L186:
        goto L129;
          L189:
        goto L22;
          L192:
        o7 = java/lang/Math.round(dropdownScreenPanel.x);
        o8 = java/lang/Math.round(dropdownScreenPanel.y);
        if (dropdownScreenPanel.collapsed != 0) goto L229;
        goto L230;
          L229:
          L230:
        i9 = 'open'.anim(dropdownScreenPanel.category, 1, 0);
        i10 = 0.0f;
        o11 = o5.iterator();
          L247:
        if (o11.hasNext() == 0) goto L283;
        o12 = ((dev/sober/module/Module) o11.next());
        i10 = i10 + this.rowHeight(o12);
        goto L247;
          L283:
        o11 = 6.0 + i10;
        if (i6 != 0) goto L306;
        o11 = java/lang/Math.max(28.0, o11);
          L306:
        o12 = java/lang/Math.max(40.0, this.bottomY() - 12.0 - (float) o8 + 34);
        dropdownScreenPanel.content = o11;
        dropdownScreenPanel.view = java/lang/Math.min(o11, o12);
        dropdownScreenPanel.scrollTarget = java/lang/Math.clamp(dropdownScreenPanel.scrollTarget, 0.0f, java/lang/Math.max(0.0f, o11 - dropdownScreenPanel.view));
        dropdownScreenPanel.scroll = this.approach(dropdownScreenPanel.scroll, dropdownScreenPanel.scrollTarget, 10.0);
        o13 = dropdownScreenPanel.view * i9;
        i14 = 34 + java/lang/Math.round(o13);
        dropdownScreenPanel.height = (float) i14;
        this.hit(dev/sober/gui/DropdownScreen$Kind.PANEL, (float) o7, (float) o8, 166.0, (float) i14, dropdownScreenPanel, 0);
        this.zeroPanel(class_332, (float) o7, (float) o8, 166.0, (float) i14, 9, dev/sober/gui/DropdownScreen.PANEL, 587202559);
        if (dev/sober/gui/Theme.liquidGlass() != 0) goto L512;
        if (Float.compare(i9, 0.05000000074505806) <= 0) goto L512;
        this.rect(class_332, (float) o7 + 10, (float) o8 + 32, 146.0, 1.0f, 0, dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.ACCENT, java/lang/Math.round(96.0 * i9)));
          L512:
        i15 = dev/sober/gui/DropdownScreen.inside((double) int, (double) int2, (float) o7, (float) o8, 166.0, 34.0);
        if (i15 != 0) goto L555;
        if (this.draggingPanel != dropdownScreenPanel) goto L559;
          L555:
        goto L560;
          L559:
          L560:
        f16 = 'header'.anim(dropdownScreenPanel.category, 1, 0);
        if (Float.compare(f16, 0.009999999776482582) <= 0) goto L611;
        this.rect(class_332, (float) o7 + 4, (float) o8 + 4, 158.0, 26.0, 4, dev/sober/gui/DropdownScreen.withAlpha(16777215, java/lang/Math.round(12.0 * f16)));
          L611:
        this.icon(class_332, dropdownScreenPanel.category, o7 + 12, o8 + 11, 12);
        o17 = this.fit(dropdownScreenPanel.category.title.toUpperCase(java/util/Locale.ROOT), 106);
        this.spaced(class_332, o17, (float) o7 + 32, (float) o8 + 20.5, 9.199999809265137, 1);
        f18 = java/lang/Math.max(f16, 1.0f - i9);
        if (Float.compare(f18, 0.009999999776482582) <= 0) goto L757;
        this.chevron(class_332, (float) o7 + 166 - 15, (float) o8 + 17.0, 5.0, (float) 1.5707963267948966 + 1.5707963267948966 * (double) i9, dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.lerp(dev/sober/gui/DropdownScreen.MUTED, dev/sober/gui/DropdownScreen.TEXT, f16), java/lang/Math.round(255.0 * f18)));
          L757:
        this.hit(dev/sober/gui/DropdownScreen$Kind.HEADER, (float) o7, (float) o8, 166.0, 34.0, dropdownScreenPanel, 0);
        if (i15 == 0) goto L794;
        this.hover(dropdownScreenPanel.category, 'Drag to move. Click to fold the panel in or out.');
          L794:
        if (Float.compare(o13, 0.5) < 0) goto L1294;
        i19 = o8 + 34 - 2;
        i20 = i19 + java/lang/Math.round(o13);
        class_332.method_44379(o7, i19, o7 + 166, i20);
        f21 = (float) i19 - dropdownScreenPanel.scroll;
        f22 = this.sinceOpen() - (float) dropdownScreenPanel.category.ordinal() * 0.07500000298023224 - 0.2199999988079071;
        i23 = 0;
        o24 = o5.iterator();
          L883:
        if (o24.hasNext() == 0) goto L1118;
        o25 = ((dev/sober/module/Module) o24.next());
        f26 = this.rowHeight(o25);
        if (Float.compare(f26, 0.5) < 0) goto L1115;
        i27 = java/lang/Math.max(i19, java/lang/Math.round(f21));
        i28 = java/lang/Math.min(i20, java/lang/Math.round(f21 + f26));
        if (i28 <= i27) goto L1105;
        f29 = dev/sober/gui/DropdownScreen.quint(f22 - (float) i23 * 0.02199999988079071 / 0.6000000238418579);
        f30 = this.alpha;
        this.alpha = f30 * f29;
        if (Float.compare(this.value('match', o25), 1.0f) >= 0) goto L1008;
        goto L1009;
          L1008:
          L1009:
        i31 = 0;
        if (i31 == 0) goto L1032;
        class_332.method_44379(o7, i27, o7 + 166, i28);
          L1032:
        if (Float.compare(dropdownScreenPanel.content, dropdownScreenPanel.view + 1.0f) <= 0) goto L1059;
        goto L1060;
          L1059:
          L1060:
        if (i31 == 0) goto L1073;
        goto L1075;
          L1073:
          L1075:
        if (i31 == 0) goto L1085;
        goto L1087;
          L1085:
          L1087:
        o7.drawModule(f21, 6, 0, int, int2, i27, i19, i28, i20);
        if (i31 == 0) goto L1099;
        class_332.method_44380();
          L1099:
        this.alpha = f30;
          L1105:
        f21 = f21 + f26;
        i23 += 1;
          L1115:
        goto L883;
          L1118:
        if (i6 != 0) goto L1194;
        o24 = 1.0f - java/lang/Math.min(1.0f, i10 / 21.0);
        if (Float.compare(1.0f - java/lang/Math.min(1.0f, i10 / 21.0), 0.009999999776482582) <= 0) goto L1194;
        if (this.search.isEmpty() == 0) goto L1163;
        goto L1166;
          L1163:
          L1166:
        class_332.text('Empty', 'No matches', o7 + 12, i19 + 9, dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.MUTED, java/lang/Math.round(255.0 * o24)));
          L1194:
        class_332.method_44380();
        if (Float.compare(dropdownScreenPanel.content, dropdownScreenPanel.view + 1.0f) <= 0) goto L1294;
        o25 = java/lang/Math.max(16.0, o13 * dropdownScreenPanel.view / dropdownScreenPanel.content);
        f26 = (float) i19 + o13 - o25 * dropdownScreenPanel.scroll / java/lang/Math.max(1.0f, dropdownScreenPanel.content - dropdownScreenPanel.view);
        this.rect(class_332, (float) o7 + 166 - 7, f26 + 2.0f, 2.5, o25 - 6.0, 1, 1023410175);
          L1294:
        return;
    }
    
    private String fitCrisp(String s, String s2, float float, float float2) {
            // stack=4 locals=5 len=35
        if (Float.compare(dev/sober/gui/CrispText.width(s, s2, float, 0.0f), float2) > 0) goto L15;
        return s;
          L15:
        if (s.length() <= 1) goto L56;
        if (Float.compare(dev/sober/gui/CrispText.width([lambda: makeConcatWithConstants(s)], s2, float, 0.0f), float2) <= 0) goto L56;
        s = s.substring(0, s.length() - 1);
        goto L15;
          L56:
        return [lambda: makeConcatWithConstants(s)];
    }
    
    private void drawModule(class_332 class_332, Module module, int int, float float, int int2, int int3, int int4, int int5, int int6) {
            // stack=12 locals=29 len=428
        i10 = int + 6;
        i11 = 154 - int2;
        i12 = java/lang/Math.round(float);
        if (int3 < i10) goto L76;
        if (int3 >= i10 + i11) goto L76;
        if (Float.compare((float) int4, java/lang/Math.max(float, (float) int5)) < 0) goto L76;
        if (Float.compare((float) int4, java/lang/Math.min(float + 20.0, (float) int6)) >= 0) goto L76;
        goto L77;
          L76:
          L77:
        i13 = 0;
        if (i13 == 0) goto L101;
        if (int3 < i10 + i11 - 22) goto L101;
        goto L102;
          L101:
          L102:
        i14 = 0;
        f15 = this.anim('module', module, i13);
        i16 = 0;
        if (i16 != 0) goto L138;
        if (module.isActive() == 0) goto L142;
          L138:
        goto L143;
          L142:
          L143:
        f17 = 'enabled'.anim(module, 1, 0);
        f18 = this.value('expand', module);
        f19 = java/lang/Math.max(f15 * 0.6000000238418579, this.value('expand', module) * 0.6000000238418579);
        f20 = java/lang/Math.max(f17, java/lang/Math.max(f15 * 0.6000000238418579, this.value('expand', module) * 0.6000000238418579) * 0.6000000238418579);
        if (Float.compare(f20, 0.009999999776482582) <= 0) goto L342;
        if (i16 != 0) goto L342;
        this.rect(class_332, (float) i10, (float) i12, (float) i11, 20.0, 5, dev/sober/gui/DropdownScreen.withAlpha(16777215, java/lang/Math.round(14.0 * f19)));
        if (Float.compare(f17, 0.009999999776482582) <= 0) goto L342;
        this.rect(class_332, (float) i10, (float) i12, (float) i11, 20.0, 5, dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.ACCENT, java/lang/Math.round(48.0 * f17)));
        dev/sober/gui/Smooth.outline(class_332, i10, i12, i11, 20, 5, this.col(dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.ACCENT, java/lang/Math.round(84.0 * f17))));
        this.rect(class_332, (float) i10 + 2, (float) i12 + 5, 2.0f, 10.0, 1, dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.ACCENT, java/lang/Math.round(255.0 * f17)));
          L342:
        f21 = this.press(module);
        if (Float.compare(this.press(module), 0.0f) <= 0) goto L392;
        this.rect(class_332, (float) i10, (float) i12, (float) i11, 20.0, 3, dev/sober/gui/DropdownScreen.withAlpha(16777215, java/lang/Math.round(255.0 * f21 * 0.11999999731779099)));
          L392:
        if (Float.compare(f17, 0.5) <= 0) goto L405;
        goto L406;
          L405:
          L406:
        o22 = dev/sober/gui/DropdownScreen.menuFont(0);
        if (dev/sober/gui/Theme.liquidGlass() == 0) goto L423;
        goto L426;
          L423:
          L426:
        i23 = dev/sober/gui/DropdownScreen.lerp(dev/sober/gui/DropdownScreen.lerp(-3946546, -1512722, f15), 1, f17);
        if (i16 == 0) goto L470;
        goto L472;
          L470:
          L472:
        o24 = dev/sober/gui/Theme.label(module.name).fitCrisp(o22, dev/sober/gui/DropdownScreen.menuEm(8.800000190734863), i11, (float) 52 - 30);
        dev/sober/gui/CrispText.draw(class_332, o24, o22, (float) i10 + 7, (float) i12 + 13.399999618530273, dev/sober/gui/DropdownScreen.menuEm(8.800000190734863), 0.10000000149011612, this.col(i23));
        if (i14 == 0) goto L524;
        goto L525;
          L524:
          L525:
        f25 = java/lang/Math.max(0.0f, f18);
        f26 = (float) i10 + i11 - 12;
        f27 = (float) i12 + 10.0;
        if (i16 == 0) goto L647;
        f28 = dev/sober/gui/CrispText.width('OPEN', dev/sober/gui/DropdownScreen.menuFont(1), dev/sober/gui/DropdownScreen.menuEm(8.0), 0.4000000059604645);
        if (this.configOpen == 0) goto L631;
        goto L632;
          L631:
          L632:
        dev/sober/gui/CrispText.draw('OPEN', dev/sober/gui/DropdownScreen.menuFont(1), (float) i10 + i11 - 8 - f28, (float) i12 + 13.199999809265137, dev/sober/gui/DropdownScreen.menuEm(8.0), 0.4000000059604645, this, -2829096.col(dev/sober/gui/DropdownScreen.lerp(1, f15, java/lang/Math.max(1.0f, 0.0f))));
        goto L747;
          L647:
        if (Float.compare(f25, 0.009999999776482582) <= 0) goto L706;
        this.chevron(class_332, f26, f27, 4.0, (float) 1.5707963267948966 + 1.5707963267948966 * (double) f18, dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.lerp(dev/sober/gui/DropdownScreen.MUTED, dev/sober/gui/DropdownScreen.TEXT, f18), java/lang/Math.round(255.0 * f25)));
        goto L747;
          L706:
        f28 = 1.7999999523162842 + 0.4000000059604645 * f17;
        dev/sober/gui/Smooth.softDot(class_332, f26, f27, f28, this.col(dev/sober/gui/DropdownScreen.lerp(1023410175, dev/sober/gui/DropdownScreen.ACCENT | -16777216, f17)));
          L747:
        this.clippedHit(dev/sober/gui/DropdownScreen$Kind.MODULE, (float) i10, float, (float) i11, 20.0, module, 0, (float) int5, (float) int6);
        if (i16 != 0) goto L810;
        this.clippedHit(dev/sober/gui/DropdownScreen$Kind.MORE, (float) i10 + i11 - 22, float, 22.0, 20.0, module, 0, (float) int5, (float) int6);
          L810:
        if (i13 == 0) goto L824;
        this.hover(module, module.description);
          L824:
        if (Float.compare(f18, 0.009999999776482582) <= 0) goto L856;
        this.drawModuleSettings(class_332, module, int, float + 21.0, f18, int3, int4, int5, int6);
          L856:
        return;
    }
    
    private void drawModuleSettings(class_332 class_332, Module module, int int, float float, float float2, int int2, int int3, int int4, int int5) {
            // stack=10 locals=28 len=910
        f10 = this.settingsHeight(module);
        f11 = f10 * float2;
        i12 = java/lang/Math.max(int4, java/lang/Math.round(float));
        i13 = java/lang/Math.min(int5, java/lang/Math.round(float + f11));
        if (i13 <= i12) goto L1842;
        class_332.method_44379(int, i12, int + 166, i13);
        this.rect(class_332, (float) int + 6, float, 154.0, f10, 4, 939524096);
        i14 = int + 6 + 4;
        i15 = 146;
        f16 = float + 4.0;
        if (module.bindable() == 0) goto L450;
        if (int2 < i14) goto L166;
        if (int2 >= i14 + i15) goto L166;
        if (Float.compare((float) int3, java/lang/Math.max(f16, (float) i12)) < 0) goto L166;
        if (Float.compare((float) int3, java/lang/Math.min(f16 + 18.0, (float) i13)) >= 0) goto L166;
        goto L167;
          L166:
          L167:
        i17 = 0;
        if (this.binding != module) goto L181;
        goto L182;
          L181:
          L182:
        i18 = 0;
        if (i17 != 0) goto L199;
        if (i18 == 0) goto L203;
          L199:
        goto L204;
          L203:
          L204:
        f19 = 'bind'.anim(module, 1, 0);
        this.rect(class_332, (float) i14, f16, (float) i15, 18.0, 4, dev/sober/gui/DropdownScreen.lerp(dev/sober/gui/DropdownScreen.CARD, dev/sober/gui/DropdownScreen.CARD_HOVER, f19));
        this.text(class_332, dev/sober/gui/Theme.label('Keybind'), i14 + 7, java/lang/Math.round(f16 + 5.0), dev/sober/gui/DropdownScreen.MUTED);
        if (i18 == 0) goto L277;
        goto L284;
          L277:
          L284:
        o20 = 'Press a key'.fit(dev/sober/gui/MenuKit.keyName(module.getKey()), i15 - 70);
        i21 = this.textWidth(o20) + 10;
        if (i18 == 0) goto L347;
        goto L350;
          L347:
          L350:
        class_332.rect((float) i14 + i15 - 3 - i21, f16 + 3.0, (float) i21, 12.0, 3, dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.ACCENT, 85), dev/sober/gui/DropdownScreen.VALUE);
        if (i18 == 0) goto L389;
        goto L392;
          L389:
          L392:
        class_332.text(o20, i14 + i15 - 3 - i21 + 5, java/lang/Math.round(f16 + 5.0), dev/sober/gui/DropdownScreen.TEXT, dev/sober/gui/DropdownScreen.MUTED);
        this.clippedHit(dev/sober/gui/DropdownScreen$Kind.BIND, (float) i14, f16, (float) i15, 18.0, module, 0, (float) i12, (float) i13);
        if (i17 == 0) goto L442;
        this.hover([lambda: makeConcatWithConstants(module.name)], 'Click, then press a key. Escape or Delete removes the bind.');
          L442:
        f16 = f16 + 20.0;
          L450:
        if ((module instanceof dev/sober/module/Status) == 0) goto L966;
        i17 = ((dev/sober/module/Status) module);
        i18 = ((dev/sober/module/Status) module).statusRows();
        if (((dev/sober/module/Status) module).statusRows().isEmpty() != 0) goto L966;
        this.text(class_332, this.fit(i17.statusTitle(), i15 - 6), i14 + 3, java/lang/Math.round(f16 + 4.0), dev/sober/gui/DropdownScreen.MUTED);
        f16 = f16 + 16.0;
        f19 = 0;
          L528:
        if (f19 >= i18.size()) goto L958;
        o20 = ((dev/sober/module/Status$Row) i18.get(f19));
        if (int2 < i14) goto L609;
        if (int2 >= i14 + i15) goto L609;
        if (Float.compare((float) int3, java/lang/Math.max(f16, (float) i12)) < 0) goto L609;
        if (Float.compare((float) int3, java/lang/Math.min(f16 + 28.0, (float) i13)) >= 0) goto L609;
        goto L610;
          L609:
          L610:
        i21 = 0;
        f22 = this.anim('status', [lambda: makeConcatWithConstants(module.name, f19)], i21);
        this.rect(class_332, (float) i14, f16, (float) i15, 28.0, 4, dev/sober/gui/DropdownScreen.lerp(dev/sober/gui/DropdownScreen.CARD, dev/sober/gui/DropdownScreen.CARD_HOVER, f22));
        f23 = this.press([lambda: makeConcatWithConstants(f19)]);
        if (Float.compare(f23, 0.0f) <= 0) goto L719;
        this.rect(class_332, (float) i14, f16, (float) i15, 28.0, 6, dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.ACCENT, java/lang/Math.round(255.0 * f23 * 0.2199999988079071)));
          L719:
        i24 = this.textWidth(o20.badge()) + 10;
        this.rect(class_332, (float) i14 + i15 - 5 - i24, f16 + 7.0, (float) i24, 14.0, 7, o20.badgeColor());
        this.text(class_332, o20.badge(), i14 + i15 - 5 - i24 + 5, java/lang/Math.round(f16 + 10.0), 1);
        this.text(class_332, this.fit(o20.title(), i15 - i24 - 18), i14 + 7, java/lang/Math.round(f16 + 4.0), dev/sober/gui/DropdownScreen.TEXT);
        this.text(class_332, this.fit(o20.detail(), i15 - i24 - 18), i14 + 7, java/lang/Math.round(f16 + 16.0), dev/sober/gui/DropdownScreen.lerp(dev/sober/gui/DropdownScreen.MUTED, dev/sober/gui/DropdownScreen.ACCENT, f22));
        this.clippedHit(dev/sober/gui/DropdownScreen$Kind.STATUS, (float) i14, f16, (float) i15, 28.0, o20.link(), f19, (float) i12, (float) i13);
        if (i21 == 0) goto L944;
        this.hover([lambda: makeConcatWithConstants(module.name, f19)], i17.statusDescription());
          L944:
        f16 = f16 + 30.0;
        f19 += 1;
        goto L528;
          L958:
        f16 = f16 + 3.0;
          L966:
        f19 = dev/sober/gui/MenuKit.presetCount(module);
        if (dev/sober/gui/MenuKit.presetCount(module) <= 0) goto L1360;
        if (dev/sober/gui/MenuKit.presetIcons(module) == 0) goto L1360;
        this.text(class_332, 'PRESETS', i14 + 3, java/lang/Math.round(f16 + 4.0), dev/sober/gui/DropdownScreen.MUTED);
        f16 = f16 + 15.0;
        o20 = dev/sober/gui/DropdownScreen.tileColumns();
        i21 = (float) i14 + (float) i15 - o20 * 27 - 3 / 2.0f;
        f22 = 0;
          L1042:
        if (f22 >= f19) goto L1341;
        f23 = i21 + (float) f22 % o20 * 27;
        i24 = f16 + (float) f22 / o20 * 27;
        if (Float.compare(i24 + 24.0, (float) i12) < 0) goto L1335;
        if (Float.compare(i24, (float) i13) > 0) goto L1335;
        i25 = dev/sober/gui/MenuKit.presetActive(module, f22);
        if (Float.compare((float) int2, f23) < 0) goto L1167;
        if (Float.compare((float) int2, f23 + 24.0) >= 0) goto L1167;
        if (Float.compare((float) int3, java/lang/Math.max(i24, (float) i12)) < 0) goto L1167;
        if (Float.compare((float) int3, java/lang/Math.min(i24 + 24.0, (float) i13)) >= 0) goto L1167;
        goto L1168;
          L1167:
          L1168:
        i26 = 0;
        f27 = this.anim('preset', [lambda: makeConcatWithConstants(module.name, f22)], i26);
        this.rect(class_332, f23, i24, 24.0, 24.0, 5, dev/sober/gui/DropdownScreen.lerp(dev/sober/gui/DropdownScreen.CARD, dev/sober/gui/DropdownScreen.CARD_HOVER, f27));
        if (i25 == 0) goto L1250;
        dev/sober/gui/Smooth.outline(class_332, java/lang/Math.round(f23), java/lang/Math.round(i24), 24, 24, 5, this.col(dev/sober/gui/DropdownScreen.ACCENT));
          L1250:
        dev/sober/gui/MenuKit.presetItem(class_332, dev/sober/gui/MenuKit.presetIcon(module, f22), f23 + 12.0, i24 + 12.0 - f27, 18.0 + 2.0f * f27);
        this.clippedHit(dev/sober/gui/DropdownScreen$Kind.PRESET, f23, i24, 24.0, 24.0, module, f22, (float) i12, (float) i13);
        if (i26 == 0) goto L1335;
        this.hover([lambda: makeConcatWithConstants(module.name, f22)], dev/sober/gui/MenuKit.presetName(module, f22));
          L1335:
        f22 += 1;
        goto L1042;
          L1341:
        f16 = f16 + (float) dev/sober/gui/DropdownScreen.tileRows(f19) * 27 + 3;
        goto L1671;
          L1360:
        if (f19 <= 0) goto L1671;
        this.text(class_332, 'PRESETS', i14 + 3, java/lang/Math.round(f16 + 4.0), dev/sober/gui/DropdownScreen.MUTED);
        f16 = f16 + 15.0;
        o20 = 0;
          L1400:
        if (o20 >= f19) goto L1663;
        i21 = dev/sober/gui/MenuKit.presetActive(module, o20);
        if (int2 < i14) goto L1470;
        if (int2 >= i14 + i15) goto L1470;
        if (Float.compare((float) int3, java/lang/Math.max(f16, (float) i12)) < 0) goto L1470;
        if (Float.compare((float) int3, java/lang/Math.min(f16 + 18.0, (float) i13)) >= 0) goto L1470;
        goto L1471;
          L1470:
          L1471:
        f22 = 0;
        f23 = this.anim('preset', [lambda: makeConcatWithConstants(module.name, o20)], f22);
        if (i21 == 0) goto L1520;
        goto L1531;
          L1520:
          L1531:
        class_332.rect((float) i14, f16, (float) i15, 18.0, 4, dev/sober/gui/DropdownScreen.ACCENT, dev/sober/gui/DropdownScreen.lerp(dev/sober/gui/DropdownScreen.CARD, dev/sober/gui/DropdownScreen.CARD_HOVER, f23));
        if (i21 == 0) goto L1576;
        goto L1579;
          L1576:
          L1579:
        class_332.text(this.fit(dev/sober/gui/MenuKit.presetName(module, o20), i15 - 16), i14 + 7, java/lang/Math.round(f16 + 5.0), -16182498, dev/sober/gui/DropdownScreen.TEXT);
        this.clippedHit(dev/sober/gui/DropdownScreen$Kind.PRESET, (float) i14, f16, (float) i15, 18.0, module, o20, (float) i12, (float) i13);
        if (f22 == 0) goto L1649;
        if ((module instanceof dev/sober/module/Presets) == 0) goto L1649;
        i24 = ((dev/sober/module/Presets) module);
        this.hover([lambda: makeConcatWithConstants(module.name, o20)], i24.presetDescription());
          L1649:
        f16 = f16 + 20.0;
        o20 += 1;
        goto L1400;
          L1663:
        f16 = f16 + 3.0;
          L1671:
        o20 = null;
        i21 = dev/sober/gui/DropdownScreen.visibleSettings(module).iterator();
          L1685:
        if (i21.hasNext() == 0) goto L1838;
        f22 = ((dev/sober/setting/Setting) i21.next());
        if (f22.getGroup().equals(o20) != 0) goto L1779;
        o20 = f22.getGroup();
        this.text(class_332, this.fit(o20.toUpperCase(java/util/Locale.ROOT), i15 - 8), i14 + 3, java/lang/Math.round(f16 + 3.0), dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.MUTED, 192));
        f16 = f16 + 13.0;
          L1779:
        f23 = this.settingHeight(f22);
        if (Float.compare(f16 + this.settingHeight(f22), (float) i12) < 0) goto L1828;
        if (Float.compare(f16, (float) i13) > 0) goto L1828;
        this.drawSetting(class_332, f22, i14, f16, i15, int2, int3, i12, i13);
          L1828:
        f16 = f16 + f23;
        goto L1685;
          L1838:
        class_332.method_44380();
          L1842:
        return;
    }
    
    private void drawSetting(class_332 class_332, Setting setting, int int, float float, int int2, int int3, int int4, int int5, int int6) {
            // stack=10 locals=27 len=866
        if ((setting instanceof dev/sober/setting/ColorSetting) == 0) goto L27;
        o11 = ((dev/sober/setting/ColorSetting) setting);
        f10 = this.value('picker', o11);
        goto L30;
          L27:
        f10 = 0.0f;
          L30:
        o11 = f10;
        if ((setting instanceof dev/sober/setting/IntSetting) == 0) goto L46;
        goto L48;
          L46:
          L48:
        i12 = 18;
        i13 = i12 + java/lang/Math.round(150.0 * o11);
        i14 = java/lang/Math.round(float);
        if (int3 < int) goto L124;
        if (int3 >= int + int2) goto L124;
        if (Float.compare((float) int4, java/lang/Math.max(float, (float) int5)) < 0) goto L124;
        if (Float.compare((float) int4, java/lang/Math.min(float + (float) i12, (float) int6)) >= 0) goto L124;
        goto L125;
          L124:
          L125:
        i15 = 0;
        f16 = this.anim('setting', setting, i15);
        this.rect(class_332, (float) int, (float) i14, (float) int2, (float) i13, 4, dev/sober/gui/DropdownScreen.lerp(dev/sober/gui/DropdownScreen.CARD, dev/sober/gui/DropdownScreen.CARD_HOVER, f16));
        f17 = this.press(setting);
        if (Float.compare(f17, 0.0f) <= 0) goto L217;
        this.rect(class_332, (float) int, (float) i14, (float) int2, (float) i12, 4, dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.ACCENT, java/lang/Math.round(255.0 * f17 * 0.20000000298023224)));
          L217:
        if (i15 == 0) goto L231;
        this.hover(setting, setting.description);
          L231:
        if ((setting instanceof dev/sober/setting/BoolSetting) == 0) goto L497;
        o18 = ((dev/sober/setting/BoolSetting) setting);
        this.text(class_332, this.fit(setting.name, int2 - 40), int + 7, i14 + 5, dev/sober/gui/DropdownScreen.TEXT);
        f20 = this.anim('bool', setting, ((java/lang/Boolean) o18.get()).booleanValue());
        i21 = int + int2 - 26;
        f22 = 1.0f - 0.05999999865889549 * f16;
        o23 = class_332.method_51448();
        o23.pushMatrix();
        o23.translate((float) i21 + 10, (float) i14 + 9);
        o23.scale(f22, f22);
        o23.translate((float) (-i21 + 10), (float) (-i14 + 9));
        this.rect(class_332, (float) i21, (float) i14 + 4, 20.0, 10.0, 5, dev/sober/gui/DropdownScreen.BORDER);
        if (Float.compare(f20, 0.0f) <= 0) goto L457;
        class_332.method_44379(i21, i14 + 4, i21 + java/lang/Math.round(20.0 * f20), i14 + 14);
        this.rect(class_332, (float) i21, (float) i14 + 4, 20.0, 10.0, 5, dev/sober/gui/DropdownScreen.ACCENT);
        class_332.method_44380();
          L457:
        this.rect(class_332, (float) i21 + 2 + 10.0 * f20, (float) i14 + 6, 6.0, 6.0, 3, 1);
        o23.popMatrix();
        goto L1584;
          L497:
        if ((setting instanceof dev/sober/setting/IntSetting) == 0) goto L859;
        o19 = ((dev/sober/setting/IntSetting) setting);
        f20 = o19.display();
        i21 = this.textWidth(f20) + 10;
        this.text(class_332, this.fit(setting.name, int2 - 18 - i21), int + 7, i14 + 5, dev/sober/gui/DropdownScreen.TEXT);
        this.rect(class_332, (float) int + int2 - 3 - i21, (float) i14 + 3, (float) i21, 12.0, 3, dev/sober/gui/DropdownScreen.VALUE);
        this.text(class_332, f20, int + int2 - 3 - i21 + 5, i14 + 5, dev/sober/gui/DropdownScreen.TEXT);
        f22 = int + 7;
        o23 = int2 - 14;
        this.rect(class_332, (float) f22, (float) i14 + 19, (float) o23, 2.0f, 1, dev/sober/gui/DropdownScreen.BORDER);
        f24 = (float) ((java/lang/Integer) o19.get()).intValue() - o19.min / (float) java/lang/Math.max(1, o19.max - o19.min);
        new dev/sober/gui/DropdownScreen$Key('slider', setting);
        f25 = this.approach(((java/lang/Float) this.animations.getOrDefault(new dev/sober/gui/DropdownScreen$Key('slider', setting), java/lang/Float.valueOf(f24))).floatValue(), f24, 20.0);
        new dev/sober/gui/DropdownScreen$Key('slider', setting);
        this.animations.put(new dev/sober/gui/DropdownScreen$Key('slider', setting), java/lang/Float.valueOf(f25));
        if (Float.compare(f25, 0.0f) <= 0) goto L791;
        this.rect(class_332, (float) f22, (float) i14 + 19, java/lang/Math.max(2.0f, (float) o23 * f25), 2.0f, 1, dev/sober/gui/DropdownScreen.ACCENT);
          L791:
        i26 = f22 + java/lang/Math.round((float) o23 - 8 * f25);
        this.rect(class_332, (float) i26 - 1, (float) i14 + 15, 10.0, 10.0, 5, 855638016);
        this.rect(class_332, (float) i26, (float) i14 + 16, 8.0, 8.0, 4, 1);
        goto L1584;
          L859:
        if ((setting instanceof dev/sober/setting/ColorSetting) == 0) goto L1214;
        f20 = ((dev/sober/setting/ColorSetting) setting);
        if (this.editing != setting) goto L884;
        goto L885;
          L884:
          L885:
        i21 = 0;
        if (this.invalidSetting != setting) goto L910;
        // lcmp java/lang/System.currentTimeMillis() <=> this.invalidUntil
        if (cmp >= 0) goto L910;
        goto L911;
          L910:
          L911:
        f22 = 0;
        if (i21 == 0) goto L930;
        goto L935;
          L930:
          L935:
        o23 = f20.display();
        f24 = java/lang/Math.max(this.textWidth('#DDDDDD|'), this.textWidth(o23)) + 10;
        f25 = int + int2 - 21 - f24;
        this.text(class_332, this.fit(setting.name, int2 - 30 - f24), int + 7, i14 + 5, dev/sober/gui/DropdownScreen.TEXT);
        if (f22 == 0) goto L1030;
        goto L1033;
          L1030:
          L1033:
        class_332.rect((float) f25, (float) i14 + 3, (float) f24, 12.0, 3, -11525341, dev/sober/gui/DropdownScreen.VALUE);
        if (i21 == 0) goto L1059;
        goto L1062;
          L1059:
          L1062:
        class_332.text(o23, f25 + 5, i14 + 5, dev/sober/gui/DropdownScreen.TEXT, dev/sober/gui/DropdownScreen.MUTED);
        this.rect(class_332, (float) int + int2 - 17, (float) i14 + 2, 14.0, 14.0, 5, 1090519039);
        this.rect(class_332, (float) int + int2 - 16, (float) i14 + 3, 12.0, 12.0, 4, ((dev/sober/render/Color) f20.get()).packed() | -16777216);
        if (Float.compare(o11, 0.009999999776482582) <= 0) goto L1160;
        this.drawPicker(class_332, f20, int, i14, int2, o11, int5, int6);
          L1160:
        this.clippedHit(dev/sober/gui/DropdownScreen$Kind.SETTING, (float) int, float, (float) int2, (float) i12, setting, 0, (float) int5, (float) int6);
        this.clippedHit(dev/sober/gui/DropdownScreen$Kind.HEX, (float) f25, float + 2.0f, (float) f24, 14.0, setting, 0, (float) int5, (float) int6);
        return;
          L1214:
        if (this.editing != setting) goto L1226;
        goto L1227;
          L1226:
          L1227:
        f20 = 0;
        if (f20 == 0) goto L1249;
        // lcmp java/lang/System.currentTimeMillis() <=> this.invalidUntil
        if (cmp >= 0) goto L1249;
        goto L1250;
          L1249:
          L1250:
        i21 = 0;
        if ((setting instanceof dev/sober/setting/BlockListSetting) == 0) goto L1303;
        o23 = ((dev/sober/setting/BlockListSetting) setting);
        f24 = ((java/util/Set) o23.get()).size();
        if (f24 != 0) goto L1291;
        goto L1298;
          L1291:
          L1298:
        f22 = [lambda: makeConcatWithConstants(f24)];
        goto L1382;
          L1303:
        if (f20 == 0) goto L1333;
        f22 = [lambda: makeConcatWithConstants(this.tail(this.editBuffer, int2 / 2 - 16))];
        goto L1382;
          L1333:
        if (this.keyBinding != setting) goto L1349;
        f22 = 'Press a key';
        goto L1382;
          L1349:
        if ((setting instanceof dev/sober/setting/EnumSetting) == 0) goto L1372;
        f25 = ((dev/sober/setting/EnumSetting) setting);
        f24 = f25.display();
        goto L1378;
          L1372:
        f24 = setting.display();
          L1378:
        f22 = f24;
          L1382:
        o23 = (setting instanceof dev/sober/setting/EnumSetting);
        if (o23 == 0) goto L1398;
        goto L1399;
          L1398:
          L1399:
        f24 = 0;
        if (f20 == 0) goto L1413;
        goto L1440;
          L1413:
          L1440:
        f25 = java/lang/Math.max(30, java/lang/Math.min(int2 / 2 + f24, this.textWidth(f22) + 12 + f24));
        i26 = int + int2 - 3 - f25;
        this.text(class_332, this.fit(setting.name, int2 - f25 - 14), int + 7, i14 + 5, dev/sober/gui/DropdownScreen.TEXT);
        if (i21 == 0) goto L1513;
        goto L1516;
          L1513:
          L1516:
        class_332.rect((float) i26, (float) i14 + 3, (float) f25, 12.0, 3, -11525341, dev/sober/gui/DropdownScreen.VALUE);
        this.text(class_332, this.fit(f22, f25 - 10 - f24), i26 + 6, i14 + 5, dev/sober/gui/DropdownScreen.TEXT);
        if (o23 == 0) goto L1584;
        this.chevron(class_332, (float) i26 + f25 - 7, (float) i14 + 9, 4.0, 3.1415927410125732, dev/sober/gui/DropdownScreen.MUTED);
          L1584:
        this.clippedHit(dev/sober/gui/DropdownScreen$Kind.SETTING, (float) int, float, (float) int2, (float) i12, setting, 0, (float) int5, (float) int6);
        return;
    }
    
    private void drawPicker(class_332 class_332, ColorSetting colorSetting, int int, int int2, int int3, float float, int int4, int int5) {
            // stack=10 locals=26 len=315
        o9 = colorSetting.hsv();
        i10 = 96;
        i11 = int + int3 - i10 / 2;
        i12 = int2 + 22;
        dev/sober/gui/ColorWheel.draw(class_332, i11, i12, i10, o9[2], this.alpha);
        d13 = (double) o9[0] * 3.141592653589793 * 2.0;
        d15 = (double) o9[1] * (double) i10 / 2.0 - 1.0;
        i17 = i11 + i10 / 2 + (int) java/lang/Math.round(java/lang/Math.cos(d13) * d15);
        i18 = i12 + i10 / 2 + (int) java/lang/Math.round(java/lang/Math.sin(d13) * d15);
        dev/sober/gui/Smooth.circle(class_332, i17, i18, 4, this.col(1));
        dev/sober/gui/Smooth.circle(class_332, i17, i18, 3, this.col(-16777216 | dev/sober/render/Color.fromHsv(o9[0], o9[1], 1.0f, 255).packed()));
        if (Float.compare(float, 0.949999988079071) <= 0) goto L207;
        this.clippedHit(dev/sober/gui/DropdownScreen$Kind.WHEEL, (float) i11, (float) i12, (float) i10, (float) i10, colorSetting, 0, (float) int4, (float) int5);
          L207:
        i19 = int + 8;
        i20 = int3 - 16;
        i21 = 0;
          L223:
        if (i21 >= 2) goto L567;
        i22 = i12 + i10 + 18 + i21 * 24;
        if (i21 != 0) goto L256;
        goto L270;
          L256:
          L270:
        i23 = ((dev/sober/render/Color) colorSetting.get()).packed() & 16777215;
        if (i21 != 0) goto L301;
        goto L311;
          L301:
          L311:
        i24 = dev/sober/render/Color.fromHsv(o9[0], o9[1], 1.0f, 255).packed() | ((dev/sober/render/Color) colorSetting.get()).packed();
        if (i21 != 0) goto L328;
        goto L331;
          L328:
          L331:
        class_332.text(this, 'Brightness'.fit('Alpha', i20), i19, i22 - 10, dev/sober/gui/DropdownScreen.MUTED);
        dev/sober/gui/Smooth.horizontalGradient(class_332, i19 + 3, i22, i19 + i20 - 3, i22 + 5, this.col(i23), this.col(i24));
        dev/sober/gui/Smooth.rect(class_332, i19, i22, 5, 5, 2, this.col(i23));
        dev/sober/gui/Smooth.rect(class_332, i19 + i20 - 5, i22, 5, 5, 2, this.col(i24));
        if (i21 != 0) goto L433;
        goto L448;
          L433:
          L448:
        f25 = (float) ((dev/sober/render/Color) colorSetting.get()).a() / 255.0;
        dev/sober/gui/Smooth.circle(class_332, i19 + java/lang/Math.round((float) i20 * f25), i22 + 2, 5, this.col(1426063360));
        dev/sober/gui/Smooth.circle(class_332, i19 + java/lang/Math.round((float) i20 * f25), i22 + 2, 4, this.col(dev/sober/gui/DropdownScreen.TEXT));
        if (Float.compare(float, 0.949999988079071) <= 0) goto L561;
        if (i21 != 0) goto L527;
        goto L530;
          L527:
          L530:
        dev/sober/gui/DropdownScreen$Kind.BRIGHTNESS.clippedHit(dev/sober/gui/DropdownScreen$Kind.ALPHA, (float) i19 - 4, (float) i22 - 4, (float) i20 + 8, 13.0, colorSetting, i21, (float) int4, (float) int5);
          L561:
        i21 += 1;
        goto L223;
          L567:
        return;
    }
    
    private void pill(class_332 class_332, String s, int int, int int2, int int3, boolean boolean, int int4, int int5) {
            // stack=12 locals=15 len=182
        i9 = dev/sober/gui/DropdownScreen.inside((double) int4, (double) int5, (float) int, (float) int2, (float) int3, 22.0);
        f10 = this.anim('pill', s, i9);
        if (boolean == 0) goto L72;
        goto L73;
          L72:
          L73:
        class_332.zeroPanel((float) int, (float) int2, (float) int3, 22.0, 4, this.panel(dev/sober/gui/DropdownScreen.PANEL), 452984831, dev/sober/gui/DropdownScreen.lerp(1090519039, f10, java/lang/Math.max(1.0f, 0.0f)));
        if (Float.compare(f10, 0.009999999776482582) <= 0) goto L123;
        this.rect(class_332, (float) int, (float) int2, (float) int3, 22.0, 4, dev/sober/gui/DropdownScreen.withAlpha(16777215, java/lang/Math.round(14.0 * f10)));
          L123:
        if (boolean == 0) goto L147;
        dev/sober/gui/Smooth.outline(class_332, int, int2, int3, 22, 4, this.col(-1929379841));
          L147:
        f11 = this.press([lambda: makeConcatWithConstants(s)]);
        if (Float.compare(this.press([lambda: makeConcatWithConstants(s)]), 0.0f) <= 0) goto L201;
        this.rect(class_332, (float) int, (float) int2, (float) int3, 22.0, 4, dev/sober/gui/DropdownScreen.withAlpha(16777215, java/lang/Math.round(255.0 * f11 * 0.14000000059604645)));
          L201:
        o13 = s;
        i14 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o13.equals('CONFIGS') == 0) goto L296;
        i14 = 0;
        goto L296;
        if (o13.equals('HUD') == 0) goto L296;
        i14 = 1;
        goto L296;
        if (o13.equals('LAYOUT') == 0) goto L296;
        i14 = 2;
          L296:
        switch (i14) {
          // (switch bodies unparsed)
        }
          L324:
        goto L345;
          L330:
        goto L345;
          L336:
        goto L345;
          L342:
          L345:
        o12 = dev/sober/gui/Icons$Icon.GEAR;
        if (boolean == 0) goto L362;
        goto L363;
          L362:
          L363:
        o13 = dev/sober/gui/DropdownScreen.lerp(1, f10, java/lang/Math.max(1.0f, 0.0f));
        dev/sober/gui/Icons.draw(class_332, o12, int + 10, int2 + 6, 10, this.col(o13));
        this.spaced(class_332, s, (float) int + 27, (float) int2 + 11.0 + 3.0, 8.0, o13);
        return;
    }
    
    private void drawTopBar(class_332 class_332, int int, int int2) {
            // stack=14 locals=25 len=460
        f4 = this.topY();
        f5 = this.barLeft();
        f6 = this.barWidth();
        f7 = 18.0;
        f8 = f7 / dev/sober/gui/DropdownScreen.LOGO.aspect();
        dev/sober/gui/DropdownScreen.LOGO.draw(class_332, f5 - 2.0f, f4 + 34.0 - f7 / 2.0f, f8, this.col(1));
        f9 = 25.0;
        f10 = f9 / dev/sober/gui/DropdownScreen.WORDMARK.aspect();
        dev/sober/gui/DropdownScreen.WORDMARK.draw(class_332, f5 + f8 + 3.0, f4 + 34.0 - f9 / 2.0f, f10, this.col(1));
        if (this.field_22787.method_1548() != null) goto L129;
        goto L139;
          L129:
          L139:
        o11 = this.field_22787.method_1548().method_1676();
        f12 = java/lang/Math.max(200.0, 52.0 + dev/sober/gui/CrispText.width(o11, dev/sober/gui/DropdownScreen.menuFont(1), dev/sober/gui/DropdownScreen.menuEm(9.399999618530273), 0.0f) + 20.0);
        f13 = f5 + f6 - f12;
        this.zeroPanel(class_332, f13, f4, f12, 34.0, 5, this.panel(dev/sober/gui/DropdownScreen.PANEL), 452984831);
        if (this.skin != null) goto L237;
        this.skin = this.field_22787.method_1582().method_73544(this.field_22787.method_53462(), 0);
          L237:
        o14 = ((net/minecraft/class_8685) this.skin.get());
        o15 = ((dev/sober/module/Module) dev/sober/SoberClient.MODULES.get(class dev/sober/module/Module));
        if (o14 == null) goto L291;
        if (o15 == null) goto L291;
        if (0 == 0) goto L291;
        o14 = null;
          L291:
        if (o14 == null) goto L333;
        if (Float.compare(this.alpha, 0.6000000238418579) <= 0) goto L333;
        dev/sober/gui/Avatars.draw(class_332, o14, java/lang/Math.round(f13 + 8.0), java/lang/Math.round(f4 + 6.0), 22);
          L333:
        goto L338;
        o14 = 'Player';
          L338:
        dev/sober/gui/CrispText.draw(class_332, o11, dev/sober/gui/DropdownScreen.menuFont(1), f13 + 38.0, f4 + 15.0, dev/sober/gui/DropdownScreen.menuEm(9.399999618530273), 0.0f, this.col(1));
        if (this.field_22787.field_1687 == null) goto L390;
        goto L393;
          L390:
          L393:
        class_332.spaced('IN GAME', 'IN MENU', f13 + 38.0, f4 + 26.0, 7.0, -1593835521);
        o14 = java/lang/Math.max(f5 + 166.0 + 12.0 + 120.0, f5 + f8 + f10 + 16.0);
        o15 = f13 - 28.0 - o14;
        i16 = dev/sober/gui/DropdownScreen.inside((double) int, (double) int2, o14, f4, o15, 34.0);
        f17 = this.anim('searchfocus', 'search', this.searching);
        f18 = this.anim('searchhover', 'search', i16);
        this.zeroPanel(class_332, o14, f4, o15, 34.0, 5, this.panel(dev/sober/gui/DropdownScreen.PANEL), dev/sober/gui/DropdownScreen.lerp(dev/sober/gui/DropdownScreen.lerp(452984831, 822083583, f18), -1929379841, f17));
        i19 = this.col(dev/sober/gui/DropdownScreen.lerp(-1426063361, 1, f17));
        i20 = java/lang/Math.round(o14 + 14.0);
        i21 = java/lang/Math.round(f4 + 17.0);
        class_332.method_25294(i20, i21 - 4, i20 + 8, i21 - 3, i19);
        class_332.method_25294(i20, i21, i20 + 5, i21 + 1, i19);
        class_332.method_25294(i20, i21 + 4, i20 + 5, i21 + 5, i19);
        dev/sober/gui/Smooth.ring(class_332, i20 + 9, i21 + 1, 3, i19);
        class_332.method_25294(i20 + 11, i21 + 4, i20 + 13, i21 + 5, i19);
        i22 = 0;
        if (this.search.isEmpty() != 0) goto L748;
        o23 = dev/sober/gui/DropdownScreen.ORDER.iterator();
          L704:
        if (o23.hasNext() == 0) goto L748;
        o24 = ((dev/sober/gui/DropdownScreen$Panel) o23.next());
        i22 = i22 + this.modules(o24.category).size();
        goto L704;
          L748:
        if (this.search.isEmpty() == 0) goto L764;
        goto L786;
          L764:
        if (i22 != 1) goto L778;
        goto L781;
          L778:
          L781:
          L786:
        o23 = [lambda: makeConcatWithConstants(' RESULT', ' RESULTS')];
        if (o23.isEmpty() == 0) goto L800;
        goto L822;
          L800:
          L822:
        o24 = dev/sober/gui/CrispText.width(o23, dev/sober/gui/DropdownScreen.menuFont(1), dev/sober/gui/DropdownScreen.menuEm(7.400000095367432), 0.5) + 14.0;
        if (o23.isEmpty() != 0) goto L871;
        this.spaced(class_332, o23, o14 + o15 - 12.0 - o24 + 14.0, f4 + 17.0 + 2.799999952316284, 7.400000095367432, -1258291201);
          L871:
        this.searchText.sync(this.search, [lambda: width()]);
        this.searchText.draw(class_332, o14 + 36.0, f4 + 17.0 - 3.5999999046325684, o15 - 52.0 - o24, 8.0, this.searching, 'SEARCH MODULES', 1, -1090519041, 1, this.alpha, [lambda: width()], [lambda: text(this)]);
        this.hit(dev/sober/gui/DropdownScreen$Kind.SEARCH, o14, f4, o15, 34.0, null, 0);
        return;
    }
    
    private void drawBottomBar(class_332 class_332, int int, int int2) {
            // stack=9 locals=14 len=129
        i4 = java/lang/Math.round(this.bottomY());
        i5 = java/lang/Math.round(693.0 - (float) this.bottomWidth() / 2.0f);
        o6 = this.bottomLabels();
        i7 = 0;
          L34:
        if (i7 >= o6.length) goto L298;
        o8 = o6[i7];
        i9 = this.pillWidth(o8);
        if (i7 != 0) goto L73;
        if (this.configOpen == 0) goto L73;
        goto L74;
          L73:
          L74:
        i10 = 0;
        this.pill(class_332, o8, i5, i4, i9, i10, int, int2);
        i11 = dev/sober/gui/DropdownScreen.inside((double) int, (double) int2, (float) i5, (float) i4, (float) i9, 22.0);
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        this.hit(dev/sober/gui/DropdownScreen$Kind.LAYOUT, (float) i5, (float) i4, (float) i9, 22.0, null, 0);
        if (i11 == 0) goto L282;
        this.hover('layout', 'Opens the chat so you can drag, resize and reset your HUD cards.');
        goto L282;
          L175:
        if (i7 != 3) goto L185;
        goto L187;
          L185:
          L187:
        i12 = (byte) i7;
        this.hit(dev/sober/gui/DropdownScreen$Kind.BOTTOM, (float) i5, (float) i4, (float) i9, 22.0, dev/sober/gui/DropdownScreen.BOTTOM[i12], i12);
        if (i11 == 0) goto L282;
        o13 = [lambda: makeConcatWithConstants(i12)];
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        goto L279;
        goto L279;
          L276:
          L279:
        'Opens your configs: save, activate, rename, delete, export and import.'.hover('Opens the HUD settings in the Client panel.', 'Opens the menu settings: style, colors, fonts and sounds.');
          L282:
        i5 = i5 + i9 + 6;
        i7 += 1;
        goto L34;
          L298:
        return;
    }
    
    private void reveal(Module module) {
            // stack=3 locals=6 len=58
        if (module == null) goto L125;
        o2 = ((dev/sober/gui/DropdownScreen$Panel) dev/sober/gui/DropdownScreen.PANELS.get(module.category));
        if (o2 == null) goto L125;
        this.search = '';
        this.searching = 0;
        o2.collapsed = 0;
        this.front(o2);
        dev/sober/gui/DropdownScreen.EXPANDED.add(module);
        f3 = 0.0f;
        o4 = this.modules(o2.category).iterator();
          L71:
        if (o4.hasNext() == 0) goto L114;
        o5 = ((dev/sober/module/Module) o4.next());
        if (o5 != module) goto L102;
        goto L114;
          L102:
        f3 = f3 + this.moduleHeight(o5);
        goto L71;
          L114:
        o2.scrollTarget = f3;
        dev/sober/gui/UiSounds.click();
        dev/sober/gui/DropdownScreen.save();
          L125:
        return;
    }
    
    private void drawConfigPopup(class_332 class_332, int int, int int2) {
            // stack=12 locals=24 len=626
        if (this.configOpen == 0) goto L17;
        goto L18;
          L17:
          L18:
        this.popupOpen = this.popupOpen.approach(1.0f, 0.0f, 14.0);
        if (Float.compare(this.popupOpen, 0.009999999776482582) < 0) goto L1171;
        i4 = java/lang/Math.round(475.0);
        i5 = 436;
        i6 = java/lang/Math.round(this.bottomY() - 8.0 - 254.0 + 1.0f - this.popupOpen * 12.0);
        this.popupX = i4;
        this.popupY = i6;
        f7 = this.alpha;
        this.alpha = f7 * this.popupOpen;
        if (Float.compare(this.popupOpen, 0.5) <= 0) goto L123;
        goto L124;
          L123:
          L124:
        i8 = 0;
        if (i8 == 0) goto L152;
        this.hit(dev/sober/gui/DropdownScreen$Kind.PANEL, (float) i4, (float) i6, (float) i5, 254.0, null, 0);
          L152:
        this.glass(class_332, i4, i6, i5, 254, 10, this.panel(dev/sober/gui/DropdownScreen.PANEL));
        this.rect(class_332, (float) i4 + 9, (float) i6 + 9, 22.0, 22.0, 7, dev/sober/gui/DropdownScreen.CARD);
        this.icon(class_332, dev/sober/module/Category.CONFIG, i4 + 13, i6 + 13, 14);
        this.text(class_332, 'CONFIGS', i4 + 38, i6 + 16, dev/sober/gui/DropdownScreen.TEXT);
        this.configButton(class_332, '+ ADD CONFIG', 1, i4 + i5 - 196, i6 + 8, 106, 24, 6, int, int2, i8);
        this.configButton(class_332, 'IMPORT', 1, i4 + i5 - 84, i6 + 8, 76, 24, 5, int, int2, i8);
        o9 = dev/sober/gui/DropdownScreen.configs();
        i10 = dev/sober/ConfigSlots.active();
        i11 = i4 + 9;
        i12 = i5 - 18;
        i13 = i6 + 42;
        i14 = 0;
        i15 = 0;
          L345:
        if (i15 >= 5) goto L982;
        if (dev/sober/ConfigSlots.empty(i15) != 0) goto L976;
        i14 += 1;
        if (i10 != i15) goto L373;
        goto L374;
          L373:
          L374:
        i16 = 0;
        i17 = i11 + i12 - 8 - 200 - 12;
        i18 = i17 - 12 - i11 + 13;
        if (i8 == 0) goto L437;
        if (dev/sober/gui/DropdownScreen.inside((double) int, (double) int2, (float) i11, (float) i13, (float) i12, 34.0) == 0) goto L437;
        goto L438;
          L437:
          L438:
        i19 = 0;
        f20 = this.anim('cslot', java/lang/Integer.valueOf(i15), i19);
        this.rect(class_332, (float) i11, (float) i13, (float) i12, 34.0, 4, dev/sober/gui/DropdownScreen.lerp(dev/sober/gui/DropdownScreen.CARD, dev/sober/gui/DropdownScreen.CARD_HOVER, f20));
        if (i16 == 0) goto L542;
        this.rect(class_332, (float) i11, (float) i13, (float) i12, 34.0, 4, dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.ACCENT, 34));
        this.rect(class_332, (float) i11 + 4, (float) i13 + 9, 3.0, 16.0, 1, dev/sober/gui/DropdownScreen.ACCENT);
          L542:
        if (this.renaming == 0) goto L632;
        if (0 != i15) goto L632;
        i21 = java/lang/Math.max(60, i18);
        this.rect(class_332, (float) i11 + 9, (float) i13 + 4, (float) i21, 14.0, 5, dev/sober/gui/DropdownScreen.VALUE);
        this.text(class_332, [lambda: makeConcatWithConstants(this.tail(this.renameBuffer, i21 - 14))], i11 + 13, i13 + 7, dev/sober/gui/DropdownScreen.TEXT);
        goto L759;
          L632:
        i21 = this.textWidth('ACTIVE') + 12;
        if (i16 == 0) goto L665;
        goto L666;
          L665:
          L666:
        o22 = dev/sober/ConfigSlots.name(i15).fit(i18, i21 + 6 - 0);
        this.text(class_332, o22, i11 + 13, i13 + 7, dev/sober/gui/DropdownScreen.TEXT);
        if (i16 == 0) goto L759;
        i23 = i11 + 13 + this.textWidth(o22) + 6;
        this.rect(class_332, (float) i23, (float) i13 + 5, (float) i21, 12.0, 6, dev/sober/gui/DropdownScreen.ACCENT);
        this.text(class_332, 'ACTIVE', i23 + 6, i13 + 7, -16182498);
          L759:
        this.text(class_332, this.fit([lambda: makeConcatWithConstants(dev/sober/ConfigSlots.enabledCount(i15), null)], i18), i11 + 13, i13 + 21, dev/sober/gui/DropdownScreen.MUTED);
        if (i8 == 0) goto L832;
        this.hit(dev/sober/gui/DropdownScreen$Kind.CONFIG_SLOT, (float) i11, (float) i13, (float) i17 - i11 - 4, 34.0, null, i15);
          L832:
        if (i19 == 0) goto L859;
        if (int >= i17 - 4) goto L859;
        this.hover([lambda: makeConcatWithConstants(i15)], 'Double click the name to rename this config.');
          L859:
        this.configButton(class_332, 'LOAD', i15, i17, i13 + 6, 50, 22, 1, int, int2, i8);
        this.configButton(class_332, 'SAVE', i15, i17 + 54, i13 + 6, 50, 22, 0, int, int2, i8);
        this.configButton(class_332, 'SHARE', i15, i17 + 108, i13 + 6, 50, 22, 2, int, int2, i8);
        this.configButton(class_332, 'DELETE', i15, i17 + 162, i13 + 6, 50, 22, 4, int, int2, i8);
        i13 += 38;
          L976:
        i15 += 1;
        goto L345;
          L982:
        if (i14 != 0) goto L1064;
        i15 = 'NO CONFIGS YET';
        this.text(class_332, i15, i4 + i5 - this.textWidth(i15) / 2, i6 + 110, dev/sober/gui/DropdownScreen.TEXT);
        i16 = this.fit('Save your setup with + Add Config, or copy a code like SC-123456 and press Import.', i5 - 24);
        this.text(class_332, i16, i4 + i5 - this.textWidth(i16) / 2, i6 + 126, dev/sober/gui/DropdownScreen.MUTED);
          L1064:
        i15 = 196;
        this.drawSetting(class_332, null, i4 + i5 - 9 - i15, (float) i6 + 254 - 22, i15, int, int2, i6, i6 + 254);
        if (0 == 0) goto L1124;
        goto L1127;
          L1124:
          L1127:
        i16 = 'Double click a name to rename it.';
        this.text(class_332, this.fit(i16, i5 - 32 - i15), i4 + 12, i6 + 254 - 16, dev/sober/gui/DropdownScreen.MUTED);
        this.alpha = f7;
          L1171:
        return;
    }
    
    private void configButton(class_332 class_332, String s, int int, int int2, int int3, int int4, int int5, int int6, int int7, int int8, boolean boolean) {
            // stack=10 locals=22 len=272
        o12 = [lambda: makeConcatWithConstants(int6, int)];
        if (boolean == 0) goto L43;
        if (dev/sober/gui/DropdownScreen.inside((double) int7, (double) int8, (float) int2, (float) int3, (float) int4, (float) int5) == 0) goto L43;
        goto L44;
          L43:
          L44:
        i13 = 0;
        f14 = this.anim('caction', o12, i13);
        if (int6 != 4) goto L86;
        dev/sober/gui/DropdownScreen.configs();
        if (0 == 0) goto L86;
        dev/sober/gui/DropdownScreen.configs();
        if (0 != int) goto L86;
        goto L87;
          L86:
          L87:
        i15 = 0;
        if (int6 == 6) goto L109;
        if (int6 != 1) goto L113;
        if (dev/sober/ConfigSlots.active() == int) goto L113;
          L109:
        goto L114;
          L113:
          L114:
        i16 = 0;
        if (i15 == 0) goto L127;
        goto L149;
          L127:
        if (i16 == 0) goto L138;
        goto L149;
          L138:
          L149:
        i17 = dev/sober/gui/DropdownScreen.lerp(dev/sober/gui/DropdownScreen.CARD, dev/sober/gui/DropdownScreen.CARD_HOVER, f14);
        f18 = 1.0f - 0.05999999865889549 * f14;
        o19 = class_332.method_51448();
        o19.pushMatrix();
        o19.translate((float) int2 + (float) int4 / 2.0f, (float) int3 + (float) int5 / 2.0f);
        o19.scale(f18, f18);
        o19.translate((-(float) int2 + (float) int4 / 2.0f), (-(float) int3 + (float) int5 / 2.0f));
        this.rect(class_332, (float) int2, (float) int3, (float) int4, (float) int5, 4, i17);
        if (int6 != 4) goto L285;
        if (i15 != 0) goto L285;
        dev/sober/gui/Smooth.outline(class_332, int2, int3, int4, int5, 6, this.col(-1864346005));
          L285:
        if (i15 != 0) goto L295;
        if (i16 == 0) goto L338;
          L295:
        if (Float.compare(f14, 0.009999999776482582) <= 0) goto L338;
        this.rect(class_332, (float) int2, (float) int3, (float) int4, (float) int5, 6, dev/sober/gui/DropdownScreen.withAlpha(16777215, java/lang/Math.round(36.0 * f14)));
          L338:
        f20 = this.press([lambda: makeConcatWithConstants(o12)]);
        if (Float.compare(this.press([lambda: makeConcatWithConstants(o12)]), 0.0f) <= 0) goto L406;
        if (i16 == 0) goto L384;
        goto L387;
          L384:
          L387:
        class_332.rect((float) int2, (float) int3, (float) int4, (float) int5, 6, 16777215, dev/sober/gui/DropdownScreen.withAlpha(dev/sober/gui/DropdownScreen.ACCENT, java/lang/Math.round(255.0 * f20 * 0.2199999988079071)));
          L406:
        if (i15 == 0) goto L417;
        goto L418;
          L417:
          L418:
        o21 = s;
        if (i16 == 0) goto L459;
        goto L462;
          L459:
          L462:
        class_332.text(o21, int2 + int4 - this.textWidth(o21) / 2, int3 + int5 - 8 / 2, -16182498, dev/sober/gui/DropdownScreen.TEXT);
        o19.popMatrix();
        if (boolean == 0) goto L501;
        this.hit(dev/sober/gui/DropdownScreen$Kind.CONFIG_ACTION, (float) int2, (float) int3, (float) int4, (float) int5, java/lang/Integer.valueOf(int), int6);
          L501:
        if (i13 == 0) goto L521;
        this.hover([lambda: makeConcatWithConstants(o12)], null[int6]);
          L521:
        return;
    }
    
    private void startRename(int int) {
            // stack=2 locals=2 len=16
        dev/sober/gui/DropdownScreen.configs();
        this.renaming = 1;
        this.renameBuffer = dev/sober/ConfigSlots.name(int);
        this.searching = 0;
        return;
    }
    
    private void commitRename() {
            // stack=2 locals=1 len=10
        this.renaming = 0;
        dev/sober/gui/DropdownScreen.configs();
        return;
    }
    
    private void configAction(int int, Object object) {
            // stack=2 locals=4 len=23
        if ((object instanceof java/lang/Integer) == 0) goto L29;
        o3 = ((java/lang/Integer) object);
        if (o3.intValue() < 0) goto L29;
        o3.intValue();
        dev/sober/gui/DropdownScreen.configs();
          L29:
        dev/sober/gui/DropdownScreen.configs();
        dev/sober/SoberClient.CONFIG.save();
        return;
    }
    
    private void hover(Object object, String s) {
            // stack=3 locals=3 len=29
        if (object == this.hoveredKey) goto L55;
        if (this.hoveredKey == null) goto L26;
        if (this.hoveredKey.equals(object) != 0) goto L55;
          L26:
        this.hoveredKey = object;
        this.hoverStart = java/lang/System.currentTimeMillis();
        if ((object instanceof dev/sober/module/Module) != 0) goto L52;
        if ((object instanceof dev/sober/module/Category) == 0) goto L55;
          L52:
        dev/sober/gui/UiSounds.hover();
          L55:
        this.tooltip = s;
        return;
    }
    
    private void drawTooltip(class_332 class_332, int int, int int2) {
            // stack=8 locals=19 len=187
        if (this.tooltip != null) goto L15;
        this.hoveredKey = null;
        goto L386;
          L15:
        if (this.tooltip.isEmpty() != 0) goto L386;
        if (this.dragging != null) goto L386;
        if (this.draggingPanel != null) goto L386;
        // lcmp java/lang/System.currentTimeMillis() - this.hoverStart <=> 600
        if (cmp < 0) goto L386;
        f4 = java/lang/Math.min(1.0f, (float) java/lang/System.currentTimeMillis() - this.hoverStart - 600 / 150.0);
        f5 = this.renderScale;
        i6 = java/lang/Math.round((float) int / f5);
        i7 = java/lang/Math.round((float) int2 / f5);
        i8 = java/lang/Math.round((float) this.field_22789 / f5);
        i9 = java/lang/Math.round((float) this.field_22790 / f5);
        o10 = this.wrap(this.tooltip, 190);
        i11 = 0;
        o12 = o10.iterator();
          L154:
        if (o12.hasNext() == 0) goto L192;
        o13 = ((java/lang/String) o12.next());
        i11 = java/lang/Math.max(i11, this.textWidth(o13));
        goto L154;
          L192:
        o12 = o10.size() * 11 + 9;
        o13 = java/lang/Math.max(4, java/lang/Math.min(i6 + 12, i8 - i11 - 18));
        i14 = java/lang/Math.max(4, java/lang/Math.min(i7 + 14, i9 - o12 - 6));
        f15 = this.alpha;
        this.alpha = f15 * f4;
        class_332.method_51448().pushMatrix();
        class_332.method_51448().scale(f5, f5);
        this.rect(class_332, (float) o13, (float) i14, (float) i11 + 14, (float) o12, 6, -266263510);
        i16 = i14 + 7;
        o17 = o10.iterator();
          L327:
        if (o17.hasNext() == 0) goto L372;
        o18 = ((java/lang/String) o17.next());
        this.text(class_332, o18, o13 + 7, i16, -2301722);
        i16 += 11;
        goto L327;
          L372:
        class_332.method_51448().popMatrix();
        this.alpha = f15;
          L386:
        return;
    }
    
    private List wrap(String s, int int) {
            // stack=3 locals=10 len=70
        new java/util/ArrayList();
        o3 = new java/util/ArrayList();
        new java/lang/StringBuilder();
        o4 = new java/lang/StringBuilder();
        o5 = s.split(' ');
        i6 = o5.length;
        i7 = 0;
          L34:
        if (i7 >= i6) goto L134;
        o8 = o5[i7];
        if (o4.isEmpty() == 0) goto L61;
        goto L73;
          L61:
          L73:
        o9 = [lambda: makeConcatWithConstants(java/lang/String.valueOf(o4), o8)];
        if (this.textWidth(o9) <= int) goto L117;
        if (o4.isEmpty() != 0) goto L117;
        o3.add(o4.toString());
        new java/lang/StringBuilder(o8);
        o4 = new java/lang/StringBuilder(o8);
        goto L128;
          L117:
        new java/lang/StringBuilder(o9);
        o4 = new java/lang/StringBuilder(o9);
          L128:
        i7 += 1;
        goto L34;
          L134:
        if (o4.isEmpty() != 0) goto L152;
        o3.add(o4.toString());
          L152:
        return o3;
    }
    
    private void toggleCollapse(DropdownScreen$Panel dropdownScreenPanel) {
            // stack=2 locals=2 len=11
        if (dropdownScreenPanel.collapsed != 0) goto L12;
        goto L13;
          L12:
          L13:
        1.collapsed = 0;
        dev/sober/gui/UiSounds.click();
        dev/sober/gui/DropdownScreen.save();
        return;
    }
    
    private void toggleExpand(Module module) {
            // stack=2 locals=2 len=18
        if (dev/sober/gui/DropdownScreen.EXPANDED.remove(module) != 0) goto L22;
        dev/sober/gui/DropdownScreen.EXPANDED.add(module);
          L22:
        if (this.editing == null) goto L33;
        this.commitEdit();
          L33:
        this.binding = null;
        dev/sober/gui/UiSounds.click();
        return;
    }
    
     boolean method_25402(class_11909 class_11909, boolean boolean) {
            // stack=6 locals=16 len=442
        if (dusk/gifts/Custom.enter(this, class_11909) == 0) goto L10;
        return 1;
          L10:
        if (this.closing != 0) goto L1104;
        if (Float.compare(this.openProgress, 0.800000011920929) < 0) goto L1104;
        d3 = this.uiX(class_11909.comp_4798());
        d5 = this.uiY(class_11909.comp_4799());
        i7 = class_11909.method_74245();
        o8 = this.hitAt(d3, d5);
        if (this.editing == null) goto L90;
        if (o8 == null) goto L86;
        if (o8.target() == this.editing) goto L90;
          L86:
        this.commitEdit();
          L90:
        if (this.binding == null) goto L118;
        if (o8 == null) goto L113;
        if (o8.kind() == dev/sober/gui/DropdownScreen$Kind.BIND) goto L118;
          L113:
        this.binding = null;
          L118:
        if (this.keyBinding == null) goto L147;
        if (o8 == null) goto L142;
        if (o8.target() == this.keyBinding) goto L147;
          L142:
        this.keyBinding = null;
          L147:
        if (o8 == null) goto L163;
        if (o8.kind() == dev/sober/gui/DropdownScreen$Kind.SEARCH) goto L168;
          L163:
        this.searching = 0;
          L168:
        if (this.renaming == 0) goto L195;
        if (o8 == null) goto L191;
        if (o8.kind() == dev/sober/gui/DropdownScreen$Kind.CONFIG_SLOT) goto L195;
          L191:
        this.commitRename();
          L195:
        if (o8 != null) goto L212;
        this.configOpen = 0;
        return this.method_25402(class_11909, boolean);
          L212:
        switch (o8.kind().ordinal()) {
          // (switch bodies unparsed)
        }
          L308:
        o9 = ((dev/sober/gui/DropdownScreen$Panel) o8.target());
        this.front(o9);
        if (i7 != 0) goto L381;
        this.draggingPanel = o9;
        this.grabX = (float) d3 - (double) o9.x;
        this.grabY = (float) d5 - (double) o9.y;
        this.pressX = d3;
        this.pressY = d5;
        this.panelMoved = 0;
        goto L1102;
          L381:
        if (i7 != 1) goto L1102;
        this.toggleCollapse(o9);
        goto L1102;
          L396:
        o10 = ((dev/sober/module/Module) o8.target());
        this.pressedAt.put(o10, java/lang/Long.valueOf(java/lang/System.nanoTime()));
        if (0 == 0) goto L458;
        if (i7 != 0) goto L458;
        if (this.configOpen != 0) goto L448;
        goto L449;
          L448:
          L449:
        1.configOpen = 0;
        dev/sober/gui/UiSounds.click();
        goto L1102;
          L458:
        if (i7 == 1) goto L472;
        if ((o10 instanceof dev/sober/gui/MenuOptions) == 0) goto L481;
          L472:
        this.toggleExpand(o10);
        goto L1102;
          L481:
        if (i7 != 2) goto L510;
        dev/sober/gui/DropdownScreen.EXPANDED.add(o10);
        this.binding = o10;
        dev/sober/gui/UiSounds.click();
        goto L1102;
          L510:
        if (i7 != 0) goto L1102;
        o10.toggle();
        dev/sober/gui/UiSounds.moduleToggle(o10.isActive());
        dev/sober/SoberClient.CONFIG.save();
        goto L1102;
          L537:
        this.clickSetting(o8, d3, i7);
        goto L1102;
          L549:
        o11 = ((dev/sober/setting/ColorSetting) o8.target());
        if (i7 != 1) goto L584;
        o11.reset();
        this.editing = null;
        dev/sober/SoberClient.CONFIG.save();
        goto L608;
          L584:
        if (this.editing == o11) goto L608;
        this.editing = o11;
        this.editBuffer = o11.display();
          L608:
        dev/sober/gui/UiSounds.click();
        goto L1102;
          L614:
        dev/sober/gui/MenuKit.selectPreset(((dev/sober/module/Module) o8.target()), o8.index());
        dev/sober/gui/UiSounds.click();
        dev/sober/SoberClient.CONFIG.save();
        goto L1102;
          L642:
        if (this.binding != o8.target()) goto L659;
        goto L667;
          L659:
          L667:
        null.binding = ((dev/sober/module/Module) o8.target());
        dev/sober/gui/UiSounds.click();
        goto L1102;
          L676:
        this.dragging = o8;
        this.updateDrag(o8, d3, d5);
        goto L1102;
          L694:
        this.searching = 1;
        goto L1102;
          L702:
        dev/sober/gui/UiSounds.click();
        o12 = ((dev/sober/module/Module) dev/sober/SoberClient.MODULES.get(class dev/sober/module/Module));
        if (o12 == null) goto L751;
        if (0 == 0) goto L751;
        if (((java/lang/Boolean) null.get()).booleanValue() == 0) goto L751;
        goto L752;
          L751:
          L752:
        i13 = 0;
        new net/minecraft/class_408('', 0);
        this.field_22787.method_1507(new net/minecraft/class_408('', 0));
        if (i13 == 0) goto L786;
        goto L789;
          L786:
          L789:
        dev/sober/gui/Notifications.push('Drag your HUD cards to move them, scroll to resize, right click to reset the size.', 'Turn on the HUD and Chat Editing in the HUD settings to move your HUD cards.', dev/sober/gui/Notifications$Type.INFO);
        goto L1102;
          L798:
        this.pressedAt.put([lambda: makeConcatWithConstants(java/lang/String.valueOf(o8.target()))], java/lang/Long.valueOf(java/lang/System.nanoTime()));
        if (o8.index() != 0) goto L857;
        if (this.configOpen != 0) goto L847;
        goto L848;
          L847:
          L848:
        1.configOpen = 0;
        dev/sober/gui/UiSounds.click();
        goto L1102;
          L857:
        this.configOpen = 0;
        if (o8.index() != 1) goto L884;
        goto L887;
          L884:
          L887:
        dev/sober/SoberClient.MODULES.get(class dev/sober/module/Module).reveal(dev/sober/gui/DropdownScreen.options());
        goto L1102;
          L893:
        this.pressedAt.put(o8.target(), java/lang/Long.valueOf(java/lang/System.nanoTime()));
        this.toggleExpand(((dev/sober/module/Module) o8.target()));
        goto L1102;
          L929:
        if (this.configOpen != 0) goto L941;
        goto L942;
          L941:
          L942:
        1.configOpen = 0;
        dev/sober/gui/UiSounds.click();
        goto L1102;
          L951:
        if (boolean == 0) goto L1102;
        if (this.renaming != 0) goto L1102;
        this.startRename(o8.index());
        dev/sober/gui/UiSounds.click();
        goto L1102;
          L977:
        this.pressedAt.put([lambda: makeConcatWithConstants(o8.index(), java/lang/String.valueOf(o8.target()))], java/lang/Long.valueOf(java/lang/System.nanoTime()));
        dev/sober/gui/UiSounds.click();
        this.configAction(o8.index(), o8.target());
        goto L1102;
          L1031:
        this.pressedAt.put([lambda: makeConcatWithConstants(o8.index())], java/lang/Long.valueOf(java/lang/System.nanoTime()));
        dev/sober/gui/UiSounds.click();
        dev/sober/gui/MenuKit.openLink(((java/lang/String) o8.target()));
        goto L1102;
          L1074:
        o15 = o8.target();
        if ((o15 instanceof dev/sober/gui/DropdownScreen$Panel) == 0) goto L1102;
        o14 = ((dev/sober/gui/DropdownScreen$Panel) o15);
        this.front(o14);
          L1102:
        return 1;
          L1104:
        return 1;
    }
    
    private void clickSetting(DropdownScreen$Hit dropdownScreenHit, double double, int int) {
            // stack=6 locals=12 len=162
        o5 = ((dev/sober/setting/Setting) dropdownScreenHit.target());
        this.pressedAt.put(o5, java/lang/Long.valueOf(java/lang/System.nanoTime()));
        if ((o5 instanceof dev/sober/setting/BoolSetting) == 0) goto L64;
        o6 = ((dev/sober/setting/BoolSetting) o5);
        o6.toggle();
        dev/sober/gui/UiSounds.toggle(((java/lang/Boolean) o6.get()).booleanValue());
        goto L372;
          L64:
        if ((o5 instanceof dev/sober/setting/IntSetting) == 0) goto L87;
        this.dragging = dropdownScreenHit;
        this.updateDrag(dropdownScreenHit, double, 0.0);
        goto L372;
          L87:
        if ((o5 instanceof dev/sober/setting/EnumSetting) == 0) goto L124;
        o7 = ((dev/sober/setting/EnumSetting) o5);
        if (int == 1) goto L114;
        goto L115;
          L114:
          L115:
        1.cycle(0);
        dev/sober/gui/UiSounds.click();
        goto L372;
          L124:
        if ((o5 instanceof dev/sober/setting/ColorSetting) == 0) goto L169;
        o8 = ((dev/sober/setting/ColorSetting) o5);
        if (dev/sober/gui/DropdownScreen.OPEN_COLORS.remove(o8) != 0) goto L163;
        dev/sober/gui/DropdownScreen.OPEN_COLORS.add(o8);
          L163:
        dev/sober/gui/UiSounds.click();
        goto L372;
          L169:
        if ((o5 instanceof dev/sober/setting/BlockListSetting) == 0) goto L205;
        o9 = ((dev/sober/setting/BlockListSetting) o5);
        dev/sober/gui/UiSounds.click();
        new dev/sober/gui/BlockPickerScreen(this, o9);
        this.field_22787.method_1507(new dev/sober/gui/BlockPickerScreen(this, o9));
        return;
          L205:
        if ((o5 instanceof dev/sober/setting/ItemSetting) == 0) goto L257;
        o9 = ((dev/sober/setting/ItemSetting) o5);
        if (int != 1) goto L239;
        o9.reset();
        this.editing = null;
        goto L372;
          L239:
        this.editing = o9;
        this.editBuffer = o9.id();
        goto L372;
          L257:
        if ((o5 instanceof dev/sober/setting/KeySetting) == 0) goto L317;
        o10 = ((dev/sober/setting/KeySetting) o5);
        if (int != 1) goto L292;
        o10.bind(1);
        this.keyBinding = null;
        goto L311;
          L292:
        if (this.keyBinding != o10) goto L306;
        goto L308;
          L306:
          L308:
        null.keyBinding = o10;
          L311:
        dev/sober/gui/UiSounds.click();
        goto L372;
          L317:
        if ((o5 instanceof dev/sober/setting/StringSetting) == 0) goto L372;
        o11 = ((dev/sober/setting/StringSetting) o5);
        if (int != 1) goto L354;
        o11.set('');
        this.editing = null;
        goto L372;
          L354:
        this.editing = o11;
        this.editBuffer = ((java/lang/String) o11.get());
          L372:
        dev/sober/SoberClient.CONFIG.save();
        return;
    }
    
    private void updateDrag(DropdownScreen$Hit dropdownScreenHit, double double, double double2) {
            // stack=10 locals=14 len=144
        o8 = dropdownScreenHit.target();
        if ((o8 instanceof dev/sober/setting/IntSetting) == 0) goto L105;
        o6 = ((dev/sober/setting/IntSetting) o8);
        o8 = (double) dropdownScreenHit.x() + 7.0;
        d10 = (double) dropdownScreenHit.w() - 14.0;
        d12 = java/lang/Math.max(0.0, java/lang/Math.min(1.0, double - o8 - 4.0 / d10 - 8.0));
        o6.set(java/lang/Integer.valueOf((int) java/lang/Math.round((double) o6.min + d12 * (double) o6.max - o6.min)));
        goto L287;
          L105:
        o8 = dropdownScreenHit.target();
        if ((o8 instanceof dev/sober/setting/ColorSetting) == 0) goto L287;
        o7 = ((dev/sober/setting/ColorSetting) o8);
        if (dropdownScreenHit.kind() != dev/sober/gui/DropdownScreen$Kind.WHEEL) goto L205;
        o8 = dev/sober/gui/ColorWheel.pick(double, double2, java/lang/Math.round(dropdownScreenHit.x()), java/lang/Math.round(dropdownScreenHit.y()), java/lang/Math.round(dropdownScreenHit.w()));
        f9 = o7.hsv()[2];
        if (Float.compare(f9, 0.05000000074505806) >= 0) goto L197;
        goto L199;
          L197:
          L199:
        o8[0].setHsv(o8[1], 1.0f, f9);
        goto L287;
          L205:
        o8 = java/lang/Math.max(0.0, java/lang/Math.min(1.0, double - (double) dropdownScreenHit.x() + 4.0 / (double) dropdownScreenHit.w() - 8.0));
        if (dropdownScreenHit.kind() != dev/sober/gui/DropdownScreen$Kind.BRIGHTNESS) goto L272;
        d10 = o7.hsv();
        o7.setHsv(d10[0], d10[1], (float) o8);
        goto L287;
          L272:
        o7.setAlpha((int) java/lang/Math.round(o8 * 255.0));
          L287:
        return;
    }
    
     boolean method_25403(class_11909 class_11909, double double, double double2) {
            // stack=6 locals=14 len=157
        d6 = this.uiX(class_11909.comp_4798());
        d8 = this.uiY(class_11909.comp_4799());
        if (this.draggingPanel == null) goto L301;
        if (this.panelMoved != 0) goto L60;
        if (Double.compare(java/lang/Math.hypot(d6 - this.pressX, d8 - this.pressY), 3.0) >= 0) goto L60;
        return 1;
          L60:
        this.panelMoved = 1;
        f10 = (float) d6 - (double) this.grabX;
        f11 = (float) d8 - (double) this.grabY;
        if (this.field_22787.method_74187() != 0) goto L273;
        o12 = dev/sober/gui/DropdownScreen.ORDER.iterator();
          L107:
        if (o12.hasNext() == 0) goto L273;
        o13 = ((dev/sober/gui/DropdownScreen$Panel) o12.next());
        if (o13 == this.draggingPanel) goto L270;
        if (Float.compare(java/lang/Math.abs(f11 - o13.y), 6.0) >= 0) goto L163;
        f11 = o13.y;
          L163:
        if (Float.compare(java/lang/Math.abs(f10 - o13.x), 6.0) >= 0) goto L188;
        f10 = o13.x;
          L188:
        if (Float.compare(java/lang/Math.abs(f10 - o13.x + 166.0 + 12.0), 6.0) >= 0) goto L229;
        f10 = o13.x + 166.0 + 12.0;
          L229:
        if (Float.compare(java/lang/Math.abs(f10 + 166.0 + 12.0 - o13.x), 6.0) >= 0) goto L270;
        f10 = o13.x - 166.0 - 12.0;
          L270:
        goto L107;
          L273:
        this.draggingPanel.x = f10;
        this.draggingPanel.y = f11;
        this.clampPanel(this.draggingPanel);
        return 1;
          L301:
        if (this.dragging == null) goto L322;
        this.updateDrag(this.dragging, d6, d8);
        return 1;
          L322:
        return this.method_25403(class_11909, double, double2);
    }
    
     boolean method_25406(class_11909 class_11909) {
            // stack=2 locals=2 len=30
        if (this.draggingPanel == null) goto L32;
        if (this.panelMoved != 0) goto L22;
        this.toggleCollapse(this.draggingPanel);
          L22:
        this.draggingPanel = null;
        dev/sober/gui/DropdownScreen.save();
        return 1;
          L32:
        if (this.dragging == null) goto L52;
        this.dragging = null;
        dev/sober/SoberClient.CONFIG.save();
        return 1;
          L52:
        return this.method_25406(class_11909);
    }
    
     boolean method_25401(double double, double double2, double double3, double double4) {
            // stack=8 locals=19 len=125
        if (this.closing == 0) goto L9;
        return 1;
          L9:
        d9 = this.uiX(double);
        d11 = this.uiY(double2);
        if (Double.compare(double4, 0.0) <= 0) goto L34;
        goto L35;
          L34:
          L35:
        i13 = 1;
        o14 = this.hitAt(d9, d11);
        i15 = net/minecraft/class_3675.method_15987(this.field_22787.method_22683(), 341);
        i16 = net/minecraft/class_3675.method_15987(this.field_22787.method_22683(), 340);
        if (i15 == 0) goto L144;
        if (o14 == null) goto L144;
        o17 = o14.target();
        if ((o14.target() instanceof dev/sober/setting/IntSetting) == 0) goto L144;
        o18 = ((dev/sober/setting/IntSetting) o17);
        if (i16 == 0) goto L133;
        goto L134;
          L133:
          L134:
        ((java/lang/Integer) o18.get()).intValue().set(java/lang/Integer.valueOf(i13 + 10 * 1));
        return 1;
          L144:
        if (Float.compare(this.popupOpen, 0.5) <= 0) goto L183;
        if (dev/sober/gui/DropdownScreen.inside(d9, d11, (float) this.popupX, (float) this.popupY, 436.0, 254.0) == 0) goto L183;
        return 1;
          L183:
        o18 = this.topPanel(d9, d11);
        if (o18 == null) goto L262;
        if (o18.collapsed != 0) goto L262;
        if (Float.compare(o18.content, o18.view) <= 0) goto L262;
        o18.scrollTarget = java/lang/Math.clamp(o18.scrollTarget - (float) i13 * 21, 0.0f, java/lang/Math.max(0.0f, o18.content - o18.view));
        dev/sober/gui/UiSounds.key(0.30000001192092896);
          L262:
        return 1;
    }
    
    private void commitEdit() {
            // stack=5 locals=5 len=66
        o3 = this.editing;
        if ((o3 instanceof dev/sober/setting/ItemSetting) == 0) goto L45;
        o1 = ((dev/sober/setting/ItemSetting) o3);
        if (o1.setFromId(this.editBuffer) != 0) goto L122;
        this.invalidUntil = java/lang/System.currentTimeMillis() + 600;
        this.editing = null;
        return;
          L45:
        o3 = this.editing;
        if ((o3 instanceof dev/sober/setting/StringSetting) == 0) goto L76;
        o2 = ((dev/sober/setting/StringSetting) o3);
        o2.set(this.editBuffer.trim());
        goto L122;
          L76:
        o3 = this.editing;
        if ((o3 instanceof dev/sober/setting/ColorSetting) == 0) goto L122;
        o4 = ((dev/sober/setting/ColorSetting) o3);
        if (((dev/sober/setting/ColorSetting) o3).setHex(this.editBuffer) != 0) goto L122;
        this.invalidSetting = o4;
        this.invalidUntil = java/lang/System.currentTimeMillis() + 600;
          L122:
        this.editing = null;
        dev/sober/SoberClient.CONFIG.save();
        return;
    }
    
     boolean method_25404(class_11908 class_11908) {
            // stack=5 locals=4 len=262
        if (this.closing == 0) goto L9;
        return 1;
          L9:
        i2 = class_11908.comp_4795();
        if (this.binding == null) goto L96;
        if (i2 == 256) goto L50;
        if (i2 == 259) goto L50;
        if (i2 == 261) goto L50;
        goto L51;
          L50:
          L51:
        i2.setKey(1);
        if (this.binding.getKey() < 0) goto L68;
        goto L69;
          L68:
          L69:
        dev/sober/gui/UiSounds.keybind(0);
        this.binding = null;
        this.swallowUntil = java/lang/System.currentTimeMillis() + 150;
        dev/sober/SoberClient.CONFIG.save();
        return 1;
          L96:
        if (this.keyBinding == null) goto L184;
        if (i2 == 256) goto L136;
        if (i2 == 259) goto L132;
        if (i2 == 261) goto L132;
        goto L133;
          L132:
          L133:
        i2.bind(1);
          L136:
        if (((java/lang/Integer) this.keyBinding.get()).intValue() < 0) goto L156;
        goto L157;
          L156:
          L157:
        dev/sober/gui/UiSounds.keybind(0);
        this.keyBinding = null;
        this.swallowUntil = java/lang/System.currentTimeMillis() + 150;
        dev/sober/SoberClient.CONFIG.save();
        return 1;
          L184:
        if (this.renaming == 0) goto L364;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (class_11908.method_75377() == 0) goto L362;
        o3 = [lambda: makeConcatWithConstants(this.renameBuffer, this.field_22787.field_1774.method_1460().replace('\n', '').replace('\r', ''))];
        if (o3.length() <= 32) goto L309;
        goto L310;
          L309:
          L310:
        o3.substring(0, 32).renameBuffer = o3;
        goto L362;
        this.renaming = 0;
        goto L362;
        this.commitRename();
        goto L362;
        if (this.renameBuffer.isEmpty() != 0) goto L362;
        this.renameBuffer = this.renameBuffer.substring(0, this.renameBuffer.length() - 1);
          L362:
        return 1;
          L364:
        if (this.editing == null) goto L522;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (class_11908.method_75377() == 0) goto L520;
        this.editBuffer = [lambda: makeConcatWithConstants(this.editBuffer, this.field_22787.field_1774.method_1460().replace('\n', '').replace('\r', ''))];
        goto L520;
        this.commitEdit();
        goto L520;
        this.commitEdit();
        goto L520;
        if (this.editBuffer.isEmpty() != 0) goto L520;
        this.editBuffer = this.editBuffer.substring(0, this.editBuffer.length() - 1);
          L520:
        return 1;
          L522:
        if (i2 != 259) goto L573;
        if (this.search.isEmpty() != 0) goto L573;
        this.search = this.search.substring(0, this.search.length() - 1);
        this.searching = 1;
        dev/sober/gui/UiSounds.key(0.699999988079071);
        return 1;
          L573:
        if (i2 == 256) goto L612;
        if (i2 != dev/sober/gui/DropdownScreen.options().getKey()) goto L606;
        if (this.search.isEmpty() == 0) goto L606;
        this.method_25419();
        return 1;
          L606:
        return this.method_25404(class_11908);
          L612:
        if (this.searching != 0) goto L629;
        if (this.search.isEmpty() != 0) goto L644;
          L629:
        this.search = '';
        this.searching = 0;
        goto L666;
          L644:
        if (this.configOpen == 0) goto L662;
        this.configOpen = 0;
        dev/sober/gui/UiSounds.close();
        goto L666;
          L662:
        this.method_25419();
          L666:
        return 1;
    }
    
     boolean method_25400(class_11905 class_11905) {
            // stack=4 locals=5 len=120
        if (this.closing != 0) goto L264;
        if (class_11905.method_74227() == 0) goto L264;
        // lcmp java/lang/System.currentTimeMillis() <=> this.swallowUntil
        if (cmp >= 0) goto L32;
        this.swallowUntil = 0L;
        return 1;
          L32:
        if (this.renaming == 0) goto L70;
        if (this.renameBuffer.length() >= 32) goto L68;
        this.renameBuffer = [lambda: makeConcatWithConstants(this.renameBuffer, class_11905.method_74226())];
          L68:
        return 1;
          L70:
        if (this.editing == null) goto L165;
        o2 = class_11905.method_74226();
        if ((this.editing instanceof dev/sober/setting/ColorSetting) == 0) goto L137;
        if (this.editBuffer.length() >= 9) goto L163;
        if (o2.matches('[#0-9a-fA-FxX]') == 0) goto L163;
        this.editBuffer = [lambda: makeConcatWithConstants(this.editBuffer, o2.toUpperCase(java/util/Locale.ROOT))];
        goto L163;
          L137:
        if (this.editBuffer.length() >= 100) goto L163;
        this.editBuffer = [lambda: makeConcatWithConstants(this.editBuffer, o2)];
          L163:
        return 1;
          L165:
        o2 = class_11905.method_74226();
        if (this.search.isEmpty() == 0) goto L189;
        if (o2.isBlank() == 0) goto L189;
        return 1;
          L189:
        if (this.search.length() >= 40) goto L262;
        this.search = [lambda: makeConcatWithConstants(this.search, o2)];
        this.searching = 1;
        dev/sober/gui/UiSounds.key(1.0f);
        o3 = dev/sober/gui/DropdownScreen.ORDER.iterator();
          L233:
        if (o3.hasNext() == 0) goto L262;
        o4 = ((dev/sober/gui/DropdownScreen$Panel) o3.next());
        o4.scrollTarget = 0.0f;
        goto L233;
          L262:
        return 1;
          L264:
        return 1;
    }
    
    private static void load() {
            // stack=3 locals=4 len=75
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.exists(0, new array) == 0) goto L179;
        o0 = com/google/gson/JsonParser.parseString(java/nio/file/Files.readString(dev/sober/gui/DropdownScreen.FILE, java/nio/charset/StandardCharsets.UTF_8)).getAsJsonObject();
        if (o0.has('version') == 0) goto L54;
        if (o0.get('version').getAsInt() == 8) goto L55;
          L54:
        return;
          L55:
        o1 = dev/sober/gui/DropdownScreen.PANELS.values().iterator();
          L67:
        if (o1.hasNext() == 0) goto L175;
        o2 = ((dev/sober/gui/DropdownScreen$Panel) o1.next());
        if (o0.has(o2.category.name()) == 0) goto L172;
        o3 = o0.getAsJsonObject(o2.category.name());
        o2.x = o3.get('x').getAsFloat();
        o2.y = o3.get('y').getAsFloat();
        if (o3.has('collapsed') == 0) goto L168;
        if (o3.get('collapsed').getAsBoolean() == 0) goto L168;
        goto L169;
          L168:
          L169:
        1.collapsed = 0;
          L172:
        goto L67;
          L175:
        goto L179;
        o0 = o2;
          L179:
        return;
    }
    
    private static void save() {
            // stack=4 locals=4 len=69
        new com/google/gson/JsonObject();
        o0 = new com/google/gson/JsonObject();
        o0.addProperty('version', java/lang/Integer.valueOf(8));
        o1 = dev/sober/gui/DropdownScreen.PANELS.values().iterator();
          L32:
        if (o1.hasNext() == 0) goto L122;
        o2 = ((dev/sober/gui/DropdownScreen$Panel) o1.next());
        new com/google/gson/JsonObject();
        o3 = new com/google/gson/JsonObject();
        o3.addProperty('x', java/lang/Integer.valueOf(java/lang/Math.round(o2.x)));
        o3.addProperty('y', java/lang/Integer.valueOf(java/lang/Math.round(o2.y)));
        o3.addProperty('collapsed', java/lang/Boolean.valueOf(o2.collapsed));
        o0.add(o2.category.name(), o3);
        goto L32;
          L122:
        /* new java/nio/file/attribute/FileAttribute[] */
        java/nio/file/Files.createDirectories(0, new array);
        /* new java/nio/file/OpenOption[] */
        java/nio/file/Files.writeString(dev/sober/gui/DropdownScreen.GSON.toJson(o0), java/nio/charset/StandardCharsets.UTF_8, 0, new array);
        goto L163;
        o0 = dev/sober/gui/DropdownScreen.FILE;
          L163:
        return;
    }
    
    private static /*syn*/ String lambda$static$4(Category category) {
            // stack=1 locals=1 len=3
        return category.title;
    }
    
    private static /*syn*/ int lambda$static$3(EnumMap enumMap, Category category) {
            // stack=3 locals=2 len=9
        return (-((java/lang/Integer) enumMap.getOrDefault(category, java/lang/Integer.valueOf(0))).intValue());
    }
    
    private /*syn*/ void lambda$drawTopBar$2(class_332 class_332, String s, float float, float float2, int int) {
            // stack=9 locals=6 len=16
        dev/sober/gui/CrispText.draw(class_332, s, dev/sober/gui/DropdownScreen.menuFont(1), float, float2 + 6.900000095367432, dev/sober/gui/DropdownScreen.menuEm(8.600000381469727), 0.30000001192092896, this.col(int));
        return;
    }
    
    private static /*syn*/ float lambda$drawTopBar$1(String s) {
            // stack=4 locals=1 len=8
        return dev/sober/gui/CrispText.width(s, dev/sober/gui/DropdownScreen.menuFont(1), dev/sober/gui/DropdownScreen.menuEm(8.600000381469727), 0.30000001192092896);
    }
    
    private static /*syn*/ float lambda$drawTopBar$0(String s) {
            // stack=4 locals=1 len=8
        return dev/sober/gui/CrispText.width(s, dev/sober/gui/DropdownScreen.menuFont(1), dev/sober/gui/DropdownScreen.menuEm(8.600000381469727), 0.30000001192092896);
    }
    
    static void <clinit>() {
            // stack=6 locals=7 len=185
        new dev/sober/gui/ExactImage('textures/brand/orbit_glow.png');
        dev/sober/gui/DropdownScreen.LOGO = new dev/sober/gui/ExactImage('textures/brand/orbit_glow.png');
        new dev/sober/gui/ExactImage('textures/brand/wordmark.png');
        dev/sober/gui/DropdownScreen.WORDMARK = new dev/sober/gui/ExactImage('textures/brand/wordmark.png');
        /* new java/lang/String[] */
        new array[0] = 'CONFIGS';
        new array[1] = 'HUD';
        new array[2] = 'SETTINGS';
        dev/sober/gui/DropdownScreen.BOTTOM = new array;
        dev/sober/gui/DropdownScreen.PANEL = -401270497;
        dev/sober/gui/DropdownScreen.CARD = 201326591;
        dev/sober/gui/DropdownScreen.CARD_HOVER = 385875967;
        dev/sober/gui/DropdownScreen.SUB = 150994943;
        dev/sober/gui/DropdownScreen.SUB_HOVER = 318767103;
        dev/sober/gui/DropdownScreen.BORDER = 956301311;
        dev/sober/gui/DropdownScreen.TEXT = -1184016;
        dev/sober/gui/DropdownScreen.MUTED = -6052178;
        dev/sober/gui/DropdownScreen.ACCENT = -2762274;
        dev/sober/gui/DropdownScreen.VALUE = 352321535;
        new com/google/gson/GsonBuilder();
        dev/sober/gui/DropdownScreen.GSON = new com/google/gson/GsonBuilder().setPrettyPrinting().create();
        dev/sober/gui/DropdownScreen.FILE = net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('soberclient-dropdown.json');
        new java/util/EnumMap(class dev/sober/module/Category);
        dev/sober/gui/DropdownScreen.PANELS = new java/util/EnumMap(class dev/sober/module/Category);
        new java/util/ArrayList();
        dev/sober/gui/DropdownScreen.ORDER = new java/util/ArrayList();
        new java/util/ArrayList();
        dev/sober/gui/DropdownScreen.HOME = new java/util/ArrayList();
        new java/util/HashSet();
        dev/sober/gui/DropdownScreen.EXPANDED = new java/util/HashSet();
        new java/util/HashSet();
        dev/sober/gui/DropdownScreen.OPEN_COLORS = new java/util/HashSet();
        new java/util/ArrayList();
        o0 = new java/util/ArrayList();
        o1 = dev/sober/module/Category.values();
        i2 = o1.length;
        i3 = 0;
          L207:
        if (i3 >= i2) goto L238;
        o4 = o1[i3];
        if (o4 == dev/sober/module/Category.CONFIG) goto L232;
        o0.add(o4);
          L232:
        i3 += 1;
        goto L207;
          L238:
        new java/util/EnumMap(class dev/sober/module/Category);
        o1 = new java/util/EnumMap(class dev/sober/module/Category);
        i2 = dev/sober/SoberClient.MODULES.all().iterator();
          L261:
        if (i2.hasNext() == 0) goto L301;
        i3 = ((dev/sober/module/Module) i2.next());
        o1.merge(i3.category, java/lang/Integer.valueOf(1), [lambda: apply()]);
        goto L261;
          L301:
        o0.sort(java/util/Comparator.comparingInt([lambda: applyAsInt(o1)]).thenComparing([lambda: apply()]));
        o0.add(dev/sober/module/Category.CONFIG);
        i2 = dev/sober/gui/DropdownScreen.layoutLeft(o0.size());
        i3 = 0;
        o4 = o0.iterator();
          L348:
        if (o4.hasNext() == 0) goto L430;
        o5 = ((dev/sober/module/Category) o4.next());
        i3 += 1;
        new dev/sober/gui/DropdownScreen$Panel(o5, i2 + (float) i3 * 178, 76.0);
        o6 = new dev/sober/gui/DropdownScreen$Panel(o5, i2 + (float) i3 * 178, 76.0);
        dev/sober/gui/DropdownScreen.PANELS.put(o5, o6);
        dev/sober/gui/DropdownScreen.ORDER.add(o6);
        dev/sober/gui/DropdownScreen.HOME.add(o6);
        goto L348;
          L430:
        dev/sober/gui/DropdownScreen.load();
        return;
    }
}
