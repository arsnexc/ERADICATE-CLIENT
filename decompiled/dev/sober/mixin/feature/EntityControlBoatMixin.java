// === dev/sober/mixin/feature/EntityControlBoatMixin   (dev/sober/mixin/feature/EntityControlBoatMixin.class)
abstract class EntityControlBoatMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private boolean sober$entityControlInputLeft(boolean boolean) {
            // stack=1 locals=2 len=10
        if (boolean == 0) goto L18;
        if (dev/sober/modules/entitycontrol/EntityControlVehicleHook.locksBoatTurning(((net/minecraft/class_10255) this)) != 0) goto L18;
        goto L19;
          L18:
          L19:
        return 0;
    }
    
    private boolean sober$entityControlInputRight(boolean boolean) {
            // stack=1 locals=2 len=10
        if (boolean == 0) goto L18;
        if (dev/sober/modules/entitycontrol/EntityControlVehicleHook.locksBoatTurning(((net/minecraft/class_10255) this)) != 0) goto L18;
        goto L19;
          L18:
          L19:
        return 0;
    }
}
