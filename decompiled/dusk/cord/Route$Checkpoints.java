// === dusk/cord/Route$Checkpoints   (dusk/cord/Route$Checkpoints.class)
final class Route$Checkpoints extends java/lang/Object {
    private int passed;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
     void reset() {
            // stack=2 locals=1 len=4
        this.passed = 0;
        return;
    }
    
     boolean cross(double double, double double2, int int) {
            // stack=5 locals=9 len=43
        i6 = (int) java/lang/Math.ceil(double2 - 3.0 / 25.0) - 1;
        i7 = java/lang/Math.min(i6, (int) java/lang/Math.floor(double / 25.0));
        if (i7 > this.passed) goto L44;
        return 0;
          L44:
        if (int <= 0) goto L68;
        if (i7 / int <= this.passed / int) goto L68;
        goto L69;
          L68:
          L69:
        i8 = 0;
        this.passed = i7;
        return i8;
    }
}
