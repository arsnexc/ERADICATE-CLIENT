// === dusk/cord/ClearView   (dusk/cord/ClearView.class)
final class ClearView extends dev/sober/module/Module implements net/fabricmc/api/ClientModInitializer {
    static ClearView instance;
     Path file;
     boolean ready;
    final BoolSetting rain;
    final BoolSetting water;
    final BoolSetting lava;
    final BoolSetting flames;
    
    private BoolSetting choice(String s, String s2, boolean boolean) {
            // stack=5 locals=5 len=18
        new dev/sober/setting/BoolSetting(s, s2, boolean);
        o4 = new dev/sober/setting/BoolSetting(s, s2, boolean);
        this.add(o4);
        o4.onChanged([lambda: accept(this)]);
        return o4;
    }
    
     void <init>() {
            // stack=5 locals=1 len=34
        super('Clear View', 'Choose which weather and fluid effects to clear.', dev/sober/module/Category.VISUALS);
        this.rain = this.choice('Rain', 'Hide rain and rain splashes, including Atmosphere rain.', 1);
        this.water = this.choice('Water', 'Remove underwater haze, tint and screen overlay.', 1);
        this.lava = this.choice('Lava', 'Clear the view while submerged in lava.', 1);
        this.flames = this.choice('Fire overlay', 'Hide first-person flames while burning outside lava.', 1);
        return;
    }
    
     void onInitializeClient() {
            // stack=4 locals=8 len=127
        dusk/cord/ClearView.instance = this;
        dev/sober/SoberClient.MODULES.add(this);
        o1 = net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir();
        o2 = o1.resolve('sober-clear-view.txt');
        this.file = o1.resolve('sober-clear-view.properties');
        new java/util/Properties();
        o3 = new java/util/Properties();
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.exists(0, new array) == 0) goto L125;
        /* new java/nio/file/OpenOption[] */
        o4 = java/nio/file/Files.newInputStream(0, new array);
        o3.load(o4);
        if (o4 == null) goto L122;
        o4.close();
        goto L122;
        o5 = this.file;
        if (o4 == null) goto L119;
        o4.close();
        goto L119;
        o6 = this.file;
        o5.addSuppressed(o6);
          L119:
        throw o5;
          L122:
        goto L150;
          L125:
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.isRegularFile(0, new array) == 0) goto L150;
        o3.setProperty('enabled', java/nio/file/Files.readString(o2).strip());
          L150:
        /* new dev/sober/setting/BoolSetting[] */
        new array[0] = this.rain;
        new array[1] = this.water;
        new array[2] = this.lava;
        new array[3] = this.flames;
        o4 = new array;
        o5 = o4.length;
        o6 = 0;
          L192:
        if (o6 >= o5) goto L234;
        o7 = o4[o6];
        o7.set(java/lang/Boolean.valueOf(java/lang/Boolean.parseBoolean(o3.getProperty(o7.name, 'true'))));
        o6 += 1;
        goto L192;
          L234:
        this.setEnabledSilently(java/lang/Boolean.parseBoolean(o3.getProperty('enabled')));
        goto L260;
        o4 = 4;
        java/lang/System.err.println(o4);
          L260:
        this.ready = 1;
        return;
    }
    
    static boolean on() {
            // stack=1 locals=0 len=15
        if (dusk/cord/ClearView.instance == null) goto L37;
        if (dusk/cord/ClearView.instance.isActive() == 0) goto L37;
        if (((java/lang/Boolean) dusk/cord/ClearView.instance.water.get()).booleanValue() == 0) goto L37;
        goto L38;
          L37:
          L38:
        return 0;
    }
    
    static boolean rain() {
            // stack=1 locals=0 len=15
        if (dusk/cord/ClearView.instance == null) goto L37;
        if (dusk/cord/ClearView.instance.isActive() == 0) goto L37;
        if (((java/lang/Boolean) dusk/cord/ClearView.instance.rain.get()).booleanValue() == 0) goto L37;
        goto L38;
          L37:
          L38:
        return 0;
    }
    
    static boolean lava() {
            // stack=1 locals=0 len=15
        if (dusk/cord/ClearView.instance == null) goto L37;
        if (dusk/cord/ClearView.instance.isActive() == 0) goto L37;
        if (((java/lang/Boolean) dusk/cord/ClearView.instance.lava.get()).booleanValue() == 0) goto L37;
        goto L38;
          L37:
          L38:
        return 0;
    }
    
    static boolean flames() {
            // stack=1 locals=0 len=15
        if (dusk/cord/ClearView.instance == null) goto L37;
        if (dusk/cord/ClearView.instance.isActive() == 0) goto L37;
        if (((java/lang/Boolean) dusk/cord/ClearView.instance.flames.get()).booleanValue() == 0) goto L37;
        goto L38;
          L37:
          L38:
        return 0;
    }
    
    static boolean weather(boolean boolean, Object object) {
            // stack=2 locals=2 len=13
        if (boolean == 0) goto L26;
        if (dusk/cord/ClearView.rain() == 0) goto L22;
        if ('Rain'.equals(java/lang/String.valueOf(object)) != 0) goto L26;
          L22:
        goto L27;
          L26:
          L27:
        return 0;
    }
    
     void save() {
            // stack=4 locals=6 len=94
        if (this.ready != 0) goto L8;
        return;
          L8:
        new java/util/Properties();
        o1 = new java/util/Properties();
        o1.setProperty('enabled', java/lang/String.valueOf(this.isActive()));
        /* new dev/sober/setting/BoolSetting[] */
        new array[0] = this.rain;
        new array[1] = this.water;
        new array[2] = this.lava;
        new array[3] = this.flames;
        o2 = new array;
        i3 = o2.length;
        i4 = 0;
          L69:
        if (i4 >= i3) goto L110;
        o5 = o2[i4];
        o1.setProperty(o5.name, [lambda: makeConcatWithConstants(java/lang/String.valueOf(o5.get()))]);
        i4 += 1;
        goto L69;
          L110:
        /* new java/nio/file/OpenOption[] */
        o2 = java/nio/file/Files.newOutputStream(0, new array);
        o1.store(o2, 'Clear View');
        if (o2 == null) goto L162;
        o2.close();
        goto L162;
        i3 = this.file;
        if (o2 == null) goto L160;
        o2.close();
        goto L160;
        i4 = 4;
        i3.addSuppressed(i4);
          L160:
        throw i3;
          L162:
        goto L173;
        o2 = <stack-empty>;
        java/lang/System.err.println(o2);
          L173:
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=3
        this.save();
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=3
        this.save();
        return;
    }
    
    private /*syn*/ void lambda$choice$0(Boolean boolean) {
            // stack=1 locals=2 len=3
        this.save();
        return;
    }
}
