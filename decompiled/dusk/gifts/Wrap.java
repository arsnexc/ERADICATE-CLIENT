// === dusk/gifts/Wrap   (dusk/gifts/Wrap.class)
final class Wrap extends java/lang/Object {
     int torn;
    private double oldX;
    private double oldY;
    private boolean inside;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
     int progress() {
            // stack=1 locals=1 len=4
        return java/lang/Integer.bitCount(this.torn);
    }
    
     void move(double double, double double2) {
            // stack=6 locals=8 len=81
        if (Double.compare(java/lang/Math.abs(double), 46.0) > 0) goto L22;
        if (Double.compare(java/lang/Math.abs(double2), 39.0) <= 0) goto L28;
          L22:
        this.inside = 0;
        return;
          L28:
        if (this.inside == 0) goto L138;
        if (Double.compare(java/lang/Math.hypot(double - this.oldX, double2 - this.oldY), 0.15) <= 0) goto L138;
        i5 = java/lang/Math.clamp((long) (int) this.oldX + 40.0 / 5.0, 0, 15);
        i6 = java/lang/Math.clamp((long) (int) double + 40.0 / 5.0, 0, 15);
        i7 = java/lang/Math.min(i5, i6);
          L107:
        if (i7 > java/lang/Math.max(i5, i6)) goto L138;
        this.torn = this.torn | 1 << i7;
        i7 += 1;
        goto L107;
          L138:
        this.oldX = double;
        this.oldY = double2;
        this.inside = 1;
        return;
    }
}
