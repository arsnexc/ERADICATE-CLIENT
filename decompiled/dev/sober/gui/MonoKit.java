// === dev/sober/gui/MonoKit   (dev/sober/gui/MonoKit.class)
final class MonoKit extends java/lang/Object {
    static final String BOLD;
    static final String REG;
    static final int WHITE;
    static final int T1;
    static final int T2;
    static final int T3;
    static final int HAIR;
    static final int FILL;
    static final int FILL_2;
    private static final float CAP;
    private static final Map EXISTS;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static float w(String s, String s2, float float) {
            // stack=4 locals=3 len=6
        return dev/sober/gui/CrispText.width(s, s2, float, 0.0f);
    }
    
    static void top(class_332 class_332, String s, String s2, float float, float float2, float float3, int int) {
            // stack=8 locals=7 len=14
        dev/sober/gui/CrispText.draw(class_332, s, s2, float, float2 + float3 * 0.7300000190734863, float3, 0.0f, int);
        return;
    }
    
    static void mid(class_332 class_332, String s, String s2, float float, float float2, float float3, int int) {
            // stack=7 locals=7 len=15
        dev/sober/gui/MonoKit.top(class_332, s, s2, float, float2 - float3 * 0.7300000190734863 / 2.0f, float3, int);
        return;
    }
    
    static void midRight(class_332 class_332, String s, String s2, float float, float float2, float float3, int int) {
            // stack=7 locals=7 len=14
        dev/sober/gui/MonoKit.mid(class_332, s, s2, float - dev/sober/gui/MonoKit.w(s, s2, float3), float2, float3, int);
        return;
    }
    
    static void midCenter(class_332 class_332, String s, String s2, float float, float float2, float float3, int int) {
            // stack=7 locals=7 len=16
        dev/sober/gui/MonoKit.mid(class_332, s, s2, float - dev/sober/gui/MonoKit.w(s, s2, float3) / 2.0f, float2, float3, int);
        return;
    }
    
    static String fit(String s, String s2, float float, float float2) {
            // stack=4 locals=5 len=44
        if (s == null) goto L11;
        if (Float.compare(float2, 4.0) > 0) goto L14;
          L11:
        return '';
          L14:
        if (Float.compare(dev/sober/gui/MonoKit.w(s, s2, float), float2) > 0) goto L27;
        return s;
          L27:
        o4 = s;
          L30:
        if (o4.length() <= 1) goto L74;
        if (Float.compare(dev/sober/gui/MonoKit.w([lambda: makeConcatWithConstants(o4)], s2, float), float2) <= 0) goto L74;
        o4 = o4.substring(0, o4.length() - 1);
        goto L30;
          L74:
        return [lambda: makeConcatWithConstants(o4.stripTrailing())];
    }
    
    static void glass(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=9 locals=7 len=28
        dev/sober/gui/Smooth.shadow(class_332, int, int2, int3, int4, int5, 20, 8, -2147483648);
        dev/sober/gui/Smooth.frost(class_332, int, int2, int3, int4, int5, 1.0f, int6);
        dev/sober/gui/Smooth.rim(class_332, int, int2, int3, int4, int5, 1.0f);
        return;
    }
    
