// === dev/sober/render/TracerHud   (dev/sober/render/TracerHud.class)
final class TracerHud extends java/lang/Object {
    private static final List TARGETS;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static synchronized void add(double double, double double2, double double3, int int, float float) {
            // stack=6 locals=8 len=32
        if (dev/sober/render/TracerHud.TARGETS.size() >= 512) goto L51;
        new prim array[0] = double;
        new prim array[1] = double2;
        new prim array[2] = double3;
        new prim array[3] = (double) int;
        new prim array[4] = (double) float;
        5.add(new prim array);
          L51:
        return;
    }
    
    static synchronized void render(class_332 class_332) {
            // stack=8 locals=33 len=358
        o1 = net/minecraft/class_310.method_1551();
        if (dev/sober/render/TracerHud.TARGETS.isEmpty() != 0) goto L22;
        if (o1.field_1724 != null) goto L31;
          L22:
        dev/sober/render/TracerHud.TARGETS.clear();
        return;
          L31:
        o2 = o1.field_1773.method_19418();
        o3 = o2.method_71156();
        o4 = net/minecraft/class_243.method_1030(o2.method_19329(), o2.method_19330());
        f5 = (float) class_332.method_51421();
        f6 = (float) class_332.method_51443();
        f7 = f5 / 2.0f;
        f8 = f6 / 2.0f;
        o9 = dev/sober/render/TracerHud.TARGETS.iterator();
          L93:
        if (o9.hasNext() == 0) goto L654;
        o10 = (([D) o9.next());
        new net/minecraft/class_243(o10[0], o10[1], o10[2]);
        o11 = new net/minecraft/class_243(o10[0], o10[1], o10[2]);
        o12 = o11.method_1020(o3);
        d13 = o12.method_1033();
        if (Double.compare(o12.method_1026(o4), 0.05) > 0) goto L169;
        goto L170;
          L169:
          L170:
        i15 = 0;
        if (i15 != 0) goto L223;
        o18 = o1.field_1773.method_70778(o11);
        f16 = (float) o18.field_1352 + 1.0 * 0.5 * f5;
        f17 = (float) 1.0 - o18.field_1351 * 0.5 * f6;
        goto L276;
          L223:
        o18 = o1.field_1773.method_70778(o3.method_1020(o12));
        f16 = f5 - (float) o18.field_1352 + 1.0 * 0.5 * f5;
        f17 = f6 - (float) 1.0 - o18.field_1351 * 0.5 * f6;
          L276:
        o18 = (int) (long) o10[3];
        i19 = o18 >>> 24;
        i20 = o18 & 16777215;
        f21 = f16 - f7;
        f22 = f17 - f8;
        f23 = (float) java/lang/Math.sqrt((double) f21 * f21 + f22 * f22);
        if (Float.compare(f23, 2.0f) >= 0) goto L340;
        goto L93;
          L340:
        if (i15 != 0) goto L383;
        if (Float.compare(f16, 6.0) < 0) goto L383;
        if (Float.compare(f17, 6.0) < 0) goto L383;
        if (Float.compare(f16, f5 - 6.0) > 0) goto L383;
        if (Float.compare(f17, f6 - 6.0) <= 0) goto L498;
          L383:
        if (Float.compare(f21, 0.0f) <= 0) goto L401;
        goto L406;
          L401:
          L406:
        if (Float.compare(f22, 0.0f) <= 0) goto L430;
        goto L435;
          L430:
          L435:
        f24 = java/lang/Math.min(f6 - 10.0 - f8, java/lang/Math.abs(f8 - 10.0 / f22));
        f16 = f7 + f21 * f24;
        f17 = f8 + f22 * f24;
        f21 = f16 - f7;
        f22 = f17 - f8;
        f23 = (float) java/lang/Math.sqrt((double) f21 * f21 + f22 * f22);
          L498:
        f24 = 1.0f / (float) o1.method_22683().method_4495() * java/lang/Math.max(1.0f, (float) o10[4]);
        i25 = 10;
        o26 = new prim array;
        o27 = new prim array;
        o28 = new prim array;
        o29 = new prim array;
        i30 = 0;
          L551:
        if (i30 >= i25) goto L637;
        f31 = (float) i30 / (float) i25 - 1;
        f32 = 2.0f / f23 + 1.0f - 2.0f / f23 * f31;
        o26[i30] = f7 + f21 * f32;
        o27[i30] = f8 + f22 * f32;
        o28[i30] = f24;
        o29[i30] = i19 << 24 | i20;
        i30 += 1;
        goto L551;
          L637:
        dev/sober/gui/Smooth.polyline(class_332, o26, o27, o28, o29, i25);
        goto L93;
          L654:
        dev/sober/render/TracerHud.TARGETS.clear();
        return;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=5
        new java/util/ArrayList();
        dev/sober/render/TracerHud.TARGETS = new java/util/ArrayList();
        return;
    }
}
