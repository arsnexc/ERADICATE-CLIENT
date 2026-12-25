// === dusk/cord/FieldKit   (dusk/cord/FieldKit.class)
final class FieldKit extends java/lang/Object implements net/fabricmc/api/ClientModInitializer {
    static FieldKit kit;
    static final String STORAGE;
    static final String MORE;
    final FieldKit$Storage storage;
    final FieldKit$Blocks blocks;
    final FieldKit$Debug debug;
    final FieldKit$Activity activity;
    final List lenses;
    final Path file;
     Object world;
     int scan;
     int tick;
     long lastLog;
    final Map previous;
    final Map marks;
    final Map plants;
    private static class_243 forward;
    private static class_243 left;
    private static class_243 up;
    private static double unit;
    
     void <init>() {
            // stack=5 locals=1 len=55
        super();
        new dusk/cord/FieldKit$Storage();
        this.storage = new dusk/cord/FieldKit$Storage();
        new dusk/cord/FieldKit$Blocks();
        this.blocks = new dusk/cord/FieldKit$Blocks();
        new dusk/cord/FieldKit$Debug();
        this.debug = new dusk/cord/FieldKit$Debug();
        new dusk/cord/FieldKit$Activity();
        this.activity = new dusk/cord/FieldKit$Activity();
        this.lenses = java/util/List.of(this.storage, this.blocks, this.debug, this.activity);
        this.file = net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-field-kit.json');
        new java/util/LinkedHashMap();
        this.previous = new java/util/LinkedHashMap();
        new java/util/LinkedHashMap();
        this.marks = new java/util/LinkedHashMap();
        new java/util/LinkedHashMap();
        this.plants = new java/util/LinkedHashMap();
        return;
    }
    
    static class_310 game() {
            // stack=1 locals=0 len=2
        return net/minecraft/class_310.method_1551();
    }
    
