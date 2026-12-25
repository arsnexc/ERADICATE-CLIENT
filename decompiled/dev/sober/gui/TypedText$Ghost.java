// === dev/sober/gui/TypedText$Ghost   (dev/sober/gui/TypedText$Ghost.class)
final class TypedText$Ghost extends java/lang/Record {
    private final String value;
    private final float x;
    private final long died;
    
    private void <init>(String s, float float, long long) {
            // stack=3 locals=5 len=12
        super();
        this.value = s;
        this.x = float;
        this.died = long;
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
    
     String value() {
            // stack=1 locals=1 len=3
        return this.value;
    }
    
     float x() {
            // stack=1 locals=1 len=3
        return this.x;
    }
    
     long died() {
            // stack=2 locals=1 len=3
        return this.died;
    }
}
