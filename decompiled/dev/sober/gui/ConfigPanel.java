// === dev/sober/gui/ConfigPanel   (dev/sober/gui/ConfigPanel.class)
final class ConfigPanel extends dev/sober/module/Module {
    static final ConfigPanel INSTANCE;
    static Profiles db;
    static int selected;
    static boolean editing;
    static boolean replaceName;
    static String buffer;
    static String msg;
    static int confirm;
    static long until;
    static final String FONT;
    static final List buttons;
    static boolean codeField;
    
    private void <init>() {
            // stack=4 locals=1 len=6
        super('Configs', 'Saved module switches', dev/sober/module/Category.CONFIG);
        return;
    }
    
    static boolean ready() {
            // stack=4 locals=1 len=23
        if (dev/sober/gui/ConfigPanel.db != null) goto L55;
        new dev/sober/gui/Profiles(net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-module-slots.properties'));
        dev/sober/gui/ConfigPanel.db = new dev/sober/gui/Profiles(net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-module-slots.properties'));
        dev/sober/gui/ConfigPanel.selected = java/lang/Math.max(0, dev/sober/gui/ConfigPanel.db.active);
        goto L55;
        o0 = <stack-empty>;
        dev/sober/gui/ConfigPanel.msg = 'Could not open saved profiles.';
        return 0;
          L55:
        return 1;
    }
    
    static int active() {
            // stack=1 locals=0 len=7
        if (dev/sober/gui/ConfigPanel.ready() == 0) goto L15;
        goto L16;
          L15:
          L16:
        return 1;
    }
    
    static String title(int int) {
            // stack=2 locals=1 len=20
        if (dev/sober/gui/ConfigPanel.ready() == 0) goto L40;
        if (int < 0) goto L40;
        if (int >= 5) goto L40;
        if (dev/sober/gui/ConfigPanel.db.slots[int] == null) goto L40;
        goto L42;
          L40:
          L42:
        return '';
    }
    
    static boolean include(Module module) {
            // stack=3 locals=1 len=22
        if (dusk/bridge/Addons.share(module) == 0) goto L49;
        if ((module instanceof dev/sober/gui/MenuOptions) != 0) goto L49;
        if (module.category == dev/sober/module/Category.CONFIG) goto L49;
        if (java/util/Set.of('Auto Sell', 'Auction Sniper', 'Panic Order').contains(module.name) != 0) goto L49;
        goto L50;
          L49:
          L50:
        return 0;
    }
    
    static Set snapshot() {
            // stack=2 locals=3 len=29
        new java/util/TreeSet();
        o0 = new java/util/TreeSet();
        o1 = dev/sober/SoberClient.MODULES.all().iterator();
          L20:
        if (o1.hasNext() == 0) goto L67;
        o2 = ((dev/sober/module/Module) o1.next());
        if (dev/sober/gui/ConfigPanel.include(o2) == 0) goto L64;
        if (o2.isActive() == 0) goto L64;
        o0.add(o2.name);
          L64:
        goto L20;
          L67:
        return o0;
    }
    
    static String apply(Set set) {
            // stack=4 locals=7 len=68
        new prim array[0] = 0;
        new prim array[1] = 1;
        o1 = new prim array;
        i2 = o1.length;
        i3 = 0;
          L17:
        if (i3 >= i2) goto L112;
        i4 = o1[i3];
        o5 = dev/sober/SoberClient.MODULES.all().iterator();
          L40:
        if (o5.hasNext() == 0) goto L106;
        o6 = ((dev/sober/module/Module) o5.next());
        if (dev/sober/gui/ConfigPanel.include(o6) == 0) goto L103;
        if (set.contains(o6.name) != i4) goto L103;
        if (o6.isActive() == i4) goto L103;
        o6.setEnabled(i4);
          L103:
        goto L40;
          L106:
        i3 += 1;
        goto L17;
          L112:
        dev/sober/SoberClient.CONFIG.save();
        if (dev/sober/gui/ConfigPanel.snapshot().equals(set) == 0) goto L149;
        if (dev/sober/gui/ConfigPanel.db.active >= 0) goto L144;
        goto L151;
          L144:
        goto L151;
          L149:
          L151:
        return 'Some modules unavailable. Check switches.';
    }
    
    static void reset() {
            // stack=1 locals=0 len=9
        dev/sober/gui/ConfigPanel.editing = 0;
        dev/sober/gui/ConfigPanel.msg = '';
        dev/sober/gui/ConfigPanel.confirm = 1;
        dev/sober/gui/ConfigPanel.buttons.clear();
        return;
    }
    
    static boolean typing() {
            // stack=1 locals=0 len=2
        return dev/sober/gui/ConfigPanel.editing;
    }
    
    static void label(class_332 class_332, String s, int int, int int2, int int3, float float, int int4) {
            // stack=7 locals=7 len=16
        dev/sober/gui/MonoKit.mid(class_332, dev/sober/gui/MonoKit.fit(s, 'xuong-regular.ttf', float, (float) int3), 'xuong-regular.ttf', (float) int, (float) int2, float, int4);
        return;
    }
    
    static void button(class_332 class_332, int int, String s, int int2, int int3, int int4, int int5, int int6, int int7, boolean boolean, boolean boolean2) {
            // stack=8 locals=15 len=109
        new dev/sober/gui/ConfigPanel$Button(int, int2, int3, int4, int5);
        o11 = new dev/sober/gui/ConfigPanel$Button(int, int2, int3, int4, int5);
        if (boolean2 == 0) goto L33;
        dev/sober/gui/ConfigPanel.buttons.add(o11);
          L33:
        if (boolean == 0) goto L44;
        goto L45;
          L44:
          L45:
        i12 = 1;
        if (boolean == 0) goto L57;
        goto L59;
          L57:
          L59:
        if (boolean2 == 0) goto L83;
        if (o11.over((double) int6, (double) int7) == 0) goto L83;
        goto L84;
          L83:
          L84:
        i13 = 36 + 0;
        dev/sober/gui/MonoKit.rect(class_332, int2, int3, int4, int5, java/lang/Math.min(7, int5 / 3), dev/sober/gui/MenuKit.withAlpha(i12, i13));
        if (boolean == 0) goto L147;
        dev/sober/gui/Smooth.outline(class_332, int2, int3, int4, int5, java/lang/Math.min(7, int5 / 3), dev/sober/gui/MenuKit.withAlpha(i12, 186));
          L147:
        f14 = java/lang/Math.min(12.0, (float) int5 * 0.5799999833106995);
        if (boolean2 == 0) goto L207;
        goto L209;
          L207:
          L209:
        dev/sober/gui/MonoKit.midCenter(dev/sober/gui/MonoKit.fit(s, 'xuong-regular.ttf', f14, (float) int4 - 8), 'xuong-regular.ttf', (float) int2 + (float) int4 * 0.5, (float) int3 + (float) int5 * 0.5, f14, 1, 2147483647);
        return;
    }
    
    static void draw(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6, float float, float float2) {
            // stack=13 locals=29 len=618
        dev/sober/gui/ConfigPanel.buttons.clear();
        if (dev/sober/gui/ConfigPanel.ready() != 0) goto L31;
        dev/sober/gui/ConfigPanel.label(class_332, dev/sober/gui/ConfigPanel.msg, int, int2 + 12, int3, 11.0, 1);
        return;
          L31:
        i9 = 4;
        i10 = int3 * 34 / 100;
        i11 = int + i10 + 8;
        i12 = int3 - i10 - 8;
        i13 = java/lang/Math.min(42, int4 / 5);
        i14 = i13 - i9;
        i15 = int2 + int4 - i13 * 5 / 2;
        i16 = dev/sober/gui/Theme.accent();
        i17 = 0;
          L100:
        if (i17 >= 5) goto L486;
        i18 = i15 + i17 * i13;
        if (i17 != dev/sober/gui/ConfigPanel.selected) goto L128;
        goto L129;
          L128:
          L129:
        i19 = 0;
        new dev/sober/gui/ConfigPanel$Button(i17, int, i18, i10, i14);
        o20 = new dev/sober/gui/ConfigPanel$Button(i17, int, i18, i10, i14);
        dev/sober/gui/ConfigPanel.buttons.add(o20);
        if (i19 == 0) goto L170;
        goto L171;
          L170:
          L171:
        i21 = 1;
        if (i19 == 0) goto L195;
        goto L197;
          L195:
          L197:
        if (o20.over((double) int5, (double) int6) == 0) goto L216;
        goto L217;
          L216:
          L217:
        dev/sober/gui/MonoKit.rect(i18, i10, i14, 7, i21, 62, dev/sober/gui/MenuKit.withAlpha(16, 23 + 0));
        if (i19 == 0) goto L247;
        goto L249;
          L247:
          L249:
        dev/sober/gui/Smooth.outline(int, i18, i10, i14, 7, i21, dev/sober/gui/MenuKit.withAlpha(185, 42));
        i22 = java/lang/Math.min(23, i14 - 4);
        i23 = i18 + i14 / 2;
        if (i17 != dev/sober/gui/ConfigPanel.db.active) goto L315;
        goto L316;
          L315:
          L316:
        if (i17 != dev/sober/gui/ConfigPanel.db.active) goto L333;
        goto L335;
          L333:
          L335:
        dev/sober/gui/MonoKit.rect(i23 - i22 / 2, i22, i22, java/lang/Math.min(6, i22 / 2), -11279954, 1, dev/sober/gui/MenuKit.withAlpha(135, 24));
        if (i17 != dev/sober/gui/ConfigPanel.db.active) goto L358;
        goto L367;
          L358:
          L367:
        dev/sober/gui/MonoKit.midCenter('ON', [lambda: makeConcatWithConstants(i17 + 1)], 'xuong-regular.ttf', (float) int + 4 + (float) i22 * 0.5, (float) i23, java/lang/Math.min(10.0, (float) i22 * 0.5600000023841858), 1);
        if (dev/sober/gui/ConfigPanel.db.slots[i17] != null) goto L416;
        goto L417;
          L416:
          L417:
        i24 = 0;
        if (i24 == 0) goto L431;
        goto L436;
          L431:
          L436:
        if (i24 == 0) goto L476;
        goto L477;
          L476:
          L477:
        dev/sober/gui/ConfigPanel.label(dev/sober/gui/ConfigPanel.title(i17), int + i22 + 9, i23, i10 - i22 - 14, java/lang/Math.min(12.0, (float) i14 * 0.5299999713897705), -1711276033, 1);
        i17 += 1;
        goto L100;
          L486:
        i17 = dev/sober/gui/ConfigPanel.db.slots[dev/sober/gui/ConfigPanel.selected];
        if (i17 == null) goto L507;
        goto L508;
          L507:
          L508:
        i18 = 0;
        if (dev/sober/gui/ConfigPanel.db.active != dev/sober/gui/ConfigPanel.selected) goto L526;
        goto L527;
          L526:
          L527:
        i19 = 0;
        dev/sober/gui/MonoKit.rect(class_332, i11, i15, i12, 5 * i13 - i9, 9, 940578082);
        dev/sober/gui/Smooth.outline(class_332, i11, i15, i12, 5 * i13 - i9, 9, 1124073471);
        i11 += 6;
        i12 += 244;
        o20 = 5 * i13 - i9 - 8 / 6;
        i21 = i15 + 5;
        i22 = o20 - 3;
        i23 = 0;
          L609:
        if (i23 >= 2) goto L813;
        i24 = i21 + i23 * o20;
        i25 = i12 / 5;
        if (i23 != 0) goto L643;
        goto L646;
          L643:
          L646:
        dev/sober/gui/ConfigPanel.label('Name', 'Prefix', i11 + 2, i24 + i22 / 2, i25 - 4, java/lang/Math.min(11.0, (float) i22 * 0.6000000238418579), -822083585);
        if (dev/sober/gui/ConfigPanel.editing == 0) goto L706;
        if (i23 != 1) goto L698;
        goto L699;
          L698:
          L699:
        if (1 != 0) goto L706;
        goto L707;
          L706:
          L707:
        i26 = 0;
        if (i26 == 0) goto L725;
        goto L767;
          L725:
        if (i23 != 0) goto L749;
        if (i18 == 0) goto L743;
        goto L767;
          L743:
        goto L767;
          L749:
        if (dev/sober/gui/ConfigPanel.alias().isEmpty() == 0) goto L764;
        goto L767;
          L764:
          L767:
        o27 = dev/sober/gui/ConfigPanel.alias();
        if (i23 != 0) goto L779;
        goto L781;
          L779:
          L781:
        dev/sober/gui/ConfigPanel.button(5, 10, o27, i11 + i25, i24, i12 - i25, i22, int5, int6, i26, 1);
        i23 += 1;
        goto L609;
          L813:
        i23 = i12 - i9 / 2;
        new prim array[0] = 6;
        new prim array[1] = 7;
        new prim array[2] = 11;
        new prim array[3] = 9;
        new prim array[4] = 8;
        new prim array[5] = 12;
        i24 = new prim array;
        /* new java/lang/String[] */
        if (dev/sober/gui/ConfigPanel.editing == 0) goto L877;
        goto L891;
          L877:
        if (i18 == 0) goto L888;
        goto L891;
          L888:
          L891:
        'Done'['Save changes'] = 'Save current';
        if (i19 == 0) goto L905;
        goto L908;
          L905:
          L908:
        1['Turn off'] = 'Turn on';
        0[2] = 'Copy short';
        0[3] = 'Paste code';
        0[4] = 'Copy full';
        0[5] = 'Clear prefix';
        i25 = 0;
        i26 = 0;
          L938:
        if (i26 >= 6) goto L1144;
        o27 = i24[i26];
        switch (o27) {
          // (switch bodies unparsed)
        }
          L992:
        goto L1033;
          L997:
        if (i19 != 0) goto L1006;
        goto L1033;
          L1006:
        goto L1033;
          L1010:
        goto L1033;
          L1015:
        if (dev/sober/gui/ConfigPanel.alias().isEmpty() != 0) goto L1028;
        goto L1033;
          L1028:
        goto L1033;
          L1032:
          L1033:
        i28 = 1;
        if (dev/sober/gui/ConfigPanel.confirm != o27) goto L1075;
        // lcmp java/lang/System.nanoTime() <=> dev/sober/gui/ConfigPanel.until
        if (cmp >= 0) goto L1075;
        if (o27 != 11) goto L1069;
        goto L1080;
          L1069:
        goto L1080;
          L1075:
          L1080:
        if (i18 == 0) goto L1124;
        goto L1125;
          L1124:
          L1125:
        if (1 != 0) goto L1132;
        goto L1133;
          L1132:
          L1133:
        dev/sober/gui/ConfigPanel.button(i25[i26], i11 + i26 % 2 * i23 + i9, i21 + 2 + i26 / 2 * o20, i23, i22, int5, int6, i26, 1, 0, i28);
        i26 += 1;
        goto L938;
          L1144:
        if (dev/sober/gui/ConfigPanel.editing == 0) goto L1168;
        if (dev/sober/gui/ConfigPanel.codeField == 0) goto L1162;
        goto L1205;
          L1162:
        goto L1205;
          L1168:
        if (i18 == 0) goto L1202;
        if (i19 == 0) goto L1184;
        goto L1189;
          L1184:
          L1189:
        goto L1205;
          L1202:
          L1205:
        i26 = 'Save a setup or import a code';
        if (dev/sober/gui/ConfigPanel.msg.isEmpty() == 0) goto L1222;
        goto L1225;
          L1222:
          L1225:
        dev/sober/gui/ConfigPanel.label(i26, dev/sober/gui/ConfigPanel.msg, i11 + 3, i21 + 5 * o20 + i22 / 2, i12 - 6, java/lang/Math.min(11.0, (float) i22 * 0.6000000238418579), -1118465);
        return;
    }
    
    static String alias() {
            // stack=2 locals=0 len=5
        return dev/sober/gui/ConfigPanel.db.labels[dev/sober/gui/ConfigPanel.selected];
    }
    
    static List catalog() {
            // stack=2 locals=3 len=27
        new java/util/TreeSet();
        o0 = new java/util/TreeSet();
        o1 = dev/sober/SoberClient.MODULES.all().iterator();
          L20:
        if (o1.hasNext() == 0) goto L58;
        o2 = ((dev/sober/module/Module) o1.next());
        if (dev/sober/gui/ConfigPanel.include(o2) == 0) goto L55;
        o0.add(o2.name);
          L55:
        goto L20;
          L58:
        return java/util/List.copyOf(o0);
    }
    
    static void storeImport(String s, String s2) {
            // stack=5 locals=5 len=45
        if (s.startsWith('~') == 0) goto L41;
        if (s2.isEmpty() == 0) goto L27;
        goto L28;
          L27:
          L28:
        'Imported' = new dev/sober/gui/Profiles$Slot(s2, dev/sober/gui/PublicCodes.decode(dev/sober/gui/ConfigPanel.catalog(), s));
        goto L45;
          L41:
          L45:
        o2 = dev/sober/gui/Profiles.parse(s);
        o3 = dev/sober/gui/ConfigPanel.alias();
        dev/sober/gui/ConfigPanel.db.labels[dev/sober/gui/ConfigPanel.selected] = s2;
        dev/sober/gui/ConfigPanel.db.store(dev/sober/gui/ConfigPanel.selected, o2);
        goto L90;
        o4 = new dev/sober/gui/Profiles$Slot{};
        dev/sober/gui/ConfigPanel.db.labels[dev/sober/gui/ConfigPanel.selected] = o3;
        throw o4;
          L90:
        dev/sober/gui/ConfigPanel.confirm = 1;
        dev/sober/gui/ConfigPanel.msg = 'Imported. Turn on to apply.';
        return;
    }
    
    static boolean replace(int int) {
            // stack=4 locals=1 len=19
        if (dev/sober/gui/ConfigPanel.confirm != int) goto L19;
        // lcmp java/lang/System.nanoTime() <=> dev/sober/gui/ConfigPanel.until
        if (cmp >= 0) goto L19;
        return 1;
          L19:
        dev/sober/gui/ConfigPanel.confirm = int;
        dev/sober/gui/ConfigPanel.until = java/lang/System.nanoTime() + 3500000000;
        dev/sober/gui/ConfigPanel.msg = 'Click again to replace this slot.';
        return 0;
    }
    
    static void commit() {
            // stack=6 locals=2 len=72
        if (dev/sober/gui/ConfigPanel.codeField == 0) goto L85;
        o0 = dev/sober/gui/ConfigPanel.alias();
        if (dev/sober/gui/ConfigPanel.buffer.isBlank() == 0) goto L33;
        goto L39;
          L33:
          L39:
        dev/sober/gui/ConfigPanel.selected[''] = dev/sober/gui/PublicCodes.clean(dev/sober/gui/ConfigPanel.buffer);
        goto L51;
        o1 = dev/sober/gui/ConfigPanel.db.labels;
        dev/sober/gui/ConfigPanel.msg = 'Use 3-26 letters, digits, - or _';
        return;
          L51:
        dev/sober/gui/ConfigPanel.db.write();
        goto L74;
        o1 = <stack-empty>;
        dev/sober/gui/ConfigPanel.db.labels[dev/sober/gui/ConfigPanel.selected] = o0;
        throw o1;
          L74:
        dev/sober/gui/ConfigPanel.editing = 0;
        dev/sober/gui/ConfigPanel.msg = 'Code saved locally.';
        return;
          L85:
        o0 = dev/sober/gui/ConfigPanel.buffer.strip();
        if (dev/sober/gui/Profiles.valid(o0) != 0) goto L106;
        dev/sober/gui/ConfigPanel.msg = 'Enter a name first.';
        return;
          L106:
        o1 = dev/sober/gui/ConfigPanel.db.slots[dev/sober/gui/ConfigPanel.selected];
        if (o1 != null) goto L138;
        goto L142;
          L138:
          L142:
        o0 = new dev/sober/gui/Profiles$Slot(dev/sober/gui/ConfigPanel.snapshot(), o1.on());
        dev/sober/gui/ConfigPanel.selected.store(new dev/sober/gui/Profiles$Slot{}, new dev/sober/gui/Profiles$Slot{});
        dev/sober/gui/ConfigPanel.editing = 0;
        if (o1 != null) goto L162;
        goto L165;
          L162:
          L165:
        dev/sober/gui/ConfigPanel.msg = 'Name updated.';
        return;
    }
    
    static boolean click(double double, double double2, int int, boolean boolean) {
            // stack=6 locals=13 len=246
        if (int != 0) goto L11;
        if (dev/sober/gui/ConfigPanel.db != null) goto L13;
          L11:
        return 0;
          L13:
        o6 = dev/sober/gui/ConfigPanel.buttons.iterator();
          L23:
        if (o6.hasNext() == 0) goto L668;
        o7 = ((dev/sober/gui/ConfigPanel$Button) o6.next());
        if (o7.over(double, double2) == 0) goto L665;
        i8 = o7.id;
        dev/sober/gui/ConfigPanel.msg = '';
        if (dev/sober/gui/ConfigPanel.editing == 0) goto L110;
        if (dev/sober/gui/ConfigPanel.codeField == 0) goto L86;
        goto L87;
          L86:
          L87:
        if (10 != 5) goto L92;
        return 1;
          L92:
        dev/sober/gui/ConfigPanel.commit();
        if (dev/sober/gui/ConfigPanel.editing != 0) goto L108;
        if (i8 != 6) goto L110;
          L108:
        return 1;
          L110:
        if (i8 == dev/sober/gui/ConfigPanel.confirm) goto L122;
        dev/sober/gui/ConfigPanel.confirm = 1;
          L122:
        if (i8 >= 5) goto L135;
        dev/sober/gui/ConfigPanel.selected = i8;
        return 1;
          L135:
        o9 = dev/sober/gui/ConfigPanel.db.slots[dev/sober/gui/ConfigPanel.selected];
        switch (i8) {
          // (switch bodies unparsed)
        }
          L196:
        dev/sober/gui/ConfigPanel.codeField = 1;
        dev/sober/gui/ConfigPanel.buffer = dev/sober/gui/ConfigPanel.alias();
        dev/sober/gui/ConfigPanel.editing = 1;
        dev/sober/gui/ConfigPanel.replaceName = 1;
        goto L641;
          L217:
        dev/sober/gui/ConfigPanel.codeField = 0;
        dev/sober/gui/ConfigPanel.buffer = dev/sober/gui/ConfigPanel.title(dev/sober/gui/ConfigPanel.selected);
        dev/sober/gui/ConfigPanel.editing = 1;
        dev/sober/gui/ConfigPanel.replaceName = 1;
        goto L641;
          L241:
        if (o9 != null) goto L272;
        dev/sober/gui/ConfigPanel.codeField = 0;
        dev/sober/gui/ConfigPanel.buffer = '';
        dev/sober/gui/ConfigPanel.editing = 1;
        dev/sober/gui/ConfigPanel.replaceName = 0;
        dev/sober/gui/ConfigPanel.msg = 'Type a name and press Enter.';
        goto L641;
          L272:
        if (dev/sober/gui/ConfigPanel.selected == dev/sober/gui/ConfigPanel.db.active) goto L292;
        if (dev/sober/gui/ConfigPanel.replace(i8) == 0) goto L641;
          L292:
        new dev/sober/gui/Profiles$Slot(o9.name(), dev/sober/gui/ConfigPanel.snapshot());
        dev/sober/gui/ConfigPanel.db.store(dev/sober/gui/ConfigPanel.selected, new dev/sober/gui/Profiles$Slot(o9.name(), dev/sober/gui/ConfigPanel.snapshot()));
        dev/sober/gui/ConfigPanel.msg = 'Current modules saved.';
        dev/sober/gui/ConfigPanel.confirm = 1;
        goto L641;
          L329:
        if (o9 == null) goto L641;
        dev/sober/gui/ConfigPanel.msg = dev/sober/gui/ConfigPanel.apply(dev/sober/gui/ConfigPanel.db.toggle(dev/sober/gui/ConfigPanel.selected, dev/sober/gui/ConfigPanel.snapshot()));
        goto L641;
          L355:
        if (o9 == null) goto L641;
        if (dev/sober/gui/ConfigPanel.db.active != dev/sober/gui/ConfigPanel.selected) goto L400;
        new dev/sober/gui/Profiles$Slot(o9.name(), dev/sober/gui/ConfigPanel.snapshot());
        o9 = new dev/sober/gui/Profiles$Slot(o9.name(), dev/sober/gui/ConfigPanel.snapshot());
        dev/sober/gui/ConfigPanel.db.store(dev/sober/gui/ConfigPanel.selected, o9);
          L400:
        if (dev/sober/gui/ConfigPanel.alias().isEmpty() == 0) goto L423;
        goto L431;
          L423:
          L431:
        o9.code().method_1455(dev/sober/gui/PublicCodes.envelope(dev/sober/gui/ConfigPanel.alias(), o9));
        dev/sober/gui/ConfigPanel.msg = 'Code copied to clipboard.';
        goto L641;
          L443:
        if (dev/sober/gui/ConfigPanel.selected != dev/sober/gui/ConfigPanel.db.active) goto L458;
        goto L641;
          L458:
        o10 = net/minecraft/class_310.method_1551().field_1774.method_1460().strip();
        i11 = o10.indexOf(58);
        if (i11 >= 0) goto L491;
        goto L502;
          L491:
          L502:
        o12 = dev/sober/gui/PublicCodes.clean(o10.substring(0, i11));
        if (o9 == null) goto L517;
        if (dev/sober/gui/ConfigPanel.replace(i8) == 0) goto L531;
          L517:
        dev/sober/gui/ConfigPanel.storeImport(o10.substring(i11 + 1), o12);
          L531:
        goto L641;
          L534:
        if (o9 == null) goto L641;
        if (dev/sober/gui/ConfigPanel.selected != dev/sober/gui/ConfigPanel.db.active) goto L560;
        goto L565;
          L560:
          L565:
        o10 = dev/sober/gui/PublicCodes.compact(dev/sober/gui/ConfigPanel.snapshot(), o9.on());
        if (dev/sober/gui/ConfigPanel.alias().isEmpty() == 0) goto L584;
        goto L594;
          L584:
          L594:
        i11 = [lambda: makeConcatWithConstants(dev/sober/gui/ConfigPanel.alias(), o10)];
        net/minecraft/class_310.method_1551().field_1774.method_1455(i11);
        dev/sober/gui/ConfigPanel.msg = [lambda: makeConcatWithConstants(i11.length())];
        goto L641;
          L623:
        dev/sober/gui/ConfigPanel.buffer = '';
        dev/sober/gui/ConfigPanel.codeField = 1;
        dev/sober/gui/ConfigPanel.commit();
        dev/sober/gui/ConfigPanel.msg = 'Prefix cleared.';
          L641:
        goto L663;
        o9 = o10;
        dev/sober/gui/ConfigPanel.msg = 'Invalid code or different build.';
        goto L663;
        o9 = dev/sober/gui/ConfigPanel.catalog();
        dev/sober/gui/ConfigPanel.msg = 'Could not complete action.';
          L663:
        return 1;
          L665:
        goto L23;
          L668:
        return 0;
    }
    
    static boolean key(class_11908 class_11908) {
            // stack=4 locals=2 len=39
        if (dev/sober/gui/ConfigPanel.editing != 0) goto L8;
        return 0;
          L8:
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        dev/sober/gui/ConfigPanel.editing = 0;
        goto L135;
        dev/sober/gui/ConfigPanel.replaceName = 0;
        if (dev/sober/gui/ConfigPanel.buffer.isEmpty() != 0) goto L135;
        dev/sober/gui/ConfigPanel.buffer = dev/sober/gui/ConfigPanel.buffer.substring(0, dev/sober/gui/ConfigPanel.buffer.length() - 1);
        goto L135;
        dev/sober/gui/ConfigPanel.commit();
        goto L135;
        o1 = class_11908.comp_4795();
        dev/sober/gui/ConfigPanel.msg = 'Could not save.';
        goto L135;
        if (class_11908.comp_4797() & 2 == 0) goto L135;
        dev/sober/gui/ConfigPanel.buffer = '';
          L135:
        return 1;
    }
    
    static boolean typed(class_11905 class_11905) {
            // stack=2 locals=2 len=27
        if (dev/sober/gui/ConfigPanel.editing != 0) goto L8;
        return 0;
          L8:
        o1 = class_11905.method_74226();
        if (o1.matches('[a-zA-Z0-9 _.-]') == 0) goto L61;
        if (dev/sober/gui/ConfigPanel.replaceName == 0) goto L34;
        dev/sober/gui/ConfigPanel.buffer = '';
          L34:
        dev/sober/gui/ConfigPanel.replaceName = 0;
        if (dev/sober/gui/ConfigPanel.buffer.length() >= 26) goto L61;
        dev/sober/gui/ConfigPanel.buffer = [lambda: makeConcatWithConstants(dev/sober/gui/ConfigPanel.buffer, o1)];
          L61:
        return 1;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=15
        new dev/sober/gui/ConfigPanel();
        dev/sober/gui/ConfigPanel.INSTANCE = new dev/sober/gui/ConfigPanel();
        dev/sober/gui/ConfigPanel.buffer = '';
        dev/sober/gui/ConfigPanel.msg = '';
        dev/sober/gui/ConfigPanel.confirm = 1;
        new java/util/ArrayList();
        dev/sober/gui/ConfigPanel.buttons = new java/util/ArrayList();
        return;
    }
}
