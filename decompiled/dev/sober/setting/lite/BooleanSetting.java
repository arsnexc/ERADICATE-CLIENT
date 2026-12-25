// === dev/sober/setting/lite/BooleanSetting   (dev/sober/setting/lite/BooleanSetting.class)
final class BooleanSetting extends dev/sober/setting/lite/LiteSetting {
    private final boolean initial;
    private BoolSetting setting;
    
     void <init>(String s, boolean boolean) {
            // stack=2 locals=3 len=7
        super(s);
        this.initial = boolean;
        return;
    }
    
    protected Setting create() {
            // stack=6 locals=1 len=19
        new dev/sober/setting/BoolSetting(this.name(), '', this.initial);
        this.setting = new dev/sober/setting/BoolSetting(this.name(), '', this.initial);
        this.setting.onChanged([lambda: accept(this)]);
        return this.setting;
    }
    
     boolean get() {
            // stack=1 locals=1 len=12
        if (this.setting != null) goto L14;
        goto L27;
          L14:
          L27:
        return ((java/lang/Boolean) this.setting.get()).booleanValue();
    }
    
     void set(boolean boolean) {
            // stack=2 locals=2 len=9
        if (this.setting == null) goto L18;
        this.setting.set(java/lang/Boolean.valueOf(boolean));
          L18:
        return;
    }
    
     BooleanSetting$Value value() {
            // stack=3 locals=1 len=5
        new dev/sober/setting/lite/BooleanSetting$Value(this);
        return new dev/sober/setting/lite/BooleanSetting$Value(this);
    }
    
    private /*syn*/ void lambda$create$0(Boolean boolean) {
            // stack=1 locals=2 len=3
        this.notifyChanged();
        return;
    }
}
