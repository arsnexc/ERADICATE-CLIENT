// === dusk/Wardrobe$Amount   (dusk/Wardrobe$Amount.class)
final class Wardrobe$Amount extends java/lang/Record {
    private final IntSetting s;
    
     void <init>(IntSetting intSetting) {
            // stack=2 locals=2 len=6
        super();
        this.s = intSetting;
        return;
    }
    
     Object get() {
            // stack=4 locals=1 len=10
        return java/lang/Double.valueOf((double) ((java/lang/Integer) this.s.get()).intValue() / 100.0);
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
