// === dev/sober/modules/CombatItems   (dev/sober/modules/CombatItems.class)
final class CombatItems extends java/lang/Object {
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean isWeapon(class_1799 class_1799) {
            // stack=2 locals=1 len=20
        if (class_1799.method_31573(net/minecraft/class_3489.field_42611) != 0) goto L40;
        if (class_1799.method_31573(net/minecraft/class_3489.field_42612) != 0) goto L40;
        if (class_1799.method_31574(net/minecraft/class_1802.field_49814) != 0) goto L40;
        if (class_1799.method_31574(net/minecraft/class_1802.field_8547) == 0) goto L44;
          L40:
        goto L45;
          L44:
          L45:
        return 0;
    }
    
    static int hotbarSlot(Predicate predicate) {
            // stack=3 locals=3 len=26
        o1 = net/minecraft/class_310.method_1551();
        if (o1.field_1724 != null) goto L13;
        return 1;
          L13:
        i2 = 0;
          L15:
        if (i2 >= 9) goto L49;
        if (predicate.test(o1.field_1724.method_31548().method_5438(i2)) == 0) goto L43;
        return i2;
          L43:
        i2 += 1;
        goto L15;
          L49:
        return 1;
    }
}
