// === dusk/mix/PlateEntity   (dusk/mix/PlateEntity.class)
abstract class PlateEntity extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$names(class_1297 class_1297, float float, CallbackInfoReturnable callbackInfoReturnable) {
            // stack=2 locals=6 len=21
        if (dusk/Plates.handles(class_1297) != 0) goto L8;
        return;
          L8:
        o4 = ((net/minecraft/class_10017) callbackInfoReturnable.getReturnValue());
        o4.field_53337 = null;
        if ((o4 instanceof net/minecraft/class_10055) == 0) goto L44;
        o5 = ((net/minecraft/class_10055) o4);
        o5.field_53525 = null;
          L44:
        return;
    }
}
