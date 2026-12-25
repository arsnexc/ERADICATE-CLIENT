// === dev/sober/util/TickWorkBudget   (dev/sober/util/TickWorkBudget.class)
final class TickWorkBudget extends java/lang/Object {
    private final LongSupplier clock;
    private long limit;
    private long used;
    
     void <init>(LongSupplier longSupplier) {
            // stack=2 locals=2 len=6
        super();
        this.clock = longSupplier;
        return;
    }
    
     void reset(long long) {
            // stack=5 locals=3 len=9
        this.limit = java/lang/Math.max(0L, long);
        this.used = 0L;
        return;
    }
    
     long acquire(long long) {
            // stack=8 locals=9 len=27
        l3 = this.clock.getAsLong();
        l5 = java/lang/Math.max(0L, this.limit - this.used);
        l7 = java/lang/Math.min(java/lang/Math.max(0L, long), java/lang/Math.min(l5, this.limit / 3));
        return l3 + l7;
    }
    
     void record(long long) {
            // stack=9 locals=3 len=13
        this.used = this.used + java/lang/Math.max(0L, this.clock.getAsLong() - long);
        return;
    }
    
     long usedNanos() {
            // stack=2 locals=1 len=3
        return this.used;
    }
}
