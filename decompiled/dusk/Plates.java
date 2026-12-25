// === dusk/Plates   (dusk/Plates.class)
final class Plates extends dev/sober/module/Module {
    static final Plates instance;
    final Map opts;
     boolean loading;
    static final Map sight;
    
    private void <init>() {
            // stack=9 locals=3 len=196
        super('Custom Name Tags', 'Style names, health and nearby item labels.', dev/sober/module/Category.VISUALS);
        new java/util/LinkedHashMap();
        this.opts = new java/util/LinkedHashMap();
        new dev/sober/setting/EnumSetting('Style', 'Frosted glass, a solid pill or only the name', dusk/Plates$Style.Glass);
        this.put('style', new dev/sober/setting/EnumSetting('Style', 'Frosted glass, a solid pill or only the name', dusk/Plates$Style.Glass));
        new dev/sober/setting/BoolSetting('Faces', 'Their face next to the name (mobs get an icon)', 1);
        this.put('faces', new dev/sober/setting/BoolSetting('Faces', 'Their face next to the name (mobs get an icon)', 1));
        new dev/sober/setting/EnumSetting('Health', 'A line along the tag, or hearts as a number', dusk/Plates$Health.Bar);
        this.put('health', new dev/sober/setting/EnumSetting('Health', 'A line along the tag, or hearts as a number', dusk/Plates$Health.Bar));
        new dev/sober/setting/BoolSetting('Below name', 'The line a server shows under names, like a score', 1);
        this.put('below_name', new dev/sober/setting/BoolSetting('Below name', 'The line a server shows under names, like a score', 1));
        new dev/sober/setting/BoolSetting('Your own tag', 'See your own tag in third person', 1);
        this.put('own', new dev/sober/setting/BoolSetting('Your own tag', 'See your own tag in third person', 1));
        new dev/sober/setting/BoolSetting('Named mobs', 'Pets and every other mob with a name', 1);
        this.put('mobs', new dev/sober/setting/BoolSetting('Named mobs', 'Pets and every other mob with a name', 1));
        new dev/sober/setting/EnumSetting('Dropped items', 'Name and amount above items on the ground', dusk/Plates$Items.Nearby);
        this.put('items', new dev/sober/setting/EnumSetting('Dropped items', 'Name and amount above items on the ground', dusk/Plates$Items.Nearby));
        new dev/sober/setting/IntSetting('Item range', 'How far away loaded item tags show, including through walls', 12, 4, 128);
        this.put('item_range', new dev/sober/setting/IntSetting('Item range', 'How far away loaded item tags show, including through walls', 12, 4, 128));
        new dev/sober/setting/BoolSetting('Group piles', 'Items lying together share one card', 1);
        this.put('piles', new dev/sober/setting/BoolSetting('Group piles', 'Items lying together share one card', 1));
        new dev/sober/setting/IntSetting('Size (%)', '', 100, 50, 200);
        this.put('size', new dev/sober/setting/IntSetting('Size (%)', '', 100, 50, 200));
        new dev/sober/setting/IntSetting('Shrink with distance (%)', 'At 0% every tag keeps the same size', 60, 0, 100);
        this.put('shrink', new dev/sober/setting/IntSetting('Shrink with distance (%)', 'At 0% every tag keeps the same size', 60, 0, 100));
        new dev/sober/setting/IntSetting('Background opacity (%)', '', 80, 0, 100);
        this.put('opacity', new dev/sober/setting/IntSetting('Background opacity (%)', '', 80, 0, 100));
        new dev/sober/setting/EnumSetting('Font', 'Sober or Minecraft lettering', dusk/Plates$Font.Sober);
        this.put('font', new dev/sober/setting/EnumSetting('Font', 'Sober or Minecraft lettering', dusk/Plates$Font.Sober));
        new dev/sober/setting/BoolSetting('Team colours', 'Names in the colours the server gives them', 1);
        this.put('team_colours', new dev/sober/setting/BoolSetting('Team colours', 'Names in the colours the server gives them', 1));
        new dev/sober/setting/EnumSetting('Through walls', 'Players, mobs and dropped items behind blocks; sneaking tags stay hidden', dusk/Plates$Walls.Dim);
        this.put('walls', new dev/sober/setting/EnumSetting('Through walls', 'Players, mobs and dropped items behind blocks; sneaking tags stay hidden', dusk/Plates$Walls.Dim));
        new dev/sober/setting/IntSetting('Player & mob range', 'Maximum distance for player and mob tags', 128, 4, 512);
        this.put('entity_range', new dev/sober/setting/IntSetting('Player & mob range', 'Maximum distance for player and mob tags', 128, 4, 512));
        ((dev/sober/setting/Setting) this.opts.get('opacity')).visible([lambda: getAsBoolean(this)]);
        o1 = java/util/List.of('item_range', 'piles').iterator();
          L382:
        if (o1.hasNext() == 0) goto L427;
        o2 = ((java/lang/String) o1.next());
        ((dev/sober/setting/Setting) this.opts.get(o2)).visible([lambda: getAsBoolean(this)]);
        goto L382;
          L427:
        return;
    }
    
