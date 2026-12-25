// === dev/sober/event/PooledEventType   (dev/sober/event/PooledEventType.class)
 class PooledEventType extends dev/sober/event/EventType {
    final EventPool pool;
    
     void <init>(Supplier supplier, int int) {
            // stack=5 locals=3 len=10
        super();
        new dev/sober/event/EventPool(supplier, int);
        this.pool = new dev/sober/event/EventPool(supplier, int);
        return;
    }
    
     void <init>(String s, Supplier supplier, int int) {
            // stack=5 locals=4 len=11
        super(s);
        new dev/sober/event/EventPool(supplier, int);
        this.pool = new dev/sober/event/EventPool(supplier, int);
        return;
    }
}
