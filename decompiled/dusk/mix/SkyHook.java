// === dusk/mix/SkyHook   (dusk/mix/SkyHook.class)
abstract class SkyHook extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private int soberTint(int int) {
            // stack=2 locals=3 len=13
        i2 = dusk/Dusk.mode(1);
        if (i2 < 0) goto L21;
        if (i2 >= 3) goto L21;
        goto L22;
          L21:
          L22:
        return int;
    }
    
    private void soberPanorama(int int, CallbackInfo callbackInfo) {
            // stack=1 locals=3 len=6
        if (dusk/Panorama.active() == 0) goto L13;
        dusk/Panorama.render();
        callbackInfo.cancel();
          L13:
        return;
    }
    
    private void soberLights(CallbackInfo callbackInfo) {
            // stack=1 locals=2 len=5
        if (dusk/Panorama.active() == 0) goto L10;
        callbackInfo.cancel();
          L10:
        return;
    }
    
    private void soberRelease(CallbackInfo callbackInfo) {
            // stack=0 locals=2 len=2
        dusk/Panorama.release();
        return;
    }
}
