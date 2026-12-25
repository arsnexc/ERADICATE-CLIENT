// === dusk/cord/input/ToyHook   (dusk/cord/input/ToyHook.class)
abstract class ToyHook extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$toy(class_10042 class_10042, class_4587 class_4587, class_11659 class_11659, class_12075 class_12075, CallbackInfo callbackInfo) {
            // stack=3 locals=7 len=14
        if ((class_10042 instanceof net/minecraft/class_10055) == 0) goto L28;
        o6 = ((net/minecraft/class_10055) class_10042);
        if (dusk/toys/ToyRenderer.submit(o6, class_4587, class_11659) == 0) goto L28;
        callbackInfo.cancel();
          L28:
        return;
    }
}
