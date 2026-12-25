// === dev/sober/modules/NetheriteVisuals$Section   (dev/sober/modules/NetheriteVisuals$Section.class)
final class NetheriteVisuals$Section extends java/lang/Record {
    private final class_238 box;
    private final double distance;
    private final float progress;
    
     void <init>(class_238 class_238, double double, float float) {
            // stack=3 locals=5 len=12
        super();
        this.box = class_238;
        this.distance = double;
        this.progress = float;
        return;
    }
    
    final String toString() {
            // stack=1 locals=1 len=3
        return [lambda: toString(this)];
    }
    
    final int hashCode() {
            // stack=1 locals=1 len=3
        return [lambda: hashCode(this)];
    }
    
    final boolean equals(Object object) {
            // stack=2 locals=2 len=4
        return [lambda: equals(this, object)];
    }
    
     class_238 box() {
            // stack=1 locals=1 len=3
        return this.box;
    }
    
     double distance() {
            // stack=2 locals=1 len=3
        return this.distance;
    }
    
     float progress() {
            // stack=1 locals=1 len=3
        return this.progress;
    }
}
