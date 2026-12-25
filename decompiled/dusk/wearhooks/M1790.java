// === dusk/wearhooks/M1790   (dusk/wearhooks/M1790.class)
abstract class M1790 extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void soberWear$wingsInstead(class_4587 class_4587, class_11659 class_11659, int int, class_10034 class_10034, float float, float float2, CallbackInfo callbackInfo) {
            // stack=1 locals=9 len=12
        if ((class_10034 instanceof net/minecraft/class_10055) == 0) goto L28;
        o8 = ((net/minecraft/class_10055) class_10034);
        if (dusk/feather/e.hidesElytra(o8) == 0) goto L28;
        callbackInfo.cancel();
          L28:
        return;
    }
}
