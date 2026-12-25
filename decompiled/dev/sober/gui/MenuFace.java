// === dev/sober/gui/MenuFace   (dev/sober/gui/MenuFace.class)
final class MenuFace extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static List rows(Module module) {
            // stack=1 locals=1 len=8
        if ((module instanceof dev/sober/gui/MenuOptions) == 0) goto L13;
        goto L17;
          L13:
          L17:
        return module.getSettings();
    }
    
    static boolean binding(Module module) {
            // stack=1 locals=1 len=10
        if ((module instanceof dev/sober/gui/MenuOptions) != 0) goto L18;
        if (module.bindable() == 0) goto L18;
        goto L19;
          L18:
          L19:
        return 0;
    }
    
    static String header(Module module) {
            // stack=1 locals=1 len=7
        if ((module instanceof dev/sober/gui/MenuOptions) == 0) goto L12;
        goto L14;
          L12:
          L14:
        return 'PRESETS';
    }
    
    private static float width(String s) {
            // stack=4 locals=1 len=6
        return dev/sober/gui/CrispText.width(s, 'xuong-regular.ttf', 10.0, 0.0f);
    }
    
    static void skin(class_332 class_332, String s, int int, int int2, int int3, int int4, boolean boolean) {
            // stack=8 locals=8 len=74
        if (Float.compare(dev/sober/gui/MenuFace.width(s), (float) int3) <= 0) goto L59;
          L11:
        if (s.isEmpty() != 0) goto L52;
        if (Float.compare(dev/sober/gui/MenuFace.width([lambda: makeConcatWithConstants(s)]), (float) int3) <= 0) goto L52;
        s = s.substring(0, s.offsetByCodePoints(s.length(), 1));
        goto L11;
          L52:
        s = [lambda: makeConcatWithConstants(s)];
          L59:
        if (boolean == 0) goto L80;
        goto L81;
          L80:
          L81:
        f7 = (float) int3 - dev/sober/gui/MenuFace.width(s) * 0.5 + 0.0f;
        if (int4 == -15724528) goto L113;
        dev/sober/gui/CrispText.draw(class_332, s, 'xuong-regular.ttf', f7 + 0.550000011920929, (float) int2 + 8.550000190734863, 10.0, 0.0f, -1728053248);
          L113:
        dev/sober/gui/CrispText.draw(class_332, s, 'xuong-regular.ttf', f7, (float) int2 + 8.0, 10.0, 0.0f, int4);
        return;
    }
    
    static void dropdown(class_332 class_332, class_327 class_327, String s, int int, int int2, int int3) {
            // stack=5 locals=6 len=7
        dev/sober/gui/MenuFace.centered(class_332, s, int, int2, int3);
        return;
    }
    
    static void centered(class_332 class_332, String s, int int, int int2, int int3) {
            // stack=8 locals=6 len=35
        f5 = (float) int - dev/sober/gui/MenuFace.width(s) * 0.5;
        dev/sober/gui/CrispText.draw(class_332, s, 'xuong-regular.ttf', f5 + 0.550000011920929, (float) int2 + 8.550000190734863, 10.0, 0.0f, -1728053248);
        dev/sober/gui/CrispText.draw(class_332, s, 'xuong-regular.ttf', f5, (float) int2 + 8, 10.0, 0.0f, int3);
        return;
    }
}
