// === dev/sober/combat/ItemUtils   (dev/sober/combat/ItemUtils.class)
final class ItemUtils extends java/lang/Object {
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static class_9304 enchantments(class_1799 class_1799) {
            // stack=2 locals=1 len=12
        if (class_1799.method_31574(net/minecraft/class_1802.field_8598) == 0) goto L23;
        goto L27;
          L23:
          L27:
        return class_1799.method_58657();
    }
    
    static boolean hasEnchantment(class_1799 class_1799, class_5321 class_5321) {
            // stack=2 locals=5 len=34
        if (class_1799.method_7960() == 0) goto L9;
        return 0;
          L9:
        o2 = dev/sober/combat/ItemUtils.enchantments(class_1799);
        if (o2 != null) goto L20;
        return 0;
          L20:
        o3 = o2.method_57539().iterator();
          L30:
        if (o3.hasNext() == 0) goto L74;
        o4 = ((it/unimi/dsi/fastutil/objects/Object2IntMap$Entry) o3.next());
        if (((net/minecraft/class_6880) o4.getKey()).method_40225(class_5321) == 0) goto L71;
        return 1;
          L71:
        goto L30;
          L74:
        return 0;
    }
    
    static boolean hasExactEnchantmentLevel(class_1799 class_1799, class_5321 class_5321, int int) {
            // stack=2 locals=6 len=38
        if (class_1799.method_7960() == 0) goto L9;
        return 0;
          L9:
        o3 = dev/sober/combat/ItemUtils.enchantments(class_1799);
        if (o3 != null) goto L20;
        return 0;
          L20:
        o4 = o3.method_57539().iterator();
          L31:
        if (o4.hasNext() == 0) goto L88;
        o5 = ((it/unimi/dsi/fastutil/objects/Object2IntMap$Entry) o4.next());
        if (((net/minecraft/class_6880) o5.getKey()).method_40225(class_5321) == 0) goto L85;
        if (o5.getIntValue() != int) goto L85;
        return 1;
          L85:
        goto L31;
          L88:
        return 0;
    }
    
    static void copyEnchantments(class_1799 class_1799, Object2IntMap object2IntMap) {
            // stack=3 locals=5 len=32
        object2IntMap.clear();
        if (class_1799.method_7960() == 0) goto L14;
        return;
          L14:
        o2 = dev/sober/combat/ItemUtils.enchantments(class_1799);
        if (o2 == null) goto L80;
        o3 = o2.method_57539().iterator();
          L33:
        if (o3.hasNext() == 0) goto L80;
        o4 = ((it/unimi/dsi/fastutil/objects/Object2IntMap$Entry) o3.next());
        object2IntMap.put(((net/minecraft/class_6880) o4.getKey()), o4.getIntValue());
        goto L33;
          L80:
        return;
    }
    
    static boolean isChestArmor(class_1792 class_1792) {
            // stack=2 locals=2 len=19
        o1 = ((net/minecraft/class_10192) class_1792.method_7854().method_58694(net/minecraft/class_9334.field_54196));
        if (o1 == null) goto L39;
        if (o1.comp_3174() != net/minecraft/class_1304.field_6174) goto L39;
        if (class_1792 == net/minecraft/class_1802.field_8833) goto L39;
        goto L40;
          L39:
          L40:
        return 0;
    }
}
