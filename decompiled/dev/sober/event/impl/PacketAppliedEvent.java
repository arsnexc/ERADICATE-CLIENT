// === dev/sober/event/impl/PacketAppliedEvent   (dev/sober/event/impl/PacketAppliedEvent.class)
final class PacketAppliedEvent extends dev/sober/event/Event {
    static final EventType TYPE;
     class_2596 packet;
    private static final PacketAppliedEvent INSTANCE;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void dispatch(class_2596 class_2596) {
            // stack=2 locals=1 len=15
        dev/sober/util/netherite/NetheriteChunkTracker.onPacketApplied(class_2596);
        if (dev/sober/event/impl/PacketAppliedEvent.TYPE.hasPreListeners() == 0) goto L36;
        dev/sober/event/impl/PacketAppliedEvent.INSTANCE.packet = class_2596;
        dev/sober/event/impl/PacketAppliedEvent.TYPE.dispatch(dev/sober/event/impl/PacketAppliedEvent.INSTANCE);
        dev/sober/event/impl/PacketAppliedEvent.INSTANCE.packet = null;
          L36:
        return;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=10
        new dev/sober/event/EventType('PacketAppliedEvent');
        dev/sober/event/impl/PacketAppliedEvent.TYPE = new dev/sober/event/EventType('PacketAppliedEvent');
        new dev/sober/event/impl/PacketAppliedEvent();
        dev/sober/event/impl/PacketAppliedEvent.INSTANCE = new dev/sober/event/impl/PacketAppliedEvent();
        return;
    }
}
