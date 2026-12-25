// === dusk/cord/input/ClearOverlay   (dusk/cord/input/ClearOverlay.class)
abstract class ClearOverlay extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static void soberWater(CallbackInfo callbackInfo) {
            // stack=1 locals=1 len=5
        if (dusk/cord/ClearView.on() == 0) goto L10;
        callbackInfo.cancel();
          L10:
        return;
    }
    
    private static void soberFlames(CallbackInfo callbackInfo) {
            // stack=1 locals=2 len=16
        o1 = net/minecraft/class_310.method_1551().field_1724;
        if (o1 == null) goto L27;
        if (o1.method_5771() == 0) goto L27;
        if (dusk/cord/ClearView.lava() == 0) goto L37;
        goto L33;
          L27:
        if (dusk/cord/ClearView.flames() == 0) goto L37;
          L33:
        callbackInfo.cancel();
          L37:
        return;
    }
}