     void put(String s, Setting setting) {
            // stack=3 locals=3 len=16
        this.opts.put(s, setting);
        this.add(setting);
        setting.onChanged([lambda: accept(this)]);
        return;
    }
    
     Object val(String s) {
            // stack=2 locals=2 len=7
        return ((dev/sober/setting/Setting) this.opts.get(s)).get();
    }
    
     int num(String s) {
            // stack=2 locals=2 len=6
        return ((java/lang/Integer) this.val(s)).intValue();
    }
    
     boolean yes(String s) {
            // stack=2 locals=2 len=6
        return ((java/lang/Boolean) this.val(s)).booleanValue();
    }
    
    static void add(ModuleManager moduleManager, int int, Enum[] enumArr) {
            // stack=3 locals=3 len=9
        dusk/Plates.instance.setEnabledSilently(dusk/Dusk.enabled[4]);
        moduleManager.add(dusk/Plates.instance);
        return;
    }
    
    static void load(Properties properties) {
            // stack=2 locals=3 len=21
        o1 = dusk/Plates.instance;
        o1.loading = 1;
        o1.opts.forEach([lambda: accept(properties)]);
        o1.loading = 0;
        goto L40;
        o2 = <stack-empty>;
        o1.loading = 0;
        throw o2;
          L40:
        return;
    }
    
    static void save(Properties properties) {
            // stack=2 locals=1 len=6
        dusk/Plates.instance.opts.forEach([lambda: accept(properties)]);
        return;
    }
    
     boolean bindable() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     void onEnable() {
            // stack=3 locals=1 len=6
        dusk/Dusk.enabled[4] = 1;
        dusk/Dusk.save();
        return;
    }
    
     void onDisable() {
            // stack=3 locals=1 len=8
        dusk/Dusk.enabled[4] = 0;
        dusk/Dusk.save();
        dusk/Plates.sight.clear();
        return;
    }
    
    static boolean active() {
            // stack=1 locals=0 len=3
        return dusk/Plates.instance.isActive();
    }
    
    static boolean handles(class_1297 class_1297) {
            // stack=2 locals=1 len=41
        if (dusk/Plates.active() == 0) goto L20;
        if (class_1297.method_5805() == 0) goto L20;
        if (class_1297.method_5767() == 0) goto L22;
          L20:
        return 0;
          L22:
        if ((class_1297 instanceof net/minecraft/class_742) == 0) goto L31;
        return 1;
          L31:
        if ((class_1297 instanceof net/minecraft/class_1542) == 0) goto L58;
        if (dusk/Plates.instance.val('items') == dusk/Plates$Items.Off) goto L56;
        goto L57;
          L56:
          L57:
        return 0;
          L58:
        if ((class_1297 instanceof net/minecraft/class_1309) == 0) goto L87;
        if (dusk/Plates.instance.yes('mobs') == 0) goto L87;
        if (class_1297.method_5797() == null) goto L87;
        goto L88;
          L87:
          L88:
        return 0;
    }
    
