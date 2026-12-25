// === dev/sober/mixin/TickEventsMixin   (dev/sober/mixin/TickEventsMixin.class)
abstract class TickEventsMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$tickStart(CallbackInfo callbackInfo) {
            // stack=1 locals=2 len=6
        dev/sober/event/EventBus.INSTANCE.drainAsync();
        dev/sober/util/PerformanceBudget.beginTick();
        dev/sober/event/impl/TickEvent.dispatch();
        return;
    }
    
    private void sober$tickEnd(CallbackInfo callbackInfo) {
            // stack=1 locals=2 len=5
        dusk/bridge/Addons.tick(((net/minecraft/class_310) this));
        dev/sober/event/impl/TickEvent.dispatchPost();
        return;
    }
}
