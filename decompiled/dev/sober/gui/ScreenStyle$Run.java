// === dev/sober/gui/ScreenStyle$Run   (dev/sober/gui/ScreenStyle$Run.class)
final class ScreenStyle$Run extends java/lang/Record {
    private final String text;
    private final int color;
    
     void <init>(String s, int int) {
            // stack=2 locals=3 len=9
        super();
        this.text = s;
        this.color = int;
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
    
     String text() {
            // stack=1 locals=1 len=3
        return this.text;
    }
    
     int color() {
            // stack=1 locals=1 len=3
        return this.color;
    }
}
