// === dusk/bridge/Addons   (dusk/bridge/Addons.class)
final class Addons extends java/lang/Object implements net/fabricmc/api/ClientModInitializer {
    static final List items;
    static final Set held;
    static boolean joined;
    static boolean open;
    static Path file;
    static final Properties p;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static String id(Module module) {
            // stack=1 locals=1 len=5
        return [lambda: makeConcatWithConstants(module.getClass().getSimpleName())];
    }
    
    static boolean secret(String s) {
            // stack=2 locals=1 len=6
        return s.toLowerCase(java/util/Locale.ROOT).contains('api key');
    }
    
    static boolean belongs(Module module, Category category) {
            // stack=2 locals=2 len=14
        if (module.category == category) goto L22;
        if (category != dev/sober/module/Category.BASE_FINDING) goto L26;
        if ((module instanceof dev/sober/modules/AutoTool) == 0) goto L26;
          L22:
        goto L27;
          L26:
          L27:
        return 0;
    }
    
    static Module find(ModuleManager moduleManager, Class class) {
            // stack=2 locals=4 len=20
        o2 = moduleManager.all().iterator();
          L10:
        if (o2.hasNext() == 0) goto L42;
        o3 = ((dev/sober/module/Module) o2.next());
        if (o3.getClass() != class) goto L39;
        return o3;
          L39:
        goto L10;
          L42:
        return null;
    }
    
    static Module byName(ModuleManager moduleManager, String s) {
            // stack=2 locals=4 len=21
        o2 = moduleManager.all().iterator();
          L10:
        if (o2.hasNext() == 0) goto L45;
        o3 = ((dev/sober/module/Module) o2.next());
        if (o3.name.equalsIgnoreCase(s) == 0) goto L42;
        return o3;
          L42:
        goto L10;
          L45:
        return null;
    }
    
    static boolean share(Module module) {
            // stack=10 locals=1 len=24
        if (module.category != dev/sober/module/Category.DONUT) goto L48;
        if (java/util/Set.of('Gamble', 'PanicPay', 'AutoShop', 'RtpMethod', 'RelogMethod', 'HomeReset', 'KeyHomesetter', 'AuctionSniper', 'AutoSell', 'AutoReconnect').contains(module.getClass().getSimpleName()) != 0) goto L52;
          L48:
        goto L53;
          L52:
          L53:
        return 0;
    }
    
    static void add(Module module) {
            // stack=4 locals=5 len=55
        dusk/bridge/Addons.items.add(module);
        dev/sober/SoberClient.MODULES.add(module);
        module.setKey(java/lang/Integer.parseInt(dusk/bridge/Addons.p.getProperty([lambda: makeConcatWithConstants(dusk/bridge/Addons.id(module))], [lambda: makeConcatWithConstants(module.getKey())])));
        goto L52;
        o1 = <stack-empty>;
          L52:
        o1 = module.getSettings().iterator();
          L62:
        if (o1.hasNext() == 0) goto L137;
        o2 = ((dev/sober/setting/Setting) o1.next());
        o3 = [lambda: makeConcatWithConstants(dusk/bridge/Addons.id(module), o2.name)];
        if (dusk/bridge/Addons.secret(o2.name) != 0) goto L134;
        if (dusk/bridge/Addons.p.containsKey(o3) == 0) goto L134;
        o2.load(com/google/gson/JsonParser.parseString(dusk/bridge/Addons.p.getProperty(o3)));
        goto L134;
        o4 = <stack-empty>;
          L134:
        goto L62;
          L137:
        return;
    }
    
