// === dev/sober/modules/Dialogs$Button   (dev/sober/modules/Dialogs$Button.class)
final class Dialogs$Button extends java/lang/Record {
    private final class_11519 raw;
    private final String label;
    private final String key;
    private final class_2561 component;
    
     void <init>(class_11519 class_11519, String s, String s2, class_2561 class_2561) {
            // stack=2 locals=5 len=15
        super();
        this.raw = class_11519;
        this.label = s;
        this.key = s2;
        this.component = class_2561;
        return;
    }
    
     boolean green() {
            // stack=4 locals=2 len=18
        new prim array[0] = 0;
        o1 = new prim array;
        this.component.method_27658([lambda: accept(o1)], net/minecraft/class_2583.field_24360);
        return o1[0];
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
    
     class_11519 raw() {
            // stack=1 locals=1 len=3
        return this.raw;
    }
    
     String label() {
            // stack=1 locals=1 len=3
        return this.label;
    }
    
     String key() {
            // stack=1 locals=1 len=3
        return this.key;
    }
    
     class_2561 component() {
            // stack=1 locals=1 len=3
        return this.component;
    }
    
    private static /*syn*/ Optional lambda$green$0(boolean[] booleanArr, class_2583 class_2583, String s) {
            // stack=3 locals=4 len=18
        o3 = class_2583.method_10973();
        if (s.isBlank() != 0) goto L30;
        if (o3 == null) goto L30;
        if (dev/sober/modules/Dialogs.isGreen(o3.method_27716()) == 0) goto L30;
        booleanArr[0] = 1;
          L30:
        return java/util/Optional.empty();
    }
}
