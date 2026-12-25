// === dusk/air/Settling$Spot   (dusk/air/Settling$Spot.class)
final class Settling$Spot extends java/lang/Record {
    private final int x;
    private final int y;
    private final int z;
    private final long start;
    
     void <init>(int int, int int2, int int3, long long) {
            // stack=3 locals=6 len=15
        super();
        this.x = int;
        this.y = int2;
        this.z = int3;
        this.start = long;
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
    
     int x() {
            // stack=1 locals=1 len=3
        return this.x;
    }
    
     int y() {
            // stack=1 locals=1 len=3
        return this.y;
    }
    
     int z() {
            // stack=1 locals=1 len=3
        return this.z;
    }
    
     long start() {
            // stack=2 locals=1 len=3
        return this.start;
    }
}
