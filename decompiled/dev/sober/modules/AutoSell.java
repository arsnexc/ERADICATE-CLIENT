// === dev/sober/modules/AutoSell   (dev/sober/modules/AutoSell.class)
 class AutoSell extends dev/sober/module/Module {
    private final Setting mode;
    private final Setting item;
    private final Setting targetPlayer;
    private final Setting delay;
    private final Setting quickDeliver;
    private int wait;
    
     void <init>() {
            // stack=9 locals=1 len=61
        super('Auto Sell', 'Automatically sells the chosen item via /sell or /order.', dev/sober/module/Category.DONUT);
        new dev/sober/setting/EnumSetting('Mode', 'Sell: /sell GUI. Order: deliver to the best paying /order.', dev/sober/modules/AutoSell$Mode.Sell);
        this.mode = this.add(new dev/sober/setting/EnumSetting('Mode', 'Sell: /sell GUI. Order: deliver to the best paying /order.', dev/sober/modules/AutoSell$Mode.Sell));
        new dev/sober/setting/ItemSetting('Item', 'Item to sell (item id, e.g. sea_pickle).', net/minecraft/class_1802.field_17498);
        this.item = this.add(new dev/sober/setting/ItemSetting('Item', 'Item to sell (item id, e.g. sea_pickle).', net/minecraft/class_1802.field_17498));
        new dev/sober/setting/StringSetting('Order Player', 'Only deliver to orders of this player (empty = anyone).', '');
        this.targetPlayer = this.add(new dev/sober/setting/StringSetting('Order Player', 'Only deliver to orders of this player (empty = anyone).', '')).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/IntSetting('Delay', 'Delay in ticks between moving stacks.', 2, 0, 20);
        this.delay = this.add(new dev/sober/setting/IntSetting('Delay', 'Delay in ticks between moving stacks.', 2, 0, 20));
        new dev/sober/setting/BoolSetting('Quick Deliver', 'Move all matching stacks in a single tick.', 1);
        this.quickDeliver = this.add(new dev/sober/setting/BoolSetting('Quick Deliver', 'Move all matching stacks in a single tick.', 1));
        return;
    }
    
     void onEnable() {
            // stack=2 locals=1 len=4
        this.wait = 0;
        return;
    }
    
     void onTick() {
            // stack=4 locals=3 len=54
        if (this.wait <= 0) goto L20;
        this.wait = this.wait - 1;
        goto L144;
          L20:
        o2 = dev/sober/modules/AutoSell.mc.field_1724.field_7512;
        if ((o2 instanceof net/minecraft/class_1707) == 0) goto L140;
        o1 = ((net/minecraft/class_1707) o2);
        switch (o1.method_17388()) {
          // (switch bodies unparsed)
        }
          L76:
        if (this.mode.get() != dev/sober/modules/AutoSell$Mode.Order) goto L144;
        dev/sober/util/DonutUtils.click(o1.field_7763, 15, 1, net/minecraft/class_1713.field_7794);
        this.wait = 10;
        goto L144;
          L111:
        this.depositItems(o1);
          L116:
        goto L144;
          L119:
        if (this.mode.get() != dev/sober/modules/AutoSell$Mode.Order) goto L144;
        this.pickOrder(o1);
        goto L144;
          L140:
        this.openGui();
          L144:
        return;
    }
    
    private void openGui() {
            // stack=2 locals=2 len=53
        if (dev/sober/util/InvUtil.has(((net/minecraft/class_1792) this.item.get())) != 0) goto L25;
        this.wait = 20;
        goto L134;
          L25:
        if (this.mode.get() != dev/sober/modules/AutoSell$Mode.Sell) goto L46;
        dev/sober/util/DonutUtils.command('sell');
        goto L128;
          L46:
        if (this.item.get() != net/minecraft/class_1802.field_8606) goto L64;
        goto L82;
          L64:
          L82:
        o1 = ((net/minecraft/class_1792) this.item.get()).method_63680().getString();
        if (((java/lang/String) this.targetPlayer.get()).isBlank() != 0) goto L119;
        o1 = [lambda: makeConcatWithConstants(o1, ((java/lang/String) this.targetPlayer.get()).trim())];
          L119:
        dev/sober/util/DonutUtils.command([lambda: makeConcatWithConstants(o1)]);
          L128:
        this.wait = 20;
          L134:
        return;
    }
    
    private void depositItems(class_1707 class_1707) {
            // stack=4 locals=7 len=109
        i2 = class_1707.method_17388() * 9;
        new java/util/ArrayList();
        o3 = new java/util/ArrayList();
        o4 = net/minecraft/class_1799.field_8037;
        i5 = i2;
          L24:
        if (i5 >= class_1707.field_7761.size()) goto L110;
        o6 = class_1707.method_7611(i5).method_7677();
        if (o6.method_7960() != 0) goto L104;
        if (o6.method_7909() != this.item.get()) goto L104;
        if (o4.method_7960() == 0) goto L82;
        o4 = o6;
          L82:
        if (net/minecraft/class_1799.method_31577(o4, o6) == 0) goto L104;
        o3.add(java/lang/Integer.valueOf(i5));
          L104:
        i5 += 1;
        goto L24;
          L110:
        if (o3.isEmpty() == 0) goto L137;
        dev/sober/modules/AutoSell.mc.field_1724.method_7346();
        this.wait = 10;
        goto L266;
          L137:
        if (((java/lang/Boolean) this.quickDeliver.get()).booleanValue() != 0) goto L212;
        if (((java/lang/Integer) this.delay.get()).intValue() == 0) goto L212;
        dev/sober/util/DonutUtils.click(class_1707.field_7763, ((java/lang/Integer) o3.getFirst()).intValue(), 0, net/minecraft/class_1713.field_7794);
        this.wait = ((java/lang/Integer) this.delay.get()).intValue();
        goto L266;
          L212:
        i5 = o3.iterator();
          L220:
        if (i5.hasNext() == 0) goto L261;
        o6 = ((java/lang/Integer) i5.next()).intValue();
        dev/sober/util/DonutUtils.click(class_1707.field_7763, o6, 0, net/minecraft/class_1713.field_7794);
        goto L220;
          L261:
        this.wait = 5;
          L266:
        return;
    }
    
    private void pickOrder(class_1707 class_1707) {
            // stack=4 locals=4 len=60
        o2 = class_1707.method_7611(47).method_7677();
        if (o2.method_7960() == 0) goto L25;
        this.wait = 2;
        goto L128;
          L25:
        if (dev/sober/util/DonutUtils.isSortActive(o2, 'Most Money Per Item') != 0) goto L56;
        dev/sober/util/DonutUtils.click(class_1707.field_7763, 47, 1, net/minecraft/class_1713.field_7794);
        this.wait = 5;
        goto L128;
          L56:
        i3 = 0;
          L58:
        if (i3 >= 45) goto L113;
        if (class_1707.method_7611(i3).method_7677().method_31574(((net/minecraft/class_1792) this.item.get())) == 0) goto L107;
        dev/sober/util/DonutUtils.click(class_1707.field_7763, i3, 1, net/minecraft/class_1713.field_7794);
        this.wait = 10;
        return;
          L107:
        i3 += 1;
        goto L58;
          L113:
        dev/sober/modules/AutoSell.mc.field_1724.method_7346();
        this.wait = 40;
          L128:
        return;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=2 locals=1 len=9
        if (this.mode.get() != dev/sober/modules/AutoSell$Mode.Order) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
}
