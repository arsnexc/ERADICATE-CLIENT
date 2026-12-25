// === dusk/cord/ClientWidgets$Hud   (dusk/cord/ClientWidgets$Hud.class)
final class ClientWidgets$Hud extends dusk/cord/ClientWidgets$Widget {
    final Setting style;
    final Setting refract;
    final Setting glass;
    final List rows;
     int widest;
    final Map tiles;
    final Map flags;
     boolean changing;
     Setting range;
     Setting linger;
     Setting staffLimit;
     Setting duration;
     Setting level;
     Setting names;
     Setting preset;
     Setting tone;
    final /*syn*/ ClientWidgets this$0;
    
     boolean contains(int int, int int2) {
            // stack=3 locals=6 len=61
        if (this.contains(int, int2) != 0) goto L11;
        return 0;
          L11:
        i3 = 0;
        o4 = this.rows.iterator();
          L24:
        if (o4.hasNext() == 0) goto L116;
        o5 = ((dusk/cord/ClientWidgets$Row) o4.next());
        if (int2 - this.y >= java/lang/Math.round((float) i3 + o5.height * this.scale)) goto L105;
        if (int - this.x < java/lang/Math.round((float) this.widest - o5.width * this.scale)) goto L103;
        goto L104;
          L103:
          L104:
        return 0;
          L105:
        i3 = i3 + o5.height;
        goto L24;
          L116:
        return 0;
    }
    
     Setting opt(Setting setting) {
            // stack=2 locals=2 len=11
        this.add(setting);
        setting.onChanged([lambda: accept(this)]);
        return setting;
    }
    
     Setting flag(String s, boolean boolean) {
            // stack=6 locals=4 len=18
        new dev/sober/setting/BoolSetting(s, [lambda: makeConcatWithConstants(s)], boolean);
        o3 = this.opt(new dev/sober/setting/BoolSetting(s, [lambda: makeConcatWithConstants(s)], boolean));
        this.flags.put(s, o3);
        return o3;
    }
    
     boolean yes(String s) {
            // stack=2 locals=2 len=9
        return ((java/lang/Boolean) ((dev/sober/setting/Setting) this.flags.get(s)).get()).booleanValue();
    }
    
     void tile(String s) {
            // stack=8 locals=3 len=18
        o2 = this.flag(s, 0);
        new dusk/cord/ClientWidgets$Hud$1(this, s, s, o2);
        this.tiles.put(s, new dusk/cord/ClientWidgets$Hud$1(this, s, s, o2));
        return;
    }
    
     void setup() {
            // stack=9 locals=1 len=247
        this.group('Quick setup');
        new dev/sober/setting/EnumSetting('Layout', 'Choose a starting layout. Open chat to drag and scroll.', dusk/cord/ClientWidgets$Preset.Custom);
        this.preset = this.opt(new dev/sober/setting/EnumSetting('Layout', 'Choose a starting layout. Open chat to drag and scroll.', dusk/cord/ClientWidgets$Preset.Custom));
        this.preset.onChanged([lambda: accept(this)]);
        this.flag('Reset layout', 0).onChanged([lambda: accept(this)]);
        this.flag('Chat editing', 1);
        this.flag('Snap edges', 1);
        this.group('Overview');
        this.flag('Module list', 1);
        this.flag('Watermark', 1);
        this.tile('Info line');
        this.flag('Ping', 1);
        this.flag('Server', 0);
        this.flag('Clock', 1);
        this.tile('Speed');
        this.tile('TPS');
        this.tile('Region');
        this.tile('Hotkeys');
        this.group('Equipment');
        this.tile('Armor');
        this.tile('Inventory');
        this.flag('Empty slots', 1);
        this.tile('Target');
        this.flag('Include mobs', 1);
        new dev/sober/setting/IntSetting('Target linger', 'Seconds after looking away', 3, 0, 10);
        this.linger = this.opt(new dev/sober/setting/IntSetting('Target linger', 'Seconds after looking away', 3, 0, 10));
        this.tile('Keystrokes');
        this.flag('Key background', 1);
        this.group('Radar');
        this.tile('Radar');
        new dev/sober/setting/IntSetting('Range', 'Radius in blocks', 64, 16, 192);
        this.range = this.opt(new dev/sober/setting/IntSetting('Range', 'Radius in blocks', 64, 16, 192));
        this.flag('Rotate', 1);
        this.flag('Players', 1);
        this.flag('Mobs', 0);
        this.flag('Chunk grid', 1);
        this.flag('Radar glass', 1);
        this.group('Player list');
        this.tile('Staff list');
        new dev/sober/setting/StringSetting('Staff names', 'Comma separated names in the player list', '');
        this.names = this.opt(new dev/sober/setting/StringSetting('Staff names', 'Comma separated names in the player list', ''));
        new dev/sober/setting/IntSetting('Rows', 'Maximum names', 4, 1, 10);
        this.staffLimit = this.opt(new dev/sober/setting/IntSetting('Rows', 'Maximum names', 4, 1, 10));
        this.flag('Staff alerts', 0);
        this.tile('Staff live');
        this.group('Notifications');
        this.tile('Toggle island');
        new dev/sober/setting/IntSetting('Seconds', 'Notice duration', 3, 1, 10);
        this.duration = this.opt(new dev/sober/setting/IntSetting('Seconds', 'Notice duration', 3, 1, 10));
        this.flag('Sound', 0);
        new dev/sober/setting/EnumSetting('Chime', 'Notification sound', dusk/cord/ClientWidgets$Tone.Soft);
        this.tone = this.opt(new dev/sober/setting/EnumSetting('Chime', 'Notification sound', dusk/cord/ClientWidgets$Tone.Soft));
        new dev/sober/setting/IntSetting('Volume', 'Chime volume', 30, 0, 100);
        this.level = this.opt(new dev/sober/setting/IntSetting('Volume', 'Chime volume', 30, 0, 100));
        return;
    }
    
