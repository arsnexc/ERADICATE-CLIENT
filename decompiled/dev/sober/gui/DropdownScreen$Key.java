// === dev/sober/gui/DropdownScreen$Key   (dev/sober/gui/DropdownScreen$Key.class)
final class DropdownScreen$Key extends java/lang/Record {
    private final String tag;
    private final Object target;
    
    private void <init>(String s, Object object) {
            // stack=2 locals=3 len=9
        super();
        this.tag = s;
        this.target = object;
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
    
     String tag() {
            // stack=1 locals=1 len=3
        return this.tag;
    }
    
     Object target() {
            // stack=1 locals=1 len=3
        return this.target;
    }
}
