// === dev/sober/event/impl/Render2DEvent   (dev/sober/event/impl/Render2DEvent.class)
final class Render2DEvent extends dev/sober/event/Event {
    static final EventType TYPE;
     class_332 graphics;
     float partialTick;
    private static final Render2DEvent INSTANCE;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void dispatch(class_332 class_332, float float) {
            // stack=2 locals=2 len=16
        if (dev/sober/event/impl/Render2DEvent.TYPE.hasPreListeners() == 0) goto L39;
        dev/sober/event/impl/Render2DEvent.INSTANCE.graphics = class_332;
        dev/sober/event/impl/Render2DEvent.INSTANCE.partialTick = float;
        dev/sober/event/impl/Render2DEvent.TYPE.dispatch(dev/sober/event/impl/Render2DEvent.INSTANCE);
        dev/sober/event/impl/Render2DEvent.INSTANCE.graphics = null;
          L39:
        return;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=10
        new dev/sober/event/EventType('Render2DEvent');
        dev/sober/event/impl/Render2DEvent.TYPE = new dev/sober/event/EventType('Render2DEvent');
        new dev/sober/event/impl/Render2DEvent();
        dev/sober/event/impl/Render2DEvent.INSTANCE = new dev/sober/event/impl/Render2DEvent();
        return;
    }
}
