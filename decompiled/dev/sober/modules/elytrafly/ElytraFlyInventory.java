// === dev/sober/modules/elytrafly/ElytraFlyInventory   (dev/sober/modules/elytrafly/ElytraFlyInventory.class)
final class ElytraFlyInventory extends java/lang/Object {
    static final int OFFHAND;
    private static final int CHEST_ARMOR_ID;
    private static int previousSlot;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static int find(Predicate predicate) {
            // stack=4 locals=2 len=16
        o1 = net/minecraft/class_310.method_1551().field_1724;
        if (o1 != null) goto L15;
        goto L29;
          L15:
          L29:
        return dev/sober/modules/elytrafly/ElytraFlyInventory.find(predicate, 0, o1.method_31548().method_5439() - 1);
    }
    
    static int find(Predicate predicate, int int, int int2) {
            // stack=3 locals=6 len=27
        o3 = net/minecraft/class_310.method_1551().field_1724;
        if (o3 != null) goto L13;
        return 1;
          L13:
        o4 = o3.method_31548();
        i5 = int;
          L22:
        if (i5 > int2) goto L53;
        if (predicate.test(o4.method_5438(i5)) == 0) goto L47;
        return i5;
          L47:
        i5 += 1;
        goto L22;
          L53:
        return 1;
    }
    
    static int findInHotbar(Predicate predicate) {
            // stack=3 locals=2 len=28
        o1 = net/minecraft/class_310.method_1551().field_1724;
        if (o1 != null) goto L13;
        return 1;
          L13:
        if (predicate.test(o1.method_6079()) == 0) goto L29;
        return 40;
          L29:
        if (predicate.test(o1.method_6047()) == 0) goto L52;
        goto L59;
          L52:
          L59:
        return dev/sober/modules/elytrafly/ElytraFlyInventory.find(predicate, 0, 8);
    }
    
    static boolean isHotbar(int int) {
            // stack=2 locals=1 len=9
        if (int < 0) goto L14;
        if (int > 8) goto L14;
        goto L15;
          L14:
          L15:
        return 0;
    }
    
    static void moveToHotbar(int int, int int2) {
            // stack=4 locals=3 len=14
        o2 = net/minecraft/class_310.method_1551().field_1724;
        if (o2 == null) goto L25;
        dev/sober/modules/elytrafly/ElytraFlyInventory.move(o2, dev/sober/modules/elytrafly/ElytraFlyInventory.indexToId(o2, int), dev/sober/modules/elytrafly/ElytraFlyInventory.indexToId(o2, int2));
          L25:
        return;
    }
    
    static void moveToChest(int int) {
            // stack=4 locals=3 len=19
        o1 = net/minecraft/class_310.method_1551().field_1724;
        if (o1 == null) goto L33;
        i2 = dev/sober/modules/elytrafly/ElytraFlyInventory.indexToId(o1, int);
        if (i2 != 1) goto L28;
        goto L30;
          L28:
          L30:
        dev/sober/modules/elytrafly/ElytraFlyInventory.move(i2, 1, 6);
          L33:
        return;
    }
    
    private static void move(class_746 class_746, int int, int int2) {
            // stack=6 locals=6 len=49
        o3 = net/minecraft/class_310.method_1551().field_1761;
        if (o3 == null) goto L98;
        if (int == 1) goto L98;
        if (int2 == 1) goto L98;
        o4 = class_746.field_7512;
        i5 = o4.method_34255().method_7960();
        o3.method_2906(o4.field_7763, int, 0, net/minecraft/class_1713.field_7790, class_746);
        o3.method_2906(o4.field_7763, int2, 0, net/minecraft/class_1713.field_7790, class_746);
        if (i5 == 0) goto L98;
        if (o4.method_34255().method_7960() != 0) goto L98;
        o3.method_2906(o4.field_7763, int, 0, net/minecraft/class_1713.field_7790, class_746);
          L98:
        return;
    }
    
    private static int indexToId(class_746 class_746, int int) {
            // stack=3 locals=2 len=43
        if (class_746.field_7512 == class_746.field_7498) goto L13;
        return 1;
          L13:
        if (int < 0) goto L28;
        if (int > 8) goto L28;
        return 36 + int;
          L28:
        if (int < 9) goto L42;
        if (int >= 36) goto L42;
        return int;
          L42:
        if (int < 36) goto L62;
        if (int > 39) goto L62;
        return 8 - int - 36;
          L62:
        if (int != 40) goto L73;
        goto L74;
          L73:
          L74:
        return 1;
    }
    
