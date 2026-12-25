// === dev/sober/gui/Theme   (dev/sober/gui/Theme.class)
final class Theme extends java/lang/Object {
    private static final Color[] GALAXY;
    private static final int DEFAULT_PANEL;
    private static final int DEFAULT_OPACITY;
    private static MenuOptions gui;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static MenuOptions gui() {
            // stack=2 locals=0 len=9
        if (dev/sober/gui/Theme.gui != null) goto L20;
        dev/sober/gui/Theme.gui = ((dev/sober/gui/MenuOptions) dev/sober/SoberClient.MODULES.get(class dev/sober/gui/MenuOptions));
          L20:
        return dev/sober/gui/Theme.gui;
    }
    
    static int accent() {
            // stack=2 locals=0 len=3
        return dev/sober/gui/Theme.accent(0.0);
    }
    
    static int accent(double double) {
            // stack=7 locals=5 len=53
        o2 = dev/sober/gui/Theme.gui();
        d3 = (double) ((java/lang/Integer) o2.accentSpeed.get()).intValue() * 0.04;
        switch (dev/sober/gui/Theme$1.$SwitchMap$dev$sober$modules$ClickGui$AccentMode[((dev/sober/gui/MenuOptions$AccentMode) o2.accentMode.get()).ordinal()]) {
          // (switch bodies unparsed)
        }
          L68:
        new java/lang/MatchException(null, null);
        throw new java/lang/MatchException(null, null);
          L78:
        goto L132;
          L97:
        goto L132;
          L114:
          L132:
        return dev/sober/gui/Theme.neon(dev/sober/gui/Theme.galaxy((double) java/lang/System.currentTimeMillis() / 1000.0 * d3 + double).packed());
    }
    
    static int neon(int int) {
            // stack=7 locals=12 len=148
        f1 = (float) int >> 16 & 255 / 255.0;
        f2 = (float) int >> 8 & 255 / 255.0;
        f3 = (float) int & 255 / 255.0;
        f4 = java/lang/Math.max(f1, java/lang/Math.max(f2, f3));
        f5 = java/lang/Math.min(f1, java/lang/Math.min(f2, f3));
        if (Float.compare(f4, 0.0010000000474974513) <= 0) goto L235;
        if (Float.compare(f4 - f5, 0.0010000000474974513) <= 0) goto L235;
        f6 = f4 - f5 / f4;
        if (Float.compare(f6, 0.11999999731779099) >= 0) goto L97;
        return int;
          L97:
        f7 = java/lang/Math.max(f4, 0.9700000286102295);
        f8 = java/lang/Math.min(f6, java/lang/Math.max(0.30000001192092896, java/lang/Math.min(0.6200000047683716, f6 * 0.6200000047683716 + 0.07999999821186066)));
        i9 = java/lang/Math.round(f7 * 1.0f - f8 * 1.0f - f1 - f5 / f4 - f5 * 255.0);
        i10 = java/lang/Math.round(f7 * 1.0f - f8 * 1.0f - f2 - f5 / f4 - f5 * 255.0);
        i11 = java/lang/Math.round(f7 * 1.0f - f8 * 1.0f - f3 - f5 / f4 - f5 * 255.0);
        return int & -16777216 | i9 << 16 | i10 << 8 | i11;
          L235:
        return int;
    }
    
    static Color galaxy(double double) {
            // stack=8 locals=7 len=48
        d2 = double % 1.0 + 1.0 % 1.0 * (double) dev/sober/gui/Theme.GALAXY.length;
        i4 = (int) java/lang/Math.floor(d2);
        d5 = d2 - (double) i4;
        d5 = d5 * d5 * 3.0 - 2.0 * d5;
        return dev/sober/gui/Theme.GALAXY[i4 % dev/sober/gui/Theme.GALAXY.length].lerp(dev/sober/gui/Theme.GALAXY[i4 + 1 % dev/sober/gui/Theme.GALAXY.length], d5);
    }
    
    static int panel() {
            // stack=3 locals=2 len=26
        o0 = dev/sober/gui/Theme.gui();
        i1 = java/lang/Math.round((float) ((java/lang/Integer) o0.panelOpacity.get()).intValue() / 100.0 * 255.0);
        return i1 << 24 | ((dev/sober/render/Color) o0.panelColor.get()).packed() & 16777215;
    }
    
