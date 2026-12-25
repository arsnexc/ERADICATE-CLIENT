// === dev/sober/event/PooledCancellableEventType   (dev/sober/event/PooledCancellableEventType.class)
 class PooledCancellableEventType extends dev/sober/event/PooledEventType {
    
     void <init>(Supplier supplier, int int) {
            // stack=3 locals=3 len=5
        super(supplier, int);
        return;
    }
    
     void <init>(String s, Supplier supplier, int int) {
            // stack=4 locals=4 len=6
        super(s, supplier, int);
        return;
    }
    
     void dispatchPre(CancellableEvent cancellableEvent) {
            // stack=2 locals=2 len=5
        dev/sober/event/CancellableEventType.dispatchPreCancellable(this.list, cancellableEvent);
        return;
    }
    
     void dispatchPost(CancellableEvent cancellableEvent) {
            // stack=2 locals=2 len=5
        dev/sober/event/CancellableEventType.dispatchPostGuarded(this.list, cancellableEvent);
        return;
    }
    
    /*syn*/ /*bridge*/ void dispatchPost(Event event) {
            // stack=2 locals=2 len=5
        this.dispatchPost(((dev/sober/event/CancellableEvent) event));
        return;
    }
    
    /*syn*/ /*bridge*/ void dispatchPre(Event event) {
            // stack=2 locals=2 len=5
        this.dispatchPre(((dev/sober/event/CancellableEvent) event));
        return;
    }
}