    static void render(class_332 class_332, class_9779 class_9779) {
            // stack=4 locals=3 len=23
        o2 = net/minecraft/class_310.method_1551();
        if (dusk/Plates.active() == 0) goto L34;
        if (o2.field_1724 == null) goto L34;
        if (o2.field_1687 == null) goto L34;
        if (o2.field_1690.field_1842 == 0) goto L35;
          L34:
        return;
          L35:
        dusk/Plates.instance.frame(class_332, class_9779.method_60637(0), o2);
        return;
    }
    
     void frame(class_332 class_332, float float, class_310 class_310) {
            // stack=11 locals=31 len=377
        o4 = class_310.field_1773.method_19418();
        o5 = o4.method_71156();
        i6 = class_332.method_51421();
        i7 = class_332.method_51443();
        l8 = java/lang/System.nanoTime();
        new java/util/ArrayList();
        o10 = new java/util/ArrayList();
        i11 = 16;
        i12 = 0;
        o13 = class_310.field_1687.method_18112().iterator();
          L63:
        if (o13.hasNext() == 0) goto L738;
        o14 = ((net/minecraft/class_1297) o13.next());
        if (dusk/Plates.handles(o14) != 0) goto L96;
        goto L63;
          L96:
        if (o14 != class_310.field_1724) goto L109;
        goto L110;
          L109:
          L110:
        i15 = 0;
        i16 = (o14 instanceof net/minecraft/class_1542);
        if (i15 == 0) goto L149;
        if (this.yes('own') == 0) goto L63;
        if (class_310.field_1690.method_31044().method_31034() == 0) goto L149;
        goto L63;
          L149:
        if (i16 == 0) goto L164;
        if (i12 < 96) goto L164;
        goto L63;
          L164:
        if (i16 == 0) goto L188;
        goto L191;
          L188:
          L191:
        o17 = 0.0.method_1031((double) o14.method_17682(), 0.1 + 0.25, 0.0);
        d18 = o5.method_1022(o17);
        if (i16 == 0) goto L220;
        goto L222;
          L220:
          L222:
        if (Double.compare(this, (double) 'item_range'.num('entity_range')) <= 0) goto L233;
        goto L63;
          L233:
        o20 = class_310.field_1773.method_70778(o17);
        d21 = o20.method_10216();
        d23 = o20.method_10214();
        d25 = o20.method_10215();
        if (Double.compare(d25, -1.0) < 0) goto L63;
        if (Double.compare(d25, 1.0) >= 0) goto L63;
        if (Double.compare(java/lang/Math.abs(d21), 1.0) > 0) goto L63;
        if (Double.compare(java/lang/Math.abs(d23), 1.0) <= 0) goto L304;
        goto L63;
          L304:
        if (i16 == 0) goto L355;
        if (this.val('items') != dusk/Plates$Items.LookingAt) goto L355;
        if (class_310.field_1692 == o14) goto L355;
        if (Double.compare(java/lang/Math.hypot(d21 * (double) i6 / (double) i7, d23), 0.14) <= 0) goto L355;
        goto L63;
          L355:
        if (o14.method_5715() == 0) goto L369;
        goto L370;
          L369:
          L370:
        f27 = 1.0f;
        if (i15 != 0) goto L551;
        if (this.val('walls') != dusk/Plates$Walls.Show) goto L397;
        if (o14.method_5715() == 0) goto L551;
          L397:
        o28 = ((dusk/Plates$Sight) dusk/Plates.sight.get(o14));
        if (o28 == null) goto L432;
        // lcmp l8 - o28.time <=> 90000000
        if (cmp <= 0) goto L510;
          L432:
        if (i11 <= 0) goto L510;
        i11 += 255;
        new net/minecraft/class_3959(o5, o17, net/minecraft/class_3959$class_3960.field_23142, net/minecraft/class_3959$class_242.field_1348, class_310.field_1724);
        o29 = new net/minecraft/class_3959(o5, o17, net/minecraft/class_3959$class_3960.field_23142, net/minecraft/class_3959$class_242.field_1348, class_310.field_1724);
        if (class_310.field_1687.method_17742(o29).method_17783() != net/minecraft/class_239$class_240.field_1333) goto L491;
        goto L492;
          L491:
          L492:
        l8 = new dusk/Plates$Sight(1, 0);
        o28 = new dusk/Plates$Sight{};
        dusk/Plates.sight.put(o14, o28);
          L510:
        if (o28 == null) goto L523;
        if (o28.clear != 0) goto L551;
          L523:
        if (this.val('walls') == dusk/Plates$Walls.Hide) goto L63;
        if (o14.method_5715() == 0) goto L546;
        goto L63;
          L546:
        f27 = 0.4000000059604645;
          L551:
        if (i16 == 0) goto L669;
        i12 += 1;
        if (this.yes('piles') == 0) goto L669;
        o28 = null;
        o29 = o10.iterator();
          L578:
        if (o29.hasNext() == 0) goto L651;
        o30 = ((dusk/Plates$Card) o29.next());
        if (o30.pile.isEmpty() != 0) goto L648;
        if (Double.compare(o30.pos.method_1025(o17), 1.6) >= 0) goto L648;
        if (Float.compare(o30.alpha, f27) != 0) goto L648;
        o28 = o30;
        goto L651;
          L648:
        goto L578;
          L651:
        if (o28 == null) goto L669;
        o28.append(((net/minecraft/class_1542) o14));
        goto L63;
          L669:
        new dusk/Plates$Card(o14, o17, d18, (float) 1.0 + d21 * (double) i6 / 2.0, (float) 1.0 - d23 * (double) i7 / 2.0, f27);
        o28 = new dusk/Plates$Card(o14, o17, d18, (float) 1.0 + d21 * (double) i6 / 2.0, (float) 1.0 - d23 * (double) i7 / 2.0, f27);
        if (i16 == 0) goto L727;
        o28.append(((net/minecraft/class_1542) o14));
          L727:
        o10.add(o28);
        goto L63;
          L738:
        o10.sort(java/util/Comparator.comparingDouble([lambda: applyAsDouble()]));
        o13 = o10.iterator();
          L758:
        if (o13.hasNext() == 0) goto L864;
        o14 = ((dusk/Plates$Card) o13.next());
        i15 = (float) this.num('size') * 0.009999999776482582 * 1.0f - (float) this.num('shrink') * 0.009999999776482582 * (float) java/lang/Math.min(1.0, o14.dist / 80.0);
        this.paint(class_332, o14.entity, o14.name(), o14.x, o14.y, java/lang/Math.max(0.3199999928474426, i15), o14.alpha, 0);
        goto L758;
          L864:
        return;
    }
    
