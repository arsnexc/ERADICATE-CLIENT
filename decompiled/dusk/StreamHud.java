// === dusk/StreamHud   (dusk/StreamHud.class)
final class StreamHud extends java/lang/Object implements net/fabricmc/api/ClientModInitializer {
    static final NowPlaying media;
    static final StreamGlass glass;
    static Path file;
    static boolean ready;
    static final StreamHud$Player player;
    static final StreamHud$Songs songs;
    static final List mods;
    static class_1109 sound;
    static Dance last;
    static int volume;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void save() {
            // stack=3 locals=5 len=85
        if (dusk/StreamHud.ready == 0) goto L199;
        dusk/StreamHud.media.lyrics = ((java/lang/Boolean) dusk/StreamHud.player.sky.get()).booleanValue();
        new java/util/Properties();
        o0 = new java/util/Properties();
        o1 = dusk/StreamHud.mods.iterator();
          L44:
        if (o1.hasNext() == 0) goto L135;
        o2 = ((dev/sober/module/Module) o1.next());
        o0.setProperty(o2.name, [lambda: makeConcatWithConstants(o2.isActive())]);
        o3 = o2.getSettings().iterator();
          L91:
        if (o3.hasNext() == 0) goto L132;
        o4 = ((dev/sober/setting/Setting) o3.next());
        o0.setProperty(o4.name, o4.save().toString());
        goto L91;
          L132:
        goto L44;
          L135:
        /* new java/nio/file/OpenOption[] */
        o1 = java/nio/file/Files.newOutputStream(0, new array);
        o0.store(o1, 'Sober music');
        if (o1 == null) goto L184;
        o1.close();
        goto L184;
        o2 = dusk/StreamHud.file;
        if (o1 == null) goto L182;
        o1.close();
        goto L182;
        o3 = <stack-empty>;
        o2.addSuppressed(o3);
          L182:
        throw o2;
          L184:
        goto L199;
        o1 = <stack-empty>;
        dev/sober/SoberClient.LOG.warn('Music settings could not be saved', o1);
          L199:
        return;
    }
    
