// === dusk/wavehooks/M1696   (dusk/wavehooks/M1696.class)
abstract class M1696 extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$shockwaveBlast(class_2664 class_2664, CallbackInfo callbackInfo) {
            // stack=2 locals=3 len=10
        if (dusk/Wave.SHOCKWAVE.enabled() != 0) goto L10;
        return;
          L10:
        dusk/wave/i.onBlast(class_2664.comp_2883(), class_2664.comp_4594());
        return;
    }
}
