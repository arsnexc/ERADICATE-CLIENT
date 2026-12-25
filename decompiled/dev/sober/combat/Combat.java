// === dev/sober/combat/Combat   (dev/sober/combat/Combat.class)
final class Combat extends java/lang/Object implements net/fabricmc/api/ClientModInitializer {
    static List modules;
    static Path file;
    static boolean dirty;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static Object find(Class class) {
            // stack=2 locals=3 len=21
        o1 = dev/sober/combat/Combat.modules.iterator();
          L9:
        if (o1.hasNext() == 0) goto L45;
        o2 = ((dev/sober/combat/SoberModule) o1.next());
        if (class.isInstance(o2) == 0) goto L42;
        return class.cast(o2);
          L42:
        goto L9;
          L45:
        return null;
    }
    
    static boolean standing() {
            // stack=1 locals=1 len=13
        o0 = ((dev/sober/combat/StaticHitBoxesModule) dev/sober/combat/Combat.find(class dev/sober/combat/StaticHitBoxesModule));
        if (o0 == null) goto L24;
        if (o0.isActive() == 0) goto L24;
        goto L25;
          L24:
          L25:
        return 0;
    }
    
    static boolean optimize() {
            // stack=1 locals=1 len=13
        o0 = ((dev/sober/combat/CrystalOptimizerModule) dev/sober/combat/Combat.find(class dev/sober/combat/CrystalOptimizerModule));
        if (o0 == null) goto L24;
        if (o0.isActive() == 0) goto L24;
        goto L25;
          L24:
          L25:
        return 0;
    }
    
    static void margin(class_1297 class_1297, CallbackInfoReturnable callbackInfoReturnable) {
            // stack=2 locals=4 len=23
        o2 = ((dev/sober/combat/HitBoxModule) dev/sober/combat/Combat.find(class dev/sober/combat/HitBoxModule));
        if (o2 == null) goto L43;
        if (o2.isActive() == 0) goto L43;
        new dev/sober/combat/Action();
        o3 = new dev/sober/combat/Action();
        o3.entity = class_1297;
        o3.callback = callbackInfoReturnable;
        o2.margin(o3);
          L43:
        return;
    }
    
    static boolean pressed(int int) {
            // stack=3 locals=4 len=29
        o1 = net/minecraft/class_310.method_1551();
        if (o1.field_1755 != null) goto L15;
        if (int >= 0) goto L17;
          L15:
        return 0;
          L17:
        l2 = o1.method_22683().method_4490();
        if (int >= 8) goto L39;
        goto L44;
          L39:
          L44:
        if (org/lwjgl/glfw/GLFW.glfwGetKey(l2, int) != 1) goto L52;
        goto L53;
          L52:
          L53:
        return 0;
    }
    
    static boolean world() {
            // stack=1 locals=1 len=21
        o0 = net/minecraft/class_310.method_1551();
        if (o0.field_1724 == null) goto L43;
        if (o0.field_1687 == null) goto L43;
        if (o0.field_1761 == null) goto L43;
        if (o0.method_1493() != 0) goto L43;
        if (o0.method_1569() == 0) goto L43;
        goto L44;
          L43:
          L44:
        return 0;
    }
    
