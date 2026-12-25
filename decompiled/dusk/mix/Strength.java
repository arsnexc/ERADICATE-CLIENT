// === dusk/mix/Strength   (dusk/mix/Strength.class)
abstract class Strength extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private double amount(double double) {
            // stack=4 locals=3 len=16
        if (dusk/Dusk.mode(0) >= 0) goto L11;
        goto L31;
          L11:
        if (dusk/Dusk.mode(0) != 2) goto L23;
        goto L31;
          L23:
          L31:
        return (double) dusk/Dusk.strength / 100.0;
    }
}
