// === dusk/ItemGlow   (dusk/ItemGlow.class)
final class ItemGlow extends dev/sober/module/Module {
    static final ItemGlow RADIANCE;
    final ItemGlow$Choice style;
    final ItemGlow$Choice palette;
    final ItemGlow$Choice mobs;
    final Wave$Tint color;
    final Wave$Option hand;
    final Wave$Option items;
    final Wave$Option players;
    final Wave$Option drops;
    final Wave$Option sparkles;
    final Wave$Option hits;
    final Wave$Option health;
    final Wave$Option rarity;
    final ItemGlow$Amount width;
    final ItemGlow$Amount glow;
    final ItemGlow$Amount fill;
    final ItemGlow$Amount speed;
    final ItemGlow$Amount range;
     boolean loading;
    
    private void <init>() {
            // stack=10 locals=4 len=197
        super('Item Glow', 'Light up held items, hands, dropped items and creatures.', dev/sober/module/Category.VISUALS);
        this.group('Look');
        this.style = this.choose('Style', 'Glow, rising aura or a clean outline.', dusk/ItemGlow$Style.Glow);
        this.palette = this.choose('Palette', 'Choose the light colours.', dusk/Wave$Look.Accent);
        new dev/sober/render/Color(98, 173, 255, 255);
        new dev/sober/setting/ColorSetting('Colour', 'Base colour for custom glow.', new dev/sober/render/Color(98, 173, 255, 255));
        o1 = new dev/sober/setting/ColorSetting('Colour', 'Base colour for custom glow.', new dev/sober/render/Color(98, 173, 255, 255));
        o1.visible([lambda: getAsBoolean(this)]);
        this.add(o1);
        new dusk/Wave$Tint(o1);
        this.color = new dusk/Wave$Tint(o1);
        this.group('What glows');
        this.hand = this.option('Your hand', 'Your first-person arm.', 1);
        this.items = this.option('Held items', 'Items in either hand.', 1);
        this.players = this.option('Players', 'Other players and your third-person model.', 1);
        this.mobs = this.choose('Mobs', 'All creatures, monsters only or none.', dusk/ItemGlow$Mobs.All);
        this.drops = this.option('Dropped items', 'Items lying on the ground.', 1);
        this.group('Fine-tuning');
        this.width = this.amount('Line width', 'Width of the edge in pixels.', 4, 1, 8, 2);
        this.glow = this.amount('Glow (%)', 'Reach of the soft light.', 60, 5, 100, 100);
        this.glow.s().visible([lambda: getAsBoolean(this)]);
        this.fill = this.amount('Fill (%)', 'Tint inside the outline.', 20, 0, 100, 100);
        this.speed = this.amount('Animation speed (%)', 'Set to zero for still colours.', 100, 0, 300, 100);
        this.range = this.amount('Range', 'Maximum distance in blocks.', 48, 8, 128, 1);
        this.group('Extras');
        this.sparkles = this.option('Sparkles', 'Twinkling lights along the edge.', 1);
        this.hits = this.option('Hit flash', 'Flash and ripple when hit.', 1);
        this.health = this.option('Health colours', 'Warmer colours at lower health.', 0);
        this.rarity = this.option('Rarity colours', 'Colour rare items by rarity.', 0);
        o2 = this.getSettings().iterator();
          L365:
        if (o2.hasNext() == 0) goto L398;
        o3 = ((dev/sober/setting/Setting) o2.next());
        o3.onChanged([lambda: accept(this)]);
        goto L365;
          L398:
        return;
    }
    
    private ItemGlow$Choice choose(String s, String s2, Enum enum) {
            // stack=5 locals=5 len=16
        new dev/sober/setting/EnumSetting(s, s2, enum);
        o4 = new dev/sober/setting/EnumSetting(s, s2, enum);
        this.add(o4);
        new dusk/ItemGlow$Choice(o4);
        return new dusk/ItemGlow$Choice(o4);
    }
    
    private ItemGlow$Amount amount(String s, String s2, int int, int int2, int int3, int int4) {
            // stack=9 locals=8 len=22
        new dusk/ItemGlow$1(this, s, s2, int, int2, int3, int4);
        o7 = new dusk/ItemGlow$1(this, s, s2, int, int2, int3, int4);
        this.add(o7);
        new dusk/ItemGlow$Amount(o7, (float) int4);
        return new dusk/ItemGlow$Amount(o7, (float) int4);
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
        moduleManager.add(dusk/ItemGlow.RADIANCE);
        return;
    }
    
    static void load(Properties properties) {
            // stack=4 locals=7 len=51
        o1 = dusk/ItemGlow.RADIANCE;
        o1.loading = 1;
        o1.setEnabledSilently(java/lang/Boolean.parseBoolean(properties.getProperty('itemGlow.enabled', 'false')));
        o2 = o1.getSettings().iterator();
          L36:
        if (o2.hasNext() == 0) goto L96;
        o3 = ((dev/sober/setting/Setting) o2.next());
        o3.reset();
        o4 = properties.getProperty([lambda: makeConcatWithConstants(o3.name)]);
        if (o4 == null) goto L93;
        o3.load(com/google/gson/JsonParser.parseString(o4));
        goto L93;
        o5 = <stack-empty>;
          L93:
        goto L36;
          L96:
        o1.loading = 0;
        goto L114;
        o6 = <stack-empty>;
        o1.loading = 0;
        throw o6;
          L114:
        return;
    }
    
    static void save(Properties properties) {
            // stack=3 locals=4 len=31
        o1 = dusk/ItemGlow.RADIANCE;
        properties.setProperty('itemGlow.enabled', [lambda: makeConcatWithConstants(o1.isActive())]);
        o2 = o1.getSettings().iterator();
          L31:
        if (o2.hasNext() == 0) goto L74;
        o3 = ((dev/sober/setting/Setting) o2.next());
        properties.setProperty([lambda: makeConcatWithConstants(o3.name)], o3.save().toString());
        goto L31;
          L74:
        return;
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
            // stack=0 locals=1 len=2
        dusk/Dusk.save();
        return;
    }
    
    private /*syn*/ void lambda$new$2(Object object) {
            // stack=1 locals=2 len=5
        if (this.loading != 0) goto L10;
        dusk/Dusk.save();
          L10:
        return;
    }
    
    private /*syn*/ boolean lambda$new$1() {
            // stack=2 locals=1 len=10
        if (this.style.get().equals('Outline') != 0) goto L20;
        goto L21;
          L20:
          L21:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=2 locals=1 len=6
        return this.palette.get().equals('Custom');
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=5
        new dusk/ItemGlow();
        dusk/ItemGlow.RADIANCE = new dusk/ItemGlow();
        return;
    }
}
