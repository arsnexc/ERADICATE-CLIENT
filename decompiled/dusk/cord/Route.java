// === dusk/cord/Route   (dusk/cord/Route.class)
final class Route extends java/lang/Object {
    static final double STEP;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static double first(double double) {
            // stack=6 locals=2 len=11
        return 25.0 * java/lang/Math.floor(java/lang/Math.max(0.0, double) / 25.0) + 1.0;
    }
    
    static double fade(double double) {
            // stack=8 locals=4 len=19
        d2 = java/lang/Math.clamp(double - 1.0 / 6.0, 0.0, 1.0);
        return d2 * d2 * 3.0 - 2.0 * d2;
    }
    
    static boolean touches(double double, double double2, double double3, double double4, double double5, double double6, double double7) {
            // stack=6 locals=22 len=107
        d14 = 0.0;
        d16 = 1.0;
        if (Double.compare(java/lang/Math.abs(double5), 1e-09) >= 0) goto L39;
        if (Double.compare(double2, -1.0) < 0) goto L37;
        if (Double.compare(double2, double7 + 0.5) <= 0) goto L100;
          L37:
        return 0;
          L39:
        d18 = -1.0 - double2 / double5;
        d20 = double7 + 0.5 - double2 / double5;
        d14 = java/lang/Math.max(d14, java/lang/Math.min(d18, d20));
        d16 = java/lang/Math.min(d16, java/lang/Math.max(d18, d20));
        if (Double.compare(d14, d16) <= 0) goto L100;
        return 0;
          L100:
        d18 = double4 * double4 + double6 * double6;
        if (Double.compare(d18, 1e-12) >= 0) goto L127;
        goto L148;
          L127:
          L148:
        d20 = java/lang/Math.clamp((-double * double4 + double3 * double6) / d18, d14, d16);
        double = double + double4 * d20;
        double3 = double3 + double6 * d20;
        if (Double.compare(double * double + double3 * double3, 1.0) > 0) goto L186;
        goto L187;
          L186:
          L187:
        return 0;
    }
}
