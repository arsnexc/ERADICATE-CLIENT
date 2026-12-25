// === dev/sober/modules/ElytraFly   (dev/sober/modules/ElytraFly.class)
final class ElytraFly extends dev/sober/module/BusModule {
    static ElytraFly active;
    private static final float ELYTRA_MAX_REPLACE_DURABILITY;
    final ModeSetting flightMode;
    final BooleanSetting autoTakeOff;
    final NumberSetting fallMultiplier;
    final NumberSetting horizontalSpeed;
    final NumberSetting verticalSpeed;
    final BooleanSetting acceleration;
    final NumberSetting accelerationStep;
    final NumberSetting accelerationMin;
    final BooleanSetting stopInWater;
    final BooleanSetting dontGoIntoUnloadedChunks;
    final BooleanSetting autoHover;
    final BooleanSetting noCrash;
    final NumberSetting crashLookAhead;
    final NumberSetting pitch40lowerBounds;
    final NumberSetting pitch40upperBounds;
    final NumberSetting pitch40rotationSpeedUp;
    final NumberSetting pitch40rotationSpeedDown;
    final BooleanSetting autoJump;
    final ModeSetting yawLockMode;
    final NumberSetting yaw;
    final BooleanSetting lockPitch;
    final NumberSetting pitch;
    final BooleanSetting restart;
    final NumberSetting restartDelay;
    final BooleanSetting sprint;
    final BooleanSetting manualTakeoff;
    final BooleanSetting replace;
    final NumberSetting replaceDurability;
    final ModeSetting chestSwap;
    final BooleanSetting autoReplenish;
    final NumberSetting replenishSlot;
    final BooleanSetting autoPilot;
    final BooleanSetting useFireworks;
    final NumberSetting autoPilotFireworkDelay;
    final NumberSetting autoPilotMinimumHeight;
    private ElytraFlightModes modeType;
    private ElytraFlightMode currentMode;
    private boolean modeRequestedDisable;
    private boolean positionPacketReceived;
    private boolean moveIsVelocity;
    private class_746 recastPlayer;
    private boolean previousGliding;
    private ListenerHandle groundListener;
    