    static boolean liquidGlass() {
            // stack=2 locals=1 len=13
        o0 = dev/sober/gui/Theme.gui();
        if (o0 == null) goto L25;
        if (o0.format.get() != dev/sober/gui/MenuOptions$Format.LiquidGlass) goto L25;
        goto L26;
          L25:
          L26:
        return 0;
    }
    
    static boolean shimmer() {
            // stack=2 locals=1 len=19
        o0 = dev/sober/gui/Theme.gui();
        if (o0 == null) goto L41;
        if (o0.format.get() != dev/sober/gui/MenuOptions$Format.LiquidGlass) goto L41;
        if (((java/lang/Boolean) o0.shimmer.get()).booleanValue() == 0) goto L41;
        goto L42;
          L41:
          L42:
        return 0;
    }
    
    static int glassTint() {
            // stack=3 locals=2 len=22
        o0 = dev/sober/gui/Theme.gui();
        if (o0 != null) goto L12;
        goto L32;
          L12:
          L32:
        f1 = (float) ((java/lang/Integer) o0.glassTint.get()).intValue() / 100.0 * 0.6000000238418579;
        return dev/sober/gui/Theme.mix(724241, dev/sober/gui/Theme.accent(), f1);
    }
    
    static int glassRim() {
            // stack=3 locals=2 len=26
        o0 = dev/sober/gui/Theme.gui();
        if (o0 != null) goto L12;
        goto L39;
          L12:
          L39:
        f1 = java/lang/Math.min(1.0f, (float) ((java/lang/Integer) o0.glassTint.get()).intValue() / 100.0 + 0.15000000596046448) * 0.5;
        return dev/sober/gui/Theme.mix(16777215, dev/sober/gui/Theme.accent(), f1);
    }
    
    private static int mix(int int, int int2, float float) {
            // stack=4 locals=6 len=73
        i3 = java/lang/Math.round((float) int >> 16 & 255 + (float) int2 >> 16 & 255 - int >> 16 & 255 * float);
        i4 = java/lang/Math.round((float) int >> 8 & 255 + (float) int2 >> 8 & 255 - int >> 8 & 255 * float);
        i5 = java/lang/Math.round((float) int & 255 + (float) int2 & 255 - int & 255 * float);
        return i3 << 16 | i4 << 8 | i5;
    }
    
    static int panelSolid(int int) {
            // stack=3 locals=1 len=14
        return int & 255 << 24 | ((dev/sober/render/Color) dev/sober/gui/Theme.gui().panelColor.get()).packed() & 16777215;
    }
    
    static int text() {
            // stack=2 locals=0 len=8
        return -16777216 | ((dev/sober/render/Color) dev/sober/gui/Theme.gui().textColor.get()).packed();
    }
    
    static int fill(int int) {
            // stack=4 locals=4 len=49
        i1 = int >>> 24;
        i2 = ((java/lang/Integer) dev/sober/gui/Theme.gui().panelOpacity.get()).intValue();
        if (i2 > 88) goto L40;
        goto L60;
          L40:
          L60:
        i3 = java/lang/Math.round((float) i1 + (float) 255 - i1 * i2 - 88 / 12.0);
        return java/lang/Math.max(0, java/lang/Math.min(255, i3)) << 24 | dev/sober/gui/Theme.tint(int) & 16777215;
    }
    
    static int opacity(int int) {
            // stack=4 locals=5 len=54
        o1 = dev/sober/gui/Theme.gui();
        if (o1 != null) goto L10;
        return int;
          L10:
        i2 = int >>> 24;
        i3 = ((java/lang/Integer) o1.panelOpacity.get()).intValue();
        if (i3 > 88) goto L48;
        goto L68;
          L48:
          L68:
        i4 = java/lang/Math.round((float) i2 + (float) 255 - i2 * i3 - 88 / 12.0);
        return java/lang/Math.max(0, java/lang/Math.min(255, i4)) << 24 | int & 16777215;
    }
    
