// === dev/sober/mixin/feature/PlayerAttackMixin   (dev/sober/mixin/feature/PlayerAttackMixin.class)
abstract class PlayerAttackMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$onAttack(class_1297 class_1297, CallbackInfo callbackInfo) {
            // stack=2 locals=3 len=8
        if (this != net/minecraft/class_310.method_1551().field_1724) goto L15;
        dev/sober/event/impl/PlayerAttackEntityEvent.dispatch(class_1297);
          L15:
        return;
    }
    
    private float sober$flySpeed(float float) {
            // stack=2 locals=5 len=28
        o2 = dev/sober/modules/Fly.active;
        if (o2 != null) goto L10;
        return float;
          L10:
        o3 = net/minecraft/class_310.method_1551().field_1724;
        if (o3 == null) goto L48;
        if (this != o3) goto L48;
        f4 = o2.getOffGroundSpeed(o3);
        if (Float.compare(f4, -1.0) == 0) goto L46;
        goto L47;
          L46:
          L47:
        return float;
          L48:
        return float;
    }
}