    static void preview(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=9 locals=7 len=44
        o5 = net/minecraft/class_310.method_1551();
        o6 = o5.field_1724;
        if (o6 != null) goto L29;
        goto L39;
          L29:
          L39:
        class_332.paint(o6, 'Sober', o6.method_5477().getString(), (float) int + (float) int3 / 2.0f, (float) int2 + (float) int4 / 2.0f, java/lang/Math.min((float) int4 / 34.0, (float) dusk/Plates.instance.num('size') * 0.014000000432133675), 1.0f, 1);
        return;
    }
    
    static void pill(class_332 class_332, int int, int int2, int int3, int int4, int int5) {
            // stack=6 locals=6 len=93
        if (int5 >>> 24 != 0) goto L9;
        return;
          L9:
        class_332.method_25294(int + 3, int2, int + int3 - 3, int2 + 1, int5);
        class_332.method_25294(int + 1, int2 + 1, int + int3 - 1, int2 + 3, int5);
        class_332.method_25294(int, int2 + 3, int + int3, int2 + int4 - 3, int5);
        class_332.method_25294(int + 1, int2 + int4 - 3, int + int3 - 1, int2 + int4 - 1, int5);
        class_332.method_25294(int + 3, int2 + int4 - 1, int + int3 - 3, int2 + int4, int5);
        return;
    }
    
