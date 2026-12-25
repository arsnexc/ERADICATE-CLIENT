// === dusk/Wardrobe   (dusk/Wardrobe.class)
final class Wardrobe extends dev/sober/module/Module {
    static final Logger LOGGER;
    static boolean loading;
    static final Wardrobe instance;
    static final Wardrobe$Wings WINGS;
    static final Wardrobe$Hat CHRISTMAS_HAT;
    static final Wardrobe$Keys keys;
    final BoolSetting wings;
    final EnumSetting design;
    final ColorSetting wingColour;
    final IntSetting size;
    final IntSetting brightness;
    final EnumSetting rest;
    final BoolSetting jump;
    final BoolSetting replace;
    final BoolSetting hat;
    final EnumSetting cap;
    final ColorSetting hatColour;
    final BoolSetting swing;
    
    private void <init>() {
            // stack=8 locals=3 len=232
        super('Cosmetics', 'Wear animated wings and festive hats on your player.', dev/sober/module/Category.VISUALS);
        new dev/sober/setting/BoolSetting('Wings', 'Animated wings on your back.', 1);
        this.wings = new dev/sober/setting/BoolSetting('Wings', 'Animated wings on your back.', 1);
        new dev/sober/setting/EnumSetting('Wing design', 'Choose the shape of your wings.', dusk/Wardrobe$Design.Seraph);
        this.design = new dev/sober/setting/EnumSetting('Wing design', 'Choose the shape of your wings.', dusk/Wardrobe$Design.Seraph);
        new dev/sober/setting/ColorSetting('Wing colour', 'Tint your wings.', dev/sober/render/Color.fromPacked(-4222985));
        this.wingColour = new dev/sober/setting/ColorSetting('Wing colour', 'Tint your wings.', dev/sober/render/Color.fromPacked(-4222985));
        new dev/sober/setting/IntSetting('Size (%)', 'Wingspan.', 100, 50, 160);
        this.size = new dev/sober/setting/IntSetting('Size (%)', 'Wingspan.', 100, 50, 160);
        new dev/sober/setting/IntSetting('Glow (%)', 'Wing brightness in the dark.', 70, 0, 100);
        this.brightness = new dev/sober/setting/IntSetting('Glow (%)', 'Wing brightness in the dark.', 70, 0, 100);
        new dev/sober/setting/EnumSetting('At rest', 'How your wings rest.', dusk/Wardrobe$Rest.Folded);
        this.rest = new dev/sober/setting/EnumSetting('At rest', 'How your wings rest.', dusk/Wardrobe$Rest.Folded);
        new dev/sober/setting/BoolSetting('Beat on jump', 'Beat your wings twice when jumping.', 1);
        this.jump = new dev/sober/setting/BoolSetting('Beat on jump', 'Beat your wings twice when jumping.', 1);
        new dev/sober/setting/BoolSetting('Replace elytra', 'Show wings in place of the elytra.', 1);
        this.replace = new dev/sober/setting/BoolSetting('Replace elytra', 'Show wings in place of the elytra.', 1);
        new dev/sober/setting/BoolSetting('Christmas Hat', 'Wear a festive hat.', 1);
        this.hat = new dev/sober/setting/BoolSetting('Christmas Hat', 'Wear a festive hat.', 1);
        new dev/sober/setting/EnumSetting('Hat design', 'Choose your festive hat.', dusk/Wardrobe$Cap.Santa);
        this.cap = new dev/sober/setting/EnumSetting('Hat design', 'Choose your festive hat.', dusk/Wardrobe$Cap.Santa);
        new dev/sober/setting/ColorSetting('Hat colour', 'Tint Frost or Beanie.', dev/sober/render/Color.fromPacked(-4222985));
        this.hatColour = new dev/sober/setting/ColorSetting('Hat colour', 'Tint Frost or Beanie.', dev/sober/render/Color.fromPacked(-4222985));
        new dev/sober/setting/BoolSetting('Floppy', 'Let the tip and pompom swing.', 1);
        this.swing = new dev/sober/setting/BoolSetting('Floppy', 'Let the tip and pompom swing.', 1);
        this.group('Wings');
        this.add(this.wings);
        this.add(this.design);
        this.add(this.wingColour);
        this.add(this.size);
        this.add(this.brightness);
        this.add(this.rest);
        this.add(this.jump);
        this.add(this.replace);
        o1 = this.getSettings().iterator();
          L315:
        if (o1.hasNext() == 0) goto L364;
        o2 = ((dev/sober/setting/Setting) o1.next());
        if (o2 == this.wings) goto L361;
        java/util/Objects.requireNonNull(this.wings);
        o2.visible([lambda: getAsBoolean(this.wings)]);
          L361:
        goto L315;
          L364:
        this.group('Christmas');
        this.add(this.hat);
        java/util/Objects.requireNonNull(this.hat);
        this.add(this.cap.visible([lambda: getAsBoolean(this.hat)]));
        this.add(this.hatColour.visible([lambda: getAsBoolean(this)]));
        java/util/Objects.requireNonNull(this.hat);
        this.add(this.swing.visible([lambda: getAsBoolean(this.hat)]));
        o1 = this.getSettings().iterator();
          L459:
        if (o1.hasNext() == 0) goto L491;
        o2 = ((dev/sober/setting/Setting) o1.next());
        o2.onChanged([lambda: accept()]);
        goto L459;
          L491:
        return;
    }
    
