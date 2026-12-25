// === dusk/festive/Bounds   (dusk/festive/Bounds.class)
final class Bounds extends java/lang/Object {
    static final int SIZE;
    private static final float HAT;
    private static final float HELMET;
    static int sources;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void bounds(class_591 class_591, class_10055 class_10055, float[] floatArr) {
            // stack=8 locals=7 len=189
        dusk/festive/Bounds.set(floatArr, -4.0, -8.0, -4.0, 4.0, 0.0f, 4.0);
        floatArr[6] = 4.0;
        i3 = 0;
        o4 = null;
        if (o4 == null) goto L88;
        o5 = null;
        if (o5 == null) goto L88;
        dusk/festive/Bounds.set(floatArr, o5[0], o5[1], o5[2], o5[3], o5[4], o5[5]);
        floatArr[6] = o5[7];
        i3 = i3 | 1;
          L88:
        if (class_591.field_3394.field_3665 == 0) goto L204;
        o5 = null;
        if (o5 == null) goto L173;
        o6 = null;
        if (o6 == null) goto L170;
        dusk/festive/Bounds.union(floatArr, o6[0], o6[1], o6[2], o6[3], o6[4], o6[5]);
        floatArr[6] = java/lang/Math.max(floatArr[6], o6[7]);
        i3 = i3 | 2;
          L170:
        goto L204;
          L173:
        if (o4 != null) goto L204;
        dusk/festive/Bounds.union(floatArr, -4.5, -8.5, -4.5, 4.5, 0.5, 4.5);
        floatArr[6] = 4.5;
        i3 = i3 | 4;
          L204:
        if (dusk/festive/Bounds.helmet(class_10055.field_55309) == 0) goto L234;
        dusk/festive/Bounds.union(floatArr, -5.0, -9.0, -5.0, 5.0, 1.0f, 5.0);
        i3 = i3 | 8;
          L234:
        if (class_10055.field_55315 == null) goto L261;
        dusk/festive/Bounds.union(floatArr, -4.849999904632568, -9.850000381469727, -4.849999904632568, 4.849999904632568, 0.0f, 4.849999904632568);
        i3 = i3 | 16;
          L261:
        if (class_10055.field_53467.method_65606() != 0) goto L287;
        dusk/festive/Bounds.item(class_10055.field_53467.method_72173(), floatArr);
        i3 = i3 | 32;
          L287:
        if (class_10055.field_62758 == 0) goto L314;
        dusk/festive/Bounds.union(floatArr, -9.0, -14.0, -1.0, 9.0, -5.0, 1.0f);
        i3 = i3 | 64;
          L314:
        dusk/festive/Bounds.sources = i3;
        return;
    }
    
    private static boolean helmet(class_1799 class_1799) {
            // stack=2 locals=2 len=24
        if (class_1799.method_7960() == 0) goto L9;
        return 0;
          L9:
        o1 = ((net/minecraft/class_10192) class_1799.method_58694(net/minecraft/class_9334.field_54196));
        if (o1 == null) goto L48;
        if (o1.comp_3174() != net/minecraft/class_1304.field_6169) goto L48;
        if (o1.comp_3176().isPresent() == 0) goto L48;
        goto L49;
          L48:
          L49:
        return 0;
    }
    
    private static void item(class_238 class_238, float[] floatArr) {
            // stack=7 locals=9 len=74
        if (class_238 == null) goto L22;
        if (Double.compare(class_238.method_17939(), 0.0) > 0) goto L38;
        if (Double.compare(class_238.method_17940(), 0.0) > 0) goto L38;
          L22:
        dusk/festive/Bounds.union(floatArr, -5.0, -9.0, -5.0, 5.0, 1.0f, 5.0);
        return;
          L38:
        f2 = 10.0;
        f3 = (float) (-class_238.field_1320) * f2;
        f4 = (float) (-class_238.field_1323) * f2;
        f5 = -4.0 - (float) class_238.field_1325 * f2;
        f6 = -4.0 - (float) class_238.field_1322 * f2;
        f7 = (float) class_238.field_1321 * f2;
        f8 = (float) class_238.field_1324 * f2;
        dusk/festive/Bounds.union(floatArr, f3, f5, f7, f4, f6, f8);
        return;
    }
    
    private static void set(float[] floatArr, float float, float float2, float float3, float float4, float float5, float float6) {
            // stack=3 locals=7 len=25
        floatArr[0] = float;
        floatArr[1] = float2;
        floatArr[2] = float3;
        floatArr[3] = float4;
        floatArr[4] = float5;
        floatArr[5] = float6;
        return;
    }
    
    private static void union(float[] floatArr, float float, float float2, float float3, float float4, float float5, float float6) {
            // stack=4 locals=7 len=49
        floatArr[0] = java/lang/Math.min(floatArr[0], float);
        floatArr[1] = java/lang/Math.min(floatArr[1], float2);
        floatArr[2] = java/lang/Math.min(floatArr[2], float3);
        floatArr[3] = java/lang/Math.max(floatArr[3], float4);
        floatArr[4] = java/lang/Math.max(floatArr[4], float5);
        floatArr[5] = java/lang/Math.max(floatArr[5], float6);
        return;
    }
}
