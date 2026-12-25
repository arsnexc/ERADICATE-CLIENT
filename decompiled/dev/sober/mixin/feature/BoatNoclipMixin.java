// === dev/sober/mixin/feature/BoatNoclipMixin   (dev/sober/mixin/feature/BoatNoclipMixin.class)
abstract class BoatNoclipMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private boolean sober$boatNoclipCollide(boolean boolean) {
            // stack=2 locals=3 len=22
        if (boolean == 0) goto L44;
        if (dev/sober/modules/BoatNoclip.active == null) goto L44;
        o2 = ((net/minecraft/class_10255) this);
        if (o2.method_73183().method_8608() == 0) goto L38;
        if (o2.method_5642() == net/minecraft/class_310.method_1551().field_1724) goto L42;
          L38:
        goto L43;
          L42:
          L43:
        return 0;
          L44:
        return boolean;
    }
}
