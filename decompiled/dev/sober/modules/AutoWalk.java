// === dev/sober/modules/AutoWalk   (dev/sober/modules/AutoWalk.class)
final class AutoWalk extends dev/sober/module/BusModule {
    private final ModeSetting direction;
    private final BooleanSetting disableOnInput;
    private final BooleanSetting disableOnY;
    private final BooleanSetting waitForChunks;
    
     void <init>() {
            // stack=11 locals=1 len=75
        super('auto-walk', 'Auto Walk', 'Automatically walks forward.', dev/sober/module/ModuleCategory.MOVEMENT);
        /* new java/lang/String[] */
        new array[0] = 'Forwards';
        new array[1] = 'Backwards';
        new array[2] = 'Left';
        new array[3] = 'Right';
        'Simple Direction' = new dev/sober/setting/lite/ModeSetting('Forwards', 4, new array);
        this.direction = ((dev/sober/setting/lite/ModeSetting) 'simple-direction'.addSetting(new dev/sober/setting/lite/ModeSetting{}, new dev/sober/setting/lite/ModeSetting{}));
        new dev/sober/setting/lite/BooleanSetting('Disable On Input', 0);
        this.disableOnInput = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('disable-on-input', new dev/sober/setting/lite/BooleanSetting('Disable On Input', 0)));
        new dev/sober/setting/lite/BooleanSetting('Disable On Y Change', 0);
        this.disableOnY = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('disable-on-y-change', new dev/sober/setting/lite/BooleanSetting('Disable On Y Change', 0)));
        new dev/sober/setting/lite/BooleanSetting('No Unloaded Chunks', 1);
        this.waitForChunks = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('no-unloaded-chunks', new dev/sober/setting/lite/BooleanSetting('No Unloaded Chunks', 1)));
        this.direction.onChange([lambda: run(this)]);
        return;
    }
    
     boolean persistEnabled() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     void onEnable() {
            // stack=5 locals=1 len=23
        this.on(dev/sober/event/impl/TickEvent.TYPE, dev/sober/event/Stage.PRE, dev/sober/event/EventPriority.HIGH, [lambda: accept(this)]);
        this.on(dev/sober/event/impl/KeyInputEvent.TYPE, [lambda: accept(this)]);
        this.on(dev/sober/event/impl/MouseInputEvent.TYPE, [lambda: accept(this)]);
        this.on(dev/sober/event/impl/PlayerMoveEvent.TYPE, [lambda: accept(this)]);
        return;
    }
    
     void onDisable() {
            // stack=0 locals=1 len=2
        dev/sober/modules/AutoWalk.releaseKeys();
        return;
    }
    
    private void onPreTick(TickEvent tickEvent) {
            // stack=4 locals=4 len=30
        o2 = net/minecraft/class_310.method_1551();
        o3 = o2.field_1724;
        if (o3 == null) goto L61;
        if (o2.field_1687 == null) goto L61;
        if (this.disableOnY.get() == 0) goto L49;
        if (Double.compare(o3.field_6036, o3.method_23318()) == 0) goto L49;
        this.requestDisable();
        goto L61;
          L49:
        this.keyFor(o2.field_1690).method_23481(1);
          L61:
        return;
    }
    
    private void onKey(KeyInputEvent keyInputEvent) {
            // stack=5 locals=4 len=58
        if (keyInputEvent.action != 1) goto L123;
        if (this.disableOnInput.get() == 0) goto L123;
        if (keyInputEvent.key == 1) goto L123;
        o2 = net/minecraft/class_310.method_1551().field_1690;
        new net/minecraft/class_11908(keyInputEvent.key, keyInputEvent.scancode, keyInputEvent.mods);
        o3 = new net/minecraft/class_11908(keyInputEvent.key, keyInputEvent.scancode, keyInputEvent.mods);
        if (o2.field_1894.method_1417(o3) != 0) goto L119;
        if (o2.field_1881.method_1417(o3) != 0) goto L119;
        if (o2.field_1913.method_1417(o3) != 0) goto L119;
        if (o2.field_1849.method_1417(o3) != 0) goto L119;
        if (o2.field_1832.method_1417(o3) != 0) goto L119;
        if (o2.field_1903.method_1417(o3) == 0) goto L123;
          L119:
        this.onMovementInput();
          L123:
        return;
    }
    
    private void onMouseButton(MouseInputEvent mouseInputEvent) {
            // stack=10 locals=4 len=57
        if (mouseInputEvent.action != 1) goto L120;
        if (this.disableOnInput.get() == 0) goto L120;
        o2 = net/minecraft/class_310.method_1551().field_1690;
        new net/minecraft/class_11910(mouseInputEvent.button, mouseInputEvent.mods);
        new net/minecraft/class_11909(0.0, 0.0, new net/minecraft/class_11910(mouseInputEvent.button, mouseInputEvent.mods));
        o3 = new net/minecraft/class_11909(0.0, 0.0, new net/minecraft/class_11910(mouseInputEvent.button, mouseInputEvent.mods));
        if (o2.field_1894.method_1433(o3) != 0) goto L116;
        if (o2.field_1881.method_1433(o3) != 0) goto L116;
        if (o2.field_1913.method_1433(o3) != 0) goto L116;
        if (o2.field_1849.method_1433(o3) != 0) goto L116;
        if (o2.field_1832.method_1433(o3) != 0) goto L116;
        if (o2.field_1903.method_1433(o3) == 0) goto L120;
          L116:
        this.onMovementInput();
          L120:
        return;
    }
    
    private void onMovementInput() {
            // stack=1 locals=1 len=6
        if (net/minecraft/class_310.method_1551().field_1755 != null) goto L13;
        this.requestDisable();
          L13:
        return;
    }
    
    private void onPlayerMove(PlayerMoveEvent playerMoveEvent) {
            // stack=6 locals=7 len=47
        if (this.waitForChunks.get() == 0) goto L95;
        o2 = net/minecraft/class_310.method_1551();
        o3 = o2.field_1724;
        o4 = o2.field_1687;
        if (o3 == null) goto L95;
        if (o4 == null) goto L95;
        i5 = net/minecraft/class_4076.method_42615(o3.method_23317() + playerMoveEvent.x * 2.0);
        i6 = net/minecraft/class_4076.method_42615(o3.method_23321() + playerMoveEvent.z * 2.0);
        if (o4.method_2935().method_12123(i5, i6) != 0) goto L95;
        playerMoveEvent.x = 0.0;
        playerMoveEvent.z = 0.0;
          L95:
        return;
    }
    
    private class_304 keyFor(class_315 class_315) {
            // stack=2 locals=5 len=45
        o2 = this.direction.get();
        o3 = o2;
        i4 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o3.equals('Backwards') == 0) goto L94;
        i4 = 0;
        goto L94;
        if (o3.equals('Left') == 0) goto L94;
        i4 = 1;
        goto L94;
        if (o3.equals('Right') == 0) goto L94;
        i4 = 2;
          L94:
        switch (i4) {
          // (switch bodies unparsed)
        }
          L124:
        goto L149;
          L131:
        goto L149;
          L138:
        goto L149;
          L145:
          L149:
        return class_315.field_1894;
    }
    
    private static void releaseKeys() {
            // stack=3 locals=3 len=37
        o0 = net/minecraft/class_310.method_1551();
        o1 = o0.field_1690;
        if (o1 == null) goto L68;
        if (o0.field_1755 != null) goto L30;
        if (dev/sober/modules/AutoWalk.isFreecamActive() != 0) goto L30;
        goto L31;
          L30:
          L31:
        i2 = 0;
        dev/sober/modules/AutoWalk.restore(o0, o1.field_1894, i2);
        dev/sober/modules/AutoWalk.restore(o0, o1.field_1881, i2);
        dev/sober/modules/AutoWalk.restore(o0, o1.field_1913, i2);
        dev/sober/modules/AutoWalk.restore(o0, o1.field_1849, i2);
          L68:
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
    
    private static void restore(class_310 class_310, class_304 class_304, boolean boolean) {
            // stack=3 locals=3 len=12
        if (boolean == 0) goto L17;
        if (dev/sober/modules/AutoWalk.isPhysicallyHeld(class_310, class_304) == 0) goto L17;
        goto L18;
          L17:
          L18:
        1.method_23481(0);
        return;
    }
    
    private static boolean isPhysicallyHeld(class_310 class_310, class_304 class_304) {
            // stack=3 locals=4 len=38
        if (class_304.method_1415() == 0) goto L9;
        return 0;
          L9:
        o2 = net/minecraft/class_3675.method_15981(class_304.method_1428());
        o3 = o2.method_1442();
        if (o3 != net/minecraft/class_3675$class_307.field_1668) goto L41;
        return dev/sober/input/SoberKeyPolling.isKeyDown(class_310.method_22683(), o2.method_1444());
          L41:
        if (o3 != net/minecraft/class_3675$class_307.field_1672) goto L74;
        if (org/lwjgl/glfw/GLFW.glfwGetMouseButton(class_310.method_22683().method_4490(), o2.method_1444()) != 1) goto L70;
        goto L75;
          L70:
        goto L75;
          L74:
          L75:
        return 0;
    }
    
    private /*syn*/ void lambda$new$0() {
            // stack=1 locals=1 len=5
        if (this.isEnabled() == 0) goto L10;
        dev/sober/modules/AutoWalk.releaseKeys();
          L10:
        return;
    }
}
