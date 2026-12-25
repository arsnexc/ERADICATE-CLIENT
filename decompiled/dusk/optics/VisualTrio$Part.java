// === dusk/optics/VisualTrio$Part   (dusk/optics/VisualTrio$Part.class)
final class VisualTrio$Part extends java/lang/Record implements net/minecraft/class_10889 {
    private final class_10889 base;
    private final VisualTrio$Shape shape;
    
     void <init>(class_10889 class_10889, VisualTrio$Shape visualTrioShape) {
            // stack=2 locals=3 len=9
        super();
        this.base = class_10889;
        this.shape = visualTrioShape;
        return;
    }
    
     class_1058 comp_3752() {
            // stack=1 locals=1 len=4
        return this.base.comp_3752();
    }
    
     boolean comp_3751() {
            // stack=1 locals=1 len=4
        return this.base.comp_3751();
    }
    
     List method_68509(class_2350 class_2350) {
            // stack=3 locals=6 len=36
        o2 = this.base.method_68509(class_2350);
        if (o2.isEmpty() == 0) goto L22;
        return o2;
          L22:
        new java/util/ArrayList(o2.size());
        o3 = new java/util/ArrayList(o2.size());
        o4 = o2.iterator();
          L44:
        if (o4.hasNext() == 0) goto L83;
        o5 = ((net/minecraft/class_777) o4.next());
        o3.add(this.shape.quad(o5));
        goto L44;
          L83:
        return o3;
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
    
     class_10889 base() {
            // stack=1 locals=1 len=3
        return this.base;
    }
    
     VisualTrio$Shape shape() {
            // stack=1 locals=1 len=3
        return this.shape;
    }
}
