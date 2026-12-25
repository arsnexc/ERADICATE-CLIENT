// === dusk/Wave   (dusk/Wave.class)
final class Wave extends dev/sober/module/Module {
    static final Logger LOGGER;
    static final Wave SHOCKWAVE;
    final Wave$Choice palette;
    final Wave$Tint color;
    final Wave$Amount strength;
    final Wave$Amount size;
    final Wave$Amount glow;
    final Wave$Option steps;
    final Wave$Option blasts;
    final Wave$Option others;
     boolean loading;
    
    private void <init>() {
            // stack=10 locals=5 len=122
        super('Shockwave', 'Send a ripple of light across the ground when you land.', dev/sober/module/Category.VISUALS);
        this.group('Look');
        new dev/sober/setting/EnumSetting('Palette', 'Choose the wave colours.', dusk/Wave$Look.Accent);
        o1 = new dev/sober/setting/EnumSetting('Palette', 'Choose the wave colours.', dusk/Wave$Look.Accent);
        this.add(o1);
        new dusk/Wave$Choice(o1);
        this.palette = new dusk/Wave$Choice(o1);
        new dev/sober/render/Color(98, 173, 255, 255);
        new dev/sober/setting/ColorSetting('Colour', 'Base colour for custom waves.', new dev/sober/render/Color(98, 173, 255, 255));
        o2 = new dev/sober/setting/ColorSetting('Colour', 'Base colour for custom waves.', new dev/sober/render/Color(98, 173, 255, 255));
        o2.visible([lambda: getAsBoolean(o1)]);
        this.add(o2);
        new dusk/Wave$Tint(o2);
        this.color = new dusk/Wave$Tint(o2);
        this.strength = this.amount('Strength (%)', 'How deep the blocks sink.', 100, 40, 200);
        this.size = this.amount('Size (%)', 'How far the wave spreads.', 100, 50, 200);
        this.glow = this.amount('Glow (%)', 'Light between the blocks.', 70, 0, 100);
        this.group('Triggers');
        this.steps = this.option('Footsteps', 'Add a smaller wave with each step.', 1);
        this.blasts = this.option('Explosions', 'Send waves from nearby explosions.', 1);
        this.others = this.option('Other players', "Include other players' landings and steps.", 0);
        o3 = this.getSettings().iterator();
          L219:
        if (o3.hasNext() == 0) goto L254;
        o4 = ((dev/sober/setting/Setting) o3.next());
        o4.onChanged([lambda: accept(this)]);
        goto L219;
          L254:
        return;
    }
    
    private Wave$Amount amount(String s, String s2, int int, int int2, int int3) {
            // stack=7 locals=7 len=18
        new dev/sober/setting/IntSetting(s, s2, int, int2, int3);
        o6 = new dev/sober/setting/IntSetting(s, s2, int, int2, int3);
        this.add(o6);
        new dusk/Wave$Amount(o6);
        return new dusk/Wave$Amount(o6);
    }
    
    private Wave$Option option(String s, String s2, boolean boolean) {
            // stack=5 locals=5 len=16
        new dev/sober/setting/BoolSetting(s, s2, boolean);
        o4 = new dev/sober/setting/BoolSetting(s, s2, boolean);
        this.add(o4);
        new dusk/Wave$Option(o4);
        return new dusk/Wave$Option(o4);
    }
    
    static void register(ModuleManager moduleManager) {
            // stack=2 locals=1 len=4
        moduleManager.add(dusk/Wave.SHOCKWAVE);
        return;
    }
    
    static void load(Properties properties) {
            // stack=4 locals=7 len=51
        o1 = dusk/Wave.SHOCKWAVE;
        o1.loading = 1;
        o1.setEnabledSilently(java/lang/Boolean.parseBoolean(properties.getProperty('wave.enabled', 'false')));
        o2 = o1.getSettings().iterator();
          L34:
        if (o2.hasNext() == 0) goto L94;
        o3 = ((dev/sober/setting/Setting) o2.next());
        o3.reset();
        o4 = properties.getProperty([lambda: makeConcatWithConstants(o3.name)]);
        if (o4 == null) goto L91;
        o3.load(com/google/gson/JsonParser.parseString(o4));
        goto L91;
        o5 = <stack-empty>;
          L91:
        goto L34;
          L94:
        o1.loading = 0;
        goto L112;
        o6 = <stack-empty>;
        o1.loading = 0;
        throw o6;
          L112:
        return;
    }
    
    static void save(Properties properties) {
            // stack=3 locals=4 len=31
        o1 = dusk/Wave.SHOCKWAVE;
        properties.setProperty('wave.enabled', [lambda: makeConcatWithConstants(o1.isActive())]);
        o2 = o1.getSettings().iterator();
          L30:
        if (o2.hasNext() == 0) goto L73;
        o3 = ((dev/sober/setting/Setting) o2.next());
        properties.setProperty([lambda: makeConcatWithConstants(o3.name)], o3.save().toString());
        goto L30;
          L73:
        return;
    }
    
    static class_2960 id(String s) {
            // stack=2 locals=1 len=4
        return net/minecraft/class_2960.method_60655('sober', s);
    }
    
     boolean enabled() {
            // stack=1 locals=1 len=3
        return this.isActive();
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
            // stack=0 locals=1 len=3
        dusk/wave/i.clear();
        dusk/Dusk.save();
        return;
    }
    
    private /*syn*/ void lambda$new$1(Object object) {
            // stack=1 locals=2 len=5
        if (this.loading != 0) goto L10;
        dusk/Dusk.save();
          L10:
        return;
    }
    
    private static /*syn*/ boolean lambda$new$0(EnumSetting enumSetting) {
            // stack=2 locals=1 len=8
        if (enumSetting.get() != dusk/Wave$Look.Custom) goto L14;
        goto L15;
          L14:
          L15:
        return 0;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=8
        dusk/Wave.LOGGER = org/slf4j/LoggerFactory.getLogger('Sober Shockwave');
        new dusk/Wave();
        dusk/Wave.SHOCKWAVE = new dusk/Wave();
        return;
    }
}
