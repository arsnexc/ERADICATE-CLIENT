// === dev/sober/gui/GlassScreen   (dev/sober/gui/GlassScreen.class)
final class GlassScreen extends net/minecraft/class_437 {
    private static final Category[] CATS;
    private static final int W;
    private static final int H;
    private static final int STRIP_W;
    private static final int ROW;
    private static final float SIZE;
    private static final float FOLLOW;
    private static final float PS;
    private static final SettingsPane$Palette PALETTE;
    static GlassScreen$Open openStyle;
    private static final int SIDE_W;
    private static final int POP_W;
    private static GlassScreen$Tab tab;
    private static Category category;
    private static float targetX;
    private static float targetY;
    private final SettingsPane pane;
    private final SkinTab skins;
    private final List hits;
    private float x;
    private float y;
    private float z;
    private float vw;
    private float vh;
    private boolean dragging;
    private double grabX;
    private double grabY;
    private Module selected;
    private Module binding;
    private String search;
    private float scroll;
    private float scrollTarget;
    private float content;
    private float expandH;
    private Module expandFor;
    private float open;
    private boolean closing;
    private long lastFrame;
    private float delta;
    private int listX;
    private int listY;
    private int listW;
    private int listH;
    private float sideShift;
    private float sideOpen;
    private float selectedRowTop;
    private float[] popRect;
    
     void <init>() {
            // stack=4 locals=1 len=40
        super(net/minecraft/class_2561.method_43470('SoberClient'));
        new dev/sober/gui/SettingsPane(this);
        this.pane = new dev/sober/gui/SettingsPane(this);
        new dev/sober/gui/SkinTab();
        this.skins = new dev/sober/gui/SkinTab();
        new java/util/ArrayList();
        this.hits = new java/util/ArrayList();
        this.x = nan;
        this.z = 1.0f;
        this.search = '';
        this.lastFrame = java/lang/System.nanoTime();
        this.selectedRowTop = nan;
        this.pane.palette(dev/sober/gui/GlassScreen.PALETTE);
        return;
    }
    
     void openSettings(Module module) {
            // stack=2 locals=2 len=18
        dev/sober/gui/GlassScreen.tab = dev/sober/gui/GlassScreen$Tab.MODULES;
        if (module == null) goto L27;
        if (module.category == dev/sober/module/Category.CONFIG) goto L27;
        dev/sober/gui/GlassScreen.category = module.category;
          L27:
        this.search = '';
        this.select(module);
        return;
    }
    
     void openSettingsTab() {
            // stack=2 locals=1 len=4
        this.switchTab(dev/sober/gui/GlassScreen$Tab.SETTINGS);
        return;
    }
    
     void openConfigsTab() {
            // stack=2 locals=1 len=4
        this.switchTab(dev/sober/gui/GlassScreen$Tab.CONFIGS);
        return;
    }
    
    static GlassScreen openCategory(Category category) {
            // stack=2 locals=1 len=8
        dev/sober/gui/GlassScreen.tab = dev/sober/gui/GlassScreen$Tab.MODULES;
        dev/sober/gui/GlassScreen.category = category;
        new dev/sober/gui/GlassScreen();
        return new dev/sober/gui/GlassScreen();
    }
    
