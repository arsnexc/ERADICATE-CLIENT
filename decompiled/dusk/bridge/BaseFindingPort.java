// === dusk/bridge/BaseFindingPort   (dusk/bridge/BaseFindingPort.class)
final class BaseFindingPort extends java/lang/Object implements net/fabricmc/api/ClientModInitializer {
    static final List PORTED;
    private static Render3D renderer;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
     void onInitializeClient() {
            // stack=2 locals=3 len=59
        new dev/sober/modules/PlayerESP();
        dusk/bridge/BaseFindingPort.port(new dev/sober/modules/PlayerESP());
        new dev/sober/modules/LightFinder();
        dusk/bridge/BaseFindingPort.port(new dev/sober/modules/LightFinder());
        new dev/sober/modules/SusChunks();
        dusk/bridge/BaseFindingPort.port(new dev/sober/modules/SusChunks());
        new dev/sober/modules/SpawnerBeam();
        dusk/bridge/BaseFindingPort.port(new dev/sober/modules/SpawnerBeam());
        dusk/bridge/BaseFindingPort.removeOldHud();
        o1 = dev/sober/gui/ScWidgets.create().iterator();
          L52:
        if (o1.hasNext() == 0) goto L78;
        o2 = ((dev/sober/modules/sc/ScWidget) o1.next());
        dusk/bridge/Addons.add(o2);
        goto L52;
          L78:
        new dev/sober/modules/sc/NameProtect();
        o1 = new dev/sober/modules/sc/NameProtect();
        dusk/bridge/Addons.add(o1);
        dev/sober/gui/ScWidgets.remember(o1);
        dev/sober/gui/ScWidgets.load();
        net/fabricmc/fabric/api/client/rendering/v1/world/WorldRenderEvents.END_MAIN.register([lambda: endMain()]);
        net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientChunkEvents.CHUNK_LOAD.register([lambda: onChunkLoad()]);
        net/fabricmc/fabric/api/client/networking/v1/ClientPlayConnectionEvents.DISCONNECT.register([lambda: onPlayDisconnect()]);
        net/fabricmc/fabric/api/client/rendering/v1/hud/HudElementRegistry.addLast(net/minecraft/class_2960.method_60655('sober', 'ported_sus_chunks'), [lambda: render()]);
        net/fabricmc/fabric/api/client/rendering/v1/hud/HudElementRegistry.addLast(net/minecraft/class_2960.method_60655('sober', 'sc_hud'), [lambda: render()]);
        return;
    }
    
