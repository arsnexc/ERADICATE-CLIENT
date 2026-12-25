// === dusk/Wardrobe$Keys   (dusk/Wardrobe$Keys.class)
 class Wardrobe$Keys extends dev/sober/module/Module implements dev/sober/module/Presets {
    final EnumSetting style;
    final IntSetting volume;
    final IntSetting release;
    final IntSetting pitch;
    final IntSetting variation;
    static final String[] names;
    static final String[] files;
    
     void <init>() {
            // stack=8 locals=3 len=97
        super('Creamy Keys', 'Keyboard press and release sounds.', dev/sober/module/Category.VISUALS);
        new dev/sober/setting/EnumSetting('Sound style', 'Keyboard sound.', dusk/Wardrobe$Keys$Voice.Creamy);
        this.style = new dev/sober/setting/EnumSetting('Sound style', 'Keyboard sound.', dusk/Wardrobe$Keys$Voice.Creamy);
        new dev/sober/setting/IntSetting('Keyboard volume (%)', 'Key press volume.', 70, 0, 100);
        this.volume = new dev/sober/setting/IntSetting('Keyboard volume (%)', 'Key press volume.', 70, 0, 100);
        new dev/sober/setting/IntSetting('Release volume (%)', 'Relative to the press.', 85, 0, 100);
        this.release = new dev/sober/setting/IntSetting('Release volume (%)', 'Relative to the press.', 85, 0, 100);
        new dev/sober/setting/IntSetting('Pitch (%)', 'Lower or brighten the sound.', 100, 88, 112);
        this.pitch = new dev/sober/setting/IntSetting('Pitch (%)', 'Lower or brighten the sound.', 100, 88, 112);
        new dev/sober/setting/IntSetting('Variation (%)', 'Small changes in pitch.', 2, 0, 8);
        this.variation = new dev/sober/setting/IntSetting('Variation (%)', 'Small changes in pitch.', 2, 0, 8);
        this.add(this.style.visible([lambda: getAsBoolean()]));
        this.add(this.volume);
        this.add(this.release);
        this.add(this.pitch);
        this.add(this.variation);
        o1 = this.getSettings().iterator();
          L172:
        if (o1.hasNext() == 0) goto L204;
        o2 = ((dev/sober/setting/Setting) o1.next());
        o2.onChanged([lambda: accept()]);
        goto L172;
          L204:
        return;
    }
    
     int presetCount() {
            // stack=1 locals=1 len=2
        return 4;
    }
    
     String presetName(int int) {
            // stack=2 locals=2 len=4
        return dusk/Wardrobe$Keys.names[int];
    }
    
     int presetColor(int int) {
            // stack=4 locals=2 len=21
        new prim array[0] = -5164;
        new prim array[1] = -7744769;
        new prim array[2] = -4873473;
        new prim array[3] = -16560;
        return new prim array[int];
    }
    
     boolean presetActive(int int) {
            // stack=2 locals=2 len=11
        if (((dusk/Wardrobe$Keys$Voice) this.style.get()).ordinal() != int) goto L21;
        goto L22;
          L21:
          L22:
        return 0;
    }
    
     String presetDescription() {
            // stack=1 locals=1 len=2
        return 'Select a sound to hear a sample.';
    }
    
     void selectPreset(int int) {
            // stack=3 locals=2 len=16
        if (int < 0) goto L28;
        if (int >= 4) goto L28;
        this.style.set(dusk/Wardrobe$Keys$Voice.values()[int]);
        this.play(65, 1);
          L28:
        return;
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
    
     String sound(int int, int int2, int int3) {
            // stack=4 locals=5 len=37
        if (int != 32) goto L11;
        goto L31;
          L11:
        if (int == 257) goto L25;
        if (int != 335) goto L30;
          L25:
        goto L31;
          L30:
          L31:
        i4 = int3;
        if (int2 != 1) goto L60;
        goto L62;
          L60:
          L62:
        if (i4 >= 10) goto L74;
        goto L76;
          L74:
          L76:
        return [lambda: makeConcatWithConstants('/release_', '0', '', i4)];
    }
    
     void play(int int, int int2) {
            // stack=7 locals=8 len=82
        o3 = net/minecraft/class_310.method_1551();
        if (o3 == null) goto L15;
        if (o3.method_1569() != 0) goto L16;
          L15:
        return;
          L16:
        o4 = java/util/concurrent/ThreadLocalRandom.current();
        if (int2 != 1) goto L47;
        goto L64;
          L47:
          L64:
        f5 = 1.0f * (float) ((java/lang/Integer) this.release.get()).intValue() * 0.009999999776482582;
        if (Float.compare(f5, 0.0f) > 0) goto L75;
        return;
          L75:
        f6 = (float) ((java/lang/Integer) this.pitch.get()).intValue() + o4.nextFloat() * 2.0f - 1.0f * (float) ((java/lang/Integer) this.variation.get()).intValue() * 0.009999999776482582;
        o7 = net/minecraft/class_3414.method_47908(net/minecraft/class_2960.method_60655('soberkeys', this.sound(int, int2, o4.nextInt(1, 13))));
        o3.method_1483().method_4873(net/minecraft/class_1109.method_4757(o7, f6, f5));
        return;
    }
    
    private static /*syn*/ void lambda$new$1(Object object) {
            // stack=1 locals=1 len=4
        if (dusk/Wardrobe.loading != 0) goto L9;
        dusk/Dusk.save();
          L9:
        return;
    }
    
    private static /*syn*/ boolean lambda$new$0() {
            // stack=1 locals=0 len=2
        return 0;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=39
        /* new java/lang/String[] */
        new array[0] = 'Creamy';
        new array[1] = 'Clacky';
        new array[2] = 'Thocky';
        new array[3] = 'Honey Cream';
        dusk/Wardrobe$Keys.names = new array;
        /* new java/lang/String[] */
        new array[0] = 'creamy';
        new array[1] = 'clacky';
        new array[2] = 'thocky';
        new array[3] = 'honey_creamy';
        dusk/Wardrobe$Keys.files = new array;
        return;
    }
}
