// === dusk/Atmosphere$Amount   (dusk/Atmosphere$Amount.class)
final class Atmosphere$Amount extends java/lang/Record {
    private final IntSetting setting;
    private final double factor;
    
     void <init>(IntSetting intSetting, double double) {
            // stack=3 locals=4 len=9
        super();
        this.setting = intSetting;
        this.factor = double;
        return;
    }
    
     float floatValue() {
            // stack=4 locals=1 len=11
        return (float) (double) ((java/lang/Integer) this.setting.get()).intValue() * this.factor;
    }
    
     Object get() {
            // stack=4 locals=1 len=11
        return java/lang/Double.valueOf((double) ((java/lang/Integer) this.setting.get()).intValue() * this.factor);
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
    
     IntSetting setting() {
            // stack=1 locals=1 len=3
        return this.setting;
    }
    
     double factor() {
            // stack=2 locals=1 len=3
        return this.factor;
    }
}
