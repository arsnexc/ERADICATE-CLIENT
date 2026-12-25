// === dev/sober/gui/GlassScreen$Hit   (dev/sober/gui/GlassScreen$Hit.class)
final class GlassScreen$Hit extends java/lang/Record {
    private final String kind;
    private final float x;
    private final float y;
    private final float w;
    private final float h;
    private final Object target;
    
    private void <init>(String s, float float, float float2, float float3, float float4, Object object) {
            // stack=2 locals=7 len=21
        super();
        this.kind = s;
        this.x = float;
        this.y = float2;
        this.w = float3;
        this.h = float4;
        this.target = object;
        return;
    }
    
     boolean contains(double double, double double2) {
            // stack=4 locals=5 len=34
        if (Double.compare(double, (double) this.x) < 0) goto L54;
        if (Double.compare(double2, (double) this.y) < 0) goto L54;
        if (Double.compare(double, (double) this.x + this.w) >= 0) goto L54;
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
    
     String kind() {
            // stack=1 locals=1 len=3
        return this.kind;
    }
    
     float x() {
            // stack=1 locals=1 len=3
        return this.x;
    }
    
     float y() {
            // stack=1 locals=1 len=3
        return this.y;
    }
    
     float w() {
            // stack=1 locals=1 len=3
        return this.w;
    }
    
     float h() {
            // stack=1 locals=1 len=3
        return this.h;
    }
    
     Object target() {
            // stack=1 locals=1 len=3
        return this.target;
    }
}
