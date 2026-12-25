// === dusk/Atmosphere   (dusk/Atmosphere.class)
final class Atmosphere extends dev/sober/module/Module implements dev/sober/module/Presets {
    static final Logger LOGGER;
    final Atmosphere$Choice mode;
    final Atmosphere$Amount intensity;
    final Atmosphere$Amount wind;
    final Atmosphere$Amount size;
    final Atmosphere$Amount range;
    final Atmosphere$Amount coverage;
    final Atmosphere$Amount lightning;
    final Atmosphere$Amount volume;
    final Wave$Option ground;
    final Wave$Option reflections;
    final Wave$Option storm;
    final Wave$Option sound;
    static boolean loading;
    static final Atmosphere WEATHER;
    
    static class_2960 id(String s) {
            // stack=2 locals=1 len=4
        return net/minecraft/class_2960.method_60655('soberair', s);
    }
    
    private Atmosphere$Amount pct(String s, String s2, int int, int int2, int int3) {
            // stack=10 locals=6 len=17
        new dev/sober/setting/IntSetting([lambda: makeConcatWithConstants(s)], s2, int, int2, int3);
        new dusk/Atmosphere$Amount(((dev/sober/setting/IntSetting) this.add(new dev/sober/setting/IntSetting([lambda: makeConcatWithConstants(s)], s2, int, int2, int3))), 0.01);
        return new dusk/Atmosphere$Amount(((dev/sober/setting/IntSetting) this.add(new dev/sober/setting/IntSetting([lambda: makeConcatWithConstants(s)], s2, int, int2, int3))), 0.01);
    }
    
    private Wave$Option flag(String s, String s2, boolean boolean) {
            // stack=8 locals=4 len=13
        new dev/sober/setting/BoolSetting(s, s2, boolean);
        new dusk/Wave$Option(((dev/sober/setting/BoolSetting) this.add(new dev/sober/setting/BoolSetting(s, s2, boolean))));
        return new dusk/Wave$Option(((dev/sober/setting/BoolSetting) this.add(new dev/sober/setting/BoolSetting(s, s2, boolean))));
    }
    
    private void <init>() {
            // stack=11 locals=3 len=195
        super('Atmosphere', 'Local rain or snowfall with wind and ground effects.', dev/sober/module/Category.VISUALS);
        new dev/sober/setting/EnumSetting('Precipitation', 'Select a preset.', dusk/Atmosphere$Type.Rain);
        new dusk/Atmosphere$Choice(new dev/sober/setting/EnumSetting('Precipitation', 'Select a preset.', dusk/Atmosphere$Type.Rain));
        this.mode = new dusk/Atmosphere$Choice(new dev/sober/setting/EnumSetting('Precipitation', 'Select a preset.', dusk/Atmosphere$Type.Rain));
        this.add(this.mode.setting.visible([lambda: getAsBoolean()]));
        this.group('Precipitation');
        this.intensity = this.pct('Intensity', 'How much rain or snow falls.', 100, 10, 200);
        this.wind = this.pct('Wind', 'Strength of passing gusts.', 45, 0, 200);
        this.size = this.pct('Particle size', 'Size of drops and snowflakes.', 100, 50, 200);
        new dev/sober/setting/IntSetting('Range', 'Distance in blocks.', 24, 8, 40);
        new dusk/Atmosphere$Amount(((dev/sober/setting/IntSetting) this.add(new dev/sober/setting/IntSetting('Range', 'Distance in blocks.', 24, 8, 40))), 1.0);
        this.range = new dusk/Atmosphere$Amount(((dev/sober/setting/IntSetting) this.add(new dev/sober/setting/IntSetting('Range', 'Distance in blocks.', 24, 8, 40))), 1.0);
        this.group('Surfaces');
        this.ground = this.flag('Ground effects', 'Wet surfaces or snow cover.', 1);
        this.coverage = this.pct('Coverage', 'How much of the exposed ground is covered.', 85, 0, 100);
        java/util/Objects.requireNonNull(this.ground);
        this.coverage.setting.visible([lambda: getAsBoolean(this.ground)]);
        this.reflections = this.flag('Reflections', 'Reflect scenery in the rain.', 1);
        this.reflections.s().visible([lambda: getAsBoolean(this)]);
        this.group('Storm');
        this.storm = this.flag('Thunderstorm', 'Add lightning and distant thunder during rain.', 0);
        this.storm.s().visible([lambda: getAsBoolean(this)]);
        this.lightning = this.pct('Lightning', 'Flash brightness. Set to zero to disable.', 65, 0, 100);
        this.lightning.setting.visible([lambda: getAsBoolean(this)]);
        this.group('Sound');
        this.sound = this.flag('Ambient sounds', 'Rain, snow and wind.', 1);
        this.volume = this.pct('Volume', 'Also follows the Minecraft weather volume.', 65, 0, 100);
        java/util/Objects.requireNonNull(this.sound);
        this.volume.setting.visible([lambda: getAsBoolean(this.sound)]);
        o1 = this.getSettings().iterator();
          L386:
        if (o1.hasNext() == 0) goto L418;
        o2 = ((dev/sober/setting/Setting) o1.next());
        o2.onChanged([lambda: accept()]);
        goto L386;
          L418:
        return;
    }
    
