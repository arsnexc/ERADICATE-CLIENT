// === dev/sober/modules/AutoTool   (dev/sober/modules/AutoTool.class)
 class AutoTool extends dev/sober/module/Module {
    private final Setting switchBack;
    private final Setting antiBreak;
    private final Setting minDurability;
    private final Setting preferSilk;
    private int previousSlot;
    
     void <init>() {
            // stack=9 locals=1 len=58
        super('Auto Tool', 'Switches to the best tool in your hotbar while mining.', dev/sober/module/Category.BASE_FINDING);
        new dev/sober/setting/BoolSetting('Switch Back', 'Goes back to your old slot when you stop mining.', 1);
        this.switchBack = this.add(new dev/sober/setting/BoolSetting('Switch Back', 'Goes back to your old slot when you stop mining.', 1));
        new dev/sober/setting/BoolSetting('Anti Break', 'Never uses tools that are about to break.', 1);
        this.antiBreak = this.add(new dev/sober/setting/BoolSetting('Anti Break', 'Never uses tools that are about to break.', 1));
        new dev/sober/setting/IntSetting('Min Durability', 'Durability a tool needs to still be used.', 10, 1, 100);
        java/util/Objects.requireNonNull(this.antiBreak);
        this.minDurability = this.add(new dev/sober/setting/IntSetting('Min Durability', 'Durability a tool needs to still be used.', 10, 1, 100)).visible([lambda: getAsBoolean(this.antiBreak)]);
        new dev/sober/setting/BoolSetting('Prefer Silk Touch', 'Takes silk touch tools when they mine just as fast.', 0);
        this.preferSilk = this.add(new dev/sober/setting/BoolSetting('Prefer Silk Touch', 'Takes silk touch tools when they mine just as fast.', 0));
        this.previousSlot = 1;
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=3
        this.restore();
        return;
    }
    
     void onGameLeft() {
            // stack=2 locals=1 len=4
        this.previousSlot = 1;
        return;
    }
    
     void onTick() {
            // stack=6 locals=10 len=107
        if (dev/sober/modules/AutoTool.mc.field_1724 == null) goto L259;
        if (dev/sober/modules/AutoTool.mc.field_1687 == null) goto L259;
        if (dev/sober/modules/AutoTool.mc.field_1761 == null) goto L259;
        if (dev/sober/modules/AutoTool.mc.field_1690.field_1886.method_1434() == 0) goto L79;
        if (dev/sober/modules/AutoTool.mc.field_1755 != null) goto L79;
        if (dev/sober/modules/AutoTool.mc.field_1765 == null) goto L79;
        if (dev/sober/modules/AutoTool.mc.field_1765.method_17783() != net/minecraft/class_239$class_240.field_1332) goto L79;
        goto L80;
          L79:
          L80:
        i1 = 0;
        if (i1 == 0) goto L255;
        if (dev/sober/modules/AutoTool.mc.field_1724.method_68878() != 0) goto L255;
        o2 = dev/sober/modules/AutoTool.mc.field_1687.method_8320(((net/minecraft/class_3965) dev/sober/modules/AutoTool.mc.field_1765).method_17777());
        if (o2.method_26215() != 0) goto L252;
        i3 = dev/sober/modules/AutoTool.mc.field_1724.method_31548().method_67532();
        i4 = i3;
        d5 = this.score(dev/sober/modules/AutoTool.mc.field_1724.method_31548().method_5438(i3), o2);
        i7 = 0;
          L165:
        if (i7 >= 9) goto L219;
        d8 = this.score(dev/sober/modules/AutoTool.mc.field_1724.method_31548().method_5438(i7), o2);
        if (Double.compare(d8, d5 + 0.001) <= 0) goto L213;
        d5 = d8;
        i4 = i7;
          L213:
        i7 += 1;
        goto L165;
          L219:
        if (i4 == i3) goto L252;
        if (this.previousSlot != 1) goto L238;
        this.previousSlot = i3;
          L238:
        dev/sober/modules/AutoTool.mc.field_1724.method_31548().method_61496(i4);
          L252:
        goto L259;
          L255:
        this.restore();
          L259:
        return;
    }
    
    private double score(class_1799 class_1799, class_2680 class_2680) {
            // stack=4 locals=7 len=87
        if (((java/lang/Boolean) this.antiBreak.get()).booleanValue() == 0) goto L52;
        if (class_1799.method_7963() == 0) goto L52;
        if (class_1799.method_7936() - class_1799.method_7919() > ((java/lang/Integer) this.minDurability.get()).intValue()) goto L52;
        return -1.0;
          L52:
        d3 = (double) class_1799.method_7924(class_2680);
        if (Double.compare(d3, 1.0) > 0) goto L80;
        if (class_1799.method_7963() == 0) goto L78;
        goto L79;
          L78:
          L79:
        return 1.0;
          L80:
        if (class_1799.method_7951(class_2680) == 0) goto L94;
        d3 = d3 + 1000.0;
          L94:
        o5 = dev/sober/modules/AutoTool.mc.field_1687.method_30349().method_30530(net/minecraft/class_7924.field_41265);
        i6 = net/minecraft/class_1890.method_8225(o5.method_46747(net/minecraft/class_1893.field_9131), class_1799);
        if (i6 <= 0) goto L145;
        d3 = d3 + (double) i6 * i6 + 1;
          L145:
        if (((java/lang/Boolean) this.preferSilk.get()).booleanValue() == 0) goto L184;
        if (net/minecraft/class_1890.method_8225(o5.method_46747(net/minecraft/class_1893.field_9099), class_1799) <= 0) goto L184;
        d3 = d3 + 0.5;
          L184:
        return d3;
    }
    
    private void restore() {
            // stack=2 locals=1 len=23
        if (this.previousSlot == 1) goto L49;
        if (((java/lang/Boolean) this.switchBack.get()).booleanValue() == 0) goto L49;
        if (dev/sober/modules/AutoTool.mc.field_1724 == null) goto L49;
        dev/sober/modules/AutoTool.mc.field_1724.method_31548().method_61496(this.previousSlot);
          L49:
        this.previousSlot = 1;
        return;
    }
}