     void <init>() {
            // stack=11 locals=1 len=702
        super('elytra-fly', 'Elytra Fly', 'Gives you more control over your elytra.', dev/sober/module/ModuleCategory.MOVEMENT);
        /* new java/lang/String[] */
        new array[0] = 'Vanilla';
        new array[1] = 'Pitch40';
        new array[2] = 'Bounce';
        'Mode' = new dev/sober/setting/lite/ModeSetting('Vanilla', 3, new array);
        this.flightMode = ((dev/sober/setting/lite/ModeSetting) 'mode'.addSetting(new dev/sober/setting/lite/ModeSetting{}, new dev/sober/setting/lite/ModeSetting{}));
        new dev/sober/setting/lite/BooleanSetting('Auto Take Off', 0);
        this.autoTakeOff = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('auto-take-off', new dev/sober/setting/lite/BooleanSetting('Auto Take Off', 0)));
        new dev/sober/setting/lite/NumberSetting('Fall Multiplier', 0.009999999776482582, 0.0f, 2.0f);
        this.fallMultiplier = ((dev/sober/setting/lite/NumberSetting) this.addSetting('fall-multiplier', new dev/sober/setting/lite/NumberSetting('Fall Multiplier', 0.009999999776482582, 0.0f, 2.0f).step(0.009999999776482582)));
        new dev/sober/setting/lite/NumberSetting('Horizontal Speed', 1.0f, 0.0f, 10.0);
        this.horizontalSpeed = ((dev/sober/setting/lite/NumberSetting) this.addSetting('horizontal-speed', new dev/sober/setting/lite/NumberSetting('Horizontal Speed', 1.0f, 0.0f, 10.0).step(0.10000000149011612)));
        new dev/sober/setting/lite/NumberSetting('Vertical Speed', 1.0f, 0.0f, 10.0);
        this.verticalSpeed = ((dev/sober/setting/lite/NumberSetting) this.addSetting('vertical-speed', new dev/sober/setting/lite/NumberSetting('Vertical Speed', 1.0f, 0.0f, 10.0).step(0.10000000149011612)));
        new dev/sober/setting/lite/BooleanSetting('Acceleration', 0);
        this.acceleration = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('acceleration', new dev/sober/setting/lite/BooleanSetting('Acceleration', 0)));
        new dev/sober/setting/lite/NumberSetting('Acceleration Step', 1.0f, 0.10000000149011612, 5.0);
        this.accelerationStep = ((dev/sober/setting/lite/NumberSetting) this.addSetting('acceleration-step', new dev/sober/setting/lite/NumberSetting('Acceleration Step', 1.0f, 0.10000000149011612, 5.0).step(0.10000000149011612)));
        new dev/sober/setting/lite/NumberSetting('Acceleration Start', 0.0f, 0.0f, 10.0);
        this.accelerationMin = ((dev/sober/setting/lite/NumberSetting) this.addSetting('acceleration-start', new dev/sober/setting/lite/NumberSetting('Acceleration Start', 0.0f, 0.0f, 10.0).step(0.10000000149011612)));
        new dev/sober/setting/lite/BooleanSetting('Stop In Water', 1);
        this.stopInWater = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('stop-in-water', new dev/sober/setting/lite/BooleanSetting('Stop In Water', 1)));
        new dev/sober/setting/lite/BooleanSetting('No Unloaded Chunks', 1);
        this.dontGoIntoUnloadedChunks = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('no-unloaded-chunks', new dev/sober/setting/lite/BooleanSetting('No Unloaded Chunks', 1)));
        new dev/sober/setting/lite/BooleanSetting('Auto Hover', 0);
        this.autoHover = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('auto-hover', new dev/sober/setting/lite/BooleanSetting('Auto Hover', 0)));
        new dev/sober/setting/lite/BooleanSetting('No Crash', 0);
        this.noCrash = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('no-crash', new dev/sober/setting/lite/BooleanSetting('No Crash', 0)));
        new dev/sober/setting/lite/NumberSetting('Crash Look Ahead', 5.0, 1.0f, 15.0);
        this.crashLookAhead = ((dev/sober/setting/lite/NumberSetting) this.addSetting('crash-look-ahead', new dev/sober/setting/lite/NumberSetting('Crash Look Ahead', 5.0, 1.0f, 15.0).step(1.0f)));
        new dev/sober/setting/lite/NumberSetting('Pitch40 Lower Bounds', 180.0, -128.0, 360.0);
        this.pitch40lowerBounds = ((dev/sober/setting/lite/NumberSetting) this.addSetting('pitch40-lower-bounds', new dev/sober/setting/lite/NumberSetting('Pitch40 Lower Bounds', 180.0, -128.0, 360.0).step(1.0f)));
        new dev/sober/setting/lite/NumberSetting('Pitch40 Upper Bounds', 220.0, -128.0, 360.0);
        this.pitch40upperBounds = ((dev/sober/setting/lite/NumberSetting) this.addSetting('pitch40-upper-bounds', new dev/sober/setting/lite/NumberSetting('Pitch40 Upper Bounds', 220.0, -128.0, 360.0).step(1.0f)));
        new dev/sober/setting/lite/NumberSetting('Pitch40 Rotate Speed Up', 5.449999809265137, 1.0f, 20.0);
        this.pitch40rotationSpeedUp = ((dev/sober/setting/lite/NumberSetting) this.addSetting('pitch40-rotate-speed-up', new dev/sober/setting/lite/NumberSetting('Pitch40 Rotate Speed Up', 5.449999809265137, 1.0f, 20.0).step(0.05000000074505806)));
        new dev/sober/setting/lite/NumberSetting('Pitch40 Rotate Speed Down', 0.8999999761581421, 0.5, 2.0f);
        this.pitch40rotationSpeedDown = ((dev/sober/setting/lite/NumberSetting) this.addSetting('pitch40-rotate-speed-down', new dev/sober/setting/lite/NumberSetting('Pitch40 Rotate Speed Down', 0.8999999761581421, 0.5, 2.0f).step(0.05000000074505806)));
        new dev/sober/setting/lite/BooleanSetting('Auto Jump', 1);
        this.autoJump = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('auto-jump', new dev/sober/setting/lite/BooleanSetting('Auto Jump', 1)));
        /* new java/lang/String[] */
        new array[0] = 'Smart';
        new array[1] = 'Simple';
        new array[2] = 'None';
        'Yaw Lock' = new dev/sober/setting/lite/ModeSetting('Smart', 3, new array);
        this.yawLockMode = ((dev/sober/setting/lite/ModeSetting) 'yaw-lock'.addSetting(new dev/sober/setting/lite/ModeSetting{}, new dev/sober/setting/lite/ModeSetting{}));
        new dev/sober/setting/lite/NumberSetting('Yaw', 0.0f, 0.0f, 360.0);
        this.yaw = ((dev/sober/setting/lite/NumberSetting) this.addSetting('yaw', new dev/sober/setting/lite/NumberSetting('Yaw', 0.0f, 0.0f, 360.0).step(1.0f)));
        new dev/sober/setting/lite/BooleanSetting('Pitch Lock', 1);
        this.lockPitch = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('pitch-lock', new dev/sober/setting/lite/BooleanSetting('Pitch Lock', 1)));
        new dev/sober/setting/lite/NumberSetting('Pitch', 85.0, 0.0f, 90.0);
        this.pitch = ((dev/sober/setting/lite/NumberSetting) this.addSetting('pitch', new dev/sober/setting/lite/NumberSetting('Pitch', 85.0, 0.0f, 90.0).step(1.0f)));
        new dev/sober/setting/lite/BooleanSetting('Restart', 1);
        this.restart = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('restart', new dev/sober/setting/lite/BooleanSetting('Restart', 1)));
        new dev/sober/setting/lite/NumberSetting('Restart Delay', 7.0, 0.0f, 20.0);
        this.restartDelay = ((dev/sober/setting/lite/NumberSetting) this.addSetting('restart-delay', new dev/sober/setting/lite/NumberSetting('Restart Delay', 7.0, 0.0f, 20.0).step(1.0f)));
        new dev/sober/setting/lite/BooleanSetting('Sprint Constantly', 1);
        this.sprint = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('sprint-constantly', new dev/sober/setting/lite/BooleanSetting('Sprint Constantly', 1)));
        new dev/sober/setting/lite/BooleanSetting('Manual Takeoff', 0);
        this.manualTakeoff = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('manual-takeoff', new dev/sober/setting/lite/BooleanSetting('Manual Takeoff', 0)));
        new dev/sober/setting/lite/BooleanSetting('Elytra Replace', 0);
        this.replace = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('elytra-replace', new dev/sober/setting/lite/BooleanSetting('Elytra Replace', 0)));
        new dev/sober/setting/lite/NumberSetting('Replace Durability', 2.0f, 1.0f, 431.0);
        this.replaceDurability = ((dev/sober/setting/lite/NumberSetting) this.addSetting('replace-durability', new dev/sober/setting/lite/NumberSetting('Replace Durability', 2.0f, 1.0f, 431.0).step(1.0f)));
        /* new java/lang/String[] */
        new array[0] = 'Always';
        new array[1] = 'Never';
        new array[2] = 'WaitForGround';
        'Chest Swap' = new dev/sober/setting/lite/ModeSetting('Never', 3, new array);
        this.chestSwap = ((dev/sober/setting/lite/ModeSetting) 'chest-swap'.addSetting(new dev/sober/setting/lite/ModeSetting{}, new dev/sober/setting/lite/ModeSetting{}));
        new dev/sober/setting/lite/BooleanSetting('Replenish Fireworks', 0);
        this.autoReplenish = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('replenish-fireworks', new dev/sober/setting/lite/BooleanSetting('Replenish Fireworks', 0)));
        new dev/sober/setting/lite/NumberSetting('Replenish Slot', 9.0, 1.0f, 9.0);
        this.replenishSlot = ((dev/sober/setting/lite/NumberSetting) this.addSetting('replenish-slot', new dev/sober/setting/lite/NumberSetting('Replenish Slot', 9.0, 1.0f, 9.0).step(1.0f)));
        new dev/sober/setting/lite/BooleanSetting('Auto Pilot', 0);
        this.autoPilot = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('auto-pilot', new dev/sober/setting/lite/BooleanSetting('Auto Pilot', 0)));
        new dev/sober/setting/lite/BooleanSetting('Use Fireworks', 0);
        this.useFireworks = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('use-fireworks', new dev/sober/setting/lite/BooleanSetting('Use Fireworks', 0)));
        new dev/sober/setting/lite/NumberSetting('Firework Delay', 8.0, 1.0f, 20.0);
        this.autoPilotFireworkDelay = ((dev/sober/setting/lite/NumberSetting) this.addSetting('firework-delay', new dev/sober/setting/lite/NumberSetting('Firework Delay', 8.0, 1.0f, 20.0).step(0.5)));
        new dev/sober/setting/lite/NumberSetting('Minimum Height', 120.0, -128.0, 260.0);
        this.autoPilotMinimumHeight = ((dev/sober/setting/lite/NumberSetting) this.addSetting('minimum-height', new dev/sober/setting/lite/NumberSetting('Minimum Height', 120.0, -128.0, 260.0).step(1.0f)));
        this.modeType = dev/sober/modules/elytrafly/ElytraFlightModes.Vanilla;
        this.usesNotifications();
        this.flightMode.onChange([lambda: run(this)]);
        this.autoTakeOff.visibleWhen([lambda: getAsBoolean(this)]);
        this.fallMultiplier.visibleWhen([lambda: getAsBoolean(this)]);
        this.horizontalSpeed.visibleWhen([lambda: getAsBoolean(this)]);
        this.verticalSpeed.visibleWhen([lambda: getAsBoolean(this)]);
        this.acceleration.visibleWhen([lambda: getAsBoolean(this)]);
        this.accelerationStep.visibleWhen([lambda: getAsBoolean(this)]);
        this.accelerationMin.visibleWhen([lambda: getAsBoolean(this)]);
        this.stopInWater.visibleWhen([lambda: getAsBoolean(this)]);
        this.autoHover.visibleWhen([lambda: getAsBoolean(this)]);
        this.noCrash.visibleWhen([lambda: getAsBoolean(this)]);
        this.crashLookAhead.visibleWhen([lambda: getAsBoolean(this)]);
        this.pitch40lowerBounds.visibleWhen([lambda: getAsBoolean(this)]);
        this.pitch40upperBounds.visibleWhen([lambda: getAsBoolean(this)]);
        this.pitch40rotationSpeedUp.visibleWhen([lambda: getAsBoolean(this)]);
        this.pitch40rotationSpeedDown.visibleWhen([lambda: getAsBoolean(this)]);
        this.autoJump.visibleWhen([lambda: getAsBoolean(this)]);
        this.yawLockMode.visibleWhen([lambda: getAsBoolean(this)]);
        this.yaw.visibleWhen([lambda: getAsBoolean(this)]);
        this.lockPitch.visibleWhen([lambda: getAsBoolean(this)]);
        this.pitch.visibleWhen([lambda: getAsBoolean(this)]);
        this.restart.visibleWhen([lambda: getAsBoolean(this)]);
        this.restartDelay.visibleWhen([lambda: getAsBoolean(this)]);
        this.sprint.visibleWhen([lambda: getAsBoolean(this)]);
        this.manualTakeoff.visibleWhen([lambda: getAsBoolean(this)]);
        java/util/Objects.requireNonNull(this.replace);
        this.replaceDurability.visibleWhen([lambda: getAsBoolean(this.replace)]);
        java/util/Objects.requireNonNull(this.autoReplenish);
        this.replenishSlot.visibleWhen([lambda: getAsBoolean(this.autoReplenish)]);
        this.autoPilot.visibleWhen([lambda: getAsBoolean(this)]);
        this.useFireworks.visibleWhen([lambda: getAsBoolean(this)]);
        this.autoPilotFireworkDelay.visibleWhen([lambda: getAsBoolean(this)]);
        this.autoPilotMinimumHeight.visibleWhen([lambda: getAsBoolean(this)]);
        return;
    }
    
     boolean persistEnabled() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
    private boolean steerableMode() {
            // stack=2 locals=1 len=14
        if (this.flightMode.is('Pitch40') != 0) goto L28;
        if (this.flightMode.is('Bounce') != 0) goto L28;
        goto L29;
          L28:
          L29:
        return 0;
    }
    
     ElytraFlightModes flightModeType() {
            // stack=1 locals=1 len=3
        return this.modeType;
    }
    
     void onEnable() {
            // stack=5 locals=3 len=100
        o1 = net/minecraft/class_310.method_1551();
        o2 = o1.field_1724;
        if (o2 != null) goto L20;
        this.requestDisable();
        goto L231;
          L20:
        this.cancelGroundListener();
        this.modeRequestedDisable = 0;
        this.positionPacketReceived = 0;
        this.moveIsVelocity = 0;
        this.recastPlayer = o2;
        this.previousGliding = o2.method_6128();
        this.modeType = dev/sober/modules/elytrafly/ElytraFlightModes.valueOf(this.flightMode.get());
        this.currentMode = this.createMode(this.modeType);
        this.currentMode.onActivate();
        if (this.modeRequestedDisable != 0) goto L231;
        if (this.chestSwap.is('Always') != 0) goto L118;
        if (this.chestSwap.is('WaitForGround') == 0) goto L137;
          L118:
        if (o2.method_6118(net/minecraft/class_1304.field_6174).method_7909() == net/minecraft/class_1802.field_8833) goto L137;
        dev/sober/modules/elytrafly/ElytraFlyInventory.chestSwap();
          L137:
        dev/sober/modules/ElytraFly.active = this;
        this.on(dev/sober/event/impl/PlayerMoveEvent.TYPE, dev/sober/event/Stage.PRE, dev/sober/event/EventPriority.HIGHEST, [lambda: accept(this)]);
        this.on(dev/sober/event/impl/PlayerMoveEvent.TYPE, [lambda: accept(this)]);
        this.on(dev/sober/event/impl/TickEvent.TYPE, dev/sober/event/Stage.PRE, [lambda: accept(this)]);
        this.on(dev/sober/event/impl/TickEvent.TYPE, dev/sober/event/Stage.POST, [lambda: accept(this)]);
        this.on(dev/sober/event/impl/PacketSendEvent.TYPE, [lambda: accept(this)]);
        this.on(dev/sober/event/impl/PacketReceiveNettyEvent.TYPE, [lambda: accept(this)]);
          L231:
        return;
    }
    
     void onDisable() {
            // stack=2 locals=5 len=63
        o1 = net/minecraft/class_310.method_1551();
        o2 = o1.field_1724;
        o3 = this.currentMode;
        this.currentMode = null;
        if (o2 == null) goto L100;
        if (o3 == null) goto L100;
        if (this.autoPilot.get() == 0) goto L48;
        o1.field_1690.field_1894.method_23481(0);
          L48:
        if (this.chestSwap.is('Always') == 0) goto L83;
        if (o2.method_6118(net/minecraft/class_1304.field_6174).method_7909() != net/minecraft/class_1802.field_8833) goto L83;
        dev/sober/modules/elytrafly/ElytraFlyInventory.chestSwap();
        goto L100;
          L83:
        if (this.chestSwap.is('WaitForGround') == 0) goto L100;
        this.enableGroundListener();
          L100:
        if (o3 == null) goto L108;
        o3.onDeactivate();
          L108:
        dev/sober/modules/ElytraFly.active = null;
        this.recastPlayer = null;
        goto L134;
        o4 = <stack-empty>;
        dev/sober/modules/ElytraFly.active = null;
        this.recastPlayer = null;
        throw o4;
          L134:
        return;
    }
    
    private void onModeChanged() {
            // stack=3 locals=1 len=27
        this.modeType = dev/sober/modules/elytrafly/ElytraFlightModes.valueOf(this.flightMode.get());
        if (this.isEnabled() == 0) goto L40;
        if (this.currentMode == null) goto L40;
        this.currentMode = this.createMode(this.modeType);
          L40:
        if (this.modeType != dev/sober/modules/elytrafly/ElytraFlightModes.Pitch40) goto L58;
        this.autoPilot.set(0);
          L58:
        return;
    }
    
    private ElytraFlightMode createMode(ElytraFlightModes elytraFlightModes) {
            // stack=4 locals=2 len=26
        switch (dev/sober/modules/ElytraFly$1.$SwitchMap$dev$sober$modules$elytrafly$ElytraFlightModes[elytraFlightModes.ordinal()]) {
          // (switch bodies unparsed)
        }
          L36:
        new java/lang/MatchException(null, null);
        throw new java/lang/MatchException(null, null);
          L46:
        new dev/sober/modules/elytrafly/VanillaMode(this);
        goto L76;
          L57:
        new dev/sober/modules/elytrafly/Pitch40Mode(this);
        goto L76;
          L68:
        new dev/sober/modules/elytrafly/BounceMode(this);
          L76:
        return new dev/sober/modules/elytrafly/BounceMode(this);
    }
    
     void disableFromMode() {
            // stack=2 locals=1 len=6
        this.modeRequestedDisable = 1;
        this.requestDisable();
        return;
    }
    
    private void onPreTick(TickEvent tickEvent) {
            // stack=2 locals=4 len=29
        o2 = net/minecraft/class_310.method_1551();
        if (o2.field_1724 == null) goto L54;
        if (o2.field_1687 == null) goto L54;
        o3 = this.currentMode;
        if (o3 == null) goto L51;
        if (this.positionPacketReceived == 0) goto L47;
        this.positionPacketReceived = 0;
        o3.zeroAcceleration();
        o3.onPositionPacket();
          L47:
        o3.onPreTick();
          L51:
        goto L58;
          L54:
        this.requestDisable();
          L58:
        return;
    }
    
    private void onPostTick(TickEvent tickEvent) {
            // stack=1 locals=3 len=11
        o2 = this.currentMode;
        if (net/minecraft/class_310.method_1551().field_1724 == null) goto L22;
        if (o2 == null) goto L22;
        o2.onTick();
          L22:
        return;
    }
    
    private void onPacketSend(PacketSendEvent packetSendEvent) {
            // stack=2 locals=4 len=18
        o2 = net/minecraft/class_310.method_1551();
        o3 = this.currentMode;
        if (o2.method_18854() == 0) goto L35;
        if (o2.field_1724 == null) goto L35;
        if (o3 == null) goto L35;
        o3.onPacketSend(packetSendEvent.packet);
          L35:
        return;
    }
    
    private void onPacketReceive(PacketReceiveNettyEvent packetReceiveNettyEvent) {
            // stack=2 locals=2 len=8
        if ((packetReceiveNettyEvent.packet instanceof net/minecraft/class_2708) == 0) goto L15;
        this.positionPacketReceived = 1;
          L15:
        return;
    }
    
    private void captureMoveAliasing(PlayerMoveEvent playerMoveEvent) {
            // stack=5 locals=4 len=36
        o2 = net/minecraft/class_310.method_1551().field_1724;
        if (o2 != null) goto L19;
        this.moveIsVelocity = 0;
        goto L69;
          L19:
        o3 = o2.method_18798();
        if (Double.compare(o3.field_1352, playerMoveEvent.x) != 0) goto L65;
        if (Double.compare(o3.field_1351, playerMoveEvent.y) != 0) goto L65;
        if (Double.compare(o3.field_1350, playerMoveEvent.z) != 0) goto L65;
        goto L66;
          L65:
          L66:
        1.moveIsVelocity = 0;
          L69:
        return;
    }
    
    private void onPlayerMove(PlayerMoveEvent playerMoveEvent) {
            // stack=11 locals=12 len=361
        i2 = this.moveIsVelocity;
        this.moveIsVelocity = 0;
        o3 = net/minecraft/class_310.method_1551();
        o4 = o3.field_1724;
        o5 = this.currentMode;
        if (o4 == null) goto L829;
        if (o3.field_1687 == null) goto L829;
        if (o5 == null) goto L829;
        if (o4.method_6118(net/minecraft/class_1304.field_6174).method_57826(net/minecraft/class_9334.field_54197) == 0) goto L829;
        o5.autoTakeoff();
        if (this.modeType != dev/sober/modules/elytrafly/ElytraFlightModes.Bounce) goto L79;
        goto L80;
          L79:
          L80:
        i6 = 0;
        if (o4.method_6128() == 0) goto L381;
        if (i6 != 0) goto L226;
        o5.velX = 0.0;
        o5.velY = playerMoveEvent.y;
        o5.velZ = 0.0;
        o5.forward = net/minecraft/class_243.method_1030(0.0f, o4.method_36454()).method_1021(0.1);
        o5.right = net/minecraft/class_243.method_1030(0.0f, o4.method_36454() + 90.0).method_1021(0.1);
        if (o4.method_5799() == 0) goto L199;
        if (this.stopInWater.get() == 0) goto L199;
        new net/minecraft/class_2848(o4, net/minecraft/class_2848$class_2849.field_12982);
        o4.field_3944.method_52787(new net/minecraft/class_2848(o4, net/minecraft/class_2848$class_2849.field_12982));
        return;
          L199:
        o5.handleFallMultiplier();
        o5.handleAutopilot();
        o5.handleAcceleration();
        o5.handleHorizontalSpeed(playerMoveEvent);
        o5.handleVerticalSpeed(playerMoveEvent);
          L226:
        i7 = (int) o4.method_23317() + o5.velX / 16.0;
        i8 = (int) o4.method_23321() + o5.velZ / 16.0;
        if (this.dontGoIntoUnloadedChunks.get() == 0) goto L341;
        if (o3.field_1687.method_2935().method_12123(i7, i8) == 0) goto L319;
        if (i6 != 0) goto L368;
        dev/sober/modules/ElytraFly.setMovement(o4, i2, playerMoveEvent, o5.velX, o5.velY, o5.velZ);
        goto L368;
          L319:
        o5.zeroAcceleration();
        dev/sober/modules/ElytraFly.setMovement(o4, i2, playerMoveEvent, 0.0, o5.velY, 0.0);
        goto L368;
          L341:
        if (i6 != 0) goto L368;
        dev/sober/modules/ElytraFly.setMovement(o4, i2, playerMoveEvent, o5.velX, o5.velY, o5.velZ);
          L368:
        if (i6 != 0) goto L378;
        o5.onPlayerMove();
          L378:
        goto L411;
          L381:
        if (o5.lastForwardPressed == 0) goto L411;
        if (i6 != 0) goto L411;
        o3.field_1690.field_1894.method_23481(0);
        o5.lastForwardPressed = 0;
          L411:
        if (this.noCrash.get() == 0) goto L549;
        if (o4.method_6128() == 0) goto L549;
        if (i6 != 0) goto L549;
        i7 = o4.method_73189();
        i8 = i7.method_1019(o4.method_18798().method_1029().method_1021((double) this.crashLookAhead.getInt()));
        new net/minecraft/class_243(i8.field_1352, o4.method_23318(), i8.field_1350);
        new net/minecraft/class_3959(i7, new net/minecraft/class_243(i8.field_1352, o4.method_23318(), i8.field_1350), net/minecraft/class_3959$class_3960.field_17558, net/minecraft/class_3959$class_242.field_1348, o4);
        o9 = new net/minecraft/class_3959(i7, new net/minecraft/class_243(i8.field_1352, o4.method_23318(), i8.field_1350), net/minecraft/class_3959$class_3960.field_17558, net/minecraft/class_3959$class_242.field_1348, o4);
        o10 = o3.field_1687.method_17742(o9);
        if (o10 == null) goto L549;
        if (o10.method_17783() != net/minecraft/class_239$class_240.field_1332) goto L549;
        dev/sober/modules/ElytraFly.setMovement(o4, i2, playerMoveEvent, 0.0, o5.velY, 0.0);
          L549:
        if (this.autoHover.get() == 0) goto L829;
        if (o4.field_3913.field_54155.comp_3164() == 0) goto L829;
        if (dev/sober/modules/ElytraFly.isFreecamActive() != 0) goto L829;
        if (o4.method_6128() == 0) goto L829;
        if (i6 != 0) goto L829;
        i7 = o4.method_24515().method_10074();
        i8 = o3.field_1687.method_8320(i7);
        o9 = o3.field_1687.method_8320(i7.method_10074());
        if (((dev/sober/mixin/BlockCollisionAccessor) i8.method_26204()).sober$elytraFlyHasCollision() != 0) goto L654;
        if (i8.method_26227().method_15769() != 0) goto L658;
          L654:
        goto L659;
          L658:
          L659:
        o10 = 0;
        if (((dev/sober/mixin/BlockCollisionAccessor) o9.method_26204()).sober$elytraFlyHasCollision() != 0) goto L688;
        if (o9.method_26227().method_15769() != 0) goto L692;
          L688:
        goto L693;
          L692:
          L693:
        i11 = 0;
        if (o10 != 0) goto L742;
        if (i11 == 0) goto L742;
        dev/sober/modules/ElytraFly.setMovement(o4, i2, playerMoveEvent, playerMoveEvent.x, -0.10000000149011612, playerMoveEvent.z);
        o4.method_36457(net/minecraft/class_3532.method_15363(o4.method_61414(0.0f), -50.0, 20.0));
          L742:
        if (o10 == 0) goto L829;
        dev/sober/modules/ElytraFly.setMovement(o4, i2, playerMoveEvent, playerMoveEvent.x, -0.029999999329447746, playerMoveEvent.z);
        o4.method_36457(net/minecraft/class_3532.method_15363(o4.method_61414(0.0f), -50.0, 20.0));
        if (Double.compare(o4.method_73189().field_1351, (double) (float) i7.method_10264() + 1.340000033378601) > 0) goto L829;
        dev/sober/modules/ElytraFly.setMovement(o4, i2, playerMoveEvent, playerMoveEvent.x, 0.0, playerMoveEvent.z);
        o4.method_5660(0);
          L829:
        return;
    }
    
    private static void setMovement(class_746 class_746, boolean boolean, PlayerMoveEvent playerMoveEvent, double double, double double2, double double3) {
            // stack=7 locals=9 len=17
        playerMoveEvent.x = double;
        playerMoveEvent.y = double2;
        playerMoveEvent.z = double3;
        if (boolean == 0) goto L30;
        class_746.method_18800(double, double2, double3);
          L30:
        return;
    }
    
     boolean modifyFallFlying(class_746 class_746, boolean boolean) {
            // stack=2 locals=5 len=31
        i3 = boolean;
        if (class_746 == this.recastPlayer) goto L20;
        this.recastPlayer = class_746;
        this.previousGliding = 0;
          L20:
        i4 = this.previousGliding;
        this.previousGliding = i3;
        if (i4 == 0) goto L57;
        if (i3 != 0) goto L57;
        if (this.modeType != dev/sober/modules/elytrafly/ElytraFlightModes.Bounce) goto L57;
        goto L58;
          L57:
          L58:
        return i3;
    }
    
    private void enableGroundListener() {
            // stack=6 locals=1 len=13
        if (this.groundListener != null) goto L30;
        this.groundListener = dev/sober/event/impl/PlayerMoveEvent.TYPE.listen(this, dev/sober/event/Stage.PRE, dev/sober/event/EventPriority.NORMAL, [lambda: accept(this)]);
          L30:
        return;
    }
    
    private void cancelGroundListener() {
            // stack=2 locals=1 len=10
        if (this.groundListener == null) goto L19;
        this.groundListener.unregister();
        this.groundListener = null;
          L19:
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
    
    private /*syn*/ void lambda$enableGroundListener$22(PlayerMoveEvent playerMoveEvent) {
            // stack=2 locals=3 len=18
        o2 = net/minecraft/class_310.method_1551().field_1724;
        if (o2 == null) goto L41;
        if (o2.method_24828() == 0) goto L41;
        if (o2.method_6118(net/minecraft/class_1304.field_6174).method_7909() != net/minecraft/class_1802.field_8833) goto L41;
        dev/sober/modules/elytrafly/ElytraFlyInventory.chestSwap();
        this.cancelGroundListener();
          L41:
        return;
    }
    
    private /*syn*/ boolean lambda$new$21() {
            // stack=1 locals=1 len=11
        if (this.autoPilot.get() == 0) goto L21;
        if (this.steerableMode() == 0) goto L21;
        goto L22;
          L21:
          L22:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$20() {
            // stack=1 locals=1 len=11
        if (this.useFireworks.get() == 0) goto L21;
        if (this.steerableMode() == 0) goto L21;
        goto L22;
          L21:
          L22:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$19() {
            // stack=1 locals=1 len=11
        if (this.autoPilot.get() == 0) goto L21;
        if (this.steerableMode() == 0) goto L21;
        goto L22;
          L21:
          L22:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$18() {
            // stack=2 locals=1 len=5
        return this.flightMode.is('Bounce');
    }
    
    private /*syn*/ boolean lambda$new$17() {
            // stack=2 locals=1 len=5
        return this.flightMode.is('Bounce');
    }
    
    private /*syn*/ boolean lambda$new$16() {
            // stack=2 locals=1 len=13
        if (this.flightMode.is('Bounce') == 0) goto L26;
        if (this.restart.get() == 0) goto L26;
        goto L27;
          L26:
          L27:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$15() {
            // stack=2 locals=1 len=5
        return this.flightMode.is('Bounce');
    }
    
    private /*syn*/ boolean lambda$new$14() {
            // stack=2 locals=1 len=13
        if (this.flightMode.is('Bounce') == 0) goto L26;
        if (this.lockPitch.get() == 0) goto L26;
        goto L27;
          L26:
          L27:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$13() {
            // stack=2 locals=1 len=5
        return this.flightMode.is('Bounce');
    }
    
    private /*syn*/ boolean lambda$new$12() {
            // stack=2 locals=1 len=14
        if (this.flightMode.is('Bounce') == 0) goto L29;
        if (this.yawLockMode.is('Simple') == 0) goto L29;
        goto L30;
          L29:
          L30:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$11() {
            // stack=2 locals=1 len=5
        return this.flightMode.is('Bounce');
    }
    
    private /*syn*/ boolean lambda$new$10() {
            // stack=2 locals=1 len=5
        return this.flightMode.is('Bounce');
    }
    
    private /*syn*/ boolean lambda$new$9() {
            // stack=2 locals=1 len=5
        return this.flightMode.is('Pitch40');
    }
    
    private /*syn*/ boolean lambda$new$8() {
            // stack=2 locals=1 len=5
        return this.flightMode.is('Pitch40');
    }
    
    private /*syn*/ boolean lambda$new$7() {
            // stack=2 locals=1 len=5
        return this.flightMode.is('Pitch40');
    }
    
    private /*syn*/ boolean lambda$new$6() {
            // stack=2 locals=1 len=5
        return this.flightMode.is('Pitch40');
    }
    
    private /*syn*/ boolean lambda$new$5() {
            // stack=2 locals=1 len=13
        if (this.noCrash.get() == 0) goto L26;
        if (this.flightMode.is('Bounce') != 0) goto L26;
        goto L27;
          L26:
          L27:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$4() {
            // stack=2 locals=1 len=9
        if (this.flightMode.is('Bounce') != 0) goto L16;
        goto L17;
          L16:
          L17:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$3() {
            // stack=2 locals=1 len=9
        if (this.flightMode.is('Bounce') != 0) goto L16;
        goto L17;
          L16:
          L17:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$2() {
            // stack=2 locals=1 len=9
        if (this.flightMode.is('Bounce') != 0) goto L16;
        goto L17;
          L16:
          L17:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$1() {
            // stack=1 locals=1 len=11
        if (this.steerableMode() == 0) goto L21;
        if (this.acceleration.get() == 0) goto L21;
        goto L22;
          L21:
          L22:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=1 locals=1 len=11
        if (this.steerableMode() == 0) goto L21;
        if (this.acceleration.get() == 0) goto L21;
        goto L22;
          L21:
          L22:
        return 0;
    }
}
