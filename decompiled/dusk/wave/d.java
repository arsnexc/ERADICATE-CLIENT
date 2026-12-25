// === dusk/wave/d   (dusk/wave/d.class)
final class d extends java/lang/Object {
    static final int LANDING;
    static final int STEP;
    static final int BLAST;
    static final float MAX_RISE;
    static final float MAX_SINK;
    static final float FRONT_SPEED;
    static final float PERIOD;
    static final float DAMPING;
    static final float CALM;
    static final float FULL;
    static final float STEP_REACH;
    static final float STEP_PRESS;
    static final float STEP_RELEASE;
    static final float LEVEL_NEAR;
    static final float LEVEL_FAR;
    static final float GLOW_TIME;
    private static final float TAU;
    private static final float STEP_PEAK;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static float level(double double) {
            // stack=5 locals=2 len=9
        return 1.0f - dusk/wave/d.smoothstep(0.6000000238418579, 2.0999999046325684, (float) java/lang/Math.abs(double));
    }
    
    static float sink(d$h dh, double double, double double2, double double3, double double4) {
            // stack=5 locals=13 len=61
        f9 = (float) double4 - dh.born;
        if (Float.compare(f9, 0.0f) > 0) goto L19;
        return 0.0f;
          L19:
        f10 = dusk/wave/d.distance(dh, double, double2);
        f11 = dh.amplitude(f10);
        if (Float.compare(f11, 0.0f) > 0) goto L44;
        return 0.0f;
          L44:
        f11 = f11 * dusk/wave/d.level(double3 - dh.floor);
        if (dh.kind != 1) goto L76;
        return f11 * dusk/wave/d.press(f9);
          L76:
        f12 = f9 - dh.arrival(f10);
        if (Float.compare(f12, 0.0f) > 0) goto L98;
        goto L106;
          L98:
          L106:
        return f11 * dusk/wave/d.swing(f12);
    }
    
    static float shine(d$h dh, double double, double double2, double double3, double double4) {
            // stack=5 locals=14 len=77
        f9 = (float) double4 - dh.born;
        if (Float.compare(f9, 0.0f) > 0) goto L19;
        return 0.0f;
          L19:
        f10 = dusk/wave/d.distance(dh, double, double2);
        f11 = dh.amplitude(f10);
        if (Float.compare(f11, 0.0f) > 0) goto L44;
        return 0.0f;
          L44:
        f12 = java/lang/Math.min(f11 / 0.11999999731779099, 1.0f) * dusk/wave/d.level(double3 - dh.floor);
        if (dh.kind != 1) goto L86;
        return f12 * 0.5 * dusk/wave/d.press(f9);
          L86:
        f13 = f9 - dh.arrival(f10);
        if (Float.compare(f13, 0.0f) > 0) goto L106;
        return 0.0f;
          L106:
        return f12 * dusk/wave/d.smoothstep(0.0f, 0.03500000014901161, f13) * (float) java/lang/Math.exp((double) (-f13) / 0.4000000059604645);
    }
    
    static float swing(float float) {
            // stack=4 locals=1 len=16
        return (float) java/lang/Math.sin((double) 6.2831854820251465 * float / 0.4000000059604645) * java/lang/Math.exp((double) (-float) / 0.17000000178813934);
    }
    
    static float press(float float) {
            // stack=4 locals=1 len=19
        return (float) 1.0 - java/lang/Math.exp((double) (-float) / 0.04500000178813934) * java/lang/Math.exp((double) (-float) / 0.25999999046325684) / dusk/wave/d.STEP_PEAK;
    }
    
    private static float pressPeak() {
            // stack=6 locals=6 len=28
        d0 = 0.04500000178813934;
        d2 = 0.25999999046325684;
        d4 = d0 * java/lang/Math.log(d0 + d2 / d0);
        return (float) 1.0 - java/lang/Math.exp((-d4) / d0) * java/lang/Math.exp((-d4) / d2);
    }
    
    static float turn(d$h dh, double double, double double2) {
            // stack=6 locals=9 len=24
        d5 = java/lang/Math.atan2(double2 - dh.z, double - dh.x) / 6.2831854820251465;
        d7 = d5 + (double) dh.hue;
        return (float) d7 - java/lang/Math.floor(d7);
    }
    
    static float distance(d$h dh, double double, double double2) {
            // stack=6 locals=9 len=20
        d5 = double - dh.x;
        d7 = double2 - dh.z;
        return (float) java/lang/Math.sqrt(d5 * d5 + d7 * d7);
    }
    
    static float smoothstep(float float, float float2, float float3) {
            // stack=4 locals=4 len=21
        f3 = java/lang/Math.clamp(float3 - float / float2 - float, 0.0f, 1.0f);
        return f3 * f3 * 3.0 - 2.0f * f3;
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=3
        dusk/wave/d.STEP_PEAK = dusk/wave/d.pressPeak();
        return;
    }
}
