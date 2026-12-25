// === dusk/feather/w$n   (dusk/feather/w$n.class)
final class w$n extends java/lang/Record {
    private final class_1011[] albedo;
    private final class_1011[] glow;
    
    private void <init>(class_1011[] class_1011Arr, class_1011[] class_1011Arr2) {
            // stack=2 locals=3 len=9
        super();
        this.albedo = class_1011Arr;
        this.glow = class_1011Arr2;
        return;
    }
    
     void close() {
            // stack=2 locals=5 len=39
        o1 = this.albedo;
        i2 = o1.length;
        i3 = 0;
          L10:
        if (i3 >= i2) goto L31;
        o4 = o1[i3];
        o4.close();
        i3 += 1;
        goto L10;
          L31:
        o1 = this.glow;
        i2 = o1.length;
        i3 = 0;
          L41:
        if (i3 >= i2) goto L62;
        o4 = o1[i3];
        o4.close();
        i3 += 1;
        goto L41;
          L62:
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
    
     class_1011[] albedo() {
            // stack=1 locals=1 len=3
        return this.albedo;
    }
    
     class_1011[] glow() {
            // stack=1 locals=1 len=3
        return this.glow;
    }
}
