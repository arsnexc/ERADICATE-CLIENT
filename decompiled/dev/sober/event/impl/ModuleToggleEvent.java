// === dev/sober/event/impl/ModuleToggleEvent   (dev/sober/event/impl/ModuleToggleEvent.class)
final class ModuleToggleEvent extends dev/sober/event/Event {
    static final EventType TYPE;
    private static int silentDepth;
    final BusModule module;
    final boolean enabled;
    
    private void <init>(BusModule busModule, boolean boolean) {
            // stack=2 locals=3 len=9
        super();
        this.module = busModule;
        this.enabled = boolean;
        return;
    }
    
    static void dispatch(BusModule busModule) {
            // stack=5 locals=1 len=14
        if (dev/sober/event/impl/ModuleToggleEvent.silentDepth > 0) goto L33;
        if (dev/sober/event/impl/ModuleToggleEvent.TYPE.hasPreListeners() == 0) goto L33;
        new dev/sober/event/impl/ModuleToggleEvent(busModule, busModule.isEnabled());
        dev/sober/event/impl/ModuleToggleEvent.TYPE.dispatch(new dev/sober/event/impl/ModuleToggleEvent(busModule, busModule.isEnabled()));
          L33:
        return;
    }
    
    static void silently(Runnable runnable) {
            // stack=2 locals=2 len=19
        dev/sober/event/impl/ModuleToggleEvent.silentDepth = dev/sober/event/impl/ModuleToggleEvent.silentDepth + 1;
        runnable.run();
        dev/sober/event/impl/ModuleToggleEvent.silentDepth = dev/sober/event/impl/ModuleToggleEvent.silentDepth - 1;
        goto L36;
        o1 = <stack-empty>;
        dev/sober/event/impl/ModuleToggleEvent.silentDepth = dev/sober/event/impl/ModuleToggleEvent.silentDepth - 1;
        throw o1;
          L36:
        return;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=6
        new dev/sober/event/EventType('ModuleToggleEvent');
        dev/sober/event/impl/ModuleToggleEvent.TYPE = new dev/sober/event/EventType('ModuleToggleEvent');
        return;
    }
}
