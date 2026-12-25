// === dev/sober/modules/Fly   (dev/sober/modules/Fly.class)
final class Fly extends dev/sober/module/BusModule {
    static Fly active;
    private static final float VANILLA_FLYING_SPEED;
    private final ModeSetting mode;
    private final NumberSetting speed;
    private final BooleanSetting verticalSpeedMatch;
    private final BooleanSetting noSneak;
    
     void <init>() {
            // stack=11 locals=1 len=77
        super('fly', 'Fly', 'Lets you fly.', dev/sober/module/ModuleCategory.MOVEMENT);
        /* new java/lang/String[] */
        new array[0] = 'Abilities';
        new array[1] = 'Velocity';
        'Mode' = new dev/sober/setting/lite/ModeSetting('Abilities', 2, new array);
        this.mode = ((dev/sober/setting/lite/ModeSetting) 'fly-mode'.addSetting(new dev/sober/setting/lite/ModeSetting{}, new dev/sober/setting/lite/ModeSetting{}));
        new dev/sober/setting/lite/NumberSetting('Speed', 0.10000000149011612, 0.0f, 10.0);
        this.speed = ((dev/sober/setting/lite/NumberSetting) this.addSetting('fly-speed', new dev/sober/setting/lite/NumberSetting('Speed', 0.10000000149011612, 0.0f, 10.0).step(0.05000000074505806)));
        new dev/sober/setting/lite/BooleanSetting('Vertical Speed Match', 0);
        this.verticalSpeedMatch = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('vertical-speed-match', new dev/sober/setting/lite/BooleanSetting('Vertical Speed Match', 0)));
        new dev/sober/setting/lite/BooleanSetting('No Sneak', 0);
        this.noSneak = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('no-sneak', new dev/sober/setting/lite/BooleanSetting('No Sneak', 0)));
        this.noSneak.visibleWhen([lambda: getAsBoolean(this)]);
        this.mode.onChange([lambda: run(this)]);
        return;
    }
    
     void onEnable() {
            // stack=4 locals=3 len=42
        o1 = net/minecraft/class_310.method_1551().field_1724;
        if (o1 != null) goto L18;
        this.requestDisable();
        goto L92;
          L18:
        dev/sober/modules/Fly.active = this;
        if (this.mode.is('Abilities') == 0) goto L63;
        if (o1.method_7325() != 0) goto L63;
        o2 = o1.method_31549();
        o2.field_7479 = 1;
        if (o2.field_7477 != 0) goto L63;
        o2.field_7478 = 1;
          L63:
        this.on(dev/sober/event/impl/TickEvent.TYPE, dev/sober/event/Stage.POST, [lambda: accept(this)]);
        this.on(dev/sober/event/impl/PacketReceiveNettyEvent.TYPE, [lambda: accept(this)]);
          L92:
        return;
    }
    
     void onDisable() {
            // stack=2 locals=2 len=15
        dev/sober/modules/Fly.active = null;
        o1 = net/minecraft/class_310.method_1551().field_1724;
        if (o1 == null) goto L31;
        if (this.mode.is('Abilities') == 0) goto L31;
        dev/sober/modules/Fly.abilitiesOff(o1);
          L31:
        return;
    }
    
    private void onPostTick(TickEvent tickEvent) {
            // stack=7 locals=7 len=91
        o2 = net/minecraft/class_310.method_1551();
        o3 = o2.field_1724;
        if (o3 == null) goto L197;
        if (this.mode.is('Velocity') == 0) goto L152;
        if (o3.method_7325() != 0) goto L40;
        o3.method_31549().field_7479 = 0;
          L40:
        o4 = net/minecraft/class_243.field_1353;
        if (dev/sober/modules/Fly.isFreecamActive() != 0) goto L128;
        if (this.verticalSpeedMatch.get() == 0) goto L74;
        goto L76;
          L74:
          L76:
        d5 = 10.0 * (double) 5.0;
        if (o2.field_1690.field_1903.method_1434() == 0) goto L104;
        o4 = o4.method_1031(0.0, d5, 0.0);
          L104:
        if (o2.field_1690.field_1832.method_1434() == 0) goto L128;
        o4 = o4.method_1023(0.0, d5, 0.0);
          L128:
        o3.method_18799(o4);
        if (this.noSneak.get() == 0) goto L149;
        o3.method_24830(0);
          L149:
        goto L197;
          L152:
        if (o3.method_7325() != 0) goto L197;
        o4 = o3.method_31549();
        o4.method_7248(this.speed.get());
        o4.field_7479 = 1;
        if (o4.field_7477 != 0) goto L197;
        o4.field_7478 = 1;
          L197:
        return;
    }
    
    private void onPacketReceiveNetty(PacketReceiveNettyEvent packetReceiveNettyEvent) {
            // stack=3 locals=4 len=25
        o3 = packetReceiveNettyEvent.packet;
        if ((o3 instanceof net/minecraft/class_2696) == 0) goto L49;
        o2 = ((net/minecraft/class_2696) o3);
        if (this.mode.is('Abilities') == 0) goto L49;
        packetReceiveNettyEvent.setCancelled(1);
        o3 = net/minecraft/class_310.method_1551();
        o3.execute([lambda: run(o3, o2)]);
          L49:
        return;
    }
    
    private static boolean isFreecamActive() {
            // stack=1 locals=1 len=13
        o0 = ((dev/sober/modules/Freecam) dev/sober/module/ModuleRegistry.get(class dev/sober/modules/Freecam));
        if (o0 == null) goto L25;
        if (o0.isActive() == 0) goto L25;
        goto L26;
          L25:
          L26:
        return 0;
    }
    
    private static void abilitiesOff(class_746 class_746) {
            // stack=2 locals=2 len=19
        if (class_746.method_7325() != 0) goto L35;
        o1 = class_746.method_31549();
        o1.field_7479 = 0;
        o1.method_7248(0.05000000074505806);
        if (o1.field_7477 != 0) goto L35;
        o1.field_7478 = 0;
          L35:
        return;
    }
    
     float getOffGroundSpeed(class_746 class_746) {
            // stack=2 locals=2 len=21
        if (this.isEnabled() == 0) goto L45;
        if (this.mode.is('Velocity') == 0) goto L45;
        if (class_746.method_5624() == 0) goto L39;
        goto L41;
          L39:
          L41:
        goto L48;
          L45:
          L48:
        return -1.0;
    }
    
     boolean noSneak() {
            // stack=2 locals=1 len=16
        if (this.isEnabled() == 0) goto L33;
        if (this.mode.is('Velocity') == 0) goto L33;
        if (this.noSneak.get() == 0) goto L33;
        goto L34;
          L33:
          L34:
        return 0;
    }
    
     boolean suppressFlightVerticalInput() {
            // stack=1 locals=1 len=9
        if (this.isEnabled() == 0) goto L17;
        if (dev/sober/modules/Fly.isFreecamActive() == 0) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private static /*syn*/ void lambda$onPacketReceiveNetty$2(class_310 class_310, class_2696 class_2696) {
            // stack=2 locals=4 len=21
        o2 = class_310.field_1724;
        if (o2 == null) goto L38;
        o3 = o2.method_31549();
        o3.field_7480 = class_2696.method_11695();
        o3.field_7477 = class_2696.method_11696();
        o3.method_7250(class_2696.method_11691());
          L38:
        return;
    }
    
    private /*syn*/ void lambda$new$1() {
            // stack=1 locals=2 len=11
        o1 = net/minecraft/class_310.method_1551().field_1724;
        if (this.isEnabled() == 0) goto L22;
        if (o1 == null) goto L22;
        dev/sober/modules/Fly.abilitiesOff(o1);
          L22:
        return;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=2 locals=1 len=5
        return this.mode.is('Velocity');
    }
}