     boolean enabled() {
            // stack=2 locals=1 len=7
        return dusk/cord/ClearView.weather(this.isActive(), this.mode.get());
    }
    
     boolean bindable() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     int presetCount() {
            // stack=1 locals=1 len=2
        return 2;
    }
    
     String presetName(int int) {
            // stack=2 locals=2 len=5
        return dusk/Atmosphere$Type.values()[int].name();
    }
    
     int presetColor(int int) {
            // stack=1 locals=2 len=6
        if (int != 0) goto L9;
        goto L11;
          L9:
          L11:
        return -1639681;
    }
    
     boolean presetActive(int int) {
            // stack=2 locals=2 len=12
        if (((dusk/Atmosphere$Type) this.mode.setting.get()).ordinal() != int) goto L24;
        goto L25;
          L24:
          L25:
        return 0;
    }
    
     String presetDescription() {
            // stack=1 locals=1 len=2
        return 'Choose rain or snow.';
    }
    
     void selectPreset(int int) {
            // stack=3 locals=2 len=13
        if (int < 0) goto L24;
        if (int >= 2) goto L24;
        this.mode.setting.set(dusk/Atmosphere$Type.values()[int]);
          L24:
        return;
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
    
    static void register(ModuleManager moduleManager) {
            // stack=2 locals=1 len=4
        moduleManager.add(dusk/Atmosphere.WEATHER);
        return;
    }
    
    static void load(Properties properties) {
            // stack=4 locals=6 len=44
        dusk/Atmosphere.loading = 1;
        dusk/Atmosphere.WEATHER.setEnabledSilently(java/lang/Boolean.parseBoolean(properties.getProperty('air.enabled', 'false')));
        o1 = dusk/Atmosphere.WEATHER.getSettings().iterator();
          L35:
        if (o1.hasNext() == 0) goto L88;
        o2 = ((dev/sober/setting/Setting) o1.next());
        o3 = properties.getProperty([lambda: makeConcatWithConstants(o2.name)]);
        if (o3 == null) goto L85;
        o2.load(com/google/gson/JsonParser.parseString(o3));
        goto L85;
        o4 = <stack-empty>;
          L85:
        goto L35;
          L88:
        dusk/Atmosphere.loading = 0;
        goto L104;
        o5 = <stack-empty>;
        dusk/Atmosphere.loading = 0;
        throw o5;
          L104:
        return;
    }
    
    static void save(Properties properties) {
            // stack=3 locals=3 len=29
        properties.setProperty('air.enabled', [lambda: makeConcatWithConstants(dusk/Atmosphere.WEATHER.enabled())]);
        o1 = dusk/Atmosphere.WEATHER.getSettings().iterator();
          L31:
        if (o1.hasNext() == 0) goto L74;
        o2 = ((dev/sober/setting/Setting) o1.next());
        properties.setProperty([lambda: makeConcatWithConstants(o2.name)], o2.save().toString());
        goto L31;
          L74:
        return;
    }
    
    private static /*syn*/ void lambda$new$4(Object object) {
            // stack=1 locals=1 len=4
        if (dusk/Atmosphere.loading != 0) goto L9;
        dusk/Dusk.save();
          L9:
        return;
    }
    
    private /*syn*/ boolean lambda$new$3() {
            // stack=2 locals=1 len=13
        if (this.mode.is('Rain') == 0) goto L27;
        if (this.storm.enabled() == 0) goto L27;
        goto L28;
          L27:
          L28:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$2() {
            // stack=2 locals=1 len=5
        return this.mode.is('Rain');
    }
    
    private /*syn*/ boolean lambda$new$1() {
            // stack=2 locals=1 len=13
        if (this.ground.enabled() == 0) goto L27;
        if (this.mode.is('Rain') == 0) goto L27;
        goto L28;
          L27:
          L28:
        return 0;
    }
    
    private static /*syn*/ boolean lambda$new$0() {
            // stack=1 locals=0 len=2
        return 0;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=8
        dusk/Atmosphere.LOGGER = org/slf4j/LoggerFactory.getLogger('Sober Atmosphere');
        new dusk/Atmosphere();
        dusk/Atmosphere.WEATHER = new dusk/Atmosphere();
        return;
    }
}
