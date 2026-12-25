// === dev/sober/modules/Velocity   (dev/sober/modules/Velocity.class)
 class Velocity extends dev/sober/module/Module {
    private static Velocity instance;
    private final Setting horizontal;
    private final Setting vertical;
    private final Setting explosions;
    
     void <init>() {
            // stack=9 locals=1 len=42
        super('Velocity', 'Takes away the knockback you get from hits and explosions.', dev/sober/module/Category.MOVEMENT);
        new dev/sober/setting/IntSetting('Horizontal', 'How much of the sideways knockback you still take, in percent.', 0, 0, 100);
        this.horizontal = this.add(new dev/sober/setting/IntSetting('Horizontal', 'How much of the sideways knockback you still take, in percent.', 0, 0, 100));
        new dev/sober/setting/IntSetting('Vertical', 'How much of the upward knockback you still take, in percent.', 0, 0, 100);
        this.vertical = this.add(new dev/sober/setting/IntSetting('Vertical', 'How much of the upward knockback you still take, in percent.', 0, 0, 100));
        new dev/sober/setting/BoolSetting('Explosions', 'Also takes away the push of explosions.', 1);
        this.explosions = this.add(new dev/sober/setting/BoolSetting('Explosions', 'Also takes away the push of explosions.', 1));
        dev/sober/modules/Velocity.instance = this;
        return;
    }
    
    private static Velocity active() {
            // stack=1 locals=1 len=14
        o0 = dev/sober/modules/Velocity.instance;
        if (o0 == null) goto L28;
        if (o0.isActive() == 0) goto L28;
        if (dev/sober/modules/Velocity.mc.field_1724 == null) goto L28;
        goto L29;
          L28:
          L29:
        return null;
    }
    
    static void onKnockback(int int, class_243 class_243) {
            // stack=9 locals=7 len=43
        o2 = dev/sober/modules/Velocity.active();
        if (o2 == null) goto L88;
        if (int != dev/sober/modules/Velocity.mc.field_1724.method_5628()) goto L88;
        d3 = (double) ((java/lang/Integer) o2.horizontal.get()).intValue() / 100.0;
        d5 = (double) ((java/lang/Integer) o2.vertical.get()).intValue() / 100.0;
        dev/sober/modules/Velocity.mc.field_1724.method_18800(class_243.field_1352 * d3, class_243.field_1351 * d5, class_243.field_1350 * d3);
          L88:
        return;
    }
    
    static class_243 onExplosion(class_243 class_243, class_243 class_2432) {
            // stack=9 locals=8 len=49
        o2 = dev/sober/modules/Velocity.active();
        if (o2 == null) goto L97;
        if (((java/lang/Boolean) o2.explosions.get()).booleanValue() == 0) goto L97;
        d3 = (double) ((java/lang/Integer) o2.horizontal.get()).intValue() / 100.0;
        d5 = (double) ((java/lang/Integer) o2.vertical.get()).intValue() / 100.0;
        o7 = class_2432.method_1020(class_243);
        return class_243.method_1031(o7.field_1352 * d3, o7.field_1351 * d5, o7.field_1350 * d3);
          L97:
        return class_2432;
    }
    
     String getInfoString() {
            // stack=2 locals=1 len=10
        return [lambda: makeConcatWithConstants(java/lang/String.valueOf(this.horizontal.get()), java/lang/String.valueOf(this.vertical.get()))];
    }
}