    static int tint(int int) {
            // stack=3 locals=5 len=43
        i1 = ((dev/sober/render/Color) dev/sober/gui/Theme.gui().panelColor.get()).packed();
        i2 = dev/sober/gui/Theme.shift(int >> 16, i1 >> 16, 27);
        i3 = dev/sober/gui/Theme.shift(int >> 8, i1 >> 8, 6942);
        i4 = dev/sober/gui/Theme.shift(int, i1, 1777187);
        return int & -16777216 | i2 << 16 | i3 << 8 | i4;
    }
    
    private static int shift(int int, int int2, int int3) {
            // stack=5 locals=3 len=16
        return java/lang/Math.max(0, java/lang/Math.min(255, int & 255 + int2 & 255 - int3 & 255));
    }
    
    static int textTint(int int) {
            // stack=3 locals=5 len=58
        i1 = ((dev/sober/render/Color) dev/sober/gui/Theme.gui().textColor.get()).packed();
        i2 = int >> 16 & 255 * i1 >> 16 & 255 / 255;
        i3 = int >> 8 & 255 * i1 >> 8 & 255 / 255;
        i4 = int & 255 * i1 & 255 / 255;
        return int & -16777216 | i2 << 16 | i3 << 8 | i4;
    }
    
    static float animationSpeed() {
            // stack=2 locals=0 len=9
        return (float) ((java/lang/Integer) dev/sober/gui/Theme.gui().animationSpeed.get()).intValue() / 100.0;
    }
    
    private static class_2583 styleFor(Fonts$Family fontsFamily, Fonts$Weight fontsWeight) {
            // stack=3 locals=2 len=31
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (fontsWeight.ordinal() < dev/sober/gui/Fonts$Weight.Bold.ordinal()) goto L68;
        goto L103;
          L68:
        goto L103;
        goto L103;
          L92:
          L103:
        return net/minecraft/class_2583.field_24360.method_27704(fontsFamily.font(fontsWeight));
    }
    
    static class_2583 style() {
            // stack=2 locals=0 len=12
        dev/sober/gui/Theme.gui().font.get();
        return dev/sober/gui/Theme.styleFor(((dev/sober/gui/Fonts$Family) dev/sober/gui/Fonts$Family.Xuong), ((dev/sober/gui/Fonts$Weight) dev/sober/gui/Theme.gui().fontWeight.get()));
    }
    
    static class_11719 gameFont(class_11719 class_11719) {
            // stack=2 locals=3 len=37
        if (class_11719 == net/minecraft/class_11719.field_61972) goto L19;
        if (net/minecraft/class_11719.field_61972.equals(class_11719) != 0) goto L19;
        return class_11719;
          L19:
        o1 = dev/sober/gui/Theme.gui();
        if (o1 != null) goto L29;
        return class_11719;
          L29:
        o2 = ((dev/sober/gui/Fonts$Family) o1.gameFont.get());
        if (o2 != dev/sober/gui/Fonts$Family.Minecraft) goto L49;
        return class_11719;
          L49:
        if (o2 != dev/sober/gui/Fonts$Family.Unifont) goto L62;
        goto L76;
          L62:
          L76:
        return o2.font(((dev/sober/gui/Fonts$Weight) o1.gameWeight.get()));
    }
    
    private static Fonts$Family cleanFamily() {
            // stack=1 locals=2 len=20
        o0 = dev/sober/gui/Theme.gui();
        if (o0 != null) goto L14;
        goto L28;
          L14:
        o0.font.get();
          L28:
        o1 = ((dev/sober/gui/Fonts$Family) dev/sober/gui/Fonts$Family.Xuong);
        if (o1.custom() == 0) goto L40;
        goto L43;
          L40:
          L43:
        return dev/sober/gui/Fonts$Family.Ubuntu;
    }
    
    static class_2583 crispStyle() {
            // stack=3 locals=0 len=6
        return net/minecraft/class_2583.field_24360.method_27704(dev/sober/gui/Theme.cleanFamily().large(dev/sober/gui/Fonts$Weight.Medium));
    }
    
    static class_342$class_11734 fieldFormatter() {
            // stack=1 locals=0 len=2
        return [lambda: format()];
    }
    
