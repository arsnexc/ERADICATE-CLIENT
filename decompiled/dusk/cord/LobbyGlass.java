// === dusk/cord/LobbyGlass   (dusk/cord/LobbyGlass.class)
final class LobbyGlass extends java/lang/Object {
    private static final Liquid scene;
    private static boolean requested;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void lens(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=6 locals=5 len=37
        dusk/cord/LobbyGlass.requested = 1;
        if (int3 > 255) goto L25;
        if (int4 > 255) goto L25;
        if (int3 >= 23) goto L26;
          L25:
        return;
          L26:
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate((float) int, (float) int2);
        dusk/cord/LobbyGlass.scene.draw(class_332, 0, int3, int4, 124);
        class_332.method_51448().popMatrix();
        return;
    }
    
    private static /*syn*/ void lambda$static$1(class_310 class_310) {
            // stack=1 locals=1 len=3
        dusk/cord/LobbyGlass.scene.release();
        return;
    }
    
    private static /*syn*/ void lambda$static$0(WorldRenderContext worldRenderContext) {
            // stack=2 locals=1 len=6
        dusk/cord/LobbyGlass.scene.capture(dusk/cord/LobbyGlass.requested);
        dusk/cord/LobbyGlass.requested = 0;
        return;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=11
        new dusk/cord/Liquid();
        dusk/cord/LobbyGlass.scene = new dusk/cord/Liquid();
        net/fabricmc/fabric/api/client/rendering/v1/world/WorldRenderEvents.END_MAIN.register([lambda: endMain()]);
        net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientLifecycleEvents.CLIENT_STOPPING.register([lambda: onClientStopping()]);
        return;
    }
}
