// === dusk/cord/ClientWidgets   (dusk/cord/ClientWidgets.class)
final class ClientWidgets extends java/lang/Object implements net/fabricmc/api/ClientModInitializer {
    private static ClientWidgets active;
    private final Liquid liquid;
    private final Path config;
    private final Deque left;
    private final Deque right;
    private static long sample;
    private static long worldTime;
    private static int connection;
    private static double tps;
    private String regionLabel;
    private Set last;
    private Set staff;
    private String notice;
    private String live;
    private long expires;
    private int ticks;
    private class_1309 focus;
    private long focused;
    private int ax;
    private int ay;
    private int col;
    private boolean ready;
    private final ClientWidgets$Hud hud;
    private final ClientWidgets$Frames fps;
    private final ClientWidgets$Position coords;
    private final ClientWidgets$Clicks cps;
    private final ClientWidgets$Keyboard keyboard;
    private final ClientWidgets$Creamy creamy;
    private final List widgets;
    private static final class_2960 CAPS;
    private static final class_2960 GLOW;
    private static final class_2960 PRESSED;
    private static final Map assets;
    private ClientWidgets$Widget dragging;
    private int grabX;
    private int grabY;
    private final List hits;
    private int screenW;
    private int screenH;
    
     void <init>() {
            // stack=7 locals=1 len=92
        super();
        new dusk/cord/Liquid();
        this.liquid = new dusk/cord/Liquid();
        this.config = net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-widgets.properties');
        new java/util/ArrayDeque();
        this.left = new java/util/ArrayDeque();
        new java/util/ArrayDeque();
        this.right = new java/util/ArrayDeque();
        this.regionLabel = '';
        this.staff = java/util/Set.of();
        this.notice = '';
        this.live = '';
        new dusk/cord/ClientWidgets$Hud(this);
        this.hud = new dusk/cord/ClientWidgets$Hud(this);
        new dusk/cord/ClientWidgets$Frames(this);
        this.fps = new dusk/cord/ClientWidgets$Frames(this);
        new dusk/cord/ClientWidgets$Position(this);
        this.coords = new dusk/cord/ClientWidgets$Position(this);
        new dusk/cord/ClientWidgets$Clicks(this);
        this.cps = new dusk/cord/ClientWidgets$Clicks(this);
        new dusk/cord/ClientWidgets$Keyboard(this);
        this.keyboard = new dusk/cord/ClientWidgets$Keyboard(this);
        new dusk/cord/ClientWidgets$Creamy(this);
        this.creamy = new dusk/cord/ClientWidgets$Creamy(this);
        this.widgets = dusk/cord/ScHudInput.soundsOnly(this.hud, this.fps, this.coords, this.cps, this.keyboard, this.creamy);
        new java/util/ArrayList();
        this.hits = new java/util/ArrayList();
        return;
    }
    
    private List all() {
            // stack=3 locals=2 len=17
        new java/util/ArrayList(this.widgets);
        o1 = new java/util/ArrayList(this.widgets);
        this.hud.tiles.values();
        return o1;
    }
    
    static void timeSample(Object object, long long) {
            // stack=6 locals=10 len=60
        i3 = java/lang/System.identityHashCode(object);
        l4 = java/lang/System.nanoTime();
        d6 = (double) l4 - dusk/cord/ClientWidgets.sample * 1e-09;
        if (dusk/cord/ClientWidgets.connection != i3) goto L47;
        if (Double.compare(d6, 10.0) > 0) goto L47;
        // lcmp long <=> dusk/cord/ClientWidgets.worldTime
        if (cmp >= 0) goto L54;
          L47:
        dusk/cord/ClientWidgets.tps = 0.0;
        goto L110;
          L54:
        if (Double.compare(d6, 0.1) <= 0) goto L110;
        d8 = java/lang/Math.min(20.0, (double) long - dusk/cord/ClientWidgets.worldTime / d6);
        if (Double.compare(dusk/cord/ClientWidgets.tps, 0.0) != 0) goto L93;
        goto L107;
          L93:
          L107:
        dusk/cord/ClientWidgets.tps = dusk/cord/ClientWidgets.tps * 0.7 + d8 * 0.3;
          L110:
        dusk/cord/ClientWidgets.connection = i3;
        dusk/cord/ClientWidgets.sample = l4;
        dusk/cord/ClientWidgets.worldTime = long;
        return;
    }
    
    private void notifyHud(String s) {
            // stack=7 locals=2 len=47
        this.notice = s;
        this.expires = java/lang/System.nanoTime() + (long) ((java/lang/Integer) this.hud.duration.get()).intValue() * 1000000000;
        if (this.hud.yes('Sound') == 0) goto L132;
        switch (((dusk/cord/ClientWidgets$Tone) this.hud.tone.get()).ordinal()) {
          // (switch bodies unparsed)
        }
          L88:
        new java/lang/MatchException(null, null);
        throw new java/lang/MatchException(null, null);
          L98:
        goto L113;
          L104:
        goto L113;
          L110:
          L113:
        dusk/cord/ClientWidgets$ClickSound.Honey.play(((java/lang/Integer) this.hud.level.get()).intValue());
          L132:
        return;
    }
    
