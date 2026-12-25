// === dev/sober/setting/lite/ModeSetting   (dev/sober/setting/lite/ModeSetting.class)
final class ModeSetting extends dev/sober/setting/lite/LiteSetting {
    private final String initial;
    private List modes;
    private String pending;
    private ModeSetting$Choice setting;
    
    /*vararg*/ void <init>(String s, String s2, String[] stringArr) {
            // stack=2 locals=4 len=11
        super(s);
        this.initial = s2;
        this.modes = java/util/List.of(stringArr);
        return;
    }
    
    protected Setting create() {
            // stack=9 locals=1 len=26
        new dev/sober/setting/lite/ModeSetting$Choice(this, this.name(), dev/sober/setting/lite/ModeSetting$Slot.values()[java/lang/Math.max(0, this.modes.indexOf(this.initial))]);
        this.setting = new dev/sober/setting/lite/ModeSetting$Choice(this, this.name(), dev/sober/setting/lite/ModeSetting$Slot.values()[java/lang/Math.max(0, this.modes.indexOf(this.initial))]);
        this.setting.onChanged([lambda: accept(this)]);
        return this.setting;
    }
    
     String get() {
            // stack=2 locals=2 len=26
        if (this.setting != null) goto L12;
        return this.initial;
          L12:
        i1 = ((dev/sober/setting/lite/ModeSetting$Slot) this.setting.get()).ordinal();
        if (i1 >= this.modes.size()) goto L55;
        goto L59;
          L55:
          L59:
        return this.initial;
    }
    
     String value() {
            // stack=1 locals=1 len=3
        return this.get();
    }
    
     boolean is(String s) {
            // stack=2 locals=2 len=5
        return this.get().equals(s);
    }
    
     void set(String s) {
            // stack=3 locals=3 len=17
        i2 = this.modes.indexOf(s);
        if (this.setting == null) goto L34;
        if (i2 < 0) goto L34;
        this.setting.set(dev/sober/setting/lite/ModeSetting$Slot.values()[i2]);
          L34:
        return;
    }
    
     List modes() {
            // stack=1 locals=1 len=3
        return this.modes;
    }
    
     void setModes(List list) {
            // stack=4 locals=4 len=46
        if (this.pending == null) goto L14;
        goto L18;
          L14:
          L18:
        o2 = this.get();
        if (list.size() <= dev/sober/setting/lite/ModeSetting$Slot.values().length) goto L47;
        goto L48;
          L47:
          L48:
        list.subList(0, dev/sober/setting/lite/ModeSetting$Slot.values().length).modes = java/util/List.copyOf(list);
        i3 = this.modes.indexOf(o2);
        if (i3 < 0) goto L74;
        this.pending = null;
          L74:
        if (this.setting == null) goto L97;
        this.setting.set(dev/sober/setting/lite/ModeSetting$Slot.values()[java/lang/Math.max(0, i3)]);
          L97:
        return;
    }
    
    private /*syn*/ void lambda$create$0(ModeSetting$Slot modeSettingSlot) {
            // stack=1 locals=2 len=3
        this.notifyChanged();
        return;
    }
}