    static GlassScreen openTab(String s) {
            // stack=3 locals=4 len=35
        new dev/sober/gui/GlassScreen();
        o1 = new dev/sober/gui/GlassScreen();
        o2 = s;
        i3 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o2.equals('configs') == 0) goto L69;
        i3 = 0;
        goto L69;
        if (o2.equals('skins') == 0) goto L69;
        i3 = 1;
          L69:
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        goto L111;
        goto L111;
          L108:
          L111:
        dev/sober/gui/GlassScreen$Tab.SKINS.switchTab(dev/sober/gui/GlassScreen$Tab.SETTINGS);
        return o1;
    }
    
    static GlassScreen openSkins() {
            // stack=2 locals=1 len=9
        new dev/sober/gui/GlassScreen();
        o0 = new dev/sober/gui/GlassScreen();
        o0.switchTab(dev/sober/gui/GlassScreen$Tab.SKINS);
        return o0;
    }
    
     boolean method_25421() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
    protected void method_25426() {
            // stack=2 locals=1 len=11
        this.layout();
        if (dev/sober/gui/GlassScreen.tab == dev/sober/gui/GlassScreen$Tab.MODULES) goto L26;
        this.pane.show(dev/sober/gui/GlassScreen.tabModule(dev/sober/gui/GlassScreen.tab));
          L26:
        return;
    }
    
    private void layout() {
            // stack=4 locals=4 len=94
        o1 = this.field_22787.method_22683();
        f2 = (float) java/lang/Math.max(1.0, (double) o1.method_4495());
        f3 = (float) o1.method_4506() / 360.0 * 0.9200000166893005;
        this.z = java/lang/Math.max(0.25, f3 / f2);
        this.vw = (float) this.field_22789 / this.z;
        this.vh = (float) this.field_22790 / this.z;
        if (java/lang/Float.isNaN(dev/sober/gui/GlassScreen.targetX) == 0) goto L114;
        dev/sober/gui/GlassScreen.targetX = this.vw - 372.0 / 2.0f + 14.0;
        dev/sober/gui/GlassScreen.targetY = this.vh - 232.0 / 2.0f - 14.0;
          L114:
        dev/sober/gui/GlassScreen.targetX = dev/sober/gui/GlassScreen.clamp(dev/sober/gui/GlassScreen.targetX, 42.0, this.vw - 372.0 - 4.0);
        dev/sober/gui/GlassScreen.targetY = dev/sober/gui/GlassScreen.clamp(dev/sober/gui/GlassScreen.targetY, 4.0, this.vh - 232.0 - 40.0);
        if (java/lang/Float.isNaN(this.x) == 0) goto L186;
        this.x = dev/sober/gui/GlassScreen.targetX;
        this.y = dev/sober/gui/GlassScreen.targetY;
          L186:
        return;
    }
    
    private static float clamp(float float, float float2, float float3) {
            // stack=3 locals=3 len=12
        if (Float.compare(float3, float2) >= 0) goto L10;
        goto L19;
          L10:
          L19:
        return java/lang/Math.max(float2, java/lang/Math.min(float3, float));
    }
    
    private static Module tabModule(GlassScreen$Tab glassScreenTab) {
            // stack=2 locals=1 len=25
        if (glassScreenTab != dev/sober/gui/GlassScreen$Tab.CONFIGS) goto L11;
        return dev/sober/gui/ConfigPanel.INSTANCE;
          L11:
        switch (glassScreenTab.ordinal()) {
          // (switch bodies unparsed)
        }
          L40:
        goto L84;
          L54:
        goto L84;
          L68:
        goto L84;
          L83:
          L84:
        return null;
    }
    
    private void switchTab(GlassScreen$Tab glassScreenTab) {
            // stack=2 locals=2 len=28
        dev/sober/gui/ConfigPanel.reset();
        dusk/gifts/Packs.reset();
        dev/sober/gui/GlassScreen.tab = glassScreenTab;
        this.selected = null;
        this.binding = null;
        this.scroll = 0.0f;
        this.scrollTarget = 0.0f;
        this.pane.show(dev/sober/gui/GlassScreen.tabModule(glassScreenTab));
        if (glassScreenTab != dev/sober/gui/GlassScreen$Tab.SKINS) goto L55;
        this.skins.reset();
          L55:
        return;
    }
    
    private void select(Module module) {
            // stack=4 locals=3 len=23
        this.selected = module;
        this.pane.show(module);
        i2 = this.modules().indexOf(module);
        if (i2 < 0) goto L41;
        this.scrollTarget = java/lang/Math.max(0.0f, (float) i2 * 28);
          L41:
        return;
    }
    
    private List modules() {
            // stack=2 locals=5 len=43
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        o2 = this.search.toLowerCase(java/util/Locale.ROOT).trim();
        o3 = dev/sober/SoberClient.MODULES.all().iterator();
          L34:
        if (o3.hasNext() == 0) goto L105;
        o4 = ((dev/sober/module/Module) o3.next());
        if (o2.isEmpty() != 0) goto L82;
        if (o4.name.toLowerCase(java/util/Locale.ROOT).contains(o2) == 0) goto L102;
        goto L93;
          L82:
        if (dusk/bridge/Addons.belongs(o4, dev/sober/gui/GlassScreen.category) == 0) goto L102;
          L93:
        o1.add(o4);
          L102:
        goto L34;
          L105:
        return o1;
    }
    
    private int c(int int) {
            // stack=2 locals=2 len=5
        return dev/sober/gui/MenuKit.alpha(int, this.alpha());
    }
    
    private float alpha() {
            // stack=5 locals=1 len=11
        return 1.0f - (float) java/lang/Math.pow((double) 1.0f - this.open, 3.0);
    }
    
    private void hit(String s, float float, float float2, float float3, float float4, Object object) {
            // stack=9 locals=7 len=14
        new dev/sober/gui/GlassScreen$Hit(s, float, float2, float3, float4, object);
        this.hits.add(new dev/sober/gui/GlassScreen$Hit(s, float, float2, float3, float4, object));
        return;
    }
    
    private void glass(class_332 class_332, int int, int int2, int int3, int int4, int int5) {
            // stack=10 locals=8 len=85
        f7 = this.alpha();
        dev/sober/gui/Smooth.shadow(class_332, int, int2, int3, int4, int5, 20, 8, this.c(1711276032));
        dev/sober/gui/Backdrop.drawFrost(class_332, int, int2, int3, int4, int5, f7);
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, this.c(771751936));
        if (dev/sober/gui/UiTheme.colored() == 0) goto L131;
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, this.c(dev/sober/gui/UiTheme.argb(dev/sober/gui/UiTheme.mixRgb(dev/sober/gui/UiTheme.deep(), dev/sober/gui/UiTheme.tint(), 0.30000001192092896), 0.5)));
        dev/sober/gui/Smooth.outline(class_332, int, int2, int3, int4, int5, this.c(dev/sober/gui/UiTheme.argb(dev/sober/gui/UiTheme.accent(), 0.44999998807907104)));
        goto L169;
          L131:
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, this.c(402653183));
        dev/sober/gui/Smooth.outline(class_332, int, int2, int3, int4, int5, this.c(654311423));
          L169:
        return;
    }
    
    private void renderPane(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=10 locals=8 len=53
        class_332.method_51448().pushMatrix();
        class_332.method_51448().scale(0.7599999904632568, 0.7599999904632568);
        this.pane.render(class_332, java/lang/Math.round((float) int / 0.7599999904632568), java/lang/Math.round((float) int2 / 0.7599999904632568), java/lang/Math.round((float) int3 / 0.7599999904632568), java/lang/Math.round((float) int4 / 0.7599999904632568), java/lang/Math.round((float) int5 / 0.7599999904632568), java/lang/Math.round((float) int6 / 0.7599999904632568), this.alpha(), this.delta);
        class_332.method_51448().popMatrix();
        return;
    }
    
    private static int onColor() {
            // stack=4 locals=0 len=11
        if (dev/sober/gui/UiTheme.colored() == 0) goto L25;
        goto L28;
          L25:
          L28:
        return -218103809;
    }
    
    private void icon(class_332 class_332, String s, int int, int int2, int int3, int int4) {
            // stack=8 locals=7 len=11
        dev/sober/gui/MonoKit.iconFile(class_332, 'sc', s, int, int2, int3, this.c(int4));
        return;
    }
    
     void method_25420(class_332 class_332, int int, int int2, float float) {
            // stack=8 locals=5 len=28
        if (this.field_22787.field_1687 != null) goto L26;
        dev/sober/gui/Silver.landscape(class_332, this.field_22789, this.field_22790, 1.0f);
        goto L55;
          L26:
        class_332.method_25294(0, 0, this.field_22789, this.field_22790, dev/sober/gui/MenuKit.withAlpha(0, java/lang/Math.round(70.0 * this.alpha())));
          L55:
        return;
    }
    
     void method_25394(class_332 class_332, int int, int int2, float float) {
            // stack=18 locals=18 len=365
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
        0.0f.open = dev/sober/gui/MenuKit.approach(1.0f, 11.0, 7.0, this.delta);
        if (this.closing == 0) goto L115;
        if (Float.compare(this.open, 0.029999999329447746) >= 0) goto L115;
        this.field_22787.method_1507(null);
        return;
          L115:
        this.method_25394(class_332, int, int2, float);
        if (dev/sober/gui/UiTheme.colored() == 0) goto L193;
        i7 = -234881024 | dev/sober/gui/UiTheme.accent();
        new dev/sober/gui/SettingsPane$Palette(1, -167772161, -1711276033, 1509949439, 452984831, 704643071, 536870911, 1040187391, 788529151, 352321535, 1, 956301311, i7, 0, i7);
        this.pane.palette(new dev/sober/gui/SettingsPane$Palette(1, -167772161, -1711276033, 1509949439, 452984831, 704643071, 536870911, 1040187391, 788529151, 352321535, 1, 956301311, i7, 0, i7));
        goto L203;
          L193:
        this.pane.palette(dev/sober/gui/GlassScreen.PALETTE);
          L203:
        i7 = ((dev/sober/gui/MenuOptions) dev/sober/SoberClient.MODULES.get(class dev/sober/gui/MenuOptions));
        if (i7 == null) goto L236;
        dev/sober/gui/GlassScreen.openStyle = ((dev/sober/gui/GlassScreen$Open) i7.settingsOpen.get());
          L236:
        this.layout();
        f8 = 1.0f - (float) java/lang/Math.exp((double) -16.0 * this.delta);
        this.x = this.x + dev/sober/gui/GlassScreen.targetX - this.x * f8;
        this.y = this.y + dev/sober/gui/GlassScreen.targetY - this.y * f8;
        this.hits.clear();
        f9 = (float) int / this.z;
        f10 = (float) int2 / this.z;
        class_332.method_51448().pushMatrix();
        class_332.method_51448().scale(this.z, this.z);
        f11 = 0.949999988079071 + 0.05000000074505806 * this.alpha();
        f12 = this.x + 186.0;
        f13 = this.y + 116.0;
        class_332.method_51448().translate(f12, f13);
        class_332.method_51448().scale(f11, f11);
        class_332.method_51448().translate((-f12), (-f13));
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.MODULES) goto L465;
        if (dev/sober/gui/GlassScreen.openStyle != dev/sober/gui/GlassScreen$Open.SIDE) goto L465;
        if (this.selected == null) goto L465;
        if (this.modules().contains(this.selected) == 0) goto L465;
        goto L466;
          L465:
          L466:
        i14 = 0;
        if (i14 == 0) goto L482;
        goto L483;
          L482:
          L483:
        this.sideOpen.sideOpen = dev/sober/gui/MenuKit.approach(1.0f, 0.0f, 12.0, this.delta);
        this.sideShift = 103.0 * this.sideOpen;
        i15 = java/lang/Math.round(this.x - this.sideShift);
        i16 = java/lang/Math.round(this.y);
        this.glass(class_332, i15, i16, 372, 232, 22);
        this.strip(class_332, i15, i16, f9, f10);
        this.header(class_332, i15, i16, f9, f10);
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.MODULES) goto L605;
        this.moduleList(class_332, i15, i16, java/lang/Math.round(f9), java/lang/Math.round(f10));
        goto L681;
          L605:
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.SKINS) goto L662;
        this.skins.render(class_332, i15 + 1, i16 + 44, 370, 187, java/lang/Math.round(f9), java/lang/Math.round(f10), this.alpha(), this.delta, this.z);
        goto L681;
          L662:
        this.page(class_332, i15, i16, java/lang/Math.round(f9), java/lang/Math.round(f10));
          L681:
        this.tabs(class_332, i15, i16, f9, f10);
        o17 = this.pane.tooltip();
        if (o17 == null) goto L750;
        if (o17.isEmpty() != 0) goto L750;
        dev/sober/gui/MenuKit.tooltip(class_332, o17, java/lang/Math.round(f9), java/lang/Math.round(f10), java/lang/Math.round(this.vw), java/lang/Math.round(this.vh), this.alpha());
          L750:
        class_332.method_51448().popMatrix();
        return;
    }
    
    private void strip(class_332 class_332, int int, int int2, float float, float float2) {
            // stack=8 locals=13 len=161
        i6 = dev/sober/gui/GlassScreen.CATS.length * 24 + 8;
        i7 = int - 28 - 10;
        i8 = int2 + 232 - i6 / 2;
        this.glass(class_332, i7, i8, 28, i6, 14);
        i9 = 0;
          L51:
        if (i9 >= dev/sober/gui/GlassScreen.CATS.length) goto L310;
        i10 = i8 + 4 + i9 * 24;
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.MODULES) goto L107;
        if (this.search.isEmpty() == 0) goto L107;
        if (dev/sober/gui/GlassScreen.CATS[i9] != dev/sober/gui/GlassScreen.category) goto L107;
        goto L108;
          L107:
          L108:
        i11 = 0;
        if (Float.compare(float, (float) i7) < 0) goto L156;
        if (Float.compare(float, (float) i7 + 28) >= 0) goto L156;
        if (Float.compare(float2, (float) i10) < 0) goto L156;
        if (Float.compare(float2, (float) i10 + 24) >= 0) goto L156;
        goto L157;
          L156:
          L157:
        i12 = 0;
        if (i11 == 0) goto L192;
        dev/sober/gui/Smooth.rect(class_332, i7 + 3, i10 + 2, 22, 22, 11, this.c(956301311));
        goto L222;
          L192:
        if (i12 == 0) goto L222;
        dev/sober/gui/Smooth.rect(class_332, i7 + 3, i10 + 2, 22, 22, 11, this.c(402653183));
          L222:
        if (i11 != 0) goto L269;
        if (i12 == 0) goto L273;
          L269:
        goto L276;
          L273:
          L276:
        class_332.icon([lambda: makeConcatWithConstants(dev/sober/gui/GlassScreen.CATS[i9].name().toLowerCase(java/util/Locale.ROOT))], i7 + 14 - 7, i10 + 6, 14, 1, -1275068417);
        this.hit('cat', (float) i7, (float) i10, 28.0, 24.0, dev/sober/gui/GlassScreen.CATS[i9]);
        i9 += 1;
        goto L51;
          L310:
        return;
    }
    
    private void header(class_332 class_332, int int, int int2, float float, float float2) {
            // stack=8 locals=15 len=300
        this.hit('drag', (float) int, (float) int2, 372.0, 42.0, null);
        switch (dev/sober/gui/GlassScreen.tab.ordinal()) {
          // (switch bodies unparsed)
        }
          L60:
        new java/lang/MatchException(null, null);
        throw new java/lang/MatchException(null, null);
          L70:
        if (this.search.isEmpty() != 0) goto L92;
        goto L137;
          L92:
        if (dev/sober/gui/GlassScreen.category != dev/sober/module/Category.MOVEMENT) goto L107;
        goto L137;
          L107:
        goto L137;
          L116:
        goto L137;
          L122:
        goto L137;
          L128:
        goto L137;
          L134:
          L137:
        o6 = 'Themes';
        dev/sober/gui/MonoKit.top(class_332, dev/sober/gui/MonoKit.fit(o6, 'inter-bold.ttf', 10.0, 182.0), 'inter-bold.ttf', (float) int + 18, (float) int2 + 13, 10.0, this.c(-167772161));
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.MODULES) goto L282;
        o8 = this.modules();
        i9 = 0;
        o10 = o8.iterator();
          L207:
        if (o10.hasNext() == 0) goto L243;
        o11 = ((dev/sober/module/Module) o10.next());
        if (o11.isActive() == 0) goto L240;
        i9 += 1;
          L240:
        goto L207;
          L243:
        if (o8.size() != 1) goto L267;
        goto L270;
          L267:
          L270:
        o7 = [lambda: makeConcatWithConstants(' module', ' modules', i9)];
        goto L339;
          L282:
        switch (dev/sober/gui/GlassScreen.tab.ordinal()) {
          // (switch bodies unparsed)
        }
          L316:
        goto L337;
          L322:
        goto L337;
          L328:
        goto L337;
          L334:
          L337:
        o7 = 'Wear a 3D model in game.';
          L339:
        dev/sober/gui/MonoKit.top(class_332, dev/sober/gui/MonoKit.fit(o7, 'inter-regular.ttf', 4.599999904632568, 182.0), 'inter-regular.ttf', (float) int + 18, (float) int2 + 27, 4.599999904632568, this.c(-1711276033));
        o8 = int + 372 - 14 - 18;
        i9 = int2 + 11;
        if (Float.compare(float, (float) o8) < 0) goto L445;
        if (Float.compare(float, (float) o8 + 18) >= 0) goto L445;
        if (Float.compare(float2, (float) i9) < 0) goto L445;
        if (Float.compare(float2, (float) i9 + 18) >= 0) goto L445;
        goto L446;
          L445:
          L446:
        o10 = 0;
        if (o10 == 0) goto L471;
        goto L474;
          L471:
          L474:
        dev/sober/gui/Smooth.rect(o8, i9, 18, 18, 9, this, 956301311.c(620756991));
        dev/sober/gui/Icons.draw(class_332, dev/sober/gui/Icons$Icon.CLOSE, o8 + 5, i9 + 5, 8, this.c(-167772161));
        this.hit('close', (float) o8, (float) i9, 18.0, 18.0, null);
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.MODULES) goto L724;
        o11 = 96;
        i12 = o8 - 6 - o11;
        if (this.search.isEmpty() != 0) goto L561;
        goto L562;
          L561:
          L562:
        i13 = 0;
        if (i13 == 0) goto L587;
        goto L590;
          L587:
          L590:
        dev/sober/gui/Smooth.rect(i12, i9, o11, 18, 9, this, 872415231.c(620756991));
        dev/sober/gui/Icons.draw(class_332, dev/sober/gui/Icons$Icon.SEARCH, i12 + 7, i9 + 5, 8, this.c(-1711276033));
        if (i13 == 0) goto L677;
        // lcmp java/lang/System.currentTimeMillis() / 500 % 2 <=> 0L
        if (cmp != 0) goto L667;
        goto L669;
          L667:
          L669:
        goto L680;
          L677:
          L680:
        o14 = 'Search';
        if (i13 == 0) goto L715;
        goto L718;
          L715:
          L718:
        dev/sober/gui/MonoKit.mid(o14, 'inter-regular.ttf', (float) i12 + 19, (float) i9 + 9, 5.0, this, -167772161.c(1509949439));
          L724:
        return;
    }
    
    private void tabs(class_332 class_332, int int, int int2, float float, float float2) {
            // stack=8 locals=18 len=197
        f6 = 6.0;
        o7 = new prim array;
        o8 = (([Ldev/sober/gui/GlassScreen$Tab;) dev/sober/gui/LivePalette.tabs(dev/sober/gui/GlassScreen$Tab.values()));
        i9 = o8.length;
        i10 = 0;
          L32:
        if (i10 >= i9) goto L91;
        o11 = o8[i10];
        o7[o11.ordinal()] = dev/sober/gui/MonoKit.w(o11.label, 'inter-bold.ttf', 5.0) + 20.0;
        f6 = f6 + o7[o11.ordinal()];
        i10 += 1;
        goto L32;
          L91:
        o8 = java/lang/Math.round((float) int + 372.0 - f6 / 2.0f);
        i9 = int2 + 232 + 8;
        this.glass(class_332, o8, i9, java/lang/Math.round(f6), 22, 11);
        i10 = (float) o8 + 3;
        o11 = (([Ldev/sober/gui/GlassScreen$Tab;) dev/sober/gui/LivePalette.tabs(dev/sober/gui/GlassScreen$Tab.values()));
        i12 = o11.length;
        i13 = 0;
          L161:
        if (i13 >= i12) goto L396;
        o14 = o11[i13];
        f15 = o7[o14.ordinal()];
        if (o14 != dev/sober/gui/GlassScreen.tab) goto L197;
        goto L198;
          L197:
          L198:
        i16 = 0;
        if (Float.compare(float, i10) < 0) goto L244;
        if (Float.compare(float, i10 + f15) >= 0) goto L244;
        if (Float.compare(float2, (float) i9) < 0) goto L244;
        if (Float.compare(float2, (float) i9 + 22) >= 0) goto L244;
        goto L245;
          L244:
          L245:
        i17 = 0;
        if (i16 == 0) goto L284;
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(i10), i9 + 3, java/lang/Math.round(f15), 16, 8, this.c(-218103809));
        goto L318;
          L284:
        if (i17 == 0) goto L318;
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(i10), i9 + 3, java/lang/Math.round(f15), 16, 8, this.c(452984831));
          L318:
        if (i16 == 0) goto L355;
        goto L358;
          L355:
          L358:
        dev/sober/gui/MonoKit.midCenter(o14.label, 'inter-bold.ttf', i10 + f15 / 2.0f, (float) i9 + 11, 5.0, this, -15658733.c(-1711276033));
        this.hit('tab', i10, (float) i9, f15, 22.0, o14);
        i10 = i10 + f15;
        i13 += 1;
        goto L161;
          L396:
        return;
    }
    
    private void page(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=8 locals=10 len=40
        i6 = int + 12;
        i7 = int2 + 44;
        i8 = 348;
        i9 = 176;
        dev/sober/gui/Smooth.rect(class_332, i6, i7, i8, i9, 14, this.c(268435455));
        this.renderPane(class_332, i6 + 12, i7 + 8, i8 - 24, i9 - 16, int3, int4);
        return;
    }
    
    private void sober$originalList(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=11 locals=21 len=509
        o6 = this.modules();
        this.listX = int + 12;
        this.listY = int2 + 44;
        this.listW = 348;
        this.listH = 176;
        this.popRect = null;
        this.selectedRowTop = nan;
        dev/sober/gui/Smooth.rect(class_332, this.listX, this.listY, this.listW, this.listH, 14, this.c(268435455));
        if (dev/sober/gui/GlassScreen.openStyle != dev/sober/gui/GlassScreen$Open.PAGE) goto L116;
        if (this.selected == null) goto L116;
        if (o6.contains(this.selected) == 0) goto L116;
        this.settingsPage(class_332, int3, int4);
        return;
          L116:
        if (o6.isEmpty() == 0) goto L209;
        dev/sober/gui/MonoKit.midCenter(class_332, 'No modules found', 'inter-bold.ttf', (float) this.listX + (float) this.listW / 2.0f, (float) this.listY + 40, 6.5, this.c(-167772161));
        dev/sober/gui/MonoKit.midCenter(class_332, 'Check the spelling or try another word.', 'inter-regular.ttf', (float) this.listX + (float) this.listW / 2.0f, (float) this.listY + 52, 4.800000190734863, this.c(-1711276033));
        return;
          L209:
        if (this.expandFor == this.selected) goto L233;
        this.expandFor = this.selected;
        this.expandH = 0.0f;
          L233:
        if (dev/sober/gui/GlassScreen.openStyle != dev/sober/gui/GlassScreen$Open.INLINE) goto L267;
        if (this.selected == null) goto L267;
        if (o6.contains(this.selected) == 0) goto L267;
        goto L268;
          L267:
          L268:
        i7 = 0;
        f8 = java/lang/Math.max(80.0, (float) this.listH * 0.7200000286102295);
        if (i7 == 0) goto L320;
        goto L321;
          L320:
          L321:
        f9 = 0.0f;
        this.expandH = dev/sober/gui/MenuKit.approach(this.expandH, f9, 14.0, this.delta);
        this.content = (float) o6.size() * 28 + this.expandH + 8.0;
        this.scrollTarget = dev/sober/gui/GlassScreen.clamp(this.scrollTarget, 0.0f, java/lang/Math.max(0.0f, this.content - (float) this.listH));
        this.scroll = dev/sober/gui/MenuKit.approach(this.scroll, this.scrollTarget, 12.0, this.delta);
        if (int3 < this.listX) goto L465;
        if (int3 >= this.listX + this.listW) goto L465;
        if (int4 < this.listY) goto L465;
        if (int4 >= this.listY + this.listH) goto L465;
        goto L466;
          L465:
          L466:
        i10 = 0;
        class_332.method_44379(this.listX, this.listY, this.listX + this.listW, this.listY + this.listH);
        f11 = (float) this.listY + 4 - this.scroll;
        i12 = 0;
          L515:
        if (i12 >= o6.size()) goto L819;
        o13 = ((dev/sober/module/Module) o6.get(i12));
        if (dev/sober/gui/GlassScreen.openStyle != dev/sober/gui/GlassScreen$Open.INLINE) goto L574;
        if (o13 != this.selected) goto L574;
        if (Float.compare(this.expandH, 0.5) <= 0) goto L574;
        goto L575;
          L574:
          L575:
        i14 = 0;
        if (o13 != this.selected) goto L592;
        this.selectedRowTop = f11;
          L592:
        if (i14 == 0) goto L610;
        goto L611;
          L610:
          L611:
        f15 = this.expandH + 0.0f;
        if (Float.compare(f15, (float) this.listY) < 0) goto L809;
        if (Float.compare(f11, (float) this.listY + this.listH) > 0) goto L809;
        if (i10 == 0) goto L672;
        if (Float.compare((float) int4, f11) < 0) goto L672;
        if (Float.compare((float) int4, f11 + 28.0) >= 0) goto L672;
        goto L673;
          L672:
          L673:
        i16 = 0;
        if (i16 != 0) goto L706;
        if (o13 != this.selected) goto L710;
          L706:
        goto L711;
          L710:
          L711:
        if (i12 != o6.size() - 1) goto L731;
        goto L732;
          L731:
          L732:
        o13.row(this.listX, java/lang/Math.round(f11), this.listW, 1, 0, i14, 1, 0);
        if (i14 == 0) goto L809;
        i17 = this.listX + 38;
        i18 = java/lang/Math.round(f11 + 28.0 + 2.0f);
        i19 = this.listW - 38 - 14;
        i20 = java/lang/Math.round(this.expandH) - 10;
        if (i20 <= 4) goto L809;
        this.renderPane(class_332, i17, i18, i19, i20, int3, int4);
          L809:
        f11 = f15;
        i12 += 1;
        goto L515;
          L819:
        class_332.method_44380();
        if (this.selected == null) goto L913;
        if (o6.contains(this.selected) == 0) goto L913;
        if (dev/sober/gui/GlassScreen.openStyle != dev/sober/gui/GlassScreen$Open.SIDE) goto L878;
        if (Float.compare(this.sideOpen, 0.019999999552965164) <= 0) goto L878;
        this.sidePanel(class_332, int, int2, int3, int4);
        goto L913;
          L878:
        if (dev/sober/gui/GlassScreen.openStyle != dev/sober/gui/GlassScreen$Open.POPOVER) goto L913;
        if (java/lang/Float.isNaN(this.selectedRowTop) != 0) goto L913;
        this.popover(class_332, java/lang/Math.round(this.selectedRowTop), int3, int4);
          L913:
        if (Float.compare(this.content, (float) this.listH + 1.0f) <= 0) goto L1029;
        i12 = (float) this.listH - 16.0;
        o13 = java/lang/Math.max(16.0, i12 * (float) this.listH / this.content);
        i14 = (float) this.listY + 8.0 + i12 - o13 * this.scroll / java/lang/Math.max(1.0f, this.content - (float) this.listH);
        dev/sober/gui/Smooth.rect(class_332, this.listX + this.listW - 4, java/lang/Math.round(i14), 2, java/lang/Math.round(o13), 1, this.c(1308622847));
          L1029:
        return;
    }
    
    private void settingsHeader(class_332 class_332, Module module, int int, int int2, int int3, boolean boolean) {
            // stack=8 locals=11 len=178
        this.icon(class_332, dev/sober/gui/MonoKit.slug(module), int, int2, 18, -218103809);
        i7 = int + int3;
        if (boolean == 0) goto L41;
        goto L42;
          L41:
          L42:
        i8 = 22 - 0;
        dev/sober/gui/MonoKit.mid(class_332, dev/sober/gui/MonoKit.fit(module.name, 'inter-bold.ttf', 6.199999809265137, (float) i8), 'inter-bold.ttf', (float) int + 26, (float) int2 + 6, 6.199999809265137, this.c(-167772161));
        dev/sober/gui/MonoKit.mid(class_332, dev/sober/gui/MonoKit.fit(module.description, 'inter-regular.ttf', 4.300000190734863, (float) i8), 'inter-regular.ttf', (float) int + 26, (float) int2 + 14.5, 4.300000190734863, this.c(-1711276033));
        if (boolean == 0) goto L149;
        goto L150;
          L149:
          L150:
        i9 = 22 - 0;
        i10 = module.isActive();
        if (i10 == 0) goto L184;
        goto L187;
          L184:
          L187:
        dev/sober/gui/Smooth.rect(i9, int2 + 3, 22, 13, 6, this, dev/sober/gui/GlassScreen.onColor().c(956301311));
        if (i10 == 0) goto L207;
        goto L211;
          L207:
          L211:
        if (i10 == 0) goto L232;
        goto L233;
          L232:
          L233:
        dev/sober/gui/Smooth.rect(i9 + 2, int2 + 5, 9, 9, 4, this, -14935010.c(1));
        this.hit('toggleSel', (float) i9, (float) int2 + 1, 22.0, 17.0, module);
        if (boolean == 0) goto L341;
        dev/sober/gui/Smooth.rect(class_332, i7 - 16, int2 + 2, 16, 16, 8, this.c(620756991));
        dev/sober/gui/Icons.draw(class_332, dev/sober/gui/Icons$Icon.CLOSE, i7 - 12, int2 + 6, 8, this.c(-167772161));
        this.hit('closeSettings', (float) i7 - 16, (float) int2 + 2, 16.0, 16.0, null);
          L341:
        return;
    }
    
    private void sidePanel(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=8 locals=9 len=83
        f6 = 1.0f - this.sideOpen;
        i7 = java/lang/Math.round((float) int + 372 + 10 - 16.0 * f6);
        i8 = int2;
        this.glass(class_332, i7, i8, 196, 232, 22);
        this.hit('panel', (float) i7, (float) i8, 196.0, 232.0, null);
        this.settingsHeader(class_332, this.selected, i7 + 12, i8 + 12, 172, 1);
        class_332.method_25294(i7 + 12, i8 + 38, i7 + 196 - 12, i8 + 39, this.c(452984831));
        this.renderPane(class_332, i7 + 12, i8 + 44, 172, 176, int3, int4);
        return;
    }
    
    private void popover(class_332 class_332, int int, int int2, int int3) {
            // stack=8 locals=11 len=178
        i5 = java/lang/Math.round(java/lang/Math.min(this.pane.contentHeight() * 0.7599999904632568 + 52.0, 168.0));
        i6 = this.listX + this.listW - 214 - 8;
        i7 = int + 28 + 4;
        if (i7 + i5 <= this.listY + this.listH + 30) goto L79;
        i7 = int - i5 - 4;
          L79:
        this.glass(class_332, i6, i7, 214, i5, 16);
        i8 = this.listX + this.listW - 14 - 34;
        if (i7 <= int) goto L122;
        goto L123;
          L122:
          L123:
        i9 = 0;
        if (i9 == 0) goto L135;
        goto L140;
          L135:
          L140:
        i10 = i7 + i5;
        if (i9 == 0) goto L159;
        goto L164;
          L159:
          L164:
        dev/sober/gui/Smooth.triangle((float) i8, (float) i10 - 2, (float) i10 + 2, 5.0, this.c(1090519039));
        new prim array[0] = (float) i6;
        new prim array[1] = (float) i7;
        new prim array[2] = 214.0;
        new prim array[3] = (float) i5;
        4.popRect = new prim array;
        this.hit('panel', (float) i6, (float) i7, 214.0, (float) i5, null);
        this.settingsHeader(class_332, this.selected, i6 + 10, i7 + 9, 194, 0);
        class_332.method_25294(i6 + 10, i7 + 34, i6 + 214 - 10, i7 + 35, this.c(452984831));
        this.renderPane(class_332, i6 + 10, i7 + 40, 194, i5 - 48, int2, int3);
        return;
    }
    
    private void settingsPage(class_332 class_332, int int, int int2) {
            // stack=8 locals=7 len=125
        i4 = this.listX + 10;
        i5 = this.listY + 8;
        if (this.search.isEmpty() == 0) goto L52;
        if (dev/sober/gui/GlassScreen.category != dev/sober/module/Category.MOVEMENT) goto L43;
        goto L55;
          L43:
        goto L55;
          L52:
          L55:
        o6 = 'Results';
        dev/sober/gui/MonoKit.chevronLeft(class_332, (float) i4 + 2, (float) i5 + 6, this.c(-855638017));
        dev/sober/gui/MonoKit.mid(class_332, o6, 'inter-regular.ttf', (float) i4 + 8, (float) i5 + 6, 5.0, this.c(-855638017));
        this.hit('back', (float) i4 - 4, (float) i5 - 2, dev/sober/gui/MonoKit.w(o6, 'inter-regular.ttf', 5.0) + 18.0, 16.0, null);
        this.settingsHeader(class_332, this.selected, i4, i5 + 18, this.listW - 24, 0);
        class_332.method_25294(i4, i5 + 44, this.listX + this.listW - 14, i5 + 45, this.c(452984831));
        this.renderPane(class_332, i4 + 4, i5 + 50, this.listW - 32, this.listH - 66, int, int2);
        return;
    }
    
    private void row(class_332 class_332, Module module, int int, int int2, int int3, boolean boolean, boolean boolean2, boolean boolean3) {
            // stack=8 locals=17 len=306
        if (boolean2 != 0) goto L10;
        if (boolean == 0) goto L46;
          L10:
        if (boolean2 == 0) goto L37;
        goto L40;
          L37:
          L40:
        dev/sober/gui/Smooth.rect(int + 4, int2, int3 - 8, 28, 11, this, 402653183.c(268435455));
          L46:
        this.icon(class_332, dev/sober/gui/MonoKit.slug(module), int + 11, int2 + 5, 18, -218103809);
        if (module != this.binding) goto L80;
        goto L81;
          L80:
          L81:
        i9 = 0;
        o10 = dev/sober/gui/MonoKit.fit(module.name, 'inter-bold.ttf', 5.800000190734863, (float) int3 - 120);
        dev/sober/gui/MonoKit.mid(class_332, o10, 'inter-bold.ttf', (float) int + 38, (float) int2 + 10.5, 5.800000190734863, this.c(-167772161));
        if (i9 == 0) goto L146;
        goto L150;
          L146:
          L150:
        o11 = dev/sober/gui/MonoKit.bind(module);
        if (o11.isEmpty() != 0) goto L277;
        f12 = (float) int + 38 + dev/sober/gui/MonoKit.w(o10, 'inter-bold.ttf', 5.800000190734863) + 6.0;
        i13 = java/lang/Math.max(10, java/lang/Math.round(dev/sober/gui/MonoKit.w(o11, 'inter-bold.ttf', 4.0)) + 7);
        if (i9 == 0) goto L234;
        goto L237;
          L234:
          L237:
        dev/sober/gui/Smooth.rect(java/lang/Math.round(f12), int2 + 5, i13, 11, 3, this, 1728053247.c(654311423));
        dev/sober/gui/MonoKit.midCenter(class_332, o11, 'inter-bold.ttf', f12 + (float) i13 / 2.0f, (float) int2 + 10.5, 4.0, this.c(-855638017));
          L277:
        f12 = int + int3 - 14;
        dev/sober/gui/MonoKit.mid(class_332, dev/sober/gui/MonoKit.fit(module.description, 'inter-regular.ttf', 4.400000095367432, (float) int3 - 38 - 14 - 22 - 26), 'inter-regular.ttf', (float) int + 38, (float) int2 + 19.5, 4.400000095367432, this.c(-1711276033));
        i13 = f12 - 22;
        i14 = int2 + 7;
        i15 = module.isActive();
        if (i15 == 0) goto L386;
        goto L389;
          L386:
          L389:
        dev/sober/gui/Smooth.rect(i13, i14, 22, 13, 6, this, dev/sober/gui/GlassScreen.onColor().c(956301311));
        if (i15 == 0) goto L409;
        goto L413;
          L409:
          L413:
        if (i15 == 0) goto L434;
        goto L435;
          L434:
          L435:
        dev/sober/gui/Smooth.rect(i13 + 2, i14 + 2, 9, 9, 4, this, -14935010.c(1));
        this.hit('card', (float) int, (float) int2, (float) int3, 28.0, module);
        if (dev/sober/gui/GlassScreen.hasSettings(module) == 0) goto L558;
        i16 = f12 - 34;
        if (boolean2 == 0) goto L503;
        dev/sober/gui/MonoKit.chevronDown(class_332, (float) i16, (float) int2 + 14.0, this.c(-167772161));
        goto L535;
          L503:
        if (boolean == 0) goto L526;
        goto L529;
          L526:
          L529:
        dev/sober/gui/MonoKit.chevronRight((float) i16, (float) int2 + 14.0, this, -855638017.c(1509949439));
          L535:
        this.hit('expand', (float) i16 - 10, (float) int2, 20.0, 28.0, module);
          L558:
        if (boolean3 != 0) goto L602;
        if (boolean2 != 0) goto L602;
        class_332.method_25294(int + 38, int2 + 28 - 1, int + int3 - 14, int2 + 28, this.c(452984831));
          L602:
        return;
    }
    
    private static boolean hasSettings(Module module) {
            // stack=1 locals=3 len=27
        if (dev/sober/gui/MenuKit.opensMenu(module) != 0) goto L14;
        if (module.bindable() == 0) goto L16;
          L14:
        return 1;
          L16:
        o1 = module.getSettings().iterator();
          L26:
        if (o1.hasNext() == 0) goto L57;
        o2 = ((dev/sober/setting/Setting) o1.next());
        if (o2.isVisible() == 0) goto L54;
        return 1;
          L54:
        goto L26;
          L57:
        return 0;
    }
    
    private GlassScreen$Hit hitAt(double double, double double2) {
            // stack=5 locals=6 len=27
        i5 = this.hits.size() - 1;
          L13:
        if (i5 < 0) goto L61;
        if (((dev/sober/gui/GlassScreen$Hit) this.hits.get(i5)).contains(double, double2) == 0) goto L55;
        return ((dev/sober/gui/GlassScreen$Hit) this.hits.get(i5));
          L55:
        i5 += 255;
        goto L13;
          L61:
        return null;
    }
    
     boolean method_25402(class_11909 class_11909, boolean boolean) {
            // stack=7 locals=12 len=288
        if (dusk/gifts/Packs.press(this, class_11909) == 0) goto L10;
        return 1;
          L10:
        if (this.closing == 0) goto L19;
        return 1;
          L19:
        d3 = class_11909.comp_4798() / (double) this.z;
        d5 = class_11909.comp_4799() / (double) this.z;
        i7 = class_11909.method_74245();
        if (this.binding == null) goto L62;
        this.binding = null;
        return 1;
          L62:
        if (dev/sober/gui/GlassScreen.tab == dev/sober/gui/GlassScreen$Tab.MODULES) goto L80;
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.SKINS) goto L87;
          L80:
        if (this.selected == null) goto L91;
          L87:
        goto L92;
          L91:
          L92:
        i8 = 0;
        if (i8 == 0) goto L125;
        if (this.pane.click(d3 / 0.7599999904632568, d5 / 0.7599999904632568, i7, boolean) == 0) goto L125;
        return 1;
          L125:
        o9 = this.hitAt(d3, d5);
        if (dev/sober/gui/GlassScreen.openStyle != dev/sober/gui/GlassScreen$Open.POPOVER) goto L234;
        if (this.selected == null) goto L234;
        if (o9 == null) goto L183;
        if ('panel'.equals(o9.kind()) != 0) goto L234;
        if ('toggleSel'.equals(o9.kind()) != 0) goto L234;
          L183:
        if (o9 == null) goto L214;
        if (o9.target() != this.selected) goto L214;
        if ('expand'.equals(o9.kind()) != 0) goto L234;
          L214:
        this.selected = null;
        this.pane.show(null);
        if (o9 != null) goto L234;
        return 1;
          L234:
        if (o9 != null) goto L263;
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.SKINS) goto L261;
        this.skins.click(d3, d5, i7);
          L261:
        return 1;
          L263:
        o10 = o9.kind();
        i11 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o10.equals('drag') == 0) goto L513;
        i11 = 0;
        goto L513;
        if (o10.equals('close') == 0) goto L513;
        i11 = 1;
        goto L513;
        if (o10.equals('tab') == 0) goto L513;
        i11 = 2;
        goto L513;
        if (o10.equals('cat') == 0) goto L513;
        i11 = 3;
        goto L513;
        if (o10.equals('expand') == 0) goto L513;
        i11 = 4;
        goto L513;
        if (o10.equals('toggleSel') == 0) goto L513;
        i11 = 5;
        goto L513;
        if (o10.equals('closeSettings') == 0) goto L513;
        i11 = 6;
        goto L513;
        if (o10.equals('back') == 0) goto L513;
        i11 = 7;
        goto L513;
        if (o10.equals('card') == 0) goto L513;
        i11 = 8;
          L513:
        switch (i11) {
          // (switch bodies unparsed)
        }
          L564:
        if (i7 != 0) goto L761;
        this.dragging = 1;
        this.grabX = d3 - (double) dev/sober/gui/GlassScreen.targetX;
        this.grabY = d5 - (double) dev/sober/gui/GlassScreen.targetY;
        goto L761;
          L598:
        this.method_25419();
        goto L761;
          L605:
        if (o9.target() == dev/sober/gui/GlassScreen.tab) goto L628;
        this.switchTab(((dev/sober/gui/GlassScreen$Tab) o9.target()));
          L628:
        dev/sober/gui/UiSounds.click();
        goto L761;
          L634:
        dev/sober/gui/GlassScreen.tab = dev/sober/gui/GlassScreen$Tab.MODULES;
        dev/sober/gui/GlassScreen.category = dusk/gifts/PackLoot.choose(((dev/sober/module/Category) o9.target()), this, dev/sober/gui/GlassScreen.category);
        this.search = '';
        this.selected = null;
        this.pane.show(null);
        this.scroll = 0.0f;
        this.scrollTarget = 0.0f;
        dev/sober/gui/UiSounds.click();
        goto L761;
          L693:
        this.clickModule(((dev/sober/module/Module) o9.target()), 1);
        goto L761;
          L709:
        this.clickModule(((dev/sober/module/Module) o9.target()), 0);
        goto L761;
          L725:
        this.selected = null;
        this.pane.show(null);
        dev/sober/gui/UiSounds.click();
        goto L761;
          L744:
        this.clickModule(((dev/sober/module/Module) o9.target()), i7);
        goto L761;
          L761:
        return 1;
    }
    
    private void clickModule(Module module, int int) {
            // stack=2 locals=3 len=46
        if (int != 2) goto L27;
        if (module.bindable() == 0) goto L17;
        goto L18;
          L17:
          L18:
        module.binding = null;
        dev/sober/gui/UiSounds.click();
        goto L95;
          L27:
        if (int == 1) goto L63;
        if (dev/sober/gui/MenuKit.opensMenu(module) != 0) goto L63;
        module.toggle();
        dev/sober/gui/MenuKit.touch(module);
        dev/sober/gui/UiSounds.moduleToggle(module.isActive());
        dev/sober/SoberClient.CONFIG.save();
        goto L95;
          L63:
        if (this.selected != module) goto L87;
        this.selected = null;
        this.pane.show(null);
        goto L92;
          L87:
        this.select(module);
          L92:
        dev/sober/gui/UiSounds.click();
          L95:
        return;
    }
    
     boolean method_25403(class_11909 class_11909, double double, double double2) {
            // stack=7 locals=10 len=61
        d6 = class_11909.comp_4798() / (double) this.z;
        d8 = class_11909.comp_4799() / (double) this.z;
        if (this.dragging == 0) goto L55;
        dev/sober/gui/GlassScreen.targetX = (float) d6 - this.grabX;
        dev/sober/gui/GlassScreen.targetY = (float) d8 - this.grabY;
        return 1;
          L55:
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.SKINS) goto L78;
        if (this.skins.drag(d6) == 0) goto L78;
        return 1;
          L78:
        if (this.pane.drag(d6 / 0.7599999904632568, d8 / 0.7599999904632568) != 0) goto L111;
        if (this.method_25403(class_11909, double, double2) == 0) goto L115;
          L111:
        goto L116;
          L115:
          L116:
        return 0;
    }
    
     boolean method_25406(class_11909 class_11909) {
            // stack=2 locals=2 len=24
        if (this.dragging == 0) goto L14;
        this.dragging = 0;
        return 1;
          L14:
        this.skins.release();
        if (this.pane.release() != 0) goto L40;
        if (this.method_25406(class_11909) == 0) goto L44;
          L40:
        goto L45;
          L44:
          L45:
        return 0;
    }
    
     boolean method_25401(double double, double double2, double double3, double double4) {
            // stack=9 locals=16 len=109
        d9 = double / (double) this.z;
        d11 = double2 / (double) this.z;
        if (net/minecraft/class_3675.method_15987(this.field_22787.method_22683(), 341) != 0) goto L50;
        if (net/minecraft/class_3675.method_15987(this.field_22787.method_22683(), 345) == 0) goto L54;
          L50:
        goto L55;
          L54:
          L55:
        i13 = 0;
        i14 = net/minecraft/class_3675.method_15987(this.field_22787.method_22683(), 340);
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.SKINS) goto L92;
        this.skins.scroll(double4);
        return 1;
          L92:
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.MODULES) goto L137;
        if (this.selected == null) goto L141;
        if (i13 != 0) goto L137;
        if (Float.compare(this.pane.contentHeight() * 0.7599999904632568, this.expandH - 12.0 + 1.0f) <= 0) goto L141;
          L137:
        goto L142;
          L141:
          L142:
        i15 = 0;
        if (i15 == 0) goto L179;
        if (this.pane.scroll(d9 / 0.7599999904632568, d11 / 0.7599999904632568, double4, i13, i14) == 0) goto L179;
        return 1;
          L179:
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.MODULES) goto L222;
        this.scrollTarget = dev/sober/gui/GlassScreen.clamp(this.scrollTarget - (float) double4 * 30.0, 0.0f, java/lang/Math.max(0.0f, this.content - (float) this.listH));
          L222:
        return 1;
    }
    
     boolean method_25404(class_11908 class_11908) {
            // stack=5 locals=4 len=133
        if (this.closing == 0) goto L9;
        return 1;
          L9:
        i2 = class_11908.comp_4795();
        if (this.binding == null) goto L85;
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
        dev/sober/SoberClient.CONFIG.save();
        return 1;
          L85:
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.SKINS) goto L107;
        if (this.skins.key(i2) == 0) goto L120;
        return 1;
          L107:
        if (this.pane.key(class_11908) == 0) goto L120;
        return 1;
          L120:
        if (i2 != 259) goto L166;
        if (this.search.isEmpty() != 0) goto L166;
        this.search = this.search.substring(0, this.search.length() - 1);
        dev/sober/gui/UiSounds.key(0.699999988079071);
        return 1;
          L166:
        if (i2 != 256) goto L221;
        if (this.search.isEmpty() != 0) goto L192;
        this.search = '';
        goto L219;
          L192:
        if (this.selected == null) goto L215;
        this.selected = null;
        this.pane.show(null);
        goto L219;
          L215:
        this.method_25419();
          L219:
        return 1;
          L221:
        o3 = ((dev/sober/gui/MenuOptions) dev/sober/SoberClient.MODULES.get(class dev/sober/gui/MenuOptions));
        if (o3 == null) goto L272;
        if (i2 != o3.getKey()) goto L272;
        if (this.search.isEmpty() == 0) goto L272;
        if (this.pane.typing() != 0) goto L272;
        this.method_25419();
        return 1;
          L272:
        return this.method_25404(class_11908);
    }
    
     boolean method_25400(class_11905 class_11905) {
            // stack=3 locals=3 len=68
        if (this.closing != 0) goto L14;
        if (class_11905.method_74227() != 0) goto L16;
          L14:
        return 1;
          L16:
        if (dev/sober/gui/GlassScreen.tab != dev/sober/gui/GlassScreen$Tab.SKINS) goto L38;
        this.skins.typed(class_11905.method_74226());
        return 1;
          L38:
        if (this.pane.typed(class_11905) != 0) goto L58;
        if (dev/sober/gui/GlassScreen.tab == dev/sober/gui/GlassScreen$Tab.MODULES) goto L60;
          L58:
        return 1;
          L60:
        o2 = class_11905.method_74226();
        if (this.search.isEmpty() == 0) goto L84;
        if (o2.isBlank() == 0) goto L84;
        return 1;
          L84:
        if (this.search.length() >= 40) goto L137;
        this.search = [lambda: makeConcatWithConstants(this.search, o2)];
        this.selected = null;
        this.pane.show(null);
        this.scroll = 0.0f;
        this.scrollTarget = 0.0f;
        dev/sober/gui/UiSounds.key(1.0f);
          L137:
        return 1;
    }
    
     void method_25419() {
            // stack=2 locals=1 len=17
        if (this.closing != 0) goto L32;
        this.pane.commit();
        this.binding = null;
        this.dragging = 0;
        this.closing = 1;
        dev/sober/gui/UiSounds.close();
          L32:
        return;
    }
    
     void method_25432() {
            // stack=1 locals=1 len=3
        dev/sober/SoberClient.CONFIG.save();
        return;
    }
    
    static void <clinit>() {
            // stack=17 locals=0 len=65
        /* new dev/sober/module/Category[] */
        new array[0] = dev/sober/module/Category.COMBAT;
        new array[1] = dev/sober/module/Category.MOVEMENT;
        new array[2] = dev/sober/module/Category.BASE_FINDING;
        new array[3] = dev/sober/module/Category.DONUT;
        new array[4] = dev/sober/module/Category.VISUALS;
        new array[5] = dev/sober/module/Category.CLIENT;
        new array[6] = dev/sober/module/Category.EMODES;
        new array[7] = dev/sober/module/Category.PACKS;
        dev/sober/gui/GlassScreen.CATS = new array;
        new dev/sober/gui/SettingsPane$Palette(1, -167772161, -1711276033, 1509949439, 452984831, 704643071, 536870911, 1040187391, 788529151, 352321535, 1, 956301311, -218103809, 0, -218103809);
        dev/sober/gui/GlassScreen.PALETTE = new dev/sober/gui/SettingsPane$Palette(1, -167772161, -1711276033, 1509949439, 452984831, 704643071, 536870911, 1040187391, 788529151, 352321535, 1, 956301311, -218103809, 0, -218103809);
        dev/sober/gui/GlassScreen.openStyle = dev/sober/gui/GlassScreen$Open.SIDE;
        dev/sober/gui/GlassScreen.tab = dev/sober/gui/GlassScreen$Tab.MODULES;
        dev/sober/gui/GlassScreen.category = dev/sober/module/Category.COMBAT;
        dev/sober/gui/GlassScreen.targetX = nan;
        dev/sober/gui/GlassScreen.targetY = nan;
        return;
    }
    
    private void moduleList(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=8 locals=6 len=29
        if (dev/sober/gui/GlassScreen.category != dev/sober/module/Category.PACKS) goto L45;
        if (this.search.isEmpty() == 0) goto L45;
        dusk/gifts/Packs.draw(this, class_332, int + 12, int2 + 44, 348, 176, int3, int4);
        return;
          L45:
        this.sober$originalList(class_332, int, int2, int3, int4);
        return;
    }
}