    private void update(class_310 class_310) {
            // stack=7 locals=7 len=432
        if (this.hud.isActive() == 0) goto L24;
        if (class_310.field_1724 == null) goto L24;
        if (class_310.field_1687 != null) goto L48;
          L24:
        this.last = null;
        this.focus = null;
        this.staff = java/util/Set.of();
        this.live = '';
        return;
          L48:
        if (this.hud.yes('Toggle island') == 0) goto L262;
        new java/util/LinkedHashSet();
        o2 = new java/util/LinkedHashSet();
        o3 = dev/sober/SoberClient.MODULES.all().iterator();
          L81:
        if (o3.hasNext() == 0) goto L124;
        o4 = ((dev/sober/module/Module) o3.next());
        if (o4.isActive() == 0) goto L121;
        o2.add(o4.name);
          L121:
        goto L81;
          L124:
        if (this.last == null) goto L254;
        if (this.last.equals(o2) != 0) goto L254;
        o3 = this.last.iterator();
          L154:
        if (o3.hasNext() == 0) goto L199;
        o4 = ((java/lang/String) o3.next());
        if (o2.contains(o4) != 0) goto L196;
        this.notifyHud([lambda: makeConcatWithConstants(o4)]);
          L196:
        goto L154;
          L199:
        o3 = o2.iterator();
          L206:
        if (o3.hasNext() == 0) goto L254;
        o4 = ((java/lang/String) o3.next());
        if (this.last.contains(o4) != 0) goto L251;
        this.notifyHud([lambda: makeConcatWithConstants(o4)]);
          L251:
        goto L206;
          L254:
        this.last = o2;
        goto L267;
          L262:
        this.last = null;
          L267:
        if (this.hud.yes('Target') == 0) goto L332;
        o3 = class_310.field_1692;
        if ((o3 instanceof net/minecraft/class_1309) == 0) goto L332;
        o2 = ((net/minecraft/class_1309) o3);
        if (this.hud.yes('Include mobs') != 0) goto L317;
        if ((o2 instanceof net/minecraft/class_1657) == 0) goto L332;
          L317:
        this.focus = o2;
        this.focused = java/lang/System.nanoTime();
        goto L397;
          L332:
        if (this.focus == null) goto L397;
        if (this.focus.method_31481() != 0) goto L392;
        if (this.focus.method_5805() == 0) goto L392;
        // lcmp java/lang/System.nanoTime() - this.focused <=> (long) ((java/lang/Integer) this.hud.linger.get()).intValue() * 1000000000
        if (cmp <= 0) goto L397;
          L392:
        this.focus = null;
          L397:
        this.ticks + 1.ticks = this.ticks + 1;
        if (this % 20 == 1) goto L416;
        return;
          L416:
        if (this.hud.yes('Region') == 0) goto L617;
        this.regionLabel = [lambda: makeConcatWithConstants(class_310.field_1724.method_31477() >> 9, class_310.field_1724.method_31479() >> 9)];
        if (class_310.method_1558() == null) goto L617;
        if (class_310.method_1558().field_3761.toLowerCase(java/util/Locale.ROOT).contains('donutsmp.net') == 0) goto L617;
        /* new java/lang/Class[] */
        new array[0] = java/lang/Double.TYPE;
        new array[1] = java/lang/Double.TYPE;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(class_310.field_1724.method_23317());
        new array[1] = java/lang/Double.valueOf(class_310.field_1724.method_23321());
        o2 = null.invoke(2, new array);
        if (o2 == null) goto L613;
        /* new java/lang/Class[] */
        /* new java/lang/Object[] */
        /* new java/lang/Class[] */
        /* new java/lang/Object[] */
        o2.getClass().regionLabel = [lambda: makeConcatWithConstants('number'.getMethod(0, new array), java/lang/String.valueOf(o2.invoke(0, new array)))];
          L613:
        goto L617;
        o2 = java/lang/String.valueOf(o2.invoke(0, new array));
          L617:
        if (this.hud.yes('Staff list') == 0) goto L795;
        if (class_310.method_1562() == null) goto L795;
        new java/util/TreeSet();
        o2 = new java/util/TreeSet();
        o3 = java/util/Arrays.asList(((java/lang/String) this.hud.names.get()).toLowerCase(java/util/Locale.ROOT).split('[, ]+'));
        o4 = class_310.method_1562().method_2880().iterator();
          L688:
        if (o4.hasNext() == 0) goto L749;
        o5 = ((net/minecraft/class_640) o4.next());
        o6 = o5.method_2966().name();
        if (o3.contains(o6.toLowerCase(java/util/Locale.ROOT)) == 0) goto L746;
        o2.add(o6);
          L746:
        goto L688;
          L749:
        if (this.hud.yes('Staff alerts') == 0) goto L790;
        if (o2.equals(this.staff) != 0) goto L790;
        this.notifyHud([lambda: makeConcatWithConstants(o2.size())]);
          L790:
        this.staff = o2;
          L795:
        if (this.hud.yes('Staff live') == 0) goto L1039;
        this.live = 'Off';
        o2 = dev/sober/SoberClient.MODULES.all().iterator();
          L827:
        if (o2.hasNext() == 0) goto L1039;
        o3 = ((dev/sober/module/Module) o2.next());
        if (o3.isActive() == 0) goto L1036;
        if (o3.getClass().getSimpleName().equals('StaffLive') == 0) goto L1036;
        new java/util/ArrayList();
        o4 = new java/util/ArrayList();
        /* new java/lang/Class[] */
        /* new java/lang/Object[] */
        o5 = ((java/util/List) o3.invoke(0, new array)).iterator();
          L910:
        if (o5.hasNext() == 0) goto L998;
        o6 = o5.next();
        /* new java/lang/Class[] */
        /* new java/lang/Object[] */
        if ('live'.getMethod(0, new array).equals(o6.invoke(0, new array)) == 0) goto L995;
        /* new java/lang/Class[] */
        /* new java/lang/Object[] */
        'name'.getMethod(0, new array).add(((java/lang/String) o6.invoke(0, new array)));
          L995:
        goto L910;
          L998:
        if (o4.isEmpty() == 0) goto L1013;
        goto L1021;
          L1013:
          L1021:
        'None'.live = java/lang/String.join(', ', o4);
        goto L1036;
        o4 = this;
        this.live = 'Unavailable';
          L1036:
        goto L827;
          L1039:
        return;
    }
    
    private void box(class_332 class_332, ClientWidgets$Widget clientWidgetsWidget, int int, int int2, boolean boolean, int int3, int int4) {
            // stack=10 locals=9 len=94
        f8 = java/lang/Math.min((float) clientWidgetsWidget.percent * 0.009999999776482582, java/lang/Math.min((float) class_332.method_51421() / (float) int, (float) class_332.method_51443() - 17.0 / (float) int2));
        if (Double.compare(clientWidgetsWidget.ry, 0.0) >= 0) goto L96;
        if (this.ay + java/lang/Math.round((float) int2 * f8) <= class_332.method_51443() - 17) goto L96;
        this.ax = this.ax + this.col + 5;
        this.ay = 5;
        this.col = 0;
          L96:
        this.place(class_332, clientWidgetsWidget, this.ax, this.ay, int, int2, boolean, int3, int4);
        if (Double.compare(clientWidgetsWidget.ry, 0.0) >= 0) goto L158;
        this.ay = this.ay + clientWidgetsWidget.height + 2;
        this.col = java/lang/Math.max(this.col, clientWidgetsWidget.width);
          L158:
        this.transform(class_332, clientWidgetsWidget);
        return;
    }
    
    private void backdrop(class_332 class_332, ClientWidgets$Widget clientWidgetsWidget, int int, int int2) {
            // stack=7 locals=6 len=60
        i5 = clientWidgetsWidget.alpha();
        this.liquid.draw(class_332, 0, int, int2, i5);
        class_332.method_25294(1, 0, int - 1, int2, i5 * 2 / 3 << 24 | 1055532);
        class_332.method_25294(2, 0, int - 2, 1, i5 << 24 | 14873855);
        class_332.method_25294(2, int2 - 1, int - 2, int2, i5 / 2 << 24 | 13166079);
        return;
    }
    
