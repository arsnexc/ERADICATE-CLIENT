// === dev/sober/modules/speed/StrafeSpeedMode   (dev/sober/modules/speed/StrafeSpeedMode.class)
final class StrafeSpeedMode extends dev/sober/modules/speed/SpeedMode {
    private long timer;
    
     void <init>(Speed speed) {
            // stack=3 locals=2 len=7
        super(speed);
        this.timer = 0L;
        return;
    }
    
     class_243 onMove(class_746 class_746, class_243 class_243) {
            // stack=9 locals=7 len=154
        i3 = dev/sober/modules/Speed.isMoving(class_746);
        d4 = class_243.field_1351;
        switch (this.stage) {
          // (switch bodies unparsed)
        }
          L44:
        if (i3 == 0) goto L75;
        this.stage = this.stage + 1;
        this.speed = 1.1799999475479126 * this.getDefaultSpeed(class_746) - 0.01;
          L75:
        if (i3 == 0) goto L223;
        if (class_746.method_24828() == 0) goto L223;
        d4 = this.getHop(class_746, 0.40123128);
        this.speed = this.speed * this.settings.strafeSpeed();
        this.stage = this.stage + 1;
        goto L223;
          L125:
        this.speed = this.distance - 0.76 * this.distance - this.getDefaultSpeed(class_746);
        this.stage = this.stage + 1;
        goto L223;
          L161:
        if (class_746.method_73183().method_18026(class_746.method_5829().method_989(0.0, class_746.method_18798().field_1351, 0.0)) == 0) goto L201;
        if (class_746.field_5992 == 0) goto L206;
        if (this.stage <= 0) goto L206;
          L201:
        this.stage = 0;
          L206:
        this.speed = this.distance - this.distance / 159.0;
          L223:
        this.speed = java/lang/Math.max(this.speed, this.getDefaultSpeed(class_746));
        if (this.settings.speedLimit() == 0) goto L306;
        // lcmp java/lang/System.currentTimeMillis() - this.timer <=> 2500
        if (cmp <= 0) goto L271;
        this.timer = java/lang/System.currentTimeMillis();
          L271:
        // lcmp java/lang/System.currentTimeMillis() - this.timer <=> 1250
        if (cmp <= 0) goto L297;
        goto L300;
          L297:
          L300:
        this.speed.speed = java/lang/Math.min(0.44, 0.43);
          L306:
        o6 = dev/sober/modules/speed/StrafeSpeedMode.transformStrafe(class_746, this.speed);
        new net/minecraft/class_243(o6[0], d4, o6[1]);
        return new net/minecraft/class_243(o6[0], d4, o6[1]);
    }
    
    private static double[] transformStrafe(class_746 class_746, double double) {
            // stack=7 locals=10 len=78
        o3 = class_746.field_3913.method_3128();
        f4 = java/lang/Math.signum(o3.field_1342);
        f5 = java/lang/Math.signum(o3.field_1343);
        f6 = class_746.method_61415(net/minecraft/class_310.method_1551().method_61966().method_60637(1));
        if (Float.compare(f4, 0.0f) != 0) goto L62;
        if (Float.compare(f5, 0.0f) != 0) goto L62;
        return new prim array;
          L62:
        f7 = 90.0 * f5;
        if (Float.compare(f4, 0.0f) == 0) goto L86;
        f7 = f7 * f4 * 0.5;
          L86:
        f6 = f6 - f7;
        if (Float.compare(f4, 0.0f) >= 0) goto L107;
        f6 = f6 - 180.0;
          L107:
        d8 = java/lang/Math.toRadians((double) f6);
        new prim array[0] = (-java/lang/Math.sin(d8)) * double;
        new prim array[1] = java/lang/Math.cos(d8) * double;
        return new prim array;
    }
    
     void onTick(class_746 class_746) {
            // stack=7 locals=6 len=23
        d2 = class_746.method_23317() - class_746.field_6014;
        d4 = class_746.method_23321() - class_746.field_5969;
        this.distance = java/lang/Math.sqrt(d2 * d2 + d4 * d4);
        return;
    }
}
