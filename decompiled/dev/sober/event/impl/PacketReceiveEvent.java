// === dev/sober/event/impl/PacketReceiveEvent   (dev/sober/event/impl/PacketReceiveEvent.class)
final class PacketReceiveEvent extends dev/sober/event/Event implements java/lang/Runnable {
    static final PooledEventType TYPE;
     class_2596 packet;
    private BooleanSupplier connectionActive;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void dispatchAsync(class_2596 class_2596) {
            // stack=2 locals=1 len=4
        dev/sober/event/impl/PacketReceiveEvent.dispatchAsync(class_2596, null);
        return;
    }
    
    static void dispatchAsync(class_2596 class_2596, BooleanSupplier booleanSupplier) {
            // stack=2 locals=3 len=21
        if (dev/sober/event/impl/PacketReceiveEvent.TYPE.hasListeners() == 0) goto L46;
        o2 = ((dev/sober/event/impl/PacketReceiveEvent) dev/sober/event/impl/PacketReceiveEvent.TYPE.pool.acquire());
        o2.packet = class_2596;
        o2.connectionActive = booleanSupplier;
        if (dev/sober/event/EventBus.INSTANCE.postAsync(o2) != 0) goto L46;
        o2.release();
          L46:
        return;
    }
    
     void run() {
            // stack=2 locals=2 len=25
        if (this.connectionActive == null) goto L19;
        if (this.connectionActive.getAsBoolean() == 0) goto L38;
          L19:
        dev/sober/event/impl/PacketReceiveEvent.TYPE.dispatch(this);
        dev/sober/event/impl/PacketReceiveEvent.TYPE.dispatchPost(this);
        this.release();
        return;
          L38:
        this.release();
        goto L52;
        o1 = <stack-empty>;
        this.release();
        throw o1;
          L52:
        return;
    }
    
    private void release() {
            // stack=2 locals=1 len=11
        this.packet = null;
        this.connectionActive = null;
        dev/sober/event/impl/PacketReceiveEvent.TYPE.pool.release(this);
        return;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=8
        new dev/sober/event/PooledEventType('PacketReceiveEvent', [lambda: get()], 1024);
        dev/sober/event/impl/PacketReceiveEvent.TYPE = new dev/sober/event/PooledEventType('PacketReceiveEvent', [lambda: get()], 1024);
        return;
    }
}
