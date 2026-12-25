// === dev/sober/modules/Sprint   (dev/sober/modules/Sprint.class)
final class Sprint extends dev/sober/module/BusModule {
    private static Sprint active;
    
     void <init>() {
            // stack=5 locals=1 len=7
        super('sprint', 'Sprint', 'Keeps you sprinting while you move forward, like vanilla Toggle Sprint.', dev/sober/module/ModuleCategory.MOVEMENT);
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=3
        dev/sober/modules/Sprint.active = this;
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=3
        dev/sober/modules/Sprint.active = null;
        return;
    }
    
    static boolean holding() {
            // stack=1 locals=0 len=6
        if (dev/sober/modules/Sprint.active == null) goto L10;
        goto L11;
          L10:
          L11:
        return 0;
    }
}
