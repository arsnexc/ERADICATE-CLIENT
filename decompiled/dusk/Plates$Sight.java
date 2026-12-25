// === dusk/Plates$Sight   (dusk/Plates$Sight.class)
final class Plates$Sight extends java/lang/Record {
    private final long time;
    private final boolean clear;
    
     void <init>(long long, boolean boolean) {
            // stack=3 locals=4 len=9
        super();
        this.time = long;
        this.clear = boolean;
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
    
     long time() {
            // stack=2 locals=1 len=3
        return this.time;
    }
    
     boolean clear() {
            // stack=1 locals=1 len=3
        return this.clear;
    }
}
