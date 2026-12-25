// === dusk/cord/ClientWidgets$Row   (dusk/cord/ClientWidgets$Row.class)
final class ClientWidgets$Row extends java/lang/Record {
    private final String label;
    private final String value;
    private final int offset;
    private final int width;
    private final int height;
    
    private void <init>(String s, String s2, int int, int int2, int int3) {
            // stack=2 locals=6 len=18
        super();
        this.label = s;
        this.value = s2;
        this.offset = int;
        this.width = int2;
        this.height = int3;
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
    
     String label() {
            // stack=1 locals=1 len=3
        return this.label;
    }
    
     String value() {
            // stack=1 locals=1 len=3
        return this.value;
    }
    
     int offset() {
            // stack=1 locals=1 len=3
        return this.offset;
    }
    
     int width() {
            // stack=1 locals=1 len=3
        return this.width;
    }
    
     int height() {
            // stack=1 locals=1 len=3
        return this.height;
    }
}
