// === dev/sober/gui/TypedText$Glyph   (dev/sober/gui/TypedText$Glyph.class)
final class TypedText$Glyph extends java/lang/Record {
    private final String value;
    private final long born;
    
    private void <init>(String s, long long) {
            // stack=3 locals=4 len=9
        super();
        this.value = s;
        this.born = long;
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
    
     long born() {
            // stack=2 locals=1 len=3
        return this.born;
    }
}
