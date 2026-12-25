// === dev/sober/modules/MacroWorker   (dev/sober/modules/MacroWorker.class)
final class MacroWorker extends java/lang/Object {
    private static final long POLL_MS;
    private static final long CALL_TIMEOUT_SECONDS;
    private final String name;
    private Thread thread;
    
     void <init>(String s) {
            // stack=2 locals=2 len=6
        super();
        this.name = s;
        return;
    }
    
    synchronized void start(Runnable runnable, Consumer consumer) {
            // stack=5 locals=4 len=21
        this.stop();
        new java/lang/Thread([lambda: run(this, runnable, consumer)], this.name);
        o3 = new java/lang/Thread([lambda: run(this, runnable, consumer)], this.name);
        o3.setDaemon(1);
        this.thread = o3;
        o3.start();
        return;
    }
    
    synchronized void stop() {
            // stack=2 locals=2 len=14
        o1 = this.thread;
        this.thread = null;
        if (o1 == null) goto L25;
        if (o1 == java/lang/Thread.currentThread()) goto L25;
        o1.interrupt();
          L25:
        return;
    }
    
     boolean running() {
            // stack=1 locals=1 len=7
        if (this.thread == null) goto L11;
        goto L12;
          L11:
          L12:
        return 0;
    }
    
     void check() {
            // stack=2 locals=1 len=12
        if (this.thread != java/lang/Thread.currentThread()) goto L19;
        if (java/lang/Thread.currentThread().isInterrupted() == 0) goto L27;
          L19:
        new dev/sober/modules/MacroWorker$Cancelled();
        throw new dev/sober/modules/MacroWorker$Cancelled();
          L27:
        return;
    }
    
     void sleep(long long) {
            // stack=4 locals=4 len=17
        this.check();
        java/lang/Thread.sleep(java/lang/Math.max(0L, long));
        goto L30;
        o3 = <stack-empty>;
        java/lang/Thread.currentThread().interrupt();
        new dev/sober/modules/MacroWorker$Cancelled();
        throw new dev/sober/modules/MacroWorker$Cancelled();
          L30:
        this.check();
        return;
    }
    
     void ticks(int int) {
            // stack=5 locals=2 len=7
        this.sleep((long) int * 50);
        return;
    }
    
     Object call(Supplier supplier) {
            // stack=4 locals=7 len=53
        this.check();
        o2 = net/minecraft/class_310.method_1551().method_5385(supplier);
        return o2.get(10, java/util/concurrent/TimeUnit.SECONDS);
        o3 = <stack-empty>;
        java/lang/Thread.currentThread().interrupt();
        new dev/sober/modules/MacroWorker$Cancelled();
        throw new dev/sober/modules/MacroWorker$Cancelled();
        o3 = <stack-empty>;
        o4 = o3.getCause();
        if ((o4 instanceof java/lang/RuntimeException) == 0) goto L63;
        o5 = ((java/lang/RuntimeException) o4);
        throw o5;
          L63:
        if ((o4 instanceof java/lang/Error) == 0) goto L81;
        o6 = ((java/lang/Error) o4);
        throw o6;
          L81:
        new java/lang/IllegalStateException(o4);
        throw new java/lang/IllegalStateException(o4);
        o3 = <stack-empty>;
        o2.cancel(0);
        new java/lang/IllegalStateException('The game did not respond');
        throw new java/lang/IllegalStateException('The game did not respond');
    }
    
     void run(Runnable runnable) {
            // stack=2 locals=2 len=6
        this.call([lambda: get(runnable)]);
        return;
    }
    
     boolean waitFor(BooleanSupplier booleanSupplier, long long) {
            // stack=4 locals=6 len=26
        l4 = java/lang/System.currentTimeMillis() + long;
          L7:
        java/util/Objects.requireNonNull(booleanSupplier);
        if (((java/lang/Boolean) this.call([lambda: get(booleanSupplier)])).booleanValue() != 0) goto L52;
        // lcmp java/lang/System.currentTimeMillis() <=> l4
        if (cmp < 0) goto L42;
        return 0;
          L42:
        this.sleep(50);
        goto L7;
          L52:
        return 1;
    }
    
    private static /*syn*/ Boolean lambda$run$1(Runnable runnable) {
            // stack=1 locals=1 len=4
        runnable.run();
        return java/lang/Boolean.TRUE;
    }
    
    private /*syn*/ void lambda$start$0(Runnable runnable, Consumer consumer) {
            // stack=2 locals=10 len=94
        runnable.run();
        o3 = this;
        synchronized (this) { /* ... */ }
        if (this.thread != java/lang/Thread.currentThread()) goto L25;
        this.thread = null;
          L25:
        goto L37;
        o4 = o3;
        throw o4;
          L37:
        goto L166;
        o3 = o3;
        o3 = this;
        synchronized (this) { /* ... */ }
        if (this.thread != java/lang/Thread.currentThread()) goto L60;
        this.thread = null;
          L60:
        goto L72;
        o5 = o3;
        throw o5;
          L72:
        goto L166;
        o3 = o3;
        if (this.thread != java/lang/Thread.currentThread()) goto L93;
        consumer.accept(o3);
          L93:
        o3 = this;
        synchronized (this) { /* ... */ }
        if (this.thread != java/lang/Thread.currentThread()) goto L112;
        this.thread = null;
          L112:
        goto L124;
        o6 = o3;
        throw o6;
          L124:
        goto L166;
        o7 = o3;
        o8 = this;
        synchronized (this) { /* ... */ }
        if (this.thread != java/lang/Thread.currentThread()) goto L149;
        this.thread = null;
          L149:
        goto L163;
        o9 = o8;
        throw o9;
          L163:
        throw o7;
          L166:
        return;
    }
}
