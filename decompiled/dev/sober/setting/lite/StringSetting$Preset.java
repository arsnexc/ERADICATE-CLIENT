// === dev/sober/setting/lite/StringSetting$Preset   (dev/sober/setting/lite/StringSetting$Preset.class)
final class StringSetting$Preset extends java/lang/Record {
    private final String value;
    private final String label;
    private final String icon;
    private final boolean glint;
    
     void <init>(String s, String s2, String s3, boolean boolean) {
            // stack=2 locals=5 len=15
        super();
        this.value = s;
        this.label = s2;
        this.icon = s3;
        this.glint = boolean;
        return;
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
    
     String value() {
            // stack=1 locals=1 len=3
        return this.value;
    }
    
     String label() {
            // stack=1 locals=1 len=3
        return this.label;
    }
    
     String icon() {
            // stack=1 locals=1 len=3
        return this.icon;
    }
    
     boolean glint() {
            // stack=1 locals=1 len=3
        return this.glint;
    }
}
