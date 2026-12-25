// === dev/sober/mixin/feature/ElytraFlyMixin   (dev/sober/mixin/feature/ElytraFlyMixin.class)
abstract class ElytraFlyMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private boolean sober$elytraFlyIsFallFlying(boolean boolean) {
            // stack=3 locals=5 len=24
        o2 = dev/sober/modules/ElytraFly.active;
        if (o2 != null) goto L10;
        return boolean;
          L10:
        o3 = net/minecraft/class_310.method_1551();
        o4 = o3.field_1724;
        if (this != o4) goto L43;
        if (o3.method_18854() == 0) goto L43;
        goto L44;
          L43:
          L44:
        return boolean;
    }
}
