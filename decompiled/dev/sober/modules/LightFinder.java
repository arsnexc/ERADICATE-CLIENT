// === dev/sober/modules/LightFinder   (dev/sober/modules/LightFinder.class)
 class LightFinder extends dev/sober/module/Module {
    private final Setting maxY;
    private final Setting minLight;
    private final Setting range;
    private final Setting maxBlocks;
    private final Setting updateInterval;
    private final Setting show;
    private final Setting shapeMode;
    private final Setting dimColor;
    private final Setting brightColor;
    private List litBlocks;
    private List sources;
    private int timer;
    private long[] pendingKeys;
    private int pendingIndex;
    private int perTick;
    private List building;
    private boolean first;
    
     void <init>() {
            // stack=12 locals=1 len=133
        super('Light Finder', 'Finds torches, lanterns and other placed lights underground, through walls, for base finding.', dev/sober/module/Category.BASE_FINDING);
        new dev/sober/setting/IntSetting('Max Y', 'Only show light below this Y level.', 0, -64, 320);
        this.maxY = this.add(new dev/sober/setting/IntSetting('Max Y', 'Only show light below this Y level.', 0, -64, 320));
        new dev/sober/setting/IntSetting('Min Light', 'Minimum block light level to show.', 1, 1, 15);
        this.minLight = this.add(new dev/sober/setting/IntSetting('Min Light', 'Minimum block light level to show.', 1, 1, 15));
        new dev/sober/setting/IntSetting('Range', 'Horizontal range in chunks.', 8, 1, 32);
        this.range = this.add(new dev/sober/setting/IntSetting('Range', 'Horizontal range in chunks.', 8, 1, 32));
        new dev/sober/setting/IntSetting('Max Blocks', 'Limit of rendered blocks to keep the framerate up.', 20000, 100, 100000);
        this.maxBlocks = this.add(new dev/sober/setting/IntSetting('Max Blocks', 'Limit of rendered blocks to keep the framerate up.', 20000, 100, 100000));
        new dev/sober/setting/IntSetting('Update Interval', 'Ticks between light scans.', 20, 1, 200);
        this.updateInterval = this.add(new dev/sober/setting/IntSetting('Update Interval', 'Ticks between light scans.', 20, 1, 200));
        this.sources = java/util/List.of();
        this.group('Render');
        new dev/sober/setting/EnumSetting('Show', 'Sources marks each light (torch, lantern, glowstone). Lit Area outlines the space they light up.', dev/sober/modules/LightFinder$Show.Sources);
        this.show = this.add(new dev/sober/setting/EnumSetting('Show', 'Sources marks each light (torch, lantern, glowstone). Lit Area outlines the space they light up.', dev/sober/modules/LightFinder$Show.Sources));
        new dev/sober/setting/EnumSetting('Shape Mode', 'How the lit area is drawn.', dev/sober/render/ShapeMode.Sides);
        this.shapeMode = this.add(new dev/sober/setting/EnumSetting('Shape Mode', 'How the lit area is drawn.', dev/sober/render/ShapeMode.Sides)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/render/Color(255, 170, 60, 40);
        new dev/sober/setting/ColorSetting('Dim Color', 'Color for light level 1.', new dev/sober/render/Color(255, 170, 60, 40));
        this.dimColor = this.add(new dev/sober/setting/ColorSetting('Dim Color', 'Color for light level 1.', new dev/sober/render/Color(255, 170, 60, 40)));
        new dev/sober/render/Color(255, 214, 90, 150);
        new dev/sober/setting/ColorSetting('Bright Color', 'Color for light level 15.', new dev/sober/render/Color(255, 214, 90, 150));
        this.brightColor = this.add(new dev/sober/setting/ColorSetting('Bright Color', 'Color for light level 15.', new dev/sober/render/Color(255, 214, 90, 150)));
        this.litBlocks = java/util/List.of();
        this.perTick = 1;
        return;
    }
    
     void onEnable() {
            // stack=2 locals=1 len=19
        this.timer = 0;
        this.litBlocks = java/util/List.of();
        this.sources = java/util/List.of();
        this.pendingKeys = null;
        this.building = null;
        this.first = 1;
        return;
    }
    
     void onDisable() {
            // stack=2 locals=1 len=10
        this.litBlocks = java/util/List.of();
        this.pendingKeys = null;
        this.building = null;
        return;
    }
    
     void onTick() {
            // stack=5 locals=2 len=102
        if (this.pendingKeys != null) goto L155;
        this.timer.timer = this.timer - 1;
        if (this <= 0) goto L22;
        return;
          L22:
        if (this.arrays() != null) goto L35;
        goto L49;
          L35:
          L49:
        o1 = this.arrays().keySet().toLongArray();
        if (this.first == 0) goto L90;
        this.first = 0;
        this.pendingKeys = o1;
        this.pendingIndex = 0;
        new java/util/ArrayList();
        this.building = new java/util/ArrayList();
        this.collectStep(o1.length);
        return;
          L90:
        this.pendingKeys = o1;
        this.pendingIndex = 0;
        new java/util/ArrayList();
        this.building = new java/util/ArrayList();
        this.perTick = java/lang/Math.max(1, o1.length + ((java/lang/Integer) this.updateInterval.get()).intValue() - 1 / java/lang/Math.max(1, ((java/lang/Integer) this.updateInterval.get()).intValue()));
          L155:
        this.collectStep(this.perTick);
        goto L207;
        o1 = new prim array;
        dev/sober/SoberClient.LOG.error('LightFinder failed to read light data', o1);
        this.litBlocks = java/util/List.of();
        this.pendingKeys = null;
        this.timer = ((java/lang/Integer) this.updateInterval.get()).intValue();
          L207:
        return;
    }
    
    private Long2ObjectMap arrays() {
            // stack=2 locals=3 len=24
        o2 = dev/sober/modules/LightFinder.mc.field_1687.method_22336().method_15562(net/minecraft/class_1944.field_9282);
        if ((o2 instanceof net/minecraft/class_3558) == 0) goto L56;
        o1 = ((net/minecraft/class_3558) o2);
        o2 = ((dev/sober/mixin/LightStorageAccessor) ((dev/sober/mixin/ChunkLightProviderAccessor) o1).sober$getLightStorage()).sober$getStorage();
        return ((dev/sober/mixin/ChunkToNibbleArrayMapAccessor) o2).sober$getArrays();
          L56:
        return null;
    }
    
    private void collectStep(int int) {
            // stack=7 locals=21 len=187
        o2 = this.arrays();
        i3 = dev/sober/modules/LightFinder.mc.field_1724.method_31476().field_9181;
        i4 = dev/sober/modules/LightFinder.mc.field_1724.method_31476().field_9180;
        i5 = ((java/lang/Integer) this.range.get()).intValue();
        i6 = ((java/lang/Integer) this.maxY.get()).intValue();
        i7 = ((java/lang/Integer) this.minLight.get()).intValue();
        i8 = ((java/lang/Integer) this.maxBlocks.get()).intValue();
        o9 = this.building;
        i10 = java/lang/Math.min(this.pendingKeys.length, this.pendingIndex + int);
        i11 = 0;
          L117:
        if (this.pendingIndex >= i10) goto L371;
        if (i11 != 0) goto L371;
        if (o2 == null) goto L371;
        this.pendingIndex.pendingIndex = this.pendingIndex + 1;
        l12 = this.pendingKeys[this];
        o14 = ((net/minecraft/class_2804) o2.get(l12));
        if (o14 == null) goto L368;
        if (o14.method_51380() != 0) goto L368;
        o15 = net/minecraft/class_4076.method_18677(l12);
        if (o15.method_19528() >= i6) goto L368;
        if (java/lang/Math.abs(o15.method_18674() - i3) > i5) goto L368;
        if (java/lang/Math.abs(o15.method_18687() - i4) > i5) goto L368;
        i16 = 0;
          L230:
        if (i16 >= 16) goto L368;
        i17 = 0;
          L240:
        if (i17 >= 16) goto L362;
        i18 = o15.method_19528() + i17;
        if (i18 < i6) goto L267;
        goto L362;
          L267:
        i19 = 0;
          L270:
        if (i19 >= 16) goto L356;
        i20 = o14.method_12139(i16, i17, i19);
        if (i20 < i7) goto L350;
        new dev/sober/modules/LightFinder$LitBlock(o15.method_19527() + i16, i18, o15.method_19529() + i19, i20);
        o9.add(new dev/sober/modules/LightFinder$LitBlock(o15.method_19527() + i16, i18, o15.method_19529() + i19, i20));
        if (o9.size() < i8) goto L350;
        i11 = 1;
        goto L117;
          L350:
        i19 += 1;
        goto L270;
          L356:
        i17 += 1;
        goto L240;
          L362:
        i16 += 1;
        goto L230;
          L368:
        goto L117;
          L371:
        if (i11 != 0) goto L392;
        if (o2 == null) goto L392;
        if (this.pendingIndex < this.pendingKeys.length) goto L413;
          L392:
        this.finish(o9);
        this.pendingKeys = null;
        this.building = null;
        this.timer = 0;
          L413:
        return;
    }
    
    private void finish(List list) {
            // stack=7 locals=15 len=233
        new it/unimi/dsi/fastutil/longs/Long2IntOpenHashMap(list.size() * 2);
        o2 = new it/unimi/dsi/fastutil/longs/Long2IntOpenHashMap(list.size() * 2);
        o3 = list.iterator();
          L23:
        if (o3.hasNext() == 0) goto L74;
        o4 = ((dev/sober/modules/LightFinder$LitBlock) o3.next());
        o2.put(net/minecraft/class_2338.method_10064(o4.x, o4.y, o4.z), o4.level);
        goto L23;
          L74:
        new java/util/ArrayList();
        o3 = new java/util/ArrayList();
        new java/util/ArrayList();
        o4 = new java/util/ArrayList();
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
        o5 = new array;
        o6 = list.iterator();
          L214:
        if (o6.hasNext() == 0) goto L381;
        o7 = ((dev/sober/modules/LightFinder$LitBlock) o6.next());
        i8 = 0;
        if (o7.level < 9) goto L253;
        goto L254;
          L253:
          L254:
        i9 = 0;
        o10 = o5;
        i11 = o10.length;
        i12 = 0;
          L268:
        if (i12 >= i11) goto L349;
        o13 = o10[i12];
        i14 = o2.getOrDefault(net/minecraft/class_2338.method_10064(o7.x + o13[0], o7.y + o13[1], o7.z + o13[2]), 0);
        if (i14 != 0) goto L330;
        i8 = 1;
          L330:
        if (i14 <= o7.level) goto L343;
        i9 = 0;
          L343:
        i12 += 1;
        goto L268;
          L349:
        if (i8 == 0) goto L363;
        o3.add(o7);
          L363:
        if (i9 == 0) goto L378;
        o4.add(o7);
          L378:
        goto L214;
          L381:
        this.litBlocks = o3;
        this.sources = o4;
        return;
    }
    
     void onRender(Render3D render3D) {
            // stack=20 locals=12 len=216
        if (this.show.get() == dev/sober/modules/LightFinder$Show.LitArea) goto L264;
        o2 = this.sources.iterator();
          L23:
        if (o2.hasNext() == 0) goto L264;
        o3 = ((dev/sober/modules/LightFinder$LitBlock) o2.next());
        d4 = (double) o3.x + 0.5;
        d6 = (double) o3.y + 0.5;
        d8 = (double) o3.z + 0.5;
        f10 = (float) o3.level / 15.0;
        new dev/sober/render/Color(255, 214, 90, java/lang/Math.round(90.0 + 80.0 * f10));
        o11 = new dev/sober/render/Color(255, 214, 90, java/lang/Math.round(90.0 + 80.0 * f10));
        new dev/sober/render/Color(255, 236, 160, 230);
        render3D.box((double) o3.x + 0.2, (double) o3.y + 0.2, (double) o3.z + 0.2, (double) o3.x + 0.8, (double) o3.y + 0.8, (double) o3.z + 0.8, o11, new dev/sober/render/Color(255, 236, 160, 230), dev/sober/render/ShapeMode.Both);
        new dev/sober/render/Color(255, 200, 80, java/lang/Math.round(110.0 * f10));
        new dev/sober/render/Color(255, 160, 40, 0);
        render3D.billboardGlow(d4, d6, d8, 0.9 + 0.5 * (double) f10, new dev/sober/render/Color(255, 200, 80, java/lang/Math.round(110.0 * f10)), new dev/sober/render/Color(255, 160, 40, 0), 20);
        goto L23;
          L264:
        if (this.show.get() != dev/sober/modules/LightFinder$Show.Sources) goto L278;
        return;
          L278:
        o2 = ((dev/sober/render/Color) this.dimColor.get());
        o3 = ((dev/sober/render/Color) this.brightColor.get());
        /* new dev/sober/render/Color[] */
        d4 = new array;
        i5 = 1;
          L310:
        if (i5 >= 16) goto L342;
        d4[i5] = o2.lerp(o3, (double) i5 - 1 / 14.0);
        i5 += 1;
        goto L310;
          L342:
        i5 = this.litBlocks.iterator();
          L353:
        if (i5.hasNext() == 0) goto L457;
        d6 = ((dev/sober/modules/LightFinder$LitBlock) i5.next());
        o7 = d4[java/lang/Math.max(1, java/lang/Math.min(15, d6.level))];
        render3D.box((double) d6.x, (double) d6.y, (double) d6.z, (double) d6.x + 1, (double) d6.y + 1, (double) d6.z + 1, o7, o7, ((dev/sober/render/ShapeMode) this.shapeMode.get()));
        goto L353;
          L457:
        return;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=2 locals=1 len=9
        if (this.show.get() == dev/sober/modules/LightFinder$Show.Sources) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
}