     void onInitializeClient() {
            // stack=5 locals=7 len=112
        dusk/StreamHud.file = net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-music.properties');
        new java/util/Properties();
        o1 = new java/util/Properties();
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.isRegularFile(0, new array) == 0) goto L92;
        /* new java/nio/file/OpenOption[] */
        o2 = java/nio/file/Files.newInputStream(0, new array);
        o1.load(o2);
        if (o2 == null) goto L88;
        o2.close();
        goto L88;
        o3 = dusk/StreamHud.file;
        if (o2 == null) goto L86;
        o2.close();
        goto L86;
        o4 = dusk/StreamHud.file;
        o3.addSuppressed(o4);
          L86:
        throw o3;
          L88:
        goto L92;
        o2 = <stack-empty>;
          L92:
        o2 = dusk/StreamHud.mods.iterator();
          L101:
        if (o2.hasNext() == 0) goto L240;
        o3 = ((dev/sober/module/Module) o2.next());
        dev/sober/SoberClient.MODULES.add(o3);
        o4 = o3.getSettings().iterator();
          L138:
        if (o4.hasNext() == 0) goto L208;
        o5 = ((dev/sober/setting/Setting) o4.next());
        if (o1.containsKey(o5.name) == 0) goto L194;
        o5.load(com/google/gson/JsonParser.parseString(o1.getProperty(o5.name)));
        goto L194;
        o6 = <stack-empty>;
          L194:
        o5.onChanged([lambda: accept()]);
        goto L138;
          L208:
        if (o3 != dusk/StreamHud.songs) goto L226;
        goto L228;
          L226:
          L228:
        o1.setEnabled(java/lang/Boolean.parseBoolean(o3.name.getProperty('true', 'false')));
        goto L101;
          L240:
        dusk/StreamHud.ready = 1;
        net/fabricmc/fabric/api/client/rendering/v1/world/WorldRenderEvents.END_MAIN.register([lambda: endMain()]);
        net/fabricmc/fabric/api/client/rendering/v1/hud/HudElementRegistry.addLast(net/minecraft/class_2960.method_60655('soberbeats', 'player'), [lambda: render()]);
        net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents.END_CLIENT_TICK.register([lambda: onEndTick()]);
        return;
    }
    
    static String song(Dance dance) {
            // stack=1 locals=1 len=3
        return dusk/Choreo.song(dance);
    }
    
    static void tick(class_310 class_310) {
            // stack=1 locals=1 len=3
        dusk/Choreo.tick(class_310);
        return;
    }
    
    static String clock(long long) {
            // stack=7 locals=4 len=21
        l2 = long / 1000;
        // lcmp l2 % 60 <=> 10
        if (cmp >= 0) goto L29;
        goto L32;
          L29:
          L32:
        return [lambda: makeConcatWithConstants('0', '', l2 % 60)];
    }
    
    static String fit(class_327 class_327, String s, int int) {
            // stack=5 locals=3 len=17
        if (class_327.method_1727(s) > int) goto L13;
        goto L31;
          L13:
          L31:
        return [lambda: makeConcatWithConstants(class_327.method_27523(s, java/lang/Math.max(1, int - 9)))];
    }
    
    static void draw(class_332 class_332, class_9779 class_9779) {
            // stack=2 locals=3 len=20
        o2 = net/minecraft/class_310.method_1551();
        if (dusk/StreamHud.player.isActive() == 0) goto L43;
        if (o2.field_1724 == null) goto L43;
        if (o2.field_1690.field_1842 != 0) goto L43;
        if (dusk/BeatsCard.draw(class_332, o2) != 0) goto L43;
        dusk/StreamHud.drawPlain(class_332, o2);
          L43:
        return;
    }
    
    static void drawPlain(class_332 class_332, class_310 class_310) {
            // stack=13 locals=31 len=550
        o2 = class_310.field_1772;
        o3 = dusk/StreamHud.media.current;
        o4 = dusk/StreamHud.media.history;
        i5 = class_332.method_51421();
        i6 = class_332.method_51443();
        i7 = java/lang/Math.min(i5 - 10, 222);
        i8 = 46;
        if (i7 < 135) goto L1102;
        if (((java/lang/Boolean) dusk/StreamHud.player.recent.get()).booleanValue() == 0) goto L89;
        if (o3 == null) goto L89;
        goto L90;
          L89:
          L90:
        i9 = 0;
        i10 = 5 + i5 - i7 - 10 * ((java/lang/Integer) dusk/StreamHud.player.x.get()).intValue() / 100;
        i11 = 4 + java/lang/Math.max(0, i6 - i8 - 8 - i9 * 12) * ((java/lang/Integer) dusk/StreamHud.player.y.get()).intValue() / 100;
        o12 = class_332.method_51448();
        o12.pushMatrix();
        o12.translate((float) i10, (float) i11);
        if (dusk/StreamHud.glass.draw(class_332, 0, i7, i8, 255) != 255) goto L228;
        dusk/Wheel.box(class_332, i7 / 2, i8 / 2, i7, i8, -987287230);
          L228:
        o12.popMatrix();
        goto L248;
        o13 = o4.size();
        o12.popMatrix();
        throw o13;
          L248:
        if (o3 == null) goto L263;
        if (o3.playing() == 0) goto L263;
        goto L264;
          L263:
          L264:
        o13 = 0;
        if (o3 != null) goto L274;
        goto L278;
          L274:
          L278:
        l14 = o3.time();
        if (o3 != null) goto L288;
        goto L292;
          L288:
          L292:
        l16 = o3.duration();
        i18 = 0;
          L297:
        if (i18 >= 5) goto L406;
        if (o13 == 0) goto L344;
        goto L357;
          L344:
          L357:
        i19 = 2 + 2 - java/lang/Math.abs(2 - i18) * 2;
        i20 = i10 + 13 + i18 * 5;
        class_332.method_25294(i20, i11 + 23 - i19, i20 + 3, i11 + 23 + i19, -9830485);
        i18 += 1;
        goto L297;
          L406:
        i18 = i10 + 49;
        if (o3 != null) goto L426;
        goto L430;
          L426:
          L430:
        o2.method_51433(o2, dusk/StreamHud.fit('Spotify', o3.title(), i7 - 63), i18, i11 + 8, 1, 1);
        if (o3 != null) goto L466;
        goto L470;
          L466:
          L470:
        o2.method_51433(o2, dusk/StreamHud.fit(dusk/StreamHud.media.status, o3.artist(), i7 - 63), i18, i11 + 20, -2037260, 1);
        i19 = i7 - 99;
        class_332.method_25294(i18, i11 + 34, i18 + i19, i11 + 36, -1996488705);
        // lcmp l16 <=> 0L
        if (cmp <= 0) goto L562;
        class_332.method_25294(i18, i11 + 34, i18 + (int) (long) i19 * l14 / l16, i11 + 36, -10289242);
          L562:
        class_332.method_51433(o2, dusk/StreamHud.clock(l14), i10 + i7 - 42, i11 + 30, -1376266, 1);
        i20 = 0;
          L592:
        if (i20 >= i9) goto L676;
        o21 = ((java/lang/String) o4.get(i20)).split('\n', 2);
        class_332.method_25300(o2, dusk/StreamHud.fit(o2, [lambda: makeConcatWithConstants(o21[1], o21[0])], i7 - 12), i10 + i7 / 2, i11 + i8 + 3 + i20 * 12, -2431500);
        i20 += 1;
        goto L592;
          L676:
        i20 = dusk/StreamHud.media.words;
        if (((java/lang/Boolean) dusk/StreamHud.player.sky.get()).booleanValue() == 0) goto L1102;
        if (o3 == null) goto L1102;
        if (i20 == null) goto L1102;
        if (i20.key().equals(o3.key()) == 0) goto L1102;
        o21 = i20.lines().floorEntry(java/lang/Long.valueOf(l14 + (long) ((java/lang/Integer) dusk/StreamHud.player.sync.get()).intValue()));
        if (o21 == null) goto L1102;
        if (((java/lang/String) o21.getValue()).isBlank() != 0) goto L1102;
        o22 = class_310.field_1773.method_19418();
        d23 = java/lang/Math.toRadians((double) o22.method_19330());
        o25 = o22.method_71156().method_1031(-80.0 * java/lang/Math.sin(d23), 80.0 * java/lang/Math.tan(java/lang/Math.toRadians((double) ((java/lang/Integer) dusk/StreamHud.player.elevation.get()).intValue())), 80.0 * java/lang/Math.cos(d23));
        o26 = class_310.field_1773.method_70778(o25);
        if (Double.compare(o26.method_10215(), -1.0) < 0) goto L1102;
        if (Double.compare(o26.method_10215(), 1.0) >= 0) goto L1102;
        if (Double.compare(java/lang/Math.abs(o26.method_10214()), 1.0) >= 0) goto L1102;
        i27 = (int) 1.0 - o26.method_10214() * (double) i6 / 2.0;
        if (i27 <= i11 - 13) goto L964;
        if (i27 >= i11 + i8 + i9 * 12 + 10) goto L964;
        i27 = i11 + i8 + i9 * 12 + 11;
          L964:
        f28 = java/lang/Math.min(1.4500000476837158, (float) i5 - 22.0 / (float) java/lang/Math.max(1, o2.method_1727(((java/lang/String) o21.getValue()))));
        f28 = java/lang/Math.max(0.8500000238418579, f28);
        o29 = class_332.method_51448();
        o29.pushMatrix();
        o29.translate((float) i5 * 0.5, (float) i27);
        o29.scale(f28, f28);
        class_332.method_25300(o2, dusk/StreamHud.fit(o2, ((java/lang/String) o21.getValue()), (int) (float) i5 - 18 / f28), 0, -4, -590849);
        o29.popMatrix();
        goto L1102;
        o30 = class_332;
        o29.popMatrix();
        throw o30;
          L1102:
        return;
    }
    
    private static /*syn*/ void lambda$onInitializeClient$1(WorldRenderContext worldRenderContext) {
            // stack=2 locals=1 len=5
        dusk/StreamHud.glass.capture(dusk/StreamHud.player.isActive());
        return;
    }
    
    private static /*syn*/ void lambda$onInitializeClient$0(Object object) {
            // stack=0 locals=1 len=2
        dusk/StreamHud.save();
        return;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=20
        new dusk/NowPlaying();
        dusk/StreamHud.media = new dusk/NowPlaying();
        new dusk/StreamGlass();
        dusk/StreamHud.glass = new dusk/StreamGlass();
        new dusk/StreamHud$Player();
        dusk/StreamHud.player = new dusk/StreamHud$Player();
        new dusk/StreamHud$Songs();
        dusk/StreamHud.songs = new dusk/StreamHud$Songs();
        dusk/StreamHud.mods = java/util/List.of(dusk/StreamHud.player);
        return;
    }
}
