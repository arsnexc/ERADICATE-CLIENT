// === dev/sober/setting/lite/StringSetting   (dev/sober/setting/lite/StringSetting.class)
final class StringSetting extends dev/sober/setting/lite/LiteSetting {
    private final String initial;
    private StringSetting setting;
    private String hint;
    private List presets;
    private StringSetting enchantItem;
    private StringSetting enchantSetting;
    
     void <init>(String s, String s2) {
            // stack=2 locals=3 len=13
        super(s);
        this.hint = '';
        this.presets = java/util/List.of();
        this.initial = s2;
        return;
    }
    
    protected Setting create() {
            // stack=6 locals=1 len=20
        new dev/sober/setting/StringSetting(this.name(), this.hint, this.initial);
        this.setting = new dev/sober/setting/StringSetting(this.name(), this.hint, this.initial);
        this.setting.onChanged([lambda: accept(this)]);
        return this.setting;
    }
    
     String get() {
            // stack=1 locals=1 len=11
        if (this.setting != null) goto L14;
        goto L24;
          L14:
          L24:
        return ((java/lang/String) this.setting.get());
    }
    
     String getValue() {
            // stack=1 locals=1 len=3
        return this.get();
    }
    
     void set(String s) {
            // stack=2 locals=2 len=10
        if (this.setting == null) goto L19;
        if (s == null) goto L19;
        this.setting.set(s);
          L19:
        return;
    }
    
     StringSetting hint(String s) {
            // stack=2 locals=2 len=9
        if (s != null) goto L10;
        goto L11;
          L10:
          L11:
        ''.hint = s;
        return this;
    }
    
     String hint() {
            // stack=1 locals=1 len=3
        return this.hint;
    }
    
     StringSetting itemPicker() {
            // stack=1 locals=1 len=2
        return this;
    }
    
     boolean isItemPicker() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     StringSetting presets(List list) {
            // stack=2 locals=2 len=6
        this.presets = java/util/List.copyOf(list);
        return this;
    }
    
     List presets() {
            // stack=1 locals=1 len=3
        return this.presets;
    }
    
     StringSetting enchantsFor(StringSetting stringSetting) {
            // stack=2 locals=2 len=8
        this.enchantItem = stringSetting;
        stringSetting.enchantSetting = this;
        return this;
    }
    
     StringSetting enchantItem() {
            // stack=1 locals=1 len=3
        return this.enchantItem;
    }
    
     StringSetting enchantSetting() {
            // stack=1 locals=1 len=3
        return this.enchantSetting;
    }
    
    private /*syn*/ void lambda$create$0(String s) {
            // stack=1 locals=2 len=3
        this.notifyChanged();
        return;
    }
}
