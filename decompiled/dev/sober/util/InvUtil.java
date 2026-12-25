// === dev/sober/util/InvUtil   (dev/sober/util/InvUtil.class)
final class InvUtil extends java/lang/Object {
    private static final class_310 mc;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static int count(class_1792 class_1792) {
            // stack=2 locals=4 len=31
        if (dev/sober/util/InvUtil.mc.field_1724 != null) goto L11;
        return 0;
          L11:
        i1 = 0;
        i2 = 0;
          L15:
        if (i2 >= 36) goto L56;
        o3 = dev/sober/util/InvUtil.mc.field_1724.method_31548().method_5438(i2);
        if (o3.method_31574(class_1792) == 0) goto L50;
        i1 = i1 + o3.method_7947();
          L50:
        i2 += 1;
        goto L15;
          L56:
        return i1;
    }
    
    static boolean has(class_1792 class_1792) {
            // stack=3 locals=1 len=10
        if (dev/sober/util/InvUtil.find(class_1792, 0, 35) == 1) goto L15;
        goto L16;
          L15:
          L16:
        return 0;
    }
    
    static int findHotbar(class_1792 class_1792) {
            // stack=3 locals=1 len=5
        return dev/sober/util/InvUtil.find(class_1792, 0, 8);
    }
    
    static int findMain(class_1792 class_1792) {
            // stack=3 locals=1 len=5
        return dev/sober/util/InvUtil.find(class_1792, 9, 35);
    }
    
    private static int find(class_1792 class_1792, int int, int int2) {
            // stack=2 locals=4 len=24
        if (dev/sober/util/InvUtil.mc.field_1724 != null) goto L11;
        return 1;
          L11:
        i3 = int;
          L13:
        if (i3 > int2) goto L46;
        if (dev/sober/util/InvUtil.mc.field_1724.method_31548().method_5438(i3).method_31574(class_1792) == 0) goto L40;
        return i3;
          L40:
        i3 += 1;
        goto L13;
          L46:
        return 1;
    }
    
    static void select(int int) {
            // stack=2 locals=1 len=9
        if (dev/sober/util/InvUtil.mc.field_1724 == null) goto L22;
        dev/sober/util/InvUtil.mc.field_1724.method_31548().method_61496(int);
          L22:
        return;
    }
    
    static void moveToHotbar(int int, int int2) {
            // stack=6 locals=3 len=28
        if (dev/sober/util/InvUtil.mc.field_1724 == null) goto L65;
        if (dev/sober/util/InvUtil.mc.field_1761 == null) goto L65;
        if (int >= 9) goto L31;
        goto L32;
          L31:
          L32:
        i2 = int;
        dev/sober/util/InvUtil.mc.field_1761.method_2906(dev/sober/util/InvUtil.mc.field_1724.field_7498.field_7763, i2, int2, net/minecraft/class_1713.field_7791, dev/sober/util/InvUtil.mc.field_1724);
          L65:
        return;
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=3
        dev/sober/util/InvUtil.mc = net/minecraft/class_310.method_1551();
        return;
    }
}
