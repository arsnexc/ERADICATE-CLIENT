// === dev/sober/mixin/feature/FlyEntityMixin   (dev/sober/mixin/feature/FlyEntityMixin.class)
abstract class FlyEntityMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private boolean sober$flyIsInWater(boolean boolean) {
            // stack=1 locals=2 len=9
        if (boolean == 0) goto L15;
        if (this.sober$flyAffects() != 0) goto L15;
        goto L16;
          L15:
          L16:
        return 0;
    }
    
    private boolean sober$flyIsInLava(boolean boolean) {
            // stack=1 locals=2 len=9
        if (boolean == 0) goto L15;
        if (this.sober$flyAffects() != 0) goto L15;
        goto L16;
          L15:
          L16:
        return 0;
    }
    
    private boolean sober$flyIsUnderWater(boolean boolean) {
            // stack=1 locals=2 len=9
        if (boolean == 0) goto L15;
        if (this.sober$flyAffects() != 0) goto L15;
        goto L16;
          L15:
          L16:
        return 0;
    }
    
    private boolean sober$flyAffects() {
            // stack=2 locals=1 len=10
        if (dev/sober/modules/Fly.active == null) goto L20;
        if (this != net/minecraft/class_310.method_1551().field_1724) goto L20;
        goto L21;
          L20:
          L21:
        return 0;
    }
}
