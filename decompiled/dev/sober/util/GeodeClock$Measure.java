// === dev/sober/util/GeodeClock$Measure   (dev/sober/util/GeodeClock$Measure.class)
final class GeodeClock$Measure extends java/lang/Record {
    private final int seen;
    private final int useful;
    private final int grownSpots;
    private final int mined;
    private final int confirmed;
    private final int wrong;
    private final double hours;
    private final double low;
    private final double high;
    private final int grew;
    private final int empty;
    
     void <init>(int int, int int2, int int3, int int4, int int5, int int6, double double, double double2, double double3, int int7, int int8) {
            // stack=3 locals=15 len=36
        super();
        this.seen = int;
        this.useful = int2;
        this.grownSpots = int3;
        this.mined = int4;
        this.confirmed = int5;
        this.wrong = int6;
        this.hours = double;
        this.low = double2;
        this.high = double3;
        this.grew = int7;
        this.empty = int8;
        return;
    }
    
     double grownShare() {
            // stack=4 locals=1 len=13
        if (this.seen != 0) goto L11;
        goto L22;
          L11:
          L22:
        return (double) this.grownSpots / (double) this.seen;
    }
    
     boolean known() {
            // stack=2 locals=1 len=19
        if (this.useful < 3) goto L33;
        if (this.confirmed < 1) goto L33;
        if (this.wrong * 4 > this.seen) goto L33;
        goto L34;
          L33:
          L34:
        return 0;
    }
    
     boolean full() {
            // stack=2 locals=1 len=4
        return java/lang/Double.isInfinite(this.high);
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
    
     int seen() {
            // stack=1 locals=1 len=3
        return this.seen;
    }
    
     int useful() {
            // stack=1 locals=1 len=3
        return this.useful;
    }
    
     int grownSpots() {
            // stack=1 locals=1 len=3
        return this.grownSpots;
    }
    
     int mined() {
            // stack=1 locals=1 len=3
        return this.mined;
    }
    
     int confirmed() {
            // stack=1 locals=1 len=3
        return this.confirmed;
    }
    
     int wrong() {
            // stack=1 locals=1 len=3
        return this.wrong;
    }
    
     double hours() {
            // stack=2 locals=1 len=3
        return this.hours;
    }
    
     double low() {
            // stack=2 locals=1 len=3
        return this.low;
    }
    
     double high() {
            // stack=2 locals=1 len=3
        return this.high;
    }
    
     int grew() {
            // stack=1 locals=1 len=3
        return this.grew;
    }
    
     int empty() {
            // stack=1 locals=1 len=3
        return this.empty;
    }
}
