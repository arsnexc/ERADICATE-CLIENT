// === dusk/Wave$Option   (dusk/Wave$Option.class)
final class Wave$Option extends java/lang/Record {
    private final BoolSetting s;
    
     void <init>(BoolSetting boolSetting) {
            // stack=2 locals=2 len=6
        super();
        this.s = boolSetting;
        return;
    }
    
     boolean enabled() {
            // stack=1 locals=1 len=6
        return ((java/lang/Boolean) this.s.get()).booleanValue();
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
    
     BoolSetting s() {
            // stack=1 locals=1 len=3
        return this.s;
    }
}