    static String crispFile(boolean boolean) {
            // stack=2 locals=3 len=20
        o1 = dev/sober/gui/Theme.gui();
        if (o1 != null) goto L14;
        goto L24;
          L14:
          L24:
        o2 = ((dev/sober/gui/Fonts$Weight) o1.fontWeight.get());
        if (boolean == 0) goto L39;
        goto L40;
          L39:
          L40:
        return o2.heavier().file(o2);
    }
    
    static float crispScale() {
            // stack=1 locals=0 len=3
        return dev/sober/gui/Theme.cleanFamily().scale();
    }
    
    static boolean menuCrisp() {
            // stack=1 locals=1 len=16
        o0 = dev/sober/gui/Theme.gui();
        if (o0 == null) goto L32;
        o0.font.get();
        if (((dev/sober/gui/Fonts$Family) dev/sober/gui/Fonts$Family.Xuong).custom() == 0) goto L32;
        goto L33;
          L32:
          L33:
        return 0;
    }
    
    static class_2561 text(String s) {
            // stack=2 locals=1 len=5
        return net/minecraft/class_2561.method_43470(s).method_10862(dev/sober/gui/Theme.style());
    }
    
    static boolean smoothFont(String s) {
            // stack=2 locals=2 len=18
        o1 = dev/sober/gui/Theme.gui();
        if (o1 == null) goto L25;
        o1.font.get();
        if (dev/sober/gui/Fonts$Family.Xuong != dev/sober/gui/Fonts$Family.Xuong) goto L36;
          L25:
        if (dev/sober/gui/SdfText.supports(s) == 0) goto L36;
        goto L37;
          L36:
          L37:
        return 0;
    }
    
    static class_2561 bold(String s) {
            // stack=4 locals=2 len=23
        dev/sober/gui/Theme.gui().font.get();
        o1 = ((dev/sober/gui/Fonts$Family) dev/sober/gui/Fonts$Family.Xuong);
        if (o1 != dev/sober/gui/Fonts$Family.Minecraft) goto L35;
        goto L50;
          L35:
          L50:
        return o1.method_10862(dev/sober/gui/Theme.styleFor(dev/sober/gui/Fonts$Weight.Bold, ((dev/sober/gui/Fonts$Weight) dev/sober/gui/Theme.gui().fontWeight.get()).heavier()));
    }
    
    static class_2561 large(String s) {
            // stack=4 locals=2 len=26
        dev/sober/gui/Theme.gui().font.get();
        o1 = ((dev/sober/gui/Fonts$Family) dev/sober/gui/Fonts$Family.Xuong);
        if (o1.custom() != 0) goto L31;
        goto L63;
          L31:
          L63:
        return net/minecraft/class_2561.method_43470(s).method_10862(net/minecraft/class_2583.field_24360.method_27704(o1.large(((dev/sober/gui/Fonts$Weight) dev/sober/gui/Theme.gui().fontWeight.get()).heavier())));
    }
    
    static String label(String s) {
            // stack=2 locals=1 len=12
        if (((java/lang/Boolean) dev/sober/gui/Theme.gui().uppercase.get()).booleanValue() == 0) goto L28;
        goto L29;
          L28:
          L29:
        return s;
    }
    
    private static /*syn*/ class_5481 lambda$fieldFormatter$1(String s, int int) {
            // stack=1 locals=2 len=3
        return [lambda: accept(s)];
    }
    
    private static /*syn*/ boolean lambda$fieldFormatter$0(String s, class_5224 class_5224) {
            // stack=3 locals=2 len=5
        return net/minecraft/class_5223.method_27479(s, dev/sober/gui/Theme.crispStyle(), class_5224);
    }
    
    static void <clinit>() {
            // stack=9 locals=0 len=44
        /* new dev/sober/render/Color[] */
        new dev/sober/render/Color(120, 60, 255, 255);
        new array[0] = new dev/sober/render/Color(120, 60, 255, 255);
        new dev/sober/render/Color(60, 140, 255, 255);
        new array[1] = new dev/sober/render/Color(60, 140, 255, 255);
        new dev/sober/render/Color(220, 80, 220, 255);
        new array[2] = new dev/sober/render/Color(220, 80, 220, 255);
        new dev/sober/render/Color(90, 40, 200, 255);
        new array[3] = new dev/sober/render/Color(90, 40, 200, 255);
        dev/sober/gui/Theme.GALAXY = new array;
        return;
    }
}
