// === dev/sober/modules/speed/SpeedMode   (dev/sober/modules/speed/SpeedMode.class)
abstract class SpeedMode extends java/lang/Object {
    private static final double BASE_SPEED;
    protected final Speed settings;
    protected int stage;
    protected double distance;
    protected double speed;
    
    protected void <init>(Speed speed) {
            // stack=2 locals=2 len=8
        super();
        this.settings = speed;
        this.reset();
        return;
    }
    
     void onTick(class_746 class_746) {
            // stack=0 locals=2 len=1
        return;
    }
    
     class_243 onMove(class_746 class_746, class_243 class_243) {
            // stack=1 locals=3 len=2
        return class_243;
    }
    
     void onRubberband() {
            // stack=1 locals=1 len=3
        this.reset();
        return;
    }
    
     void onActivate() {
            // stack=0 locals=1 len=1
        return;
    }
    
     void onDeactivate() {
            // stack=0 locals=1 len=1
        return;
    }
    
    protected double getDefaultSpeed(class_746 class_746) {
            // stack=8 locals=6 len=40
        d2 = 0.2873;
        o4 = class_746.method_6112(net/minecraft/class_1294.field_5904);
        if (o4 == null) goto L35;
        d2 = d2 * 1.0 + 0.2 * (double) o4.method_5578() + 1;
          L35:
        o5 = class_746.method_6112(net/minecraft/class_1294.field_5909);
        if (o5 == null) goto L66;
        d2 = d2 / 1.0 + 0.2 * (double) o5.method_5578() + 1;
          L66:
        return d2;
    }
    
    protected void reset() {
            // stack=3 locals=1 len=10
        this.stage = 0;
        this.distance = 0.0;
        this.speed = 0.2873;
        return;
    }
    
    protected double getHop(class_746 class_746, double double) {
            // stack=4 locals=5 len=19
        o4 = class_746.method_6112(net/minecraft/class_1294.field_5913);
        if (o4 == null) goto L29;
        double = double + (double) (float) o4.method_5578() + 1 * 0.10000000149011612;
          L29:
        return double;
    }
}
