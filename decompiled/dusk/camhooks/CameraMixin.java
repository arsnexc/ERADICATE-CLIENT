// === dusk/camhooks/CameraMixin   (dusk/camhooks/CameraMixin.class)
abstract class CameraMixin extends java/lang/Object {
    private float field_18722;
    private float field_18721;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    protected abstract void method_19325(float float, float float2);
    
    protected abstract void method_19322(class_243 class_243);
    
    protected abstract void method_19324(float float, float float2, float float3);
    
    private float method_19318(float float) {
            // stack=2 locals=2 len=4
        new java/lang/AssertionError();
        throw new java/lang/AssertionError();
    }
    
    private void sober$moveCamera(class_1937 class_1937, class_1297 class_1297, boolean boolean, boolean boolean2, float float, CallbackInfo callbackInfo) {
            // stack=13 locals=10 len=92
        if (class_1297 != net/minecraft/class_310.method_1551().field_1724) goto L202;
        o7 = ((dev/sober/modules/Freecam) dusk/Cameras.lookup(dev/sober/SoberClient.MODULES, class dev/sober/modules/Freecam));
        if (o7.isActive() == 0) goto L57;
        this.method_19325(o7.yaw(), o7.pitch());
        this.method_19322(o7.update());
        goto L202;
          L57:
        o8 = ((dev/sober/modules/Freelook) dusk/Cameras.lookup(dev/sober/SoberClient.MODULES, class dev/sober/modules/Freelook));
        if (o8.isActive() != 0) goto L86;
        if (o8.exiting() == 0) goto L202;
          L86:
        this.method_19325(o8.yaw(), o8.pitch());
        new net/minecraft/class_243(net/minecraft/class_3532.method_16436((double) float, class_1297.field_6014, class_1297.method_23317()), net/minecraft/class_3532.method_16436((double) float, class_1297.field_6036, class_1297.method_23318()) + (double) net/minecraft/class_3532.method_16439(float, this.field_18722, this.field_18721), net/minecraft/class_3532.method_16436((double) float, class_1297.field_5969, class_1297.method_23321()));
        this.method_19322(new net/minecraft/class_243(net/minecraft/class_3532.method_16436((double) float, class_1297.field_6014, class_1297.method_23317()), net/minecraft/class_3532.method_16436((double) float, class_1297.field_6036, class_1297.method_23318()) + (double) net/minecraft/class_3532.method_16439(float, this.field_18722, this.field_18721), net/minecraft/class_3532.method_16436((double) float, class_1297.field_5969, class_1297.method_23321())));
        f9 = (float) o8.distance();
        if (o8.throughWalls() == 0) goto L190;
        goto L196;
          L190:
          L196:
        f9.method_19324((-this.method_19318(f9)), 0.0f, 0.0f);
          L202:
        return;
    }
}
