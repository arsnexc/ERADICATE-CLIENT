// === dusk/mix/Speed   (dusk/mix/Speed.class)
abstract class Speed extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static double rate(Double double) {
            // stack=4 locals=1 len=11
        if (dusk/LiveGlint.mode(0) >= 0) goto L14;
        goto L22;
          L14:
          L22:
        return (double) dusk/Dusk.speed / 100.0;
    }
}