     void onInitializeClient() {
            // stack=2 locals=4 len=201
        dusk/bridge/Addons.file = net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-donut-movement.properties');
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.exists(0, new array) == 0) goto L91;
        /* new java/nio/file/OpenOption[] */
        o1 = java/nio/file/Files.newInputStream(0, new array);
        dusk/bridge/Addons.p.load(o1);
        if (o1 == null) goto L80;
        o1.close();
        goto L80;
        o2 = dusk/bridge/Addons.file;
        if (o1 == null) goto L78;
        o1.close();
        goto L78;
        o3 = dusk/bridge/Addons.file;
        o2.addSuppressed(o3);
          L78:
        throw o2;
          L80:
        goto L91;
        o1 = <stack-empty>;
        java/lang/System.err.println(o1);
          L91:
        new dev/sober/modules/AuctionSniper();
        dusk/bridge/Addons.add(new dev/sober/modules/AuctionSniper());
        new dev/sober/modules/AutoSell();
        dusk/bridge/Addons.add(new dev/sober/modules/AutoSell());
        new dev/sober/modules/AutoShop();
        dusk/bridge/Addons.add(new dev/sober/modules/AutoShop());
        new dev/sober/modules/RtpMethod();
        dusk/bridge/Addons.add(new dev/sober/modules/RtpMethod());
        new dev/sober/modules/RelogMethod();
        dusk/bridge/Addons.add(new dev/sober/modules/RelogMethod());
        new dev/sober/modules/AutoReconnect();
        dusk/bridge/Addons.add(new dev/sober/modules/AutoReconnect());
        new dev/sober/modules/AutoLog();
        dusk/bridge/Addons.add(new dev/sober/modules/AutoLog());
        new dev/sober/modules/FakeStats();
        dusk/bridge/Addons.add(new dev/sober/modules/FakeStats());
        new dev/sober/modules/FakePay();
        dusk/bridge/Addons.add(new dev/sober/modules/FakePay());
        new dev/sober/modules/StaffLive();
        dusk/bridge/Addons.add(new dev/sober/modules/StaffLive());
        new dev/sober/modules/Gamble();
        dusk/bridge/Addons.add(new dev/sober/modules/Gamble());
        new dev/sober/modules/NetheriteFinder();
        dusk/bridge/Addons.add(new dev/sober/modules/NetheriteFinder());
        new dev/sober/modules/PanicPay();
        dusk/bridge/Addons.add(new dev/sober/modules/PanicPay());
        new dev/sober/modules/HomeReset();
        dusk/bridge/Addons.add(new dev/sober/modules/HomeReset());
        new dev/sober/modules/KeyHomesetter();
        dusk/bridge/Addons.add(new dev/sober/modules/KeyHomesetter());
        new dev/sober/modules/FlySpeed();
        dusk/bridge/Addons.add(new dev/sober/modules/FlySpeed());
        new dev/sober/modules/Boatfly();
        dusk/bridge/Addons.add(new dev/sober/modules/Boatfly());
        new dev/sober/modules/Fly();
        dusk/bridge/Addons.add(new dev/sober/modules/Fly());
        new dev/sober/modules/Speed();
        dusk/bridge/Addons.add(new dev/sober/modules/Speed());
        new dev/sober/modules/Sprint();
        dusk/bridge/Addons.add(new dev/sober/modules/Sprint());
        new dev/sober/modules/Jesus();
        dusk/bridge/Addons.add(new dev/sober/modules/Jesus());
        new dev/sober/modules/Spider();
        dusk/bridge/Addons.add(new dev/sober/modules/Spider());
        new dev/sober/modules/ElytraFly();
        dusk/bridge/Addons.add(new dev/sober/modules/ElytraFly());
        new dev/sober/modules/ElytraSwap();
        dusk/bridge/Addons.add(new dev/sober/modules/ElytraSwap());
        new dev/sober/modules/BoatNoclip();
        dusk/bridge/Addons.add(new dev/sober/modules/BoatNoclip());
        new dev/sober/modules/EntityControl();
        dusk/bridge/Addons.add(new dev/sober/modules/EntityControl());
        new dev/sober/modules/EntitySpeed();
        dusk/bridge/Addons.add(new dev/sober/modules/EntitySpeed());
        new dev/sober/modules/AutoWalk();
        dusk/bridge/Addons.add(new dev/sober/modules/AutoWalk());
        new dev/sober/modules/AutoJump();
        dusk/bridge/Addons.add(new dev/sober/modules/AutoJump());
        new dev/sober/modules/ClickTp();
        dusk/bridge/Addons.add(new dev/sober/modules/ClickTp());
        new dev/sober/modules/Sneak();
        dusk/bridge/Addons.add(new dev/sober/modules/Sneak());
        new dev/sober/modules/NoJumpDelay();
        dusk/bridge/Addons.add(new dev/sober/modules/NoJumpDelay());
        new dev/sober/modules/TridentBoost();
        dusk/bridge/Addons.add(new dev/sober/modules/TridentBoost());
        new dev/sober/modules/KillAura();
        dusk/bridge/Addons.add(new dev/sober/modules/KillAura());
        new dev/sober/modules/Criticals();
        dusk/bridge/Addons.add(new dev/sober/modules/Criticals());
        new dev/sober/modules/Velocity();
        dusk/bridge/Addons.add(new dev/sober/modules/Velocity());
        new dev/sober/modules/NoFall();
        dusk/bridge/Addons.add(new dev/sober/modules/NoFall());
        new dev/sober/modules/Reach();
        dusk/bridge/Addons.add(new dev/sober/modules/Reach());
        new dev/sober/modules/SpeedMine();
        dusk/bridge/Addons.add(new dev/sober/modules/SpeedMine());
        new dev/sober/modules/AutoMine();
        dusk/bridge/Addons.add(new dev/sober/modules/AutoMine());
        return;
    }
    
    static void save() {
            // stack=3 locals=6 len=95
        new java/util/Properties();
        o0 = new java/util/Properties();
        o1 = dusk/bridge/Addons.items.iterator();
          L17:
        if (o1.hasNext() == 0) goto L138;
        o2 = ((dev/sober/module/Module) o1.next());
        o0.setProperty([lambda: makeConcatWithConstants(dusk/bridge/Addons.id(o2))], [lambda: makeConcatWithConstants(o2.getKey())]);
        o3 = o2.getSettings().iterator();
          L69:
        if (o3.hasNext() == 0) goto L135;
        o4 = ((dev/sober/setting/Setting) o3.next());
        if (dusk/bridge/Addons.secret(o4.name) != 0) goto L132;
        o0.setProperty([lambda: makeConcatWithConstants(dusk/bridge/Addons.id(o2), o4.name)], o4.save().toString());
        goto L132;
        o5 = <stack-empty>;
          L132:
        goto L69;
          L135:
        goto L17;
          L138:
        if (o0.equals(dusk/bridge/Addons.p) == 0) goto L149;
        return;
          L149:
        /* new java/nio/file/OpenOption[] */
        o1 = java/nio/file/Files.newOutputStream(0, new array);
        o0.store(o1, 'Donut and AC Off settings');
        dusk/bridge/Addons.p.clear();
        dusk/bridge/Addons.p.putAll(o0);
        if (o1 == null) goto L212;
        o1.close();
        goto L212;
        o2 = dusk/bridge/Addons.file;
        if (o1 == null) goto L210;
        o1.close();
        goto L210;
        o3 = <stack-empty>;
        o2.addSuppressed(o3);
          L210:
        throw o2;
          L212:
        goto L223;
        o1 = <stack-empty>;
        java/lang/System.err.println(o1);
          L223:
        return;
    }
    
    static void tick(class_310 class_310) {
            // stack=2 locals=5 len=111
        if (dusk/bridge/Addons.items.isEmpty() == 0) goto L12;
        return;
          L12:
        if (dusk/bridge/Addons.open == 0) goto L28;
        if (class_310.field_1755 != null) goto L28;
        dusk/bridge/Addons.save();
          L28:
        if (class_310.field_1755 == null) goto L39;
        goto L40;
          L39:
          L40:
        dusk/bridge/Addons.open = 0;
        if (class_310.field_1724 == null) goto L57;
        if (class_310.field_1687 != null) goto L118;
          L57:
        if (dusk/bridge/Addons.joined == 0) goto L117;
        o1 = dusk/bridge/Addons.items.iterator();
          L72:
        if (o1.hasNext() == 0) goto L105;
        o2 = ((dev/sober/module/Module) o1.next());
        if (o2.isActive() == 0) goto L102;
        o2.onGameLeft();
          L102:
        goto L72;
          L105:
        dusk/bridge/Addons.held.clear();
        dusk/bridge/Addons.joined = 0;
          L117:
        return;
          L118:
        dusk/bridge/Addons.joined = 1;
        new java/util/HashSet();
        o1 = new java/util/HashSet();
        o2 = dusk/bridge/Addons.items.iterator();
          L139:
        if (o2.hasNext() == 0) goto L261;
        o3 = ((dev/sober/module/Module) o2.next());
        i4 = o3.getKey();
        if (i4 < 32) goto L229;
        if (i4 > 348) goto L229;
        if (net/minecraft/class_3675.method_15987(class_310.method_22683(), i4) == 0) goto L229;
        o1.add(java/lang/Integer.valueOf(i4));
        if (dusk/bridge/Addons.open != 0) goto L229;
        if (dusk/bridge/Addons.held.contains(java/lang/Integer.valueOf(i4)) != 0) goto L229;
        o3.toggle();
          L229:
        if (o3.isActive() == 0) goto L240;
        o3.onTick();
          L240:
        goto L258;
        i4 = 1;
        o3.setEnabled(0);
        java/lang/System.err.println(i4);
          L258:
        goto L139;
          L261:
        dusk/bridge/Addons.held.clear();
        dusk/bridge/Addons.held.addAll(o1);
        return;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=13
        new java/util/ArrayList();
        dusk/bridge/Addons.items = new java/util/ArrayList();
        new java/util/HashSet();
        dusk/bridge/Addons.held = new java/util/HashSet();
        new java/util/Properties();
        dusk/bridge/Addons.p = new java/util/Properties();
        return;
    }
}
