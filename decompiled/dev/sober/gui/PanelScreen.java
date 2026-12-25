// === dev/sober/gui/PanelScreen   (dev/sober/gui/PanelScreen.class)
final class PanelScreen extends net/minecraft/class_437 {
    private static final ExactImage WORDMARK;
    private static final Category[] SIDEBAR;
    private static final int TOP_H;
    private static final int CARD_H;
    private static final int GAP;
    private static final int SEARCH_W;
    private static final int FOOTER_H;
    private static final int MIN_W;
    private static final int MIN_H;
    private static final int GRIP;
    private static final String HINT;
    private static final float NAME_EM;
    private static final float SMALL_EM;
    private static final float TAB_EM;
    private static final SettingsPane$Palette PALETTE;
    private static PanelScreen$Tab tab;
    private static Category category;
    private static boolean acUnlocked;
    private final List hits;
    private final Map animations;
    private final SettingsPane pane;
    private final SkinTab skins;
    private Module selected;
    private Module binding;
    private String search;
    private float scroll;
    private float scrollTarget;
    private float content;
    private float view;
    private long lastFrame;
    private long swallowUntil;
    private float delta;
    private float open;
    private float alpha;
    private boolean closing;
    private int wx;
    private int wy;
    private int ww;
    private int wh;
    private int gridX;
    private int gridY;
    private int gridW;
    private int gridH;
    private float z;
    private int vw;
    private int vh;
    private boolean resizing;
    private double resizeX;
    private double resizeY;
    private int resizeW;
    private int resizeH;
    private String tooltip;
    private float tabPillX;
    private float tabPillW;
    private float catPill;
    private String listKey;
    private long listTime;
    private static final int BLUE;
    private static final int GREEN;
    private static final int LABEL2;
    private static final int LABEL3;
    private static final int SWITCH_OFF;
    private static final String SEMI;
    private static final String MED;
    private static final String BOLD;
    private static final String REG;
    private static final int SIDE_X;
    private static final int SIDE_PANEL_W;
    private static final int SIDE_PILL_W;
    private static final int CONTENT_X;
    private static final int RIGHT;
    private static final int BAR_Y;
    private static final int BAR_H;
    private static final int LIST_TOP;
    private static final int ROW;
    private static final ExactImage MARK;
    
     void <init>() {
            // stack=4 locals=1 len=51
        super(net/minecraft/class_2561.method_43470('SoberClient'));
        new java/util/ArrayList();
        this.hits = new java/util/ArrayList();
        new java/util/HashMap();
        this.animations = new java/util/HashMap();
        new dev/sober/gui/SettingsPane(this);
        this.pane = new dev/sober/gui/SettingsPane(this);
        new dev/sober/gui/SkinTab();
        this.skins = new dev/sober/gui/SkinTab();
        this.search = '';
        this.lastFrame = java/lang/System.nanoTime();
        this.z = 1.0f;
        this.tabPillX = -1.0;
        this.catPill = -1.0;
        this.listKey = '';
        this.listTime = java/lang/System.nanoTime();
        this.pane.palette(dev/sober/gui/PanelScreen.PALETTE);
        return;
    }
    
    private static MenuOptions options() {
            // stack=2 locals=0 len=5
        return ((dev/sober/gui/MenuOptions) dev/sober/SoberClient.MODULES.get(class dev/sober/gui/MenuOptions));
    }
    
     void openSettings(Module module) {
            // stack=2 locals=2 len=10
        dev/sober/gui/PanelScreen.tab = dev/sober/gui/PanelScreen$Tab.MODULES;
        this.selected = module;
        this.pane.show(module);
        return;
    }
    
    static PanelScreen openSkins() {
            // stack=2 locals=1 len=9
        new dev/sober/gui/PanelScreen();
        o0 = new dev/sober/gui/PanelScreen();
        o0.switchTab(dev/sober/gui/PanelScreen$Tab.SKINS);
        return o0;
    }
    
     void openConfigsTab() {
            // stack=2 locals=1 len=4
        this.switchTab(dev/sober/gui/PanelScreen$Tab.CONFIGS);
        return;
    }
    
     void openSettingsTab() {
            // stack=2 locals=1 len=4
        this.switchTab(dev/sober/gui/PanelScreen$Tab.SETTINGS);
        return;
    }
    
     boolean method_25421() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
    protected void method_25426() {
            // stack=2 locals=1 len=20
        this.layout();
        if (dev/sober/gui/PanelScreen.tab == dev/sober/gui/PanelScreen$Tab.MODULES) goto L29;
        this.pane.show(dev/sober/gui/PanelScreen.tabModule(dev/sober/gui/PanelScreen.tab));
        goto L47;
          L29:
        if (this.selected == null) goto L47;
        this.pane.show(this.selected);
          L47:
        return;
    }
    
    private void layout() {
            // stack=6 locals=3 len=129
        o1 = dev/sober/gui/PanelScreen.options();
        f2 = java/lang/Math.max(0.5, java/lang/Math.min((float) this.field_22789 / 538.0, (float) this.field_22790 / 258.0));
        java/lang/Math.max(0.5, java/lang/Math.min((float) ((java/lang/Integer) o1.panelScale.get()).intValue() / 100.0, f2));
        this.z = dev/sober/gui/Silver.scale(this.field_22789, this.field_22790);
        this.vw = java/lang/Math.round((float) this.field_22789 / this.z);
        this.vh = java/lang/Math.round((float) this.field_22790 / this.z);
        this.ww = java/lang/Math.min(java/lang/Math.clamp((long) java/lang/Math.round((float) this.vw * ((java/lang/Integer) o1.panelWidth.get()).intValue() / 100.0), java/lang/Math.min(530, this.vw - 8), this.vw - 8), 560);
        this.wh = java/lang/Math.min(java/lang/Math.clamp((long) java/lang/Math.round((float) this.vh * ((java/lang/Integer) o1.panelHeight.get()).intValue() / 100.0), java/lang/Math.min(250, this.vh - 8), this.vh - 8), 252);
        this.wx = this.vw - this.ww / 2;
        this.wy = this.vh - this.wh / 2;
        return;
    }
    
     void method_25419() {
            // stack=2 locals=1 len=14
        if (this.closing != 0) goto L27;
        this.pane.commit();
        this.binding = null;
        this.closing = 1;
        dev/sober/gui/UiSounds.close();
          L27:
        return;
    }
    
     void method_25432() {
            // stack=1 locals=1 len=3
        dev/sober/SoberClient.CONFIG.save();
        return;
    }
    
    private static Module tabModule(PanelScreen$Tab panelScreenTab) {
            // stack=2 locals=1 len=25
        if (panelScreenTab != dev/sober/gui/PanelScreen$Tab.CONFIGS) goto L11;
        return dev/sober/gui/ConfigPanel.INSTANCE;
          L11:
        switch (panelScreenTab.ordinal()) {
          // (switch bodies unparsed)
        }
          L40:
        goto L85;
          L55:
        goto L85;
          L70:
        goto L85;
          L84:
          L85:
        return null;
    }
    
    private void switchTab(PanelScreen$Tab panelScreenTab) {
            // stack=2 locals=2 len=28
        dev/sober/gui/ConfigPanel.reset();
        dusk/gifts/Packs.reset();
        dev/sober/gui/PanelScreen.tab = panelScreenTab;
        this.selected = null;
        this.binding = null;
        this.scrollTarget = 0.0f;
        this.scroll = 0.0f;
        this.pane.show(dev/sober/gui/PanelScreen.tabModule(panelScreenTab));
        if (panelScreenTab != dev/sober/gui/PanelScreen$Tab.SKINS) goto L55;
        this.skins.reset();
          L55:
        return;
    }
    
