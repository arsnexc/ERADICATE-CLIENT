// === dusk/camhooks/MouseMixin   (dusk/camhooks/MouseMixin.class)
abstract class MouseMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$look(class_746 class_746, double double, double double2, Operation operation) {
            // stack=6 locals=10 len=50
        o8 = ((dev/sober/modules/Freecam) dusk/Cameras.lookup(dev/sober/SoberClient.MODULES, class dev/sober/modules/Freecam));
        if (o8 == null) goto L37;
        if (o8.isActive() == 0) goto L37;
        o8.turn(double, double2);
        goto L105;
          L37:
        o9 = ((dev/sober/modules/Freelook) dusk/Cameras.lookup(dev/sober/SoberClient.MODULES, class dev/sober/modules/Freelook));
        if (o9 == null) goto L74;
        if (o9.isActive() == 0) goto L74;
        o9.turn(double, double2);
        goto L105;
          L74:
        /* new java/lang/Object[] */
        new array[0] = class_746;
        new array[1] = java/lang/Double.valueOf(double);
        new array[2] = java/lang/Double.valueOf(double2);
        3.call(new array);
          L105:
        return;
    }
    
    private void sober$scroll(long long, double double, double double2, CallbackInfo callbackInfo) {
            // stack=4 locals=12 len=45
        o8 = net/minecraft/class_310.method_1551();
        if (o8.field_1755 != null) goto L110;
        if (o8.field_1724 == null) goto L110;
        if (Double.compare(double2, 0.0) == 0) goto L110;
        o10 = ((dev/sober/modules/Freecam) dusk/Cameras.lookup(dev/sober/SoberClient.MODULES, class dev/sober/modules/Freecam));
        if (o10 == null) goto L72;
        if (o10.isActive() == 0) goto L72;
        if (o10.scroll(double2) == 0) goto L110;
        callbackInfo.cancel();
        goto L110;
          L72:
        o11 = ((dev/sober/modules/Freelook) dusk/Cameras.lookup(dev/sober/SoberClient.MODULES, class dev/sober/modules/Freelook));
        if (o11 == null) goto L110;
        if (o11.isActive() == 0) goto L110;
        o11.scroll(double2);
        callbackInfo.cancel();
          L110:
        return;
    }
}
