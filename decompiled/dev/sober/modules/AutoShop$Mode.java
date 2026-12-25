// === dev/sober/modules/AutoShop$Mode   (dev/sober/modules/AutoShop$Mode.class)
final enum class AutoShop$Mode extends java/lang/Enum {
    static final enum AutoShop$Mode Drop;
    static final enum AutoShop$Mode Order;
    private static final /*syn*/ AutoShop$Mode[] $VALUES;
    
    static AutoShop$Mode[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/AutoShop$Mode;) dev/sober/modules/AutoShop$Mode.$VALUES.clone());
    }
    
    static AutoShop$Mode valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/AutoShop$Mode) java/lang/Enum.valueOf(class dev/sober/modules/AutoShop$Mode, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ AutoShop$Mode[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/modules/AutoShop$Mode[] */
        new array[0] = dev/sober/modules/AutoShop$Mode.Drop;
        new array[1] = dev/sober/modules/AutoShop$Mode.Order;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dev/sober/modules/AutoShop$Mode('Drop', 0);
        dev/sober/modules/AutoShop$Mode.Drop = new dev/sober/modules/AutoShop$Mode('Drop', 0);
        new dev/sober/modules/AutoShop$Mode('Order', 1);
        dev/sober/modules/AutoShop$Mode.Order = new dev/sober/modules/AutoShop$Mode('Order', 1);
        dev/sober/modules/AutoShop$Mode.$VALUES = dev/sober/modules/AutoShop$Mode.$values();
        return;
    }
}
