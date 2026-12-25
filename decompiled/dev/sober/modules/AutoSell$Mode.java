// === dev/sober/modules/AutoSell$Mode   (dev/sober/modules/AutoSell$Mode.class)
final enum class AutoSell$Mode extends java/lang/Enum {
    static final enum AutoSell$Mode Sell;
    static final enum AutoSell$Mode Order;
    private static final /*syn*/ AutoSell$Mode[] $VALUES;
    
    static AutoSell$Mode[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/AutoSell$Mode;) dev/sober/modules/AutoSell$Mode.$VALUES.clone());
    }
    
    static AutoSell$Mode valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/AutoSell$Mode) java/lang/Enum.valueOf(class dev/sober/modules/AutoSell$Mode, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ AutoSell$Mode[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/modules/AutoSell$Mode[] */
        new array[0] = dev/sober/modules/AutoSell$Mode.Sell;
        new array[1] = dev/sober/modules/AutoSell$Mode.Order;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dev/sober/modules/AutoSell$Mode('Sell', 0);
        dev/sober/modules/AutoSell$Mode.Sell = new dev/sober/modules/AutoSell$Mode('Sell', 0);
        new dev/sober/modules/AutoSell$Mode('Order', 1);
        dev/sober/modules/AutoSell$Mode.Order = new dev/sober/modules/AutoSell$Mode('Order', 1);
        dev/sober/modules/AutoSell$Mode.$VALUES = dev/sober/modules/AutoSell$Mode.$values();
        return;
    }
}
