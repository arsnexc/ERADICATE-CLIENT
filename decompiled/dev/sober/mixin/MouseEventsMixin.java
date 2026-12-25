// === dev/sober/mixin/MouseEventsMixin   (dev/sober/mixin/MouseEventsMixin.class)
abstract class MouseEventsMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$mouseButtonEvent(long long, class_11910 class_11910, int int, CallbackInfo callbackInfo) {
            // stack=5 locals=6 len=11
        if (dev/sober/event/impl/MouseInputEvent.dispatch(long, class_11910.comp_4801(), int, class_11910.comp_4797()) == 0) goto L22;
        callbackInfo.cancel();
          L22:
        return;
    }
}
