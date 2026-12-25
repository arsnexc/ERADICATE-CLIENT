// === dev/sober/util/SeedGeodes$Geode   (dev/sober/util/SeedGeodes$Geode.class)
final class SeedGeodes$Geode extends java/lang/Record {
    private final int x;
    private final int y;
    private final int z;
    private final int budding;
    private final int faces;
    private final int buds;
    private final int startClusters;
    private final long[] buddingBlocks;
    private final long[] faceBlocks;
    private final byte[] faceStart;
    private final byte[] faceSides;
    
     void <init>(int int, int int2, int int3, int int4, int int5, int int6, int int7, long[] longArr, long[] longArr2, byte[] byteArr, byte[] byteArr2) {
            // stack=2 locals=12 len=36
        super();
        this.x = int;
        this.y = int2;
        this.z = int3;
        this.budding = int4;
        this.faces = int5;
        this.buds = int6;
        this.startClusters = int7;
        this.buddingBlocks = longArr;
        this.faceBlocks = longArr2;
        this.faceStart = byteArr;
        this.faceSides = byteArr2;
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
    
     int budding() {
            // stack=1 locals=1 len=3
        return this.budding;
    }
    
     int faces() {
            // stack=1 locals=1 len=3
        return this.faces;
    }
    
     int buds() {
            // stack=1 locals=1 len=3
        return this.buds;
    }
    
     int startClusters() {
            // stack=1 locals=1 len=3
        return this.startClusters;
    }
    
     long[] buddingBlocks() {
            // stack=1 locals=1 len=3
        return this.buddingBlocks;
    }
    
     long[] faceBlocks() {
            // stack=1 locals=1 len=3
        return this.faceBlocks;
    }
    
     byte[] faceStart() {
            // stack=1 locals=1 len=3
        return this.faceStart;
    }
    
     byte[] faceSides() {
            // stack=1 locals=1 len=3
        return this.faceSides;
    }
}
