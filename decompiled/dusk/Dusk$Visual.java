// === dusk/Dusk$Visual   (dusk/Dusk$Visual.class)
final class Dusk$Visual extends dev/sober/module/Module implements dev/sober/module/Presets {
    final Enum[] variants;
    final EnumSetting style;
     EnumSetting effect;
    final int index;
    
     int baseCount() {
            // stack=2 locals=1 len=13
        if (this.index != 0) goto L14;
        goto L19;
          L14:
          L19:
        return dusk/Username.count(this.variants.length, this.index);
    }
    
     String basepresetName(int int) {
            // stack=3 locals=2 len=24
        if (this.index != 0) goto L39;
        goto L49;
          L39:
          L49:
        return dusk/Dusk.choices[this.index][int];
    }
    
     int presetColor(int int) {
            // stack=1 locals=2 len=2
        return -15362049;
    }
    
     boolean basepresetActive(int int) {
            // stack=2 locals=2 len=24
        if (this.index != 0) goto L25;
        if (dusk/Dusk.finish.ordinal() != int) goto L21;
        goto L42;
          L21:
        goto L42;
          L25:
        if (dusk/Dusk.modes[this.index] != int) goto L41;
        goto L42;
          L41:
          L42:
        return dusk/Username.active(0, this.index);
    }
    
     void baseselectPreset(int int) {
            // stack=3 locals=2 len=41
        dusk/Username.preset(this.index);
        if (int < 0) goto L19;
        if (int < this.presetCount()) goto L20;
          L19:
        return;
          L20:
        if (this.index != 0) goto L71;
        this.effect.set(dusk/Dusk$Finish.values()[int]);
        if (dusk/Dusk.modes[0] != 2) goto L84;
        ((dev/sober/setting/BoolSetting) this.getSettings().get(5)).set(java/lang/Boolean.valueOf(0));
        goto L84;
          L71:
        this.style.set(this.variants[int]);
          L84:
        return;
    }
    
     String presetDescription() {
            // stack=2 locals=1 len=5
        return dusk/Dusk.info[this.index];
    }
    
     void <init>(int int, Enum[] enumArr) {
            // stack=7 locals=7 len=210
        super(dusk/Dusk.titles[int], dusk/Dusk.info[int], dev/sober/module/Category.VISUALS);
        this.index = int;
        this.variants = enumArr;
        if (int != 0) goto L41;
        goto L43;
          L41:
          L43:
        'Apply to' = new dev/sober/setting/EnumSetting('Style', dusk/Dusk.info[int], enumArr[0]);
        new dev/sober/setting/EnumSetting{}.style = new dev/sober/setting/EnumSetting{};
        this.style.set(enumArr[dusk/Dusk.modes[int]]);
        this.style.onChanged([lambda: accept(int)]);
        this.style.visible([lambda: getAsBoolean()]);
        this.add(this.style);
        if (int != 1) goto L152;
        this.add(dusk/SkyMotion.animations());
        this.add(dusk/SkyMotion.rate());
        this.add(dusk/SkyMotion.stars());
        this.add(dusk/SkyMotion.cloudOption());
        this.add(dusk/SkyMotion.brightnessOption());
          L152:
        if (int != 0) goto L418;
        new dev/sober/setting/EnumSetting('Glint', 'Choose the shimmer texture.', dusk/Dusk$Finish.Galaxy);
        this.effect = new dev/sober/setting/EnumSetting('Glint', 'Choose the shimmer texture.', dusk/Dusk$Finish.Galaxy);
        this.effect.set(dusk/Dusk.finish);
        this.effect.onChanged([lambda: accept()]);
        this.effect.visible([lambda: getAsBoolean()]);
        this.add(this.effect);
        this.group('Glint');
        new dev/sober/setting/IntSetting('Glint Speed', 'Animation speed, from still to double speed.', dusk/Dusk.speed, 0, 200);
        o3 = new dev/sober/setting/IntSetting('Glint Speed', 'Animation speed, from still to double speed.', dusk/Dusk.speed, 0, 200);
        o3.onChanged([lambda: accept()]);
        this.add(o3);
        new dev/sober/setting/IntSetting('Glint Strength', 'Intensity of the enchantment shimmer.', dusk/Dusk.strength, 0, 100);
        o4 = new dev/sober/setting/IntSetting('Glint Strength', 'Intensity of the enchantment shimmer.', dusk/Dusk.strength, 0, 100);
        o4.onChanged([lambda: accept()]);
        this.add(o4);
        if (dusk/Dusk.modes[0] != 1) goto L322;
        goto L323;
          L322:
          L323:
        'Swords Only' = new dev/sober/setting/BoolSetting('Restrict the shimmer to swords.', 1, 0);
        o5 = new dev/sober/setting/BoolSetting{};
        o5.onChanged([lambda: accept(this)]);
        this.add(o5);
        if (dusk/Dusk.modes[0] != 2) goto L370;
        goto L371;
          L370:
          L371:
        'Hide Glint' = new dev/sober/setting/BoolSetting('Hide the shimmer while this module is enabled.', 1, 0);
        o6 = new dev/sober/setting/BoolSetting{};
        o6.onChanged([lambda: accept(this, o5)]);
        this.add(o6);
        this.add(dusk/GlintFilter.option());
        o5.visible([lambda: getAsBoolean(o6)]);
          L418:
        this.setEnabledSilently(dusk/Dusk.enabled[int]);
        this.addLanding();
        this.addSearch();
        return;
    }
    
