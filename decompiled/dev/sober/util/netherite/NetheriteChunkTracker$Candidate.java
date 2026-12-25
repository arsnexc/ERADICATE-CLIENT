// === dev/sober/util/netherite/NetheriteChunkTracker$Candidate   (dev/sober/util/netherite/NetheriteChunkTracker$Candidate.class)
final class NetheriteChunkTracker$Candidate extends java/lang/Record {
    private final int chunkX;
    private final int chunkZ;
    private final int sectionY;
    
     void <init>(int int, int int2, int int3) {
            // stack=2 locals=4 len=12
        super();
        this.chunkX = int;
        this.chunkZ = int2;
        this.sectionY = int3;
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
    
     int chunkX() {
            // stack=1 locals=1 len=3
        return this.chunkX;
    }
    
     int chunkZ() {
            // stack=1 locals=1 len=3
        return this.chunkZ;
    }
    
     int sectionY() {
            // stack=1 locals=1 len=3
        return this.sectionY;
    }
}
