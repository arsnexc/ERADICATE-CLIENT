// === dev/sober/modules/Boatfly   (dev/sober/modules/Boatfly.class)
 class Boatfly extends dev/sober/module/Module {
    private final Setting speed;
    private final Setting verticalSpeed;
    private final Setting phase;
    private final Setting turn;
    private final Setting allVehicles;
    private final KeySetting forwardKey;
    private final KeySetting backKey;
    private final KeySetting leftKey;
    private final KeySetting rightKey;
    private final KeySetting heightKey;
    private final KeySetting upKey;
    private final KeySetting downKey;
    private final KeySetting exitKey;
    private static boolean moving;
    private static class_1297 phased;
    
     void <init>() {
            // stack=9 locals=1 len=151
        super('Boatfly', 'Fly with a boat. WASD moves, hold the sprint key (Ctrl) and look up or down to change height, jump (Space) gets you out. All keys can be changed in the settings. Servers that do not allow flying can kick you after a few seconds in the air.', dev/sober/module/Category.MOVEMENT);
        new dev/sober/setting/IntSetting('Speed', 'Horizontal flying speed, in blocks per second.', 20, 1, 100);
        this.speed = this.add(new dev/sober/setting/IntSetting('Speed', 'Horizontal flying speed, in blocks per second.', 20, 1, 100));
        new dev/sober/setting/IntSetting('Vertical Speed', 'How fast you rise or sink with the height key, the up key or the down key, in blocks per second.', 10, 1, 60);
        this.verticalSpeed = this.add(new dev/sober/setting/IntSetting('Vertical Speed', 'How fast you rise or sink with the height key, the up key or the down key, in blocks per second.', 10, 1, 60));
        new dev/sober/setting/BoolSetting('Phase', 'Flies through blocks with the boat. Only works on servers that do not check vehicle movement, otherwise the boat gets pulled back.', 0);
        this.phase = this.add(new dev/sober/setting/BoolSetting('Phase', 'Flies through blocks with the boat. Only works on servers that do not check vehicle movement, otherwise the boat gets pulled back.', 0));
        new dev/sober/setting/BoolSetting('Face Look Direction', 'Turns the boat to where you are looking.', 1);
        this.turn = this.add(new dev/sober/setting/BoolSetting('Face Look Direction', 'Turns the boat to where you are looking.', 1));
        new dev/sober/setting/BoolSetting('All Vehicles', 'Also flies with horses, pigs, striders and other rideable mobs, not only boats.', 0);
        this.allVehicles = this.add(new dev/sober/setting/BoolSetting('All Vehicles', 'Also flies with horses, pigs, striders and other rideable mobs, not only boats.', 0));
        this.group('Keys');
        new dev/sober/setting/KeySetting('Forward Key', 'Flies forward. Click and press a key. Right click resets it to your Minecraft key.', [lambda: get()]);
        this.forwardKey = ((dev/sober/setting/KeySetting) this.add(new dev/sober/setting/KeySetting('Forward Key', 'Flies forward. Click and press a key. Right click resets it to your Minecraft key.', [lambda: get()])));
        new dev/sober/setting/KeySetting('Back Key', 'Flies backwards. Click and press a key. Right click resets it to your Minecraft key.', [lambda: get()]);
        this.backKey = ((dev/sober/setting/KeySetting) this.add(new dev/sober/setting/KeySetting('Back Key', 'Flies backwards. Click and press a key. Right click resets it to your Minecraft key.', [lambda: get()])));
        new dev/sober/setting/KeySetting('Left Key', 'Flies to the left. Click and press a key. Right click resets it to your Minecraft key.', [lambda: get()]);
        this.leftKey = ((dev/sober/setting/KeySetting) this.add(new dev/sober/setting/KeySetting('Left Key', 'Flies to the left. Click and press a key. Right click resets it to your Minecraft key.', [lambda: get()])));
        new dev/sober/setting/KeySetting('Right Key', 'Flies to the right. Click and press a key. Right click resets it to your Minecraft key.', [lambda: get()]);
        this.rightKey = ((dev/sober/setting/KeySetting) this.add(new dev/sober/setting/KeySetting('Right Key', 'Flies to the right. Click and press a key. Right click resets it to your Minecraft key.', [lambda: get()])));
        new dev/sober/setting/KeySetting('Height Key', 'Hold it and look up to rise or look down to sink. Default is your sprint key (Ctrl).', [lambda: get()]);
        this.heightKey = ((dev/sober/setting/KeySetting) this.add(new dev/sober/setting/KeySetting('Height Key', 'Hold it and look up to rise or look down to sink. Default is your sprint key (Ctrl).', [lambda: get()])));
        new dev/sober/setting/KeySetting('Up Key', 'Optional key that always rises while held. Right click removes it.', [lambda: get()]);
        this.upKey = ((dev/sober/setting/KeySetting) this.add(new dev/sober/setting/KeySetting('Up Key', 'Optional key that always rises while held. Right click removes it.', [lambda: get()])));
        new dev/sober/setting/KeySetting('Down Key', 'Optional key that always sinks while held. Right click removes it.', [lambda: get()]);
        this.downKey = ((dev/sober/setting/KeySetting) this.add(new dev/sober/setting/KeySetting('Down Key', 'Optional key that always sinks while held. Right click removes it.', [lambda: get()])));
        new dev/sober/setting/KeySetting('Exit Key', 'Gets you out of the boat. Default is your jump key (Space).', [lambda: get()]);
        this.exitKey = ((dev/sober/setting/KeySetting) this.add(new dev/sober/setting/KeySetting('Exit Key', 'Gets you out of the boat. Default is your jump key (Space).', [lambda: get()])));
        return;
    }
    
    private static Boatfly instance() {
            // stack=2 locals=0 len=5
        return ((dev/sober/modules/Boatfly) dev/sober/SoberClient.MODULES.get(class dev/sober/modules/Boatfly));
    }
    
    static boolean controlling() {
            // stack=1 locals=1 len=33
        if (dev/sober/modules/Boatfly.mc.field_1724 == null) goto L77;
        if (dev/sober/modules/Boatfly.mc.field_1724.method_5854() == null) goto L77;
        o0 = dev/sober/modules/Boatfly.instance();
        if (o0 == null) goto L75;
        if (o0.isActive() == 0) goto L75;
        if ((dev/sober/modules/Boatfly.mc.field_1724.method_5854() instanceof net/minecraft/class_10255) != 0) goto L67;
        if (((java/lang/Boolean) o0.allVehicles.get()).booleanValue() == 0) goto L71;
          L67:
        goto L76;
          L71:
        goto L76;
          L75:
          L76:
        return 0;
          L77:
        return 0;
    }
    
    static boolean exitPressed() {
            // stack=1 locals=1 len=12
        o0 = dev/sober/modules/Boatfly.instance();
        if (o0 == null) goto L22;
        if (o0.exitKey.isPressed() == 0) goto L22;
        goto L23;
          L22:
          L23:
        return 0;
    }
    
    static boolean move(class_1297 class_1297, class_1313 class_1313) {
            // stack=9 locals=9 len=160
        if (dev/sober/modules/Boatfly.moving != 0) goto L344;
        if (class_1313 != net/minecraft/class_1313.field_6308) goto L344;
        if (dev/sober/modules/Boatfly.mc.field_1724 == null) goto L344;
        if (class_1297 != dev/sober/modules/Boatfly.mc.field_1724.method_5854()) goto L344;
        o2 = dev/sober/modules/Boatfly.instance();
        if (o2 == null) goto L50;
        if (o2.isActive() != 0) goto L52;
          L50:
        return 0;
          L52:
        if ((class_1297 instanceof net/minecraft/class_10255) != 0) goto L77;
        if (((java/lang/Boolean) o2.allVehicles.get()).booleanValue() != 0) goto L77;
        return 0;
          L77:
        d3 = 0.0;
        if (o2.heightKey.isPressed() == 0) goto L123;
        d5 = java/lang/Math.sin(java/lang/Math.toRadians((double) dev/sober/modules/Boatfly.mc.field_1724.method_36455()));
        if (Double.compare(java/lang/Math.abs(d5), 0.15) <= 0) goto L123;
        d3 = (-d5);
          L123:
        d5 = o2.upKey.isPressed();
        i6 = o2.downKey.isPressed();
        if (d5 == i6) goto L161;
        if (d5 == 0) goto L157;
        goto L160;
          L157:
          L160:
        d3 = -1.0;
          L161:
        o7 = o2.horizontal(dev/sober/modules/Boatfly.mc.field_1724.method_36454(), (double) ((java/lang/Integer) o2.speed.get()).intValue() / 20.0).method_1031(0.0, d3 * (double) ((java/lang/Integer) o2.verticalSpeed.get()).intValue() / 20.0, 0.0);
        if (((java/lang/Boolean) o2.turn.get()).booleanValue() == 0) goto L248;
        class_1297.method_36456(dev/sober/modules/Boatfly.mc.field_1724.method_36454());
          L248:
        class_1297.method_18799(o7);
        if (((java/lang/Boolean) o2.phase.get()).booleanValue() == 0) goto L315;
        class_1297.field_5960 = 1;
        dev/sober/modules/Boatfly.phased = class_1297;
        class_1297.method_5814(class_1297.method_23317() + o7.field_1352, class_1297.method_23318() + o7.field_1351, class_1297.method_23321() + o7.field_1350);
        return 1;
          L315:
        dev/sober/modules/Boatfly.moving = 1;
        class_1297.method_5784(class_1313, o7);
        dev/sober/modules/Boatfly.moving = 0;
        goto L342;
        o8 = 1.0;
        dev/sober/modules/Boatfly.moving = 0;
        throw o8;
          L342:
        return 1;
          L344:
        return 0;
    }
    
    static boolean phasing() {
            // stack=2 locals=0 len=14
        if (dev/sober/modules/Boatfly.phased == null) goto L34;
        if (dev/sober/modules/Boatfly.mc.field_1724 == null) goto L34;
        if (dev/sober/modules/Boatfly.phased != dev/sober/modules/Boatfly.mc.field_1724.method_5854()) goto L34;
        goto L35;
          L34:
          L35:
        return 0;
    }
    
    private void release(boolean boolean) {
            // stack=2 locals=2 len=18
        if (dev/sober/modules/Boatfly.phased == null) goto L43;
        if (boolean != 0) goto L32;
        if (((java/lang/Boolean) this.phase.get()).booleanValue() == 0) goto L32;
        if (dev/sober/modules/Boatfly.phasing() != 0) goto L43;
          L32:
        dev/sober/modules/Boatfly.phased.field_5960 = 0;
        dev/sober/modules/Boatfly.phased = null;
          L43:
        return;
    }
    
     void onTick() {
            // stack=2 locals=1 len=4
        this.release(0);
        return;
    }
    
     void onDisable() {
            // stack=2 locals=1 len=4
        this.release(1);
        return;
    }
    
     void onGameLeft() {
            // stack=1 locals=1 len=3
        dev/sober/modules/Boatfly.phased = null;
        return;
    }
    
    private class_243 horizontal(float float, double double) {
            // stack=12 locals=16 len=97
        d4 = 0.0;
        d6 = 0.0;
        if (this.forwardKey.isPressed() == 0) goto L22;
        d4 = d4 + 1.0;
          L22:
        if (this.backKey.isPressed() == 0) goto L38;
        d4 = d4 - 1.0;
          L38:
        if (this.leftKey.isPressed() == 0) goto L54;
        d6 = d6 + 1.0;
          L54:
        if (this.rightKey.isPressed() == 0) goto L70;
        d6 = d6 - 1.0;
          L70:
        if (Double.compare(d4, 0.0) != 0) goto L88;
        if (Double.compare(d6, 0.0) != 0) goto L88;
        return net/minecraft/class_243.field_1353;
          L88:
        d8 = java/lang/Math.sqrt(d4 * d4 + d6 * d6);
        d4 = d4 / d8;
        d6 = d6 / d8;
        d10 = java/lang/Math.toRadians((double) float);
        d12 = java/lang/Math.sin(d10);
        d14 = java/lang/Math.cos(d10);
        new net/minecraft/class_243((-d12) * d4 + d14 * d6 * double, 0.0, d14 * d4 + d12 * d6 * double);
        return new net/minecraft/class_243((-d12) * d4 + d14 * d6 * double, 0.0, d14 * d4 + d12 * d6 * double);
    }
    
     String getInfoString() {
            // stack=1 locals=1 len=18
        if (((java/lang/Boolean) this.phase.get()).booleanValue() == 0) goto L34;
        goto L49;
          L34:
          L49:
        return [lambda: makeConcatWithConstants(java/lang/String.valueOf(this.speed.get()))];
    }
    
    private static /*syn*/ class_304 lambda$new$7() {
            // stack=1 locals=0 len=4
        return dev/sober/modules/Boatfly.mc.field_1690.field_1903;
    }
    
    private static /*syn*/ class_304 lambda$new$6() {
            // stack=1 locals=0 len=2
        return null;
    }
    
    private static /*syn*/ class_304 lambda$new$5() {
            // stack=1 locals=0 len=2
        return null;
    }
    
    private static /*syn*/ class_304 lambda$new$4() {
            // stack=1 locals=0 len=4
        return dev/sober/modules/Boatfly.mc.field_1690.field_1867;
    }
    
    private static /*syn*/ class_304 lambda$new$3() {
            // stack=1 locals=0 len=4
        return dev/sober/modules/Boatfly.mc.field_1690.field_1849;
    }
    
    private static /*syn*/ class_304 lambda$new$2() {
            // stack=1 locals=0 len=4
        return dev/sober/modules/Boatfly.mc.field_1690.field_1913;
    }
    
    private static /*syn*/ class_304 lambda$new$1() {
            // stack=1 locals=0 len=4
        return dev/sober/modules/Boatfly.mc.field_1690.field_1881;
    }
    
    private static /*syn*/ class_304 lambda$new$0() {
            // stack=1 locals=0 len=4
        return dev/sober/modules/Boatfly.mc.field_1690.field_1894;
    }
}
