// === dev/sober/combat/mix/Totems   (dev/sober/combat/mix/Totems.class)
abstract class Totems extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$totem(class_2663 class_2663, CallbackInfo callbackInfo) {
            // stack=2 locals=4 len=23
        o3 = net/minecraft/class_310.method_1551();
        if (class_2663.method_11470() != 35) goto L48;
        if (o3.field_1687 == null) goto L48;
        if (o3.field_1724 == null) goto L48;
        if (class_2663.method_11469(o3.field_1687) != o3.field_1724) goto L48;
        dev/sober/combat/Combat.fire('pop');
          L48:
        return;
    }
}
