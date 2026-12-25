// === dev/sober/combat/SoberModule$RangeOption   (dev/sober/combat/SoberModule$RangeOption.class)
final class SoberModule$RangeOption extends java/lang/Record {
    private final SoberModule$NumberOption a;
    private final SoberModule$NumberOption b;
    
     void <init>(SoberModule$NumberOption soberModuleNumberOption, SoberModule$NumberOption soberModuleNumberOption2) {
            // stack=2 locals=3 len=9
        super();
        this.a = soberModuleNumberOption;
        this.b = soberModuleNumberOption2;
        return;
    }
    
     double sampleDouble() {
            // stack=8 locals=3 len=14
        d1 = this.a.getDoubleValue();
        return d1 + java/lang/Math.random() * this.b.getDoubleValue() - d1;
    }
    
     int sampleInt() {
            // stack=4 locals=3 len=19
        i1 = this.a.getIntValue();
        i2 = this.b.getIntValue();
        return java/util/concurrent/ThreadLocalRandom.current().nextInt(java/lang/Math.min(i1, i2), java/lang/Math.max(i1, i2) + 1);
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
    
     SoberModule$NumberOption a() {
            // stack=1 locals=1 len=3
        return this.a;
    }
    
     SoberModule$NumberOption b() {
            // stack=1 locals=1 len=3
        return this.b;
    }
}
