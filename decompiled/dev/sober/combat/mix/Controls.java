// === dev/sober/combat/mix/Controls   (dev/sober/combat/mix/Controls.class)
abstract class Controls extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$attack(CallbackInfoReturnable callbackInfoReturnable) {
            // stack=2 locals=2 len=8
        if (dev/sober/combat/Combat.fire('attack') == 0) goto L16;
        callbackInfoReturnable.setReturnValue(java/lang/Boolean.valueOf(0));
          L16:
        return;
    }
    
    private void sober$use(CallbackInfo callbackInfo) {
            // stack=1 locals=2 len=6
        if (dev/sober/combat/Combat.fire('use') == 0) goto L12;
        callbackInfo.cancel();
          L12:
        return;
    }
    
    private void sober$mine(boolean boolean, CallbackInfo callbackInfo) {
            // stack=1 locals=3 len=8
        if (boolean == 0) goto L16;
        if (dev/sober/combat/Combat.fire('mine') == 0) goto L16;
        callbackInfo.cancel();
          L16:
        return;
    }
}
