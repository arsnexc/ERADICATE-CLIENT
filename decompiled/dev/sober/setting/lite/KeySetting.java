// === dev/sober/setting/lite/KeySetting   (dev/sober/setting/lite/KeySetting.class)
final class KeySetting extends dev/sober/setting/lite/LiteSetting {
    private final int initial;
    private KeySetting setting;
    
     void <init>(String s, int int) {
            // stack=2 locals=3 len=7
        super(s);
        this.initial = int;
        return;
    }
    
    protected Setting create() {
            // stack=6 locals=1 len=23
        new dev/sober/setting/KeySetting(this.name(), '', [lambda: get()]);
        this.setting = new dev/sober/setting/KeySetting(this.name(), '', [lambda: get()]);
        this.setting.bind(this.initial);
        this.setting.onChanged([lambda: accept(this)]);
        return this.setting;
    }
    
     int value() {
            // stack=1 locals=2 len=18
        if (this.setting != null) goto L12;
        return this.initial;
          L12:
        o1 = ((java/lang/Integer) this.setting.get());
        if (o1 != null) goto L31;
        goto L35;
          L31:
          L35:
        return o1.intValue();
    }
    
     void setValue(int int) {
            // stack=2 locals=2 len=8
        if (this.setting == null) goto L15;
        this.setting.bind(int);
          L15:
        return;
    }
    
    private /*syn*/ void lambda$create$1(Integer integer) {
            // stack=1 locals=2 len=3
        this.notifyChanged();
        return;
    }
    
    private static /*syn*/ class_304 lambda$create$0() {
            // stack=1 locals=0 len=2
        return null;
    }
}
