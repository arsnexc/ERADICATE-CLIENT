// === dev/sober/modules/AutoShop   (dev/sober/modules/AutoShop.class)
 class AutoShop extends dev/sober/module/Module {
    private static final Map SHOP_SLOTS;
    private final Setting item;
    private final Setting mode;
    private final Setting amount;
    private final Setting delay;
    private final Setting dropDelay;
    private int wait;
    private int bought;
    private boolean buying;
    private boolean emptying;
    private int categorySyncId;
    private int orderSyncId;
    
     void <init>() {
            // stack=9 locals=1 len=76
        super('Auto Shop', 'Automatically buys the chosen item from /shop.', dev/sober/module/Category.DONUT);
        java/util/Objects.requireNonNull(dev/sober/modules/AutoShop.SHOP_SLOTS);
        new dev/sober/setting/ItemSetting('Item', 'Item to buy from /shop (item id, e.g. ender_pearl).', net/minecraft/class_1802.field_8545, [lambda: test(dev/sober/modules/AutoShop.SHOP_SLOTS)]);
        this.item = this.add(new dev/sober/setting/ItemSetting('Item', 'Item to buy from /shop (item id, e.g. ender_pearl).', net/minecraft/class_1802.field_8545, [lambda: test(dev/sober/modules/AutoShop.SHOP_SLOTS)]));
        new dev/sober/setting/EnumSetting('Mode', 'Drop: throw the bought items. Order: deliver them to the best paying /order.', dev/sober/modules/AutoShop$Mode.Drop);
        this.mode = this.add(new dev/sober/setting/EnumSetting('Mode', 'Drop: throw the bought items. Order: deliver them to the best paying /order.', dev/sober/modules/AutoShop$Mode.Drop));
        new dev/sober/setting/IntSetting('Amount', 'Stacks of 64 to buy before emptying the inventory.', 36, 1, 36);
        this.amount = this.add(new dev/sober/setting/IntSetting('Amount', 'Stacks of 64 to buy before emptying the inventory.', 36, 1, 36));
        new dev/sober/setting/IntSetting('Delay', 'Ticks between actions.', 2, 0, 20);
        this.delay = this.add(new dev/sober/setting/IntSetting('Delay', 'Ticks between actions.', 2, 0, 20));
        new dev/sober/setting/IntSetting('Drop Delay', 'Ticks between dropped stacks.', 1, 0, 20);
        this.dropDelay = this.add(new dev/sober/setting/IntSetting('Drop Delay', 'Ticks between dropped stacks.', 1, 0, 20)).visible([lambda: getAsBoolean(this)]);
        this.categorySyncId = 1;
        this.orderSyncId = 1;
        return;
    }
    
     void onEnable() {
            // stack=2 locals=1 len=19
        this.wait = 0;
        this.bought = 0;
        this.buying = 0;
        this.emptying = 0;
        this.categorySyncId = 1;
        this.orderSyncId = 1;
        return;
    }
    
     void onTick() {
            // stack=4 locals=4 len=187
        if (this.wait <= 0) goto L20;
        this.wait = this.wait - 1;
        goto L401;
          L20:
        o1 = (([I) dev/sober/modules/AutoShop.SHOP_SLOTS.get(this.item.get()));
        if (o1 == null) goto L401;
        if (this.emptying == 0) goto L77;
        if (this.mode.get() != dev/sober/modules/AutoShop$Mode.Drop) goto L70;
        this.dropItems();
        goto L401;
          L70:
        this.deliverItems();
        goto L401;
          L77:
        o3 = dev/sober/modules/AutoShop.mc.field_1724.field_7512;
        if ((o3 instanceof net/minecraft/class_1707) == 0) goto L380;
        o2 = ((net/minecraft/class_1707) o3);
        if (o2.method_17388() == 3) goto L125;
        dev/sober/modules/AutoShop.mc.field_1724.method_7346();
        this.wait = 10;
        goto L401;
          L125:
        if (this.buying == 0) goto L273;
        if (o2.field_7763 != this.categorySyncId) goto L151;
        this.wait = 1;
        goto L401;
          L151:
        if (o2.method_7611(o1[1]).method_7677().method_31574(((net/minecraft/class_1792) this.item.get())) != 0) goto L265;
        dev/sober/util/DonutUtils.click(o2.field_7763, 17, 0, net/minecraft/class_1713.field_7790);
        dev/sober/util/DonutUtils.click(o2.field_7763, 23, 0, net/minecraft/class_1713.field_7790);
        this.wait = ((java/lang/Integer) this.delay.get()).intValue();
        this.bought + 1.bought = this.bought + 1;
        if (this < ((java/lang/Integer) this.amount.get()).intValue()) goto L401;
        this.bought = 0;
        this.buying = 0;
        this.emptying = 1;
        goto L401;
          L265:
        this.buying = 0;
        goto L401;
          L273:
        if (o2.method_7611(o1[1]).method_7677().method_31574(((net/minecraft/class_1792) this.item.get())) == 0) goto L346;
        dev/sober/util/DonutUtils.click(o2.field_7763, o1[1], 0, net/minecraft/class_1713.field_7790);
        this.buying = 1;
        this.categorySyncId = o2.field_7763;
        this.wait = ((java/lang/Integer) this.delay.get()).intValue();
        goto L401;
          L346:
        dev/sober/util/DonutUtils.click(o2.field_7763, o1[0], 0, net/minecraft/class_1713.field_7790);
        this.wait = ((java/lang/Integer) this.delay.get()).intValue();
        goto L401;
          L380:
        this.buying = 0;
        this.categorySyncId = 1;
        dev/sober/util/DonutUtils.command('shop');
        this.wait = 20;
          L401:
        return;
    }
    
    private void dropItems() {
            // stack=4 locals=3 len=82
        if ((dev/sober/modules/AutoShop.mc.field_1724.field_7512 instanceof net/minecraft/class_1707) == 0) goto L32;
        dev/sober/modules/AutoShop.mc.field_1724.method_7346();
        this.wait = 3;
        goto L192;
          L32:
        if (dev/sober/modules/AutoShop.mc.field_1755 != null) goto L68;
        new net/minecraft/class_490(dev/sober/modules/AutoShop.mc.field_1724);
        dev/sober/modules/AutoShop.mc.method_1507(new net/minecraft/class_490(dev/sober/modules/AutoShop.mc.field_1724));
        this.wait = 1;
        goto L192;
          L68:
        i1 = 0;
          L70:
        if (i1 >= 36) goto L180;
        if (dev/sober/modules/AutoShop.mc.field_1724.method_31548().method_5438(i1).method_31574(((net/minecraft/class_1792) this.item.get())) == 0) goto L174;
        if (i1 >= 9) goto L118;
        goto L119;
          L118:
          L119:
        i2 = i1;
        dev/sober/util/DonutUtils.click(dev/sober/modules/AutoShop.mc.field_1724.field_7498.field_7763, i2, 1, net/minecraft/class_1713.field_7795);
        if (((java/lang/Integer) this.dropDelay.get()).intValue() <= 0) goto L174;
        this.wait = ((java/lang/Integer) this.dropDelay.get()).intValue();
        return;
          L174:
        i1 += 1;
        goto L70;
          L180:
        dev/sober/modules/AutoShop.mc.method_1507(null);
        this.emptying = 0;
          L192:
        return;
    }
    
    private void deliverItems() {
            // stack=4 locals=4 len=119
        if (dev/sober/util/InvUtil.has(((net/minecraft/class_1792) this.item.get())) != 0) goto L59;
        if ((dev/sober/modules/AutoShop.mc.field_1724.field_7512 instanceof net/minecraft/class_1707) == 0) goto L40;
        dev/sober/modules/AutoShop.mc.field_1724.method_7346();
          L40:
        this.emptying = 0;
        this.orderSyncId = 1;
        this.wait = 10;
        goto L301;
          L59:
        o2 = dev/sober/modules/AutoShop.mc.field_1724.field_7512;
        if ((o2 instanceof net/minecraft/class_1707) == 0) goto L84;
        o1 = ((net/minecraft/class_1707) o2);
        goto L119;
          L84:
        dev/sober/util/DonutUtils.command([lambda: makeConcatWithConstants(((net/minecraft/class_1792) this.item.get()).method_63680().getString())]);
        this.wait = 20;
        goto L301;
          L119:
        switch (o1.method_17388()) {
          // (switch bodies unparsed)
        }
          L152:
        dev/sober/util/DonutUtils.click(o1.field_7763, 15, 0, net/minecraft/class_1713.field_7790);
        this.orderSyncId = 1;
        this.wait = 10;
        goto L301;
          L179:
        o2 = o1.method_17388() * 9;
        i3 = o2;
          L189:
        if (i3 >= o1.field_7761.size()) goto L260;
        if (o1.method_7611(i3).method_7677().method_31574(((net/minecraft/class_1792) this.item.get())) == 0) goto L254;
        dev/sober/util/DonutUtils.click(o1.field_7763, i3, 1, net/minecraft/class_1713.field_7794);
        this.wait = ((java/lang/Integer) this.delay.get()).intValue();
        return;
          L254:
        i3 += 1;
        goto L189;
          L260:
        dev/sober/modules/AutoShop.mc.field_1724.method_7346();
        this.wait = 10;
        goto L301;
          L278:
        dev/sober/modules/AutoShop.mc.field_1724.method_7346();
        this.wait = 10;
        goto L301;
          L296:
        this.pickOrder(o1);
          L301:
        return;
    }
    
    private void pickOrder(class_1707 class_1707) {
            // stack=4 locals=4 len=82
        if (class_1707.field_7763 != this.orderSyncId) goto L19;
        this.wait = 2;
        goto L173;
          L19:
        o2 = class_1707.method_7611(47).method_7677();
        if (o2.method_7960() == 0) goto L58;
        dev/sober/modules/AutoShop.mc.field_1724.method_7346();
        this.emptying = 0;
        this.wait = 5;
        goto L173;
          L58:
        if (dev/sober/util/DonutUtils.isSortActive(o2, 'Most Money Per Item') != 0) goto L89;
        dev/sober/util/DonutUtils.click(class_1707.field_7763, 47, 1, net/minecraft/class_1713.field_7794);
        this.wait = 2;
        goto L173;
          L89:
        i3 = 0;
          L91:
        if (i3 >= 45) goto L153;
        if (class_1707.method_7611(i3).method_7677().method_31574(((net/minecraft/class_1792) this.item.get())) == 0) goto L147;
        dev/sober/util/DonutUtils.click(class_1707.field_7763, i3, 1, net/minecraft/class_1713.field_7794);
        this.orderSyncId = class_1707.field_7763;
        this.wait = 2;
        return;
          L147:
        i3 += 1;
        goto L91;
          L153:
        dev/sober/modules/AutoShop.mc.field_1724.method_7346();
        this.emptying = 0;
        this.wait = 10;
          L173:
        return;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=2 locals=1 len=9
        if (this.mode.get() != dev/sober/modules/AutoShop$Mode.Drop) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    static void <clinit>() {
            // stack=6 locals=0 len=495
        new java/util/LinkedHashMap();
        dev/sober/modules/AutoShop.SHOP_SLOTS = new java/util/LinkedHashMap();
        new prim array[0] = 11;
        new prim array[1] = 9;
        net/minecraft/class_1802.field_8466.put(2, new prim array);
        new prim array[0] = 11;
        new prim array[1] = 10;
        net/minecraft/class_1802.field_8634.put(2, new prim array);
        new prim array[0] = 11;
        new prim array[1] = 11;
        net/minecraft/class_1802.field_20399.put(2, new prim array);
        new prim array[0] = 11;
        new prim array[1] = 12;
        net/minecraft/class_1802.field_8613.put(2, new prim array);
        new prim array[0] = 11;
        new prim array[1] = 13;
        net/minecraft/class_1802.field_8056.put(2, new prim array);
        new prim array[0] = 11;
        new prim array[1] = 14;
        net/minecraft/class_1802.field_8233.put(2, new prim array);
        new prim array[0] = 11;
        new prim array[1] = 15;
        net/minecraft/class_1802.field_8882.put(2, new prim array);
        new prim array[0] = 11;
        new prim array[1] = 16;
        net/minecraft/class_1802.field_8815.put(2, new prim array);
        new prim array[0] = 11;
        new prim array[1] = 17;
        net/minecraft/class_1802.field_8545.put(2, new prim array);
        new prim array[0] = 12;
        new prim array[1] = 9;
        net/minecraft/class_1802.field_8894.put(2, new prim array);
        new prim array[0] = 12;
        new prim array[1] = 10;
        net/minecraft/class_1802.field_8790.put(2, new prim array);
        new prim array[0] = 12;
        new prim array[1] = 11;
        net/minecraft/class_1802.field_8601.put(2, new prim array);
        new prim array[0] = 12;
        new prim array[1] = 12;
        net/minecraft/class_1802.field_8135.put(2, new prim array);
        new prim array[0] = 12;
        new prim array[1] = 13;
        net/minecraft/class_1802.field_8070.put(2, new prim array);
        new prim array[0] = 12;
        new prim array[1] = 14;
        net/minecraft/class_1802.field_8155.put(2, new prim array);
        new prim array[0] = 12;
        new prim array[1] = 15;
        net/minecraft/class_1802.field_8067.put(2, new prim array);
        new prim array[0] = 12;
        new prim array[1] = 16;
        net/minecraft/class_1802.field_8354.put(2, new prim array);
        new prim array[0] = 12;
        new prim array[1] = 17;
        net/minecraft/class_1802.field_22421.put(2, new prim array);
        new prim array[0] = 13;
        new prim array[1] = 9;
        net/minecraft/class_1802.field_8281.put(2, new prim array);
        new prim array[0] = 13;
        new prim array[1] = 10;
        net/minecraft/class_1802.field_8301.put(2, new prim array);
        new prim array[0] = 13;
        new prim array[1] = 11;
        net/minecraft/class_1802.field_23141.put(2, new prim array);
        new prim array[0] = 13;
        new prim array[1] = 12;
        net/minecraft/class_1802.field_8801.put(2, new prim array);
        new prim array[0] = 13;
        new prim array[1] = 13;
        net/minecraft/class_1802.field_8288.put(2, new prim array);
        new prim array[0] = 13;
        new prim array[1] = 15;
        net/minecraft/class_1802.field_8463.put(2, new prim array);
        new prim array[0] = 13;
        new prim array[1] = 16;
        net/minecraft/class_1802.field_8287.put(2, new prim array);
        new prim array[0] = 13;
        new prim array[1] = 17;
        net/minecraft/class_1802.field_8087.put(2, new prim array);
        new prim array[0] = 14;
        new prim array[1] = 9;
        net/minecraft/class_1802.field_8567.put(2, new prim array);
        new prim array[0] = 14;
        new prim array[1] = 10;
        net/minecraft/class_1802.field_16998.put(2, new prim array);
        new prim array[0] = 14;
        new prim array[1] = 11;
        net/minecraft/class_1802.field_8497.put(2, new prim array);
        new prim array[0] = 14;
        new prim array[1] = 12;
        net/minecraft/class_1802.field_8179.put(2, new prim array);
        new prim array[0] = 14;
        new prim array[1] = 13;
        net/minecraft/class_1802.field_8279.put(2, new prim array);
        new prim array[0] = 14;
        new prim array[1] = 14;
        net/minecraft/class_1802.field_8544.put(2, new prim array);
        new prim array[0] = 14;
        new prim array[1] = 15;
        net/minecraft/class_1802.field_8176.put(2, new prim array);
        new prim array[0] = 14;
        new prim array[1] = 16;
        net/minecraft/class_1802.field_8071.put(2, new prim array);
        new prim array[0] = 14;
        new prim array[1] = 17;
        net/minecraft/class_1802.field_8367.put(2, new prim array);
        return;
    }
}
