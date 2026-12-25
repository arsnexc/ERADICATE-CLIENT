// === dusk/optics/VisualTrio$Flame   (dusk/optics/VisualTrio$Flame.class)
final class VisualTrio$Flame extends java/lang/Record implements net/minecraft/class_1087 {
    private final class_1087 base;
    private final VisualTrio$Shape shape;
    
     void <init>(class_1087 class_1087, VisualTrio$Shape visualTrioShape) {
            // stack=2 locals=3 len=9
        super();
        this.base = class_1087;
        this.shape = visualTrioShape;
        return;
    }
    
     class_1058 method_68511() {
            // stack=1 locals=1 len=4
        return this.base.method_68511();
    }
    
     void method_68513(class_5819 class_5819, List list) {
            // stack=6 locals=5 len=30
        i3 = list.size();
        this.base.method_68513(class_5819, list);
        i4 = i3;
          L21:
        if (i4 >= list.size()) goto L69;
        new dusk/optics/VisualTrio$Part(((net/minecraft/class_10889) list.get(i4)), this.shape);
        list.set(i4, new dusk/optics/VisualTrio$Part(((net/minecraft/class_10889) list.get(i4)), this.shape));
        i4 += 1;
        goto L21;
          L69:
        return;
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
    
     class_1087 base() {
            // stack=1 locals=1 len=3
        return this.base;
    }
    
     VisualTrio$Shape shape() {
            // stack=1 locals=1 len=3
        return this.shape;
    }
}