    static boolean swap(int int, boolean boolean) {
            // stack=2 locals=4 len=48
        if (int != 40) goto L8;
        return 1;
          L8:
        if (int < 0) goto L94;
        if (int > 8) goto L94;
        o2 = net/minecraft/class_310.method_1551();
        o3 = o2.field_1724;
        if (o3 == null) goto L92;
        if (o2.field_1761 == null) goto L92;
        if (boolean == 0) goto L62;
        if (dev/sober/modules/elytrafly/ElytraFlyInventory.previousSlot != 1) goto L62;
        dev/sober/modules/elytrafly/ElytraFlyInventory.previousSlot = o3.method_31548().method_67532();
        goto L70;
          L62:
        if (boolean != 0) goto L70;
        dev/sober/modules/elytrafly/ElytraFlyInventory.previousSlot = 1;
          L70:
        o3.method_31548().method_61496(int);
        ((dev/sober/mixin/InteractionManagerAccessor) o2.field_1761).sober$elytraFlySyncSelected();
        return 1;
          L92:
        return 0;
          L94:
        return 0;
    }
    
    static boolean swapBack() {
            // stack=2 locals=1 len=13
        if (dev/sober/modules/elytrafly/ElytraFlyInventory.previousSlot != 1) goto L9;
        return 0;
          L9:
        i0 = dev/sober/modules/elytrafly/ElytraFlyInventory.swap(dev/sober/modules/elytrafly/ElytraFlyInventory.previousSlot, 0);
        dev/sober/modules/elytrafly/ElytraFlyInventory.previousSlot = 1;
        return i0;
    }
    
    static void chestSwap() {
            // stack=2 locals=3 len=39
        o0 = net/minecraft/class_310.method_1551().field_1724;
        if (o0 == null) goto L86;
        o1 = o0.method_6118(net/minecraft/class_1304.field_6174);
        o2 = ((net/minecraft/class_10192) o1.method_58694(net/minecraft/class_9334.field_54196));
        if (o1.method_57826(net/minecraft/class_9334.field_54197) == 0) goto L48;
        dev/sober/modules/elytrafly/ElytraFlyInventory.equipChestplate(o0);
        goto L86;
          L48:
        if (o2 == null) goto L75;
        if (o2.comp_3174().method_5927() != net/minecraft/class_1304.field_6174.method_5927()) goto L75;
        dev/sober/modules/elytrafly/ElytraFlyInventory.equipElytra(o0);
        goto L86;
          L75:
        if (dev/sober/modules/elytrafly/ElytraFlyInventory.equipChestplate(o0) != 0) goto L86;
        dev/sober/modules/elytrafly/ElytraFlyInventory.equipElytra(o0);
          L86:
        return;
    }
    
    private static boolean equipChestplate(class_746 class_746) {
            // stack=2 locals=5 len=45
        o1 = class_746.method_31548().method_67533();
        i2 = 1;
        i3 = 0;
          L12:
        if (i3 >= o1.size()) goto L65;
        o4 = ((net/minecraft/class_1799) o1.get(i3)).method_7909();
        if (o4 != net/minecraft/class_1802.field_8058) goto L46;
        i2 = i3;
        goto L59;
          L46:
        if (o4 != net/minecraft/class_1802.field_22028) goto L59;
        i2 = i3;
        goto L65;
          L59:
        i3 += 1;
        goto L12;
          L65:
        if (i2 == 1) goto L75;
        dev/sober/modules/elytrafly/ElytraFlyInventory.equip(class_746, i2);
          L75:
        if (i2 == 1) goto L84;
        goto L85;
          L84:
          L85:
        return 0;
    }
    
    private static void equipElytra(class_746 class_746) {
            // stack=2 locals=3 len=24
        o1 = class_746.method_31548().method_67533();
        i2 = 0;
          L10:
        if (i2 >= o1.size()) goto L49;
        if (((net/minecraft/class_1799) o1.get(i2)).method_57826(net/minecraft/class_9334.field_54197) == 0) goto L43;
        dev/sober/modules/elytrafly/ElytraFlyInventory.equip(class_746, i2);
        goto L49;
          L43:
        i2 += 1;
        goto L10;
          L49:
        return;
    }
    
    private static void equip(class_746 class_746, int int) {
            // stack=4 locals=2 len=15
        if (dev/sober/modules/elytrafly/ElytraFlyInventory.indexToId(class_746, int) == 1) goto L28;
        dev/sober/modules/elytrafly/ElytraFlyInventory.moveToChest(int);
        new net/minecraft/class_2815(0);
        class_746.field_3944.method_52787(new net/minecraft/class_2815(0));
          L28:
        return;
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=3
        dev/sober/modules/elytrafly/ElytraFlyInventory.previousSlot = 1;
        return;
    }
}
