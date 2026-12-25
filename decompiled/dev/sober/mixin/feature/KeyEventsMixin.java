// === dev/sober/mixin/feature/KeyEventsMixin   (dev/sober/mixin/feature/KeyEventsMixin.class)
abstract class KeyEventsMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$onKeyPress(long long, int int, class_11908 class_11908, CallbackInfo callbackInfo) {
            // stack=4 locals=6 len=12
        if (dev/sober/event/impl/KeyInputEvent.dispatch(class_11908.comp_4795(), class_11908.comp_4796(), int, class_11908.comp_4797()) == 0) goto L27;
        callbackInfo.cancel();
          L27:
        return;
    }
}
