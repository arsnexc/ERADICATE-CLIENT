// === dev/sober/combat/SoberModule$NumberOption   (dev/sober/combat/SoberModule$NumberOption.class)
final class SoberModule$NumberOption extends java/lang/Record {
    private final IntSetting slider;
    private final int factor;
    
     void <init>(IntSetting intSetting, int int) {
            // stack=2 locals=3 len=9
        super();
        this.slider = intSetting;
        this.factor = int;
        return;
    }
    
     double getDoubleValue() {
            // stack=4 locals=1 len=11
        return (double) ((java/lang/Integer) this.slider.get()).intValue() / (double) this.factor;
    }
    
     int getIntValue() {
            // stack=2 locals=1 len=4
        return (int) this.getDoubleValue();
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
    
     IntSetting slider() {
            // stack=1 locals=1 len=3
        return this.slider;
    }
    
     int factor() {
            // stack=1 locals=1 len=3
        return this.factor;
    }
}
