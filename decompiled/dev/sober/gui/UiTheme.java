// === dev/sober/gui/UiTheme   (dev/sober/gui/UiTheme.class)
final class UiTheme extends java/lang/Object {
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static UiTheme$Preset preset() {
            // stack=2 locals=1 len=18
        if (dev/sober/SoberClient.MODULES != null) goto L10;
        goto L21;
          L10:
          L21:
        o0 = ((dev/sober/gui/MenuOptions) dev/sober/SoberClient.MODULES.get(class dev/sober/gui/MenuOptions));
        if (o0 != null) goto L32;
        goto L42;
          L32:
          L42:
        return ((dev/sober/gui/UiTheme$Preset) o0.theme.get());
    }
    
    static int accent() {
            // stack=1 locals=0 len=2
        return dev/sober/gui/LivePalette.rgb();
    }
    
    static int tint() {
            // stack=3 locals=1 len=13
        o0 = dev/sober/gui/UiTheme.preset();
        if (o0 != dev/sober/gui/UiTheme$Preset.Custom) goto L21;
        return dev/sober/gui/UiTheme.mixRgb(dev/sober/gui/UiTheme.accent(), 0, 0.25);
          L21:
        return o0.tint;
    }
    
    static int deep() {
            // stack=3 locals=1 len=13
        o0 = dev/sober/gui/UiTheme.preset();
        if (o0 != dev/sober/gui/UiTheme$Preset.Custom) goto L21;
        return dev/sober/gui/UiTheme.mixRgb(dev/sober/gui/UiTheme.accent(), 0, 0.8799999952316284);
          L21:
        return o0.deep;
    }
    
    static int text() {
            // stack=1 locals=0 len=3
        return dev/sober/gui/UiTheme.preset().text;
    }
    
    static boolean colored() {
            // stack=1 locals=0 len=3
        return dev/sober/gui/UiTheme.preset().colored;
    }
    
    static int argb(int int, float float) {
            // stack=3 locals=3 len=17
        i2 = java/lang/Math.round(java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float)) * 255.0);
        return i2 << 24 | int & 16777215;
    }
    
    static int mixRgb(int int, int int2, float float) {
            // stack=4 locals=6 len=79
        float = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float));
        i3 = java/lang/Math.round((float) int >> 16 & 255 + (float) int2 >> 16 & 255 - int >> 16 & 255 * float);
        i4 = java/lang/Math.round((float) int >> 8 & 255 + (float) int2 >> 8 & 255 - int >> 8 & 255 * float);
        i5 = java/lang/Math.round((float) int & 255 + (float) int2 & 255 - int & 255 * float);
        return i3 << 16 | i4 << 8 | i5;
    }
}
