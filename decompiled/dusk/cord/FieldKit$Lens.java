// === dusk/cord/FieldKit$Lens   (dusk/cord/FieldKit$Lens.class)
 class FieldKit$Lens extends dev/sober/module/Module {
    final Setting range;
    final Setting limit;
    final Setting tracers;
    final Setting outlineWidth;
    final Setting traceWidth;
    final Setting outlineAlpha;
    final Setting traceAlpha;
    final Setting fillAlpha;
    final Setting style;
    final Setting color;
    final Map include;
    final Map palette;
    final Map boxes;
     Setting custom;
    final Map cache;
     Set ids;
     Setting individual;
    
     void <init>(String s, String s2, int int) {
            // stack=9 locals=4 len=157
        super(s, s2, dev/sober/module/Category.BASE_FINDING);
        new java/util/LinkedHashMap();
        this.include = new java/util/LinkedHashMap();
        new java/util/HashMap();
        this.palette = new java/util/HashMap();
        new java/util/LinkedHashMap();
        this.boxes = new java/util/LinkedHashMap();
        new java/util/IdentityHashMap();
        this.cache = new java/util/IdentityHashMap();
        this.ids = java/util/Set.of();
        this.group('Appearance');
        new dev/sober/setting/ColorSetting('Color', 'Open the color wheel', dev/sober/render/Color.fromPacked(-536870912 | int));
        this.color = this.add(new dev/sober/setting/ColorSetting('Color', 'Open the color wheel', dev/sober/render/Color.fromPacked(-536870912 | int)));
        new dev/sober/setting/EnumSetting('Shape', 'Filled glass, outline or solid', dusk/cord/FieldKit$Look.Glass);
        this.style = this.add(new dev/sober/setting/EnumSetting('Shape', 'Filled glass, outline or solid', dusk/cord/FieldKit$Look.Glass));
        new dev/sober/setting/IntSetting('Outline width', 'Tenths of a screen pixel. 10 = 1 pixel', 10, 0, 50);
        this.outlineWidth = this.add(new dev/sober/setting/IntSetting('Outline width', 'Tenths of a screen pixel. 10 = 1 pixel', 10, 0, 50));
        new dev/sober/setting/IntSetting('Outline opacity', 'Edge strength in percent', 64, 0, 100);
        this.outlineAlpha = this.add(new dev/sober/setting/IntSetting('Outline opacity', 'Edge strength in percent', 64, 0, 100));
        if (s.equals('Activity Inspector') == 0) goto L185;
        goto L187;
          L185:
          L187:
        'Fill opacity' = new dev/sober/setting/IntSetting('Solid uses full strength. Glass halves it. Outline has no fill.', 4, 9, 0, 100);
        this.fillAlpha = dev/sober/setting/IntSetting.add(new dev/sober/setting/IntSetting{});
        this.tracers = this.flag('Tracers', 0);
        new dev/sober/setting/IntSetting('Tracer width', 'Tenths of a screen pixel. 10 = 1 pixel', 8, 1, 40);
        java/util/Objects.requireNonNull(this.tracers);
        this.traceWidth = this.add(new dev/sober/setting/IntSetting('Tracer width', 'Tenths of a screen pixel. 10 = 1 pixel', 8, 1, 40)).visible([lambda: getAsBoolean(this.tracers)]);
        new dev/sober/setting/IntSetting('Tracer opacity', 'Line strength in percent', 28, 0, 100);
        java/util/Objects.requireNonNull(this.tracers);
        this.traceAlpha = this.add(new dev/sober/setting/IntSetting('Tracer opacity', 'Line strength in percent', 28, 0, 100)).visible([lambda: getAsBoolean(this.tracers)]);
        this.range = this.num('Range', 48, 8, 128);
        this.limit = this.num('Marker limit', 96, 1, 256);
        return;
    }
    
     Setting num(String s, int int, int int2, int int3) {
            // stack=8 locals=5 len=11
        new dev/sober/setting/IntSetting(s, s, int, int2, int3);
        return this.add(new dev/sober/setting/IntSetting(s, s, int, int2, int3));
    }
    
     Setting flag(String s, boolean boolean) {
            // stack=6 locals=3 len=9
        new dev/sober/setting/BoolSetting(s, s, boolean);
        return this.add(new dev/sober/setting/BoolSetting(s, s, boolean));
    }
    
     void types(String s, String s2) {
            // stack=8 locals=8 len=99
        this.group('Show blocks');
        o3 = [lambda: makeConcatWithConstants(s, s2)].split(',');
        i4 = o3.length;
        i5 = 0;
          L27:
        if (i5 >= i4) goto L85;
        o6 = o3[i5];
        o7 = this.flag(o6, java/util/Arrays.asList(s.split(',')).contains(o6));
        this.include.put(o6, o7);
        i5 += 1;
        goto L27;
          L85:
        new dev/sober/setting/StringSetting('Other IDs', 'Comma separated, e.g. minecraft:beacon,stone', '');
        this.custom = this.add(new dev/sober/setting/StringSetting('Other IDs', 'Comma separated, e.g. minecraft:beacon,stone', ''));
        this.group('Individual colors');
        o3 = this.flag('Per type', 0);
        i4 = this.include.entrySet().iterator();
          L141:
        if (i4.hasNext() == 0) goto L236;
        i5 = ((java/util/Map$Entry) i4.next());
        new dev/sober/setting/ColorSetting([lambda: makeConcatWithConstants(((java/lang/String) i5.getKey()))], 'Override color', ((dev/sober/render/Color) this.color.get()));
        this.palette.put(((java/lang/String) i5.getKey()), this.add(new dev/sober/setting/ColorSetting([lambda: makeConcatWithConstants(((java/lang/String) i5.getKey()))], 'Override color', ((dev/sober/render/Color) this.color.get()))).visible([lambda: getAsBoolean(o3, i5)]));
        goto L141;
          L236:
        this.individual = o3;
        return;
    }
    
     void refresh() {
            // stack=3 locals=5 len=53
        this.boxes.clear();
        this.cache.clear();
        if (this.custom == null) goto L121;
        new java/util/HashSet();
        this.ids = new java/util/HashSet();
        o1 = ((java/lang/String) this.custom.get()).toLowerCase(java/util/Locale.ROOT).split('[, ]+');
        i2 = o1.length;
        i3 = 0;
          L64:
        if (i3 >= i2) goto L121;
        o4 = o1[i3];
        if (o4.isBlank() != 0) goto L115;
        if (o4.contains(':') == 0) goto L102;
        goto L109;
          L102:
          L109:
        o4.add([lambda: makeConcatWithConstants(o4)]);
          L115:
        i3 += 1;
        goto L64;
          L121:
        return;
    }
    
     String match(class_2680 class_2680) {
            // stack=3 locals=3 len=23
        if (this.cache.containsKey(class_2680) == 0) goto L27;
        return ((java/lang/String) this.cache.get(class_2680));
          L27:
        o2 = this.resolve(class_2680);
        this.cache.put(class_2680, o2);
        return o2;
    }
    
     String resolve(class_2680 class_2680) {
            // stack=2 locals=5 len=34
        o2 = net/minecraft/class_7923.field_41175.method_10221(class_2680.method_26204());
        if (this.ids.contains(o2.toString()) == 0) goto L33;
        return 'Other';
          L33:
        o3 = dusk/cord/FieldKit.family(o2.method_12832());
        o4 = ((dev/sober/setting/Setting) this.include.get(o3));
        if (o4 == null) goto L79;
        if (((java/lang/Boolean) o4.get()).booleanValue() == 0) goto L79;
        goto L80;
          L79:
          L80:
        return null;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=7
        this.refresh();
        if (dusk/cord/FieldKit.kit == null) goto L16;
        dusk/cord/FieldKit.kit.save();
          L16:
        return;
    }
    
     void onDisable() {
            // stack=2 locals=1 len=14
        this.boxes.clear();
        if (dusk/cord/FieldKit.kit == null) goto L37;
        if (this != dusk/cord/FieldKit.kit.activity) goto L31;
        dusk/cord/FieldKit.kit.reset();
          L31:
        dusk/cord/FieldKit.kit.save();
          L37:
        return;
    }
    
    private static /*syn*/ boolean lambda$types$0(Setting setting, Map$Entry mapEntry) {
            // stack=1 locals=2 len=16
        if (((java/lang/Boolean) setting.get()).booleanValue() == 0) goto L38;
        if (((java/lang/Boolean) ((dev/sober/setting/Setting) mapEntry.getValue()).get()).booleanValue() == 0) goto L38;
        goto L39;
          L38:
          L39:
        return 0;
    }
}
