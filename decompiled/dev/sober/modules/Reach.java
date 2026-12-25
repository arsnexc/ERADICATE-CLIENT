// === dev/sober/modules/Reach   (dev/sober/modules/Reach.class)
 class Reach extends dev/sober/module/Module {
    private static Reach instance;
    private final Setting entity;
    private final Setting block;
    
     void <init>() {
            // stack=9 locals=1 len=32
        super('Reach', 'Lets you hit players and reach blocks from further away.', dev/sober/module/Category.MOVEMENT);
        new dev/sober/setting/IntSetting('Entity Reach', 'Extra reach for hitting players and mobs, in tenths of a block.', 5, 0, 30);
        this.entity = this.add(new dev/sober/setting/IntSetting('Entity Reach', 'Extra reach for hitting players and mobs, in tenths of a block.', 5, 0, 30));
        new dev/sober/setting/IntSetting('Block Reach', 'Extra reach for breaking and placing blocks, in tenths of a block.', 5, 0, 30);
        this.block = this.add(new dev/sober/setting/IntSetting('Block Reach', 'Extra reach for breaking and placing blocks, in tenths of a block.', 5, 0, 30));
        dev/sober/modules/Reach.instance = this;
        return;
    }
    
    private static Reach active(class_1657 class_1657) {
            // stack=2 locals=2 len=15
        o1 = dev/sober/modules/Reach.instance;
        if (o1 == null) goto L29;
        if (o1.isActive() == 0) goto L29;
        if (class_1657 != dev/sober/modules/Reach.mc.field_1724) goto L29;
        goto L30;
          L29:
          L30:
        return null;
    }
    
    static double entityExtra(class_1657 class_1657) {
            // stack=4 locals=2 len=16
        o1 = dev/sober/modules/Reach.active(class_1657);
        if (o1 != null) goto L13;
        goto L31;
          L13:
          L31:
        return (double) ((java/lang/Integer) o1.entity.get()).intValue() / 10.0;
    }
    
    static double blockExtra(class_1657 class_1657) {
            // stack=4 locals=2 len=16
        o1 = dev/sober/modules/Reach.active(class_1657);
        if (o1 != null) goto L13;
        goto L31;
          L13:
          L31:
        return (double) ((java/lang/Integer) o1.block.get()).intValue() / 10.0;
    }
    
     String getInfoString() {
            // stack=9 locals=1 len=18
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf((double) ((java/lang/Integer) this.entity.get()).intValue() / 10.0);
        return java/lang/String.format('+%.1f', 1, new array);
    }
}
