// === dev/sober/mixin/feature/FlyPlayerMixin   (dev/sober/mixin/feature/FlyPlayerMixin.class)
abstract class FlyPlayerMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private boolean sober$flyNoSneak(boolean boolean) {
            // stack=1 locals=3 len=15
        if (boolean != 0) goto L6;
        return 0;
          L6:
        o2 = dev/sober/modules/Fly.active;
        if (o2 == null) goto L21;
        if (o2.noSneak() != 0) goto L25;
          L21:
        goto L26;
          L25:
          L26:
        return 0;
    }
    
    private float sober$flyFreecamVertical(float float) {
            // stack=1 locals=3 len=11
        o2 = dev/sober/modules/Fly.active;
        if (o2 == null) goto L19;
        if (o2.suppressFlightVerticalInput() == 0) goto L19;
        goto L20;
          L19:
          L20:
        return float;
    }
}
