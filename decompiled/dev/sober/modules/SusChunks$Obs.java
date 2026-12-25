// === dev/sober/modules/SusChunks$Obs   (dev/sober/modules/SusChunks$Obs.class)
final class SusChunks$Obs extends java/lang/Record {
    private final int cx;
    private final int cz;
    private final GeodeClock$Measure m;
    private final SusChunks$Read from;
    
     void <init>(int int, int int2, GeodeClock$Measure geodeClockMeasure, SusChunks$Read susChunksRead) {
            // stack=2 locals=5 len=15
        super();
        this.cx = int;
        this.cz = int2;
        this.m = geodeClockMeasure;
        this.from = susChunksRead;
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
    
     int cx() {
            // stack=1 locals=1 len=3
        return this.cx;
    }
    
     int cz() {
            // stack=1 locals=1 len=3
        return this.cz;
    }
    
     GeodeClock$Measure m() {
            // stack=1 locals=1 len=3
        return this.m;
    }
    
     SusChunks$Read from() {
            // stack=1 locals=1 len=3
        return this.from;
    }
}
