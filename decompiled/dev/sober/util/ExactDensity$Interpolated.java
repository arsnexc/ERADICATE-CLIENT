// === dev/sober/util/ExactDensity$Interpolated   (dev/sober/util/ExactDensity$Interpolated.class)
final class ExactDensity$Interpolated extends java/lang/Record implements net/minecraft/class_6910 {
    private final class_6910 wrapped;
    private final ConcurrentHashMap corners;
    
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
        this.corners = concurrentHashMap;
        return;
    }
    
    private double corner(int int, int int2, int int3) {
            // stack=7 locals=7 len=49
        l4 = dev/sober/util/ExactDensity.key(int, int2, int3);
        o6 = ((java/lang/Double) this.corners.get(java/lang/Long.valueOf(l4)));
        if (o6 != null) goto L95;
        new net/minecraft/class_6910$class_6914(int * 4, int2 * 8, int3 * 4);
        o6 = java/lang/Double.valueOf(this.wrapped.method_40464(new net/minecraft/class_6910$class_6914(int * 4, int2 * 8, int3 * 4)));
        if (this.corners.size() <= 1500000) goto L80;
        this.corners.clear();
          L80:
        this.corners.put(java/lang/Long.valueOf(l4), o6);
          L95:
        return o6.doubleValue();
    }
    
     double method_40464(class_6910$class_6912 class_6910class_6912) {
            // stack=10 locals=22 len=135
        i2 = class_6910class_6912.comp_371();
        i3 = class_6910class_6912.comp_372();
        i4 = class_6910class_6912.comp_373();
        i5 = java/lang/Math.floorDiv(i2, 4);
        i6 = java/lang/Math.floorDiv(i3, 8);
        i7 = java/lang/Math.floorDiv(i4, 4);
        d8 = (double) i2 - i5 * 4 / 4.0;
        d10 = (double) i3 - i6 * 8 / 8.0;
        d12 = (double) i4 - i7 * 4 / 4.0;
        d14 = dev/sober/util/ExactDensity.lerp(d8, this.corner(i5, i6, i7), this.corner(i5 + 1, i6, i7));
        d16 = dev/sober/util/ExactDensity.lerp(d8, this.corner(i5, i6 + 1, i7), this.corner(i5 + 1, i6 + 1, i7));
        d18 = dev/sober/util/ExactDensity.lerp(d8, this.corner(i5, i6, i7 + 1), this.corner(i5 + 1, i6, i7 + 1));
        d20 = dev/sober/util/ExactDensity.lerp(d8, this.corner(i5, i6 + 1, i7 + 1), this.corner(i5 + 1, i6 + 1, i7 + 1));
        return dev/sober/util/ExactDensity.lerp(d12, dev/sober/util/ExactDensity.lerp(d10, d14, d16), dev/sober/util/ExactDensity.lerp(d10, d18, d20));
    }
    
     void method_40470(double[] doubleArr, class_6910$class_6911 class_6910class_6911) {
            // stack=3 locals=3 len=5
        class_6910class_6911.method_40478(doubleArr, this);
        return;
    }
    
     class_6910 method_40469(class_6910$class_6915 class_6910class_6915) {
            // stack=5 locals=2 len=10
        new dev/sober/util/ExactDensity$Interpolated(this.wrapped.method_40469(class_6910class_6915));
        return class_6910class_6915.apply(new dev/sober/util/ExactDensity$Interpolated(this.wrapped.method_40469(class_6910class_6915)));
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
    
     ConcurrentHashMap corners() {
            // stack=1 locals=1 len=3
        return this.corners;
    }
}
