// === dev/sober/gui/Drift   (dev/sober/gui/Drift.class)
final class Drift extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static int cols(int int) {
            // stack=2 locals=1 len=7
        if (int < 300) goto L11;
        goto L12;
          L11:
          L12:
        return 1;
    }
    
    static int rows(int int, int int2) {
            // stack=2 locals=3 len=11
        i2 = dev/sober/gui/Drift.cols(int2);
        return int + i2 - 1 / i2;
    }
    
    static int row(int int, int int2) {
            // stack=2 locals=2 len=5
        return int / dev/sober/gui/Drift.cols(int2);
    }
    
    static int left(int int, int int2, int int3) {
            // stack=4 locals=3 len=12
        return int + int2 % dev/sober/gui/Drift.cols(int3) * int3 / dev/sober/gui/Drift.cols(int3);
    }
    
    static int width(int int) {
            // stack=2 locals=1 len=5
        return int / dev/sober/gui/Drift.cols(int);
    }
    
    static boolean hover(boolean boolean, int int, int int2, int int3, int int4) {
            // stack=4 locals=5 len=21
        if (boolean == 0) goto L36;
        if (int < dev/sober/gui/Drift.left(int3, int2, int4)) goto L36;
        if (int >= dev/sober/gui/Drift.left(int3, int2, int4) + dev/sober/gui/Drift.width(int4)) goto L36;
        goto L37;
          L36:
          L37:
        return 0;
    }
    
    static float drift(float float, double double, int int, int int2) {
            // stack=11 locals=5 len=29
        if (int2 != 0) goto L23;
        goto L48;
          L23:
          L48:
        return (double) int + (float) 0.012 * java/lang/Math.sin(double * 0.61) * 0.015 * java/lang/Math.sin(double * 0.94) + 0.003 * java/lang/Math.sin(double * 1.88);
    }
    
    static int mono(int int) {
            // stack=3 locals=2 len=30
        i1 = int >> 16 & 255 * 3 + int >> 8 & 255 * 6 + int & 255 / 10;
        return int & -16777216 | i1 * 65793;
    }
}