    static String family(String s) {
            // stack=3 locals=3 len=277
        if (s.endsWith('shulker_box') == 0) goto L12;
        return 'Shulkers';
          L12:
        if (s.endsWith('_sign') == 0) goto L24;
        return 'Signs';
          L24:
        if (s.endsWith('_bed') == 0) goto L36;
        return 'Beds';
          L36:
        if (s.endsWith('_piston') != 0) goto L54;
        if (s.equals('piston') == 0) goto L57;
          L54:
        return 'Pistons';
          L57:
        if (s.equals('blast_furnace') != 0) goto L75;
        if (s.equals('smoker') == 0) goto L78;
          L75:
        return 'Furnaces';
          L78:
        if (s.endsWith('_ore') == 0) goto L110;
        s = s.replace('deepslate_', '').replace('nether_gold', 'gold').replace('_ore', '');
          L110:
        o1 = s;
        i2 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o1.equals('chest') == 0) goto L694;
        i2 = 0;
        goto L694;
        if (o1.equals('trapped_chest') == 0) goto L694;
        i2 = 1;
        goto L694;
        if (o1.equals('ender_chest') == 0) goto L694;
        i2 = 2;
        goto L694;
        if (o1.equals('barrel') == 0) goto L694;
        i2 = 3;
        goto L694;
        if (o1.equals('hopper') == 0) goto L694;
        i2 = 4;
        goto L694;
        if (o1.equals('furnace') == 0) goto L694;
        i2 = 5;
        goto L694;
        if (o1.equals('dispenser') == 0) goto L694;
        i2 = 6;
        goto L694;
        if (o1.equals('dropper') == 0) goto L694;
        i2 = 7;
        goto L694;
        if (o1.equals('spawner') == 0) goto L694;
        i2 = 8;
        goto L694;
        if (o1.equals('trial_spawner') == 0) goto L694;
        i2 = 9;
        goto L694;
        if (o1.equals('enchanting_table') == 0) goto L694;
        i2 = 10;
        goto L694;
        if (o1.equals('brewing_stand') == 0) goto L694;
        i2 = 11;
        goto L694;
        if (o1.equals('ancient_debris') == 0) goto L694;
        i2 = 12;
        goto L694;
        if (o1.equals('nether_portal') == 0) goto L694;
        i2 = 13;
        goto L694;
        if (o1.equals('crafting_table') == 0) goto L694;
        i2 = 14;
        goto L694;
        if (o1.equals('beacon') == 0) goto L694;
        i2 = 15;
        goto L694;
        if (o1.equals('obsidian') == 0) goto L694;
        i2 = 16;
        goto L694;
        if (o1.equals('diamond') == 0) goto L694;
        i2 = 17;
        goto L694;
        if (o1.equals('gold') == 0) goto L694;
        i2 = 18;
        goto L694;
        if (o1.equals('redstone') == 0) goto L694;
        i2 = 19;
        goto L694;
        if (o1.equals('iron') == 0) goto L694;
        i2 = 20;
        goto L694;
        if (o1.equals('copper') == 0) goto L694;
        i2 = 21;
        goto L694;
        if (o1.equals('coal') == 0) goto L694;
        i2 = 22;
        goto L694;
        if (o1.equals('emerald') == 0) goto L694;
        i2 = 23;
        goto L694;
        if (o1.equals('lapis') == 0) goto L694;
        i2 = 24;
          L694:
        switch (i2) {
          // (switch bodies unparsed)
        }
          L808:
        goto L919;
          L813:
        goto L919;
          L818:
        goto L919;
          L824:
        goto L919;
          L830:
        goto L919;
          L836:
        goto L919;
          L841:
        goto L919;
          L847:
        goto L919;
          L853:
        goto L919;
          L859:
        goto L919;
          L865:
        goto L919;
          L871:
        goto L919;
          L877:
        goto L919;
          L883:
        goto L919;
          L889:
        goto L919;
          L895:
        goto L919;
          L916:
          L919:
        return 'Other entities';
    }
    
     void onInitializeClient() {
            // stack=3 locals=7 len=105
        new com/google/gson/JsonObject();
        o1 = new com/google/gson/JsonObject();
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.exists(0, new array) == 0) goto L36;
        o1 = com/google/gson/JsonParser.parseString(java/nio/file/Files.readString(this.file)).getAsJsonObject();
          L36:
        goto L40;
        o2 = this.file;
          L40:
        o2 = this.lenses.iterator();
          L50:
        if (o2.hasNext() == 0) goto L237;
        o3 = ((dusk/cord/FieldKit$Lens) o2.next());
        dev/sober/SoberClient.MODULES.add(o3);
        if (o1.has(o3.name) == 0) goto L181;
        o4 = o1.getAsJsonObject(o3.name);
        o5 = o3.getSettings().iterator();
          L108:
        if (o5.hasNext() == 0) goto L161;
        o6 = ((dev/sober/setting/Setting) o5.next());
        if (o4.has(o6.name) == 0) goto L158;
        o6.load(o4.get(o6.name));
          L158:
        goto L108;
          L161:
        o3.setEnabledSilently(o4.get('enabled').getAsBoolean());
        goto L181;
        o4 = <stack-empty>;
          L181:
        o3.refresh();
        o4 = o3.getSettings().iterator();
          L196:
        if (o4.hasNext() == 0) goto L234;
        o5 = ((dev/sober/setting/Setting) o4.next());
        o5.onChanged([lambda: accept(this, o3)]);
        goto L196;
          L234:
        goto L50;
          L237:
        dusk/cord/FieldKit.kit = this;
        net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents.END_CLIENT_TICK.register([lambda: onEndTick(this)]);
        net/fabricmc/fabric/api/client/rendering/v1/world/WorldRenderEvents.END_MAIN.register([lambda: endMain(this)]);
        return;
    }
    
     void save() {
            // stack=3 locals=7 len=73
        new com/google/gson/JsonObject();
        o1 = new com/google/gson/JsonObject();
        o2 = this.lenses.iterator();
          L18:
        if (o2.hasNext() == 0) goto L149;
        o3 = ((dusk/cord/FieldKit$Lens) o2.next());
        new com/google/gson/JsonObject();
        o4 = new com/google/gson/JsonObject();
        o4.addProperty('enabled', java/lang/Boolean.valueOf(o3.isActive()));
        o5 = o3.getSettings().iterator();
          L72:
        if (o5.hasNext() == 0) goto L136;
        o6 = ((dev/sober/setting/Setting) o5.next());
        if (o6 == this.activity.mark) goto L133;
        if (o6 == this.activity.clear) goto L133;
        o4.add(o6.name, o6.save());
          L133:
        goto L72;
          L136:
        o1.add(o3.name, o4);
        goto L18;
          L149:
        /* new java/nio/file/OpenOption[] */
        java/nio/file/Files.writeString(o1.toString(), 0, new array);
        goto L176;
        o2 = this.file;
        java/lang/System.err.println(o2);
          L176:
        return;
    }
    
     void reset() {
            // stack=1 locals=1 len=7
        this.marks.clear();
        this.plants.clear();
        return;
    }
    
    static void say(String s) {
            // stack=3 locals=1 len=7
        dusk/cord/FieldKit.game().field_1724.method_7353(net/minecraft/class_2561.method_43470(s), 0);
        return;
    }
    
    static boolean near(class_2338 class_2338, int int) {
            // stack=4 locals=2 len=15
        if (Double.compare(dusk/cord/FieldKit.game().field_1724.method_24515().method_10262(class_2338), (double) int * int) > 0) goto L25;
        goto L26;
          L25:
          L26:
        return 0;
    }
    
    static void put(FieldKit$Lens fieldKitLens, class_2338 class_2338, String s) {
            // stack=3 locals=3 len=27
        if (s == null) goto L64;
        if (dusk/cord/FieldKit.near(class_2338, ((java/lang/Integer) fieldKitLens.range.get()).intValue()) == 0) goto L64;
        if (fieldKitLens.boxes.size() >= ((java/lang/Integer) fieldKitLens.limit.get()).intValue()) goto L64;
        fieldKitLens.boxes.put(class_2338.method_10062(), s);
          L64:
        return;
    }
    
    static int spread(int int) {
            // stack=2 locals=1 len=15
        if (int % 2 != 0) goto L12;
        goto L18;
          L12:
          L18:
        return (-int + 1) / 2;
    }
    
     void step() {
            // stack=6 locals=29 len=535
        o1 = dusk/cord/FieldKit.game();
        if (this.world == o1.field_1687) goto L82;
        this.world = o1.field_1687;
        this.reset();
        this.previous.clear();
        this.scan = 0;
        o2 = this.lenses.iterator();
          L51:
        if (o2.hasNext() == 0) goto L82;
        o3 = ((dusk/cord/FieldKit$Lens) o2.next());
        o3.boxes.clear();
        goto L51;
          L82:
        if (this.world == null) goto L96;
        if (o1.field_1724 != null) goto L97;
          L96:
        return;
          L97:
        o2 = o1.field_1724.method_24515();
        o3 = java/lang/System.nanoTime();
        if (((java/lang/Boolean) this.activity.clear.get()).booleanValue() == 0) goto L146;
        this.reset();
        this.activity.clear.set(java/lang/Boolean.valueOf(0));
          L146:
        if (((java/lang/Boolean) this.activity.mark.get()).booleanValue() == 0) goto L206;
        this.activity.mark.set(java/lang/Boolean.valueOf(0));
        if (this.activity.isActive() == 0) goto L200;
        this.mark(o2, 'Manual');
        goto L206;
          L200:
        dusk/cord/FieldKit.say('Enable Activity Inspector first.');
          L206:
        if (this.activity.isActive() == 0) goto L320;
          L216:
        if (this.marks.size() <= ((java/lang/Integer) this.activity.limit.get()).intValue()) goto L276;
        this.marks.remove(this.marks.keySet().iterator().next());
        goto L216;
          L276:
        this.marks.values().removeIf([lambda: test(this, o3)]);
        this.plants.values().removeIf([lambda: test(this, o3)]);
          L320:
        i5 = 0;
        o6 = this.lenses.iterator();
          L334:
        if (o6.hasNext() == 0) goto L397;
        o7 = ((dusk/cord/FieldKit$Lens) o6.next());
        if (o7 == this.activity) goto L394;
        if (o7.isActive() == 0) goto L394;
        i5 = java/lang/Math.max(i5, ((java/lang/Integer) o7.range.get()).intValue());
          L394:
        goto L334;
          L397:
        if (i5 != 0) goto L403;
        return;
          L403:
        this.tick + 1.tick = this.tick + 1;
        if (this % 10 != 1) goto L498;
        o6 = this.lenses.iterator();
          L432:
        if (o6.hasNext() == 0) goto L498;
        o7 = ((dusk/cord/FieldKit$Lens) o6.next());
        if (o7 == this.activity) goto L495;
        if (o7.isActive() == 0) goto L495;
        o7.boxes.keySet().removeIf([lambda: test(o7, o1)]);
          L495:
        goto L432;
          L498:
        o6 = i5 + 15 / 16 * 2 + 1;
        o7 = o6 * o6;
        i8 = java/lang/Math.min(o1.field_1687.method_31597(), o2.method_10264() + i5 >> 4);
        i9 = java/lang/Math.max(o1.field_1687.method_32891(), o2.method_10264() - i5 >> 4);
        if (i8 >= i9) goto L569;
        return;
          L569:
        i10 = o7 * i8 - i9 + 1;
        i11 = 0;
        i12 = 0;
          L587:
        if (i12 >= java/lang/Math.min(i10, 48)) goto L1241;
        i13 = this.scan % i10;
        this.scan = i13 + 1 % i10;
        i14 = o2.method_10263() >> 4 + dusk/cord/FieldKit.spread(i13 % o6);
        i15 = o2.method_10260() >> 4 + dusk/cord/FieldKit.spread(i13 / o6 % o6);
        i16 = i9 + java/lang/Math.floorMod(o2.method_10264() >> 4 - i9 + dusk/cord/FieldKit.spread(i13 / o7), i8 - i9 + 1);
        o17 = o1.field_1687.method_2935().method_2857(i14, i15, net/minecraft/class_2806.field_12803, 0);
        if (o17 != null) goto L717;
        goto L1235;
          L717:
        if (i13 >= o7) goto L853;
        o18 = o17.method_12214().entrySet().iterator();
          L741:
        if (o18.hasNext() == 0) goto L853;
        o19 = ((java/util/Map$Entry) o18.next());
        o20 = ((net/minecraft/class_2586) o19.getValue()).method_11010();
        if (this.storage.isActive() == 0) goto L814;
        dusk/cord/FieldKit.put(this.storage, ((net/minecraft/class_2338) o19.getKey()), this.storage.match(o20));
          L814:
        if (this.debug.isActive() == 0) goto L850;
        dusk/cord/FieldKit.put(this.debug, ((net/minecraft/class_2338) o19.getKey()), this.debug.match(o20));
          L850:
        goto L741;
          L853:
        if (this.blocks.isActive() == 0) goto L898;
        if (this.blocks.boxes.size() >= ((java/lang/Integer) this.blocks.limit.get()).intValue()) goto L898;
        goto L899;
          L898:
          L899:
        o18 = 0;
        if (this.storage.isActive() == 0) goto L990;
        if (((java/lang/Boolean) ((dev/sober/setting/Setting) this.storage.include.get('Pistons')).get()).booleanValue() != 0) goto L955;
        if (this.storage.ids.isEmpty() != 0) goto L990;
          L955:
        if (this.storage.boxes.size() >= ((java/lang/Integer) this.storage.limit.get()).intValue()) goto L990;
        goto L991;
          L990:
          L991:
        o19 = 0;
        if (o18 != 0) goto L1006;
        if (o19 != 0) goto L1006;
        goto L1235;
          L1006:
        o20 = o17.method_38259(o1.field_1687.method_31603(i16));
        if (o20.method_38292() != 0) goto L1235;
        if (o20.method_19523([lambda: test(this, o18, o19)]) != 0) goto L1051;
        goto L1235;
          L1051:
        i21 = 0;
          L1054:
        if (i21 >= 4096) goto L1223;
        i22 = i21 & 15;
        i23 = i21 >> 8;
        i24 = i21 >> 4 & 15;
        o25 = o20.method_12254(i22, i23, i24);
        if (o25.method_26215() == 0) goto L1109;
        goto L1217;
          L1109:
        if (o18 == 0) goto L1126;
        goto L1127;
          L1126:
          L1127:
        o26 = null;
        if (o19 == 0) goto L1146;
        goto L1147;
          L1146:
          L1147:
        o27 = null;
        if (o26 != null) goto L1162;
        if (o27 != null) goto L1162;
        goto L1217;
          L1162:
        new net/minecraft/class_2338(i14 * 16 + i22, i16 * 16 + i23, i15 * 16 + i24);
        o28 = new net/minecraft/class_2338(i14 * 16 + i22, i16 * 16 + i23, i15 * 16 + i24);
        dusk/cord/FieldKit.put(this.blocks, o28, o26);
        dusk/cord/FieldKit.put(this.storage, o28, o27);
          L1217:
        i21 += 1;
        goto L1054;
          L1223:
        i11 += 1;
        if (i11 != 2) goto L1235;
        goto L1241;
          L1235:
        i12 += 1;
        goto L587;
          L1241:
        return;
    }
    
     void mark(class_2338 class_2338, String s) {
            // stack=6 locals=4 len=55
        new net/minecraft/class_2338(class_2338.method_10263() & -16, 0, class_2338.method_10260() & -16);
        o3 = new net/minecraft/class_2338(class_2338.method_10263() & -16, 0, class_2338.method_10260() & -16);
        if (this.marks.put(o3, java/lang/Long.valueOf(java/lang/System.nanoTime())) != null) goto L78;
        if (((java/lang/Boolean) this.activity.alerts.get()).booleanValue() == 0) goto L78;
        dusk/cord/FieldKit.say([lambda: makeConcatWithConstants(s, o3.method_10263(), o3.method_10260())]);
          L78:
        if (this.marks.size() <= ((java/lang/Integer) this.activity.limit.get()).intValue()) goto L138;
        this.marks.remove(this.marks.keySet().iterator().next());
        goto L78;
          L138:
        return;
    }
    
    static boolean plant(String s) {
            // stack=2 locals=1 len=12
        if (s.equals('short_grass') != 0) goto L20;
        if (s.equals('tall_grass') == 0) goto L24;
          L20:
        goto L25;
          L24:
          L25:
        return 0;
    }
    
    static void change(class_2338 class_2338, class_2680 class_2680, class_2680 class_26802) {
            // stack=6 locals=12 len=196
        o3 = dusk/cord/FieldKit.kit;
        if (o3 == null) goto L35;
        if (dusk/cord/FieldKit.game().field_1724 == null) goto L35;
        if (class_2680 == class_26802) goto L35;
        if (o3.world == dusk/cord/FieldKit.game().field_1687) goto L36;
          L35:
        return;
          L36:
        o4 = o3.activity;
        if (o4.isActive() != 0) goto L51;
        return;
          L51:
        o5 = dusk/cord/FieldKit.game().field_1724.method_24515();
        if (java/lang/Math.abs(o5.method_10264() - class_2338.method_10264()) > ((java/lang/Integer) o4.vertical.get()).intValue()) goto L152;
        if (java/lang/Math.abs(o5.method_10263() - class_2338.method_10263()) > ((java/lang/Integer) o4.range.get()).intValue()) goto L152;
        if (java/lang/Math.abs(o5.method_10260() - class_2338.method_10260()) <= ((java/lang/Integer) o4.range.get()).intValue()) goto L153;
          L152:
        return;
          L153:
        o6 = net/minecraft/class_7923.field_41175.method_10221(class_26802.method_26204()).method_12832();
        if (((java/lang/Boolean) o4.kelp.get()).booleanValue() == 0) goto L217;
        if (o6.equals('kelp') != 0) goto L209;
        if (o6.equals('kelp_plant') == 0) goto L217;
          L209:
        o3.mark(class_2338, 'Kelp');
          L217:
        if (((java/lang/Boolean) o4.grass.get()).booleanValue() == 0) goto L253;
        if (o6.equals('grass_block') == 0) goto L253;
        o3.mark(class_2338, 'Grass block');
          L253:
        if (((java/lang/Boolean) o4.plants.get()).booleanValue() == 0) goto L507;
        if (dusk/cord/FieldKit.plant(o6) == 0) goto L507;
        if (dusk/cord/FieldKit.plant(net/minecraft/class_7923.field_41175.method_10221(class_2680.method_26204()).method_12832()) != 0) goto L507;
        l7 = java/lang/System.nanoTime();
        o3.plants.put(class_2338.method_10062(), java/lang/Long.valueOf(l7));
          L323:
        if (o3.plants.size() <= 512) goto L370;
        o3.plants.remove(o3.plants.keySet().iterator().next());
        goto L323;
          L370:
        i9 = 0;
        o10 = o3.plants.entrySet().iterator();
          L389:
        if (o10.hasNext() == 0) goto L507;
        o11 = ((java/util/Map$Entry) o10.next());
        // lcmp l7 - ((java/lang/Long) o11.getValue()).longValue() <=> (long) ((java/lang/Integer) o4.window.get()).intValue() * 1000000000
        if (cmp > 0) goto L504;
        if (Double.compare(((net/minecraft/class_2338) o11.getKey()).method_10262(class_2338), 64.0) > 0) goto L504;
        i9 += 1;
        if (i9 < ((java/lang/Integer) o4.amount.get()).intValue()) goto L504;
        o3.mark(class_2338, 'Grass patch');
        goto L507;
          L504:
        goto L389;
          L507:
        return;
    }
    
    static void update(class_2622 class_2622) {
            // stack=6 locals=9 len=138
        o1 = dusk/cord/FieldKit.kit;
        if (o1 == null) goto L26;
        if (dusk/cord/FieldKit.game().field_1724 == null) goto L26;
        if (dusk/cord/FieldKit.game().field_1687 != null) goto L27;
          L26:
        return;
          L27:
        o2 = o1.debug;
        o3 = class_2622.method_11293();
        if (o2.isActive() == 0) goto L93;
        if (((java/lang/Boolean) o2.updates.get()).booleanValue() == 0) goto L93;
        if (dusk/cord/FieldKit.near(o3, ((java/lang/Integer) o2.range.get()).intValue()) == 0) goto L93;
        if (dusk/cord/FieldKit.game().field_1687.method_22340(o3) != 0) goto L94;
          L93:
        return;
          L94:
        o4 = dusk/cord/FieldKit.game().field_1687.method_8320(o3);
        if (o2.match(o4) != null) goto L116;
        return;
          L116:
        /* new java/lang/Object[] */
        new array[0] = class_2622.method_11291();
        new array[1] = class_2622.method_11290();
        i5 = java/util/Objects.hash(new array);
        if (((java/lang/Boolean) o2.unique.get()).booleanValue() == 0) goto L185;
        if (java/util/Objects.equals(o1.previous.put(o3.method_10062(), java/lang/Integer.valueOf(i5)), java/lang/Integer.valueOf(i5)) == 0) goto L185;
        return;
          L185:
        if (o1.previous.size() <= 512) goto L229;
        o1.previous.remove(o1.previous.keySet().iterator().next());
          L229:
        l6 = java/lang/System.nanoTime();
        // lcmp l6 - o1.lastLog <=> 300000000
        if (cmp >= 0) goto L249;
        return;
          L249:
        o1.lastLog = l6;
        if (((java/lang/Boolean) o2.nbt.get()).booleanValue() == 0) goto L281;
        goto L283;
          L281:
          L283:
        o8 = '';
        dusk/cord/FieldKit.say([lambda: makeConcatWithConstants(net/minecraft/class_7923.field_41175.method_10221(o4.method_26204()).method_12832(), o3.method_23854(), o8.substring(0, java/lang/Math.min(o8.length(), 160)))]);
        return;
    }
    
    private static class_243 vector(Vector3fc vector3fc) {
            // stack=8 locals=1 len=13
        new net/minecraft/class_243((double) vector3fc.x(), (double) vector3fc.y(), (double) vector3fc.z());
        return new net/minecraft/class_243((double) vector3fc.x(), (double) vector3fc.y(), (double) vector3fc.z());
    }
    
     void render(class_243 class_243) {
            // stack=11 locals=14 len=321
        o2 = dusk/cord/FieldKit.game();
        if (o2.field_1687 == null) goto L39;
        if (this.world != o2.field_1687) goto L39;
        if (o2.field_1724 == null) goto L39;
        if (o2.field_1690.field_1842 == 0) goto L40;
          L39:
        return;
          L40:
        o3 = o2.field_1773.method_19418();
        if (class_243 != null) goto L53;
        return;
          L53:
        dusk/cord/FieldKit.forward = dusk/cord/FieldKit.vector(o3.method_19335());
        dusk/cord/FieldKit.left = dusk/cord/FieldKit.vector(o3.method_35689());
        dusk/cord/FieldKit.up = dusk/cord/FieldKit.vector(o3.method_19336());
        dusk/cord/FieldKit.unit = java/lang/Math.tan(java/lang/Math.toRadians((double) ((java/lang/Integer) o2.field_1690.method_41808().method_41753()).intValue() * 0.5)) / (double) java/lang/Math.max(1, o2.method_22683().method_4506());
        f4 = o3.method_55437();
        o5 = o2.field_1724.method_5836(f4);
        o6 = o5.method_1020(class_243);
        if (o3.method_19333() != 0) goto L170;
        if (Double.compare(o6.method_1027(), 0.09) <= 0) goto L174;
          L170:
        goto L175;
          L174:
          L175:
        i7 = 0;
        if (i7 != 0) goto L268;
        o8 = dev/sober/SoberClient.MODULES.all().iterator();
          L195:
        if (o8.hasNext() == 0) goto L268;
        o9 = ((dev/sober/module/Module) o8.next());
        if (o9.isActive() == 0) goto L265;
        if (o9.getClass().getSimpleName().equals('Freecam') != 0) goto L259;
        if (o9.getClass().getSimpleName().equals('Freelook') == 0) goto L265;
          L259:
        i7 = 1;
        goto L268;
          L265:
        goto L195;
          L268:
        if (i7 == 0) goto L286;
        goto L295;
          L286:
          L295:
        o6 = dusk/cord/FieldKit.forward.method_1021(0.8);
        o8 = null;
        o9 = this.lenses.iterator();
          L311:
        if (o9.hasNext() == 0) goto L795;
        o10 = ((dusk/cord/FieldKit$Lens) o9.next());
        if (o10.isActive() != 0) goto L344;
        goto L311;
          L344:
        if (o10 != this.activity) goto L615;
        if (((java/lang/Boolean) this.activity.show.get()).booleanValue() != 0) goto L375;
        goto L311;
          L375:
        o11 = this.marks.keySet().iterator();
          L391:
        if (o11.hasNext() == 0) goto L612;
        o12 = ((net/minecraft/class_2338) o11.next());
        if (Double.compare(java/lang/Math.abs(o2.field_1724.method_23317() - (double) o12.method_10263() - 8.0), (double) ((java/lang/Integer) this.activity.range.get()).intValue() + 8) > 0) goto L391;
        if (Double.compare(java/lang/Math.abs(o2.field_1724.method_23321() - (double) o12.method_10260() - 8.0), (double) ((java/lang/Integer) this.activity.range.get()).intValue() + 8) <= 0) goto L506;
        goto L391;
          L506:
        if (o8 != null) goto L516;
        o8 = dusk/cord/Gfx.begin();
          L516:
        new net/minecraft/class_243((double) o12.method_10263() + 0.03, (double) dusk/cord/SurfaceMarks.y(((java/lang/Integer) this.activity.y.get()).intValue(), o12), (double) o12.method_10260() + 0.03);
        dusk/cord/FieldKit.box(o8, new net/minecraft/class_243((double) o12.method_10263() + 0.03, (double) dusk/cord/SurfaceMarks.y(((java/lang/Integer) this.activity.y.get()).intValue(), o12), (double) o12.method_10260() + 0.03).method_1020(class_243), 15.94, (double) ((java/lang/Integer) this.activity.height.get()).intValue(), o10, ((dev/sober/render/Color) o10.color.get()), o6);
        goto L391;
          L612:
        goto L792;
          L615:
        o11 = o10.boxes.entrySet().iterator();
          L632:
        if (o11.hasNext() == 0) goto L792;
        o12 = ((java/util/Map$Entry) o11.next());
        if (o8 != null) goto L664;
        o8 = dusk/cord/Gfx.begin();
          L664:
        if (((java/lang/Boolean) o10.individual.get()).booleanValue() == 0) goto L730;
        if (o10.palette.containsKey(o12.getValue()) == 0) goto L730;
        goto L741;
          L730:
          L741:
        o13 = ((dev/sober/render/Color) o10.color.get());
        dusk/cord/FieldKit.box(o8, net/minecraft/class_243.method_24954(((net/minecraft/class_2382) o12.getKey())).method_1020(class_243).method_1031(0.015, 0.015, 0.015), 0.97, 0.97, o10, o13, o6);
        goto L632;
          L792:
        goto L311;
          L795:
        if (o8 == null) goto L808;
        dusk/cord/Gfx.draw(dusk/cord/Gfx.BLEND_NO_DEPTH, o8);
          L808:
        return;
    }
    
    static void box(class_287 class_287, class_243 class_243, double double, double double2, FieldKit$Lens fieldKitLens, Color color, class_243 class_2432) {
            // stack=11 locals=20 len=279
        /* new net/minecraft/class_243[] */
        o9 = new array;
        i10 = 0;
          L10:
        if (i10 >= 8) goto L56;
        o9[i10] = class_243.method_1031((double) i10 & 1 * double, (double) i10 >> 1 & 1 * double2, (double) i10 >> 2 * double);
        i10 += 1;
        goto L10;
          L56:
        i10 = color.scaleAlpha((double) ((java/lang/Integer) fieldKitLens.outlineAlpha.get()).intValue() * 0.01).packed();
        d11 = (double) ((java/lang/Integer) fieldKitLens.outlineWidth.get()).intValue() * 0.1;
        if (Double.compare(class_243.field_1352, 0.0) > 0) goto L171;
        if (Double.compare(class_243.field_1352 + double, 0.0) < 0) goto L171;
        if (Double.compare(class_243.field_1351, 0.0) > 0) goto L171;
        if (Double.compare(class_243.field_1351 + double2, 0.0) < 0) goto L171;
        if (Double.compare(class_243.field_1350, 0.0) > 0) goto L171;
        if (Double.compare(class_243.field_1350 + double, 0.0) < 0) goto L171;
        goto L172;
          L171:
          L172:
        i13 = 0;
        if (i13 != 0) goto L358;
        if (fieldKitLens.style.get() == dusk/cord/FieldKit$Look.Outline) goto L358;
        if (((java/lang/Integer) fieldKitLens.fillAlpha.get()).intValue() <= 0) goto L358;
        if (fieldKitLens.style.get() != dusk/cord/FieldKit$Look.Solid) goto L247;
        goto L250;
          L247:
          L250:
        i14 = (double) ((java/lang/Integer) fieldKitLens.fillAlpha.get()).intValue().scaleAlpha(0.01 * 0.005).packed();
        i15 = 0;
          L262:
        if (i15 >= 3) goto L358;
        i16 = 1 << i15;
        i17 = 1 << i15 + 1 % 3;
        i18 = 1 << i15 + 2 % 3;
        i19 = 0;
          L297:
        if (i19 > i16) goto L352;
        dusk/cord/FieldKit.quad(class_287, o9[i19], o9[i19 | i17], o9[i19 | i17 | i18], o9[i19 | i18], i14);
        i19 = i19 + i16;
        goto L297;
          L352:
        i15 += 1;
        goto L262;
          L358:
        if (Double.compare(d11, 0.0) <= 0) goto L445;
        if (((java/lang/Integer) fieldKitLens.outlineAlpha.get()).intValue() <= 0) goto L445;
        i14 = 0;
          L385:
        if (i14 >= 8) goto L445;
        i15 = 1;
          L395:
        if (i15 > 4) goto L439;
        if (i14 & i15 != 0) goto L430;
        dusk/cord/FieldKit.line(class_287, o9[i14], o9[i14 | i15], d11, i10);
          L430:
        i15 = i15 * 2;
        goto L395;
          L439:
        i14 += 1;
        goto L385;
          L445:
        if (i13 != 0) goto L556;
        if (((java/lang/Boolean) fieldKitLens.tracers.get()).booleanValue() == 0) goto L556;
        if (((java/lang/Integer) fieldKitLens.traceAlpha.get()).intValue() <= 0) goto L556;
        dusk/cord/FieldKit.line(class_287, class_2432, class_243.method_1031(double / 2.0, double2 / 2.0, double / 2.0), (double) ((java/lang/Integer) fieldKitLens.traceWidth.get()).intValue() * 0.1, color.scaleAlpha((double) ((java/lang/Integer) fieldKitLens.traceAlpha.get()).intValue() * 0.01).packed());
          L556:
        return;
    }
    
    static void line(class_287 class_287, class_243 class_243, class_243 class_2432, double double, int int) {
            // stack=8 locals=23 len=134
        d6 = class_243.method_1026(dusk/cord/FieldKit.forward);
        d8 = class_2432.method_1026(dusk/cord/FieldKit.forward);
        d10 = 0.055;
        if (Double.compare(d6, 0.055) > 0) goto L42;
        if (Double.compare(d8, 0.055) > 0) goto L42;
        return;
          L42:
        if (Double.compare(d6, 0.055) >= 0) goto L74;
        class_243 = class_243.method_35590(class_2432, 0.055 - d6 / d8 - d6);
        d6 = 0.055;
          L74:
        if (Double.compare(d8, 0.055) >= 0) goto L106;
        class_2432 = class_2432.method_35590(class_243, 0.055 - d8 / d6 - d8);
        d8 = 0.055;
          L106:
        d12 = class_2432.method_1026(dusk/cord/FieldKit.left) / d8 - class_243.method_1026(dusk/cord/FieldKit.left) / d6;
        d14 = class_2432.method_1026(dusk/cord/FieldKit.up) / d8 - class_243.method_1026(dusk/cord/FieldKit.up) / d6;
        d16 = java/lang/Math.sqrt(d12 * d12 + d14 * d14);
        if (Double.compare(d16, 1e-07) >= 0) goto L178;
        return;
          L178:
        d18 = dusk/cord/FieldKit.unit * double / d16;
        o20 = dusk/cord/FieldKit.left.method_1021((-d14) * d18).method_1019(dusk/cord/FieldKit.up.method_1021(d12 * d18));
        o21 = o20.method_1021(d6);
        o22 = o20.method_1021(d8);
        dusk/cord/FieldKit.quad(class_287, class_243.method_1019(o21), class_2432.method_1019(o22), class_2432.method_1020(o22), class_243.method_1020(o21), int);
        return;
    }
    
    static void quad(class_287 class_287, class_243 class_243, class_243 class_2432, class_243 class_2433, class_243 class_2434, int int) {
            // stack=3 locals=6 len=17
        dusk/cord/FieldKit.vertex(class_287, class_243, int);
        dusk/cord/FieldKit.vertex(class_287, class_2432, int);
        dusk/cord/FieldKit.vertex(class_287, class_2433, int);
        dusk/cord/FieldKit.vertex(class_287, class_2434, int);
        return;
    }
    
    static void vertex(class_287 class_287, class_243 class_243, int int) {
            // stack=5 locals=3 len=15
        class_287.method_22912((float) class_243.field_1352, (float) class_243.field_1351, (float) class_243.field_1350).method_39415(int);
        return;
    }
    
    private /*syn*/ boolean lambda$step$6(boolean boolean, boolean boolean2, class_2680 class_2680) {
            // stack=2 locals=4 len=18
        if (boolean == 0) goto L15;
        if (this.blocks.match(class_2680) != null) goto L30;
          L15:
        if (boolean2 == 0) goto L34;
        if (this.storage.match(class_2680) == null) goto L34;
          L30:
        goto L35;
          L34:
          L35:
        return 0;
    }
    
    private static /*syn*/ boolean lambda$step$5(FieldKit$Lens fieldKitLens, class_310 class_310, class_2338 class_2338) {
            // stack=3 locals=3 len=24
        if (dusk/cord/FieldKit.near(class_2338, ((java/lang/Integer) fieldKitLens.range.get()).intValue()) == 0) goto L46;
        if (class_310.field_1687.method_22340(class_2338) == 0) goto L46;
        if (fieldKitLens.match(class_310.field_1687.method_8320(class_2338)) != null) goto L50;
          L46:
        goto L51;
          L50:
          L51:
        return 0;
    }
    
    private /*syn*/ boolean lambda$step$4(long long, Long long2) {
            // stack=6 locals=4 len=19
        // lcmp long - long2.longValue() <=> (long) ((java/lang/Integer) this.activity.window.get()).intValue() * 1000000000
        if (cmp <= 0) goto L35;
        goto L36;
          L35:
          L36:
        return 0;
    }
    
    private /*syn*/ boolean lambda$step$3(long long, Long long2) {
            // stack=6 locals=4 len=19
        // lcmp long - long2.longValue() <=> (long) ((java/lang/Integer) this.activity.life.get()).intValue() * 1000000000
        if (cmp <= 0) goto L35;
        goto L36;
          L35:
          L36:
        return 0;
    }
    
    private /*syn*/ void lambda$onInitializeClient$2(WorldRenderContext worldRenderContext) {
            // stack=2 locals=2 len=7
        this.render(worldRenderContext.worldState().field_63082.field_63078);
        return;
    }
    
    private /*syn*/ void lambda$onInitializeClient$1(class_310 class_310) {
            // stack=1 locals=2 len=3
        this.step();
        return;
    }
    
    private /*syn*/ void lambda$onInitializeClient$0(FieldKit$Lens fieldKitLens, Object object) {
            // stack=2 locals=3 len=8
        fieldKitLens.refresh();
        this.scan = 0;
        this.save();
        return;
    }
}
