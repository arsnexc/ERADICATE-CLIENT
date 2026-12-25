// === dusk/Atmosphere$Choice   (dusk/Atmosphere$Choice.class)
final class Atmosphere$Choice extends java/lang/Record {
    private final EnumSetting setting;
    
     void <init>(EnumSetting enumSetting) {
            // stack=2 locals=2 len=6
        super();
        this.setting = enumSetting;
        return;
    }
    
     boolean is(String s) {
            // stack=2 locals=2 len=8
        return ((dusk/Atmosphere$Type) this.setting.get()).name().equals(s);
    }
    
     Object get() {
            // stack=1 locals=1 len=6
        return ((dusk/Atmosphere$Type) this.setting.get()).name();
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
    
     EnumSetting setting() {
            // stack=1 locals=1 len=3
        return this.setting;
    }
}
