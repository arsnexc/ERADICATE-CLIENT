// === dev/sober/combat/SoberModule   (dev/sober/combat/SoberModule.class)
abstract class SoberModule extends dev/sober/module/Module {
     StringSetting excluded;
    
     void <init>(String s, String s2) {
            // stack=4 locals=3 len=6
        super(s, s2, dev/sober/module/Category.COMBAT);
        return;
    }
    
     boolean skip(class_1657 class_1657) {
            // stack=2 locals=6 len=32
        o2 = ((java/lang/String) this.excluded.get()).split(',');
        i3 = o2.length;
        i4 = 0;
          L22:
        if (i4 >= i3) goto L62;
        o5 = o2[i4];
        if (o5.trim().equalsIgnoreCase(class_1657.method_5477().getString()) == 0) goto L56;
        return 1;
          L56:
        i4 += 1;
        goto L22;
          L62:
        return 0;
    }
    
     Setting option(Setting setting) {
            // stack=2 locals=2 len=6
        this.add(setting);
        return setting;
    }
    
     BoolSetting flag(String s, boolean boolean) {
            // stack=6 locals=3 len=13
        new dev/sober/setting/BoolSetting(s, [lambda: makeConcatWithConstants(this.description, s)], boolean);
        return ((dev/sober/setting/BoolSetting) this.option(new dev/sober/setting/BoolSetting(s, [lambda: makeConcatWithConstants(this.description, s)], boolean)));
    }
    
     KeySetting key(String s, int int) {
            // stack=6 locals=3 len=10
        new dev/sober/setting/KeySetting(s, 'Hold to activate. Default 1 means right mouse.', int);
        return ((dev/sober/setting/KeySetting) this.option(new dev/sober/setting/KeySetting(s, 'Hold to activate. Default 1 means right mouse.', int)));
    }
    
     ItemSetting item(String s, class_1792 class_1792) {
            // stack=6 locals=3 len=10
        new dev/sober/setting/ItemSetting(s, 'Choose an item', class_1792);
        return ((dev/sober/setting/ItemSetting) this.option(new dev/sober/setting/ItemSetting(s, 'Choose an item', class_1792)));
    }
    
     BlockListSetting blocks(String s) {
            // stack=6 locals=2 len=11
        /* new net/minecraft/class_2248[] */
        s = new dev/sober/setting/BlockListSetting('Allow normal mining for these blocks', 0, new array);
        return ((dev/sober/setting/BlockListSetting) dev/sober/setting/BlockListSetting.option(new dev/sober/setting/BlockListSetting{}));
    }
    
     StringSetting text(String s) {
            // stack=6 locals=2 len=16
        if (s.equals('Skip players') == 0) goto L20;
        goto L21;
          L20:
          L21:
        s = new dev/sober/setting/StringSetting('Comma-separated player names', s, '');
        return ((dev/sober/setting/StringSetting) dev/sober/setting/StringSetting.option(new dev/sober/setting/StringSetting{}));
    }
    
     EnumSetting choice(String s, Enum enum) {
            // stack=6 locals=3 len=11
        new dev/sober/setting/EnumSetting(s, this.description, enum);
        return ((dev/sober/setting/EnumSetting) this.option(new dev/sober/setting/EnumSetting(s, this.description, enum)));
    }
    
     SoberModule$NumberOption number(String s, double double, double double2, double double3, double double4) {
            // stack=13 locals=11 len=51
        i10 = (int) java/lang/Math.round(1.0 / double4);
        if (i10 != 1) goto L31;
        goto L38;
          L31:
          L38:
        if (i10 != 1) goto L53;
        goto L60;
          L53:
          L60:
        [lambda: makeConcatWithConstants('', [lambda: makeConcatWithConstants(i10)])] = new dev/sober/setting/IntSetting(s, [lambda: makeConcatWithConstants(i10)], (int) java/lang/Math.round(double3 * (double) i10), (int) java/lang/Math.round(double * (double) i10), (int) java/lang/Math.round(double2 * (double) i10));
        dev/sober/setting/IntSetting.option(s) = new dev/sober/combat/SoberModule$NumberOption(((dev/sober/setting/IntSetting) dev/sober/setting/IntSetting.option(s)), i10);
        return this;
    }
    
     SoberModule$RangeOption range(String s, double double, double double2, double double3, double double4) {
            // stack=13 locals=10 len=20
        new dev/sober/combat/SoberModule$RangeOption(this.number([lambda: makeConcatWithConstants(s)], 0.0, double, double3, double2), this.number([lambda: makeConcatWithConstants(s)], 0.0, double, double4, double2));
        return new dev/sober/combat/SoberModule$RangeOption(this.number([lambda: makeConcatWithConstants(s)], 0.0, double, double3, double2), this.number([lambda: makeConcatWithConstants(s)], 0.0, double, double4, double2));
    }
    
     void tick(Action action) {
            // stack=0 locals=2 len=1
        return;
    }
    
     void frame(Action action) {
            // stack=0 locals=2 len=1
        return;
    }
    
     void pop(Action action) {
            // stack=0 locals=2 len=1
        return;
    }
    
     void attack(Action action) {
            // stack=0 locals=2 len=1
        return;
    }
    
     void use(Action action) {
            // stack=0 locals=2 len=1
        return;
    }
    
     void mine(Action action) {
            // stack=0 locals=2 len=1
        return;
    }
    
     void margin(Action action) {
            // stack=0 locals=2 len=1
        return;
    }
    
     void packet(Action action) {
            // stack=0 locals=2 len=1
        return;
    }
}
