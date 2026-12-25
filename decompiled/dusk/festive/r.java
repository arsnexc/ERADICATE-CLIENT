// === dusk/festive/r   (dusk/festive/r.class)
final class r extends java/lang/Object {
    private static final w RIG;
    private static final b$r MESH;
    private static final float[] HEAD;
    private static boolean built;
    private static i devDesign;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static Wardrobe$Hat module() {
            // stack=1 locals=0 len=2
        return dusk/Wardrobe.CHRISTMAS_HAT;
    }
    
    static boolean wears(class_10055 class_10055) {
            // stack=2 locals=2 len=31
        o1 = net/minecraft/class_310.method_1551().field_1724;
        if (dusk/festive/r.module().wearing() == 0) goto L65;
        if (o1 == null) goto L65;
        if (class_10055.field_53528 != o1.method_5628()) goto L65;
        if (class_10055.field_53333 != 0) goto L65;
        if (class_10055.field_53542 != 0) goto L65;
        if (class_10055.method_62613(net/minecraft/class_4050.field_18078) != 0) goto L65;
        if (0 != 0) goto L65;
        goto L66;
          L65:
          L66:
        return 0;
    }
    
    static b$r update(class_10055 class_10055, class_591 class_591) {
            // stack=5 locals=5 len=42
        o2 = dusk/festive/r.module();
        if (dusk/festive/r.devDesign == null) goto L16;
        goto L20;
          L16:
          L20:
        o3 = o2.selected();
        i4 = dusk/festive/r.RIG.update(class_10055, o2.floppy.enabled(), o3);
        if (i4 != 0) goto L53;
        if (dusk/festive/r.built == 0) goto L53;
        return dusk/festive/r.MESH;
          L53:
        dusk/festive/r.built = 1;
        dusk/festive/Bounds.bounds(class_591, class_10055, dusk/festive/r.HEAD);
        dusk/festive/r.MESH.clear();
        dusk/festive/b.build(dusk/festive/r.MESH, o3, dusk/festive/r.HEAD, dusk/festive/r.RIG, o2.colour.get().intValue());
        return dusk/festive/r.MESH;
    }
    
    static void raise(class_10055 class_10055, float[] floatArr) {
            // stack=5 locals=7 len=70
        if (dusk/festive/r.wears(class_10055) != 0) goto L8;
        return;
          L8:
        if (dusk/festive/r.devDesign == null) goto L20;
        goto L26;
          L20:
          L26:
        o2 = dusk/festive/r.module().selected();
        f3 = floatArr[3] - floatArr[0] / 2.0f;
        f4 = floatArr[5] - floatArr[2] / 2.0f;
        f5 = java/lang/Math.max(0.800000011920929, java/lang/Math.min(1.4500000476837158, java/lang/Math.min(f3, f4) / 4.5));
        switch (dusk/festive/r$w.$SwitchMap$dev$sober$christmas$HatDesign[o2.ordinal()]) {
          // (switch bodies unparsed)
        }
          L112:
        new java/lang/MatchException(null, null);
        throw new java/lang/MatchException(null, null);
          L122:
        goto L139;
          L127:
        goto L139;
          L132:
        goto L139;
          L137:
          L139:
        f6 = 6.0;
        floatArr[1] = floatArr[1] - f6 * f5;
        return;
    }
    
    static void preview(boolean boolean) {
            // stack=4 locals=1 len=14
        if (boolean == 0) goto L18;
        dusk/festive/r.RIG.kick(0.0f, -2.5, 5.5);
        goto L29;
          L18:
        dusk/festive/r.RIG.kick(7.5, 1.2000000476837158, 0.0f);
          L29:
        return;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=12
        new dusk/festive/w();
        dusk/festive/r.RIG = new dusk/festive/w();
        new dusk/festive/b$r();
        dusk/festive/r.MESH = new dusk/festive/b$r();
        dusk/festive/r.HEAD = new prim array;
        return;
    }
}
