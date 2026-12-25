// === dev/sober/gui/WorldLabel   (dev/sober/gui/WorldLabel.class)
final class WorldLabel extends java/lang/Object {
    private static final int PRIMARY;
    private static final int SECONDARY;
    private static final float MAIN_PX;
    private static final float SMALL_PX;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static float[] project(class_310 class_310, class_243 class_243, float float, float float2) {
            // stack=4 locals=8 len=83
        o4 = class_310.field_1773.method_19418();
        if (o4 == null) goto L149;
        if (o4.method_19332() == 0) goto L149;
        if (dev/sober/util/TracerEngine.isInFront(o4, class_243) == 0) goto L149;
        o5 = class_310.field_1773.method_70778(class_243);
        if (java/lang/Double.isFinite(o5.field_1352) == 0) goto L147;
        if (java/lang/Double.isFinite(o5.field_1351) == 0) goto L147;
        f6 = (float) o5.field_1352 + 1.0 * 0.5 * float;
        f7 = (float) 1.0 - o5.field_1351 * 0.5 * float2;
        if (Float.compare(f6, -200.0) < 0) goto L145;
        if (Float.compare(f6, float + 200.0) > 0) goto L145;
        if (Float.compare(f7, -100.0) < 0) goto L145;
        if (Float.compare(f7, float2 + 100.0) > 0) goto L145;
        new prim array[0] = f6;
        new prim array[1] = f7;
        goto L146;
          L145:
          L146:
        return null;
          L147:
        return null;
          L149:
        return null;
    }
    
    static void drawText(OverlayCanvas overlayCanvas, float float, float float2, String s, String s2, float float3) {
            // stack=7 locals=11 len=69
        f6 = 6.0;
        f7 = dev/sober/gui/OverlayCanvas.textWidth(s, 17.0);
        if (s2 != null) goto L21;
        goto L28;
          L21:
          L28:
        f8 = dev/sober/gui/OverlayCanvas.textWidth(s2, 14.0);
        if (s2 != null) goto L42;
        goto L47;
          L42:
          L47:
        f9 = (float) java/lang/Math.round(f7 - 0.0f + f6 + f8 * 0.5);
        f10 = (float) java/lang/Math.round(float2 - 5.0 - 17.0);
        overlayCanvas.addText(17.0, f9, f10, dev/sober/gui/WorldLabel.fade(1, float3), s, 1);
        if (s2 == null) goto L127;
        overlayCanvas.addText(14.0, (float) java/lang/Math.round(f9 + f7 + f6), f10 + 2.4000000953674316, dev/sober/gui/WorldLabel.fade(-1315861, float3), s2, 1);
          L127:
        return;
    }
    
    private static int fade(int int, float float) {
            // stack=4 locals=3 len=20
        i2 = java/lang/Math.round((float) int >>> 24 * java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float)));
        return i2 << 24 | int & 16777215;
    }
}
