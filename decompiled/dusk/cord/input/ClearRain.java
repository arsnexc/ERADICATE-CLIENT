// === dusk/cord/input/ClearRain   (dusk/cord/input/ClearRain.class)
abstract class ClearRain extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void soberRain(class_4597 class_4597, class_243 class_243, class_12077 class_12077, CallbackInfo callbackInfo) {
            // stack=1 locals=5 len=6
        if (dusk/cord/ClearView.rain() == 0) goto L15;
        class_12077.field_63101.clear();
          L15:
        return;
    }
    
    private void soberDrops(CallbackInfo callbackInfo) {
            // stack=1 locals=2 len=5
        if (dusk/cord/ClearView.rain() == 0) goto L10;
        callbackInfo.cancel();
          L10:
        return;
    }
}
