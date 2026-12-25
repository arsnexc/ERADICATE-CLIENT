// === dev/sober/gui/Backdrop$Mapping   (dev/sober/gui/Backdrop$Mapping.class)
final class Backdrop$Mapping extends java/lang/Record {
    private final float lensX;
    private final float lensY;
    private final float perX;
    private final float perY;
    private final int frameWidth;
    private final int frameHeight;
    private final int width;
    private final int height;
    private final float band;
    private final int step;
    private static final float STRENGTH;
    
    private void <init>(float float, float float2, float float3, float float4, int int, int int2, int int3, int int4, float float5, int int5) {
            // stack=2 locals=11 len=33
        super();
        this.lensX = float;
        this.lensY = float2;
        this.perX = float3;
        this.perY = float4;
        this.frameWidth = int;
        this.frameHeight = int2;
        this.width = int3;
        this.height = int4;
        this.band = float5;
        this.step = int5;
        return;
    }
    
    private float bent(float float) {
            // stack=3 locals=3 len=25
        if (Float.compare(float, this.band) < 0) goto L11;
        return float;
          L11:
        f2 = 1.0f - float / this.band;
        return float + 0.41999998688697815 * this.band * f2 * f2;
    }
    
    private float u(float float) {
            // stack=4 locals=3 len=51
        if (Float.compare(this.band, 0.5) > 0) goto L14;
        goto L67;
          L14:
        if (Float.compare(float, this.band) >= 0) goto L31;
        goto L67;
          L31:
        if (Float.compare(float, (float) this.width - this.band) <= 0) goto L66;
        goto L67;
          L66:
          L67:
        f2 = float;
        return this.lensX + f2 * this.perX / (float) this.frameWidth;
    }
    
    private float v(float float) {
            // stack=4 locals=3 len=55
        if (Float.compare(this.band, 0.5) > 0) goto L14;
        goto L67;
          L14:
        if (Float.compare(float, this.band) >= 0) goto L31;
        goto L67;
          L31:
        if (Float.compare(float, (float) this.height - this.band) <= 0) goto L66;
        goto L67;
          L66:
          L67:
        f2 = float;
        return (float) this.frameHeight - this.lensY + f2 * this.perY / (float) this.frameHeight;
    }
    
     void span(GuiBatch guiBatch, int int, int int2, int int3, int int4, int int5) {
            // stack=10 locals=13 len=101
        f7 = this.v((float) int3);
        f8 = this.v((float) int4);
        i9 = int;
        i10 = (int) java/lang/Math.ceil((double) this.band);
        i11 = (int) java/lang/Math.floor((double) (float) this.width - this.band);
          L49:
        if (i9 >= int2) goto L194;
        if (Float.compare(this.band, 0.5) <= 0) goto L93;
        if (i9 >= i10) goto L93;
        i12 = java/lang/Math.min(java/lang/Math.min(int2, i10), i9 + this.step);
        goto L155;
          L93:
        if (Float.compare(this.band, 0.5) <= 0) goto L126;
        if (i9 < i11) goto L126;
        i12 = java/lang/Math.min(int2, i9 + this.step);
        goto L155;
          L126:
        if (Float.compare(this.band, 0.5) <= 0) goto L152;
        goto L153;
          L152:
          L153:
        i12 = int2;
          L155:
        guiBatch.quad(i9, int3, i12, int4, this.u((float) i9), f7, this.u((float) i12), f8, int5);
        i9 = i12;
        goto L49;
          L194:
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
    
     float lensX() {
            // stack=1 locals=1 len=3
        return this.lensX;
    }
    
     float lensY() {
            // stack=1 locals=1 len=3
        return this.lensY;
    }
    
     float perX() {
            // stack=1 locals=1 len=3
        return this.perX;
    }
    
     float perY() {
            // stack=1 locals=1 len=3
        return this.perY;
    }
    
     int frameWidth() {
            // stack=1 locals=1 len=3
        return this.frameWidth;
    }
    
     int frameHeight() {
            // stack=1 locals=1 len=3
        return this.frameHeight;
    }
    
     int width() {
            // stack=1 locals=1 len=3
        return this.width;
    }
    
     int height() {
            // stack=1 locals=1 len=3
        return this.height;
    }
    
     float band() {
            // stack=1 locals=1 len=3
        return this.band;
    }
    
     int step() {
            // stack=1 locals=1 len=3
        return this.step;
    }
}