     void paint(class_332 class_332, class_1297 class_1297, String s, float float, float float2, float float3, float float4, boolean boolean) {
            // stack=12 locals=29 len=432
        o9 = net/minecraft/class_310.method_1551().field_1772;
        if ((class_1297 instanceof net/minecraft/class_1309) != 0) goto L20;
        if (boolean == 0) goto L24;
          L20:
        goto L25;
          L24:
          L25:
        i10 = 0;
        if (this.yes('faces') == 0) goto L45;
        if (i10 == 0) goto L45;
        goto L46;
          L45:
          L46:
        i11 = 0;
        if ((class_1297 instanceof net/minecraft/class_1309) == 0) goto L69;
        o13 = ((net/minecraft/class_1309) class_1297);
        goto L72;
          L69:
          L72:
        f12 = 20.0;
        if ((class_1297 instanceof net/minecraft/class_1309) == 0) goto L95;
        o14 = ((net/minecraft/class_1309) class_1297);
        goto L98;
          L95:
          L98:
        o13 = 20.0;
        if (i10 == 0) goto L121;
        if (this.val('health') != dusk/Plates$Health.Bar) goto L121;
        goto L122;
          L121:
          L122:
        o14 = 0;
        if (this.val('style') != dusk/Plates$Style.Glass) goto L140;
        goto L141;
          L140:
          L141:
        i15 = 0;
        if (this.yes('below_name') == 0) goto L173;
        if ((class_1297 instanceof net/minecraft/class_742) == 0) goto L173;
        o17 = ((net/minecraft/class_742) class_1297);
        goto L174;
          L173:
          L174:
        o16 = null;
        if (o16 != null) goto L186;
        goto L193;
          L186:
          L193:
        o17 = o16.getString();
        if (i10 == 0) goto L234;
        if (this.val('health') != dusk/Plates$Health.Hearts) goto L234;
        goto L236;
          L234:
          L236:
        o18 = '';
        if (s.length() <= 82) goto L260;
        s = [lambda: makeConcatWithConstants(s.substring(0, 79))];
          L260:
        o19 = net/minecraft/class_2561.method_43470(s);
        if (this.val('font') != dusk/Plates$Font.Sober) goto L306;
        new net/minecraft/class_11719$class_11721(net/minecraft/class_2960.method_60655('sober', 'inter_bold'));
        o19.method_10862(net/minecraft/class_2583.field_24360.method_27704(new net/minecraft/class_11719$class_11721(net/minecraft/class_2960.method_60655('sober', 'inter_bold'))));
          L306:
        i20 = o9.method_27525(o19);
        if (i11 == 0) goto L335;
        goto L336;
          L335:
          L336:
        i21 = java/lang/Math.max(13 + 0, o9.method_1727(o17)) + 12;
        if (o14 == 0) goto L363;
        goto L364;
          L363:
          L364:
        if (o17.isEmpty() == 0) goto L377;
        goto L379;
          L377:
          L379:
        i22 = 0 + 10;
        i23 = (int) 255.0 * float4 << 24;
        float3 = java/lang/Math.min(float3, (float) class_332.method_51421() - 6.0 / (float) i21);
        o24 = class_332.method_51448();
        o24.pushMatrix();
        if (boolean == 0) goto L462;
        goto L466;
          L462:
          L466:
        (float) (-i21) / 2.0f.translate((float) (-i22) / 2.0f, (float) (-i22));
        if (this.val('style') == dusk/Plates$Style.Minimal) goto L558;
        i25 = java/lang/Math.round(float4 * (float) this.num('opacity') * 2.549999952316284);
        if (i15 == 0) goto L524;
        goto L527;
          L524:
          L527:
        dusk/Plates.pill(0, 0, i21, i22, i25 << 24, 2700619 | 1053210);
        if (i15 == 0) goto L558;
        class_332.method_25294(3, 0, i21 - 3, 1, i25 / 2 << 24 | 14281983);
          L558:
        if (i11 == 0) goto L616;
        if ((class_1297 instanceof net/minecraft/class_742) == 0) goto L598;
        i25 = ((net/minecraft/class_742) class_1297);
        net/minecraft/class_7532.method_44443(class_332, i25.method_52814(), 5, 3, 10, i23 | 16777215);
        goto L616;
          L598:
        class_332.method_51433(o9, '◆', 5, 4, i23 | 7461375, 0);
          L616:
        if (i11 == 0) goto L626;
        goto L628;
          L626:
          L628:
        i25 = 6;
        if (this.yes('team_colours') == 0) goto L657;
        if (class_1297 == null) goto L657;
        if (class_1297.method_5781() == null) goto L657;
        goto L660;
          L657:
          L660:
        i26 = 16777215;
        class_332.method_51439(o9, o19, i25, 4, i23 | i26 & 16777215, 1);
        if (o18.isEmpty() != 0) goto L712;
        class_332.method_51433(o9, o18, i25 + i20, 4, i23 | 16740741, 1);
          L712:
        if (o17.isEmpty() != 0) goto L749;
        class_332.method_51433(o9, o17, i21 - o9.method_1727(o17) / 2, 14, i23 | 14477823, 1);
          L749:
        if (o14 == 0) goto L852;
        class_332.method_25294(5, i22 - 4, i21 - 5, i22 - 2, i23 | 3423047);
        i27 = 5 + java/lang/Math.round((float) i21 - 10 * java/lang/Math.clamp(f12 / java/lang/Math.max(1.0f, o13), 0.0f, 1.0f));
        if (i27 <= 5) goto L852;
        if (Double.compare((double) f12, (double) o13 * 0.3) >= 0) goto L845;
        goto L848;
          L845:
          L848:
        5.method_25294(i22 - 4, i27, i22 - 2, i23, 16732778 | 5368234);
          L852:
        o24.popMatrix();
        goto L872;
        o28 = class_332;
        o24.popMatrix();
        throw o28;
          L872:
        return;
    }
    
