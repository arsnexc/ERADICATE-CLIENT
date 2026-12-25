// === dusk/cord/BoostPace   (dusk/cord/BoostPace.class)
final class BoostPace extends java/lang/Object {
    private long last;
    private boolean pending;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
     void cancel() {
            // stack=2 locals=1 len=4
        this.pending = 0;
        return;
    }
    
     boolean ready(long long, int int, boolean boolean, boolean boolean2, double double, double double2) {
            // stack=6 locals=10 len=46
        if (Double.compare(double2, 15.0) >= 0) goto L16;
        this.pending = 0;
        return 0;
          L16:
        if (boolean != 0) goto L44;
        if (Double.compare(double, 0.9) < 0) goto L44;
        if (boolean2 == 0) goto L49;
        if (Double.compare(double, 1.35) >= 0) goto L49;
          L44:
        this.pending = 1;
          L49:
        if (this.pending == 0) goto L85;
        // lcmp this.last <=> 0L
        if (cmp == 0) goto L81;
        // lcmp long - this.last <=> (long) int * 1000000000
        if (cmp < 0) goto L85;
          L81:
        goto L86;
          L85:
          L86:
        return 0;
    }
    
     void used(long long) {
            // stack=3 locals=3 len=7
        this.last = long;
        this.pending = 0;
        return;
    }
}
