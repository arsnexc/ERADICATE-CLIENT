// === dev/sober/modules/FlySpeed   (dev/sober/modules/FlySpeed.class)
 class FlySpeed extends dev/sober/module/Module {
    private static final float DEFAULT_FLY_SPEED;
    private final Setting elytra;
    private final Setting elytraSpeed;
    private final Setting acceleration;
    private final Setting holdForward;
    private final Setting creative;
    private final Setting creativeSpeed;
    private boolean changedFlySpeed;
    
     void <init>() {
            // stack=9 locals=1 len=106
        super('Fly Speed', 'Fly faster with an elytra and in creative mode.', dev/sober/module/Category.MOVEMENT);
        this.group('Elytra');
        new dev/sober/setting/BoolSetting('Elytra Boost', 'Pushes you forward while gliding with an elytra.', 1);
        this.elytra = this.add(new dev/sober/setting/BoolSetting('Elytra Boost', 'Pushes you forward while gliding with an elytra.', 1));
        new dev/sober/setting/IntSetting('Elytra Speed', 'Top speed while gliding, in blocks per second.', 45, 15, 150);
        java/util/Objects.requireNonNull(this.elytra);
        this.elytraSpeed = this.add(new dev/sober/setting/IntSetting('Elytra Speed', 'Top speed while gliding, in blocks per second.', 45, 15, 150)).visible([lambda: getAsBoolean(this.elytra)]);
        new dev/sober/setting/IntSetting('Acceleration', 'How fast you reach the top speed.', 6, 1, 30);
        java/util/Objects.requireNonNull(this.elytra);
        this.acceleration = this.add(new dev/sober/setting/IntSetting('Acceleration', 'How fast you reach the top speed.', 6, 1, 30)).visible([lambda: getAsBoolean(this.elytra)]);
        new dev/sober/setting/BoolSetting('Hold Forward', 'Only boosts while you hold the forward key.', 1);
        java/util/Objects.requireNonNull(this.elytra);
        this.holdForward = this.add(new dev/sober/setting/BoolSetting('Hold Forward', 'Only boosts while you hold the forward key.', 1)).visible([lambda: getAsBoolean(this.elytra)]);
        this.group('Creative');
        new dev/sober/setting/BoolSetting('Creative Flight', 'Faster flying in creative and spectator mode.', 1);
        this.creative = this.add(new dev/sober/setting/BoolSetting('Creative Flight', 'Faster flying in creative and spectator mode.', 1));
        new dev/sober/setting/IntSetting('Creative Speed', 'Creative flying speed in percent.', 250, 100, 1000);
        java/util/Objects.requireNonNull(this.creative);
        this.creativeSpeed = this.add(new dev/sober/setting/IntSetting('Creative Speed', 'Creative flying speed in percent.', 250, 100, 1000)).visible([lambda: getAsBoolean(this.creative)]);
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=3
        this.restoreFlySpeed();
        return;
    }
    
     void onGameLeft() {
            // stack=2 locals=1 len=4
        this.changedFlySpeed = 0;
        return;
    }
    
    private void restoreFlySpeed() {
            // stack=2 locals=1 len=15
        if (this.changedFlySpeed == 0) goto L35;
        if (dev/sober/modules/FlySpeed.mc.field_1724 == null) goto L35;
        dev/sober/modules/FlySpeed.mc.field_1724.method_31549().method_7248(0.05000000074505806);
        this.changedFlySpeed = 0;
          L35:
        return;
    }
    
     void onTick() {
            // stack=6 locals=8 len=105
        if (dev/sober/modules/FlySpeed.mc.field_1724 == null) goto L247;
        o1 = dev/sober/modules/FlySpeed.mc.field_1724.method_31549();
        if (((java/lang/Boolean) this.creative.get()).booleanValue() == 0) goto L74;
        if (o1.field_7478 == 0) goto L74;
        o1.method_7248(0.05000000074505806 * (float) ((java/lang/Integer) this.creativeSpeed.get()).intValue() / 100.0);
        this.changedFlySpeed = 1;
        goto L78;
          L74:
        this.restoreFlySpeed();
          L78:
        if (((java/lang/Boolean) this.elytra.get()).booleanValue() == 0) goto L247;
        if (dev/sober/modules/FlySpeed.mc.field_1724.method_6128() == 0) goto L247;
        if (((java/lang/Boolean) this.holdForward.get()).booleanValue() == 0) goto L137;
        if (dev/sober/modules/FlySpeed.mc.field_1690.field_1894.method_1434() == 0) goto L247;
          L137:
        o2 = dev/sober/modules/FlySpeed.mc.field_1724.method_18798();
        d3 = (double) ((java/lang/Integer) this.elytraSpeed.get()).intValue() / 20.0;
        d5 = o2.method_1033();
        if (Double.compare(d5, d3) >= 0) goto L247;
        o7 = o2.method_1019(dev/sober/modules/FlySpeed.mc.field_1724.method_5720().method_1021((double) ((java/lang/Integer) this.acceleration.get()).intValue() / 100.0));
        if (Double.compare(o7.method_1033(), d3) <= 0) goto L236;
        o7 = o7.method_1029().method_1021(d3);
          L236:
        dev/sober/modules/FlySpeed.mc.field_1724.method_18799(o7);
          L247:
        return;
    }
    
     String getInfoString() {
            // stack=1 locals=1 len=21
        if (dev/sober/modules/FlySpeed.mc.field_1724 == null) goto L55;
        if (dev/sober/modules/FlySpeed.mc.field_1724.method_6128() == 0) goto L55;
        if (((java/lang/Boolean) this.elytra.get()).booleanValue() == 0) goto L55;
        goto L56;
          L55:
          L56:
        return null;
    }
}
