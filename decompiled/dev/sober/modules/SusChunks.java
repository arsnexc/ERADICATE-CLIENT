// === dev/sober/modules/SusChunks   (dev/sober/modules/SusChunks.class)
final class SusChunks extends dev/sober/module/Module {
    private static SusChunks instance;
    private final Setting seedText;
    private final Setting sensitivity;
    private final Setting mined;
    private final Setting fill;
    private final Setting edge;
    private final Setting color;
    private final Setting showGeodes;
    private final Setting markerY;
    private final Setting labels;
    private final Setting notify;
    private final Long2ObjectOpenHashMap reads;
    private final Long2DoubleOpenHashMap own;
    private List areas;
    private final LongOpenHashSet told;
    private int ticks;
    private int[][] order;
    private int orderR;
    private int working;
    private int total;
    private final Long2ObjectOpenHashMap lightsIn;
    private long lightScan;
    private final Long2ObjectOpenHashMap sectionFinds;
    private final Long2ObjectOpenHashMap flags;
    private final Long2ObjectOpenHashMap silent;
    
     void <init>() {
            // stack=12 locals=1 len=165
        super('Sus Chunks', 'Finds where players spent hours from how far the amethyst geodes round them grew since the seed made them.', dev/sober/module/Category.BASE_FINDING);
        new dev/sober/setting/StringSetting('Seed', 'World seed of the server.', '6608149111735331168');
        this.seedText = this.add(new dev/sober/setting/StringSetting('Seed', 'World seed of the server.', '6608149111735331168'));
        new dev/sober/setting/IntSetting('Sensitivity', 'Higher marks spots where people spent less time. Amethyst is fully grown after about 3 to 6 hours, so 1 marks only geodes that are surely full; 10 marks half an hour.', 6, 1, 10);
        this.sensitivity = this.add(new dev/sober/setting/IntSetting('Sensitivity', 'Higher marks spots where people spent less time. Amethyst is fully grown after about 3 to 6 hours, so 1 marks only geodes that are surely full; 10 marks half an hour.', 6, 1, 10));
        new dev/sober/setting/BoolSetting('Mined Geodes', 'Also count geodes someone broke amethyst out of (they were right there).', 1);
        this.mined = this.add(new dev/sober/setting/BoolSetting('Mined Geodes', 'Also count geodes someone broke amethyst out of (they were right there).', 1));
        new dev/sober/setting/IntSetting('Fill Opacity', 'How strong the marked ground is filled in, in percent.', 22, 0, 100);
        this.fill = this.add(new dev/sober/setting/IntSetting('Fill Opacity', 'How strong the marked ground is filled in, in percent.', 22, 0, 100));
        new dev/sober/setting/IntSetting('Edge Opacity', 'How strong the glowing edge is, in percent.', 85, 0, 100);
        this.edge = this.add(new dev/sober/setting/IntSetting('Edge Opacity', 'How strong the glowing edge is, in percent.', 85, 0, 100));
        new dev/sober/render/Color(255, 186, 72, 255);
        new dev/sober/setting/ColorSetting('Color', 'Color of sus chunks.', new dev/sober/render/Color(255, 186, 72, 255));
        this.color = this.add(new dev/sober/setting/ColorSetting('Color', 'Color of sus chunks.', new dev/sober/render/Color(255, 186, 72, 255)));
        new dev/sober/setting/BoolSetting('Show Geodes', 'Show every geode in range with how long players have been near it.', 0);
        this.showGeodes = this.add(new dev/sober/setting/BoolSetting('Show Geodes', 'Show every geode in range with how long players have been near it.', 0));
        new dev/sober/setting/IntSetting('Marker Y', 'The height the flat chunk markers sit at.', 64, -64, 320);
        this.markerY = this.add(new dev/sober/setting/IntSetting('Marker Y', 'The height the flat chunk markers sit at.', 64, -64, 320));
        new dev/sober/setting/BoolSetting('Labels', 'Floating text over the markers. Off: just the flat chunk markers.', 0);
        this.labels = this.add(new dev/sober/setting/BoolSetting('Labels', 'Floating text over the markers. Off: just the flat chunk markers.', 0));
        new dev/sober/setting/BoolSetting('Notifications', 'Say in chat when a new sus area is found.', 1);
        this.notify = this.add(new dev/sober/setting/BoolSetting('Notifications', 'Say in chat when a new sus area is found.', 1));
        new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        this.reads = new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        new it/unimi/dsi/fastutil/longs/Long2DoubleOpenHashMap();
        this.own = new it/unimi/dsi/fastutil/longs/Long2DoubleOpenHashMap();
        new java/util/ArrayList();
        this.areas = new java/util/ArrayList();
        new it/unimi/dsi/fastutil/longs/LongOpenHashSet();
        this.told = new it/unimi/dsi/fastutil/longs/LongOpenHashSet();
        this.orderR = 1;
        new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        this.lightsIn = new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        this.sectionFinds = new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        this.flags = new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        this.silent = new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        dev/sober/modules/SusChunks.instance = this;
        return;
    }
    
     void onDisable() {
            // stack=3 locals=1 len=18
        new java/util/ArrayList();
        this.areas = new java/util/ArrayList();
        this.reads.clear();
        this.flags.clear();
        this.silent.clear();
        this.sectionFinds.clear();
        return;
    }
    
     void onGameLeft() {
            // stack=1 locals=1 len=9
        this.onDisable();
        this.told.clear();
        this.own.clear();
        return;
    }
    
    private double needed() {
            // stack=5 locals=2 len=57
        new prim array[0] = 4.0;
        new prim array[1] = 3.5;
        new prim array[2] = 3.0;
        new prim array[3] = 2.8;
        new prim array[4] = 2.6;
        new prim array[5] = 2.4;
        new prim array[6] = 2.0;
        new prim array[7] = 1.5;
        new prim array[8] = 1.0;
        new prim array[9] = 0.5;
        o1 = new prim array;
        return o1[java/lang/Math.max(0, java/lang/Math.min(9, ((java/lang/Integer) this.sensitivity.get()).intValue() - 1))];
    }
    
    private int sim() {
            // stack=3 locals=1 len=8
        return java/lang/Math.max(2, java/lang/Math.min(12, dev/sober/modules/SusChunks.mc.field_1687.method_39024()));
    }
    
    private long seed() {
            // stack=2 locals=3 len=14
        o1 = ((java/lang/String) this.seedText.get()).trim();
        return java/lang/Long.parseLong(o1);
        o2 = <stack-empty>;
        return (long) o1.hashCode();
    }
    
