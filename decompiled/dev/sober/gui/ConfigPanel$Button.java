// === dev/sober/gui/ConfigPanel$Button   (dev/sober/gui/ConfigPanel$Button.class)
final class ConfigPanel$Button extends java/lang/Record {
    private final int id;
    private final int x;
    private final int y;
    private final int w;
    private final int h;
    
     void <init>(int int, int int2, int int3, int int4, int int5) {
            // stack=2 locals=6 len=18
        super();
        this.id = int;
        this.x = int2;
        this.y = int3;
        this.w = int4;
        this.h = int5;
        return;
    }
    
     boolean over(double double, double double2) {
            // stack=4 locals=5 len=34
        if (Double.compare(double, (double) this.x) < 0) goto L54;
        if (Double.compare(double, (double) this.x + this.w) >= 0) goto L54;
        if (Double.compare(double2, (double) this.y) < 0) goto L54;
        if (Double.compare(double2, (double) this.y + this.h) >= 0) goto L54;
        goto L55;
          L54:
          L55:
        return 0;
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
    
     int id() {
            // stack=1 locals=1 len=3
        return this.id;
    }
    
     int x() {
            // stack=1 locals=1 len=3
        return this.x;
    }
    
     int y() {
            // stack=1 locals=1 len=3
        return this.y;
    }
    
     int w() {
            // stack=1 locals=1 len=3
        return this.w;
    }
    
     int h() {
            // stack=1 locals=1 len=3
        return this.h;
    }
}
