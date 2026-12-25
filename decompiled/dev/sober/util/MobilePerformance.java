// === dev/sober/util/MobilePerformance   (dev/sober/util/MobilePerformance.class)
final class MobilePerformance extends java/lang/Object {
    private static final boolean ANDROID;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean isAndroid() {
            // stack=1 locals=0 len=2
        return 0;
    }
    
    static boolean active() {
            // stack=1 locals=0 len=2
        return 0;
    }
    
    static int segments(int int, int int2) {
            // stack=2 locals=2 len=4
        return dev/sober/util/MobilePerformance.reduce(int, int2);
    }
    
    static int particles(int int, int int2) {
            // stack=2 locals=2 len=4
        return dev/sober/util/MobilePerformance.reduce(int, int2);
    }
    
    static int trailSamples(int int, int int2) {
            // stack=2 locals=2 len=4
        return dev/sober/util/MobilePerformance.reduce(int, int2);
    }
    
    static int uiSegments(int int, float float) {
            // stack=8 locals=5 len=53
        if (dev/sober/util/MobilePerformance.active() == 0) goto L90;
        if (int <= 12) goto L90;
        if (java/lang/Float.isFinite(float) == 0) goto L90;
        if (Float.compare(float, 0.0f) <= 0) goto L90;
        d2 = java/lang/Math.acos(java/lang/Math.max(-1.0, 1.0 - 0.35 / (double) float));
        if (Double.compare(d2, 0.0) > 0) goto L51;
        return int;
          L51:
        i4 = (int) java/lang/Math.ceil(3.141592653589793 / d2);
        if (i4 < int) goto L72;
        goto L89;
          L72:
          L89:
        return java/lang/Math.min(int, java/lang/Math.max(12, i4 + 3 / 4 * 4));
          L90:
        return int;
    }
    
    private static int reduce(int int, int int2) {
            // stack=5 locals=2 len=18
        if (dev/sober/util/MobilePerformance.active() == 0) goto L28;
        if (int <= 0) goto L28;
        goto L29;
          L28:
          L29:
        return int;
    }
}