     void onTick() {
            // stack=8 locals=22 len=425
        if (dev/sober/modules/SusChunks.mc.field_1687 == null) goto L18;
        if (dev/sober/modules/SusChunks.mc.field_1724 != null) goto L19;
          L18:
        return;
          L19:
        dev/sober/util/SeedWorld.use(this.seed());
        if (dev/sober/util/SeedWorld.ready() != 0) goto L33;
        return;
          L33:
        this.ticks = this.ticks + 1;
        i1 = this.sim();
        i2 = dev/sober/modules/SusChunks.mc.field_1724.method_31477() >> 4;
        i3 = dev/sober/modules/SusChunks.mc.field_1724.method_31479() >> 4;
        i4 = (-i1);
          L76:
        if (i4 > i1) goto L126;
        i5 = (-i1);
          L86:
        if (i5 > i1) goto L120;
        this.own.addTo(net/minecraft/class_1923.method_8331(i2 + i4, i3 + i5), 1.388888888888889e-05);
        i5 += 1;
        goto L86;
          L120:
        i4 += 1;
        goto L76;
          L126:
        i4 = this.flags.values().iterator();
          L140:
        if (i4.hasNext() == 0) goto L183;
        i5 = ((dev/sober/modules/SusChunks$Flag) i4.next());
        i5.shown = java/lang/Math.min(1.0f, i5.shown + 0.05999999865889549);
        goto L140;
          L183:
        if (this.ticks % 20 == 0) goto L194;
        return;
          L194:
        i4 = java/lang/System.currentTimeMillis();
        i6 = dev/sober/modules/SusChunks.mc.field_1724.method_31477() >> 4;
        i7 = dev/sober/modules/SusChunks.mc.field_1724.method_31479() >> 4;
        i8 = java/lang/Math.min(16, ((java/lang/Integer) dev/sober/modules/SusChunks.mc.field_1690.method_42503().method_41753()).intValue());
        new java/util/ArrayList();
        o9 = new java/util/ArrayList();
        if (this.order == null) goto L275;
        if (this.orderR == i8) goto L380;
          L275:
        new java/util/ArrayList();
        o10 = new java/util/ArrayList();
        i11 = (-i8);
          L289:
        if (i11 > i8) goto L341;
        i12 = (-i8);
          L301:
        if (i12 > i8) goto L335;
        new prim array[0] = i11;
        new prim array[1] = i12;
        2.add(new prim array);
        i12 += 1;
        goto L301;
          L335:
        i11 += 1;
        goto L289;
          L341:
        o10.sort(java/util/Comparator.comparingInt([lambda: applyAsInt()]));
        /* new [I[] */
        o10.order = (([[I) 0.toArray(new array));
        this.orderR = i8;
          L380:
        this.working = 0;
        this.total = 0;
        o10 = this.order;
        i11 = o10.length;
        i12 = 0;
          L404:
        if (i12 >= i11) goto L627;
        o13 = o10[i12];
        i14 = o13[0];
        i15 = o13[1];
        o16 = dev/sober/util/SeedGeodes.in(i6 + i14, i7 + i15);
        if (o16 != null) goto L463;
        this.working = this.working + 1;
        goto L621;
          L463:
        if (o16.isEmpty() == 0) goto L474;
        goto L621;
          L474:
        this.total = this.total + 1;
        o17 = ((dev/sober/util/SeedGeodes$Geode) o16.get());
        l18 = net/minecraft/class_1923.method_8331(i6 + i14, i7 + i15);
        o20 = ((dev/sober/modules/SusChunks$Read) this.reads.get(l18));
        if (o20 == null) goto L564;
        if (java/lang/Math.abs(i14) + java/lang/Math.abs(i15) >= 4) goto L557;
        goto L560;
          L557:
          L560:
        // lcmp 2000 <=> 6000
        if (cmp <= 0) goto L611;
          L564:
        new dev/sober/modules/SusChunks$Read(o17, dev/sober/util/GeodeClock.measure(o17, dev/sober/modules/SusChunks.mc.field_1687), i4, dev/sober/util/GeodeClock.byChunk(o17, dev/sober/modules/SusChunks.mc.field_1687));
        o20 = new dev/sober/modules/SusChunks$Read(o17, dev/sober/util/GeodeClock.measure(o17, dev/sober/modules/SusChunks.mc.field_1687), i4, dev/sober/util/GeodeClock.byChunk(o17, dev/sober/modules/SusChunks.mc.field_1687));
        this.reads.put(l18, o20);
          L611:
        o9.add(o20);
          L621:
        i12 += 1;
        goto L404;
          L627:
        this.reads.long2ObjectEntrySet().removeIf([lambda: test(i6, i7, i8)]);
        this.areas = this.place(o9);
        o10 = this.areas.iterator();
          L672:
        if (o10.hasNext() == 0) goto L891;
        i11 = ((dev/sober/modules/SusChunks$Area) o10.next());
        i12 = net/minecraft/class_1923.method_8331((int) java/lang/Math.floor(i11.cx) >> 4, (int) java/lang/Math.floor(i11.cz) >> 4);
        i14 = [lambda: makeConcatWithConstants(dev/sober/modules/SusChunks.hours(i11.hours, i11.atLeast))];
        if (i11.geodes != 1) goto L761;
        goto L764;
          L761:
          L764:
        if (i11.mined <= 0) goto L785;
        goto L788;
          L785:
          L788:
        i15 = [lambda: makeConcatWithConstants(' geodes', [lambda: makeConcatWithConstants(i11.mined)], '')];
        o16 = i11.chunks.contains(i12);
        o17 = 1;
        l18 = i11.chunks.iterator();
          L820:
        if (l18.hasNext() == 0) goto L888;
        l19 = ((java/lang/Long) l18.next()).longValue();
        if (o16 == 0) goto L866;
        // lcmp l19 <=> i12
        if (cmp != 0) goto L862;
        goto L868;
          L862:
        goto L868;
          L866:
          L868:
        i21 = o17;
        o17 = 0;
        this.flag(l19, i14, i15, i21);
        goto L820;
          L888:
        goto L672;
          L891:
        this.addLights(this.areas);
        this.silentGeodes(o9);
        o10 = java/lang/System.currentTimeMillis();
        i12 = java/lang/Math.min(16, ((java/lang/Integer) dev/sober/modules/SusChunks.mc.field_1690.method_42503().method_41753()).intValue()) + 6 * 16;
        this.flags.long2ObjectEntrySet().removeIf([lambda: test(o10, i12)]);
        return;
    }
    
    private List place(List list) {
            // stack=8 locals=29 len=716
        d2 = this.needed();
        i4 = this.sim();
        new java/util/ArrayList();
        o5 = new java/util/ArrayList();
        o6 = list.iterator();
          L28:
        if (o6.hasNext() == 0) goto L204;
        o7 = ((dev/sober/modules/SusChunks$Read) o6.next());
        if (o7.chunks() == null) goto L159;
        if (o7.chunks().isEmpty() != 0) goto L159;
        o8 = o7.chunks().long2ObjectEntrySet().iterator();
          L84:
        if (o8.hasNext() == 0) goto L156;
        o9 = ((it/unimi/dsi/fastutil/longs/Long2ObjectMap$Entry) o8.next());
        new dev/sober/modules/SusChunks$Obs(net/minecraft/class_1923.method_8325(o9.getLongKey()), net/minecraft/class_1923.method_8332(o9.getLongKey()), ((dev/sober/util/GeodeClock$Measure) o9.getValue()), o7);
        o5.add(new dev/sober/modules/SusChunks$Obs(net/minecraft/class_1923.method_8325(o9.getLongKey()), net/minecraft/class_1923.method_8332(o9.getLongKey()), ((dev/sober/util/GeodeClock$Measure) o9.getValue()), o7));
        goto L84;
          L156:
        goto L201;
          L159:
        new dev/sober/modules/SusChunks$Obs(o7.geode().x() >> 4, o7.geode().z() >> 4, o7.m(), o7);
        o5.add(new dev/sober/modules/SusChunks$Obs(o7.geode().x() >> 4, o7.geode().z() >> 4, o7.m(), o7));
          L201:
        goto L28;
          L204:
        new java/util/ArrayList();
        o6 = new java/util/ArrayList();
        new java/util/ArrayList();
        o7 = new java/util/ArrayList();
        o8 = o5.iterator();
          L231:
        if (o8.hasNext() == 0) goto L444;
        o9 = ((dev/sober/modules/SusChunks$Obs) o8.next());
        o10 = o9.m();
        d11 = this.own.get(net/minecraft/class_1923.method_8331(o9.cx(), o9.cz())) * 1.5 + 0.1;
        if (((java/lang/Boolean) this.mined.get()).booleanValue() == 0) goto L328;
        if (o10.mined() < 3) goto L328;
        if (o10.confirmed() < 2) goto L328;
        goto L329;
          L328:
          L329:
        i13 = 0;
        if (o10.known() == 0) goto L352;
        if (Double.compare(o10.low() - d11, d2) >= 0) goto L357;
          L352:
        if (i13 == 0) goto L370;
          L357:
        o6.add(o9);
        goto L441;
          L370:
        if (o10.confirmed() < 1) goto L441;
        if (o10.grew() != 0) goto L441;
        if (o10.mined() != 0) goto L441;
        if (o10.useful() < 3) goto L441;
        if (Double.compare(o10.high(), 0.5) >= 0) goto L441;
        if (o10.wrong() * 4 > o10.seen()) goto L441;
        o7.add(o9);
          L441:
        goto L231;
          L444:
        new java/util/ArrayList();
        o8 = new java/util/ArrayList();
        o9 = o6.iterator();
          L462:
        if (o9.hasNext() == 0) goto L657;
        o10 = ((dev/sober/modules/SusChunks$Obs) o9.next());
        d11 = o10.cx();
        i12 = o10.cz();
        i13 = null;
        o14 = o8.iterator();
          L510:
        if (o14.hasNext() == 0) goto L620;
        o15 = ((java/util/List) o14.next());
        o16 = o15.iterator();
          L541:
        if (o16.hasNext() == 0) goto L609;
        o17 = ((dev/sober/modules/SusChunks$Obs) o16.next());
        if (java/lang/Math.abs(o17.cx() - d11) > 2 * i4) goto L606;
        if (java/lang/Math.abs(o17.cz() - i12) > 2 * i4) goto L606;
        i13 = o15;
        goto L609;
          L606:
        goto L541;
          L609:
        if (i13 == null) goto L617;
        goto L620;
          L617:
        goto L510;
          L620:
        if (i13 != null) goto L644;
        new java/util/ArrayList();
        i13 = new java/util/ArrayList();
        o8.add(i13);
          L644:
        i13.add(o10);
        goto L462;
          L657:
        new java/util/ArrayList();
        o9 = new java/util/ArrayList();
        o10 = o8.iterator();
          L675:
        if (o10.hasNext() == 0) goto L1741;
        d11 = ((java/util/List) o10.next());
        i12 = -2147483648;
        i13 = 2147483647;
        o14 = -2147483648;
        o15 = 2147483647;
        o16 = d11.iterator();
          L726:
        if (o16.hasNext() == 0) goto L811;
        o17 = ((dev/sober/modules/SusChunks$Obs) o16.next());
        i12 = java/lang/Math.max(i12, o17.cx() - i4);
        i13 = java/lang/Math.min(i13, o17.cx() + i4);
        o14 = java/lang/Math.max(o14, o17.cz() - i4);
        o15 = java/lang/Math.min(o15, o17.cz() + i4);
        goto L726;
          L811:
        if (i12 > i13) goto L825;
        if (o14 <= o15) goto L943;
          L825:
        o16 = ((dev/sober/modules/SusChunks$Obs) d11.get(0));
        o17 = d11.iterator();
          L847:
        if (o17.hasNext() == 0) goto L896;
        o18 = ((dev/sober/modules/SusChunks$Obs) o17.next());
        if (Double.compare(o18.m().low(), o16.m().low()) <= 0) goto L893;
        o16 = o18;
          L893:
        goto L847;
          L896:
        i12 = o16.cx() - i4;
        i13 = o16.cx() + i4;
        o14 = o16.cz() - i4;
        o15 = o16.cz() + i4;
        d11 = java/util/List.of(o16);
          L943:
        new dev/sober/modules/SusChunks$Area();
        o16 = new dev/sober/modules/SusChunks$Area();
        o17 = i12;
          L956:
        if (o17 > i13) goto L1082;
        o18 = o14;
          L967:
        if (o18 > o15) goto L1076;
        i19 = 0;
        o20 = o7.iterator();
          L986:
        if (o20.hasNext() == 0) goto L1049;
        o21 = ((dev/sober/modules/SusChunks$Obs) o20.next());
        if (java/lang/Math.abs(o21.cx() - o17) > i4) goto L1046;
        if (java/lang/Math.abs(o21.cz() - o18) > i4) goto L1046;
        i19 = 1;
        goto L1049;
          L1046:
        goto L986;
          L1049:
        if (i19 != 0) goto L1070;
        o16.chunks.add(net/minecraft/class_1923.method_8331(o17, o18));
          L1070:
        o18 += 1;
        goto L967;
          L1076:
        o17 += 1;
        goto L956;
          L1082:
        if (o16.chunks.isEmpty() == 0) goto L1096;
        goto L675;
          L1096:
        o17 = 0.0;
        i19 = 0;
        o20 = 0;
        new java/util/HashSet();
        o21 = new java/util/HashSet();
        o22 = d11.iterator();
          L1123:
        if (o22.hasNext() == 0) goto L1228;
        o23 = ((dev/sober/modules/SusChunks$Obs) o22.next());
        o21.add(o23.from());
        if (o23.m().full() == 0) goto L1180;
        goto L1188;
          L1180:
          L1188:
        d24 = o23.m().hours();
        if (Double.compare(d24, o17) <= 0) goto L1212;
        o17 = d24;
        i19 = o23.m().full();
          L1212:
        o20 = o20 + o23.m().mined();
        goto L1123;
          L1228:
        o16.hours = o17;
        o16.atLeast = i19;
        o16.geodes = o21.size();
        o20 = 0;
        o22 = o21.iterator();
          L1266:
        if (o22.hasNext() == 0) goto L1304;
        o23 = ((dev/sober/modules/SusChunks$Read) o22.next());
        o20 = o20 + o23.m().mined();
        goto L1266;
          L1304:
        o16.mined = o20;
        o22 = 0.0;
        d24 = 0.0;
        o26 = o16.chunks.iterator();
          L1327:
        if (o26.hasNext() == 0) goto L1389;
        l27 = ((java/lang/Long) o26.next()).longValue();
        o22 = o22 + (double) net/minecraft/class_1923.method_8325(l27) * 16 + 8;
        d24 = d24 + (double) net/minecraft/class_1923.method_8332(l27) * 16 + 8;
        goto L1327;
          L1389:
        o16.cx = o22 / (double) o16.chunks.size();
        o16.cz = d24 / (double) o16.chunks.size();
        o26 = this.areas.iterator();
          L1434:
        if (o26.hasNext() == 0) goto L1568;
        l27 = ((dev/sober/modules/SusChunks$Area) o26.next());
        if (l27.chunks.equals(o16.chunks) == 0) goto L1565;
        o16.shown = l27.shown;
        o16.verts = l27.verts;
        o16.quads = l27.quads;
        o16.colors = l27.colors;
        o16.quadCount = l27.quadCount;
        o16.edges = l27.edges;
        o16.edgeAlpha = l27.edgeAlpha;
        o16.edgeCount = l27.edgeCount;
        o16.builtFor = l27.builtFor;
        goto L1568;
          L1565:
        goto L1434;
          L1568:
        o26 = net/minecraft/class_1923.method_8331((int) o16.cx >> 4, (int) o16.cz >> 4);
        if (((java/lang/Boolean) this.notify.get()).booleanValue() == 0) goto L1728;
        if (this.told.add(o26) == 0) goto L1728;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf((int) o16.cx);
        new array[1] = java/lang/Integer.valueOf((int) o16.cz);
        new array[2] = dev/sober/modules/SusChunks.hours(o16.hours, o16.atLeast);
        new array[3] = java/lang/Integer.valueOf(o16.geodes);
        if (o16.geodes != 1) goto L1694;
        goto L1697;
          L1694:
          L1697:
        4[''] = 's';
        if (o16.mined <= 0) goto L1721;
        goto L1724;
          L1721:
          L1724:
        5[[lambda: makeConcatWithConstants(o16.mined)]] = '';
        new array.info(new array, new array);
          L1728:
        o9.add(o16);
        goto L675;
          L1741:
        return o9;
    }
    
    private static String biome(int int, int int2, int int3) {
            // stack=5 locals=5 len=25
        o3 = dev/sober/util/SeedWorld.generator();
        o4 = o3.method_12098().method_38109(net/minecraft/class_5742.method_33100(int), net/minecraft/class_5742.method_33100(int2), net/minecraft/class_5742.method_33100(int3), dev/sober/util/SeedWorld.noise().method_42371());
        return ((java/lang/String) o4.method_40230().map([lambda: apply()]).orElse(''));
        o3 = <stack-empty>;
        return '';
    }
    
    private long[] readSection(long long) {
            // stack=7 locals=26 len=340
        l3 = dev/sober/util/LightLeak.when(long);
        o5 = (([J) this.sectionFinds.get(long));
        if (o5 == null) goto L35;
        // lcmp o5[0] <=> l3
        if (cmp != 0) goto L35;
        return o5;
          L35:
        o6 = new prim array;
        o6[0] = l3;
        i7 = net/minecraft/class_4076.method_18686(long);
        i8 = net/minecraft/class_4076.method_18689(long);
        i9 = net/minecraft/class_4076.method_18690(long);
        /* new [I[] */
        new prim array[0] = 1;
        new prim array[1] = 0;
        new prim array[2] = 0;
        0[3] = new prim array;
        new prim array[0] = 1;
        new prim array[1] = 0;
        new prim array[2] = 0;
        1[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 1;
        new prim array[2] = 0;
        2[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 1;
        new prim array[2] = 0;
        3[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 0;
        new prim array[2] = 1;
        4[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 0;
        new prim array[2] = 1;
        5[3] = new prim array;
        o10 = new array;
        new net/minecraft/class_2338$class_2339();
        o11 = new net/minecraft/class_2338$class_2339();
        i12 = 0;
          L191:
        if (i12 >= 16) goto L578;
        i13 = 0;
          L201:
        if (i13 >= 16) goto L572;
        i14 = 0;
          L211:
        if (i14 >= 16) goto L566;
        i15 = i7 * 16 + i14;
        i16 = i8 * 16 + i12;
        i17 = i9 * 16 + i13;
        i18 = dev/sober/util/LightLeak.sky(i15, i16, i17);
        i19 = dev/sober/util/LightLeak.block(i15, i16, i17);
        if (i18 > 0) goto L292;
        if (i19 == 10) goto L292;
        if (i19 >= 13) goto L292;
        goto L560;
          L292:
        o20 = dev/sober/modules/SusChunks.mc.field_1687.method_8320(o11.method_10103(i15, i16, i17));
        if (o20.method_26216() == 0) goto L560;
        if (o20.method_26213() <= 0) goto L333;
        goto L560;
          L333:
        if (i18 <= 0) goto L372;
        if (Double.compare(dev/sober/util/SeedWorld.density(i15, i16, i17), 0.0) <= 0) goto L372;
        if (dev/sober/util/SeedCarvers.cut(i15, i16, i17) != 0) goto L372;
        o6[5] = o6[5] + 1L;
          L372:
        if (i19 == 10) goto L389;
        if (i19 >= 13) goto L389;
        goto L560;
          L389:
        i21 = 1;
        o22 = o10;
        i23 = o22.length;
        i24 = 0;
          L404:
        if (i24 >= i23) goto L459;
        o25 = o22[i24];
        if (dev/sober/util/LightLeak.block(i15 + o25[0], i16 + o25[1], i17 + o25[2]) < i19) goto L453;
        i21 = 0;
        goto L459;
          L453:
        i24 += 1;
        goto L404;
          L459:
        if (i21 != 0) goto L467;
        goto L560;
          L467:
        o22 = dev/sober/modules/SusChunks.biome(i15, i16, i17);
        if (i19 != 13) goto L489;
        goto L512;
          L489:
        if (i19 != 15) goto L500;
        goto L512;
          L500:
        if (i19 != 14) goto L511;
        goto L512;
          L511:
          L512:
        i23 = 4;
        if (i23 != 3) goto L531;
        if (o22.contains('lush') != 0) goto L560;
          L531:
        if (i23 != 4) goto L551;
        if (o22.contains('deep_dark') == 0) goto L551;
        goto L560;
          L551:
        o6[i23] = o6[i23] + 1L;
          L560:
        i14 += 1;
        goto L211;
          L566:
        i13 += 1;
        goto L201;
          L572:
        i12 += 1;
        goto L191;
          L578:
        this.sectionFinds.put(long, o6);
        return o6;
    }
    
    private void addLights(List list) {
            // stack=6 locals=19 len=286
        l2 = java/lang/System.currentTimeMillis();
        // lcmp l2 - this.lightScan <=> 1000
        if (cmp <= 0) goto L264;
        this.lightScan = l2;
        this.lightsIn.clear();
        i4 = dev/sober/modules/SusChunks.mc.field_1724.method_31477() >> 4;
        i5 = dev/sober/modules/SusChunks.mc.field_1724.method_31479() >> 4;
        i6 = java/lang/Math.min(16, ((java/lang/Integer) dev/sober/modules/SusChunks.mc.field_1690.method_42503().method_41753()).intValue());
        i7 = 12;
        o8 = dev/sober/util/LightLeak.sections();
        i9 = o8.length;
        i10 = 0;
          L97:
        if (i10 >= i9) goto L264;
        l11 = o8[i10];
        i13 = net/minecraft/class_4076.method_18686(l11);
        i14 = net/minecraft/class_4076.method_18690(l11);
        if (java/lang/Math.max(java/lang/Math.abs(i13 - i4), java/lang/Math.abs(i14 - i5)) <= i6) goto L152;
        goto L258;
          L152:
        o15 = (([J) this.sectionFinds.get(l11));
        if (o15 == null) goto L184;
        // lcmp o15[0] <=> dev/sober/util/LightLeak.when(l11)
        if (cmp == 0) goto L195;
          L184:
        i7 += 255;
        if (i7 > 0) goto L195;
        goto L258;
          L195:
        o16 = this.readSection(l11);
        o17 = (([I) this.lightsIn.computeIfAbsent(net/minecraft/class_1923.method_8331(i13, i14), [lambda: get()]));
        i18 = 0;
          L230:
        if (i18 >= 5) goto L258;
        o17[i18] = o17[i18] + (int) o16[i18 + 1];
        i18 += 1;
        goto L230;
          L258:
        i10 += 1;
        goto L97;
          L264:
        i4 = java/lang/Math.max(2, 12 - ((java/lang/Integer) this.sensitivity.get()).intValue());
        i5 = this.lightsIn.long2ObjectEntrySet().iterator();
          L300:
        if (i5.hasNext() == 0) goto L620;
        i6 = ((it/unimi/dsi/fastutil/longs/Long2ObjectMap$Entry) i5.next());
        i7 = (([I) i6.getValue());
        o8 = i7[0] * 6 + i7[1] * 4 + i7[2] * 2 + i7[3] * 2;
        i9 = 0;
        if (o8 >= i4) goto L382;
        if (i9 != 0) goto L382;
        goto L300;
          L382:
        new java/util/ArrayList();
        i10 = new java/util/ArrayList();
        if (i7[0] <= 0) goto L432;
        if (i7[0] != 1) goto L418;
        goto L421;
          L418:
          L421:
        i7[0].add([lambda: makeConcatWithConstants(' furnace', ' furnaces')]);
          L432:
        if (i7[1] <= 0) goto L473;
        if (i7[1] != 1) goto L459;
        goto L462;
          L459:
          L462:
        i7[1].add([lambda: makeConcatWithConstants(' lantern', ' lanterns')]);
          L473:
        if (i7[2] <= 0) goto L514;
        if (i7[2] != 1) goto L500;
        goto L503;
          L500:
          L503:
        i7[2].add([lambda: makeConcatWithConstants(' torch', ' torches')]);
          L514:
        if (i7[3] <= 0) goto L555;
        if (i7[3] != 1) goto L541;
        goto L544;
          L541:
          L544:
        i7[3].add([lambda: makeConcatWithConstants('', 's')]);
          L555:
        if (i9 == 0) goto L571;
        i10.add('a dug way to the sky');
          L571:
        if (i9 == 0) goto L597;
        if (o8 >= i4) goto L597;
        goto L600;
          L597:
          L600:
        i6.getLongKey().flag('Sus · dug to the sky', 'Sus · base lights', [lambda: makeConcatWithConstants(java/lang/String.join(', ', i10))], 1);
        goto L300;
          L620:
        return;
    }
    
    private void flag(long long, String s, String s2, boolean boolean) {
            // stack=7 locals=7 len=86
        o6 = ((dev/sober/modules/SusChunks$Flag) this.flags.get(long));
        if (o6 != null) goto L126;
        new dev/sober/modules/SusChunks$Flag();
        o6 = new dev/sober/modules/SusChunks$Flag();
        this.flags.put(long, o6);
        if (boolean == 0) goto L126;
        if (((java/lang/Boolean) this.notify.get()).booleanValue() == 0) goto L126;
        if (this.told.add(long ^ 25214903917) == 0) goto L126;
        /* new java/lang/Object[] */
        new array[0] = s;
        new array[1] = java/lang/Integer.valueOf(net/minecraft/class_1923.method_8325(long) * 16 + 8);
        new array[2] = java/lang/Integer.valueOf(net/minecraft/class_1923.method_8332(long) * 16 + 8);
        new array[3] = s2;
        '%s at %d %d: %s'.info(4, new array);
          L126:
        o6.name = s;
        o6.sub = s2;
        if (o6.tagged != 0) goto L154;
        if (boolean == 0) goto L158;
          L154:
        goto L159;
          L158:
          L159:
        1.tagged = 0;
        o6.time = java/lang/System.currentTimeMillis();
        return;
    }
    
    private void silentGeodes(List list) {
            // stack=8 locals=18 len=245
        l2 = java/lang/System.currentTimeMillis();
        i4 = this.sim();
        i5 = dev/sober/modules/SusChunks.mc.field_1724.method_31477() >> 4;
        i6 = dev/sober/modules/SusChunks.mc.field_1724.method_31479() >> 4;
        i7 = 0;
        o8 = list.iterator();
          L47:
        if (o8.hasNext() == 0) goto L327;
        o9 = ((dev/sober/modules/SusChunks$Read) o8.next());
        l10 = 0L;
        o12 = o9.geode().buddingBlocks();
        i13 = o12.length;
        i14 = 0;
          L90:
        if (i14 >= i13) goto L144;
        l15 = o12[i14];
        l10 = java/lang/Math.max(l10, dev/sober/util/LightLeak.when(net/minecraft/class_4076.method_18685(net/minecraft/class_2338.method_10061(l15) >> 4, net/minecraft/class_2338.method_10071(l15) >> 4, net/minecraft/class_2338.method_10083(l15) >> 4)));
        i14 += 1;
        goto L90;
          L144:
        // lcmp l2 - l10 <=> 120000
        if (cmp >= 0) goto L158;
        i7 += 1;
          L158:
        o12 = net/minecraft/class_2338.method_10064(o9.geode().x(), o9.geode().y(), o9.geode().z());
        i14 = (([J) this.silent.computeIfAbsent(o12, [lambda: get()]));
        i14[2] = l10;
        l15 = o9.geode().x() >> 4;
        i16 = o9.geode().z() >> 4;
        if (java/lang/Math.max(java/lang/Math.abs(l15 - i5), java/lang/Math.abs(i16 - i6)) > i4 - 1) goto L279;
        if (o9.geode().y() >= 16) goto L279;
        goto L280;
          L279:
          L280:
        i17 = 0;
        if (i17 != 0) goto L300;
        i14[0] = 0L;
        i14[1] = 0L;
        goto L47;
          L300:
        // lcmp i14[1] <=> 0L
        if (cmp != 0) goto L314;
        i14[1] = l2;
          L314:
        i14[0] = l2 - i14[1];
        goto L47;
          L327:
        if (i7 >= 2) goto L334;
        return;
          L334:
        o8 = list.iterator();
          L342:
        if (o8.hasNext() == 0) goto L519;
        o9 = ((dev/sober/modules/SusChunks$Read) o8.next());
        l10 = net/minecraft/class_2338.method_10064(o9.geode().x(), o9.geode().y(), o9.geode().z());
        o12 = (([J) this.silent.get(l10));
        if (o12 == null) goto L342;
        // lcmp o12[0] <=> 45000
        if (cmp < 0) goto L342;
        // lcmp o12[2] <=> o12[1]
        if (cmp < 0) goto L438;
        goto L342;
          L438:
        i13 = o9.m();
        if (i13.known() == 0) goto L466;
        if (Double.compare(i13.high(), 1.0) >= 0) goto L466;
        goto L342;
          L466:
        i14 = net/minecraft/class_1923.method_8331(o9.geode().x() >> 4, o9.geode().z() >> 4);
        this.flag(i14, 'Sus · geode fully grown', [lambda: makeConcatWithConstants(o12[0] / 1000, i7)], 1);
        goto L342;
          L519:
        return;
    }
    
    static String hours(double double, boolean boolean) {
            // stack=7 locals=4 len=28
        if (Double.compare(double, 10.0) < 0) goto L18;
        goto L38;
          L18:
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(double);
          L38:
        o3 = java/lang/String.format('%.1f', 1, new array);
        if (boolean == 0) goto L52;
        goto L58;
          L52:
          L58:
        return [lambda: makeConcatWithConstants([lambda: makeConcatWithConstants(o3)])];
    }
    
    private void build(SusChunks$Area susChunksArea, int int) {
            // stack=7 locals=22 len=475
        i3 = susChunksArea.chunks.hashCode() * 31 + int + ((java/lang/Integer) this.fill.get()).intValue() * 7 + ((java/lang/Integer) this.edge.get()).intValue();
        if (susChunksArea.builtFor != i3) goto L53;
        return;
          L53:
        susChunksArea.builtFor = i3;
        new java/util/ArrayList();
        o4 = new java/util/ArrayList();
        new java/util/ArrayList();
        o5 = new java/util/ArrayList();
        o6 = susChunksArea.chunks.iterator();
          L85:
        if (o6.hasNext() == 0) goto L307;
        l7 = ((java/lang/Long) o6.next()).longValue();
        i9 = net/minecraft/class_1923.method_8325(l7) * 16;
        i10 = net/minecraft/class_1923.method_8332(l7) * 16;
        i11 = o4.size();
        i12 = 0;
          L142:
        if (i12 > 4) goto L224;
        i13 = 0;
          L151:
        if (i13 > 4) goto L218;
        i14 = i9 + i13 * 4;
        i15 = i10 + i12 * 4;
        new prim array[0] = (float) i14;
        new prim array[1] = dev/sober/modules/SusChunks.top(i14, i15) + 0.05999999865889549;
        new prim array[2] = (float) i15;
        3.add(new prim array);
        i13 += 1;
        goto L151;
          L218:
        i12 += 1;
        goto L142;
          L224:
        i12 = 0;
          L227:
        if (i12 >= 4) goto L304;
        i13 = 0;
          L236:
        if (i13 >= 4) goto L298;
        i14 = i11 + i12 * 5 + i13;
        new prim array[0] = i14;
        new prim array[1] = i14 + 1;
        new prim array[2] = i14 + 6;
        new prim array[3] = i14 + 5;
        4.add(new prim array);
        i13 += 1;
        goto L236;
          L298:
        i12 += 1;
        goto L227;
          L304:
        goto L85;
          L307:
        o4.size() * 3.verts = new prim array;
        o4.size().colors = new prim array;
        o6 = 0;
          L338:
        if (o6 >= o4.size()) goto L378;
        java/lang/System.arraycopy(o4.get(o6), 0, susChunksArea.verts, o6 * 3, 3);
        o6 += 1;
        goto L338;
          L378:
        o5.size() * 4.quads = new prim array;
        o6 = 0;
          L396:
        if (o6 >= o5.size()) goto L436;
        java/lang/System.arraycopy(o5.get(o6), 0, susChunksArea.quads, o6 * 4, 4);
        o6 += 1;
        goto L396;
          L436:
        susChunksArea.quadCount = o5.size();
        new java/util/ArrayList();
        o6 = new java/util/ArrayList();
        l7 = susChunksArea.chunks.iterator();
          L465:
        if (l7.hasNext() == 0) goto L801;
        l8 = ((java/lang/Long) l7.next()).longValue();
        i10 = net/minecraft/class_1923.method_8325(l8);
        i11 = net/minecraft/class_1923.method_8332(l8);
        /* new [I[] */
        new prim array[0] = 0;
        new prim array[1] = 1;
        0[2] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 1;
        1[2] = new prim array;
        new prim array[0] = 1;
        new prim array[1] = 0;
        2[2] = new prim array;
        new prim array[0] = 1;
        new prim array[1] = 0;
        3[2] = new prim array;
        i12 = new array;
        i13 = i12;
        i14 = i13.length;
        i15 = 0;
          L578:
        if (i15 >= i14) goto L798;
        o16 = i13[i15];
        if (susChunksArea.chunks.contains(net/minecraft/class_1923.method_8331(i10 + o16[0], i11 + o16[1])) == 0) goto L622;
        goto L792;
          L622:
        i17 = 0;
          L625:
        if (i17 >= 16) goto L792;
        if (o16[1] == 0) goto L682;
        if (o16[1] <= 0) goto L656;
        goto L657;
          L656:
          L657:
        i21 = 16 + 0;
        i19 = 16 + 0;
        i18 = i10 * 16 + i17;
        i20 = i18 + 2;
        goto L722;
          L682:
        if (o16[0] <= 0) goto L699;
        goto L700;
          L699:
          L700:
        i20 = 16 + 0;
        i18 = 16 + 0;
        i19 = i11 * 16 + i17;
        i21 = i19 + 2;
          L722:
        new prim array[0] = (float) i18;
        new prim array[1] = dev/sober/modules/SusChunks.top(i18, i19) + 0.11999999731779099;
        new prim array[2] = (float) i19;
        new prim array[3] = (float) i20;
        new prim array[4] = dev/sober/modules/SusChunks.top(i20, i21) + 0.11999999731779099;
        new prim array[5] = (float) i21;
        6.add(new prim array);
        i17 += 2;
        goto L625;
          L792:
        i15 += 1;
        goto L578;
          L798:
        goto L465;
          L801:
        o6.size() * 6.edges = new prim array;
        o6.size().edgeAlpha = new prim array;
        l7 = 0;
          L833:
        if (l7 >= o6.size()) goto L883;
        java/lang/System.arraycopy(o6.get(l7), 0, susChunksArea.edges, l7 * 6, 6);
        susChunksArea.edgeAlpha[l7] = 1.0f;
        l7 += 1;
        goto L833;
          L883:
        susChunksArea.edgeCount = o6.size();
        return;
    }
    
    private static float top(int int, int int2) {
            // stack=4 locals=2 len=8
        return (float) dev/sober/modules/SusChunks.mc.field_1687.method_8624(net/minecraft/class_2902$class_2903.field_13203, int, int2);
    }
    
     void onRender(Render3D render3D) {
            // stack=14 locals=12 len=206
        if (dev/sober/modules/SusChunks.mc.field_1724 != null) goto L10;
        return;
          L10:
        i2 = ((dev/sober/render/Color) this.color.get()).packed() & 16777215;
        f3 = (float) java/lang/System.currentTimeMillis() % 100000 / 1000.0;
        f4 = 0.8500000238418579 + 0.15000000596046448 * (float) java/lang/Math.sin((double) f3 * 1.6);
        o5 = this.flags.long2ObjectEntrySet().iterator();
          L75:
        if (o5.hasNext() == 0) goto L207;
        o6 = ((it/unimi/dsi/fastutil/longs/Long2ObjectMap$Entry) o5.next());
        i7 = net/minecraft/class_1923.method_8325(o6.getLongKey());
        i8 = net/minecraft/class_1923.method_8332(o6.getLongKey());
        f9 = ((dev/sober/modules/SusChunks$Flag) o6.getValue()).shown;
        dev/sober/render/ChunkMarker.draw(render3D, i7, i8, (double) ((java/lang/Integer) this.markerY.get()).intValue(), i2, (float) ((java/lang/Integer) this.fill.get()).intValue() / 100.0 * f9 * f4, (float) ((java/lang/Integer) this.edge.get()).intValue() / 100.0 * f9);
        goto L75;
          L207:
        if (((java/lang/Boolean) this.showGeodes.get()).booleanValue() == 0) goto L467;
        o5 = this.reads.values().iterator();
          L237:
        if (o5.hasNext() == 0) goto L467;
        o6 = ((dev/sober/modules/SusChunks$Read) o5.next());
        i7 = o6.geode();
        i8 = o6.m();
        if (i8.known() != 0) goto L287;
        goto L307;
          L287:
        if (Double.compare(i8.low(), this.needed()) < 0) goto L304;
        goto L307;
          L304:
          L307:
        f9 = 11824383;
        new net/minecraft/class_243((double) i7.x(), (double) i7.y(), (double) i7.z());
        d10 = java/lang/Math.max(1.0, dev/sober/modules/SusChunks.mc.field_1724.method_33571().method_1022(new net/minecraft/class_243((double) i7.x(), (double) i7.y(), (double) i7.z())) / 24.0);
        dev/sober/render/Glow.sprite(render3D, 0, (double) i7.x() + 0.5, (double) i7.y() + 0.5, (double) i7.z() + 0.5, 3.0 * d10, 0.0, dev/sober/render/Glow.argb(f9, 0.5), 1);
        dev/sober/render/Glow.sprite(render3D, 5, (double) i7.x() + 0.5, (double) i7.y() + 0.5, (double) i7.z() + 0.5, 1.6 * d10, (double) f3 * 0.4, dev/sober/render/Glow.argb(16777215, 0.800000011920929), 1);
        goto L237;
          L467:
        return;
    }
    
    static void renderHud(class_332 class_332) {
            // stack=14 locals=18 len=311
        o1 = dev/sober/modules/SusChunks.instance;
        if (o1 == null) goto L52;
        if (o1.isActive() == 0) goto L52;
        if (((java/lang/Boolean) o1.labels.get()).booleanValue() == 0) goto L52;
        if (dev/sober/modules/SusChunks.mc.field_1724 == null) goto L52;
        if (dev/sober/modules/SusChunks.mc.field_1690.field_1842 == 0) goto L53;
          L52:
        return;
          L53:
        f2 = (float) class_332.method_51421();
        f3 = (float) class_332.method_51443();
        o4 = dev/sober/modules/SusChunks.mc.field_1724.method_33571();
        i5 = ((dev/sober/render/Color) o1.color.get()).packed() & 16777215;
        new java/util/ArrayList();
        o6 = new java/util/ArrayList();
        o7 = o1.flags.long2ObjectEntrySet().iterator();
          L118:
        if (o7.hasNext() == 0) goto L323;
        o8 = ((it/unimi/dsi/fastutil/longs/Long2ObjectMap$Entry) o7.next());
        o9 = ((dev/sober/modules/SusChunks$Flag) o8.getValue());
        if (o9.tagged != 0) goto L163;
        goto L118;
          L163:
        d10 = (double) net/minecraft/class_1923.method_8325(o8.getLongKey()) * 16 + 8;
        d12 = (double) net/minecraft/class_1923.method_8332(o8.getLongKey()) * 16 + 8;
        d14 = (double) ((java/lang/Integer) o1.markerY.get()).intValue() + 3.0;
        l16 = java/lang/System.currentTimeMillis() - o9.time / 60000;
        new net/minecraft/class_243(d10, d14, d12);
        new net/minecraft/class_243(d10, d14, d12);
        // lcmp l16 <=> 0L
        if (cmp <= 0) goto L300;
        goto L303;
          L300:
          L303:
        dev/sober/modules/SusChunks.tag(f2, f3, new net/minecraft/class_243(d10, d14, d12), o9.name, java/lang/Math.round(o4.method_1022(new net/minecraft/class_243(d10, d14, d12))), [lambda: makeConcatWithConstants(o9.sub, [lambda: makeConcatWithConstants(l16)], '')], i5, o9.shown, o6);
        goto L118;
          L323:
        if (((java/lang/Boolean) o1.showGeodes.get()).booleanValue() == 0) goto L749;
        o7 = o1.reads.values().iterator();
          L353:
        if (o7.hasNext() == 0) goto L749;
        o8 = ((dev/sober/modules/SusChunks$Read) o7.next());
        o9 = o8.geode();
        d10 = o8.m();
        if (Double.compare(o4.method_1028((double) o9.x(), (double) o9.y(), (double) o9.z()), 14400.0) <= 0) goto L422;
        goto L353;
          L422:
        o11 = [lambda: makeConcatWithConstants(java/lang/Math.round(d10.grownShare() * 100.0))];
        if (d10.seen() != 0) goto L513;
        d12 = 'Geode · under the fake layer';
        new net/minecraft/class_243((double) o9.x() + 0.5, (double) o9.y() + 2.0, (double) o9.z() + 0.5);
        dev/sober/modules/SusChunks.tag(class_332, f2, f3, new net/minecraft/class_243((double) o9.x() + 0.5, (double) o9.y() + 2.0, (double) o9.z() + 0.5), d12, 'go below Y 16 near it to read it', 9208480, 0.75, o6);
        goto L353;
          L513:
        if (d10.known() != 0) goto L536;
        goto L572;
          L536:
        if (d10.full() == 0) goto L554;
        goto L559;
          L554:
          L559:
          L572:
        d12 = [lambda: makeConcatWithConstants(d10.low(), dev/sober/modules/SusChunks.hours(d10.hours(), d10.full()))];
        if (d10.known() == 0) goto L628;
        if (d10.full() != 0) goto L628;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(d10.low());
        new array[1] = java/lang/Double.valueOf(d10.high());
        goto L631;
          L628:
          L631:
        if (d10.grew() <= 0) goto L657;
        goto L660;
          L657:
          L660:
        if (d10.mined() <= 0) goto L681;
        goto L684;
          L681:
          L684:
        o13 = [lambda: makeConcatWithConstants([lambda: makeConcatWithConstants(d10.grew())], '', [lambda: makeConcatWithConstants(d10.mined())], '')];
        new net/minecraft/class_243((double) o9.x() + 0.5, (double) o9.y() + 2.0, (double) o9.z() + 0.5);
        dev/sober/modules/SusChunks.tag(class_332, f2, f3, new net/minecraft/class_243((double) o9.x() + 0.5, (double) o9.y() + 2.0, (double) o9.z() + 0.5), d12, o13, 11824383, 0.8999999761581421, o6);
        goto L353;
          L749:
        return;
    }
    
    private static void tag(class_332 class_332, float float, float float2, class_243 class_243, String s, String s2, int int, float float3, List list) {
            // stack=9 locals=18 len=245
        o9 = dev/sober/gui/WorldLabel.project(dev/sober/modules/SusChunks.mc, class_243, float, float2);
        if (o9 == null) goto L25;
        if (Float.compare(float3, 0.05000000074505806) >= 0) goto L26;
          L25:
        return;
          L26:
        f10 = dev/sober/gui/CrispText.width(s, 'inter-bold.ttf', 6.199999809265137, 0.0f);
        f11 = dev/sober/gui/CrispText.width(s2, 'inter-regular.ttf', 5.400000095367432, 0.0f);
        f12 = f10 + f11 + 26.0;
        f13 = 14.0;
        f14 = o9[0] - f12 / 2.0f;
        f15 = o9[1] - f13 / 2.0f;
        o16 = list.iterator();
          L101:
        if (o16.hasNext() == 0) goto L195;
        o17 = (([F) o16.next());
        if (Float.compare(f14, o17[0] + o17[2] + 3.0) >= 0) goto L192;
        if (Float.compare(o17[0], f14 + f12 + 3.0) >= 0) goto L192;
        if (Float.compare(f15, o17[1] + o17[3] + 2.0f) >= 0) goto L192;
        if (Float.compare(o17[1], f15 + f13 + 2.0f) >= 0) goto L192;
        return;
          L192:
        goto L101;
          L195:
        new prim array[0] = f14;
        new prim array[1] = f15;
        new prim array[2] = f12;
        new prim array[3] = f13;
        4.add(new prim array);
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(f14), java/lang/Math.round(f15), java/lang/Math.round(f12), java/lang/Math.round(f13), 7, java/lang/Math.round(float3 * 185.0) << 24 | 1053208);
        dev/sober/gui/Smooth.outline(class_332, java/lang/Math.round(f14), java/lang/Math.round(f15), java/lang/Math.round(f12), java/lang/Math.round(f13), 7, java/lang/Math.round(float3 * 130.0) << 24 | int);
        dev/sober/gui/Smooth.softDot(class_332, f14 + 8.0, f15 + f13 / 2.0f, 4.5, java/lang/Math.round(float3 * 110.0) << 24 | int);
        dev/sober/gui/Smooth.softDot(class_332, f14 + 8.0, f15 + f13 / 2.0f, 2.0f, java/lang/Math.round(float3 * 255.0) << 24 | int);
        dev/sober/gui/CrispText.draw(class_332, s, 'inter-bold.ttf', f14 + 14.0, f15 + 9.399999618530273, 6.199999809265137, 0.0f, java/lang/Math.round(float3 * 255.0) << 24 | 16119546);
        dev/sober/gui/CrispText.draw(class_332, s2, 'inter-regular.ttf', f14 + 20.0 + f10, f15 + 9.199999809265137, 5.400000095367432, 0.0f, java/lang/Math.round(float3 * 160.0) << 24 | 16777215);
        return;
    }
    
     String getInfoString() {
            // stack=3 locals=4 len=54
        if (dev/sober/util/SeedWorld.ready() != 0) goto L10;
        return 'loading seed';
          L10:
        i1 = 0;
        o2 = this.reads.values().iterator();
          L25:
        if (o2.hasNext() == 0) goto L65;
        o3 = ((dev/sober/modules/SusChunks$Read) o2.next());
        if (o3.m().known() == 0) goto L59;
        goto L60;
          L59:
          L60:
        i1 = 1 + 0;
        goto L25;
          L65:
        if (this.working <= 0) goto L89;
        goto L92;
          L89:
          L92:
        o2 = [lambda: makeConcatWithConstants(this.total, [lambda: makeConcatWithConstants(this.working)], '')];
        if (this.flags.isEmpty() == 0) goto L112;
        goto L125;
          L112:
          L125:
        return [lambda: makeConcatWithConstants(this.flags.size(), o2)];
    }
    
     String report() {
            // stack=8 locals=8 len=211
        new java/lang/StringBuilder();
        o1 = new java/lang/StringBuilder();
        o2 = this.reads.values().iterator();
          L21:
        if (o2.hasNext() == 0) goto L236;
        o3 = ((dev/sober/modules/SusChunks$Read) o2.next());
        o4 = o3.m();
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(o3.geode().x());
        new array[1] = java/lang/Integer.valueOf(o3.geode().y());
        new array[2] = java/lang/Integer.valueOf(o3.geode().z());
        new array[3] = java/lang/Integer.valueOf(o4.seen());
        new array[4] = java/lang/Integer.valueOf(o4.useful());
        new array[5] = java/lang/Integer.valueOf(o4.grownSpots());
        new array[6] = java/lang/Integer.valueOf(o4.grew());
        new array[7] = java/lang/Integer.valueOf(o4.empty());
        new array[8] = java/lang/Integer.valueOf(o4.mined());
        new array[9] = java/lang/Integer.valueOf(o4.confirmed());
        new array[10] = java/lang/Integer.valueOf(o4.wrong());
        new array[11] = java/lang/Double.valueOf(o4.hours());
        new array[12] = java/lang/Double.valueOf(o4.low());
        new array[13] = java/lang/Double.valueOf(o4.high());
        java/util/Locale.ROOT.append(java/lang/String.format(' [geode %d %d %d seen %d useful %d full %d grew %d empty %d mined %d confirmed %d wrong %d hours %.2f (%.2f-%.2f)]', 14, new array));
        goto L21;
          L236:
        o2 = this.areas.iterator();
          L246:
        if (o2.hasNext() == 0) goto L440;
        o3 = ((dev/sober/modules/SusChunks$Area) o2.next());
        new java/lang/StringBuilder();
        o4 = new java/lang/StringBuilder();
        o5 = o3.chunks.iterator();
          L283:
        if (o5.hasNext() == 0) goto L340;
        l6 = ((java/lang/Long) o5.next()).longValue();
        o4.append(32).append(net/minecraft/class_1923.method_8325(l6)).append(44).append(net/minecraft/class_1923.method_8332(l6));
        goto L283;
          L340:
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(o3.cx);
        new array[1] = java/lang/Double.valueOf(o3.cz);
        new array[2] = java/lang/Integer.valueOf(o3.chunks.size());
        new array[3] = java/lang/Double.valueOf(o3.hours);
        if (o3.atLeast == 0) goto L410;
        goto L413;
          L410:
          L413:
        4['+'] = '';
        new array[5] = java/lang/Integer.valueOf(o3.geodes);
        new array[6] = o4;
        ' {AREA %.0f %.0f chunks %d hours %.1f%s geodes %d:%s}'.append(java/lang/String.format(7, new array, new array));
        goto L246;
          L440:
        return o1.toString();
    }
    
    private static /*syn*/ long[] lambda$silentGeodes$5(long long) {
            // stack=1 locals=2 len=3
        return new prim array;
    }
    
    private static /*syn*/ int[] lambda$addLights$4(long long) {
            // stack=1 locals=2 len=3
        return new prim array;
    }
    
    private static /*syn*/ String lambda$biome$3(class_5321 class_5321) {
            // stack=1 locals=1 len=4
        return class_5321.method_29177().method_12832();
    }
    
    private static /*syn*/ boolean lambda$onTick$2(long long, int int, Long2ObjectMap$Entry long2ObjectMapEntry) {
            // stack=6 locals=4 len=44
        // lcmp long - ((dev/sober/modules/SusChunks$Flag) long2ObjectMapEntry.getValue()).time <=> 1800000
        if (cmp > 0) goto L88;
        if (Double.compare(java/lang/Math.max(java/lang/Math.abs((double) net/minecraft/class_1923.method_8325(long2ObjectMapEntry.getLongKey()) * 16 + 8 - dev/sober/modules/SusChunks.mc.field_1724.method_23317()), java/lang/Math.abs((double) net/minecraft/class_1923.method_8332(long2ObjectMapEntry.getLongKey()) * 16 + 8 - dev/sober/modules/SusChunks.mc.field_1724.method_23321())), (double) int) <= 0) goto L92;
          L88:
        goto L93;
          L92:
          L93:
        return 0;
    }
    
    private static /*syn*/ boolean lambda$onTick$1(int int, int int2, int int3, Long2ObjectMap$Entry long2ObjectMapEntry) {
            // stack=3 locals=4 len=21
        if (java/lang/Math.max(java/lang/Math.abs(net/minecraft/class_1923.method_8325(long2ObjectMapEntry.getLongKey()) - int), java/lang/Math.abs(net/minecraft/class_1923.method_8332(long2ObjectMapEntry.getLongKey()) - int2)) <= int3 + 2) goto L41;
        goto L42;
          L41:
          L42:
        return 0;
    }
    
    private static /*syn*/ int lambda$onTick$0(int[] intArr) {
            // stack=4 locals=1 len=16
        return intArr[0] * intArr[0] + intArr[1] * intArr[1];
    }
}