    static void rect(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=7 locals=7 len=13
        if (int3 <= 0) goto L22;
        if (int4 <= 0) goto L22;
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, int6);
          L22:
        return;
    }
    
    static void hair(class_332 class_332, int int, int int2, int int3) {
            // stack=6 locals=4 len=12
        class_332.method_25294(int, int2, int + int3, int2 + 1, 452984831);
        return;
    }
    
    static void moduleIcon(class_332 class_332, Module module, int int, int int2, int int3) {
            // stack=14 locals=6 len=82
        o5 = dev/sober/gui/ModuleIcons.of(module);
        if (o5 == null) goto L88;
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate((float) int, (float) int2);
        class_332.method_51448().scale((float) int3 / 64.0, (float) int3 / 64.0);
        class_332.method_25293(net/minecraft/class_10799.field_56883, o5, 0, 0, 0.0f, 0.0f, 64, 64, 64, 64, 64, 64, 1);
        class_332.method_51448().popMatrix();
        goto L134;
          L88:
        dev/sober/gui/MonoKit.rect(class_332, int, int2, int3, int3, int3 / 4, -14935010);
        dev/sober/gui/Icons.draw(class_332, dev/sober/gui/MenuKit.icon(module), int + int3 / 5, int2 + int3 / 5, int3 - int3 * 2 / 5, 1);
          L134:
        return;
    }
    
    static void phosphor(class_332 class_332, Module module, String s, int int, int int2, int int3, int int4) {
            // stack=14 locals=9 len=61
        o7 = module.name.toLowerCase(java/util/Locale.ROOT).replaceAll('[^a-z0-9]+', '_').replaceAll('^_+|_+$', '');
        o8 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(s, o7)]);
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate((float) int, (float) int2);
        class_332.method_51448().scale((float) int3 / 128.0, (float) int3 / 128.0);
        class_332.method_25293(net/minecraft/class_10799.field_56883, o8, 0, 0, 0.0f, 0.0f, 128, 128, 128, 128, 128, 128, int4);
        class_332.method_51448().popMatrix();
        return;
    }
    
    static void mcIcon(class_332 class_332, String s, int int, int int2, int int3) {
            // stack=14 locals=6 len=49
        o5 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(s)]);
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate((float) int, (float) int2);
        class_332.method_51448().scale((float) int3 / 16.0, (float) int3 / 16.0);
        class_332.method_25293(net/minecraft/class_10799.field_56883, o5, 0, 0, 0.0f, 0.0f, 16, 16, 16, 16, 16, 16, 1);
        class_332.method_51448().popMatrix();
        return;
    }
    
    static void iconFile(class_332 class_332, String s, String s2, int int, int int2, int int3, int int4) {
            // stack=14 locals=8 len=62
        o7 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(s, s2)]);
        if (((java/lang/Boolean) dev/sober/gui/MonoKit.EXISTS.computeIfAbsent(o7, [lambda: apply()])).booleanValue() != 0) goto L51;
        o7 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(s)]);
          L51:
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate((float) int, (float) int2);
        class_332.method_51448().scale((float) int3 / 128.0, (float) int3 / 128.0);
        class_332.method_25293(net/minecraft/class_10799.field_56883, o7, 0, 0, 0.0f, 0.0f, 128, 128, 128, 128, 128, 128, int4);
        class_332.method_51448().popMatrix();
        return;
    }
    
    static String slug(Module module) {
            // stack=3 locals=1 len=11
        return module.name.toLowerCase(java/util/Locale.ROOT).replaceAll('[^a-z0-9]+', '_').replaceAll('^_+|_+$', '');
    }
    
    static void glyph(class_332 class_332, Module module, int int, int int2, int int3, int int4) {
            // stack=6 locals=6 len=9
        dev/sober/gui/Icons.draw(class_332, dev/sober/gui/MenuKit.icon(module), int, int2, int3, int4);
        return;
    }
    
    static void toggle(class_332 class_332, int int, int int2, boolean boolean) {
            // stack=7 locals=8 len=53
        i4 = 22;
        i5 = 13;
        if (boolean == 0) goto L29;
        goto L32;
          L29:
          L32:
        dev/sober/gui/MonoKit.rect(int, int2, i4, i5, i5 / 2, -218103809, 956301311);
        i6 = i5 - 4;
        if (boolean == 0) goto L57;
        goto L60;
          L57:
          L60:
        i7 = int + 2;
        if (boolean == 0) goto L85;
        goto L86;
          L85:
          L86:
        dev/sober/gui/MonoKit.rect(i7, int2 + 2, i6, i6, i6 / 2, -14935010, 1);
        return;
    }
    
    static void chevronRight(class_332 class_332, float float, float float2, int int) {
            // stack=8 locals=4 len=70
        new prim array[0] = float - 1.5;
        new prim array[1] = float + 1.5;
        new prim array[2] = float - 1.5;
        new prim array[0] = float2 - 3.0;
        new prim array[1] = float2;
        new prim array[2] = float2 + 3.0;
        new prim array[0] = 1.2000000476837158;
        new prim array[1] = 1.2000000476837158;
        new prim array[2] = 1.2000000476837158;
        new prim array[0] = int;
        new prim array[1] = int;
        new prim array[2] = int;
        dev/sober/gui/Smooth.polyline(new prim array, 3, new prim array, 3, new prim array, 3);
        return;
    }
    
    static void chevronDown(class_332 class_332, float float, float float2, int int) {
            // stack=8 locals=4 len=70
        new prim array[0] = float - 3.0;
        new prim array[1] = float;
        new prim array[2] = float + 3.0;
        new prim array[0] = float2 - 1.5;
        new prim array[1] = float2 + 1.5;
        new prim array[2] = float2 - 1.5;
        new prim array[0] = 1.2000000476837158;
        new prim array[1] = 1.2000000476837158;
        new prim array[2] = 1.2000000476837158;
        new prim array[0] = int;
        new prim array[1] = int;
        new prim array[2] = int;
        dev/sober/gui/Smooth.polyline(new prim array, 3, new prim array, 3, new prim array, 3);
        return;
    }
    
    static void chevronLeft(class_332 class_332, float float, float float2, int int) {
            // stack=8 locals=4 len=70
        new prim array[0] = float + 1.5;
        new prim array[1] = float - 1.5;
        new prim array[2] = float + 1.5;
        new prim array[0] = float2 - 3.0;
        new prim array[1] = float2;
        new prim array[2] = float2 + 3.0;
        new prim array[0] = 1.2999999523162842;
        new prim array[1] = 1.2999999523162842;
        new prim array[2] = 1.2999999523162842;
        new prim array[0] = int;
        new prim array[1] = int;
        new prim array[2] = int;
        dev/sober/gui/Smooth.polyline(new prim array, 3, new prim array, 3, new prim array, 3);
        return;
    }
    
    static int keyCap(class_332 class_332, String s, int int, int int2, float float) {
            // stack=7 locals=7 len=47
        i5 = java/lang/Math.max(java/lang/Math.round(float) + 6, java/lang/Math.round(dev/sober/gui/MonoKit.w(s, 'inter-bold.ttf', float)) + 7);
        i6 = java/lang/Math.round(float) + 5;
        dev/sober/gui/MonoKit.rect(class_332, int, int2 - i6 / 2, i5, i6, 3, 654311423);
        dev/sober/gui/MonoKit.midCenter(class_332, s, 'inter-bold.ttf', (float) int + (float) i5 / 2.0f, (float) int2, float, -1711276033);
        return i5;
    }
    
    static int setting(class_332 class_332, Setting setting, int int, int int2, int int3, float float) {
            // stack=8 locals=17 len=285
        if ((setting instanceof dev/sober/setting/IntSetting) == 0) goto L12;
        goto L14;
          L12:
          L14:
        i6 = 18;
        f7 = (float) int2 + 9;
        dev/sober/gui/MonoKit.mid(class_332, dev/sober/gui/MonoKit.fit(setting.name, 'inter-regular.ttf', float, (float) int3 * 0.44999998807907104), 'inter-regular.ttf', (float) int, f7, float, -167772161);
        i8 = int + int3;
        if ((setting instanceof dev/sober/setting/BoolSetting) == 0) goto L105;
        o9 = ((dev/sober/setting/BoolSetting) setting);
        dev/sober/gui/MonoKit.toggle(class_332, i8 - 22, java/lang/Math.round(f7) - 6, ((java/lang/Boolean) o9.get()).booleanValue());
        goto L564;
          L105:
        if ((setting instanceof dev/sober/setting/IntSetting) == 0) goto L267;
        o10 = ((dev/sober/setting/IntSetting) setting);
        dev/sober/gui/MonoKit.midRight(class_332, o10.display(), 'inter-regular.ttf', (float) i8, f7, float, -1711276033);
        if (o10.max != o10.min) goto L155;
        goto L186;
          L155:
          L186:
        f14 = (float) ((java/lang/Integer) o10.get()).intValue() - o10.min / (float) o10.max - o10.min;
        i15 = int2 + 19;
        dev/sober/gui/MonoKit.rect(class_332, int, i15, int3, 2, 1, 788529151);
        dev/sober/gui/MonoKit.rect(class_332, int, i15, java/lang/Math.max(2, java/lang/Math.round((float) int3 * f14)), 2, 1, -419430401);
        i16 = int + java/lang/Math.round((float) int3 * f14);
        dev/sober/gui/MonoKit.rect(class_332, i16 - 4, i15 - 3, 8, 8, 4, 1);
        goto L564;
          L267:
        if ((setting instanceof dev/sober/setting/EnumSetting) == 0) goto L369;
        o11 = ((dev/sober/setting/EnumSetting) setting);
        f14 = o11.display();
        i15 = java/lang/Math.round(dev/sober/gui/MonoKit.w(f14, 'inter-regular.ttf', float)) + 24;
        dev/sober/gui/MonoKit.rect(class_332, i8 - i15, java/lang/Math.round(f7) - 7, i15, 14, 7, 620756991);
        dev/sober/gui/MonoKit.mid(class_332, f14, 'inter-regular.ttf', (float) i8 - i15 + 8, f7, float, -167772161);
        dev/sober/gui/MonoKit.chevronDown(class_332, (float) i8 - 8, f7, -1711276033);
        goto L564;
          L369:
        if ((setting instanceof dev/sober/setting/ColorSetting) == 0) goto L449;
        o12 = ((dev/sober/setting/ColorSetting) setting);
        dev/sober/gui/MonoKit.rect(class_332, i8 - 12, java/lang/Math.round(f7) - 6, 12, 12, 6, ((dev/sober/render/Color) o12.get()).packed() | -16777216);
        dev/sober/gui/Smooth.outline(class_332, i8 - 12, java/lang/Math.round(f7) - 6, 12, 12, 6, 1308622847);
        goto L564;
          L449:
        if ((setting instanceof dev/sober/setting/KeySetting) == 0) goto L515;
        o13 = ((dev/sober/setting/KeySetting) setting);
        f14 = o13.display();
        dev/sober/gui/MonoKit.keyCap(class_332, f14, i8 - java/lang/Math.max(java/lang/Math.round(float) + 6, java/lang/Math.round(dev/sober/gui/MonoKit.w(f14, 'inter-bold.ttf', float)) + 7), java/lang/Math.round(f7), float);
        goto L564;
          L515:
        if (setting.display().isEmpty() == 0) goto L532;
        goto L536;
          L532:
          L536:
        dev/sober/gui/MonoKit.midRight('—', dev/sober/gui/MonoKit.fit(setting.display(), 'inter-regular.ttf', float, (float) int3 * 0.44999998807907104), 'inter-regular.ttf', (float) i8, f7, float, -1711276033);
          L564:
        return i6;
    }
    
    static List visible(Module module) {
            // stack=2 locals=4 len=25
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        o2 = module.getSettings().iterator();
          L18:
        if (o2.hasNext() == 0) goto L55;
        o3 = ((dev/sober/setting/Setting) o2.next());
        if (o3.isVisible() == 0) goto L52;
        o1.add(o3);
          L52:
        goto L18;
          L55:
        return o1;
    }
    
    static String bind(Module module) {
            // stack=2 locals=1 len=11
        if (module.getKey() >= 0) goto L12;
        goto L25;
          L12:
          L25:
        return dev/sober/gui/MenuKit.keyName(module.getKey()).toUpperCase(java/util/Locale.ROOT);
    }
    
    private static /*syn*/ Boolean lambda$iconFile$0(class_2960 class_2960) {
            // stack=2 locals=1 len=7
        return java/lang/Boolean.valueOf(net/minecraft/class_310.method_1551().method_1478().method_14486(class_2960).isPresent());
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=5
        new java/util/HashMap();
        dev/sober/gui/MonoKit.EXISTS = new java/util/HashMap();
        return;
    }
}