    private float anim(String s, Object object, boolean boolean, float float) {
            // stack=4 locals=7 len=37
        new dev/sober/gui/PanelScreen$Key(s, object);
        o5 = new dev/sober/gui/PanelScreen$Key(s, object);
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
    
    private int c(int int) {
            // stack=2 locals=2 len=5
        return dev/sober/gui/MenuKit.alpha(int, this.alpha);
    }
    
    private void text(class_332 class_332, String s, String s2, float float, float float2, float float3, int int) {
            // stack=9 locals=8 len=12
        dev/sober/gui/CrispText.draw(class_332, s, s2, float, float2, float3, 0.0f, this.c(int));
        return;
    }
    
    private static float width(String s, String s2, float float) {
            // stack=4 locals=3 len=6
        return dev/sober/gui/CrispText.width(s, s2, float, 0.0f);
    }
    
    private static String fit(String s, String s2, float float, float float2) {
            // stack=4 locals=5 len=44
        if (s == null) goto L83;
        if (Float.compare(float, 8.0) < 0) goto L83;
        if (Float.compare(dev/sober/gui/PanelScreen.width(s, s2, float2), float) > 0) goto L25;
        return s;
          L25:
        o4 = s;
          L28:
        if (o4.length() <= 1) goto L72;
        if (Float.compare(dev/sober/gui/PanelScreen.width([lambda: makeConcatWithConstants(o4)], s2, float2), float) <= 0) goto L72;
        o4 = o4.substring(0, o4.length() - 1);
        goto L28;
          L72:
        return [lambda: makeConcatWithConstants(o4.stripTrailing())];
          L83:
        return '';
    }
    
    private void hit(String s, float float, float float2, float float3, float float4, Object object) {
            // stack=9 locals=7 len=14
        new dev/sober/gui/PanelScreen$Hit(s, float, float2, float3, float4, object);
        this.hits.add(new dev/sober/gui/PanelScreen$Hit(s, float, float2, float3, float4, object));
        return;
    }
    
    private void toggle(class_332 class_332, float float, float float2, float float3) {
            // stack=10 locals=8 len=55
        i5 = java/lang/Math.round(float);
        i6 = java/lang/Math.round(float2);
        dev/sober/gui/Smooth.rect(class_332, i5, i6, 24, 14, 7, this.c(dev/sober/gui/MenuKit.lerp(1551399040, -16152577, float3)));
        i7 = i5 + 1 + java/lang/Math.round(10.0 * float3);
        dev/sober/gui/Smooth.shadow(class_332, i7, i6 + 1, 12, 12, 6, 2, 1, this.c(1711276032));
        dev/sober/gui/Smooth.rect(class_332, i7, i6 + 1, 12, 12, 6, this.c(1));
        return;
    }
    
    private void chevron(class_332 class_332, float float, float float2, int int) {
            // stack=8 locals=6 len=74
        i5 = this.c(int);
        new prim array[0] = float - 2.0f;
        new prim array[1] = float + 2.0f;
        new prim array[2] = float - 2.0f;
        new prim array[0] = float2 - 4.0;
        new prim array[1] = float2;
        new prim array[2] = float2 + 4.0;
        new prim array[0] = 1.399999976158142;
        new prim array[1] = 1.399999976158142;
        new prim array[2] = 1.399999976158142;
        new prim array[0] = i5;
        new prim array[1] = i5;
        new prim array[2] = i5;
        dev/sober/gui/Smooth.polyline(new prim array, 3, new prim array, 3, new prim array, 3);
        return;
    }
    
    private static boolean hasSettings(Module module) {
            // stack=1 locals=3 len=24
        if (dev/sober/gui/MenuKit.opensMenu(module) == 0) goto L9;
        return 1;
          L9:
        o1 = module.getSettings().iterator();
          L19:
        if (o1.hasNext() == 0) goto L50;
        o2 = ((dev/sober/setting/Setting) o1.next());
        if (o2.isVisible() == 0) goto L47;
        return 1;
          L47:
        goto L19;
          L50:
        return 0;
    }
    
    private void soft(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float) {
            // stack=10 locals=8 len=14
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, this.c(dev/sober/gui/MenuKit.lerp(1031305344, 1551399040, float)));
        return;
    }
    
