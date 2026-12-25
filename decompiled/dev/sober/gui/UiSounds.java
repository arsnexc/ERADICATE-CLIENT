// === dev/sober/gui/UiSounds   (dev/sober/gui/UiSounds.class)
final class UiSounds extends java/lang/Object {
    private static long lastHover;
    private static int burst;
    private static long lastPlayed;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static MenuOptions gui() {
            // stack=2 locals=0 len=5
        return ((dev/sober/gui/MenuOptions) dev/sober/SoberClient.MODULES.get(class dev/sober/gui/MenuOptions));
    }
    
    static boolean playedWithin(long long) {
            // stack=4 locals=2 len=10
        // lcmp java/lang/System.currentTimeMillis() - dev/sober/gui/UiSounds.lastPlayed <=> long
        if (cmp >= 0) goto L16;
        goto L17;
          L16:
          L17:
        return 0;
    }
    
    static boolean glass() {
            // stack=2 locals=1 len=13
        o0 = dev/sober/gui/UiSounds.gui();
        if (o0 == null) goto L25;
        if (o0.soundPack.get() != dev/sober/gui/MenuOptions$SoundPack.Glass) goto L25;
        goto L26;
          L25:
          L26:
        return 0;
    }
    
    static boolean island(String s) {
            // stack=4 locals=1 len=19
        if (dev/sober/gui/UiSounds.glass() != 0) goto L8;
        return 0;
          L8:
        dev/sober/gui/UiSounds.lastPlayed = java/lang/System.currentTimeMillis();
        if (s.equals('notify') == 0) goto L35;
        goto L37;
          L35:
          L37:
        dev/sober/gui/UiSounds.silk(1.0f, 0.550000011920929, 0.44999998807907104);
        return 1;
    }
    
    private static boolean silk() {
            // stack=2 locals=0 len=9
        if (dev/sober/gui/UiSounds.gui().soundPack.get() != dev/sober/gui/MenuOptions$SoundPack.Silk) goto L19;
        goto L20;
          L19:
          L20:
        return 0;
    }
    
    private static boolean pulse() {
            // stack=2 locals=0 len=11
        if (dev/sober/gui/UiSounds.gui().soundPack.get() == dev/sober/gui/MenuOptions$SoundPack.Pulse) goto L21;
        if (dev/sober/gui/UiSounds.glide() == 0) goto L25;
          L21:
        goto L26;
          L25:
          L26:
        return 0;
    }
    
    private static boolean glide() {
            // stack=2 locals=0 len=9
        if (dev/sober/gui/UiSounds.gui().soundPack.get() != dev/sober/gui/MenuOptions$SoundPack.Glide) goto L19;
        goto L20;
          L19:
          L20:
        return 0;
    }
    
    private static void play(class_3414 class_3414, float float, float float2) {
            // stack=5 locals=5 len=29
        o3 = net/minecraft/class_310.method_1551();
        f4 = (float) ((java/lang/Integer) dev/sober/gui/UiSounds.gui().volume.get()).intValue() / 100.0;
        if (Float.compare(f4, 0.0f) <= 0) goto L56;
        if (o3.method_1483() == null) goto L56;
        o3.method_1483().method_4873(net/minecraft/class_1109.method_4757(class_3414, float, float2 * f4));
          L56:
        return;
    }
    
