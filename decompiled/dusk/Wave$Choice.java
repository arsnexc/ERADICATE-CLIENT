// === dusk/Wave$Choice   (dusk/Wave$Choice.class)
final class Wave$Choice extends java/lang/Record {
    private final EnumSetting s;
    
     void <init>(EnumSetting enumSetting) {
            // stack=2 locals=2 len=6
        super();
        this.s = enumSetting;
        return;
    }
    
     Object get() {
            // stack=1 locals=1 len=6
        return ((dusk/Wave$Look) this.s.get()).name();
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
    
     EnumSetting s() {
            // stack=1 locals=1 len=3
        return this.s;
    }
}