    private void glassButton(class_332 class_332, int int, int int2, int int3, int int4, float float) {
            // stack=10 locals=7 len=44
        dev/sober/gui/Smooth.frost(class_332, int, int2, int3, int4, int4 / 2, this.alpha, 872415231);
        this.rim(class_332, int, int2, int3, int4, int4 / 2);
        if (Float.compare(float, 0.009999999776482582) <= 0) goto L78;
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int4 / 2, this.c(dev/sober/gui/MenuKit.withAlpha(16777215, java/lang/Math.round(22.0 * float))));
          L78:
        return;
    }
    
    private static int active(Category category) {
            // stack=2 locals=4 len=24
        i1 = 0;
        o2 = dev/sober/SoberClient.MODULES.all().iterator();
          L14:
        if (o2.hasNext() == 0) goto L54;
        o3 = ((dev/sober/module/Module) o2.next());
        if (dusk/bridge/Addons.belongs(o3, category) == 0) goto L51;
        if (o3.isActive() == 0) goto L51;
        i1 += 1;
          L51:
        goto L14;
          L54:
        return i1;
    }
    
    private void lock(class_332 class_332, float float, float float2, float float3, int int) {
            // stack=8 locals=20 len=175
        i6 = java/lang/Math.round(float3);
        i7 = java/lang/Math.round(float3 * 0.6800000071525574);
        i8 = java/lang/Math.round(float - (float) i6 / 2.0f);
        i9 = java/lang/Math.round(float2 - (float) i7 / 2.0f + float3 * 0.20000000298023224);
        dev/sober/gui/Smooth.rect(class_332, i8, i9, i6, i7, 1, this.c(int));
        i10 = 11;
        f11 = float3 * 0.30000001192092896;
        f12 = (float) i9 - 0.5;
        o13 = new prim array;
        o14 = new prim array;
        o15 = new prim array;
        o16 = new prim array;
        o13[0] = float - f11;
        o14[0] = (float) i9 + 1.0f;
        i17 = 0;
          L141:
        if (i17 >= i10) goto L210;
        d18 = 3.141592653589793 + 3.141592653589793 * (double) i17 / (double) i10 - 1;
        o13[i17 + 1] = float + (float) java/lang/Math.cos(d18) * f11;
        o14[i17 + 1] = f12 + (float) java/lang/Math.sin(d18) * f11;
        i17 += 1;
        goto L141;
          L210:
        o13[i10 + 1] = float + f11;
        o14[i10 + 1] = (float) i9 + 1.0f;
        i17 = 0;
          L236:
        if (i17 >= i10 + 2) goto L277;
        o15[i17] = java/lang/Math.max(1.0f, float3 * 0.14000000059604645);
        o16[i17] = this.c(int);
        i17 += 1;
        goto L236;
          L277:
        dev/sober/gui/Smooth.polyline(class_332, o13, o14, o15, o16, i10 + 2);
        return;
    }
    
     void method_25420(class_332 class_332, int int, int int2, float float) {
            // stack=8 locals=5 len=28
        if (this.field_22787.field_1687 != null) goto L26;
        dev/sober/gui/Silver.landscape(class_332, this.field_22789, this.field_22790, 1.0f);
        goto L55;
          L26:
        class_332.method_25294(0, 0, this.field_22789, this.field_22790, dev/sober/gui/MenuKit.withAlpha(0, java/lang/Math.round(0.0 * this.alpha)));
          L55:
        return;
    }
    
    private void rim(class_332 class_332, int int, int int2, int int3, int int4, int int5) {
            // stack=8 locals=9 len=62
        dev/sober/gui/Smooth.outline(class_332, int, int2, int3, int4, int5, this.c(570425343));
        i7 = int + int3 / 2;
        i8 = java/lang/Math.max(2, int5);
        if (int3 <= i8 * 2 + 4) goto L105;
        dev/sober/gui/Smooth.horizontalGradient(class_332, int + i8, int2, i7, int2 + 1, this.c(16777215), this.c(1728053247));
        dev/sober/gui/Smooth.horizontalGradient(class_332, i7, int2, int + int3 - i8, int2 + 1, this.c(1728053247), this.c(16777215));
          L105:
        return;
    }
    
    private static int tileColor(Category category) {
            // stack=2 locals=1 len=19
        switch (dev/sober/gui/PanelScreen$1.$SwitchMap$dev$sober$module$Category[category.ordinal()]) {
          // (switch bodies unparsed)
        }
          L48:
        goto L87;
          L54:
        goto L87;
          L60:
        goto L87;
          L66:
        goto L87;
          L72:
        goto L87;
          L78:
        goto L87;
          L84:
          L87:
        return -13577896;
    }
    
     void method_25394(class_332 class_332, int int, int int2, float float) {
            // stack=11 locals=16 len=348
        dev/sober/gui/LivePalette.restore();
        dusk/gifts/Packs.reset();
        l5 = java/lang/System.nanoTime();
        this.delta = java/lang/Math.min(0.05999999865889549, (float) l5 - this.lastFrame / 1000000000.0);
        this.lastFrame = l5;
        if (this.closing == 0) goto L55;
        goto L56;
          L55:
          L56:
        if (this.closing == 0) goto L69;
        goto L72;
          L69:
          L72:
        0.0f.open = dev/sober/gui/MenuKit.approach(1.0f, 11.0, 6.5, this.delta);
        if (this.closing == 0) goto L111;
        if (Float.compare(this.open, 0.029999999329447746) >= 0) goto L111;
        this.field_22787.method_1507(null);
        goto L675;
          L111:
        this.alpha = 1.0f - (float) java/lang/Math.pow((double) 1.0f - this.open, 3.0);
        this.method_25394(class_332, int, int2, float);
        this.hits.clear();
        this.tooltip = null;
        this.layout();
        class_332.method_51448().pushMatrix();
        class_332.method_51448().scale(this.z, this.z);
        f7 = this.open - 1.0f;
        if (this.closing == 0) goto L204;
        goto L228;
          L204:
          L228:
        f8 = 1.0f + 2.0999999046325684 * f7 * f7 * f7 + 1.100000023841858 * f7 * f7;
        f9 = 0.8999999761581421 + 0.10000000149011612 * f8;
        f10 = (float) this.wx + (float) this.ww / 2.0f;
        f11 = (float) this.wy + (float) this.wh / 2.0f;
        class_332.method_51448().translate(f10, f11);
        class_332.method_51448().scale(f9, f9);
        class_332.method_51448().translate((-f10), (-f11));
        i12 = java/lang/Math.round((float) int / this.z);
        i13 = java/lang/Math.round((float) int2 / this.z);
        i14 = 28;
        dev/sober/gui/Smooth.shadow(class_332, this.wx, this.wy, this.ww, this.wh, i14, 22, 8, this.c(-1728053248));
        dev/sober/gui/Smooth.frost(class_332, this.wx, this.wy, this.ww, this.wh, i14, this.alpha, 1880495642);
        dev/sober/gui/LivePalette.glass(class_332, this.wx, this.wy, this.ww, this.wh, this.alpha);
        dev/sober/gui/Smooth.rect(class_332, this.wx, this.wy, this.ww, this.wh, i14, this.c(184549375));
        this.rim(class_332, this.wx, this.wy, this.ww, this.wh, i14);
        if (dev/sober/gui/PanelScreen.tab != dev/sober/gui/PanelScreen$Tab.MODULES) goto L494;
        this.drawSidebar(class_332, i12, i13);
          L494:
        this.drawTop(class_332, i12, i13);
        if (dev/sober/gui/PanelScreen.tab != dev/sober/gui/PanelScreen$Tab.MODULES) goto L524;
        this.drawModules(class_332, i12, i13);
        goto L595;
          L524:
        if (dev/sober/gui/PanelScreen.tab != dev/sober/gui/PanelScreen$Tab.SKINS) goto L586;
        this.skins.render(class_332, this.wx + 1, this.wy + 46, this.ww - 2, this.wh - 47, i12, i13, this.alpha, this.delta, this.z);
        goto L595;
          L586:
        this.drawTabSettings(class_332, i12, i13);
          L595:
        this.drawGrip(class_332, i12, i13);
        o15 = this.pane.tooltip();
        if (o15 == null) goto L626;
        if (o15.isEmpty() == 0) goto L632;
          L626:
        o15 = this.tooltip;
          L632:
        if (o15 == null) goto L667;
        if (o15.isEmpty() != 0) goto L667;
        dev/sober/gui/MenuKit.tooltip(class_332, o15, i12, i13, this.vw, this.vh, this.alpha);
          L667:
        class_332.method_51448().popMatrix();
          L675:
        return;
    }
    
    private boolean overGrip(double double, double double2) {
            // stack=4 locals=5 len=48
        if (Double.compare(double, (double) this.wx + this.ww - 12) < 0) goto L74;
        if (Double.compare(double, (double) this.wx + this.ww + 2) >= 0) goto L74;
        if (Double.compare(double2, (double) this.wy + this.wh - 12) < 0) goto L74;
        if (Double.compare(double2, (double) this.wy + this.wh + 2) >= 0) goto L74;
        goto L75;
          L74:
          L75:
        return 0;
    }
    
    private void drawGrip(class_332 class_332, int int, int int2) {
            // stack=8 locals=10 len=119
        if (this.resizing != 0) goto L23;
        if (this.overGrip((double) int, (double) int2) == 0) goto L27;
          L23:
        goto L28;
          L27:
          L28:
        f4 = 'grip'.anim(this, 1, 0, 8.0);
        i5 = this.c(dev/sober/gui/MenuKit.lerp(-10724252, -723723, f4));
        f6 = (float) this.wx + this.ww - 3.0;
        f7 = (float) this.wy + this.wh - 3.0;
        i8 = 0;
          L88:
        if (i8 >= 3) goto L174;
        f9 = 3.0 + (float) i8 * 3.0;
        new prim array[0] = f6 - f9;
        new prim array[1] = f6;
        new prim array[0] = f7;
        new prim array[1] = f7 - f9;
        new prim array[0] = 1.0f;
        new prim array[1] = 1.0f;
        new prim array[0] = i5;
        new prim array[1] = i5;
        dev/sober/gui/Smooth.polyline(new prim array, 2, new prim array, 2, new prim array, 2);
        i8 += 1;
        goto L88;
          L174:
        if (this.overGrip((double) int, (double) int2) == 0) goto L199;
        if (this.resizing != 0) goto L199;
        this.tooltip = 'Drag to resize';
          L199:
        return;
    }
    
    private List topTabs() {
            // stack=2 locals=6 len=28
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        o2 = (([Ldev/sober/gui/PanelScreen$Tab;) dev/sober/gui/LivePalette.tabs(dev/sober/gui/PanelScreen$Tab.values()));
        i3 = o2.length;
        i4 = 0;
          L24:
        if (i4 >= i3) goto L51;
        o5 = o2[i4];
        o1.add(o5);
        i4 += 1;
        goto L24;
          L51:
        return o1;
    }
    
    private int contentLeft() {
            // stack=2 locals=1 len=13
        if (dev/sober/gui/PanelScreen.tab != dev/sober/gui/PanelScreen$Tab.MODULES) goto L20;
        goto L27;
          L20:
          L27:
        return this.wx + 18;
    }
    
    private void drawTop(class_332 class_332, int int, int int2) {
            // stack=11 locals=22 len=566
        o4 = this.topTabs();
        f5 = (float) this.contentLeft();
        f6 = (float) this.wy + 13;
        f7 = 0.0f;
        o8 = o4.iterator();
          L35:
        if (o8.hasNext() == 0) goto L78;
        o9 = ((dev/sober/gui/PanelScreen$Tab) o8.next());
        f7 = f7 + dev/sober/gui/PanelScreen.width(o9.label, 'inter-bold.ttf', 7.0);
        goto L35;
          L78:
        o8 = (float) this.wx + this.ww - 14 - 24 - 8.0 - f5;
        o9 = java/lang/Math.max(10.0, java/lang/Math.min(22.0, o8 - 6.0 - f7 / (float) java/lang/Math.max(1, o4.size())));
        f10 = 6.0;
        f11 = f5 + 3.0;
        f12 = 0.0f;
        o13 = o4.iterator();
          L164:
        if (o13.hasNext() == 0) goto L237;
        o14 = ((dev/sober/gui/PanelScreen$Tab) o13.next());
        f15 = dev/sober/gui/PanelScreen.width(o14.label, 'inter-bold.ttf', 7.0) + o9;
        if (o14 != dev/sober/gui/PanelScreen.tab) goto L227;
        f11 = f5 + f10 - 3.0;
        f12 = f15;
          L227:
        f10 = f10 + f15;
        goto L164;
          L237:
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(f5), java/lang/Math.round(f6), java/lang/Math.round(f10), 24, 12, this.c(536870911));
        this.rim(class_332, java/lang/Math.round(f5), java/lang/Math.round(f6), java/lang/Math.round(f10), 24, 12);
        if (Float.compare(this.tabPillX, 0.0f) >= 0) goto L312;
        this.tabPillX = f11;
        this.tabPillW = f12;
          L312:
        this.tabPillX = dev/sober/gui/MenuKit.approach(this.tabPillX, f11, 13.0, this.delta);
        this.tabPillW = dev/sober/gui/MenuKit.approach(this.tabPillW, f12, 13.0, this.delta);
        if (Float.compare(this.tabPillW, 1.0f) <= 0) goto L407;
        o13 = java/lang/Math.round(this.tabPillX);
        o14 = java/lang/Math.round(this.tabPillW);
        dev/sober/gui/Smooth.rect(class_332, o13, java/lang/Math.round(f6 + 3.0), o14, 18, 9, this.c(452984831));
          L407:
        o13 = f5 + 3.0;
        o14 = o4.iterator();
          L424:
        if (o14.hasNext() == 0) goto L659;
        f15 = ((dev/sober/gui/PanelScreen$Tab) o14.next());
        f16 = dev/sober/gui/PanelScreen.width(f15.label, 'inter-bold.ttf', 7.0) + o9;
        if (Float.compare((float) int, o13) < 0) goto L507;
        if (Float.compare((float) int, o13 + f16) >= 0) goto L507;
        if (Float.compare((float) int2, f6) < 0) goto L507;
        if (Float.compare((float) int2, f6 + 24.0) >= 0) goto L507;
        goto L508;
          L507:
          L508:
        i17 = 0;
        if (f15 != dev/sober/gui/PanelScreen.tab) goto L528;
        goto L529;
          L528:
          L529:
        f18 = 'tabOn'.anim(f15, 1, 0, 8.0);
        f19 = this.anim('tab', f15, i17, 8.0);
        if (f15 != dev/sober/gui/PanelScreen.tab) goto L566;
        goto L568;
          L566:
          L568:
        o20 = 'inter-regular.ttf';
        f21 = dev/sober/gui/PanelScreen.width(f15.label, o20, 7.0);
        this.text(class_332, f15.label, o20, o13 + f16 - f21 / 2.0f, f6 + 14.600000381469727, 7.0, dev/sober/gui/MenuKit.lerp(dev/sober/gui/MenuKit.lerp(-637534209, 1, f19), 1, f18));
        this.hit('tab', o13, f6, f16, 24.0, f15);
        o13 = o13 + f16;
        goto L424;
          L659:
        o14 = this.wx + this.ww - 14 - 24;
        if (int < o14) goto L715;
        if (int >= o14 + 24) goto L715;
        if (Float.compare((float) int2, f6) < 0) goto L715;
        if (Float.compare((float) int2, f6 + 24.0) >= 0) goto L715;
        goto L716;
          L715:
          L716:
        f15 = 0;
        this.glassButton(class_332, o14, java/lang/Math.round(f6), 24, 24, this.anim('closeBtn', this, f15, 8.0));
        dev/sober/gui/Icons.draw(class_332, dev/sober/gui/Icons$Icon.CLOSE, o14 + 8, java/lang/Math.round(f6 + 8.0), 8, this.c(1));
        this.hit('close', (float) o14, f6, 24.0, 24.0, null);
        if (dev/sober/gui/PanelScreen.tab != dev/sober/gui/PanelScreen$Tab.MODULES) goto L1200;
        f16 = (float) o14 - 6.0;
        i17 = f16 - f5 + f10 + 8.0;
        if (this.search.isEmpty() != 0) goto L840;
        goto L841;
          L840:
          L841:
        f18 = 0;
        if (Float.compare(i17, 90.0) < 0) goto L1048;
        f19 = java/lang/Math.min(118.0, i17);
        o20 = f16 - f19;
        if (f18 == 0) goto L899;
        goto L900;
          L899:
          L900:
        class_332.glassButton(java/lang/Math.round(o20), java/lang/Math.round(f6), java/lang/Math.round(f19), 24, 0.6000000238418579, 0.0f);
        dev/sober/gui/Icons.draw(class_332, dev/sober/gui/Icons$Icon.SEARCH, java/lang/Math.round(o20 + 9.0), java/lang/Math.round(f6 + 7.0), 10, this.c(-1712591883));
        if (f18 == 0) goto L991;
        // lcmp java/lang/System.currentTimeMillis() / 500 % 2 <=> 0L
        if (cmp != 0) goto L981;
        goto L983;
          L981:
          L983:
        goto L1008;
          L991:
          L1008:
        f21 = dev/sober/gui/PanelScreen.fit('Search', 'inter-regular.ttf', f19 - 30.0, 7.0);
        if (f18 == 0) goto L1040;
        goto L1042;
          L1040:
          L1042:
        class_332.text(f21, 'inter-regular.ttf', o20 + 24.0, f6 + 14.800000190734863, 7.0, 1, -1712591883);
        goto L1200;
          L1048:
        if (Float.compare(i17, 24.0) < 0) goto L1200;
        f19 = java/lang/Math.round(f16 - 24.0);
        if (int < f19) goto L1107;
        if (int >= f19 + 24) goto L1107;
        if (Float.compare((float) int2, f6) < 0) goto L1107;
        if (Float.compare((float) int2, f6 + 24.0) >= 0) goto L1107;
        goto L1108;
          L1107:
          L1108:
        o20 = 0;
        if (f18 == 0) goto L1134;
        goto L1147;
          L1134:
          L1147:
        class_332.glassButton(f19, java/lang/Math.round(f6), 24, 24, 0.6000000238418579, this.anim('searchBtn', this, o20, 8.0));
        if (f18 == 0) goto L1180;
        goto L1182;
          L1180:
          L1182:
        dev/sober/gui/Icons.draw(dev/sober/gui/Icons$Icon.SEARCH, f19 + 7, java/lang/Math.round(f6 + 7.0), 10, this, 1.c(-1712591883));
        if (o20 == 0) goto L1200;
        this.tooltip = 'Just start typing to search';
          L1200:
        return;
    }
    
    private void drawSidebar(class_332 class_332, int int, int int2) {
            // stack=11 locals=24 len=398
        i4 = this.wx + 8;
        i5 = this.wy + 8;
        i6 = this.wh - 16;
        dev/sober/gui/Smooth.rect(class_332, i4, i5, 138, i6, 20, this.c(318767103));
        this.rim(class_332, i4, i5, 138, i6, 20);
        f7 = 15.0;
        dev/sober/gui/PanelScreen.MARK.draw(class_332, (float) i4 + 13, (float) this.wy + 13 + 12.0 - f7 * dev/sober/gui/PanelScreen.MARK.aspect() / 2.0f, f7, this.c(1));
        this.text(class_332, 'Modules', 'inter-bold.ttf', (float) i4 + 12, (float) this.wy + 50.0, 5.800000190734863, -1712591883);
        i8 = i4 + 8;
        f9 = (float) this.wy + 60.0;
        f10 = 19.0;
        i11 = 1;
        i12 = 0;
          L173:
        if (i12 >= dev/sober/gui/PanelScreen.SIDEBAR.length) goto L204;
        if (dev/sober/gui/PanelScreen.SIDEBAR[i12] != dev/sober/gui/PanelScreen.category) goto L198;
        i11 = i12;
          L198:
        i12 += 1;
        goto L173;
          L204:
        i12 = f9 + (float) java/lang/Math.max(0, i11) * f10;
        if (Float.compare(this.catPill, 0.0f) >= 0) goto L234;
        this.catPill = i12;
          L234:
        this.catPill = dev/sober/gui/MenuKit.approach(this.catPill, i12, 12.699999809265137, this.delta);
        if (i11 < 0) goto L278;
        if (this.search.isEmpty() == 0) goto L278;
        goto L279;
          L278:
          L279:
        f13 = 'catPill'.anim(this, 1, 0, 8.0);
        if (Float.compare(f13, 0.009999999776482582) <= 0) goto L334;
        dev/sober/gui/Smooth.rect(class_332, i8, java/lang/Math.round(this.catPill), 122, 18, 11, this.c(dev/sober/gui/MenuKit.withAlpha(dev/sober/gui/Theme.accent(), java/lang/Math.round(255.0 * f13))));
          L334:
        i14 = 0;
          L337:
        if (i14 >= dev/sober/gui/PanelScreen.SIDEBAR.length) goto L711;
        o15 = dev/sober/gui/PanelScreen.SIDEBAR[i14];
        f16 = f9 + (float) i14 * f10;
        if (int < i8) goto L404;
        if (int >= i8 + 122) goto L404;
        if (Float.compare((float) int2, f16) < 0) goto L404;
        if (Float.compare((float) int2, f16 + 18.0) >= 0) goto L404;
        goto L405;
          L404:
          L405:
        i17 = 0;
        if (o15 != dev/sober/gui/PanelScreen.category) goto L429;
        if (this.search.isEmpty() == 0) goto L429;
        goto L430;
          L429:
          L430:
        i18 = 0;
        f19 = this.anim('cat', o15, i17, 8.0);
        f20 = this.anim('catOn', o15, i18, 8.0);
        if (Float.compare(f19, 0.009999999776482582) <= 0) goto L523;
        if (Float.compare(f20, 0.9900000095367432) >= 0) goto L523;
        dev/sober/gui/Smooth.rect(class_332, i8, java/lang/Math.round(f16), 122, 18, 11, this.c(dev/sober/gui/MenuKit.withAlpha(16777215, java/lang/Math.round(20.0 * f19 * 1.0f - f20))));
          L523:
        dev/sober/gui/Icons.draw(class_332, dev/sober/gui/PanelScreen.sidebarIcon(o15), i8 + 9, java/lang/Math.round(f16 + 6.0), 10, this.c(dev/sober/gui/MenuKit.lerp(-7434605, 1, f20)));
        if (o15 != dev/sober/module/Category.MOVEMENT) goto L575;
        goto L580;
          L575:
          L580:
        o21 = o15.title;
        this.text(class_332, dev/sober/gui/PanelScreen.fit(o21, 'inter-regular.ttf', 72.0, 7.199999809265137), 'inter-regular.ttf', (float) i8 + 27.0, f16 + 12.699999809265137, 7.199999809265137, 1);
        o22 = java/lang/Integer.toString(dusk/gifts/PackLoot.sidebarCount(dev/sober/gui/PanelScreen.count(o15), o15));
        f23 = dev/sober/gui/PanelScreen.width(o22, 'inter-regular.ttf', 6.599999904632568);
        this.text(class_332, o22, 'inter-regular.ttf', (float) i8 + 122 - 9.0 - f23, f16 + 12.699999809265137, 6.599999904632568, dev/sober/gui/MenuKit.lerp(-1712591883, -419430401, f20));
        this.hit('cat', (float) i8, f16, 122.0, 19.0, o15);
        i14 += 1;
        goto L337;
          L711:
        i14 = i5 + i6 - 34;
        if (Float.compare((float) i14, f9 + (float) dev/sober/gui/PanelScreen.SIDEBAR.length * f10 + 6.0) <= 0) goto L795;
        class_332.method_25294(i4 + 12, i14 - 6, i4 + 138 - 12, i14 - 5, this.c(654311423));
        this.drawProfile(class_332, i4 + 12, i14 + 3, 118, 18);
          L795:
        return;
    }
    
    private void sober$originalList(class_332 class_332, int int, int int2) {
            // stack=8 locals=13 len=224
        i4 = this.wx + 160;
        i5 = this.ww - 160 - 14;
        if (this.search.isEmpty() != 0) goto L45;
        goto L66;
          L45:
        if (dev/sober/gui/PanelScreen.category != dev/sober/module/Category.MOVEMENT) goto L60;
        goto L66;
          L60:
          L66:
        o6 = dev/sober/gui/PanelScreen.category.title;
        this.text(class_332, dev/sober/gui/PanelScreen.fit(o6, 'inter-bold.ttf', (float) i5 - 70, 12.0), 'inter-bold.ttf', (float) i4, (float) this.wy + 63.0, 12.0, 1);
        o7 = this.modules();
        i8 = 0;
        o9 = o7.iterator();
          L125:
        if (o9.hasNext() == 0) goto L161;
        o10 = ((dev/sober/module/Module) o9.next());
        if (o10.isActive() == 0) goto L158;
        i8 += 1;
          L158:
        goto L125;
          L161:
        if (o7.size() != 1) goto L187;
        goto L190;
          L187:
          L190:
        o9 = [lambda: makeConcatWithConstants(o7.size(), ' module', ' modules')];
        this.text(class_332, o9, 'inter-regular.ttf', (float) i4 + i5 - dev/sober/gui/PanelScreen.width(o9, 'inter-regular.ttf', 5.599999904632568), (float) this.wy + 62.0, 5.599999904632568, -1712591883);
        if (this.selected != null) goto L249;
        goto L263;
          L249:
          L263:
        o10 = java/lang/Math.round((float) i5 * 0.5400000214576721 - 6.0);
        if (this.selected == null) goto L284;
        if (o10 >= 210) goto L284;
        goto L285;
          L284:
          L285:
        i11 = 0;
        if (i11 == 0) goto L295;
        o10 = 0;
          L295:
        this.gridX = i4;
        this.gridY = this.wy + 70;
        this.gridW = o10;
        this.gridH = this.wy + this.wh - 14 - this.gridY;
        if (dev/sober/gui/PanelScreen.category != dev/sober/module/Category.MOVEMENT) goto L368;
        if (dev/sober/gui/PanelScreen.acUnlocked != 0) goto L368;
        if (this.search.isEmpty() == 0) goto L368;
        goto L369;
          L368:
          L369:
        i12 = 0;
        if (i12 == 0) goto L390;
        this.drawLock(class_332, i4, i5, int, int2);
        goto L474;
          L390:
        if (i11 == 0) goto L422;
        this.content = 0.0f;
        this.drawDrawer(class_332, i4, this.gridY, i5, this.gridH, int, int2);
        goto L431;
          L422:
        this.drawGrid(class_332, o7, int, int2);
          L431:
        if (this.selected == null) goto L474;
        if (i11 != 0) goto L474;
        this.drawDrawer(class_332, i4 + o10 + 10, this.gridY, i5 - o10 - 10, this.gridH, int, int2);
          L474:
        return;
    }
    
    private void drawProfile(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=8 locals=10 len=134
        if (this.field_22787.field_1724 == null) goto L49;
        dev/sober/gui/Avatars.draw(class_332, this.field_22787.field_1724.method_52814(), int, int2, int4);
        dev/sober/gui/Smooth.outline(class_332, int, int2, int4, int4, 5, this.c(452984831));
        goto L94;
          L49:
        dev/sober/gui/Smooth.rect(class_332, int, int2, int4, int4, int4 / 2, this.c(1551399040));
        dev/sober/gui/Icons.draw(class_332, dev/sober/gui/Icons$Icon.PERSON, int + 6, int2 + 6, int4 - 12, this.c(1));
          L94:
        if (this.field_22787.method_1548() != null) goto L110;
        goto L120;
          L110:
          L120:
        o6 = this.field_22787.method_1548().method_1676();
        this.text(class_332, dev/sober/gui/PanelScreen.fit(o6, 'inter-bold.ttf', (float) int3 - int4 - 10, 7.0), 'inter-bold.ttf', (float) int + int4 + 7, (float) int2 + 9.5, 7.0, 1);
        o7 = 'Default';
        i8 = dev/sober/gui/ConfigPanel.active();
        if (i8 < 0) goto L205;
        o9 = dev/sober/gui/ConfigPanel.title(i8);
        if (o9 == null) goto L205;
        if (o9.isBlank() != 0) goto L205;
        o7 = o9;
          L205:
        goto L210;
        i8 = 'Player';
          L210:
        this.text(class_332, dev/sober/gui/PanelScreen.fit([lambda: makeConcatWithConstants(o7)], 'inter-regular.ttf', (float) int3 - int4 - 10, 5.800000190734863), 'inter-regular.ttf', (float) int + int4 + 7, (float) int2 + 18.5, 5.800000190734863, -1712591883);
        return;
    }
    
    private List modules() {
            // stack=2 locals=5 len=47
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        o2 = this.search.toLowerCase(java/util/Locale.ROOT).trim();
        o3 = dev/sober/SoberClient.MODULES.all().iterator();
          L34:
        if (o3.hasNext() == 0) goto L110;
        o4 = ((dev/sober/module/Module) o3.next());
        if (o2.isEmpty() != 0) goto L89;
        if (o4.name.toLowerCase(java/util/Locale.ROOT).contains(o2) == 0) goto L107;
        o1.add(o4);
        goto L107;
          L89:
        if (dusk/bridge/Addons.belongs(o4, dev/sober/gui/PanelScreen.category) == 0) goto L107;
        o1.add(o4);
          L107:
        goto L34;
          L110:
        return o1;
    }
    
    private static int count(Category category) {
            // stack=2 locals=4 len=21
        i1 = 0;
        o2 = dev/sober/SoberClient.MODULES.all().iterator();
          L14:
        if (o2.hasNext() == 0) goto L47;
        o3 = ((dev/sober/module/Module) o2.next());
        if (dusk/bridge/Addons.belongs(o3, category) == 0) goto L44;
        i1 += 1;
          L44:
        goto L14;
          L47:
        return i1;
    }
    
    private void drawGrid(class_332 class_332, List list, int int, int int2) {
            // stack=10 locals=17 len=452
        o5 = [lambda: makeConcatWithConstants(java/lang/String.valueOf(dev/sober/gui/PanelScreen.category), this.search)];
        if (o5.equals(this.listKey) != 0) goto L42;
        this.listKey = o5;
        this.listTime = java/lang/System.nanoTime();
          L42:
        f6 = (float) java/lang/System.nanoTime() - this.listTime / 1000000000.0;
        this.content = (float) dev/sober/gui/Drift.rows(list.size(), this.gridW) * 32;
        this.view = (float) this.gridH;
        this.scrollTarget = java/lang/Math.max(0.0f, java/lang/Math.min(this.scrollTarget, java/lang/Math.max(0.0f, this.content - this.view)));
        this.scroll = dev/sober/gui/MenuKit.approach(this.scroll, this.scrollTarget, 10.0, this.delta);
        if (list.isEmpty() == 0) goto L248;
        o7 = 'No Results';
        this.text(class_332, o7, 'inter-bold.ttf', (float) this.gridX + (float) this.gridW - dev/sober/gui/PanelScreen.width(o7, 'inter-bold.ttf', 9.0) / 2.0f, (float) this.gridY + 40, 9.0, 1);
        o8 = 'Check the spelling or try a new search.';
        this.text(class_332, o8, 'inter-regular.ttf', (float) this.gridX + (float) this.gridW - dev/sober/gui/PanelScreen.width(o8, 'inter-regular.ttf', 6.599999904632568) / 2.0f, (float) this.gridY + 52, 6.599999904632568, -1712591883);
        return;
          L248:
        o7 = java/lang/Math.round(java/lang/Math.min((float) this.gridH, this.content));
        dev/sober/gui/Smooth.rect(class_332, this.gridX, this.gridY, this.gridW, o7, 12, this.c(0));
        dev/sober/gui/Smooth.rect(class_332, this.gridX, this.gridY, this.gridW, o7, 12, this.c(0));
        this.rim(class_332, this.gridX, this.gridY, this.gridW, o7, 12);
        if (int < this.gridX) goto L386;
        if (int >= this.gridX + this.gridW) goto L386;
        if (int2 < this.gridY) goto L386;
        if (int2 >= this.gridY + o7) goto L386;
        goto L387;
          L386:
          L387:
        o8 = 0;
        class_332.method_44379(this.gridX, this.gridY, this.gridX + this.gridW, this.gridY + o7);
        i9 = 0;
          L420:
        if (i9 >= list.size()) goto L755;
        o10 = ((dev/sober/module/Module) list.get(i9));
        f11 = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, f6 - (float) i9 * 0.019999999552965164 / 0.30000001192092896));
        f11 = 1.0f - 1.0f - f11 * 1.0f - f11 * 1.0f - f11;
        f12 = (float) this.gridY + dev/sober/gui/Drift.row(i9, this.gridW) * 32 - this.scroll + 1.0f - f11 * 6.0;
        if (Float.compare(f12 + 32.0, (float) this.gridY) < 0) goto L749;
        if (Float.compare(f12, (float) this.gridY + o7) <= 0) goto L552;
        goto L749;
          L552:
        if (o8 == 0) goto L583;
        if (Float.compare((float) int2, f12) < 0) goto L583;
        if (Float.compare((float) int2, f12 + 32.0) >= 0) goto L583;
        goto L584;
          L583:
          L584:
        i13 = dev/sober/gui/Drift.hover(0, int, i9, this.gridX, this.gridW);
        f14 = this.alpha;
        this.alpha = f14 * f11;
        if (i9 != list.size() - 1) goto L662;
        goto L663;
          L662:
          L663:
        class_332.drawCard(o10, (float) dev/sober/gui/Drift.left(this.gridX, i9, this.gridW), f12, (float) dev/sober/gui/Drift.width(this.gridW), i13, 1, 0);
        this.alpha = f14;
        f15 = java/lang/Math.max(f12, (float) this.gridY);
        f16 = java/lang/Math.min(f12 + 32.0, (float) this.gridY + o7);
        if (Float.compare(f16, f15) <= 0) goto L749;
        this.hit('card', (float) dev/sober/gui/Drift.left(this.gridX, i9, this.gridW), f15, (float) dev/sober/gui/Drift.width(this.gridW), f16 - f15, o10);
          L749:
        i9 += 1;
        goto L420;
          L755:
        class_332.method_44380();
        if (Float.compare(this.content, this.view + 1.0f) <= 0) goto L872;
        i9 = (float) o7 - 12.0;
        o10 = java/lang/Math.max(18.0, i9 * this.view / this.content);
        f11 = (float) this.gridY + 6.0 + i9 - o10 * this.scroll / java/lang/Math.max(1.0f, this.content - this.view);
        dev/sober/gui/Smooth.rect(class_332, this.gridX + this.gridW - 4, java/lang/Math.round(f11), 2, java/lang/Math.round(o10), 1, this.c(1509949439));
          L872:
        return;
    }
    
    private void drawCard(class_332 class_332, Module module, float float, float float2, float float3, boolean boolean, boolean boolean2) {
            // stack=15 locals=24 len=370
        boolean2 = 1;
        float2 = float2 + 4.0;
        f8 = this.anim('card', module, boolean, 12.0);
        f9 = this.anim('on', module, module.isActive(), 10.0);
        if (module != this.selected) goto L57;
        goto L58;
          L57:
          L58:
        f10 = java/lang/Math.max(1.0f, 0.0f);
        dev/sober/gui/Silver.card(class_332, float, float2, float3, f10, f9, this.alpha);
        if (Float.compare(f10, 0.009999999776482582) <= 0) goto L137;
        class_332.method_25294(java/lang/Math.round(float), java/lang/Math.round(float2), java/lang/Math.round(float + float3), java/lang/Math.round(float2 + 24.0), this.c(dev/sober/gui/MenuKit.withAlpha(16777215, java/lang/Math.round(0.0 * f10))));
          L137:
        if (boolean2 != 0) goto L188;
        class_332.method_25294(java/lang/Math.round(float + 33.0), java/lang/Math.round(float2 + 24.0) - 1, java/lang/Math.round(float + float3), java/lang/Math.round(float2 + 24.0), this.c(704643071));
          L188:
        f11 = float + float3 - 12.0 - 24.0;
        this.toggle(class_332, f11, float2 + 5.0, f9);
        i12 = dev/sober/gui/PanelScreen.hasSettings(module);
        f13 = f11 - 8.0;
        if (i12 == 0) goto L270;
        this.chevron(class_332, f11 - 10.0, float2 + 12.0, dev/sober/gui/MenuKit.lerp(1307306997, -1712591883, f10));
        f13 = f11 - 18.0;
          L270:
        i14 = 15;
        i15 = java/lang/Math.round(float + 10.0);
        i16 = java/lang/Math.round(float2 + (float) 24 - i14 / 2.0f);
        o17 = dev/sober/gui/ModuleIcons.of(module);
        if (o17 == null) goto L394;
        o18 = class_332.method_51448();
        o18.pushMatrix();
        o18.translate((float) i15, (float) i16);
        o18.scale((float) i14 / 64.0, (float) i14 / 64.0);
        class_332.method_25293(net/minecraft/class_10799.field_56883, o17, 0, 0, 0.0f, 0.0f, 64, 64, 64, 64, 64, 64, this.c(1));
        o18.popMatrix();
        goto L440;
          L394:
        dev/sober/gui/Smooth.rect(class_332, i15, i16, i14, i14, 4, this.c(-14803424));
        dev/sober/gui/Icons.draw(class_332, dev/sober/gui/MenuKit.icon(module), i15 + 3, i16 + 3, i14 - 6, this.c(1));
          L440:
        o18 = float + 10.0 + (float) i14 + 8.0;
        o19 = dev/sober/gui/PanelScreen.fit(dev/sober/gui/Theme.label(module.name), 'inter-regular.ttf', java/lang/Math.max(20.0, f13 - o18 - 22.0), 6.800000190734863);
        this.text(class_332, o19, 'inter-regular.ttf', o18, float2 + 10.600000381469727, 6.800000190734863, 1);
        if (module != this.binding) goto L520;
        goto L521;
          L520:
          L521:
        i20 = 0;
        if (i20 != 0) goto L535;
        if (module.getKey() < 0) goto L693;
          L535:
        if (i20 == 0) goto L546;
        goto L559;
          L546:
          L559:
        o21 = dev/sober/gui/MenuKit.keyName(module.getKey()).toUpperCase(java/util/Locale.ROOT);
        f22 = java/lang/Math.max(10.0, dev/sober/gui/PanelScreen.width(o21, 'inter-bold.ttf', 4.800000190734863) + 7.0);
        f23 = o18 + dev/sober/gui/PanelScreen.width(o19, 'inter-regular.ttf', 6.800000190734863) + 5.0;
        if (Float.compare(f23 + f22, f13) >= 0) goto L693;
        if (i20 == 0) goto L648;
        goto L650;
          L648:
          L650:
        dev/sober/gui/Smooth.rect(java/lang/Math.round(f23), java/lang/Math.round(float2 + 3.5), java/lang/Math.round(f22), 9, 4, this, dev/sober/gui/Theme.accent().c(1551399040));
        this.text(class_332, o21, 'inter-bold.ttf', f23 + f22 - dev/sober/gui/PanelScreen.width(o21, 'inter-bold.ttf', 4.800000190734863) / 2.0f, float2 + 10.0, 4.800000190734863, 1);
          L693:
        o21 = dev/sober/gui/PanelScreen.fit(module.description, 'inter-regular.ttf', f13 - o18, 5.199999809265137);
        if (o21.isEmpty() != 0) goto L742;
        this.text(class_332, o21, 'inter-regular.ttf', o18, float2 + 18.799999237060547, 5.199999809265137, -1712591883);
          L742:
        return;
    }
    
    private void drawDrawer(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=10 locals=12 len=188
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, 14, this.c(452984831));
        this.rim(class_332, int, int2, int3, int4, 14);
        o8 = 'Done';
        f9 = dev/sober/gui/PanelScreen.width(o8, 'inter-bold.ttf', 7.400000095367432);
        f10 = (float) int + int3 - 12 - f9;
        if (Float.compare((float) int5, f10 - 6.0) < 0) goto L113;
        if (Float.compare((float) int5, f10 + f9 + 6.0) >= 0) goto L113;
        if (int6 < int2 + 6) goto L113;
        if (int6 >= int2 + 24) goto L113;
        goto L114;
          L113:
          L114:
        i11 = 0;
        if (i11 == 0) goto L144;
        goto L147;
          L144:
          L147:
        class_332.text(o8, 'inter-bold.ttf', f10, (float) int2 + 18.0, 7.400000095367432, -10833665, dev/sober/gui/Theme.accent());
        this.hit('drawerClose', f10 - 6.0, (float) int2 + 6, f9 + 12.0, 18.0, null);
        this.text(class_332, dev/sober/gui/PanelScreen.fit(dev/sober/gui/Theme.label(this.selected.name), 'inter-bold.ttf', f10 - (float) int - 24.0, 9.0), 'inter-bold.ttf', (float) int + 12, (float) int2 + 18.0, 9.0, 1);
        this.text(class_332, dev/sober/gui/PanelScreen.fit(this.selected.description, 'inter-regular.ttf', (float) int3 - 24, 6.0), 'inter-regular.ttf', (float) int + 12, (float) int2 + 30.0, 6.0, -1712591883);
        class_332.method_25294(int + 12, int2 + 37, int + int3 - 12, int2 + 38, this.c(704643071));
        this.pane.render(class_332, int + 8, int2 + 44, int3 - 16, int4 - 50, int5, int6, this.alpha, this.delta);
        return;
    }
    
    private void drawLock(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=15 locals=20 len=276
        f6 = (float) int + (float) int2 / 2.0f;
        f7 = (float) this.gridY + java/lang/Math.max(16.0, (float) this.gridH * 0.2199999988079071);
        this.lock(class_332, f6, f7, 13.0, -723723);
        o8 = 'AC Off';
        this.text(class_332, o8, 'geist-semibold.ttf', f6 - dev/sober/gui/PanelScreen.width(o8, 'geist-semibold.ttf', 10.0) / 2.0f, f7 + 26.0, 10.0, -723723);
        /* new java/lang/String[] */
        new array[0] = 'Anticheats can easily spot these modules.';
        new array[1] = 'Only use them on servers where the anticheat is off.';
        o9 = new array;
        i10 = 0;
          L111:
        if (i10 >= o9.length) goto L176;
        this.text(class_332, o9[i10], 'geist-medium.ttf', f6 - dev/sober/gui/PanelScreen.width(o9[i10], 'geist-medium.ttf', 6.800000190734863) / 2.0f, f7 + 42.0 + (float) i10 * 11, 6.800000190734863, -7434602);
        i10 += 1;
        goto L111;
          L176:
        i10 = 96.0;
        f11 = 20.0;
        f12 = f7 + 70.0;
        f13 = 8.0;
        f14 = f6 - i10 - f13 / 2.0f;
        f15 = f6 + f13 / 2.0f;
        if (Float.compare((float) int3, f14) < 0) goto L266;
        if (Float.compare((float) int3, f14 + i10) >= 0) goto L266;
        if (Float.compare((float) int4, f12) < 0) goto L266;
        if (Float.compare((float) int4, f12 + f11) >= 0) goto L266;
        goto L267;
          L266:
          L267:
        i16 = 0;
        if (Float.compare((float) int3, f15) < 0) goto L315;
        if (Float.compare((float) int3, f15 + i10) >= 0) goto L315;
        if (Float.compare((float) int4, f12) < 0) goto L315;
        if (Float.compare((float) int4, f12 + f11) >= 0) goto L315;
        goto L316;
          L315:
          L316:
        i17 = 0;
        this.soft(class_332, java/lang/Math.round(f14), java/lang/Math.round(f12), java/lang/Math.round(i10), java/lang/Math.round(f11), 7, this.anim('lockCancel', this, i16, 8.0));
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(f15), java/lang/Math.round(f12), java/lang/Math.round(i10), java/lang/Math.round(f11), 7, this.c(dev/sober/gui/MenuKit.lerp(dev/sober/gui/Theme.accent(), 1, 0.25 * this.anim('lockOpen', this, i17, 8.0))));
        o18 = 'Cancel';
        o19 = 'Show modules';
        this.text(class_332, o18, 'geist-semibold.ttf', f14 + i10 - dev/sober/gui/PanelScreen.width(o18, 'geist-semibold.ttf', 7.199999809265137) / 2.0f, f12 + 13.199999809265137, 7.199999809265137, -723723);
        this.text(class_332, o19, 'geist-semibold.ttf', f15 + i10 - dev/sober/gui/PanelScreen.width(o19, 'geist-semibold.ttf', 7.199999809265137) / 2.0f, f12 + 13.199999809265137, 7.199999809265137, 1);
        this.hit('lockCancel', f14, f12, i10, f11, null);
        this.hit('lockOpen', f15, f12, i10, f11, null);
        return;
    }
    
    private void drawTabSettings(class_332 class_332, int int, int int2) {
            // stack=10 locals=12 len=141
        o4 = dev/sober/gui/PanelScreen.tabModule(dev/sober/gui/PanelScreen.tab);
        if (o4 == null) goto L324;
        i5 = java/lang/Math.min(this.ww - 60, 460);
        i6 = this.wx + this.ww - i5 / 2;
        i7 = this.wy + 48;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        goto L99;
        goto L99;
          L96:
          L99:
        o8 = 'Themes';
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        goto L147;
        goto L147;
          L144:
          L147:
        o9 = 'Choose a theme.';
        this.text(class_332, o8, 'inter-bold.ttf', (float) i6, (float) i7 + 18.0, 15.0, 1);
        this.text(class_332, dev/sober/gui/PanelScreen.fit(o9, 'inter-regular.ttf', (float) i5, 6.400000095367432), 'inter-regular.ttf', (float) i6, (float) i7 + 30.0, 6.400000095367432, -1712591883);
        i10 = i7 + 37;
        i11 = this.wy + this.wh - 14 - i10;
        dev/sober/gui/Smooth.rect(class_332, i6, i10, i5, i11, 14, this.c(1025252382));
        dev/sober/gui/Smooth.rect(class_332, i6, i10, i5, i11, 14, this.c(268435455));
        this.rim(class_332, i6, i10, i5, i11, 14);
        this.pane.render(class_332, i6 + 8, i10 + 8, i5 - 16, i11 - 16, int, int2, this.alpha, this.delta);
          L324:
        return;
    }
    
    private PanelScreen$Hit hitAt(double double, double double2) {
            // stack=5 locals=6 len=27
        i5 = this.hits.size() - 1;
          L13:
        if (i5 < 0) goto L61;
        if (((dev/sober/gui/PanelScreen$Hit) this.hits.get(i5)).contains(double, double2) == 0) goto L55;
        return ((dev/sober/gui/PanelScreen$Hit) this.hits.get(i5));
          L55:
        i5 += 255;
        goto L13;
          L61:
        return null;
    }
    
     boolean method_25402(class_11909 class_11909, boolean boolean) {
            // stack=7 locals=12 len=255
        if (dusk/gifts/Packs.press(this, class_11909) == 0) goto L10;
        return 1;
          L10:
        if (this.closing == 0) goto L19;
        return 1;
          L19:
        d3 = class_11909.comp_4798() / (double) this.z;
        d5 = class_11909.comp_4799() / (double) this.z;
        i7 = class_11909.method_74245();
        if (i7 != 0) goto L97;
        if (this.overGrip(d3, d5) == 0) goto L97;
        this.resizing = 1;
        this.resizeX = d3;
        this.resizeY = d5;
        this.resizeW = this.ww;
        this.resizeH = this.wh;
        return 1;
          L97:
        if (this.binding == null) goto L111;
        this.binding = null;
        return 1;
          L111:
        if (dev/sober/gui/PanelScreen.tab == dev/sober/gui/PanelScreen$Tab.MODULES) goto L129;
        if (dev/sober/gui/PanelScreen.tab != dev/sober/gui/PanelScreen$Tab.SKINS) goto L136;
          L129:
        if (this.selected == null) goto L140;
          L136:
        goto L141;
          L140:
          L141:
        i8 = 0;
        if (i8 == 0) goto L166;
        if (this.pane.click(d3, d5, i7, boolean) == 0) goto L166;
        return 1;
          L166:
        o9 = this.hitAt(d3, d5);
        if (o9 != null) goto L204;
        if (dev/sober/gui/PanelScreen.tab != dev/sober/gui/PanelScreen$Tab.SKINS) goto L202;
        this.skins.click(d3, d5, i7);
          L202:
        return 1;
          L204:
        o10 = o9.kind();
        i11 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o10.equals('tab') == 0) goto L427;
        i11 = 0;
        goto L427;
        if (o10.equals('close') == 0) goto L427;
        i11 = 1;
        goto L427;
        if (o10.equals('style') == 0) goto L427;
        i11 = 2;
        goto L427;
        if (o10.equals('cat') == 0) goto L427;
        i11 = 3;
        goto L427;
        if (o10.equals('card') == 0) goto L427;
        i11 = 4;
        goto L427;
        if (o10.equals('drawerClose') == 0) goto L427;
        i11 = 5;
        goto L427;
        if (o10.equals('lockCancel') == 0) goto L427;
        i11 = 6;
        goto L427;
        if (o10.equals('lockOpen') == 0) goto L427;
        i11 = 7;
          L427:
        switch (i11) {
          // (switch bodies unparsed)
        }
          L476:
        if (o9.target() == dev/sober/gui/PanelScreen.tab) goto L499;
        this.switchTab(((dev/sober/gui/PanelScreen$Tab) o9.target()));
          L499:
        dev/sober/gui/UiSounds.click();
        goto L672;
          L505:
        this.method_25419();
        goto L672;
          L512:
        dev/sober/gui/PanelScreen.options().style.set(dev/sober/gui/MenuOptions$Style.Dropdown);
        dev/sober/SoberClient.CONFIG.save();
        dev/sober/gui/UiSounds.click();
        this.pane.commit();
        new dev/sober/gui/DropdownScreen();
        this.field_22787.method_1507(new dev/sober/gui/DropdownScreen());
        goto L672;
          L557:
        dev/sober/gui/PanelScreen.category = dusk/gifts/PackLoot.choose(((dev/sober/module/Category) o9.target()), this, dev/sober/gui/PanelScreen.category);
        this.search = '';
        this.selected = null;
        this.pane.show(null);
        this.scrollTarget = 0.0f;
        this.scroll = 0.0f;
        dev/sober/gui/UiSounds.click();
        goto L672;
          L610:
        this.clickCard(((dev/sober/module/Module) o9.target()), i7);
        goto L672;
          L627:
        this.selected = null;
        this.pane.show(null);
        dev/sober/gui/UiSounds.click();
        goto L672;
          L646:
        dev/sober/gui/PanelScreen.category = dusk/gifts/PackLoot.choose(dev/sober/module/Category.BASE_FINDING, this, dev/sober/gui/PanelScreen.category);
        dev/sober/gui/UiSounds.click();
        goto L672;
          L665:
        dev/sober/gui/PanelScreen.acUnlocked = 1;
        dev/sober/gui/UiSounds.click();
          L672:
        return 1;
    }
    
    private void clickCard(Module module, int int) {
            // stack=3 locals=3 len=45
        if (int != 2) goto L27;
        if (module.bindable() == 0) goto L17;
        goto L18;
          L17:
          L18:
        module.binding = null;
        dev/sober/gui/UiSounds.click();
        goto L94;
          L27:
        if (int == 1) goto L63;
        if (dev/sober/gui/MenuKit.opensMenu(module) != 0) goto L63;
        module.toggle();
        dev/sober/gui/MenuKit.touch(module);
        dev/sober/gui/UiSounds.moduleToggle(module.isActive());
        dev/sober/SoberClient.CONFIG.save();
        goto L94;
          L63:
        if (this.selected != module) goto L76;
        goto L77;
          L76:
          L77:
        null.selected = module;
        this.pane.show(this.selected);
        dev/sober/gui/UiSounds.click();
          L94:
        return;
    }
    
     boolean method_25403(class_11909 class_11909, double double, double double2) {
            // stack=7 locals=12 len=126
        if (this.resizing == 0) goto L163;
        d6 = class_11909.comp_4798() / (double) this.z;
        d8 = class_11909.comp_4799() / (double) this.z;
        i10 = (int) java/lang/Math.round((double) this.resizeW + d6 - this.resizeX * 2.0);
        i11 = (int) java/lang/Math.round((double) this.resizeH + d8 - this.resizeY * 2.0);
        dev/sober/gui/PanelScreen.options().panelWidth.set(java/lang/Integer.valueOf(java/lang/Math.round((float) java/lang/Math.clamp((long) i10, 380, this.vw - 8) * 100.0 / (float) this.vw)));
        dev/sober/gui/PanelScreen.options().panelHeight.set(java/lang/Integer.valueOf(java/lang/Math.round((float) java/lang/Math.clamp((long) i11, 250, this.vh - 8) * 100.0 / (float) this.vh)));
        return 1;
          L163:
        if (dev/sober/gui/PanelScreen.tab != dev/sober/gui/PanelScreen$Tab.SKINS) goto L196;
        if (this.skins.drag(class_11909.comp_4798() / (double) this.z) == 0) goto L196;
        goto L242;
          L196:
        if (this.pane.drag(class_11909.comp_4798() / (double) this.z, class_11909.comp_4799() / (double) this.z) != 0) goto L237;
        if (this.method_25403(class_11909, double, double2) == 0) goto L241;
          L237:
        goto L242;
          L241:
          L242:
        return 0;
    }
    
     boolean method_25406(class_11909 class_11909) {
            // stack=2 locals=2 len=26
        if (this.resizing == 0) goto L20;
        this.resizing = 0;
        dev/sober/SoberClient.CONFIG.save();
        return 1;
          L20:
        this.skins.release();
        if (this.pane.release() != 0) goto L46;
        if (this.method_25406(class_11909) == 0) goto L50;
          L46:
        goto L51;
          L50:
          L51:
        return 0;
    }
    
     boolean method_25401(double double, double double2, double double3, double double4) {
            // stack=9 locals=11 len=163
        if (net/minecraft/class_3675.method_15987(this.field_22787.method_22683(), 341) != 0) goto L32;
        if (net/minecraft/class_3675.method_15987(this.field_22787.method_22683(), 345) == 0) goto L36;
          L32:
        goto L37;
          L36:
          L37:
        i9 = 0;
        i10 = net/minecraft/class_3675.method_15987(this.field_22787.method_22683(), 340);
        if (dev/sober/gui/PanelScreen.tab != dev/sober/gui/PanelScreen$Tab.SKINS) goto L74;
        this.skins.scroll(double4);
        return 1;
          L74:
        if (dev/sober/gui/PanelScreen.tab != dev/sober/gui/PanelScreen$Tab.MODULES) goto L90;
        if (this.selected == null) goto L126;
          L90:
        double = double / (double) this.z;
        double2 = double2 / (double) this.z;
        if (this.pane.scroll(double2 / (double) this.z, this.pane, double4, i9, i10) == 0) goto L126;
        return 1;
          L126:
        if (i9 == 0) goto L188;
        if (Double.compare(double4, 0.0) == 0) goto L188;
        if (Double.compare(double4, 0.0) <= 0) goto L171;
        goto L173;
          L171:
          L173:
        ((java/lang/Integer) dev/sober/gui/PanelScreen.options().panelScale.get()).intValue().set(java/lang/Integer.valueOf(10 + -10));
        dev/sober/SoberClient.CONFIG.save();
        return 1;
          L188:
        if (dev/sober/gui/PanelScreen.tab != dev/sober/gui/PanelScreen$Tab.MODULES) goto L330;
        if (Double.compare(dev/sober/gui/Silver.coord(double, this.selected, this.z), (double) this.gridX) < 0) goto L330;
        if (Double.compare(dev/sober/gui/Silver.coord(double, this.selected, this.z), (double) this.gridX + this.gridW + 6) >= 0) goto L330;
        if (Double.compare(dev/sober/gui/Silver.coord(double2, this.selected, this.z), (double) this.gridY) < 0) goto L330;
        if (Double.compare(dev/sober/gui/Silver.coord(double2, this.selected, this.z), (double) this.gridY + this.gridH) >= 0) goto L330;
        this.scrollTarget = java/lang/Math.max(0.0f, java/lang/Math.min(java/lang/Math.max(0.0f, this.content - this.view), this.scrollTarget - (float) double4 * 32.0));
          L330:
        return 1;
    }
    
     boolean method_25404(class_11908 class_11908) {
            // stack=5 locals=3 len=146
        if (this.closing == 0) goto L9;
        return 1;
          L9:
        i2 = class_11908.comp_4795();
        if (this.binding != null) goto L228;
        if (dev/sober/gui/PanelScreen.tab != dev/sober/gui/PanelScreen$Tab.SKINS) goto L72;
        if (this.skins.key(i2) == 0) goto L43;
        return 1;
          L43:
        if (i2 == 256) goto L66;
        if (i2 == dev/sober/gui/PanelScreen.options().getKey()) goto L66;
        return this.method_25404(class_11908);
          L66:
        this.method_25419();
        return 1;
          L72:
        if (this.pane.key(class_11908) == 0) goto L85;
        return 1;
          L85:
        if (i2 != 259) goto L131;
        if (this.search.isEmpty() != 0) goto L131;
        this.search = this.search.substring(0, this.search.length() - 1);
        dev/sober/gui/UiSounds.key(0.699999988079071);
        return 1;
          L131:
        if (i2 != 256) goto L186;
        if (this.search.isEmpty() != 0) goto L157;
        this.search = '';
        goto L184;
          L157:
        if (this.selected == null) goto L180;
        this.selected = null;
        this.pane.show(null);
        goto L184;
          L180:
        this.method_25419();
          L184:
        return 1;
          L186:
        if (i2 != dev/sober/gui/PanelScreen.options().getKey()) goto L222;
        if (this.search.isEmpty() == 0) goto L222;
        if (this.pane.typing() != 0) goto L222;
        this.method_25419();
        return 1;
          L222:
        return this.method_25404(class_11908);
          L228:
        if (i2 == 256) goto L257;
        if (i2 == 259) goto L257;
        if (i2 == 261) goto L257;
        goto L258;
          L257:
          L258:
        i2.setKey(1);
        if (this.binding.getKey() < 0) goto L275;
        goto L276;
          L275:
          L276:
        dev/sober/gui/UiSounds.keybind(0);
        this.binding = null;
        this.swallowUntil = java/lang/System.currentTimeMillis() + 150;
        dev/sober/SoberClient.CONFIG.save();
        return 1;
    }
    
     boolean method_25400(class_11905 class_11905) {
            // stack=4 locals=3 len=80
        if (this.closing != 0) goto L157;
        if (class_11905.method_74227() == 0) goto L157;
        // lcmp java/lang/System.currentTimeMillis() <=> this.swallowUntil
        if (cmp >= 0) goto L32;
        this.swallowUntil = 0L;
        return 1;
          L32:
        if (dev/sober/gui/PanelScreen.tab != dev/sober/gui/PanelScreen$Tab.SKINS) goto L54;
        this.skins.typed(class_11905.method_74226());
        return 1;
          L54:
        if (this.pane.typed(class_11905) == 0) goto L67;
        return 1;
          L67:
        if (dev/sober/gui/PanelScreen.tab == dev/sober/gui/PanelScreen$Tab.MODULES) goto L78;
        return 1;
          L78:
        o2 = class_11905.method_74226();
        if (this.search.isEmpty() == 0) goto L102;
        if (o2.isBlank() == 0) goto L102;
        return 1;
          L102:
        if (this.search.length() >= 40) goto L155;
        this.search = [lambda: makeConcatWithConstants(this.search, o2)];
        this.selected = null;
        this.pane.show(null);
        this.scrollTarget = 0.0f;
        this.scroll = 0.0f;
        dev/sober/gui/UiSounds.key(1.0f);
          L155:
        return 1;
          L157:
        return 1;
    }
    
    static void <clinit>() {
            // stack=17 locals=0 len=69
        new dev/sober/gui/ExactImage('textures/brand/lockup.png');
        dev/sober/gui/PanelScreen.WORDMARK = new dev/sober/gui/ExactImage('textures/brand/lockup.png');
        /* new dev/sober/module/Category[] */
        new array[0] = dev/sober/module/Category.COMBAT;
        new array[1] = dev/sober/module/Category.MOVEMENT;
        new array[2] = dev/sober/module/Category.BASE_FINDING;
        new array[3] = dev/sober/module/Category.DONUT;
        new array[4] = dev/sober/module/Category.VISUALS;
        new array[5] = dev/sober/module/Category.EMODES;
        new array[6] = dev/sober/module/Category.CLIENT;
        new array[7] = dev/sober/module/Category.PACKS;
        dev/sober/gui/PanelScreen.SIDEBAR = new array;
        new dev/sober/gui/SettingsPane$Palette(1, 1, -1712591883, 1307306997, 536870911, 872415231, 654311423, 1207959551, 1551399040, 352321535, 1, 1551399040, -13318311, 0, -16087809);
        dev/sober/gui/PanelScreen.PALETTE = new dev/sober/gui/SettingsPane$Palette(1, 1, -1712591883, 1307306997, 536870911, 872415231, 654311423, 1207959551, 1551399040, 352321535, 1, 1551399040, -13318311, 0, -16087809);
        dev/sober/gui/PanelScreen.tab = dev/sober/gui/PanelScreen$Tab.MODULES;
        dev/sober/gui/PanelScreen.category = dev/sober/module/Category.VISUALS;
        new dev/sober/gui/ExactImage('textures/brand/sc_mark.png');
        dev/sober/gui/PanelScreen.MARK = new dev/sober/gui/ExactImage('textures/brand/sc_mark.png');
        return;
    }
    
    private static Icons$Icon sidebarIcon(Category category) {
            // stack=2 locals=1 len=8
        if (category != dev/sober/module/Category.PACKS) goto L11;
        return dev/sober/gui/Icons$Icon.CUBE;
          L11:
        return dev/sober/gui/MenuKit.icon(category);
    }
    
    private void drawModules(class_332 class_332, int int, int int2) {
            // stack=8 locals=4 len=35
        if (dev/sober/gui/PanelScreen.category != dev/sober/module/Category.PACKS) goto L58;
        if (this.search.isEmpty() == 0) goto L58;
        dusk/gifts/Packs.draw(this, class_332, this.wx + 160, this.wy + 47, this.ww - 174, this.wh - 59, int, int2);
        return;
          L58:
        this.sober$originalList(class_332, int, int2);
        return;
    }
}
