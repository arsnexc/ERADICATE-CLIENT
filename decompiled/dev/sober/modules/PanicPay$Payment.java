// === dev/sober/modules/PanicPay$Payment   (dev/sober/modules/PanicPay$Payment.class)
final enum class PanicPay$Payment extends java/lang/Enum {
    static final enum PanicPay$Payment PAID;
    static final enum PanicPay$Payment POOR;
    static final enum PanicPay$Payment RETRY;
    static final enum PanicPay$Payment FAILED;
    private static final /*syn*/ PanicPay$Payment[] $VALUES;
    
    static PanicPay$Payment[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/PanicPay$Payment;) dev/sober/modules/PanicPay$Payment.$VALUES.clone());
    }
    
    static PanicPay$Payment valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/PanicPay$Payment) java/lang/Enum.valueOf(class dev/sober/modules/PanicPay$Payment, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ PanicPay$Payment[] $values() {
            // stack=4 locals=0 len=19
        /* new dev/sober/modules/PanicPay$Payment[] */
        new array[0] = dev/sober/modules/PanicPay$Payment.PAID;
        new array[1] = dev/sober/modules/PanicPay$Payment.POOR;
        new array[2] = dev/sober/modules/PanicPay$Payment.RETRY;
        new array[3] = dev/sober/modules/PanicPay$Payment.FAILED;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=27
        new dev/sober/modules/PanicPay$Payment('PAID', 0);
        dev/sober/modules/PanicPay$Payment.PAID = new dev/sober/modules/PanicPay$Payment('PAID', 0);
        new dev/sober/modules/PanicPay$Payment('POOR', 1);
        dev/sober/modules/PanicPay$Payment.POOR = new dev/sober/modules/PanicPay$Payment('POOR', 1);
        new dev/sober/modules/PanicPay$Payment('RETRY', 2);
        dev/sober/modules/PanicPay$Payment.RETRY = new dev/sober/modules/PanicPay$Payment('RETRY', 2);
        new dev/sober/modules/PanicPay$Payment('FAILED', 3);
        dev/sober/modules/PanicPay$Payment.FAILED = new dev/sober/modules/PanicPay$Payment('FAILED', 3);
        dev/sober/modules/PanicPay$Payment.$VALUES = dev/sober/modules/PanicPay$Payment.$values();
        return;
    }
}