     void resetPositions() {
            // stack=6 locals=3 len=30
        o1 = this.this$0.all().iterator();
          L13:
        if (o1.hasNext() == 0) goto L69;
        o2 = ((dusk/cord/ClientWidgets$Widget) o1.next());
        o2.ry = -1.0;
        o2.rx = -1.0;
        if (o2 != this.this$0.keyboard) goto L61;
        goto L63;
          L61:
          L63:
        65.percent = 85;
        goto L13;
          L69:
        return;
    }
    
     void <init>(ClientWidgets clientWidgets) {
            // stack=9 locals=2 len=74
        this.this$0 = clientWidgets;
        super(clientWidgets, 'HUD', 'Choose Clean, Combat or Explore. Open chat to drag or scroll over widgets to resize.');
        new java/util/ArrayList();
        this.rows = new java/util/ArrayList();
        new java/util/LinkedHashMap();
        this.tiles = new java/util/LinkedHashMap();
        new java/util/LinkedHashMap();
        this.flags = new java/util/LinkedHashMap();
        new dev/sober/setting/BoolSetting('Liquid Glass', 'Refract the world through all widget backgrounds', 1);
        this.refract = this.add(new dev/sober/setting/BoolSetting('Liquid Glass', 'Refract the world through all widget backgrounds', 1));
        this.refract.onChanged([lambda: accept(this)]);
        new dev/sober/setting/EnumSetting('Glass', 'Style for all widgets', dusk/cord/ClientWidgets$Style.Night);
        this.style = this.add(new dev/sober/setting/EnumSetting('Glass', 'Style for all widgets', dusk/cord/ClientWidgets$Style.Night));
        new dev/sober/setting/IntSetting('All glass', 'Background opacity for all widgets', 55, 0, 100);
        this.glass = this.add(new dev/sober/setting/IntSetting('All glass', 'Background opacity for all widgets', 55, 0, 100));
        this.glass.onChanged([lambda: accept(this)]);
        this.style.onChanged([lambda: accept(this)]);
        return;
    }
    
    private /*syn*/ void lambda$new$5(ClientWidgets$Style clientWidgetsStyle) {
            // stack=1 locals=2 len=4
        this.this$0.save();
        return;
    }
    
    private /*syn*/ void lambda$new$4(Integer integer) {
            // stack=1 locals=2 len=4
        this.this$0.save();
        return;
    }
    
    private /*syn*/ void lambda$new$3(Boolean boolean) {
            // stack=1 locals=2 len=4
        this.this$0.save();
        return;
    }
    
    private /*syn*/ void lambda$setup$2(Boolean boolean) {
            // stack=2 locals=2 len=30
        if (this.this$0.ready == 0) goto L66;
        if (boolean.booleanValue() == 0) goto L66;
        if (this.changing != 0) goto L66;
        this.changing = 1;
        this.resetPositions();
        ((dev/sober/setting/Setting) this.flags.get('Reset layout')).set(java/lang/Boolean.valueOf(0));
        this.changing = 0;
        this.this$0.save();
          L66:
        return;
    }
    
    private /*syn*/ void lambda$setup$1(ClientWidgets$Preset clientWidgetsPreset) {
            // stack=6 locals=5 len=124
        if (this.this$0.ready == 0) goto L24;
        if (this.changing != 0) goto L24;
        if (clientWidgetsPreset != dusk/cord/ClientWidgets$Preset.Custom) goto L25;
          L24:
        return;
          L25:
        this.changing = 1;
        switch (clientWidgetsPreset.ordinal()) {
          // (switch bodies unparsed)
        }
          L60:
        goto L123;
          L72:
        goto L123;
          L96:
        goto L123;
          L120:
          L123:
        o2 = java/util/Set.of();
        o3 = this.tiles.keySet().iterator();
          L139:
        if (o3.hasNext() == 0) goto L190;
        o4 = ((java/lang/String) o3.next());
        ((dev/sober/setting/Setting) this.flags.get(o4)).set(java/lang/Boolean.valueOf(o2.contains(o4)));
        goto L139;
          L190:
        o3 = java/util/List.of(this.this$0.fps, this.this$0.coords, this.this$0.cps, this.this$0.keyboard).iterator();
          L227:
        if (o3.hasNext() == 0) goto L266;
        o4 = ((dusk/cord/ClientWidgets$Widget) o3.next());
        o4.setEnabledSilently(o2.contains(o4.name));
        goto L227;
          L266:
        if (clientWidgetsPreset != dusk/cord/ClientWidgets$Preset.Combat) goto L292;
        goto L293;
          L292:
          L293:
        1.set(java/lang/Boolean.valueOf(0));
        ((dev/sober/setting/Setting) this.flags.get('Watermark')).set(java/lang/Boolean.valueOf(0));
        this.resetPositions();
        this.setEnabledSilently(1);
        this.changing = 0;
        this.this$0.save();
        return;
    }
    
    private /*syn*/ void lambda$opt$0(Object object) {
            // stack=1 locals=2 len=7
        if (this.changing != 0) goto L14;
        this.this$0.save();
          L14:
        return;
    }
}
