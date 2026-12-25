// === dev/sober/mixin/feature/EntityControlMobMixin   (dev/sober/mixin/feature/EntityControlMobMixin.class)
abstract class EntityControlMobMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private boolean sober$entityControlSpoofSaddle(boolean boolean) {
            // stack=1 locals=2 len=8
        if (boolean != 0) goto L10;
        if (dev/sober/modules/EntityControl.spoofSaddle() == 0) goto L14;
          L10:
        goto L15;
          L14:
          L15:
        return 0;
    }
}
