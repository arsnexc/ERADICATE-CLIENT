// === dev/sober/modules/Speed   (dev/sober/modules/Speed.class)
final class Speed extends dev/sober/module/BusModule {
    static Speed active;
    static float timerMultiplier;
    private final ModeSetting mode;
    private final NumberSetting vanillaSpeed;
    private final NumberSetting strafeSpeed;
    private final BooleanSetting speedLimit;
    private final NumberSetting timer;
    private final BooleanSetting inLiquids;
    private final BooleanSetting whenSneaking;
    private final BooleanSetting onlyOnGround;
    private SpeedMode currentMode;
    private boolean rubberband;
    
     void <init>() {
            // stack=11 locals=1 len=151
        super('speed', 'Speed', 'Modifies your movement speed when moving on the ground.', dev/sober/module/ModuleCategory.MOVEMENT);
        /* new java/lang/String[] */
        new array[0] = 'Strafe';
        new array[1] = 'Vanilla';
        'Mode' = new dev/sober/setting/lite/ModeSetting('Vanilla', 2, new array);
        this.mode = ((dev/sober/setting/lite/ModeSetting) 'mode'.addSetting(new dev/sober/setting/lite/ModeSetting{}, new dev/sober/setting/lite/ModeSetting{}));
        new dev/sober/setting/lite/NumberSetting('Vanilla Speed', 5.599999904632568, 0.0f, 20.0);
        this.vanillaSpeed = ((dev/sober/setting/lite/NumberSetting) this.addSetting('vanilla-speed', new dev/sober/setting/lite/NumberSetting('Vanilla Speed', 5.599999904632568, 0.0f, 20.0).step(0.10000000149011612)));
        new dev/sober/setting/lite/NumberSetting('Strafe Speed', 1.600000023841858, 0.0f, 3.0);
        this.strafeSpeed = ((dev/sober/setting/lite/NumberSetting) this.addSetting('strafe-speed', new dev/sober/setting/lite/NumberSetting('Strafe Speed', 1.600000023841858, 0.0f, 3.0).step(0.10000000149011612)));
        new dev/sober/setting/lite/BooleanSetting('Speed Limit', 0);
        this.speedLimit = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('speed-limit', new dev/sober/setting/lite/BooleanSetting('Speed Limit', 0)));
        new dev/sober/setting/lite/NumberSetting('Timer', 1.0f, 0.009999999776482582, 10.0);
        this.timer = ((dev/sober/setting/lite/NumberSetting) this.addSetting('timer', new dev/sober/setting/lite/NumberSetting('Timer', 1.0f, 0.009999999776482582, 10.0).step(0.009999999776482582)));
        new dev/sober/setting/lite/BooleanSetting('In Liquids', 0);
        this.inLiquids = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('in-liquids', new dev/sober/setting/lite/BooleanSetting('In Liquids', 0)));
        new dev/sober/setting/lite/BooleanSetting('When Sneaking', 0);
        this.whenSneaking = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('when-sneaking', new dev/sober/setting/lite/BooleanSetting('When Sneaking', 0)));
        new dev/sober/setting/lite/BooleanSetting('Only On Ground', 0);
        this.onlyOnGround = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('only-on-ground', new dev/sober/setting/lite/BooleanSetting('Only On Ground', 0)));
        this.vanillaSpeed.visibleWhen([lambda: getAsBoolean(this)]);
        this.strafeSpeed.visibleWhen([lambda: getAsBoolean(this)]);
        this.speedLimit.visibleWhen([lambda: getAsBoolean(this)]);
        this.onlyOnGround.visibleWhen([lambda: getAsBoolean(this)]);
        this.mode.onChange([lambda: run(this)]);
        this.currentMode = this.createMode();
        return;
    }
    
     void onEnable() {
            // stack=4 locals=1 len=24
        this.currentMode = this.createMode();
        this.rubberband = 0;
        dev/sober/modules/Speed.active = this;
        this.currentMode.onActivate();
        this.on(dev/sober/event/impl/TickEvent.TYPE, dev/sober/event/Stage.PRE, [lambda: accept(this)]);
        this.on(dev/sober/event/impl/PacketReceiveNettyEvent.TYPE, [lambda: accept(this)]);
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=8
        dev/sober/modules/Speed.active = null;
        dev/sober/modules/Speed.timerMultiplier = 1.0f;
        this.currentMode.onDeactivate();
        return;
    }
    
    private SpeedMode createMode() {
            // stack=3 locals=1 len=15
        if (this.mode.is('Strafe') == 0) goto L23;
        new dev/sober/modules/speed/StrafeSpeedMode(this);
        goto L31;
          L23:
        new dev/sober/modules/speed/VanillaSpeedMode(this);
          L31:
        return new dev/sober/modules/speed/VanillaSpeedMode(this);
    }
    
    private void onPreTick(TickEvent tickEvent) {
            // stack=2 locals=3 len=26
        if (this.rubberband == 0) goto L19;
        this.rubberband = 0;
        this.currentMode.onRubberband();
          L19:
        o2 = net/minecraft/class_310.method_1551().field_1724;
        if (o2 != null) goto L37;
        dev/sober/modules/Speed.timerMultiplier = 1.0f;
        goto L53;
          L37:
        if (this.stopSpeed(o2) != 0) goto L53;
        this.currentMode.onTick(o2);
          L53:
        return;
    }
    
    private void onPacketReceive(PacketReceiveNettyEvent packetReceiveNettyEvent) {
            // stack=2 locals=5 len=37
        if ((packetReceiveNettyEvent.packet instanceof net/minecraft/class_2708) == 0) goto L18;
        this.rubberband = 1;
        goto L84;
          L18:
        o3 = packetReceiveNettyEvent.packet;
        if ((o3 instanceof net/minecraft/class_8042) == 0) goto L84;
        o2 = ((net/minecraft/class_8042) o3);
        o3 = o2.method_48324().iterator();
          L45:
        if (o3.hasNext() == 0) goto L84;
        o4 = ((net/minecraft/class_2596) o3.next());
        if ((o4 instanceof net/minecraft/class_2708) == 0) goto L81;
        this.rubberband = 1;
        goto L84;
          L81:
        goto L45;
          L84:
        return;
    }
    
     class_243 onSelfMove(class_746 class_746, class_243 class_243) {
            // stack=3 locals=5 len=43
        if (class_746 != net/minecraft/class_310.method_1551().field_1724) goto L81;
        if (this.stopSpeed(class_746) != 0) goto L81;
        f3 = this.timer.get();
        if (Float.compare(f3, 1.0f) == 0) goto L43;
        if (dev/sober/modules/Speed.isMoving(class_746) == 0) goto L43;
        goto L44;
          L43:
          L44:
        dev/sober/modules/Speed.timerMultiplier = 1.0f;
        o4 = this.currentMode.onMove(class_746, class_243);
        if (o4 == class_243) goto L78;
        if (class_243 != class_746.method_18798()) goto L78;
        class_746.method_18799(o4);
          L78:
        return o4;
          L81:
        return class_243;
    }
    
    private boolean stopSpeed(class_746 class_746) {
            // stack=2 locals=2 len=48
        if (class_746.method_6128() != 0) goto L21;
        if (class_746.method_6101() != 0) goto L21;
        if (class_746.method_5854() == null) goto L23;
          L21:
        return 1;
          L23:
        if (this.whenSneaking.get() != 0) goto L42;
        if (class_746.method_5715() == 0) goto L42;
        return 1;
          L42:
        if (this.onlyOnGround.get() == 0) goto L75;
        if (class_746.method_24828() != 0) goto L75;
        if (this.mode.is('Vanilla') == 0) goto L75;
        goto L104;
          L75:
        if (this.inLiquids.get() != 0) goto L103;
        if (class_746.method_5799() != 0) goto L99;
        if (class_746.method_5771() == 0) goto L103;
          L99:
        goto L104;
          L103:
          L104:
        return 0;
    }
    
    static boolean isMoving(class_746 class_746) {
            // stack=2 locals=1 len=14
        if (Float.compare(class_746.field_6250, 0.0f) != 0) goto L18;
        if (Float.compare(class_746.field_6212, 0.0f) == 0) goto L22;
          L18:
        goto L23;
          L22:
          L23:
        return 0;
    }
    
     double vanillaSpeed() {
            // stack=2 locals=1 len=5
        return (double) this.vanillaSpeed.get();
    }
    
     double strafeSpeed() {
            // stack=2 locals=1 len=5
        return (double) this.strafeSpeed.get();
    }
    
     boolean speedLimit() {
            // stack=1 locals=1 len=4
        return this.speedLimit.get();
    }
    
    private /*syn*/ void lambda$new$4() {
            // stack=2 locals=1 len=5
        this.currentMode = this.createMode();
        return;
    }
    
    private /*syn*/ boolean lambda$new$3() {
            // stack=2 locals=1 len=5
        return this.mode.is('Vanilla');
    }
    
    private /*syn*/ boolean lambda$new$2() {
            // stack=2 locals=1 len=5
        return this.mode.is('Strafe');
    }
    
    private /*syn*/ boolean lambda$new$1() {
            // stack=2 locals=1 len=5
        return this.mode.is('Strafe');
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=2 locals=1 len=5
        return this.mode.is('Vanilla');
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=3
        dev/sober/modules/Speed.timerMultiplier = 1.0f;
        return;
    }
}
