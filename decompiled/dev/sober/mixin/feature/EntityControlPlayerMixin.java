// === dev/sober/mixin/feature/EntityControlPlayerMixin   (dev/sober/mixin/feature/EntityControlPlayerMixin.class)
abstract class EntityControlPlayerMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private float sober$maxMountJump(float float) {
            // stack=1 locals=2 len=6
        if (dev/sober/modules/EntityControl.maxJump() == 0) goto L10;
        goto L11;
          L10:
          L11:
        return float;
    }
}
