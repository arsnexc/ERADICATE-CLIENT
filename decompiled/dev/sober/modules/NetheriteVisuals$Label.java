// === dev/sober/modules/NetheriteVisuals$Label   (dev/sober/modules/NetheriteVisuals$Label.class)
final class NetheriteVisuals$Label extends java/lang/Record {
    private final class_243 pos;
    private final String primary;
    private final String secondary;
    
    private void <init>(class_243 class_243, String s, String s2) {
            // stack=2 locals=4 len=12
        super();
        this.pos = class_243;
        this.primary = s;
        this.secondary = s2;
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
    
     class_243 pos() {
            // stack=1 locals=1 len=3
        return this.pos;
    }
    
     String primary() {
            // stack=1 locals=1 len=3
        return this.primary;
    }
    
     String secondary() {
            // stack=1 locals=1 len=3
        return this.secondary;
    }
}