    private static /*syn*/ double lambda$frame$5(Plates$Card platesCard) {
            // stack=2 locals=1 len=4
        return (-platesCard.dist);
    }
    
    private static /*syn*/ void lambda$save$4(Properties properties, String s, Setting setting) {
            // stack=3 locals=3 len=9
        properties.setProperty([lambda: makeConcatWithConstants(s)], setting.save().toString());
        return;
    }
    
    private static /*syn*/ void lambda$load$3(Properties properties, String s, Setting setting) {
            // stack=2 locals=5 len=16
        o3 = properties.getProperty([lambda: makeConcatWithConstants(s)]);
        setting.reset();
        if (o3 == null) goto L32;
        setting.load(com/google/gson/JsonParser.parseString(o3));
        goto L32;
        o4 = <stack-empty>;
          L32:
        return;
    }
    
    private /*syn*/ void lambda$put$2(Object object) {
            // stack=1 locals=2 len=5
        if (this.loading != 0) goto L10;
        dusk/Dusk.save();
          L10:
        return;
    }
    
    private /*syn*/ boolean lambda$new$1() {
            // stack=2 locals=1 len=9
        if (this.val('items') == dusk/Plates$Items.Off) goto L16;
        goto L17;
          L16:
          L17:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=2 locals=1 len=9
        if (this.val('style') == dusk/Plates$Style.Minimal) goto L16;
        goto L17;
          L16:
          L17:
        return 0;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=9
        new dusk/Plates();
        dusk/Plates.instance = new dusk/Plates();
        new java/util/WeakHashMap();
        dusk/Plates.sight = new java/util/WeakHashMap();
        return;
    }
}
