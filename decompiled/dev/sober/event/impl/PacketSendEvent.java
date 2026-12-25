// === dev/sober/event/impl/PacketSendEvent   (dev/sober/event/impl/PacketSendEvent.class)
final class PacketSendEvent extends dev/sober/event/CancellableEvent {
    static final PooledCancellableEventType TYPE;
     class_2596 packet;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean dispatchSync(class_2596 class_2596) {
            // stack=2 locals=4 len=41
        if (dev/sober/event/impl/PacketSendEvent.TYPE.hasPreListeners() != 0) goto L11;
        return 0;
          L11:
        o1 = ((dev/sober/event/impl/PacketSendEvent) dev/sober/event/impl/PacketSendEvent.TYPE.pool.acquire());
        o1.packet = class_2596;
        o1.resetCancellation();
        dev/sober/event/impl/PacketSendEvent.TYPE.dispatch(o1);
        i2 = o1.isCancelled();
        o1.packet = null;
        dev/sober/event/impl/PacketSendEvent.TYPE.pool.release(o1);
        goto L81;
        o3 = <stack-empty>;
        o1.packet = null;
        dev/sober/event/impl/PacketSendEvent.TYPE.pool.release(o1);
        throw o3;
          L81:
        return i2;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=8
        new dev/sober/event/PooledCancellableEventType('PacketSendEvent', [lambda: get()], 1024);
        dev/sober/event/impl/PacketSendEvent.TYPE = new dev/sober/event/PooledCancellableEventType('PacketSendEvent', [lambda: get()], 1024);
        return;
    }
}
