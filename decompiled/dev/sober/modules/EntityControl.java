// === dev/sober/modules/EntityControl   (dev/sober/modules/EntityControl.class)
final class EntityControl extends dev/sober/module/BusModule {
    static EntityControl active;
    private final BooleanSetting boats;
    private final BooleanSetting horses;
    private final BooleanSetting camels;
    private final BooleanSetting pigs;
    private final BooleanSetting striders;
    private final BooleanSetting nautiluses;
    private final BooleanSetting happyGhasts;
    private final BooleanSetting spoofSaddle;
    private final BooleanSetting maxJump;
    private final BooleanSetting lockYaw;
    private final BooleanSetting cancelServerPackets;
    
     void <init>() {
            // stack=7 locals=1 len=128
        super('entity-control', 'Entity Control', 'Lets you control rideable entities without a saddle.', dev/sober/module/ModuleCategory.MOVEMENT);
        new dev/sober/setting/lite/BooleanSetting('Boats', 1);
        this.boats = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('boats', new dev/sober/setting/lite/BooleanSetting('Boats', 1)));
        new dev/sober/setting/lite/BooleanSetting('Horses', 1);
        this.horses = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('horses', new dev/sober/setting/lite/BooleanSetting('Horses', 1)));
        new dev/sober/setting/lite/BooleanSetting('Camels', 1);
        this.camels = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('camels', new dev/sober/setting/lite/BooleanSetting('Camels', 1)));
        new dev/sober/setting/lite/BooleanSetting('Pigs', 1);
        this.pigs = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('pigs', new dev/sober/setting/lite/BooleanSetting('Pigs', 1)));
        new dev/sober/setting/lite/BooleanSetting('Striders', 1);
        this.striders = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('striders', new dev/sober/setting/lite/BooleanSetting('Striders', 1)));
        new dev/sober/setting/lite/BooleanSetting('Nautiluses', 1);
        this.nautiluses = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('nautiluses', new dev/sober/setting/lite/BooleanSetting('Nautiluses', 1)));
        new dev/sober/setting/lite/BooleanSetting('Happy Ghasts', 1);
        this.happyGhasts = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('happy-ghasts', new dev/sober/setting/lite/BooleanSetting('Happy Ghasts', 1)));
        new dev/sober/setting/lite/BooleanSetting('Spoof Saddle', 0);
        this.spoofSaddle = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('spoof-saddle', new dev/sober/setting/lite/BooleanSetting('Spoof Saddle', 0)));
        new dev/sober/setting/lite/BooleanSetting('Max Jump', 1);
        this.maxJump = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('max-jump', new dev/sober/setting/lite/BooleanSetting('Max Jump', 1)));
        new dev/sober/setting/lite/BooleanSetting('Lock Yaw', 1);
        this.lockYaw = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('lock-yaw', new dev/sober/setting/lite/BooleanSetting('Lock Yaw', 1)));
        new dev/sober/setting/lite/BooleanSetting('Cancel Server Packets', 0);
        this.cancelServerPackets = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('cancel-server-packets', new dev/sober/setting/lite/BooleanSetting('Cancel Server Packets', 0)));
        return;
    }
    
     void onEnable() {
            // stack=3 locals=1 len=9
        dev/sober/modules/EntityControl.active = this;
        dev/sober/modules/entitycontrol/EntityControlVehicleHook.refresh();
        this.on(dev/sober/event/impl/PacketReceiveNettyEvent.TYPE, [lambda: accept(this)]);
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=4
        dev/sober/modules/EntityControl.active = null;
        dev/sober/modules/entitycontrol/EntityControlVehicleHook.refresh();
        return;
    }
    
    private void onPacketReceive(PacketReceiveNettyEvent packetReceiveNettyEvent) {
            // stack=2 locals=2 len=12
        if (this.cancelServerPackets.get() == 0) goto L25;
        if ((packetReceiveNettyEvent.packet instanceof net/minecraft/class_2692) == 0) goto L25;
        packetReceiveNettyEvent.setCancelled(1);
          L25:
        return;
    }
    
    static boolean spoofSaddle() {
            // stack=1 locals=1 len=12
        o0 = dev/sober/modules/EntityControl.active;
        if (o0 == null) goto L22;
        if (o0.spoofSaddle.get() == 0) goto L22;
        goto L23;
          L22:
          L23:
        return 0;
    }
    
    static boolean maxJump() {
            // stack=1 locals=1 len=12
        o0 = dev/sober/modules/EntityControl.active;
        if (o0 == null) goto L22;
        if (o0.maxJump.get() == 0) goto L22;
        goto L23;
          L22:
          L23:
        return 0;
    }
    
     boolean locksYaw(class_1297 class_1297) {
            // stack=2 locals=2 len=12
        if (this.lockYaw.get() == 0) goto L22;
        if (this.isTarget(class_1297) == 0) goto L22;
        goto L23;
          L22:
          L23:
        return 0;
    }
    
    private boolean isTarget(class_1297 class_1297) {
            // stack=2 locals=3 len=72
        if ((class_1297 instanceof net/minecraft/class_10255) == 0) goto L15;
        return this.boats.get();
          L15:
        o2 = class_1297.method_5864();
        if (o2 == net/minecraft/class_1299.field_6139) goto L55;
        if (o2 == net/minecraft/class_1299.field_6067) goto L55;
        if (o2 == net/minecraft/class_1299.field_6057) goto L55;
        if (o2 == net/minecraft/class_1299.field_6075) goto L55;
        if (o2 != net/minecraft/class_1299.field_6048) goto L63;
          L55:
        return this.horses.get();
          L63:
        if (o2 == net/minecraft/class_1299.field_40116) goto L77;
        if (o2 != net/minecraft/class_1299.field_64132) goto L85;
          L77:
        return this.camels.get();
          L85:
        if (o2 != net/minecraft/class_1299.field_6093) goto L100;
        return this.pigs.get();
          L100:
        if (o2 != net/minecraft/class_1299.field_23214) goto L115;
        return this.striders.get();
          L115:
        if (o2 == net/minecraft/class_1299.field_63289) goto L148;
        if (o2 == net/minecraft/class_1299.field_63290) goto L148;
        if (o2 != net/minecraft/class_1299.field_59668) goto L146;
        goto L147;
          L146:
          L147:
        return 0;
          L148:
        return this.nautiluses.get();
    }
}