    private void extras(class_332 class_332, boolean boolean, int int, int int2, int int3) {
            // stack=8 locals=33 len=1023
        o6 = net/minecraft/class_310.method_1551();
        o7 = o6.field_1724;
        o8 = o6.field_1772;
        this.ax = 6;
        this.ay = int3;
        if (this.keyboard.isActive() == 0) goto L52;
        goto L54;
          L52:
          L54:
        this.keyboard.width.col = 96;
        o9 = this.hud.tiles.values().iterator();
          L76:
        if (o9.hasNext() == 0) goto L2569;
        o10 = ((dusk/cord/ClientWidgets$Widget) o9.next());
        if (o10.isActive() != 0) goto L147;
        if (o10.name.equals('Toggle island') == 0) goto L76;
        if (this.hud.yes('Staff alerts') == 0) goto L76;
        // lcmp java/lang/System.nanoTime() <=> this.expires
        if (cmp < 0) goto L147;
        goto L76;
          L147:
        new java/util/ArrayList();
        o11 = new java/util/ArrayList();
        o12 = o10.name;
        i13 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o12.equals('Info line') == 0) goto L509;
        i13 = 0;
        goto L509;
        if (o12.equals('Speed') == 0) goto L509;
        i13 = 1;
        goto L509;
        if (o12.equals('TPS') == 0) goto L509;
        i13 = 2;
        goto L509;
        if (o12.equals('Region') == 0) goto L509;
        i13 = 3;
        goto L509;
        if (o12.equals('Staff list') == 0) goto L509;
        i13 = 4;
        goto L509;
        if (o12.equals('Staff live') == 0) goto L509;
        i13 = 5;
        goto L509;
        if (o12.equals('Toggle island') == 0) goto L509;
        i13 = 6;
        goto L509;
        if (o12.equals('Hotkeys') == 0) goto L509;
        i13 = 7;
        goto L509;
        if (o12.equals('Target') == 0) goto L509;
        i13 = 8;
        goto L509;
        if (o12.equals('Armor') == 0) goto L509;
        i13 = 9;
        goto L509;
        if (o12.equals('Inventory') == 0) goto L509;
        i13 = 10;
        goto L509;
        if (o12.equals('Keystrokes') == 0) goto L509;
        i13 = 11;
        goto L509;
        if (o12.equals('Radar') == 0) goto L509;
        i13 = 12;
          L509:
        switch (i13) {
          // (switch bodies unparsed)
        }
          L576:
        new java/util/ArrayList();
        o14 = new java/util/ArrayList();
        if (this.hud.yes('Ping') == 0) goto L644;
        if (o6.method_1562() == null) goto L644;
        o15 = o6.method_1562().method_2871(o7.method_5667());
        if (o15 == null) goto L644;
        o14.add([lambda: makeConcatWithConstants(o15.method_2959())]);
          L644:
        if (this.hud.yes('Server') == 0) goto L687;
        if (o6.method_1558() != null) goto L673;
        goto L681;
          L673:
          L681:
        'Local'.add(o6.method_1558().field_3761);
          L687:
        if (this.hud.yes('Clock') == 0) goto L719;
        o14.add(java/time/LocalTime.now().toString().substring(0, 5));
          L719:
        if (o14.isEmpty() == 0) goto L733;
        if (boolean == 0) goto L771;
          L733:
        if (o14.isEmpty() == 0) goto L754;
        goto L762;
          L754:
          L762:
        this.add(''.measure('Info', java/lang/String.join('  /  ', o14)));
          L771:
        goto L2412;
          L774:
        o11.add(this.measure('BPS', java/lang/String.valueOf((double) java/lang/Math.round(o7.method_18798().method_37267() * 200.0) / 10.0)));
        goto L2412;
          L815:
        // lcmp java/lang/System.nanoTime() - dusk/cord/ClientWidgets.sample <=> 6000000000
        if (cmp > 0) goto L843;
        if (Double.compare(dusk/cord/ClientWidgets.tps, 0.0) != 0) goto L849;
          L843:
        goto L867;
          L849:
          L867:
        this.add('TPS'.measure('--', java/lang/String.valueOf((double) java/lang/Math.round(dusk/cord/ClientWidgets.tps * 10.0) / 10.0)));
        goto L2412;
          L879:
        o11.add(this.measure('Region', this.regionLabel));
        goto L2412;
          L901:
        o11.add(this.measure('Staff', [lambda: makeConcatWithConstants(this.staff.size())]));
        this.staff.stream().limit((long) ((java/lang/Integer) this.hud.staffLimit.get()).intValue()).forEach([lambda: accept(this, o11)]);
        goto L2412;
          L977:
        o11.add(this.measure('Live', this.live));
        goto L2412;
          L999:
        if (boolean != 0) goto L1014;
        // lcmp java/lang/System.nanoTime() <=> this.expires
        if (cmp >= 0) goto L2412;
          L1014:
        if (boolean == 0) goto L1029;
        goto L1033;
          L1029:
          L1033:
        this.add(''.measure('Module updates', this.notice));
        goto L2412;
          L1045:
        o14 = dev/sober/SoberClient.MODULES.all().iterator();
          L1058:
        if (o14.hasNext() == 0) goto L1148;
        o15 = ((dev/sober/module/Module) o14.next());
        if (o15.isActive() == 0) goto L1145;
        if (o15.getKey() < 32) goto L1145;
        if (o15.getKey() > 348) goto L1145;
        o11.add(this.measure(o15.name, net/minecraft/class_3675$class_307.field_1668.method_1447(o15.getKey()).method_27445().getString()));
          L1145:
        goto L1058;
          L1148:
        if (o11.isEmpty() == 0) goto L2412;
        if (boolean == 0) goto L2412;
        o11.add(this.measure('Hotkeys', '-'));
        goto L2412;
          L1183:
        if (this.focus != null) goto L1194;
        if (boolean == 0) goto L2412;
          L1194:
        if (this.focus != null) goto L1206;
        goto L1210;
          L1206:
          L1210:
        o14 = this.focus;
        o11.add(this.measure(o8.method_27523(o14.method_5477().getString(), 105), [lambda: makeConcatWithConstants(java/lang/Math.round(o14.method_6032()), java/lang/Math.round(o14.method_6063()))]));
        goto L2412;
          L1265:
        o14 = o10.name.equals('Armor');
        if (o14 == 0) goto L1288;
        goto L1291;
          L1288:
          L1291:
        o15 = 166;
        if (o14 == 0) goto L1303;
        goto L1305;
          L1303:
          L1305:
        i16 = 58;
        this.box(class_332, o10, o15, i16, boolean, int, int2);
        this.backdrop(class_332, o10, o15, i16);
        o17 = java/util/List.of(net/minecraft/class_1304.field_6169, net/minecraft/class_1304.field_6174, net/minecraft/class_1304.field_6172, net/minecraft/class_1304.field_6166);
        i18 = 0;
          L1353:
        if (o14 == 0) goto L1364;
        goto L1366;
          L1364:
          L1366:
        if (4 >= 27) goto L1511;
        if (o14 == 0) goto L1394;
        goto L1407;
          L1394:
          L1407:
        o19 = o7.method_31548().method_5438(i18 + 9);
        i20 = 3 + i18 % 9 * 18;
        i21 = 3 + i18 / 9 * 18;
        if (this.hud.yes('Empty slots') != 0) goto L1454;
        if (o19.method_7960() != 0) goto L1475;
          L1454:
        class_332.method_25294(i20, i21, i20 + 16, i21 + 16, 654311423);
          L1475:
        if (o19.method_7960() != 0) goto L1505;
        class_332.method_51427(o19, i20, i21);
        class_332.method_51431(o8, o19, i20, i21);
          L1505:
        i18 += 1;
        goto L1353;
          L1511:
        class_332.method_51448().popMatrix();
        goto L2412;
          L1522:
        this.box(class_332, o10, 58, 40, boolean, int, int2);
        o14 = 0;
        o15 = java/util/List.of(o6.field_1690.field_1894, o6.field_1690.field_1913, o6.field_1690.field_1881, o6.field_1690.field_1849).iterator();
          L1582:
        if (o15.hasNext() == 0) goto L1790;
        i16 = ((net/minecraft/class_304) o15.next());
        if (o14 != 0) goto L1614;
        goto L1623;
          L1614:
          L1623:
        o17 = 1 + 19 * o14 - 1;
        if (o14 != 0) goto L1634;
        goto L1636;
          L1634:
          L1636:
        i18 = 20;
        o14 += 1;
        if (boolean != 0) goto L1657;
        if (i16.method_1434() == 0) goto L1657;
        goto L1658;
          L1657:
          L1658:
        o19 = 0;
        if (o19 != 0) goto L1678;
        if (this.hud.yes('Key background') == 0) goto L1719;
          L1678:
        if (o19 == 0) goto L1704;
        goto L1716;
          L1704:
          L1716:
        o17.method_25294(i18, o17 + 18, i18 + 18, -83886081, o10.alpha() << 24 | 1647416);
          L1719:
        i20 = o8.method_27523(i16.method_16007().getString(), 16);
        if (o19 == 0) goto L1773;
        goto L1774;
          L1773:
          L1774:
        if (o19 != 0) goto L1783;
        goto L1784;
          L1783:
          L1784:
        i20.method_51433(o17 + 9 - o8.method_1727(i20) / 2, i18 + 5, -15260872, 1, 1, 0);
        goto L1582;
          L1790:
        class_332.method_51448().popMatrix();
        goto L2412;
          L1801:
        this.box(class_332, o10, 96, 96, boolean, int, int2);
        if (this.hud.yes('Radar glass') == 0) goto L1840;
        this.backdrop(class_332, o10, 96, 96);
          L1840:
        o14 = (double) ((java/lang/Integer) this.hud.range.get()).intValue();
        if (this.hud.yes('Rotate') == 0) goto L1888;
        goto L1889;
          L1888:
          L1889:
        i16 = 0.0;
        i18 = java/lang/Math.cos(i16);
        i20 = java/lang/Math.sin(i16);
        if (this.hud.yes('Chunk grid') == 0) goto L2142;
        d22 = 720.0 / o14;
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate(48.0, 48.0);
        class_332.method_51448().rotate((float) i16);
        i24 = 0;
          L1962:
        if (i24 >= 2) goto L2134;
        if (i24 != 0) goto L1981;
        goto L1986;
          L1981:
          L1986:
        d25 = o7.method_23321();
        d27 = java/lang/Math.floor(d25 / 16.0) * 16.0 - d25 * 45.0 / o14;
        d29 = d27 - java/lang/Math.ceil(44.0 / d22) * d22;
          L2030:
        if (Double.compare(d29, 44.0) > 0) goto L2128;
        if (Double.compare(d29, -44.0) >= 0) goto L2051;
        goto L2118;
          L2051:
        i31 = (int) java/lang/Math.sqrt(1936.0 - d29 * d29);
        i32 = (int) java/lang/Math.round(d29);
        if (i24 != 0) goto L2100;
        class_332.method_25294(i32, (-i31), i32 + 1, i31, 838860799);
        goto L2118;
          L2100:
        class_332.method_25294((-i31), i32, i31, i32 + 1, 838860799);
          L2118:
        d29 = d29 + d22;
        goto L2030;
          L2128:
        i24 += 1;
        goto L1962;
          L2134:
        class_332.method_51448().popMatrix();
          L2142:
        d22 = o6.field_1687.method_18112().iterator();
          L2157:
        if (d22.hasNext() == 0) goto L2391;
        o23 = ((net/minecraft/class_1297) d22.next());
        i24 = (o23 instanceof net/minecraft/class_1657);
        if (o23 == o7) goto L2157;
        if (o23.method_5805() == 0) goto L2157;
        if (o23.method_5756(o7) != 0) goto L2157;
        if (i24 == 0) goto L2232;
        if (this.hud.yes('Players') == 0) goto L2157;
        goto L2256;
          L2232:
        if (this.hud.yes('Mobs') == 0) goto L2157;
        if ((o23 instanceof net/minecraft/class_1308) != 0) goto L2256;
        goto L2157;
          L2256:
        d25 = o23.method_23317() - o7.method_23317() * 45.0 / o14;
        d27 = o23.method_23321() - o7.method_23321() * 45.0 / o14;
        d29 = (int) java/lang/Math.round(d25 * i18 - d27 * i20);
        i30 = (int) java/lang/Math.round(d25 * i20 + d27 * i18);
        if (java/lang/Math.abs(d29) > 45) goto L2388;
        if (java/lang/Math.abs(i30) > 45) goto L2388;
        if (i24 == 0) goto L2382;
        goto L2385;
          L2382:
          L2385:
        47 + d29.method_25294(47 + i30, 50 + d29, 50 + i30, -8590593, -16779);
          L2388:
        goto L2157;
          L2391:
        class_332.method_25294(46, 46, 51, 51, 1);
        class_332.method_51448().popMatrix();
          L2412:
        if (o11.isEmpty() != 0) goto L2566;
        o12 = 0;
        i13 = 0;
        o14 = o11.iterator();
          L2437:
        if (o14.hasNext() == 0) goto L2484;
        o15 = ((dusk/cord/ClientWidgets$Row) o14.next());
        o12 = java/lang/Math.max(o12, o15.width);
        i13 = i13 + o15.height;
        goto L2437;
          L2484:
        this.box(class_332, o10, o12, i13, boolean, int, int2);
        o14 = 0;
        o15 = o11.iterator();
          L2511:
        if (o15.hasNext() == 0) goto L2558;
        i16 = ((dusk/cord/ClientWidgets$Row) o15.next());
        this.panel(class_332, o10, 0, o14, i16);
        o14 = o14 + i16.height;
        goto L2511;
          L2558:
        class_332.method_51448().popMatrix();
          L2566:
        goto L76;
          L2569:
        return;
    }
    
     void onInitializeClient() {
            // stack=5 locals=6 len=245
        this.hud.setup();
        o1 = this.widgets.iterator();
          L17:
        if (o1.hasNext() == 0) goto L46;
        o2 = ((dusk/cord/ClientWidgets$Widget) o1.next());
        dev/sober/SoberClient.MODULES.add(o2);
        goto L17;
          L46:
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.isRegularFile(0, new array) == 0) goto L561;
        /* new java/nio/file/OpenOption[] */
        o1 = java/nio/file/Files.newInputStream(0, new array);
        new java/util/Properties();
        o2 = new java/util/Properties();
        o2.load(o1);
        o3 = this.all().iterator();
          L95:
        if (o3.hasNext() == 0) goto L258;
        o4 = ((dusk/cord/ClientWidgets$Widget) o3.next());
        o4.setEnabledSilently(java/lang/Boolean.parseBoolean(o2.getProperty(o4.name)));
        o4.percent = java/lang/Math.clamp((long) java/lang/Integer.parseInt(o2.getProperty([lambda: makeConcatWithConstants(o4.name)], '100')), 20, 250);
        if (o4.opacity == null) goto L205;
        o4.opacity.set(java/lang/Integer.valueOf(java/lang/Integer.parseInt(o2.getProperty([lambda: makeConcatWithConstants(o4.name)], '100'))));
          L205:
        o4.rx = java/lang/Double.parseDouble(o2.getProperty([lambda: makeConcatWithConstants(o4.name)], '-1'));
        o4.ry = java/lang/Double.parseDouble(o2.getProperty([lambda: makeConcatWithConstants(o4.name)], '-1'));
        goto L95;
          L258:
        o3 = this.hud.getSettings().iterator();
          L271:
        if (o3.hasNext() == 0) goto L338;
        o4 = ((dev/sober/setting/Setting) o3.next());
        if (o2.containsKey([lambda: makeConcatWithConstants(o4.name)]) == 0) goto L335;
        o4.load(com/google/gson/JsonParser.parseString(o2.getProperty([lambda: makeConcatWithConstants(o4.name)])));
        goto L335;
        o5 = this.config;
          L335:
        goto L271;
          L338:
        this.hud.refract.set(java/lang/Boolean.valueOf(java/lang/Boolean.parseBoolean(o2.getProperty('liquid', 'true'))));
        this.hud.glass.set(java/lang/Integer.valueOf(java/lang/Integer.parseInt(o2.getProperty('allGlass', '55'))));
        this.hud.style.set(dusk/cord/ClientWidgets$Style.valueOf(o2.getProperty('glass', 'Night')));
        this.creamy.keys.set(dusk/cord/ClientWidgets$ClickSound.valueOf(o2.getProperty('keySound', 'Honey')));
        this.creamy.buttons.set(dusk/cord/ClientWidgets$ClickSound.valueOf(o2.getProperty('mouseSound', 'Mouse')));
        this.creamy.mouseVolume.set(java/lang/Integer.valueOf(java/lang/Integer.parseInt(o2.getProperty('mouseVolume', '35'))));
        this.creamy.volume.set(java/lang/Integer.valueOf(java/lang/Integer.parseInt(o2.getProperty('volume', '35'))));
        if (o1 == null) goto L542;
        o1.close();
        goto L542;
        o2 = this.config;
        if (o1 == null) goto L540;
        o1.close();
        goto L540;
        o3 = <stack-empty>;
        o2.addSuppressed(o3);
          L540:
        throw o2;
          L542:
        goto L561;
        o1 = <stack-empty>;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o1))]);
          L561:
        this.ready = 1;
        dusk/cord/ClientWidgets.active = this;
        net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientLifecycleEvents.CLIENT_STOPPING.register([lambda: onClientStopping(this)]);
        net/fabricmc/fabric/api/client/rendering/v1/world/WorldRenderEvents.END_MAIN.register([lambda: endMain(this)]);
        net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents.END_CLIENT_TICK.register([lambda: onEndTick(this)]);
        net/fabricmc/fabric/api/client/rendering/v1/hud/HudElementRegistry.addLast(net/minecraft/class_2960.method_60655('sobercord', 'widgets'), [lambda: render(this)]);
        return;
    }
    
    private void save() {
            // stack=4 locals=5 len=196
        if (this.ready != 0) goto L8;
        return;
          L8:
        new java/util/Properties();
        o1 = new java/util/Properties();
        o2 = this.all().iterator();
          L26:
        if (o2.hasNext() == 0) goto L161;
        o3 = ((dusk/cord/ClientWidgets$Widget) o2.next());
        o1.setProperty(o3.name, java/lang/String.valueOf(o3.isActive()));
        o1.setProperty([lambda: makeConcatWithConstants(o3.name)], java/lang/Integer.toString(o3.percent));
        if (o3.opacity == null) goto L116;
        o1.setProperty([lambda: makeConcatWithConstants(o3.name)], ((java/lang/Integer) o3.opacity.get()).toString());
          L116:
        o1.setProperty([lambda: makeConcatWithConstants(o3.name)], java/lang/Double.toString(o3.rx));
        o1.setProperty([lambda: makeConcatWithConstants(o3.name)], java/lang/Double.toString(o3.ry));
        goto L26;
          L161:
        o2 = this.hud.getSettings().iterator();
          L174:
        if (o2.hasNext() == 0) goto L217;
        o3 = ((dev/sober/setting/Setting) o2.next());
        o1.setProperty([lambda: makeConcatWithConstants(o3.name)], o3.save().toString());
        goto L174;
          L217:
        o1.setProperty('liquid', ((java/lang/Boolean) this.hud.refract.get()).toString());
        o1.setProperty('allGlass', ((java/lang/Integer) this.hud.glass.get()).toString());
        o1.setProperty('glass', ((dusk/cord/ClientWidgets$Style) this.hud.style.get()).name());
        o1.setProperty('keySound', ((dusk/cord/ClientWidgets$ClickSound) this.creamy.keys.get()).name());
        o1.setProperty('mouseSound', ((dusk/cord/ClientWidgets$ClickSound) this.creamy.buttons.get()).name());
        o1.setProperty('mouseVolume', ((java/lang/Integer) this.creamy.mouseVolume.get()).toString());
        o1.setProperty('volume', ((java/lang/Integer) this.creamy.volume.get()).toString());
        /* new java/nio/file/OpenOption[] */
        o2 = java/nio/file/Files.newOutputStream(0, new array);
        o1.store(o2, 'Sober Client');
        if (o2 == null) goto L438;
        o2.close();
        goto L438;
        o3 = this.config;
        if (o2 == null) goto L436;
        o2.close();
        goto L436;
        o4 = <stack-empty>;
        o3.addSuppressed(o4);
          L436:
        throw o3;
          L438:
        goto L457;
        o2 = <stack-empty>;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o2))]);
          L457:
        return;
    }
    
    private static boolean playing(class_310 class_310) {
            // stack=1 locals=1 len=19
        if (class_310.field_1724 == null) goto L39;
        if (class_310.field_1687 == null) goto L39;
        if (class_310.field_1755 != null) goto L39;
        if (class_310.method_1569() == 0) goto L39;
        if (class_310.method_1493() != 0) goto L39;
        goto L40;
          L39:
          L40:
        return 0;
    }
    
    private void clear() {
            // stack=1 locals=1 len=7
        this.left.clear();
        this.right.clear();
        return;
    }
    
    private void trim(long long) {
            // stack=4 locals=3 len=39
          L0:
        if (this.left.isEmpty() != 0) goto L49;
        // lcmp long - ((java/lang/Long) this.left.peekFirst()).longValue() <=> 1000000000
        if (cmp < 0) goto L49;
        this.left.removeFirst();
        goto L0;
          L49:
        if (this.right.isEmpty() != 0) goto L98;
        // lcmp long - ((java/lang/Long) this.right.peekFirst()).longValue() <=> 1000000000
        if (cmp < 0) goto L98;
        this.right.removeFirst();
        goto L49;
          L98:
        return;
    }
    
    static void mouse(long long, int int, class_11910 class_11910) {
            // stack=4 locals=6 len=66
        o4 = dusk/cord/ClientWidgets.active;
        if (o4 == null) goto L15;
        if (int == 1) goto L16;
          L15:
        return;
          L16:
        o5 = net/minecraft/class_310.method_1551();
        if (dusk/cord/ClientWidgets.playing(o5) == 0) goto L42;
        // lcmp long <=> o5.method_22683().method_4490()
        if (cmp == 0) goto L43;
          L42:
        return;
          L43:
        if (o4.creamy.isActive() == 0) goto L103;
        if (class_11910.comp_4801() < 0) goto L103;
        if (class_11910.comp_4801() > 2) goto L103;
        ((dusk/cord/ClientWidgets$ClickSound) o4.creamy.buttons.get()).play(((java/lang/Integer) o4.creamy.mouseVolume.get()).intValue());
          L103:
        if (o4.cps.isActive() != 0) goto L115;
        return;
          L115:
        if (class_11910.comp_4801() != 0) goto L138;
        o4.left.addLast(java/lang/Long.valueOf(java/lang/System.nanoTime()));
          L138:
        if (class_11910.comp_4801() != 1) goto L162;
        o4.right.addLast(java/lang/Long.valueOf(java/lang/System.nanoTime()));
          L162:
        return;
    }
    
    static void keyboard(long long, int int, class_11908 class_11908) {
            // stack=4 locals=6 len=50
        o4 = dusk/cord/ClientWidgets.active;
        if (o4 == null) goto L15;
        if (int != 2) goto L16;
          L15:
        return;
          L16:
        o5 = net/minecraft/class_310.method_1551();
        // lcmp long <=> o5.method_22683().method_4490()
        if (cmp == 0) goto L35;
        return;
          L35:
        if (dusk/cord/ClientWidgets.playing(o5) == 0) goto L55;
        if (int != 1) goto L55;
        if (class_11908.comp_4795() >= 0) goto L56;
          L55:
        return;
          L56:
        if (o4.creamy.isActive() == 0) goto L125;
        if (dev/sober/SoberClient.MODULES.all().stream().noneMatch([lambda: test()]) == 0) goto L125;
        ((dusk/cord/ClientWidgets$ClickSound) o4.creamy.keys.get()).play(((java/lang/Integer) o4.creamy.volume.get()).intValue());
          L125:
        return;
    }
    
    private static class_2960 texture(String s) {
            // stack=2 locals=1 len=5
        return net/minecraft/class_2960.method_60655('sobercord', [lambda: makeConcatWithConstants(s)]);
    }
    
    private class_2960 skin(int int) {
            // stack=3 locals=3 len=19
        if (this.hud.style.get() != dusk/cord/ClientWidgets$Style.Pearl) goto L21;
        goto L22;
          L21:
          L22:
        i2 = int;
        return ((net/minecraft/class_2960) dusk/cord/ClientWidgets.assets.computeIfAbsent(java/lang/Integer.valueOf(i2), [lambda: apply(int)]));
    }
    
    private void finishDrag() {
            // stack=2 locals=1 len=9
        if (this.dragging == null) goto L16;
        this.dragging = null;
        this.save();
          L16:
        return;
    }
    
    static boolean scroll(int int, int int2, double double) {
            // stack=7 locals=9 len=106
        if (dusk/cord/ClientWidgets.active == null) goto L21;
        if (dusk/cord/ClientWidgets.active.dragging != null) goto L21;
        if (Double.compare(double, 0.0) != 0) goto L23;
          L21:
        return 0;
          L23:
        i4 = dusk/cord/ClientWidgets.active.hits.size() - 1;
          L38:
        if (i4 < 0) goto L235;
        o5 = ((dusk/cord/ClientWidgets$Widget) dusk/cord/ClientWidgets.active.hits.get(i4));
        if (o5.isActive() == 0) goto L229;
        if (o5.contains(int, int2) != 0) goto L82;
        goto L229;
          L82:
        if (Double.compare(double, 0.0) <= 0) goto L98;
        goto L120;
          L98:
          L120:
        i6 = java/lang/Math.clamp((long) java/lang/Math.min(o5.percent, java/lang/Math.round(o5.scale * 100.0)) - 5, 20, 250);
        if (i6 == o5.percent) goto L227;
        d7 = (double) i6 / 100.0 * (double) o5.scale;
        o5.rx = dusk/cord/ClientWidgets.anchor(int, o5.x, o5.width, dusk/cord/ClientWidgets.active.screenW, d7);
        o5.ry = dusk/cord/ClientWidgets.anchor(int2, o5.y, o5.height, dusk/cord/ClientWidgets.active.screenH - 17, d7);
        o5.percent = i6;
        dusk/cord/ClientWidgets.active.save();
          L227:
        return 1;
          L229:
        i4 += 255;
        goto L38;
          L235:
        return 0;
    }
    
    private static double anchor(int int, int int2, int int3, int int4, double double) {
            // stack=10 locals=6 len=23
        return java/lang/Math.clamp((double) int - (double) int - int2 * double / java/lang/Math.max(1.0, (double) int4 - (double) int3 * double), 0.0, 1.0);
    }
    
    static boolean grab(int int, int int2) {
            // stack=3 locals=4 len=47
        if (dusk/cord/ClientWidgets.active != null) goto L8;
        return 0;
          L8:
        i2 = dusk/cord/ClientWidgets.active.hits.size() - 1;
          L22:
        if (i2 < 0) goto L97;
        o3 = ((dusk/cord/ClientWidgets$Widget) dusk/cord/ClientWidgets.active.hits.get(i2));
        if (o3.isActive() == 0) goto L91;
        if (o3.contains(int, int2) == 0) goto L91;
        dusk/cord/ClientWidgets.active.dragging = o3;
        dusk/cord/ClientWidgets.active.grabX = int - o3.x;
        dusk/cord/ClientWidgets.active.grabY = int2 - o3.y;
        return 1;
          L91:
        i2 += 255;
        goto L22;
          L97:
        return 0;
    }
    
    static void editor(class_332 class_332, int int, int int2) {
            // stack=5 locals=4 len=49
        if (dusk/cord/ClientWidgets.active != null) goto L7;
        return;
          L7:
        if (dusk/cord/ClientWidgets.active.hud.isActive() == 0) goto L52;
        if (dusk/cord/ClientWidgets.active.hud.yes('Chat editing') != 0) goto L52;
        dusk/cord/ClientWidgets.active.hits.clear();
        dusk/cord/ClientWidgets.active.finishDrag();
        return;
          L52:
        o3 = net/minecraft/class_310.method_1551();
        if (o3.field_1724 == null) goto L73;
        if (o3.field_1690.field_1842 == 0) goto L91;
          L73:
        dusk/cord/ClientWidgets.active.hits.clear();
        dusk/cord/ClientWidgets.active.finishDrag();
        return;
          L91:
        dusk/cord/ClientWidgets.active.layout(class_332, 1, int, int2);
        if (org/lwjgl/glfw/GLFW.glfwGetMouseButton(o3.method_22683().method_4490(), 0) == 1) goto L122;
        dusk/cord/ClientWidgets.active.finishDrag();
          L122:
        return;
    }
    
    private void place(class_332 class_332, ClientWidgets$Widget clientWidgetsWidget, int int, int int2, int int3, int int4, boolean boolean, int int5, int int6) {
            // stack=7 locals=12 len=227
        clientWidgetsWidget.scale = java/lang/Math.min((float) clientWidgetsWidget.percent * 0.009999999776482582, java/lang/Math.min((float) class_332.method_51421() / (float) int3, (float) class_332.method_51443() - 17.0 / (float) int4));
        int3 = java/lang/Math.round((float) int3 * clientWidgetsWidget.scale);
        int4 = java/lang/Math.round((float) int4 * clientWidgetsWidget.scale);
        i10 = java/lang/Math.max(0, class_332.method_51421() - int3);
        i11 = java/lang/Math.max(0, class_332.method_51443() - int4 - 17);
        if (boolean == 0) goto L294;
        if (this.dragging != clientWidgetsWidget) goto L294;
        if (this.hud.isActive() == 0) goto L244;
        if (this.hud.yes('Snap edges') == 0) goto L244;
        if (java/lang/Math.abs(int5 - this.grabX - 6) >= 5) goto L158;
        int5 = this.grabX + 6;
          L158:
        if (java/lang/Math.abs(int6 - this.grabY - 5) >= 5) goto L182;
        int6 = this.grabY + 5;
          L182:
        if (java/lang/Math.abs(int5 - this.grabX - i10 + 6) >= 5) goto L214;
        int5 = this.grabX + i10 - 6;
          L214:
        if (java/lang/Math.abs(int6 - this.grabY - i11 + 5) >= 5) goto L244;
        int6 = this.grabY + i11 - 5;
          L244:
        clientWidgetsWidget.rx = java/lang/Math.clamp((double) int5 - this.grabX / (double) java/lang/Math.max(1, i10), 0.0, 1.0);
        clientWidgetsWidget.ry = java/lang/Math.clamp((double) int6 - this.grabY / (double) java/lang/Math.max(1, i11), 0.0, 1.0);
          L294:
        if (clientWidgetsWidget != this.hud) goto L313;
        int = class_332.method_51421() - int3 - 6;
          L313:
        if (Double.compare(clientWidgetsWidget.rx, 0.0) >= 0) goto L334;
        goto L346;
          L334:
          L346:
        java/lang/Math.clamp((long) int, 0, i10).x = (int) java/lang/Math.round(clientWidgetsWidget.rx * (double) i10);
        if (Double.compare(clientWidgetsWidget.ry, 0.0) >= 0) goto L371;
        goto L383;
          L371:
          L383:
        java/lang/Math.clamp((long) int2, 0, i11).y = (int) java/lang/Math.round(clientWidgetsWidget.ry * (double) i11);
        clientWidgetsWidget.width = int3;
        clientWidgetsWidget.height = int4;
        if (boolean == 0) goto L414;
        this.hits.add(clientWidgetsWidget);
          L414:
        return;
    }
    
    private void transform(class_332 class_332, ClientWidgets$Widget clientWidgetsWidget) {
            // stack=3 locals=3 len=23
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate((float) clientWidgetsWidget.x, (float) clientWidgetsWidget.y);
        class_332.method_51448().scale(clientWidgetsWidget.scale, clientWidgetsWidget.scale);
        return;
    }
    
    private ClientWidgets$Row measure(String s, String s2) {
            // stack=9 locals=6 len=43
        o3 = net/minecraft/class_310.method_1551().field_1772;
        if (s.isEmpty() != 0) goto L26;
        if (s2.isEmpty() == 0) goto L30;
          L26:
        goto L31;
          L30:
          L31:
        i4 = 0 + 3;
        java/util/Objects.requireNonNull(o3);
        i5 = 9 + 7;
        new dusk/cord/ClientWidgets$Row(s, s2, i4, java/lang/Math.max(i5 + 1, i4 + o3.method_1727(s2) + 10), i5);
        return new dusk/cord/ClientWidgets$Row(s, s2, i4, java/lang/Math.max(i5 + 1, i4 + o3.method_1727(s2) + 10), i5);
    }
    
    private void panel(class_332 class_332, ClientWidgets$Widget clientWidgetsWidget, int int, int int2, ClientWidgets$Row clientWidgetsRow) {
            // stack=14 locals=13 len=174
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate((float) int, (float) int2);
        i6 = clientWidgetsRow.width;
        i7 = clientWidgetsRow.height;
        i8 = clientWidgetsWidget.alpha();
        this.liquid.draw(class_332, 0, i6, i7, i8);
        if (i8 <= 0) goto L184;
        o9 = net/minecraft/class_10799.field_56883;
        o10 = this.skin(88);
        i11 = i8 << 24 | 16777215;
        i12 = i7 / 2;
        class_332.method_25293(o9, o10, 0, 0, 0.0f, 0.0f, i12, i7, 12, 24, 88, 24, i11);
        class_332.method_25293(o9, o10, i12, 0, 12.0, 0.0f, i6 - 2 * i12, i7, 64, 24, 88, 24, i11);
        class_332.method_25293(o9, o10, i6 - i12, 0, 76.0, 0.0f, i12, i7, 12, 24, 88, 24, i11);
          L184:
        o9 = net/minecraft/class_310.method_1551().field_1772;
        if (this.hud.style.get() != dusk/cord/ClientWidgets$Style.Pearl) goto L212;
        goto L213;
          L212:
          L213:
        o10 = 0;
        i11 = i6 - clientWidgetsRow.offset - o9.method_1727(clientWidgetsRow.value) / 2;
        if (clientWidgetsRow.label.isEmpty() != 0) goto L287;
        if (o10 == 0) goto L271;
        goto L274;
          L271:
          L274:
        if (o10 != 0) goto L283;
        goto L284;
          L283:
          L284:
        clientWidgetsRow.label.method_51433(i11, 4, -13416087, -1576708, 1, 0);
          L287:
        if (clientWidgetsRow.value.isEmpty() != 0) goto L340;
        if (o10 == 0) goto L326;
        goto L327;
          L326:
          L327:
        if (o10 != 0) goto L336;
        goto L337;
          L336:
          L337:
        clientWidgetsRow.value.method_51433(i11 + clientWidgetsRow.offset, 4, -15722200, 1, 1, 0);
          L340:
        class_332.method_51448().popMatrix();
        return;
    }
    
    private int pill(class_332 class_332, ClientWidgets$Widget clientWidgetsWidget, int int, String s, String s2, boolean boolean, int int2, int int3) {
            // stack=10 locals=10 len=40
        o9 = this.measure(s, s2);
        this.place(class_332, clientWidgetsWidget, 6, int, o9.width, o9.height, boolean, int2, int3);
        this.transform(class_332, clientWidgetsWidget);
        this.panel(class_332, clientWidgetsWidget, 0, 0, o9);
        class_332.method_51448().popMatrix();
        return int + clientWidgetsWidget.height + 1;
    }
    
    private void draw(class_332 class_332) {
            // stack=5 locals=3 len=16
        o2 = net/minecraft/class_310.method_1551();
        if (dusk/cord/ClientWidgets.playing(o2) == 0) goto L29;
        if (o2.field_1690.field_1842 != 0) goto L29;
        this.layout(class_332, 0, 0, 0);
          L29:
        return;
    }
    
    private void layout(class_332 class_332, boolean boolean, int int, int int2) {
            // stack=13 locals=14 len=462
        if (boolean == 0) goto L29;
        this.hits.clear();
        this.screenW = class_332.method_51421();
        this.screenH = class_332.method_51443();
          L29:
        o5 = net/minecraft/class_310.method_1551();
        i6 = 5;
        if (this.fps.isActive() == 0) goto L75;
        i6 = this.pill(class_332, this.fps, i6, 'FPS', java/lang/Integer.toString(o5.method_47599()), boolean, int, int2);
          L75:
        if (this.coords.isActive() == 0) goto L135;
        o7 = o5.field_1724.method_24515();
        i6 = this.pill(class_332, this.coords, i6, 'XYZ', [lambda: makeConcatWithConstants(o7.method_10263(), o7.method_10264(), o7.method_10260())], boolean, int, int2);
          L135:
        if (this.cps.isActive() == 0) goto L195;
        this.trim(java/lang/System.nanoTime());
        i6 = this.pill(class_332, this.cps, i6, 'CPS', [lambda: makeConcatWithConstants(this.left.size(), this.right.size())], boolean, int, int2);
          L195:
        if (this.keyboard.isActive() == 0) goto L533;
        this.place(class_332, this.keyboard, 6, i6, 210, 87, boolean, int, int2);
        this.transform(class_332, this.keyboard);
        o7 = net/minecraft/class_10799.field_56883;
        this.liquid.draw(class_332, 0, 210, 87, this.keyboard.alpha());
        i8 = this.keyboard.alpha();
        if (i8 <= 0) goto L313;
        class_332.method_25291(o7, this.skin(210), 0, 0, 0.0f, 0.0f, 210, 87, 210, 87, i8 << 24 | 16777215);
          L313:
        class_332.method_25290(o7, dusk/cord/ClientWidgets.CAPS, 0, 0, 0.0f, 0.0f, 210, 87, 210, 87);
        if (boolean != 0) goto L525;
        o9 = dusk/cord/KeyBed.KEYS.iterator();
          L350:
        if (o9.hasNext() == 0) goto L525;
        o10 = ((dusk/cord/KeyBed) o9.next());
        if (org/lwjgl/glfw/GLFW.glfwGetKey(o5.method_22683().method_4490(), o10.code()) != 1) goto L522;
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate((float) o10.x() - 3.0, (float) o10.y() - 3.0);
        class_332.method_51448().scale((float) o10.width() + 6 / 17.0, 1.0f);
        class_332.method_25290(o7, dusk/cord/ClientWidgets.GLOW, 0, 0, 0.0f, 0.0f, 17, 17, 17, 17);
        class_332.method_51448().popMatrix();
        class_332.method_25290(o7, dusk/cord/ClientWidgets.PRESSED, o10.x(), o10.y(), (float) o10.x(), (float) o10.y(), o10.width(), 11, 210, 87);
          L522:
        goto L350;
          L525:
        class_332.method_51448().popMatrix();
          L533:
        if (this.hud.isActive() == 0) goto L1036;
        if (this.keyboard.isActive() == 0) goto L585;
        if (Double.compare(this.keyboard.ry, 0.0) >= 0) goto L585;
        goto L586;
          L585:
          L586:
        class_332.extras(boolean, int, int2, i6, this.keyboard.height + 2 + 0);
        this.hud.rows.clear();
        if (this.hud.yes('Watermark') == 0) goto L637;
        this.hud.rows.add(this.measure('SOBER', ''));
          L637:
        if (this.hud.yes('Module list') == 0) goto L819;
        o7 = dev/sober/SoberClient.MODULES.all().iterator();
          L663:
        if (o7.hasNext() == 0) goto L819;
        i8 = ((dev/sober/module/Module) o7.next());
        if (i8 == this.hud) goto L663;
        if (i8.isActive() != 0) goto L705;
        goto L663;
          L705:
        o9 = i8.name.split('\\R');
        o10 = o9.length;
        i11 = 0;
          L726:
        if (i11 >= o10) goto L816;
        o12 = o9[i11];
          L740:
        if (o12.isEmpty() != 0) goto L810;
        o13 = o5.field_1772.method_27523(o12, 245);
        if (o13.isEmpty() == 0) goto L774;
        goto L810;
          L774:
        this.hud.rows.add(this.measure('', o13));
        o12 = o12.substring(o13.length());
        goto L740;
          L810:
        i11 += 1;
        goto L726;
          L816:
        goto L663;
          L819:
        if (this.hud.rows.isEmpty() == 0) goto L835;
        return;
          L835:
        o7 = 0;
        this.hud.widest = 0;
        i8 = this.hud.rows.iterator();
          L860:
        if (i8.hasNext() == 0) goto L917;
        o9 = ((dusk/cord/ClientWidgets$Row) i8.next());
        o7 = o7 + o9.height;
        this.hud.widest = java/lang/Math.max(this.hud.widest, o9.width);
        goto L860;
          L917:
        this.place(class_332, this.hud, 0, 5, this.hud.widest, o7, boolean, int, int2);
        this.transform(class_332, this.hud);
        i8 = 0;
        o9 = this.hud.rows.iterator();
          L967:
        if (o9.hasNext() == 0) goto L1028;
        o10 = ((dusk/cord/ClientWidgets$Row) o9.next());
        this.panel(class_332, this.hud, this.hud.widest - o10.width, i8, o10);
        i8 = i8 + o10.height;
        goto L967;
          L1028:
        class_332.method_51448().popMatrix();
          L1036:
        return;
    }
    
    private static /*syn*/ class_2960 lambda$skin$6(int int, Integer integer) {
            // stack=2 locals=2 len=10
        if (integer.intValue() >= 0) goto L13;
        goto L16;
          L13:
          L16:
        return dusk/cord/ClientWidgets.texture([lambda: makeConcatWithConstants('night', int)]);
    }
    
    private static /*syn*/ boolean lambda$keyboard$5(Module module) {
            // stack=2 locals=1 len=12
        if (module.name.equals('Creamy Keys') == 0) goto L24;
        if (module.isActive() == 0) goto L24;
        goto L25;
          L24:
          L25:
        return 0;
    }
    
    private /*syn*/ void lambda$onInitializeClient$4(class_332 class_332, class_9779 class_9779) {
            // stack=2 locals=3 len=4
        this.draw(class_332);
        return;
    }
    
    private /*syn*/ void lambda$onInitializeClient$3(class_310 class_310) {
            // stack=3 locals=2 len=22
        this.update(class_310);
        if ((class_310.field_1755 instanceof net/minecraft/class_408) != 0) goto L28;
        this.finishDrag();
        this.hits.clear();
          L28:
        if (dusk/cord/ClientWidgets.playing(class_310) != 0) goto L42;
        this.clear();
        goto L49;
          L42:
        this.trim(java/lang/System.nanoTime());
          L49:
        return;
    }
    
    private /*syn*/ void lambda$onInitializeClient$2(WorldRenderContext worldRenderContext) {
            // stack=2 locals=3 len=54
        o2 = net/minecraft/class_310.method_1551();
        if (((java/lang/Boolean) this.hud.refract.get()).booleanValue() == 0) goto L127;
        if (o2.field_1690.field_1842 != 0) goto L127;
        if (((java/lang/Integer) this.hud.glass.get()).intValue() <= 0) goto L127;
        if (dusk/cord/ClientWidgets.playing(o2) != 0) goto L73;
        if ((o2.field_1755 instanceof net/minecraft/class_408) == 0) goto L127;
          L73:
        if (this.hud.isActive() != 0) goto L123;
        if (this.fps.isActive() != 0) goto L123;
        if (this.coords.isActive() != 0) goto L123;
        if (this.cps.isActive() != 0) goto L123;
        if (this.keyboard.isActive() == 0) goto L127;
          L123:
        goto L128;
          L127:
          L128:
        1.capture(0);
        return;
    }
    
    private /*syn*/ void lambda$onInitializeClient$1(class_310 class_310) {
            // stack=1 locals=2 len=4
        this.liquid.release();
        return;
    }
    
    private /*syn*/ void lambda$extras$0(List list, String s) {
            // stack=4 locals=3 len=8
        list.add(this.measure('', s));
        return;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=14
        dusk/cord/ClientWidgets.CAPS = dusk/cord/ClientWidgets.texture('caps');
        dusk/cord/ClientWidgets.GLOW = dusk/cord/ClientWidgets.texture('halo');
        dusk/cord/ClientWidgets.PRESSED = dusk/cord/ClientWidgets.texture('pressed');
        new java/util/HashMap();
        dusk/cord/ClientWidgets.assets = new java/util/HashMap();
        return;
    }
}
