// === dusk/camhooks/EntityLookMixin   (dusk/camhooks/EntityLookMixin.class)
abstract class EntityLookMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$cameraLook(double double, double double2, CallbackInfo callbackInfo) {
            // stack=5 locals=8 len=38
        if (this != net/minecraft/class_310.method_1551().field_1724) goto L89;
        o6 = ((dev/sober/modules/Freecam) dusk/Cameras.lookup(dev/sober/SoberClient.MODULES, class dev/sober/modules/Freecam));
        if (o6 == null) goto L51;
        if (o6.isActive() == 0) goto L51;
        o6.turn(double, double2);
        callbackInfo.cancel();
        goto L89;
          L51:
        o7 = ((dev/sober/modules/Freelook) dusk/Cameras.lookup(dev/sober/SoberClient.MODULES, class dev/sober/modules/Freelook));
        if (o7 == null) goto L89;
        if (o7.isActive() == 0) goto L89;
        o7.turn(double, double2);
        callbackInfo.cancel();
          L89:
        return;
    }
}
