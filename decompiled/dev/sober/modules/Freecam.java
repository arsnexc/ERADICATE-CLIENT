// === dev/sober/modules/Freecam   (dev/sober/modules/Freecam.class)
 class Freecam extends dev/sober/module/Module {
    private static final class_10185 SNEAKING;
    private final Setting speed;
    private final Setting scrollSpeed;
    private final Setting lookDirection;
    private final Setting smoothness;
    private final Setting showAll;
    private final Setting sneak;
    private final Setting hands;
    private class_243 pos;
    private class_243 velocity;
    private float yaw;
    private float pitch;
    private long lastFrame;
    private long enabledAt;
    private class_5498 previous;
    private boolean previousCulling;
    
     void <init>() {
            // stack=9 locals=1 len=89
        super('Freecam', 'Fly the camera freely while your player stays where it is.', dev/sober/module/Category.BASE_FINDING);
        new dev/sober/setting/IntSetting('Speed', 'Flying speed in blocks per second. Use the mouse wheel to change it while active.', 20, 1, 200);
        this.speed = this.add(new dev/sober/setting/IntSetting('Speed', 'Flying speed in blocks per second. Use the mouse wheel to change it while active.', 20, 1, 200));
        new dev/sober/setting/BoolSetting('Scroll Speed', 'Change the speed with the mouse wheel while flying.', 1);
        this.scrollSpeed = this.add(new dev/sober/setting/BoolSetting('Scroll Speed', 'Change the speed with the mouse wheel while flying.', 1));
        new dev/sober/setting/BoolSetting('Fly Where You Look', 'Moving forward also goes up or down with your view.', 0);
        this.lookDirection = this.add(new dev/sober/setting/BoolSetting('Fly Where You Look', 'Moving forward also goes up or down with your view.', 0));
        new dev/sober/setting/IntSetting('Smoothness', '0 stops instantly, higher values glide a little.', 0, 0, 10);
        this.smoothness = this.add(new dev/sober/setting/IntSetting('Smoothness', '0 stops instantly, higher values glide a little.', 0, 0, 10));
        new dev/sober/setting/BoolSetting('Show All Chunks', 'Renders every loaded chunk, also behind walls, so nothing pops in while flying.', 1);
        this.showAll = this.add(new dev/sober/setting/BoolSetting('Show All Chunks', 'Renders every loaded chunk, also behind walls, so nothing pops in while flying.', 1));
        new dev/sober/setting/BoolSetting('Sneak', 'Your player sneaks while the camera flies around.', 1);
        this.sneak = this.add(new dev/sober/setting/BoolSetting('Sneak', 'Your player sneaks while the camera flies around.', 1));
        new dev/sober/setting/BoolSetting('Show Hands', 'Keeps your hands and what you hold, like totems, on screen while the camera flies.', 1);
        this.hands = this.add(new dev/sober/setting/BoolSetting('Show Hands', 'Keeps your hands and what you hold, like totems, on screen while the camera flies.', 1));
        this.pos = net/minecraft/class_243.field_1353;
        this.velocity = net/minecraft/class_243.field_1353;
        this.previousCulling = 1;
        return;
    }
    
     void onEnable() {
            // stack=3 locals=1 len=62
        dusk/Cameras.exclusive(this);
        if (dev/sober/modules/Freecam.mc.field_1724 != null) goto L21;
        this.setEnabledSilently(0);
        goto L155;
          L21:
        this.pos = dev/sober/modules/Freecam.mc.field_1724.method_33571();
        this.velocity = net/minecraft/class_243.field_1353;
        this.lastFrame = 0L;
        this.enabledAt = java/lang/System.nanoTime();
        this.yaw = dev/sober/modules/Freecam.mc.field_1724.method_36454();
        this.pitch = dev/sober/modules/Freecam.mc.field_1724.method_36455();
        this.previous = dev/sober/modules/Freecam.mc.field_1690.method_31044();
        dev/sober/modules/Freecam.mc.field_1690.method_31043(net/minecraft/class_5498.field_26665);
        if (((java/lang/Boolean) this.showAll.get()).booleanValue() == 0) goto L137;
        this.previousCulling = dev/sober/modules/Freecam.mc.field_1730;
        dev/sober/modules/Freecam.mc.field_1730 = 0;
          L137:
        if (dev/sober/modules/Freecam.mc.field_1769 == null) goto L155;
        dev/sober/modules/Freecam.mc.field_1769.method_3292();
          L155:
        return;
    }
    
     void onDisable() {
            // stack=2 locals=1 len=28
        if (this.previous == null) goto L20;
        dev/sober/modules/Freecam.mc.field_1690.method_31043(this.previous);
          L20:
        this.previous = null;
        if (((java/lang/Boolean) this.showAll.get()).booleanValue() == 0) goto L51;
        dev/sober/modules/Freecam.mc.field_1730 = this.previousCulling;
          L51:
        if (dev/sober/modules/Freecam.mc.field_1769 == null) goto L69;
        dev/sober/modules/Freecam.mc.field_1769.method_3292();
          L69:
        return;
    }
    
     void onGameLeft() {
            // stack=2 locals=1 len=4
        this.setEnabled(0);
        return;
    }
    
     class_243 update() {
            // stack=12 locals=23 len=223
        l1 = java/lang/System.nanoTime();
        // lcmp this.lastFrame <=> 0L
        if (cmp != 0) goto L17;
        goto L34;
          L17:
          L34:
        d3 = java/lang/Math.min(0.1, (double) l1 - this.lastFrame / 1000000000.0);
        this.lastFrame = l1;
        o5 = net/minecraft/class_243.field_1353;
        if (dev/sober/modules/Freecam.mc.field_1755 != null) goto L350;
        d6 = dev/sober/modules/Freecam.axis(dev/sober/modules/Freecam.mc.field_1690.field_1894.method_1434(), dev/sober/modules/Freecam.mc.field_1690.field_1881.method_1434());
        d8 = dev/sober/modules/Freecam.axis(dev/sober/modules/Freecam.mc.field_1690.field_1913.method_1434(), dev/sober/modules/Freecam.mc.field_1690.field_1849.method_1434());
        d10 = dev/sober/modules/Freecam.axis(dev/sober/modules/Freecam.mc.field_1690.field_1903.method_1434(), dev/sober/modules/Freecam.mc.field_1690.field_1832.method_1434());
        d12 = java/lang/Math.toRadians((double) this.yaw);
        d14 = java/lang/Math.sin(d12);
        d16 = java/lang/Math.cos(d12);
        if (((java/lang/Boolean) this.lookDirection.get()).booleanValue() == 0) goto L251;
        d19 = java/lang/Math.toRadians((double) this.pitch);
        d21 = java/lang/Math.cos(d19);
        new net/minecraft/class_243((-d14) * d21 * d6 + d16 * d8, (-java/lang/Math.sin(d19)) * d6 + d10, d16 * d21 * d6 + d14 * d8);
        o18 = new net/minecraft/class_243((-d14) * d21 * d6 + d16 * d8, (-java/lang/Math.sin(d19)) * d6 + d10, d16 * d21 * d6 + d14 * d8);
        goto L285;
          L251:
        new net/minecraft/class_243((-d14) * d6 + d16 * d8, d10, d16 * d6 + d14 * d8);
        o18 = new net/minecraft/class_243((-d14) * d6 + d16 * d8, d10, d16 * d6 + d14 * d8);
          L285:
        if (Double.compare(o18.method_1027(), 1.0) <= 0) goto L302;
        o18 = o18.method_1029();
          L302:
        d19 = (double) ((java/lang/Integer) this.speed.get()).intValue();
        if (dev/sober/modules/Freecam.mc.field_1690.field_1867.method_1434() == 0) goto L341;
        d19 = d19 * 2.0;
          L341:
        o5 = o18.method_1021(d19);
          L350:
        if (((java/lang/Integer) this.smoothness.get()).intValue() != 0) goto L375;
        this.velocity = o5;
        goto L459;
          L375:
        d6 = 30.0 / (double) ((java/lang/Integer) this.smoothness.get()).intValue();
        this.velocity = this.velocity.method_1019(o5.method_1020(this.velocity).method_1021(1.0 - java/lang/Math.exp((-d6) * d3)));
        if (Double.compare(o5.method_1027(), 0.0) != 0) goto L459;
        if (Double.compare(this.velocity.method_1027(), 0.0001) >= 0) goto L459;
        this.velocity = net/minecraft/class_243.field_1353;
          L459:
        this.pos = this.pos.method_1019(this.velocity.method_1021(d3));
        return this.pos;
    }
    
    private static double axis(boolean boolean, boolean boolean2) {
            // stack=2 locals=2 len=11
        if (boolean != boolean2) goto L9;
        goto L20;
          L9:
        if (boolean == 0) goto L17;
        goto L20;
          L17:
          L20:
        return -1.0;
    }
    
     void turn(double double, double double2) {
            // stack=4 locals=5 len=22
        this.yaw = this.yaw + (float) double * 0.15000000596046448;
        this.pitch = net/minecraft/class_3532.method_15363(this.pitch + (float) double2 * 0.15000000596046448, -90.0, 90.0);
        return;
    }
    
     boolean scroll(double double) {
            // stack=4 locals=4 len=45
        if (((java/lang/Boolean) this.scrollSpeed.get()).booleanValue() != 0) goto L18;
        return 0;
          L18:
        if (((java/lang/Integer) this.speed.get()).intValue() < 40) goto L40;
        goto L63;
          L40:
        if (((java/lang/Integer) this.speed.get()).intValue() < 10) goto L62;
        goto L63;
          L62:
          L63:
        i3 = 1;
        this.speed.set(java/lang/Integer.valueOf(((java/lang/Integer) this.speed.get()).intValue() + (int) java/lang/Math.signum(double) * i3));
        return 1;
    }
    
     float hint() {
            // stack=5 locals=3 len=29
        if (this.isActive() != 0) goto L9;
        return 0.0f;
          L9:
        f1 = java/lang/Math.min(1.0f, (float) java/lang/System.nanoTime() - this.enabledAt / 1000000000.0 / 0.20000000298023224);
        f2 = 1.0f - f1;
        return 1.0f - f2 * f2 * f2;
    }
    
     class_10185 frozenInput() {
            // stack=1 locals=1 len=10
        if (((java/lang/Boolean) this.sneak.get()).booleanValue() == 0) goto L22;
        goto L25;
          L22:
          L25:
        return net/minecraft/class_10185.field_54098;
    }
    
     boolean showsHands() {
            // stack=1 locals=1 len=13
        if (this.isActive() == 0) goto L27;
        if (((java/lang/Boolean) this.hands.get()).booleanValue() == 0) goto L27;
        goto L28;
          L27:
          L28:
        return 0;
    }
    
     float yaw() {
            // stack=1 locals=1 len=3
        return this.yaw;
    }
    
     float pitch() {
            // stack=1 locals=1 len=3
        return this.pitch;
    }
    
     String getInfoString() {
            // stack=1 locals=1 len=6
        return [lambda: makeConcatWithConstants(java/lang/String.valueOf(this.speed.get()))];
    }
    
    static void <clinit>() {
            // stack=9 locals=0 len=12
        new net/minecraft/class_10185(0, 0, 0, 0, 0, 1, 0);
        dev/sober/modules/Freecam.SNEAKING = new net/minecraft/class_10185(0, 0, 0, 0, 0, 1, 0);
        return;
    }
}
