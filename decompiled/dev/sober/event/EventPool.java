// === dev/sober/event/EventPool   (dev/sober/event/EventPool.class)
final class EventPool extends java/lang/Object {
    private final ArrayBlockingQueue pool;
    private final Supplier factory;
    
     void <init>(Supplier supplier, int int) {
            // stack=4 locals=3 len=12
        super();
        this.factory = supplier;
        new java/util/concurrent/ArrayBlockingQueue(int);
        this.pool = new java/util/concurrent/ArrayBlockingQueue(int);
        return;
    }
    
     Event acquire() {
            // stack=1 locals=2 len=14
        o1 = ((dev/sober/event/Event) this.pool.poll());
        if (o1 != null) goto L28;
        o1 = ((dev/sober/event/Event) this.factory.get());
          L28:
        return o1;
    }
    
     void release(Event event) {
            // stack=2 locals=2 len=6
        this.pool.offer(event);
        return;
    }
}
