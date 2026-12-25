// === dev/sober/modules/NetheriteVisuals$Wave   (dev/sober/modules/NetheriteVisuals$Wave.class)
final class NetheriteVisuals$Wave extends java/lang/Record {
    private final double x;
    private final double y;
    private final double z;
    private final long born;
    
    private void <init>(double double, double double2, double double3, long long) {
            // stack=3 locals=9 len=15
        super();
        this.x = double;
        this.y = double2;
        this.z = double3;
        this.born = long;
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
    
     double x() {
            // stack=2 locals=1 len=3
        return this.x;
    }
    
     double y() {
            // stack=2 locals=1 len=3
        return this.y;
    }
    
     double z() {
            // stack=2 locals=1 len=3
        return this.z;
    }
    
     long born() {
            // stack=2 locals=1 len=3
        return this.born;
    }
}
