// === dusk/wavehooks/M1693   (dusk/wavehooks/M1693.class)
abstract class M1693 extends java/lang/Object {
    private static final String RENDER_LEVEL;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$shockwave(class_9779 class_9779, CallbackInfo callbackInfo) {
            // stack=1 locals=3 len=7
        if (dusk/Wave.SHOCKWAVE.enabled() != 0) goto L10;
        return;
          L10:
        dusk/wave/i.render(0);
        return;
    }
}
