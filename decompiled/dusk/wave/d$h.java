// === dusk/wave/d$h   (dusk/wave/d$h.class)
final class d$h extends java/lang/Object {
    final double x;
    final double z;
    final double floor;
    final double born;
    final float reach;
    final float depth;
    final float hue;
    final int kind;
    final float travel;
    
     void <init>(double double, double double2, double double3, double double4, float float, float float2, float float3, int int) {
            // stack=3 locals=13 len=37
        super();
        this.x = double;
        this.z = double2;
        this.floor = double3;
        this.born = double4;
        this.reach = java/lang/Math.max(float, 0.5);
        this.depth = float2;
        this.hue = float3;
        this.kind = int;
        this.travel = 2.0f * this.reach / 12.0;
        return;
    }
    
     float life() {
            // stack=2 locals=1 len=11
        if (this.kind != 1) goto L13;
        goto L20;
          L13:
          L20:
        return this.travel + 1.0199999809265137;
    }
    
     boolean alive(double double) {
            // stack=4 locals=3 len=13
        if (Double.compare(double - this.born, (double) this.life()) >= 0) goto L19;
        goto L20;
          L19:
          L20:
        return 0;
    }
    
     float extent() {
            // stack=2 locals=1 len=9
        if (this.kind != 1) goto L13;
        goto L17;
          L13:
          L17:
        return this.reach;
    }
    
     float front(float float) {
            // stack=5 locals=3 len=27
        if (this.kind != 1) goto L11;
        return 1.25;
          L11:
        f2 = java/lang/Math.clamp(float / this.travel, 0.0f, 1.0f);
        return this.reach * 1.0f - 1.0f - f2 * 1.0f - f2;
    }
    
     float arrival(float float) {
            // stack=5 locals=2 len=22
        if (Float.compare(float, this.reach) < 0) goto L12;
        return inf;
          L12:
        return this.travel * 1.0f - (float) java/lang/Math.sqrt((double) 1.0f - float / this.reach);
    }
    
     float amplitude(float float) {
            // stack=5 locals=3 len=44
        if (this.kind != 1) goto L24;
        return this.depth * 1.0f - dusk/wave/d.smoothstep(0.30000001192092896, 1.25, float);
          L24:
        if (Float.compare(float, this.reach) < 0) goto L35;
        return 0.0f;
          L35:
        f2 = float / this.reach;
        return this.depth * dusk/wave/d.smoothstep(0.3499999940395355, 1.4500000476837158, float) * (float) java/lang/Math.pow((double) 1.0f - f2 * f2, 1.2000000476837158);
    }
}