    private static void removeOldHud() {
            // stack=2 locals=2 len=25
        o0 = class dev/sober/module/ModuleManager.getDeclaredField('modules');
        o0.setAccessible(1);
        o1 = ((java/util/List) o0.get(dev/sober/SoberClient.MODULES));
        o1.removeIf([lambda: test()]);
        goto L55;
        o0 = <stack-empty>;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o0))]);
          L55:
        dusk/bridge/BaseFindingPort.disableOldWidgets();
        return;
    }
    
    private static void disableOldWidgets() {
            // stack=4 locals=15 len=126
        o0 = java/lang/Class.forName('dusk.cord.ClientWidgets');
        o1 = o0.getDeclaredField('active');
        o1.setAccessible(1);
        o2 = o1.get(null);
        if (o2 != null) goto L29;
        return;
          L29:
        /* new java/lang/String[] */
        new array[0] = 'hud';
        new array[1] = 'fps';
        new array[2] = 'coords';
        new array[3] = 'cps';
        new array[4] = 'keyboard';
        o3 = new array;
        i4 = o3.length;
        i5 = 0;
          L66:
        if (i5 >= i4) goto L242;
        o6 = o3[i5];
        o7 = o0.getDeclaredField(o6);
        o7.setAccessible(1);
        o8 = o7.get(o2);
        if ((o8 instanceof dev/sober/module/Module) == 0) goto L122;
        o9 = ((dev/sober/module/Module) o8);
        o9.setEnabledSilently(0);
          L122:
        if (o6.equals('hud') == 0) goto L236;
        if (o8 == null) goto L236;
        o9 = o8.getClass().getDeclaredField('tiles');
        o9.setAccessible(1);
        o10 = o9.get(o8);
        if ((o10 instanceof java/util/Map) == 0) goto L236;
        o11 = ((java/util/Map) o10);
        o13 = o11.values().iterator();
          L193:
        if (o13.hasNext() == 0) goto L236;
        o14 = o13.next();
        if ((o14 instanceof dev/sober/module/Module) == 0) goto L233;
        o12 = ((dev/sober/module/Module) o14);
        o12.setEnabledSilently(0);
          L233:
        goto L193;
          L236:
        i5 += 1;
        goto L66;
          L242:
        goto L261;
        o0 = 5;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o0))]);
          L261:
        return;
    }
    
    private static void port(Module module) {
            // stack=2 locals=1 len=7
        dusk/bridge/BaseFindingPort.PORTED.add(module);
        dusk/bridge/Addons.add(module);
        return;
    }
    
    private static void render() {
            // stack=4 locals=6 len=82
        o0 = net/minecraft/class_310.method_1551();
        if (o0.field_1687 == null) goto L18;
        if (o0.field_1724 != null) goto L19;
          L18:
        return;
          L19:
        i1 = 0;
        o2 = dusk/bridge/BaseFindingPort.PORTED.iterator();
          L30:
        if (o2.hasNext() == 0) goto L64;
        o3 = ((dev/sober/module/Module) o2.next());
        if (o3.isActive() == 0) goto L61;
        i1 = 1;
        goto L64;
          L61:
        goto L30;
          L64:
        if (i1 != 0) goto L69;
        return;
          L69:
        if (dusk/bridge/BaseFindingPort.renderer != null) goto L85;
        new dev/sober/render/Render3D();
        dusk/bridge/BaseFindingPort.renderer = new dev/sober/render/Render3D();
          L85:
        o2 = o0.field_1773.method_19418();
        dusk/bridge/BaseFindingPort.renderer.begin(o2.method_71156(), o2.method_19329(), o2.method_19330());
        o3 = dusk/bridge/BaseFindingPort.PORTED.iterator();
          L120:
        if (o3.hasNext() == 0) goto L174;
        o4 = ((dev/sober/module/Module) o3.next());
        if (o4.isActive() != 0) goto L151;
        goto L120;
          L151:
        o4.onRender(dusk/bridge/BaseFindingPort.renderer);
        goto L171;
        o5 = <stack-empty>;
        dusk/bridge/BaseFindingPort.report(o4, o5);
          L171:
        goto L120;
          L174:
        dusk/bridge/BaseFindingPort.renderer.end();
        goto L199;
        o2 = <stack-empty>;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o2))]);
          L199:
        return;
    }
    
    static void onBlockUpdate(class_2338 class_2338, class_2680 class_2680, class_2680 class_26802) {
            // stack=4 locals=6 len=26
        o3 = dusk/bridge/BaseFindingPort.PORTED.iterator();
          L9:
        if (o3.hasNext() == 0) goto L63;
        o4 = ((dev/sober/module/Module) o3.next());
        if (o4.isActive() != 0) goto L40;
        goto L9;
          L40:
        o4.onBlockUpdate(class_2338, class_2680, class_26802);
        goto L60;
        o5 = <stack-empty>;
        dusk/bridge/BaseFindingPort.report(o4, o5);
          L60:
        goto L9;
          L63:
        return;
    }
    
    private static void report(Module module, RuntimeException runtimeException) {
            // stack=3 locals=2 len=8
        java/lang/System.err.println([lambda: makeConcatWithConstants(module.name, java/lang/String.valueOf(runtimeException))]);
        return;
    }
    
    private static /*syn*/ boolean lambda$removeOldHud$5(Module module) {
            // stack=2 locals=3 len=39
        o1 = module.getClass().getName();
        if (o1.equals('dusk.StreamHud$Player') != 0) goto L28;
        if (o1.equals('dusk.StreamHud$Songs') == 0) goto L46;
          L28:
        if (module.isActive() == 0) goto L40;
        module.setEnabled(0);
          L40:
        goto L44;
        o2 = <stack-empty>;
          L44:
        return 1;
          L46:
        if (o1.startsWith('dusk.cord.ClientWidgets$') == 0) goto L66;
        if (o1.equals('dusk.cord.ClientWidgets$Creamy') == 0) goto L68;
          L66:
        return 0;
          L68:
        module.setEnabledSilently(0);
        goto L77;
        o2 = <stack-empty>;
          L77:
        return 1;
    }
    
    private static /*syn*/ void lambda$onInitializeClient$4(class_332 class_332, class_9779 class_9779) {
            // stack=2 locals=3 len=10
        dev/sober/gui/ScWidgets.render(class_332);
        goto L23;
        o2 = <stack-empty>;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o2))]);
          L23:
        return;
    }
    
    private static /*syn*/ void lambda$onInitializeClient$3(class_332 class_332, class_9779 class_9779) {
            // stack=1 locals=3 len=5
        dev/sober/modules/SusChunks.renderHud(class_332);
        goto L8;
        o2 = <stack-empty>;
          L8:
        return;
    }
    
    private static /*syn*/ void lambda$onInitializeClient$2(class_634 class_634, class_310 class_310) {
            // stack=0 locals=2 len=2
        dev/sober/util/LightLeak.clear();
        return;
    }
    
    private static /*syn*/ void lambda$onInitializeClient$1(class_638 class_638, class_2818 class_2818) {
            // stack=2 locals=5 len=24
        o2 = dusk/bridge/BaseFindingPort.PORTED.iterator();
          L9:
        if (o2.hasNext() == 0) goto L57;
        o3 = ((dev/sober/module/Module) o2.next());
        if (o3.isActive() != 0) goto L38;
        goto L9;
          L38:
        o3.onChunkLoad(class_2818);
        goto L54;
        o4 = <stack-empty>;
        dusk/bridge/BaseFindingPort.report(o3, o4);
          L54:
        goto L9;
          L57:
        return;
    }
    
    private static /*syn*/ void lambda$onInitializeClient$0(WorldRenderContext worldRenderContext) {
            // stack=0 locals=1 len=2
        dusk/bridge/BaseFindingPort.render();
        return;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=5
        new java/util/ArrayList();
        dusk/bridge/BaseFindingPort.PORTED = new java/util/ArrayList();
        return;
    }
}
