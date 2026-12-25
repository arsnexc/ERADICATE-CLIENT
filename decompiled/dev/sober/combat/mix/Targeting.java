// === dev/sober/combat/mix/Targeting   (dev/sober/combat/mix/Targeting.class)
abstract class Targeting extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$margin(CallbackInfoReturnable callbackInfoReturnable) {
            // stack=2 locals=4 len=16
        o3 = this;
        if ((o3 instanceof net/minecraft/class_1657) == 0) goto L29;
        o2 = ((net/minecraft/class_1657) o3);
        if (o2.method_73183().method_8608() == 0) goto L29;
        dev/sober/combat/Combat.margin(o2, callbackInfoReturnable);
          L29:
        return;
    }
}
