// === dusk/light/s$i   (dusk/light/s$i.class)
final class s$i extends java/lang/Record implements dusk/light/w$a {
    private final boolean arm;
    private final boolean held;
    
    private void <init>(boolean boolean, boolean boolean2) {
            // stack=2 locals=3 len=9
        super();
        this.arm = boolean;
        this.held = boolean2;
        return;
    }
    
     int marker() {
            // stack=1 locals=1 len=16
        if (dusk/light/s.submittingItem == 0) goto L20;
        if (this.held == 0) goto L18;
        goto L19;
          L18:
          L19:
        return 0;
          L20:
        if (this.arm == 0) goto L32;
        goto L33;
          L32:
          L33:
        return 0;
    }
    
    private float[] bounds() {
            // stack=1 locals=1 len=6
        if (dusk/light/s.submittingItem == 0) goto L12;
        goto L15;
          L12:
          L15:
        return dusk/light/s.armBounds;
    }
    
     void model(class_3879 class_3879, class_4587 class_4587) {
            // stack=3 locals=3 len=7
        dusk/light/s.measure(class_3879.method_63512(), class_4587, this.bounds());
        return;
    }
    
     void part(class_630 class_630, class_4587 class_4587) {
            // stack=3 locals=3 len=6
        dusk/light/s.measure(class_630, class_4587, this.bounds());
        return;
    }
    
     void quads(List list, class_4587 class_4587) {
            // stack=5 locals=9 len=39
        o3 = class_4587.method_23760().method_23761();
        o4 = this.bounds();
        o5 = list.iterator();
          L22:
        if (o5.hasNext() == 0) goto L98;
        o6 = ((net/minecraft/class_777) o5.next());
        i7 = 0;
          L47:
        if (i7 >= 4) goto L95;
        o8 = o6.method_76648(i7);
        dusk/light/s.include(o3, o8.x(), o8.y(), o8.z(), o4);
        i7 += 1;
        goto L47;
          L95:
        goto L22;
          L98:
        return;
    }
    
     void block(class_4587 class_4587) {
            // stack=5 locals=5 len=34
        o2 = class_4587.method_23760().method_23761();
        o3 = this.bounds();
        i4 = 0;
          L16:
        if (i4 >= 8) goto L53;
        dusk/light/s.include(o2, (float) i4 & 1, (float) i4 >> 1 & 1, (float) i4 >> 2 & 1, o3);
        i4 += 1;
        goto L16;
          L53:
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
    
     boolean arm() {
            // stack=1 locals=1 len=3
        return this.arm;
    }
    
     boolean held() {
            // stack=1 locals=1 len=3
        return this.held;
    }
    
    static void <clinit>() {
            // stack=0 locals=0 len=1
        return;
    }
}
