// === dev/sober/mixin/feature/JesusPowderSnowMixin   (dev/sober/mixin/feature/JesusPowderSnowMixin.class)
abstract class JesusPowderSnowMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static boolean sober$jesusWalkOnPowderSnow(boolean boolean, class_1297 class_1297) {
            // stack=2 locals=3 len=19
        if (boolean == 0) goto L6;
        return 1;
          L6:
        o2 = dev/sober/modules/Jesus.active;
        if (o2 == null) goto L35;
        if (class_1297 != net/minecraft/class_310.method_1551().field_1724) goto L35;
        if (o2.canWalkOnPowderSnow() == 0) goto L35;
        goto L36;
          L35:
          L36:
        return 0;
    }
}
