// === dusk/wavehooks/M1692   (dusk/wavehooks/M1692.class)
abstract class M1692 extends java/lang/Object {
    private static final String FALL_ON;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$shockwaveLand(double double, boolean boolean, class_2680 class_2680, class_2338 class_2338, CallbackInfo callbackInfo) {
            // stack=3 locals=8 len=12
        if (dusk/Wave.SHOCKWAVE.enabled() != 0) goto L10;
        return;
          L10:
        o7 = ((net/minecraft/class_1297) this);
        dusk/wave/i.onLand(o7, o7.field_6017);
        return;
    }
    
    private void sober$shockwaveStep(class_2338 class_2338, class_2680 class_2680, CallbackInfo callbackInfo) {
            // stack=1 locals=4 len=8
        if (dusk/Wave.SHOCKWAVE.enabled() != 0) goto L10;
        return;
          L10:
        dusk/wave/i.onStep(((net/minecraft/class_1297) this));
        return;
    }
}
