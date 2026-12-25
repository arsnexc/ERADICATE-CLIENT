// === dusk/light/s$k   (dusk/light/s$k.class)
final class s$k extends java/lang/Record {
    private final long frame;
    private final int slot;
    
    private void <init>(long long, int int) {
            // stack=3 locals=4 len=9
        super();
        this.frame = long;
        this.slot = int;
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
    
     long frame() {
            // stack=2 locals=1 len=3
        return this.frame;
    }
    
     int slot() {
            // stack=1 locals=1 len=3
        return this.slot;
    }
    
    static void <clinit>() {
            // stack=0 locals=0 len=1
        return;
    }
}
