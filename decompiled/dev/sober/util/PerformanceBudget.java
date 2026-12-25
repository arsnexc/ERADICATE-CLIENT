// === dev/sober/util/PerformanceBudget   (dev/sober/util/PerformanceBudget.class)
final class PerformanceBudget extends java/lang/Object {
    private static final TickWorkBudget WORK;
    private static long lastTick;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void beginTick() {
            // stack=3 locals=0 len=7
        dev/sober/util/PerformanceBudget.lastTick = dev/sober/util/PerformanceBudget.WORK.usedNanos();
        dev/sober/util/PerformanceBudget.WORK.reset(2000000);
        return;
    }
    
    static long acquire(long long) {
            // stack=6 locals=2 len=12
        if (0 == 0) goto L14;
        goto L23;
          L14:
          L23:
        return java/lang/System.nanoTime() + java/lang/Math.max(0L, long);
    }
    
    static void record(long long) {
            // stack=3 locals=2 len=4
        dev/sober/util/PerformanceBudget.WORK.record(long);
        return;
    }
    
    static long lastTickNanos() {
            // stack=2 locals=0 len=2
        return dev/sober/util/PerformanceBudget.lastTick;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=6
        new dev/sober/util/TickWorkBudget([lambda: getAsLong()]);
        dev/sober/util/PerformanceBudget.WORK = new dev/sober/util/TickWorkBudget([lambda: getAsLong()]);
        return;
    }
}
