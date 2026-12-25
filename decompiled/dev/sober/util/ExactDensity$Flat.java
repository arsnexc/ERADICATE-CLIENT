// === dev/sober/util/ExactDensity$Flat   (dev/sober/util/ExactDensity$Flat.class)
final class ExactDensity$Flat extends java/lang/Record implements net/minecraft/class_6910 {
    private final class_6910 wrapped;
    private final ConcurrentHashMap cells;
    
     void <init>(class_6910 class_6910) {
            // stack=4 locals=2 len=7
        new java/util/concurrent/ConcurrentHashMap();
        this(class_6910, new java/util/concurrent/ConcurrentHashMap());
        return;
    }
    
    private void <init>(class_6910 class_6910, ConcurrentHashMap concurrentHashMap) {
            // stack=2 locals=3 len=9
        super();
        this.wrapped = class_6910;
        this.cells = concurrentHashMap;
        return;
    }
    
     double method_40464(class_6910$class_6912 class_6910class_6912) {
            // stack=7 locals=7 len=57
        i2 = java/lang/Math.floorDiv(class_6910class_6912.comp_371(), 4);
        i3 = java/lang/Math.floorDiv(class_6910class_6912.comp_373(), 4);
        l4 = dev/sober/util/ExactDensity.key(i2, 0, i3);
        o6 = ((java/lang/Double) this.cells.get(java/lang/Long.valueOf(l4)));
        if (o6 != null) goto L114;
        new net/minecraft/class_6910$class_6914(i2 * 4, 0, i3 * 4);
        o6 = java/lang/Double.valueOf(this.wrapped.method_40464(new net/minecraft/class_6910$class_6914(i2 * 4, 0, i3 * 4)));
        if (this.cells.size() <= 500000) goto L99;
        this.cells.clear();
          L99:
        this.cells.put(java/lang/Long.valueOf(l4), o6);
          L114:
        return o6.doubleValue();
    }
    
     void method_40470(double[] doubleArr, class_6910$class_6911 class_6910class_6911) {
            // stack=3 locals=3 len=5
        class_6910class_6911.method_40478(doubleArr, this);
        return;
    }
    
     class_6910 method_40469(class_6910$class_6915 class_6910class_6915) {
            // stack=5 locals=2 len=10
        new dev/sober/util/ExactDensity$Flat(this.wrapped.method_40469(class_6910class_6915));
        return class_6910class_6915.apply(new dev/sober/util/ExactDensity$Flat(this.wrapped.method_40469(class_6910class_6915)));
    }
    
     double comp_377() {
            // stack=2 locals=1 len=4
        return this.wrapped.comp_377();
    }
    
     double comp_378() {
            // stack=2 locals=1 len=4
        return this.wrapped.comp_378();
    }
    
     class_7243 method_41062() {
            // stack=1 locals=1 len=4
        return this.wrapped.method_41062();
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
    
     class_6910 wrapped() {
            // stack=1 locals=1 len=3
        return this.wrapped;
    }
    
     ConcurrentHashMap cells() {
            // stack=1 locals=1 len=3
        return this.cells;
    }
}
