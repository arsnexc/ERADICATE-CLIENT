// === dusk/optics/hooks/BlastDebris   (dusk/optics/hooks/BlastDebris.class)
abstract class BlastDebris extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$debris(CallbackInfo callbackInfo) {
            // stack=1 locals=2 len=5
        if (dusk/optics/VisualTrio.clear() == 0) goto L10;
        callbackInfo.cancel();
          L10:
        return;
    }
}
