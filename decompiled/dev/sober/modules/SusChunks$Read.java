// === dev/sober/modules/SusChunks$Read   (dev/sober/modules/SusChunks$Read.class)
final class SusChunks$Read extends java/lang/Record {
    private final SeedGeodes$Geode geode;
    private final GeodeClock$Measure m;
    private final long time;
    private final Long2ObjectOpenHashMap chunks;
    
     void <init>(SeedGeodes$Geode seedGeodesGeode, GeodeClock$Measure geodeClockMeasure, long long, Long2ObjectOpenHashMap long2ObjectOpenHashMap) {
            // stack=3 locals=6 len=15
        super();
        this.geode = seedGeodesGeode;
        this.m = geodeClockMeasure;
        this.time = long;
        this.chunks = long2ObjectOpenHashMap;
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
    
     SeedGeodes$Geode geode() {
            // stack=1 locals=1 len=3
        return this.geode;
    }
    
     GeodeClock$Measure m() {
            // stack=1 locals=1 len=3
        return this.m;
    }
    
     long time() {
            // stack=2 locals=1 len=3
        return this.time;
    }
    
     Long2ObjectOpenHashMap chunks() {
            // stack=1 locals=1 len=3
        return this.chunks;
    }
}