    static void key(long long, int int, int int2) {
            // stack=4 locals=5 len=24
        if (dusk/Wardrobe.keys.isActive() == 0) goto L22;
        if (int2 < 0) goto L22;
        if (int == 0) goto L23;
        if (int == 1) goto L23;
          L22:
        return;
          L23:
        o4 = net/minecraft/class_310.method_1551();
        // lcmp o4.method_22683().method_4490() <=> long
        if (cmp != 0) goto L49;
        dusk/Wardrobe.keys.play(int2, int);
          L49:
        return;
    }
    
    static void register(ModuleManager moduleManager) {
            // stack=2 locals=1 len=21
        moduleManager.add(dusk/Wardrobe.keys);
        moduleManager.add(dusk/Wardrobe.instance);
        moduleManager.add(dusk/Dance.kick);
        moduleManager.add(dusk/Dance.bounce);
        moduleManager.add(dusk/Dance.wave);
        moduleManager.add(dusk/Dance.slide);
        dusk/Choreo.register(moduleManager);
        return;
    }
    
    static void load(Properties properties) {
            // stack=4 locals=9 len=65
        dusk/Wardrobe.loading = 1;
        o1 = java/util/List.of(dusk/Wardrobe.keys, dusk/Wardrobe.instance).iterator();
          L19:
        if (o1.hasNext() == 0) goto L149;
        o2 = ((dev/sober/module/Module) o1.next());
        o3 = [lambda: makeConcatWithConstants(o2.name)];
        o2.setEnabledSilently(java/lang/Boolean.parseBoolean(properties.getProperty([lambda: makeConcatWithConstants(o3)], 'false')));
        o4 = o2.getSettings().iterator();
          L79:
        if (o4.hasNext() == 0) goto L146;
        o5 = ((dev/sober/setting/Setting) o4.next());
        o5.reset();
        o6 = properties.getProperty([lambda: makeConcatWithConstants(o3, o5.name)]);
        if (o6 == null) goto L143;
        o5.load(com/google/gson/JsonParser.parseString(o6));
        goto L143;
        o7 = <stack-empty>;
          L143:
        goto L79;
          L146:
        goto L19;
          L149:
        dusk/Wardrobe.loading = 0;
        goto L165;
        o8 = <stack-empty>;
        dusk/Wardrobe.loading = 0;
        throw o8;
          L165:
        return;
    }
    
    static void save(Properties properties) {
            // stack=3 locals=6 len=48
        o1 = java/util/List.of(dusk/Wardrobe.keys, dusk/Wardrobe.instance).iterator();
          L15:
        if (o1.hasNext() == 0) goto L127;
        o2 = ((dev/sober/module/Module) o1.next());
        o3 = [lambda: makeConcatWithConstants(o2.name)];
        properties.setProperty([lambda: makeConcatWithConstants(o3)], [lambda: makeConcatWithConstants(o2.isActive())]);
        o4 = o2.getSettings().iterator();
          L75:
        if (o4.hasNext() == 0) goto L124;
        o5 = ((dev/sober/setting/Setting) o4.next());
        properties.setProperty([lambda: makeConcatWithConstants(o3, o5.name)], o5.save().toString());
        goto L75;
          L124:
        goto L15;
          L127:
        return;
    }
    
    static class_2960 id(String s) {
            // stack=2 locals=1 len=4
        return net/minecraft/class_2960.method_60655('sober', s);
    }
    
     boolean bindable() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     void onEnable() {
            // stack=0 locals=1 len=2
        dusk/Dusk.save();
        return;
    }
    
     void onDisable() {
            // stack=0 locals=1 len=2
        dusk/Dusk.save();
        return;
    }
    
    private static /*syn*/ void lambda$new$1(Object object) {
            // stack=1 locals=1 len=4
        if (dusk/Wardrobe.loading != 0) goto L9;
        dusk/Dusk.save();
          L9:
        return;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=1 locals=1 len=14
        if (((java/lang/Boolean) this.hat.get()).booleanValue() == 0) goto L32;
        if (dusk/Wardrobe.CHRISTMAS_HAT.selected().tinted == 0) goto L32;
        goto L33;
          L32:
          L33:
        return 0;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=20
        dusk/Wardrobe.LOGGER = org/slf4j/LoggerFactory.getLogger('Sober Cosmetics');
        new dusk/Wardrobe();
        dusk/Wardrobe.instance = new dusk/Wardrobe();
        new dusk/Wardrobe$Wings();
        dusk/Wardrobe.WINGS = new dusk/Wardrobe$Wings();
        new dusk/Wardrobe$Hat();
        dusk/Wardrobe.CHRISTMAS_HAT = new dusk/Wardrobe$Hat();
        new dusk/Wardrobe$Keys();
        dusk/Wardrobe.keys = new dusk/Wardrobe$Keys();
        return;
    }
}
