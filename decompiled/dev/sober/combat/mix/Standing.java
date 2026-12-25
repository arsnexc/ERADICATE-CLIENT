// === dev/sober/combat/mix/Standing   (dev/sober/combat/mix/Standing.class)
abstract class Standing extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$static(class_4050 class_4050, CallbackInfoReturnable callbackInfoReturnable) {
            // stack=3 locals=5 len=25
        o4 = this;
        if ((o4 instanceof net/minecraft/class_1657) == 0) goto L56;
        o3 = ((net/minecraft/class_1657) o4);
        if (o3.method_73183().method_8608() == 0) goto L56;
        if (o3.method_7340() != 0) goto L56;
        if (dev/sober/combat/Combat.standing() == 0) goto L56;
        callbackInfoReturnable.setReturnValue(net/minecraft/class_4048.method_18384(0.6000000238418579, 1.7999999523162842).method_55685(1.6200000047683716));
          L56:
        return;
    }
}