    private static void silk(String s, float float, float float2) {
            // stack=18 locals=6 len=45
        o3 = net/minecraft/class_310.method_1551();
        f4 = (float) ((java/lang/Integer) dev/sober/gui/UiSounds.gui().volume.get()).intValue() / 100.0;
        if (Float.compare(f4, 0.0f) <= 0) goto L89;
        if (o3.method_1483() == null) goto L89;
        o5 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(s)]);
        new net/minecraft/class_1109(o5, net/minecraft/class_3419.field_61058, float2 * f4, float, net/minecraft/class_1113.method_43221(), 0, 0, net/minecraft/class_1113$class_1114.field_5478, 0.0, 0.0, 0.0, 1);
        o3.method_1483().method_4873(new net/minecraft/class_1109(o5, net/minecraft/class_3419.field_61058, float2 * f4, float, net/minecraft/class_1113.method_43221(), 0, 0, net/minecraft/class_1113$class_1114.field_5478, 0.0, 0.0, 0.0, 1));
          L89:
        return;
    }
    
    private static float jitter(float float) {
            // stack=5 locals=1 len=13
        return 1.0f + (float) java/lang/Math.random() * (double) float * 2.0 - (double) float;
    }
    
    static void open() {
            // stack=3 locals=0 len=39
        if (((java/lang/Boolean) dev/sober/gui/UiSounds.gui().openSound.get()).booleanValue() == 0) goto L96;
        if (dev/sober/gui/UiSounds.glass() == 0) goto L35;
        dev/sober/gui/UiSounds.silk('glass_open', 1.0f, 0.5);
        goto L96;
          L35:
        if (dev/sober/gui/UiSounds.glide() == 0) goto L52;
        dev/sober/gui/UiSounds.silk('glide_open', 1.0f, 0.44999998807907104);
        goto L96;
          L52:
        if (dev/sober/gui/UiSounds.pulse() == 0) goto L69;
        dev/sober/gui/UiSounds.silk('pulse_open', 1.0f, 0.30000001192092896);
        goto L96;
          L69:
        if (dev/sober/gui/UiSounds.silk() == 0) goto L86;
        dev/sober/gui/UiSounds.silk('silk_open', 1.0f, 0.550000011920929);
        goto L96;
          L86:
        dev/sober/gui/UiSounds.play(net/minecraft/class_3417.field_26980, 1.350000023841858, 0.800000011920929);
          L96:
        return;
    }
    
    static void close() {
            // stack=3 locals=0 len=39
        if (((java/lang/Boolean) dev/sober/gui/UiSounds.gui().openSound.get()).booleanValue() == 0) goto L96;
        if (dev/sober/gui/UiSounds.glass() == 0) goto L35;
        dev/sober/gui/UiSounds.silk('glass_close', 1.0f, 0.44999998807907104);
        goto L96;
          L35:
        if (dev/sober/gui/UiSounds.glide() == 0) goto L52;
        dev/sober/gui/UiSounds.silk('glide_close', 1.0f, 0.44999998807907104);
        goto L96;
          L52:
        if (dev/sober/gui/UiSounds.pulse() == 0) goto L69;
        dev/sober/gui/UiSounds.silk('pulse_close', 1.0f, 0.30000001192092896);
        goto L96;
          L69:
        if (dev/sober/gui/UiSounds.silk() == 0) goto L86;
        dev/sober/gui/UiSounds.silk('silk_close', 1.0f, 0.44999998807907104);
        goto L96;
          L86:
        dev/sober/gui/UiSounds.play(net/minecraft/class_3417.field_26980, 0.949999988079071, 0.6000000238418579);
          L96:
        return;
    }
    
    static void hover() {
            // stack=4 locals=2 len=36
        l0 = java/lang/System.currentTimeMillis();
        if (((java/lang/Boolean) dev/sober/gui/UiSounds.gui().hoverSound.get()).booleanValue() == 0) goto L79;
        // lcmp l0 - dev/sober/gui/UiSounds.lastHover <=> 400
        if (cmp <= 0) goto L38;
        dev/sober/gui/UiSounds.burst = 0;
          L38:
        // lcmp l0 - dev/sober/gui/UiSounds.lastHover <=> 90
        if (cmp < 0) goto L75;
        if (dev/sober/gui/UiSounds.burst >= 4) goto L75;
        dev/sober/gui/UiSounds.lastHover = l0;
        dev/sober/gui/UiSounds.burst = dev/sober/gui/UiSounds.burst + 1;
        dev/sober/gui/UiSounds.hoverSound();
        goto L79;
          L75:
        dev/sober/gui/UiSounds.lastHover = l0;
          L79:
        return;
    }
    
    static void previewHover() {
            // stack=2 locals=1 len=10
        o0 = net/minecraft/class_310.method_1551().field_1755;
        if ((o0 instanceof dev/sober/gui/ModuleMenu) == 0) goto L23;
        dev/sober/gui/UiSounds.lastHover = java/lang/System.currentTimeMillis();
        dev/sober/gui/UiSounds.hoverSound();
          L23:
        return;
    }
    
    private static void hoverSound() {
            // stack=4 locals=1 len=79
        f0 = (float) java/lang/Math.random() * 0.08 - 0.04;
        if (dev/sober/gui/UiSounds.glass() == 0) goto L35;
        dev/sober/gui/UiSounds.silk('glass_hover', 1.0f + f0 * 0.5, 0.2199999988079071);
        return;
          L35:
        switch (dev/sober/gui/UiSounds$1.$SwitchMap$dev$sober$modules$ClickGui$HoverStyle[((dev/sober/gui/MenuOptions$HoverStyle) dev/sober/gui/UiSounds.gui().hoverStyle.get()).ordinal()]) {
          // (switch bodies unparsed)
        }
          L96:
        dev/sober/gui/UiSounds.silk('glide_hover', dev/sober/gui/UiSounds.jitter(0.019999999552965164), 0.20000000298023224);
        goto L228;
          L114:
        dev/sober/gui/UiSounds.silk('silk_hover', dev/sober/gui/UiSounds.jitter(0.029999999329447746), 0.3499999940395355);
        goto L228;
          L132:
        dev/sober/gui/UiSounds.play(net/minecraft/class_3417.field_54891, 1.4500000476837158 + f0, 0.44999998807907104);
        goto L228;
          L148:
        dev/sober/gui/UiSounds.play(net/minecraft/class_3417.field_26982, 1.7000000476837158 + f0, 0.30000001192092896);
        goto L228;
          L164:
        dev/sober/gui/UiSounds.play(net/minecraft/class_3417.field_40067, 1.75 + f0, 0.2199999988079071);
        goto L228;
          L181:
        dev/sober/gui/UiSounds.play(((net/minecraft/class_3414) net/minecraft/class_3417.field_15204.comp_349()), 1.7999999523162842 + f0, 0.18000000715255737);
        goto L228;
          L204:
        dev/sober/gui/UiSounds.play(((net/minecraft/class_3414) net/minecraft/class_3417.field_15015.comp_349()), 1.899999976158142 + f0 * 1.5, 0.20000000298023224);
          L228:
        return;
    }
    
    static void key(float float) {
            // stack=5 locals=2 len=56
        if (dev/sober/gui/UiSounds.glass() == 0) goto L30;
        dev/sober/gui/UiSounds.silk('glass_type', dev/sober/gui/UiSounds.jitter(0.029999999329447746), 0.25 * float + 0.11999999731779099);
        goto L130;
          L30:
        if (dev/sober/gui/UiSounds.glide() == 0) goto L60;
        dev/sober/gui/UiSounds.silk('glide_type', dev/sober/gui/UiSounds.jitter(0.019999999552965164), 0.2199999988079071 * float + 0.10000000149011612);
        goto L130;
          L60:
        if (dev/sober/gui/UiSounds.silk() != 0) goto L110;
        if (dev/sober/gui/UiSounds.pulse() != 0) goto L110;
        f1 = 1.899999976158142 + (float) java/lang/Math.random() * 0.12 - 0.06;
        dev/sober/gui/UiSounds.play(((net/minecraft/class_3414) net/minecraft/class_3417.field_15015.comp_349()), f1, 0.20000000298023224 * float);
        goto L130;
          L110:
        dev/sober/gui/UiSounds.silk('silk_type', dev/sober/gui/UiSounds.jitter(0.02500000037252903), 0.5 * float + 0.15000000596046448);
          L130:
        return;
    }
    
    static void click() {
            // stack=3 locals=0 len=44
        dev/sober/gui/UiSounds.lastPlayed = java/lang/System.currentTimeMillis();
        if (((java/lang/Boolean) dev/sober/gui/UiSounds.gui().clickSound.get()).booleanValue() == 0) goto L120;
        if (dev/sober/gui/UiSounds.glass() == 0) goto L48;
        dev/sober/gui/UiSounds.silk('glass_click', dev/sober/gui/UiSounds.jitter(0.014999999664723873), 0.41999998688697815);
        goto L120;
          L48:
        if (dev/sober/gui/UiSounds.glide() == 0) goto L67;
        dev/sober/gui/UiSounds.silk('glide_click', 1.0f, 0.4000000059604645);
        goto L120;
          L67:
        if (dev/sober/gui/UiSounds.pulse() == 0) goto L84;
        dev/sober/gui/UiSounds.silk('pulse_swish', 1.0f, 1.0f);
        goto L120;
          L84:
        if (dev/sober/gui/UiSounds.silk() == 0) goto L102;
        dev/sober/gui/UiSounds.silk('silk_nav', 1.0f, 0.550000011920929);
        goto L120;
          L102:
        dev/sober/gui/UiSounds.play(((net/minecraft/class_3414) net/minecraft/class_3417.field_15015.comp_349()), 1.600000023841858, 0.25);
          L120:
        return;
    }
    
    static void select() {
            // stack=3 locals=0 len=43
        dev/sober/gui/UiSounds.lastPlayed = java/lang/System.currentTimeMillis();
        if (((java/lang/Boolean) dev/sober/gui/UiSounds.gui().clickSound.get()).booleanValue() == 0) goto L119;
        if (dev/sober/gui/UiSounds.glass() == 0) goto L43;
        dev/sober/gui/UiSounds.silk('glass_select', 1.0f, 0.41999998688697815);
        goto L119;
          L43:
        if (dev/sober/gui/UiSounds.glide() == 0) goto L64;
        dev/sober/gui/UiSounds.silk('glide_click', 1.190000057220459, 0.4000000059604645);
        goto L119;
          L64:
        if (dev/sober/gui/UiSounds.pulse() == 0) goto L83;
        dev/sober/gui/UiSounds.silk('pulse_swish', 1.059999942779541, 1.0f);
        goto L119;
          L83:
        if (dev/sober/gui/UiSounds.silk() == 0) goto L101;
        dev/sober/gui/UiSounds.silk('silk_select', 1.0f, 0.5);
        goto L119;
          L101:
        dev/sober/gui/UiSounds.play(((net/minecraft/class_3414) net/minecraft/class_3417.field_15015.comp_349()), 1.75, 0.25);
          L119:
        return;
    }
    
    static void keybind(boolean boolean) {
            // stack=3 locals=1 len=63
        dev/sober/gui/UiSounds.lastPlayed = java/lang/System.currentTimeMillis();
        if (((java/lang/Boolean) dev/sober/gui/UiSounds.gui().hoverSound.get()).booleanValue() == 0) goto L172;
        if (dev/sober/gui/UiSounds.glass() == 0) goto L53;
        if (boolean == 0) goto L40;
        goto L43;
          L40:
          L43:
        dev/sober/gui/UiSounds.silk('glass_check_off', 1.0f, 0.4000000059604645);
        goto L172;
          L53:
        if (dev/sober/gui/UiSounds.glide() == 0) goto L84;
        if (boolean == 0) goto L72;
        goto L75;
          L72:
          L75:
        dev/sober/gui/UiSounds.silk(1.1200000047683716, 0.9399999976158142, 0.3499999940395355);
        goto L172;
          L84:
        if (dev/sober/gui/UiSounds.pulse() == 0) goto L114;
        if (boolean == 0) goto L103;
        goto L105;
          L103:
          L105:
        dev/sober/gui/UiSounds.silk(1.0499999523162842, 0.949999988079071, 0.8999999761581421);
        goto L172;
          L114:
        if (dev/sober/gui/UiSounds.silk() == 0) goto L144;
        if (boolean == 0) goto L133;
        goto L136;
          L133:
          L136:
        dev/sober/gui/UiSounds.silk(1.059999942779541, 0.9399999976158142, 0.44999998807907104);
        goto L172;
          L144:
        if (boolean == 0) goto L163;
        goto L166;
          L163:
          L166:
        dev/sober/gui/UiSounds.play(1.899999976158142, 1.75, 0.20000000298023224);
          L172:
        return;
    }
    
    static void moduleToggle(boolean boolean) {
            // stack=3 locals=1 len=63
        dev/sober/gui/UiSounds.lastPlayed = java/lang/System.currentTimeMillis();
        if (((java/lang/Boolean) dev/sober/gui/UiSounds.gui().moduleSound.get()).booleanValue() == 0) goto L163;
        if (dev/sober/gui/UiSounds.glass() == 0) goto L52;
        if (boolean == 0) goto L40;
        goto L43;
          L40:
          L43:
        dev/sober/gui/UiSounds.silk('glass_check_off', 1.0f, 0.550000011920929);
        goto L163;
          L52:
        if (dev/sober/gui/UiSounds.glide() == 0) goto L80;
        if (boolean == 0) goto L68;
        goto L71;
          L68:
          L71:
        dev/sober/gui/UiSounds.silk('glide_off', 1.0f, 0.6000000238418579);
        goto L163;
          L80:
        if (dev/sober/gui/UiSounds.pulse() == 0) goto L108;
        if (boolean == 0) goto L96;
        goto L99;
          L96:
          L99:
        dev/sober/gui/UiSounds.silk('pulse_off', 1.0f, 0.6000000238418579);
        goto L163;
          L108:
        if (dev/sober/gui/UiSounds.silk() == 0) goto L136;
        if (boolean == 0) goto L124;
        goto L127;
          L124:
          L127:
        dev/sober/gui/UiSounds.silk('silk_off', 1.0f, 0.5);
        goto L163;
          L136:
        if (boolean == 0) goto L155;
        goto L158;
          L155:
          L158:
        dev/sober/gui/UiSounds.play(1.7000000476837158, 1.2000000476837158, 0.30000001192092896);
          L163:
        return;
    }
    
    static void intro() {
            // stack=3 locals=0 len=5
        dev/sober/gui/UiSounds.play(net/minecraft/class_3417.field_14703, 1.5, 0.699999988079071);
        return;
    }
    
    static void reveal() {
            // stack=3 locals=0 len=5
        dev/sober/gui/UiSounds.play(net/minecraft/class_3417.field_26980, 1.2000000476837158, 0.8999999761581421);
        return;
    }
    
    static void toggle(boolean boolean) {
            // stack=3 locals=1 len=63
        dev/sober/gui/UiSounds.lastPlayed = java/lang/System.currentTimeMillis();
        if (((java/lang/Boolean) dev/sober/gui/UiSounds.gui().clickSound.get()).booleanValue() == 0) goto L165;
        if (dev/sober/gui/UiSounds.glass() == 0) goto L52;
        if (boolean == 0) goto L40;
        goto L43;
          L40:
          L43:
        dev/sober/gui/UiSounds.silk('glass_check_off', 1.0f, 0.44999998807907104);
        goto L165;
          L52:
        if (dev/sober/gui/UiSounds.glide() == 0) goto L80;
        if (boolean == 0) goto L68;
        goto L71;
          L68:
          L71:
        dev/sober/gui/UiSounds.silk('glide_check_off', 1.0f, 0.44999998807907104);
        goto L165;
          L80:
        if (dev/sober/gui/UiSounds.pulse() == 0) goto L110;
        if (boolean == 0) goto L99;
        goto L102;
          L99:
          L102:
        dev/sober/gui/UiSounds.silk(1.0399999618530273, 0.9399999976158142, 0.6000000238418579);
        goto L165;
          L110:
        if (dev/sober/gui/UiSounds.silk() == 0) goto L138;
        if (boolean == 0) goto L126;
        goto L129;
          L126:
          L129:
        dev/sober/gui/UiSounds.silk('silk_off', 1.0f, 0.5);
        goto L165;
          L138:
        if (boolean == 0) goto L157;
        goto L160;
          L157:
          L160:
        dev/sober/gui/UiSounds.play(1.7000000476837158, 1.2000000476837158, 0.30000001192092896);
          L165:
        return;
    }
}
