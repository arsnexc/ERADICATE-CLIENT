// === dev/sober/combat/InventoryUtils   (dev/sober/combat/InventoryUtils.class)
final class InventoryUtils extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void selectHotbarSlot(int int) {
            // stack=2 locals=2 len=20
        o1 = net/minecraft/class_310.method_1551();
        if (int < 0) goto L44;
        if (int >= 9) goto L44;
        if (o1.field_1724 == null) goto L44;
        o1.field_1724.method_31548().method_61496(int);
        ((dev/sober/combat/mix/Sync) o1.field_1761).sober$sync();
          L44:
        return;
    }
    
    static boolean selectHotbarItem(class_1792 class_1792) {
            // stack=1 locals=1 len=4
        return dev/sober/combat/InventoryUtils.choose([lambda: test(class_1792)]);
    }
    
    static boolean selectItem(Object[] objectArr) {
            // stack=1 locals=1 len=4
        return dev/sober/combat/InventoryUtils.choose([lambda: test(objectArr)]);
    }
    
    static boolean selectStack(Object[] objectArr) {
            // stack=2 locals=1 len=6
        return dev/sober/combat/InventoryUtils.choose(((java/util/function/Predicate) objectArr[0]));
    }
    
    static boolean choose(Predicate predicate) {
            // stack=3 locals=3 len=23
        o1 = net/minecraft/class_310.method_1551().field_1724.method_31548();
        i2 = 0;
          L12:
        if (i2 >= 9) goto L44;
        if (predicate.test(o1.method_5438(i2)) == 0) goto L38;
        dev/sober/combat/InventoryUtils.selectHotbarSlot(i2);
        return 1;
          L38:
        i2 += 1;
        goto L12;
          L44:
        return 0;
    }
    
    private static /*syn*/ boolean lambda$selectItem$1(Object[] objectArr, class_1799 class_1799) {
            // stack=2 locals=2 len=8
        return ((java/util/function/Predicate) objectArr[0]).test(class_1799.method_7909());
    }
    
    private static /*syn*/ boolean lambda$selectHotbarItem$0(class_1792 class_1792, class_1799 class_1799) {
            // stack=2 locals=2 len=4
        return class_1799.method_31574(class_1792);
    }
}