    static boolean fire(String s) {
            // stack=2 locals=6 len=102
        if (dev/sober/combat/Combat.world() != 0) goto L8;
        return 0;
          L8:
        new dev/sober/combat/Action();
        o1 = new dev/sober/combat/Action();
        o2 = dev/sober/combat/Combat.modules.iterator();
          L25:
        if (o2.hasNext() == 0) goto L308;
        o3 = ((dev/sober/combat/SoberModule) o2.next());
        if (o3.isActive() == 0) goto L305;
        if (dev/sober/combat/Combat.allowed(o3, s) == 0) goto L305;
        o4 = s;
        i5 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o4.equals('attack') == 0) goto L221;
        i5 = 0;
        goto L221;
        if (o4.equals('use') == 0) goto L221;
        i5 = 1;
        goto L221;
        if (o4.equals('mine') == 0) goto L221;
        i5 = 2;
        goto L221;
        if (o4.equals('pop') == 0) goto L221;
        i5 = 3;
        goto L221;
        if (o4.equals('tick') == 0) goto L221;
        i5 = 4;
        goto L221;
        if (o4.equals('frame') == 0) goto L221;
        i5 = 5;
          L221:
        switch (i5) {
          // (switch bodies unparsed)
        }
          L260:
        o3.attack(o1);
        goto L305;
          L268:
        o3.use(o1);
        goto L305;
          L276:
        o3.mine(o1);
        goto L305;
          L284:
        o3.pop(o1);
        goto L305;
          L292:
        o3.tick(o1);
        goto L305;
          L300:
        o3.frame(o1);
          L305:
        goto L25;
          L308:
        return o1.cancelled;
    }
    
    static boolean allowed(SoberModule soberModule, String s) {
            // stack=2 locals=3 len=25
        o2 = net/minecraft/class_310.method_1551();
        if (o2.field_1755 == null) goto L20;
        if (s.equals('pop') == 0) goto L22;
          L20:
        return 1;
          L22:
        if ((o2.field_1755 instanceof net/minecraft/class_490) == 0) goto L50;
        if ((soberModule instanceof dev/sober/combat/AutoInvTotemModule) != 0) goto L46;
        if ((soberModule instanceof dev/sober/combat/HoverTotemModule) == 0) goto L50;
          L46:
        goto L51;
          L50:
          L51:
        return 0;
    }
    
    static void save() {
            // stack=3 locals=6 len=56
        new com/google/gson/JsonObject();
        o0 = new com/google/gson/JsonObject();
        o1 = dev/sober/combat/Combat.modules.iterator();
          L17:
        if (o1.hasNext() == 0) goto L106;
        o2 = ((dev/sober/combat/SoberModule) o1.next());
        new com/google/gson/JsonObject();
        o3 = new com/google/gson/JsonObject();
        o4 = o2.getSettings().iterator();
          L55:
        if (o4.hasNext() == 0) goto L94;
        o5 = ((dev/sober/setting/Setting) o4.next());
        o3.add(o5.name, o5.save());
        goto L55;
          L94:
        o0.add(o2.name, o3);
        goto L17;
          L106:
        /* new java/nio/file/OpenOption[] */
        java/nio/file/Files.writeString(o0.toString(), 0, new array);
        goto L129;
        o1 = dev/sober/combat/Combat.file;
        o1.printStackTrace();
          L129:
        dev/sober/combat/Combat.dirty = 0;
        return;
    }
    
     void onInitializeClient() {
            // stack=5 locals=7 len=215
        /* new dev/sober/combat/SoberModule[] */
        new dev/sober/combat/AimAssistModule();
        new array[0] = new dev/sober/combat/AimAssistModule();
        new dev/sober/combat/AnchorMacroModule();
        new array[1] = new dev/sober/combat/AnchorMacroModule();
        new dev/sober/combat/AutoCrystalModule();
        new array[2] = new dev/sober/combat/AutoCrystalModule();
        new dev/sober/combat/AutoDoubleHandModule();
        new array[3] = new dev/sober/combat/AutoDoubleHandModule();
        new dev/sober/combat/AutoHitCrystalModule();
        new array[4] = new dev/sober/combat/AutoHitCrystalModule();
        new dev/sober/combat/AutoInvTotemModule();
        new array[5] = new dev/sober/combat/AutoInvTotemModule();
        new dev/sober/combat/AutoJumpResetModule();
        new array[6] = new dev/sober/combat/AutoJumpResetModule();
        new dev/sober/combat/AutoTotemModule();
        new array[7] = new dev/sober/combat/AutoTotemModule();
        new dev/sober/combat/CrystalOptimizerModule();
        new array[8] = new dev/sober/combat/CrystalOptimizerModule();
        new dev/sober/combat/DoubleAnchorModule();
        new array[9] = new dev/sober/combat/DoubleAnchorModule();
        new dev/sober/combat/ElytraSwapModule();
        new array[10] = new dev/sober/combat/ElytraSwapModule();
        new dev/sober/combat/HitBoxModule();
        new array[11] = new dev/sober/combat/HitBoxModule();
        new dev/sober/combat/HoverTotemModule();
        new array[12] = new dev/sober/combat/HoverTotemModule();
        new dev/sober/combat/MaceBomberModule();
        new array[13] = new dev/sober/combat/MaceBomberModule();
        new dev/sober/combat/MaceSwapModule();
        new array[14] = new dev/sober/combat/MaceSwapModule();
        new dev/sober/combat/NoHitDelayModule();
        new array[15] = new dev/sober/combat/NoHitDelayModule();
        new dev/sober/combat/ShieldBreakerModule();
        new array[16] = new dev/sober/combat/ShieldBreakerModule();
        new dev/sober/combat/SpearSwapModule();
        new array[17] = new dev/sober/combat/SpearSwapModule();
        new dev/sober/combat/StaticHitBoxesModule();
        new array[18] = new dev/sober/combat/StaticHitBoxesModule();
        new dev/sober/combat/TotemOffhandModule();
        new array[19] = new dev/sober/combat/TotemOffhandModule();
        new dev/sober/combat/TriggerBotModule();
        new array[20] = new dev/sober/combat/TriggerBotModule();
        dev/sober/combat/Combat.modules = java/util/List.of(new array);
        dev/sober/combat/Combat.file = net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-combat.json');
        new com/google/gson/JsonObject();
        o1 = new com/google/gson/JsonObject();
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.isRegularFile(0, new array) == 0) goto L297;
        o1 = com/google/gson/JsonParser.parseString(java/nio/file/Files.readString(dev/sober/combat/Combat.file)).getAsJsonObject();
        goto L297;
        o2 = dev/sober/combat/Combat.file;
        o2.printStackTrace();
          L297:
        o2 = dev/sober/combat/Combat.modules.iterator();
          L306:
        if (o2.hasNext() == 0) goto L440;
        o3 = ((dev/sober/combat/SoberModule) o2.next());
        dusk/bridge/Addons.add(o3);
        o4 = o3.getSettings().iterator();
          L340:
        if (o4.hasNext() == 0) goto L437;
        o5 = ((dev/sober/setting/Setting) o4.next());
        if (o1.has(o3.name) == 0) goto L413;
        if (o1.getAsJsonObject(o3.name).has(o5.name) == 0) goto L413;
        o5.load(o1.getAsJsonObject(o3.name).get(o5.name));
          L413:
        goto L423;
        o6 = 21;
        o6.printStackTrace();
          L423:
        o5.onChanged([lambda: accept()]);
        goto L340;
          L437:
        goto L306;
          L440:
        net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents.END_CLIENT_TICK.register([lambda: onEndTick()]);
        net/fabricmc/fabric/api/client/rendering/v1/HudRenderCallback.EVENT.register([lambda: onHudRender()]);
        return;
    }
    
    private static /*syn*/ void lambda$onInitializeClient$2(class_332 class_332, class_9779 class_9779) {
            // stack=1 locals=2 len=4
        dev/sober/combat/Combat.fire('frame');
        return;
    }
    
    private static /*syn*/ void lambda$onInitializeClient$1(class_310 class_310) {
            // stack=1 locals=1 len=7
        if (dev/sober/combat/Combat.dirty == 0) goto L9;
        dev/sober/combat/Combat.save();
          L9:
        dev/sober/combat/Combat.fire('tick');
        return;
    }
    
    private static /*syn*/ void lambda$onInitializeClient$0(Object object) {
            // stack=1 locals=1 len=3
        dev/sober/combat/Combat.dirty = 1;
        return;
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=3
        dev/sober/combat/Combat.modules = java/util/List.of();
        return;
    }
}
