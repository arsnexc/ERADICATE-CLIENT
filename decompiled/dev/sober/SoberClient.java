// === dev/sober/SoberClient   (dev/sober/SoberClient.class)
 class SoberClient extends java/lang/Object implements net/fabricmc/api/ClientModInitializer {
    static final Logger LOG;
    static final ModuleManager MODULES;
    static final Config CONFIG;
    static MenuOptions MENU;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean migrate() {
            // stack=1 locals=0 len=2
        return 0;
    }
    
     void onInitializeClient() {
            // stack=2 locals=1 len=12
        dev/sober/module/Module.bindClient();
        new dev/sober/gui/MenuOptions();
        dev/sober/SoberClient.MENU = new dev/sober/gui/MenuOptions();
        dev/sober/ClickGuiKey.register();
        net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents.END_CLIENT_TICK.register([lambda: onEndTick()]);
        dusk/Dusk.register(dev/sober/SoberClient.MODULES);
        return;
    }
    
    private static /*syn*/ void lambda$onInitializeClient$3(class_310 class_310) {
            // stack=3 locals=1 len=11
        dusk/Cameras.tick(class_310);
        dusk/PlayerTools.tick(class_310);
        dev/sober/ClickGuiKey.tick(class_310);
        dusk/air/o.tick(class_310);
        return;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=12
        dev/sober/SoberClient.LOG = com/mojang/logging/LogUtils.getLogger();
        new dev/sober/module/ModuleManager();
        dev/sober/SoberClient.MODULES = new dev/sober/module/ModuleManager();
        new dev/sober/Config(dev/sober/SoberClient.MODULES);
        dev/sober/SoberClient.CONFIG = new dev/sober/Config(dev/sober/SoberClient.MODULES);
        return;
    }
}