     void onEnable() {
            // stack=3 locals=1 len=7
        dusk/Dusk.enabled[this.index] = 1;
        dusk/Dusk.save();
        return;
    }
    
     void onDisable() {
            // stack=3 locals=1 len=10
        dusk/gifts/PackLoot.disabled(this.index);
        dusk/Dusk.enabled[this.index] = 0;
        dusk/Dusk.save();
        return;
    }
    
     boolean bindable() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
    private static /*syn*/ boolean lambda$new$8(BoolSetting boolSetting) {
            // stack=1 locals=1 len=9
        if (((java/lang/Boolean) boolSetting.get()).booleanValue() != 0) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private /*syn*/ void lambda$new$7(BoolSetting boolSetting, Boolean boolean) {
            // stack=3 locals=3 len=20
        if (boolean.booleanValue() == 0) goto L19;
        goto L37;
          L19:
        if (((java/lang/Boolean) boolSetting.get()).booleanValue() == 0) goto L36;
        goto L37;
          L36:
          L37:
        2.set(1[0]);
        return;
    }
    
    private /*syn*/ void lambda$new$6(Boolean boolean) {
            // stack=3 locals=2 len=13
        if (boolean.booleanValue() == 0) goto L19;
        goto L20;
          L19:
          L20:
        this.variants.set(1[0]);
        return;
    }
    
    private static /*syn*/ void lambda$new$5(Integer integer) {
            // stack=1 locals=1 len=5
        dusk/Dusk.strength = integer.intValue();
        dusk/Dusk.save();
        return;
    }
    
    private static /*syn*/ void lambda$new$4(Integer integer) {
            // stack=1 locals=1 len=5
        dusk/Dusk.speed = integer.intValue();
        dusk/Dusk.save();
        return;
    }
    
    private static /*syn*/ boolean lambda$new$3() {
            // stack=1 locals=0 len=2
        return 0;
    }
    
    private static /*syn*/ void lambda$new$2(Dusk$Finish duskFinish) {
            // stack=1 locals=1 len=4
        dusk/Dusk.finish = duskFinish;
        dusk/Dusk.save();
        return;
    }
    
    private static /*syn*/ boolean lambda$new$1() {
            // stack=1 locals=0 len=2
        return 0;
    }
    
    private static /*syn*/ void lambda$new$0(int int, Enum enum) {
            // stack=3 locals=2 len=7
        dusk/Dusk.modes[int] = enum.ordinal();
        dusk/Dusk.save();
        return;
    }
    
    private void addLanding() {
            // stack=2 locals=1 len=16
        if (this.index != 3) goto L31;
        this.group('Landing');
        this.add(dusk/Landing.burst);
        this.add(dusk/Landing.sound);
          L31:
        return;
    }
    
    private void addSearch() {
            // stack=2 locals=1 len=14
        if (this.index != 5) goto L27;
        dusk/Username.owner = this;
        this.group('Press Enter to equip');
        this.add(dusk/Username.field);
          L27:
        return;
    }
    
     int presetCount() {
            // stack=2 locals=1 len=6
        return dusk/gifts/PackLoot.count(this.baseCount(), this.index);
    }
    
     String presetName(int int) {
            // stack=3 locals=3 len=16
        i2 = dusk/gifts/PackLoot.entry(this.index, this.baseCount(), int);
        if (i2 < 0) goto L22;
        return dusk/gifts/PackLoot.label(i2);
          L22:
        return this.basepresetName(int);
    }
    
     boolean presetActive(int int) {
            // stack=4 locals=2 len=13
        return dusk/gifts/PackLoot.active(this.index, dusk/gifts/PackLoot.entry(this.index, this.baseCount(), int), this.basepresetActive(int));
    }
    
     void selectPreset(int int) {
            // stack=4 locals=2 len=15
        if (dusk/gifts/PackLoot.select(this.index, dusk/gifts/PackLoot.entry(this.index, this.baseCount(), int)) == 0) goto L23;
        return;
          L23:
        this.baseselectPreset(int);
        return;
    }
}
