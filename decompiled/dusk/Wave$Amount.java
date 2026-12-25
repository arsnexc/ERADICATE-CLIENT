// === dusk/Wave$Amount   (dusk/Wave$Amount.class)
final class Wave$Amount extends java/lang/Record {
    private final IntSetting s;
    
     void <init>(IntSetting intSetting) {
            // stack=2 locals=2 len=6
        super();
        this.s = intSetting;
        return;
    }
    
     float floatValue() {
            // stack=2 locals=1 len=9
        return (float) ((java/lang/Integer) this.s.get()).intValue() / 100.0;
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
    
     IntSetting s() {
            // stack=1 locals=1 len=3
        return this.s;
    }
}
