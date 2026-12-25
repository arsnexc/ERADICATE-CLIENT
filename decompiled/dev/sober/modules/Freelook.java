// === dev/sober/modules/Freelook   (dev/sober/modules/Freelook.class)
 class Freelook extends dev/sober/module/Module {
    private static final double ENTER;
    private static final double EXIT;
    private static final double HEAD;
    private static final double VANILLA_DISTANCE;
    private final Setting distance;
    private final Setting throughWalls;
    private final Setting smoothness;
    private final Setting animation;
    private float yaw;
    private float pitch;
    private double shownDistance;
    private long lastFrame;
    private class_5498 previous;
    private long enterAt;
    private double enterFrom;
    private boolean exiting;
    private long exitAt;
    private float exitYaw;
    private float exitPitch;
    private double exitFrom;
    
     void <init>() {
            // stack=9 locals=1 len=50
        super('Freelook', 'Look around your player without turning. The camera goes through walls and zooms with the mouse wheel.', dev/sober/module/Category.BASE_FINDING);
        new dev/sober/setting/IntSetting('Distance', 'Camera distance in blocks. Use the mouse wheel to change it while active.', 4, 1, 50);
        this.distance = this.add(new dev/sober/setting/IntSetting('Distance', 'Camera distance in blocks. Use the mouse wheel to change it while active.', 4, 1, 50));
        new dev/sober/setting/BoolSetting('Through Walls', 'The camera goes through blocks instead of getting pushed in front of them.', 1);
        this.throughWalls = this.add(new dev/sober/setting/BoolSetting('Through Walls', 'The camera goes through blocks instead of getting pushed in front of them.', 1));
        new dev/sober/setting/IntSetting('Smoothness', 'How smooth the zoom with the mouse wheel feels.', 6, 0, 10);
        this.smoothness = this.add(new dev/sober/setting/IntSetting('Smoothness', 'How smooth the zoom with the mouse wheel feels.', 6, 0, 10));
        new dev/sober/setting/BoolSetting('Animation', 'The camera glides smoothly out of your head when Freelook turns on, and back when it turns off.', 1);
        this.animation = this.add(new dev/sober/setting/BoolSetting('Animation', 'The camera glides smoothly out of your head when Freelook turns on, and back when it turns off.', 1));
        return;
    }
    
     void onEnable() {
            // stack=4 locals=1 len=83
        dusk/Cameras.exclusive(this);
        if (dev/sober/modules/Freelook.mc.field_1724 != null) goto L21;
        this.setEnabledSilently(0);
        goto L196;
          L21:
        if (this.exiting == 0) goto L44;
        this.exiting = 0;
        this.enterFrom = this.shownDistance;
        goto L104;
          L44:
        this.yaw = dev/sober/modules/Freelook.mc.field_1724.method_36454();
        this.pitch = dev/sober/modules/Freelook.mc.field_1724.method_36455();
        this.previous = dev/sober/modules/Freelook.mc.field_1690.method_31044();
        if (this.previous != net/minecraft/class_5498.field_26664) goto L98;
        goto L101;
          L98:
          L101:
        0.0.enterFrom = 4.0;
          L104:
        this.enterAt = java/lang/System.nanoTime();
        this.lastFrame = 0L;
        if (((java/lang/Boolean) this.animation.get()).booleanValue() != 0) goto L165;
        this.shownDistance = (double) ((java/lang/Integer) this.distance.get()).intValue();
        dev/sober/modules/Freelook.mc.field_1690.method_31043(net/minecraft/class_5498.field_26665);
        goto L196;
          L165:
        this.shownDistance = this.enterFrom;
        if (Double.compare(this.enterFrom, 0.7) < 0) goto L196;
        dev/sober/modules/Freelook.mc.field_1690.method_31043(net/minecraft/class_5498.field_26665);
          L196:
        return;
    }
    
     void onDisable() {
            // stack=3 locals=1 len=37
        if (((java/lang/Boolean) this.animation.get()).booleanValue() == 0) goto L80;
        if (dev/sober/modules/Freelook.mc.field_1724 == null) goto L80;
        if (dev/sober/modules/Freelook.mc.field_1687 == null) goto L80;
        if (this.previous == null) goto L80;
        this.exiting = 1;
        this.exitAt = java/lang/System.nanoTime();
        this.exitYaw = this.yaw;
        this.exitPitch = this.pitch;
        this.exitFrom = this.shownDistance;
        goto L84;
          L80:
        this.finishExit();
          L84:
        return;
    }
    
    private void finishExit() {
            // stack=2 locals=1 len=15
        this.exiting = 0;
        if (this.previous == null) goto L25;
        dev/sober/modules/Freelook.mc.field_1690.method_31043(this.previous);
          L25:
        this.previous = null;
        return;
    }
    
     void onGameLeft() {
            // stack=2 locals=1 len=9
        this.setEnabled(0);
        if (this.exiting == 0) goto L16;
        this.finishExit();
          L16:
        return;
    }
    
     boolean exiting() {
            // stack=1 locals=1 len=14
        if (this.exiting == 0) goto L29;
        if (dev/sober/modules/Freelook.mc.field_1724 == null) goto L25;
        if (dev/sober/modules/Freelook.mc.field_1687 != null) goto L29;
          L25:
        this.finishExit();
          L29:
        return this.exiting;
    }
    
     void turn(double double, double double2) {
            // stack=4 locals=5 len=22
        this.yaw = this.yaw + (float) double * 0.15000000596046448;
        this.pitch = net/minecraft/class_3532.method_15363(this.pitch + (float) double2 * 0.15000000596046448, -90.0, 90.0);
        return;
    }
    
     void scroll(double double) {
            // stack=4 locals=3 len=14
        this.distance.set(java/lang/Integer.valueOf(((java/lang/Integer) this.distance.get()).intValue() - (int) java/lang/Math.signum(double)));
        return;
    }
    
    private static double easeOut(double double) {
            // stack=8 locals=4 len=16
        d2 = 1.0 - java/lang/Math.max(0.0, java/lang/Math.min(1.0, double));
        return 1.0 - d2 * d2 * d2;
    }
    
    private static double easeInOut(double double) {
            // stack=6 locals=2 len=30
        double = java/lang/Math.max(0.0, java/lang/Math.min(1.0, double));
        if (Double.compare(double, 0.5) >= 0) goto L30;
        goto L51;
          L30:
          L51:
        return 1.0 - java/lang/Math.pow(-2.0 * double + 2.0, 3.0) / 2.0;
    }
    
    private double exitProgress() {
            // stack=4 locals=1 len=11
        return dev/sober/modules/Freelook.easeInOut((double) java/lang/System.nanoTime() - this.exitAt / 1000000000.0 / 0.22);
    }
    
     double distance() {
            // stack=15 locals=9 len=154
        l1 = java/lang/System.nanoTime();
        // lcmp this.lastFrame <=> 0L
        if (cmp != 0) goto L17;
        goto L34;
          L17:
          L34:
        d3 = java/lang/Math.min(0.1, (double) l1 - this.lastFrame / 1000000000.0);
        this.lastFrame = l1;
        if (this.exiting == 0) goto L136;
        d5 = this.exitProgress();
        if (this.previous != net/minecraft/class_5498.field_26664) goto L67;
        goto L70;
          L67:
          L70:
        d7 = 4.0;
        this.shownDistance = net/minecraft/class_3532.method_16436(d5, this.exitFrom, d7);
        if (this.previous != net/minecraft/class_5498.field_26664) goto L120;
        if (Double.compare(this.shownDistance, 0.7) >= 0) goto L120;
        dev/sober/modules/Freelook.mc.field_1690.method_31043(net/minecraft/class_5498.field_26664);
          L120:
        if (Double.compare(d5, 1.0) < 0) goto L131;
        this.finishExit();
          L131:
        return this.shownDistance;
          L136:
        d5 = (double) ((java/lang/Integer) this.distance.get()).intValue();
        d7 = (double) l1 - this.enterAt / 1000000000.0;
        if (((java/lang/Boolean) this.animation.get()).booleanValue() == 0) goto L215;
        if (Double.compare(d7, 0.28) >= 0) goto L215;
        this.shownDistance = net/minecraft/class_3532.method_16436(dev/sober/modules/Freelook.easeOut(d7 / 0.28), this.enterFrom, d5);
        goto L287;
          L215:
        if (((java/lang/Integer) this.smoothness.get()).intValue() != 0) goto L240;
        this.shownDistance = d5;
        goto L287;
          L240:
        this.shownDistance = this.shownDistance + d5 - this.shownDistance * 1.0 - java/lang/Math.exp((-d3) * 22.0 - (double) ((java/lang/Integer) this.smoothness.get()).intValue() * 2.0);
          L287:
        if (Double.compare(this.shownDistance, 0.7) < 0) goto L325;
        if (dev/sober/modules/Freelook.mc.field_1690.method_31044() != net/minecraft/class_5498.field_26664) goto L325;
        dev/sober/modules/Freelook.mc.field_1690.method_31043(net/minecraft/class_5498.field_26665);
          L325:
        return this.shownDistance;
    }
    
     boolean throughWalls() {
            // stack=1 locals=1 len=6
        return ((java/lang/Boolean) this.throughWalls.get()).booleanValue();
    }
    
     float yaw() {
            // stack=3 locals=1 len=19
        if (this.exiting == 0) goto L40;
        if (dev/sober/modules/Freelook.mc.field_1724 == null) goto L40;
        goto L44;
          L40:
          L44:
        return this.yaw;
    }
    
     float pitch() {
            // stack=3 locals=1 len=19
        if (this.exiting == 0) goto L40;
        if (dev/sober/modules/Freelook.mc.field_1724 == null) goto L40;
        goto L44;
          L40:
          L44:
        return this.pitch;
    }
    
     float hint() {
            // stack=4 locals=3 len=28
        if (this.exiting != 0) goto L50;
        if (this.isActive() == 0) goto L50;
        d1 = (double) java/lang/System.nanoTime() - this.enterAt / 1000000000.0;
        if (Double.compare(d1, 0.2) >= 0) goto L48;
        goto L49;
          L48:
          L49:
        return 1.0f;
          L50:
        return 0.0f;
    }
    
     String getInfoString() {
            // stack=1 locals=1 len=6
        return [lambda: makeConcatWithConstants(java/lang/String.valueOf(this.distance.get()))];
    }
}
