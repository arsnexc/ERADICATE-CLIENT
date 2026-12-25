// === dusk/light/Entry   (dusk/light/Entry.class)
final class Entry extends java/lang/Object implements net/fabricmc/api/ClientModInitializer {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
     void onInitializeClient() {
            // stack=2 locals=1 len=4
        net/fabricmc/fabric/api/client/rendering/v1/world/WorldRenderEvents.BEFORE_TRANSLUCENT.register([lambda: beforeTranslucent()]);
        return;
    }
    
    private static /*syn*/ void lambda$onInitializeClient$0(WorldRenderContext worldRenderContext) {
            // stack=0 locals=1 len=2
        dusk/light/s.drawWorldMask();
        return;
    }
}
