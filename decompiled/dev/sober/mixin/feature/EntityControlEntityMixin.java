// === dev/sober/mixin/feature/EntityControlEntityMixin   (dev/sober/mixin/feature/EntityControlEntityMixin.class)
abstract class EntityControlEntityMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private class_243 sober$entityControlVehicleMove(class_243 class_243, class_1313 class_1313) {
            // stack=3 locals=3 len=10
        if (dev/sober/modules/entitycontrol/EntityControlVehicleHook.anyActive != 0) goto L10;
        goto L19;
          L10:
          L19:
        return dev/sober/modules/entitycontrol/EntityControlVehicleHook.onEntityMove(((net/minecraft/class_1297) this), class_1313, class_243);
    }
}
