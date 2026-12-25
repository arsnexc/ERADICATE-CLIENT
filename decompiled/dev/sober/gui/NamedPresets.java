// === dev/sober/gui/NamedPresets   (dev/sober/gui/NamedPresets.class)
final class NamedPresets extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static float width(String s, float float, boolean boolean) {
            // stack=3 locals=3 len=12
        return java/lang/Math.max(34.0, (float) net/minecraft/class_310.method_1551().field_1772.method_1727(s) * 0.8999999761581421 + 2.0f);
    }
    
    static String fit(String s, float float, float float2, boolean boolean) {
            // stack=1 locals=4 len=2
        return s;
    }
    
    static void label(SettingsPane settingsPane, class_332 class_332, String s, float float, float float2, float float3, int int, boolean boolean) {
            // stack=7 locals=13 len=59
        o8 = net/minecraft/class_310.method_1551().field_1772;
        o9 = class_332.method_51448();
        f10 = dev/sober/gui/NamedPresets.width(s, float3, boolean);
        f11 = f10 - (float) o8.method_1727(s) * 0.8999999761581421 * 0.5;
        o9.pushMatrix();
        o9.translate(float + f11, float2 - 0.25);
        o9.scale(0.8999999761581421, 0.8999999761581421);
        class_332.method_25303(o8, s, 0, 0, int | -16777216);
        o9.popMatrix();
        goto L107;
        o12 = <stack-empty>;
        o9.popMatrix();
        throw o12;
          L107:
        return;
    }
}
