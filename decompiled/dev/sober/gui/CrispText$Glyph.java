// === dev/sober/gui/CrispText$Glyph   (dev/sober/gui/CrispText$Glyph.class)
final class CrispText$Glyph extends java/lang/Record {
    private final int page;
    private final int u;
    private final int v;
    private final int w;
    private final int h;
    private final int left;
    private final int top;
    
    private void <init>(int int, int int2, int int3, int int4, int int5, int int6, int int7) {
            // stack=2 locals=8 len=24
        super();
        this.page = int;
        this.u = int2;
        this.v = int3;
        this.w = int4;
        this.h = int5;
        this.left = int6;
        this.top = int7;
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
    
     int page() {
            // stack=1 locals=1 len=3
        return this.page;
    }
    
     int u() {
            // stack=1 locals=1 len=3
        return this.u;
    }
    
     int v() {
            // stack=1 locals=1 len=3
        return this.v;
    }
    
     int w() {
            // stack=1 locals=1 len=3
        return this.w;
    }
    
     int h() {
            // stack=1 locals=1 len=3
        return this.h;
    }
    
     int left() {
            // stack=1 locals=1 len=3
        return this.left;
    }
    
     int top() {
            // stack=1 locals=1 len=3
        return this.top;
    }
}
