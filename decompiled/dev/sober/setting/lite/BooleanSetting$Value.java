// === dev/sober/setting/lite/BooleanSetting$Value   (dev/sober/setting/lite/BooleanSetting$Value.class)
final class BooleanSetting$Value extends java/lang/Record {
    private final BooleanSetting setting;
    
     void <init>(BooleanSetting booleanSetting) {
            // stack=2 locals=2 len=6
        super();
        this.setting = booleanSetting;
        return;
    }
    
     boolean get() {
            // stack=1 locals=1 len=4
        return this.setting.get();
    }
    
    final String toString() {
            // stack=1 locals=1 len=3
        return [lambda: toString(this)];
    }
    
    final int hashCode() {
            // stack=1 locals=1 len=3
        return [lambda: hashCode(this)];
    }
    
    final boolean equals(Object object) {
            // stack=2 locals=2 len=4
        return [lambda: equals(this, object)];
    }
    
     BooleanSetting setting() {
            // stack=1 locals=1 len=3
        return this.setting;
    }
}
