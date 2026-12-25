// === dusk/ItemGlow$Amount   (dusk/ItemGlow$Amount.class)
final class ItemGlow$Amount extends java/lang/Record {
    private final IntSetting s;
    private final float unit;
    
     void <init>(IntSetting intSetting, float float) {
            // stack=2 locals=3 len=9
        super();
        this.s = intSetting;
        this.unit = float;
        return;
    }
    
     float floatValue() {
            // stack=2 locals=1 len=10
        return (float) ((java/lang/Integer) this.s.get()).intValue() / this.unit;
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
    
     float unit() {
            // stack=1 locals=1 len=3
        return this.unit;
    }
}
