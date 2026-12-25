// === dev/sober/modules/LightFinder$LitBlock   (dev/sober/modules/LightFinder$LitBlock.class)
final class LightFinder$LitBlock extends java/lang/Record {
    private final int x;
    private final int y;
    private final int z;
    private final int level;
    
    private void <init>(int int, int int2, int int3, int int4) {
            // stack=2 locals=5 len=15
        super();
        this.x = int;
        this.y = int2;
        this.z = int3;
        this.level = int4;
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
    
     int level() {
            // stack=1 locals=1 len=3
        return this.level;
    }
}
