// === dusk/Landing   (dusk/Landing.class)
final class Landing extends java/lang/Object {
    static final BoolSetting burst;
    static final BoolSetting sound;
    static boolean loading;
    static final Set played;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void load(Properties properties) {
            // stack=4 locals=2 len=29
        dusk/Fullbright.load(properties);
        dusk/Landing.loading = 1;
        dusk/Landing.burst.set(java/lang/Boolean.valueOf(java/lang/Boolean.parseBoolean(properties.getProperty('pearl.burst', 'true'))));
        dusk/Landing.sound.set(java/lang/Boolean.valueOf(java/lang/Boolean.parseBoolean(properties.getProperty('pearl.sound', 'true'))));
        dusk/Landing.loading = 0;
        goto L62;
        o1 = <stack-empty>;
        dusk/Landing.loading = 0;
        throw o1;
          L62:
        return;
    }
    
    static void save(Properties properties) {
            // stack=3 locals=1 len=19
        dusk/Fullbright.save(properties);
        properties.setProperty('pearl.burst', ((java/lang/Boolean) dusk/Landing.burst.get()).toString());
        properties.setProperty('pearl.sound', ((java/lang/Boolean) dusk/Landing.sound.get()).toString());
        return;
    }
    
    static int decode(int int, int int2) {
            // stack=3 locals=2 len=13
        if (int2 != 3) goto L15;
        goto L20;
          L15:
          L20:
        return dusk/Panorama.decode(int, int2);
    }
    
    static int encode(int int, int int2) {
            // stack=2 locals=2 len=11
        if (int2 != 3) goto L11;
        goto L16;
          L11:
          L16:
        return dusk/Panorama.encode(int, int2);
    }
    
    static void hit(class_1684 class_1684, double double, double double2, double double3, boolean boolean) {
            // stack=16 locals=18 len=141
        o9 = class_1684.method_73183();
        if ((o9 instanceof net/minecraft/class_638) == 0) goto L28;
        o8 = ((net/minecraft/class_638) o9);
        if (dusk/Dusk.mode(3) >= 0) goto L29;
          L28:
        return;
          L29:
        o9 = net/minecraft/class_310.method_1551();
        o10 = o9.field_1724;
        if (o10 == null) goto L65;
        if (o8 != o9.field_1687) goto L65;
        if (class_1684.method_24921() == o10) goto L66;
          L65:
        return;
          L66:
        if (boolean == 0) goto L143;
        d11 = o10.method_23317() - double;
        d13 = o10.method_23318() - double2;
        d15 = o10.method_23321() - double3;
        if (Double.compare(d11 * d11 + d13 * d13 + d15 * d15, 9.0) <= 0) goto L124;
        return;
          L124:
        double = o10.method_23317();
        double2 = o10.method_23318();
        double3 = o10.method_23321();
          L143:
        if (dusk/Landing.played.add(class_1684) != 0) goto L156;
        return;
          L156:
        if (((java/lang/Boolean) dusk/Landing.sound.get()).booleanValue() == 0) goto L183;
        o10.method_5783(net/minecraft/class_3417.field_26980, 0.550000011920929, 1.350000023841858);
          L183:
        if (((java/lang/Boolean) dusk/Landing.burst.get()).booleanValue() == 0) goto L296;
        d11 = 0;
          L201:
        if (d11 >= 16) goto L296;
        d12 = (double) d11 * 3.141592653589793 / 8.0;
        d14 = java/lang/Math.cos(d12);
        d16 = java/lang/Math.sin(d12);
        o8.method_8406(net/minecraft/class_2398.field_11207, double + 0.23 * d14, double2 + 0.16, double3 + 0.23 * d16, 0.115 * d14, 0.045 + 0.025 * (double) d11 % 3, 0.115 * d16);
        d11 += 1;
        goto L201;
          L296:
        return;
    }
    
    private static /*syn*/ void lambda$static$1(Boolean boolean) {
            // stack=1 locals=1 len=4
        if (dusk/Landing.loading != 0) goto L9;
        dusk/Dusk.save();
          L9:
        return;
    }
    
    private static /*syn*/ void lambda$static$0(Boolean boolean) {
            // stack=1 locals=1 len=4
        if (dusk/Landing.loading != 0) goto L9;
        dusk/Dusk.save();
          L9:
        return;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=28
        new dev/sober/setting/BoolSetting('Impact Burst', 'A small ring of sparks when your pearl lands.', 1);
        dusk/Landing.burst = new dev/sober/setting/BoolSetting('Impact Burst', 'A small ring of sparks when your pearl lands.', 1);
        new dev/sober/setting/BoolSetting('Impact Sound', 'A soft amethyst chime on landing.', 1);
        dusk/Landing.sound = new dev/sober/setting/BoolSetting('Impact Sound', 'A soft amethyst chime on landing.', 1);
        new java/util/WeakHashMap();
        dusk/Landing.played = java/util/Collections.newSetFromMap(new java/util/WeakHashMap());
        dusk/Landing.burst.onChanged([lambda: accept()]);
        dusk/Landing.sound.onChanged([lambda: accept()]);
        return;
    }
}
