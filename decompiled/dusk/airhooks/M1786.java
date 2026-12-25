// === dusk/airhooks/M1786   (dusk/airhooks/M1786.class)
abstract class M1786 extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void soberAir$precipitation(class_1937 class_1937, int int, float float, class_243 class_243, class_12077 class_12077, CallbackInfo callbackInfo) {
            // stack=2 locals=7 len=17
        if (dusk/Atmosphere.WEATHER.enabled() == 0) goto L44;
        if (0 != 0) goto L44;
        class_12077.field_63103 = 0.0f;
        class_12077.field_63101.clear();
        class_12077.field_63102.clear();
        callbackInfo.cancel();
          L44:
        return;
    }
    
    private void soberAir$rainSound(class_638 class_638, class_4184 class_4184, int int, class_4066 class_4066, int int2, CallbackInfo callbackInfo) {
            // stack=1 locals=7 len=6
        if (dusk/Atmosphere.WEATHER.enabled() == 0) goto L14;
        callbackInfo.cancel();
          L14:
        return;
    }
}
