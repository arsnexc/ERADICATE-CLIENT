// === dev/sober/gui/MenuKit   (dev/sober/gui/MenuKit.class)
final class MenuKit extends java/lang/Object {
    static final class_2960 BRAND;
    static final RenderPipeline ICON_PIPELINE;
    static final int DARK;
    static final int TEXT;
    static final int MUTED;
    static final int FAINT;
    private static final Object[][] THEMES;
    private static final Deque RECENT;
    private static final Map WIDTHS;
    private static final Map FITS;
    private static final Map WRAPS;
    private static class_2960 pendingImage;
    
    private static Map lru(int int) {
            // stack=6 locals=1 len=8
        new dev/sober/gui/MenuKit$1(256, 0.75, 1, int);
        return new dev/sober/gui/MenuKit$1(256, 0.75, 1, int);
    }
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static MenuOptions options() {
            // stack=2 locals=0 len=5
        return ((dev/sober/gui/MenuOptions) dev/sober/SoberClient.MODULES.get(class dev/sober/gui/MenuOptions));
    }
    
    static int accent() {
            // stack=2 locals=0 len=4
        return -16777216 | dev/sober/gui/Theme.accent();
    }
    
    static int alpha(int int, float float) {
            // stack=4 locals=3 len=20
        i2 = java/lang/Math.round((float) int >>> 24 * java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float)));
        return i2 << 24 | int & 16777215;
    }
    
    static int withAlpha(int int, int int2) {
            // stack=3 locals=2 len=14
        return java/lang/Math.max(0, java/lang/Math.min(255, int2)) & 255 << 24 | int & 16777215;
    }
    
    static int lerp(int int, int int2, float float) {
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
        return java/lang/Math.round((float) i3 + (float) i7 - i3 * float) << 24 | java/lang/Math.round((float) i4 + (float) i8 - i4 * float) << 16 | java/lang/Math.round((float) i5 + (float) i9 - i5 * float) << 8 | java/lang/Math.round((float) i6 + (float) i10 - i6 * float);
    }
    
    static float quint(float float) {
            // stack=3 locals=2 len=22
        float = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float));
        f1 = 1.0f - float;
        return 1.0f - f1 * f1 * f1 * f1 * f1;
    }
    
    static float approach(float float, float float2, float float3, float float4) {
            // stack=5 locals=5 len=29
        f4 = float + float2 - float * 1.0f - (float) java/lang/Math.exp((double) (-float4) * float3 * dev/sober/gui/Theme.animationSpeed());
        if (Float.compare(java/lang/Math.abs(f4 - float2), 0.0020000000949949026) >= 0) goto L40;
        goto L42;
          L40:
          L42:
        return f4;
    }
    
    static void text(class_332 class_332, String s, float float, float float2, float float3, int int, boolean boolean) {
            // stack=7 locals=7 len=9
        dev/sober/gui/ScreenStyle.crisp(class_332, s, float, float2, float3, int, boolean);
        return;
    }
    
    static float width(String s, float float, boolean boolean) {
            // stack=3 locals=6 len=36
        if (s == null) goto L74;
        if (s.isEmpty() != 0) goto L74;
        o3 = [lambda: makeConcatWithConstants(dev/sober/gui/Theme.crispFile(boolean), float, s)];
        o4 = ((java/lang/Float) dev/sober/gui/MenuKit.WIDTHS.get(o3));
        if (o4 == null) goto L48;
        return o4.floatValue();
          L48:
        f5 = dev/sober/gui/ScreenStyle.crispWidth(s, float, boolean);
        dev/sober/gui/MenuKit.WIDTHS.put(o3, java/lang/Float.valueOf(f5));
        return f5;
          L74:
        return 0.0f;
    }
    
    static void centered(class_332 class_332, String s, float float, float float2, float float3, int int, boolean boolean) {
            // stack=7 locals=7 len=16
        dev/sober/gui/MenuKit.text(class_332, s, float - dev/sober/gui/MenuKit.width(s, float3, boolean) / 2.0f, float2, float3, int, boolean);
        return;
    }
    
    static String fit(String s, float float, float float2, boolean boolean) {
            // stack=4 locals=9 len=88
        if (s != null) goto L7;
        return '';
          L7:
        if (Float.compare(float, 8.0) >= 0) goto L17;
        return '';
          L17:
        if (Float.compare(dev/sober/gui/MenuKit.width(s, float2, boolean), float) > 0) goto L30;
        return s;
          L30:
        o4 = [lambda: makeConcatWithConstants(dev/sober/gui/Theme.crispFile(boolean), float2, java/lang/Math.round(float * 2.0f), s)];
        o5 = ((java/lang/String) dev/sober/gui/MenuKit.FITS.get(o4));
        if (o5 == null) goto L72;
        return o5;
          L72:
        i6 = 0;
        i7 = s.length();
          L81:
        if (i6 >= i7) goto L140;
        i8 = i6 + i7 + 1 / 2;
        if (Float.compare(dev/sober/gui/MenuKit.width([lambda: makeConcatWithConstants(s.substring(0, i8).trim())], float2, boolean), float) > 0) goto L131;
        i6 = i8;
        goto L137;
          L131:
        i7 = i8 - 1;
          L137:
        goto L81;
          L140:
        i8 = [lambda: makeConcatWithConstants(s.substring(0, i6).trim())];
        dev/sober/gui/MenuKit.FITS.put(o4, i8);
        return i8;
    }
    
    static String tail(String s, float float, float float2, boolean boolean) {
            // stack=3 locals=7 len=44
        if (Float.compare(dev/sober/gui/MenuKit.width(s, float2, boolean), float) > 0) goto L13;
        return s;
          L13:
        i4 = 0;
        i5 = s.length();
          L22:
        if (i4 >= i5) goto L70;
        i6 = i4 + i5 / 2;
        if (Float.compare(dev/sober/gui/MenuKit.width(s.substring(i6), float2, boolean), float) > 0) goto L61;
        i5 = i6;
        goto L67;
          L61:
        i4 = i6 + 1;
          L67:
        goto L22;
          L70:
        return s.substring(i4);
    }
    
    static List wrap(String s, float float, float float2, boolean boolean) {
            // stack=4 locals=7 len=41
        if (s == null) goto L78;
        if (s.isEmpty() != 0) goto L78;
        o4 = [lambda: makeConcatWithConstants(dev/sober/gui/Theme.crispFile(boolean), float2, java/lang/Math.round(float * 2.0f), s)];
        o5 = ((java/util/List) dev/sober/gui/MenuKit.WRAPS.get(o4));
        if (o5 == null) goto L53;
        return o5;
          L53:
        o6 = dev/sober/gui/MenuKit.wrapUncached(s, float, float2, boolean);
        dev/sober/gui/MenuKit.WRAPS.put(o4, o6);
        return o6;
          L78:
        new java/util/ArrayList();
        return new java/util/ArrayList();
    }
    
    private static List wrapUncached(String s, float float, float float2, boolean boolean) {
            // stack=3 locals=11 len=72
        new java/util/ArrayList();
        o4 = new java/util/ArrayList();
        new java/lang/StringBuilder();
        o5 = new java/lang/StringBuilder();
        o6 = s.split(' ');
        i7 = o6.length;
        i8 = 0;
          L35:
        if (i8 >= i7) goto L138;
        o9 = o6[i8];
        if (o5.isEmpty() == 0) goto L62;
        goto L74;
          L62:
          L74:
        o10 = [lambda: makeConcatWithConstants(java/lang/String.valueOf(o5), o9)];
        if (Float.compare(dev/sober/gui/MenuKit.width(o10, float2, boolean), float) <= 0) goto L121;
        if (o5.isEmpty() != 0) goto L121;
        o4.add(o5.toString());
        new java/lang/StringBuilder(o9);
        o5 = new java/lang/StringBuilder(o9);
        goto L132;
          L121:
        new java/lang/StringBuilder(o10);
        o5 = new java/lang/StringBuilder(o10);
          L132:
        i8 += 1;
        goto L35;
          L138:
        if (o5.isEmpty() != 0) goto L157;
        o4.add(o5.toString());
          L157:
        return o4;
    }
    
    static String label(String s) {
            // stack=2 locals=1 len=4
        return s.toUpperCase(java/util/Locale.ROOT);
    }
    
    static void panel(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float) {
            // stack=8 locals=8 len=84
        if (int3 <= 0) goto L166;
        if (int4 <= 0) goto L166;
        if (Float.compare(float, 0.009999999776482582) <= 0) goto L166;
        if (dev/sober/gui/Theme.liquidGlass() == 0) goto L43;
        dev/sober/gui/Smooth.frost(class_332, int, int2, int3, int4, int5, float, -1508567784);
        goto L166;
          L43:
        i7 = dev/sober/gui/Theme.fill(-484893920);
        i7 = dev/sober/gui/MenuKit.withAlpha(i7, java/lang/Math.round((float) i7 >>> 24 * ((java/lang/Integer) dev/sober/gui/MenuKit.options().glassOpacity.get()).intValue() / 100.0));
        dev/sober/gui/Smooth.rect(class_332, int, int2 + 2, int3, int4 + 2, int5, dev/sober/gui/MenuKit.alpha(805306368, float));
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, dev/sober/gui/MenuKit.alpha(i7, float));
        dev/sober/gui/Smooth.sheen(class_332, int, int2, int3, int4, int5, dev/sober/gui/MenuKit.alpha(318767103, float));
        dev/sober/gui/Smooth.outline(class_332, int, int2, int3, int4, int5, dev/sober/gui/MenuKit.alpha(620756991, float));
          L166:
        return;
    }
    
    static void shadow(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float) {
            // stack=7 locals=7 len=9
        dev/sober/gui/ScreenStyle.shadow(class_332, int, int2, int3, int4, int5, float);
        return;
    }
    
    static void well(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float, float float2) {
            // stack=9 locals=8 len=27
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, dev/sober/gui/MenuKit.alpha(dev/sober/gui/MenuKit.lerp(318767103, 553648127, float), float2));
        dev/sober/gui/Smooth.outline(class_332, int, int2, int3, int4, int5, dev/sober/gui/MenuKit.alpha(dev/sober/gui/MenuKit.lerp(486539263, 889192447, float), float2));
        return;
    }
    
    static void toggle(class_332 class_332, float float, float float2, float float3, float float4, float float5, float float6) {
            // stack=9 locals=14 len=125
        i7 = java/lang/Math.round(float);
        i8 = java/lang/Math.round(float2);
        i9 = java/lang/Math.round(float3);
        i10 = java/lang/Math.round(float4);
        i11 = dev/sober/gui/MenuKit.accent();
        if (Float.compare(float5, 0.009999999776482582) <= 0) goto L81;
        dev/sober/gui/Smooth.glow(class_332, i7 + i9 / 2, i8 + i10 / 2, java/lang/Math.round((float) i9 * 0.75), dev/sober/gui/MenuKit.alpha(dev/sober/gui/MenuKit.withAlpha(i11, 85), float5 * float6));
          L81:
        dev/sober/gui/Smooth.rect(class_332, i7, i8, i9, i10, i10 / 2, dev/sober/gui/MenuKit.alpha(dev/sober/gui/MenuKit.lerp(1023410175, i11, float5), float6));
        if (Float.compare(float5, 0.9900000095367432) >= 0) goto L150;
        dev/sober/gui/Smooth.outline(class_332, i7, i8, i9, i10, i10 / 2, dev/sober/gui/MenuKit.alpha(587202559, 1.0f - float5 * float6));
          L150:
        i12 = i10 - 4;
        i13 = java/lang/Math.round((float) i7 + 2 + (float) i9 - i12 - 4 * float5);
        dev/sober/gui/Smooth.rect(class_332, i13, i8 + 3, i12, i12, i12 / 2, dev/sober/gui/MenuKit.alpha(939524096, float6));
        dev/sober/gui/Smooth.rect(class_332, i13, i8 + 2, i12, i12, i12 / 2, dev/sober/gui/MenuKit.alpha(-855051, float6));
        return;
    }
    
    static void chip(class_332 class_332, String s, float float, float float2, float float3, float float4) {
            // stack=8 locals=8 len=56
        f6 = dev/sober/gui/MenuKit.width(s, float3, 1) + 10.0;
        f7 = 8.399999618530273 * float3 + 6.0;
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(float), java/lang/Math.round(float2), java/lang/Math.round(f6), java/lang/Math.round(f7), 4, dev/sober/gui/MenuKit.alpha(1510606354, float4));
        dev/sober/gui/Smooth.outline(class_332, java/lang/Math.round(float), java/lang/Math.round(float2), java/lang/Math.round(f6), java/lang/Math.round(f7), 4, dev/sober/gui/MenuKit.alpha(822083583, float4));
        dev/sober/gui/MenuKit.text(class_332, s, float + 5.0, float2 + 3.0, float3, dev/sober/gui/MenuKit.alpha(-420285451, float4), 1);
        return;
    }
    
    static float chipWidth(String s, float float) {
            // stack=3 locals=2 len=7
        return dev/sober/gui/MenuKit.width(s, float, 1) + 10.0;
    }
    
    static void hint(class_332 class_332, float float, float float2, String s, String s2, float float3) {
            // stack=7 locals=6 len=26
        dev/sober/gui/MenuKit.chip(class_332, s, float, float2, 0.6200000047683716, float3);
        dev/sober/gui/MenuKit.text(class_332, s2, float + dev/sober/gui/MenuKit.chipWidth(s, 0.6200000047683716) + 4.0, float2 + 3.0, 0.6600000262260437, dev/sober/gui/MenuKit.alpha(-4012338, float3), 0);
        return;
    }
    
    static float hintWidth(String s, String s2) {
            // stack=4 locals=2 len=11
        return dev/sober/gui/MenuKit.chipWidth(s, 0.6200000047683716) + 4.0 + dev/sober/gui/MenuKit.width(s2, 0.6600000262260437, 0);
    }
    
    static void brand(class_332 class_332, float float, float float2, float float3, float float4) {
            // stack=6 locals=5 len=30
        dev/sober/gui/Smooth.glow(class_332, java/lang/Math.round(float + float3 / 2.0f), java/lang/Math.round(float2 + float3 / 2.0f), java/lang/Math.round(float3 * 0.8500000238418579), dev/sober/gui/MenuKit.alpha(777384181, float4));
        dev/sober/gui/Smooth.brandCrisp(class_332, float, float2, float3, dev/sober/gui/MenuKit.alpha(1, float4));
        return;
    }
    
    static void tooltip(class_332 class_332, String s, int int, int int2, int int3, int int4, float float) {
            // stack=8 locals=7 len=10
        dev/sober/gui/MenuKit.tooltip(class_332, s, int, int2, int3, int4, float, 0);
        return;
    }
    
    static void tooltip(class_332 class_332, String s, int int, int int2, int int3, int int4, float float, boolean boolean) {
            // stack=8 locals=17 len=147
        if (s == null) goto L322;
        if (s.isEmpty() != 0) goto L322;
        if (Float.compare(float, 0.009999999776482582) <= 0) goto L322;
        o8 = dev/sober/gui/MenuKit.wrap(s, 190.0, 0.7200000286102295, 0);
        f9 = 0.0f;
        o10 = o8.iterator();
          L45:
        if (o10.hasNext() == 0) goto L86;
        o11 = ((java/lang/String) o10.next());
        f9 = java/lang/Math.max(f9, dev/sober/gui/MenuKit.width(o11, 0.7200000286102295, 0));
        goto L45;
          L86:
        o10 = java/lang/Math.round(f9 + 14.0);
        o11 = o8.size() * 10 + 9;
        i12 = java/lang/Math.max(4, java/lang/Math.min(int + 12, int3 - o10 - 4));
        i13 = java/lang/Math.max(4, java/lang/Math.min(int2 + 14, int4 - o11 - 4));
        if (boolean == 0) goto L176;
        goto L179;
          L176:
          L179:
        dev/sober/gui/Smooth.rect(i12, i13 + 2, o10, o11, 9, 402653184, dev/sober/gui/MenuKit.alpha(1342177280, float));
        if (boolean == 0) goto L209;
        goto L212;
          L209:
          L212:
        dev/sober/gui/Smooth.rect(i12, i13, o10, o11, 9, -50331649, dev/sober/gui/MenuKit.alpha(-267382766, float));
        dev/sober/gui/Smooth.rim(class_332, i12, i13, o10, o11, 9, float);
        f14 = (float) i13 + 5;
        o15 = o8.iterator();
          L252:
        if (o15.hasNext() == 0) goto L322;
        o16 = ((java/lang/String) o15.next());
        if (boolean == 0) goto L299;
        goto L302;
          L299:
          L302:
        dev/sober/gui/MenuKit.text(o16, (float) i12 + 7, f14, 0.7200000286102295, -14935010, dev/sober/gui/MenuKit.alpha(-1644308, float), 0);
        f14 = f14 + 10.0;
        goto L252;
          L322:
        return;
    }
    
    static void background(class_332 class_332, class_310 class_310, int int, int int2, float float, boolean boolean) {
            // stack=9 locals=10 len=75
        o6 = dev/sober/gui/MenuKit.options();
        if (boolean == 0) goto L31;
        if (((java/lang/Boolean) o6.blur.get()).booleanValue() == 0) goto L31;
        class_332.method_71278();
          L31:
        i7 = dev/sober/gui/Theme.liquidGlass();
        if (i7 == 0) goto L73;
        goto L74;
          L73:
          L74:
        i8 = java/lang/Math.round(0.44999998807907104 * 1.0f);
        class_332.method_25294(0, 0, int, int2, dev/sober/gui/MenuKit.withAlpha(526861, i8));
        if (i7 == 0) goto L163;
        f9 = (float) ((java/lang/Integer) o6.glassTint.get()).intValue() / 100.0 * float;
        class_332.method_25296(0, 0, int, int2, dev/sober/gui/MenuKit.withAlpha(dev/sober/gui/Theme.glassTint(), java/lang/Math.round(80.0 * f9)), dev/sober/gui/MenuKit.withAlpha(656912, java/lang/Math.round(112.0 * f9)));
          L163:
        return;
    }
    
    static Icons$Icon icon(Category category) {
            // stack=2 locals=1 len=21
        switch (dev/sober/gui/MenuKit$2.$SwitchMap$dev$sober$module$Category[category.ordinal()]) {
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
        return dev/sober/gui/Icons$Icon.COLUMNS;
    }
    
    static Icons$Icon icon(Module module) {
            // stack=2 locals=2 len=233
        o1 = module.name.toLowerCase(java/util/Locale.ROOT);
        if (o1.equals('sky') == 0) goto L25;
        return dev/sober/gui/Icons$Icon.MOON;
          L25:
        if (o1.contains('glint') == 0) goto L39;
        return dev/sober/gui/Icons$Icon.SPARKLE;
          L39:
        if (o1.contains('accessories') != 0) goto L59;
        if (o1.contains('crown') == 0) goto L63;
          L59:
        return dev/sober/gui/Icons$Icon.CROWN;
          L63:
        if (o1.contains('crosshair') == 0) goto L77;
        return dev/sober/gui/Icons$Icon.CROSSHAIR;
          L77:
        if (o1.contains('freecam') == 0) goto L91;
        return dev/sober/gui/Icons$Icon.CAMERA;
          L91:
        if (o1.contains('jump circle') == 0) goto L105;
        return dev/sober/gui/Icons$Icon.RINGS;
          L105:
        if (o1.contains('name tag') == 0) goto L119;
        return dev/sober/gui/Icons$Icon.TAG;
          L119:
        if (o1.contains('skin') == 0) goto L133;
        return dev/sober/gui/Icons$Icon.PERSON;
          L133:
        if (o1.contains('swing') == 0) goto L147;
        return dev/sober/gui/Icons$Icon.SWING;
          L147:
        if (o1.contains('weather') == 0) goto L161;
        return dev/sober/gui/Icons$Icon.CLOUD;
          L161:
        if (o1.contains('key') != 0) goto L181;
        if (o1.contains('typing') == 0) goto L185;
          L181:
        return dev/sober/gui/Icons$Icon.KEY;
          L185:
        if (o1.contains('blur') != 0) goto L225;
        if (o1.contains('speed') != 0) goto L225;
        if (o1.contains('fly') != 0) goto L225;
        if (o1.contains('sprint') == 0) goto L229;
          L225:
        return dev/sober/gui/Icons$Icon.SPEED;
          L229:
        if (o1.contains('look') != 0) goto L269;
        if (o1.contains('esp') != 0) goto L269;
        if (o1.contains('inspector') != 0) goto L269;
        if (o1.contains('hider') == 0) goto L273;
          L269:
        return dev/sober/gui/Icons$Icon.EYE;
          L273:
        if (o1.contains('overlay') != 0) goto L303;
        if (o1.contains('model') != 0) goto L303;
        if (o1.contains('chunk') == 0) goto L307;
          L303:
        return dev/sober/gui/Icons$Icon.CUBE;
          L307:
        if (o1.contains('tool') != 0) goto L327;
        if (o1.contains('mine') == 0) goto L331;
          L327:
        return dev/sober/gui/Icons$Icon.PICKAXE;
          L331:
        if (o1.contains('sell') != 0) goto L371;
        if (o1.contains('shop') != 0) goto L371;
        if (o1.contains('auction') != 0) goto L371;
        if (o1.contains('inventory') == 0) goto L375;
          L371:
        return dev/sober/gui/Icons$Icon.CHEST;
          L375:
        if (o1.contains('beam') != 0) goto L405;
        if (o1.contains('live') != 0) goto L405;
        if (o1.contains('notifier') == 0) goto L409;
          L405:
        return dev/sober/gui/Icons$Icon.PULSE;
          L409:
        if (o1.contains('hud') != 0) goto L449;
        if (o1.contains('menu') != 0) goto L449;
        if (o1.contains('spotify') != 0) goto L449;
        if (o1.contains('map') == 0) goto L453;
          L449:
        return dev/sober/gui/Icons$Icon.WINDOW;
          L453:
        if (o1.contains('click gui') != 0) goto L473;
        if (o1.contains('ribbon') == 0) goto L477;
          L473:
        return dev/sober/gui/Icons$Icon.GRID;
          L477:
        if (o1.contains('config') == 0) goto L491;
        return dev/sober/gui/Icons$Icon.COLUMNS;
          L491:
        if (o1.contains('totem') != 0) goto L521;
        if (o1.contains('crystal') != 0) goto L521;
        if (o1.contains('anchor') == 0) goto L525;
          L521:
        return dev/sober/gui/Icons$Icon.SPARKLE;
          L525:
        if (o1.contains('rtp') != 0) goto L555;
        if (o1.contains('relog') != 0) goto L555;
        goto L558;
          L555:
          L558:
        return dev/sober/gui/Icons$Icon.CHEVRONS;
    }
    
    static void iconBox(class_332 class_332, Module module, float float, float float2, float float3, float float4, float float5) {
            // stack=9 locals=13 len=109
        i7 = java/lang/Math.round(float);
        i8 = java/lang/Math.round(float2);
        i9 = java/lang/Math.round(float3);
        i10 = java/lang/Math.max(3, java/lang/Math.round(float3 * 0.30000001192092896));
        i11 = dev/sober/gui/MenuKit.accent();
        if (Float.compare(float4, 0.009999999776482582) <= 0) goto L90;
        dev/sober/gui/Smooth.glow(class_332, i7 + i9 / 2, i8 + i9 / 2, java/lang/Math.round(float3 * 0.949999988079071), dev/sober/gui/MenuKit.alpha(dev/sober/gui/MenuKit.withAlpha(i11, 80), float4 * float5));
          L90:
        dev/sober/gui/Smooth.rect(class_332, i7, i8, i9, i9, i10, dev/sober/gui/MenuKit.alpha(dev/sober/gui/MenuKit.lerp(318767103, dev/sober/gui/MenuKit.withAlpha(i11, 68), float4), float5));
        dev/sober/gui/Smooth.outline(class_332, i7, i8, i9, i9, i10, dev/sober/gui/MenuKit.alpha(dev/sober/gui/MenuKit.lerp(587202559, dev/sober/gui/MenuKit.withAlpha(i11, 144), float4), float5));
        i12 = java/lang/Math.round(float3 * 0.5199999809265137);
        dev/sober/gui/Icons.draw(class_332, dev/sober/gui/MenuKit.icon(module), i7 + i9 - i12 / 2, i8 + i9 - i12 / 2, i12, dev/sober/gui/MenuKit.alpha(dev/sober/gui/MenuKit.lerp(-420285451, dev/sober/gui/MenuKit.lerp(i11, 1, 0.550000011920929), float4), float5));
        return;
    }
    
    static void touch(Module module) {
            // stack=2 locals=1 len=18
        if (module == null) goto L47;
        dev/sober/gui/MenuKit.RECENT.remove(module);
        dev/sober/gui/MenuKit.RECENT.addFirst(module);
          L23:
        if (dev/sober/gui/MenuKit.RECENT.size() <= 4) goto L47;
        dev/sober/gui/MenuKit.RECENT.removeLast();
        goto L23;
          L47:
        return;
    }
    
    static List recent() {
            // stack=3 locals=0 len=5
        new java/util/ArrayList(dev/sober/gui/MenuKit.RECENT);
        return new java/util/ArrayList(dev/sober/gui/MenuKit.RECENT);
    }
    
    static int count(Category category) {
            // stack=2 locals=4 len=21
        i1 = 0;
        o2 = dev/sober/SoberClient.MODULES.all().iterator();
          L14:
        if (o2.hasNext() == 0) goto L47;
        o3 = ((dev/sober/module/Module) o2.next());
        if (o3.category != category) goto L44;
        i1 += 1;
          L44:
        goto L14;
          L47:
        return i1;
    }
    
    static boolean opensMenu(Module module) {
            // stack=1 locals=1 len=15
        if ((module instanceof dev/sober/gui/MenuOptions) != 0) goto L19;
        if (0 != 0) goto L19;
        if (0 == 0) goto L23;
          L19:
        goto L24;
          L23:
          L24:
        return 0;
    }
    
    static class_437 menu() {
            // stack=2 locals=0 len=4
        new dev/sober/gui/PanelScreen();
        return new dev/sober/gui/PanelScreen();
    }
    
    static int presetCount(Module module) {
            // stack=1 locals=2 len=17
        if ((module instanceof dev/sober/module/Presets) == 0) goto L19;
        o1 = ((dev/sober/module/Presets) module);
        return o1.presetCount();
          L19:
        if ((module instanceof dev/sober/gui/MenuOptions) == 0) goto L33;
        goto L34;
          L33:
          L34:
        return 0;
    }
    
    static int themeCount() {
            // stack=1 locals=0 len=3
        return dev/sober/gui/MenuKit.THEMES.length;
    }
    
    static int themeColor(int int) {
            // stack=2 locals=4 len=22
        o3 = dev/sober/gui/MenuKit.THEMES[int][1];
        if ((o3 instanceof dev/sober/render/Color) == 0) goto L31;
        o2 = ((dev/sober/render/Color) o3);
        i1 = o2.packed() & 16777215;
        goto L33;
          L31:
        i1 = 1;
          L33:
        return i1;
    }
    
    static String themeName(int int) {
            // stack=2 locals=1 len=7
        return ((java/lang/String) dev/sober/gui/MenuKit.THEMES[int][0]);
    }
    
    static String presetName(Module module, int int) {
            // stack=2 locals=3 len=17
        if ((module instanceof dev/sober/module/Presets) == 0) goto L22;
        o2 = ((dev/sober/module/Presets) module);
        goto L32;
          L22:
          L32:
        return ((java/lang/String) dev/sober/gui/MenuKit.THEMES[int][0]);
    }
    
    static boolean presetActive(Module module, int int) {
            // stack=2 locals=6 len=49
        if ((module instanceof dev/sober/module/Presets) == 0) goto L20;
        o2 = ((dev/sober/module/Presets) module);
        return o2.presetActive(int);
          L20:
        o3 = dev/sober/gui/MenuKit.options();
        o4 = dev/sober/gui/MenuKit.THEMES[int][1];
        if ((o4 instanceof dev/sober/gui/MenuOptions$AccentMode) == 0) goto L68;
        o5 = ((dev/sober/gui/MenuOptions$AccentMode) o4);
        if (o3.accentMode.get() != o5) goto L64;
        goto L104;
          L64:
        goto L104;
          L68:
        if (o3.accentMode.get() != dev/sober/gui/MenuOptions$AccentMode.Static) goto L103;
        if (((dev/sober/render/Color) o3.accent.get()).equals(o4) == 0) goto L103;
        goto L104;
          L103:
          L104:
        return 0;
    }
    
    static String presetDescription(Module module) {
            // stack=1 locals=2 len=11
        if ((module instanceof dev/sober/module/Presets) == 0) goto L21;
        o1 = ((dev/sober/module/Presets) module);
        goto L24;
          L21:
          L24:
        return 'Applies this accent color to the menus and the HUD.';
    }
    
    static class_1799 presetIcon(Module module, int int) {
            // stack=3 locals=4 len=36
        dev/sober/gui/MenuKit.pendingImage = null;
        if ((module instanceof dev/sober/module/Presets) == 0) goto L37;
        o3 = ((dev/sober/module/Presets) module);
        dev/sober/gui/MenuKit.pendingImage = o3.presetImage(int);
        o2 = o3.presetIcon(int);
        goto L78;
          L37:
        if ((module instanceof dev/sober/gui/MenuOptions) == 0) goto L74;
        dev/sober/gui/MenuKit.pendingImage = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(((java/lang/String) dev/sober/gui/MenuKit.THEMES[int][0]).toLowerCase(java/util/Locale.ROOT))]);
          L74:
        o2 = net/minecraft/class_1799.field_8037;
          L78:
        return o2;
    }
    
    static boolean presetIcons(Module module) {
            // stack=2 locals=2 len=28
        if ((module instanceof dev/sober/gui/MenuOptions) == 0) goto L9;
        return 1;
          L9:
        if ((module instanceof dev/sober/module/Presets) == 0) goto L58;
        o1 = ((dev/sober/module/Presets) module);
        if (((dev/sober/module/Presets) module).presetCount() <= 1) goto L58;
        if (o1.presetIcon(1).method_7960() == 0) goto L54;
        if (o1.presetImage(1) == null) goto L58;
          L54:
        goto L59;
          L58:
          L59:
        return 0;
    }
    
    static void presetItem(class_332 class_332, class_1799 class_1799, float float, float float2, float float3) {
            // stack=14 locals=7 len=93
        o5 = dev/sober/gui/MenuKit.pendingImage;
        dev/sober/gui/MenuKit.pendingImage = null;
        if (o5 == null) goto L97;
        o6 = class_332.method_51448();
        o6.pushMatrix();
        o6.translate(float - float3 / 2.0f, float2 - float3 / 2.0f);
        o6.scale(float3 / 64.0, float3 / 64.0);
        class_332.method_25293(net/minecraft/class_10799.field_56883, o5, 0, 0, 0.0f, 0.0f, 64, 64, 64, 64, 64, 64, 1);
        o6.popMatrix();
        goto L165;
          L97:
        if (class_1799.method_7960() != 0) goto L165;
        o6 = class_332.method_51448();
        o6.pushMatrix();
        o6.translate(float - float3 / 2.0f, float2 - float3 / 2.0f);
        o6.scale(float3 / 16.0, float3 / 16.0);
        class_332.method_51427(class_1799, 0, 0);
        o6.popMatrix();
          L165:
        return;
    }
    
    static void selectPreset(Module module, int int) {
            // stack=3 locals=6 len=57
        if ((module instanceof dev/sober/module/Presets) == 0) goto L22;
        o2 = ((dev/sober/module/Presets) module);
        o2.selectPreset(int);
        goto L111;
          L22:
        o3 = dev/sober/gui/MenuKit.options();
        o4 = dev/sober/gui/MenuKit.THEMES[int][1];
        if ((o4 instanceof dev/sober/gui/MenuOptions$AccentMode) == 0) goto L62;
        o5 = ((dev/sober/gui/MenuOptions$AccentMode) o4);
        o3.accentMode.set(o5);
        goto L111;
          L62:
        o3.accentMode.set(dev/sober/gui/MenuOptions$AccentMode.Static);
        o3.accent.set(((dev/sober/render/Color) o4));
        if (dev/sober/gui/MenuKit.THEMES[int].length <= 2) goto L111;
        o3.panelColor.set(((dev/sober/render/Color) dev/sober/gui/MenuKit.THEMES[int][2]));
          L111:
        dev/sober/gui/LivePalette.choose(module, int);
        return;
    }
    
    static String keyName(int int) {
            // stack=2 locals=1 len=10
        if (int >= 0) goto L10;
        goto L25;
          L10:
          L25:
        return net/minecraft/class_3675$class_307.field_1668.method_1447(int).method_27445().getString();
    }
    
    static void openLink(String s) {
            // stack=4 locals=2 len=17
        if (s == null) goto L38;
        if (s.isEmpty() != 0) goto L38;
        net/minecraft/class_156.method_668().method_673(java/net/URI.create(s));
        goto L38;
        o1 = <stack-empty>;
        dev/sober/SoberClient.LOG.warn('Could not open {}', s, o1);
          L38:
        return;
    }
    
    static void <clinit>() {
            // stack=12 locals=0 len=443
        dev/sober/gui/MenuKit.BRAND = net/minecraft/class_2960.method_60655('sober', 'textures/gui/brand.png');
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        dev/sober/gui/MenuKit.ICON_PIPELINE = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sober', 'icon_sdf')).withVertexShader(net/minecraft/class_2960.method_60656('core/position_tex_color')).withFragmentShader(net/minecraft/class_2960.method_60655('sober', 'icon_sdf')).withUniform('DynamicTransforms', net/minecraft/class_10789.field_60031).withUniform('Projection', net/minecraft/class_10789.field_60031).withSampler('Sampler0').withBlend(com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withVertexFormat(net/minecraft/class_290.field_1575, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382).build();
        /* new [Ljava/lang/Object;[] */
        /* new java/lang/Object[] */
        new array[0] = 'Mono';
        new dev/sober/render/Color(255, 255, 255, 255);
        new array[1] = new dev/sober/render/Color(255, 255, 255, 255);
        new dev/sober/render/Color(8, 8, 10, 255);
        new array[2] = new dev/sober/render/Color(8, 8, 10, 255);
        0[3] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Graphite';
        new dev/sober/render/Color(205, 210, 220, 255);
        new array[1] = new dev/sober/render/Color(205, 210, 220, 255);
        new dev/sober/render/Color(22, 23, 27, 255);
        new array[2] = new dev/sober/render/Color(22, 23, 27, 255);
        1[3] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Midnight';
        new dev/sober/render/Color(120, 150, 255, 255);
        new array[1] = new dev/sober/render/Color(120, 150, 255, 255);
        new dev/sober/render/Color(10, 12, 26, 255);
        new array[2] = new dev/sober/render/Color(10, 12, 26, 255);
        2[3] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Ice';
        new dev/sober/render/Color(150, 215, 255, 255);
        new array[1] = new dev/sober/render/Color(150, 215, 255, 255);
        new dev/sober/render/Color(9, 14, 20, 255);
        new array[2] = new dev/sober/render/Color(9, 14, 20, 255);
        3[3] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Mint';
        new dev/sober/render/Color(110, 245, 190, 255);
        new array[1] = new dev/sober/render/Color(110, 245, 190, 255);
        new dev/sober/render/Color(8, 16, 14, 255);
        new array[2] = new dev/sober/render/Color(8, 16, 14, 255);
        4[3] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Gold';
        new dev/sober/render/Color(255, 200, 70, 255);
        new array[1] = new dev/sober/render/Color(255, 200, 70, 255);
        new dev/sober/render/Color(16, 13, 8, 255);
        new array[2] = new dev/sober/render/Color(16, 13, 8, 255);
        5[3] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Rose';
        new dev/sober/render/Color(255, 130, 160, 255);
        new array[1] = new dev/sober/render/Color(255, 130, 160, 255);
        new dev/sober/render/Color(18, 10, 14, 255);
        new array[2] = new dev/sober/render/Color(18, 10, 14, 255);
        6[3] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Ember';
        new dev/sober/render/Color(255, 96, 64, 255);
        new array[1] = new dev/sober/render/Color(255, 96, 64, 255);
        new dev/sober/render/Color(18, 9, 8, 255);
        new array[2] = new dev/sober/render/Color(18, 9, 8, 255);
        7[3] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Lavender';
        new dev/sober/render/Color(176, 140, 240, 255);
        new array[1] = new dev/sober/render/Color(176, 140, 240, 255);
        8[2] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Blossom';
        new dev/sober/render/Color(255, 111, 181, 255);
        new array[1] = new dev/sober/render/Color(255, 111, 181, 255);
        9[2] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Amethyst';
        new dev/sober/render/Color(167, 121, 255, 255);
        new array[1] = new dev/sober/render/Color(167, 121, 255, 255);
        10[2] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Ocean';
        new dev/sober/render/Color(79, 163, 255, 255);
        new array[1] = new dev/sober/render/Color(79, 163, 255, 255);
        11[2] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Crimson';
        new dev/sober/render/Color(232, 58, 74, 255);
        new array[1] = new dev/sober/render/Color(232, 58, 74, 255);
        12[2] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Jade';
        new dev/sober/render/Color(63, 214, 155, 255);
        new array[1] = new dev/sober/render/Color(63, 214, 155, 255);
        13[2] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Sunset';
        new dev/sober/render/Color(255, 150, 60, 255);
        new array[1] = new dev/sober/render/Color(255, 150, 60, 255);
        14[2] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Rainbow';
        new array[1] = dev/sober/gui/MenuOptions$AccentMode.Rainbow;
        15[2] = new array;
        /* new java/lang/Object[] */
        new array[0] = 'Galaxy';
        new array[1] = dev/sober/gui/MenuOptions$AccentMode.Galaxy;
        16[2] = new array;
        dev/sober/gui/MenuKit.THEMES = new array;
        new java/util/ArrayDeque();
        dev/sober/gui/MenuKit.RECENT = new java/util/ArrayDeque();
        dev/sober/gui/MenuKit.WIDTHS = dev/sober/gui/MenuKit.lru(6000);
        dev/sober/gui/MenuKit.FITS = dev/sober/gui/MenuKit.lru(2000);
        dev/sober/gui/MenuKit.WRAPS = dev/sober/gui/MenuKit.lru(600);
        return;
    }
}
