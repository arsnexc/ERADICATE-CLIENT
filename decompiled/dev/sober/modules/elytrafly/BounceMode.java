// === dev/sober/modules/elytrafly/BounceMode   (dev/sober/modules/elytrafly/BounceMode.class)
final class BounceMode extends dev/sober/modules/elytrafly/ElytraFlightMode {
    private boolean rubberbanded;
    private int tickDelay;
    private double prevFov;
    
     void <init>(ElytraFly elytraFly) {
            // stack=2 locals=2 len=12
        super(elytraFly);
        this.rubberbanded = 0;
        this.tickDelay = elytraFly.restartDelay.getInt();
        return;
    }
    
     void onTick() {
            // stack=4 locals=2 len=126
        this.onTick();
        o1 = this.mc.field_1724;
        if (o1 == null) goto L285;
        if (this.mc.field_1690.field_1903.method_1434() == 0) goto L56;
        if (o1.method_6128() != 0) goto L56;
        if (this.elytraFly.manualTakeoff.get() != 0) goto L56;
        dev/sober/modules/elytrafly/BounceMode.sendStartFallFlying(o1);
          L56:
        if (dev/sober/modules/elytrafly/BounceMode.checkConditions(o1) == 0) goto L285;
        if (this.rubberbanded != 0) goto L186;
        if (Double.compare(this.prevFov, 0.0) == 0) goto L109;
        if (this.elytraFly.sprint.get() != 0) goto L109;
        this.mc.field_1690.method_42454().method_41748(java/lang/Double.valueOf(0.0));
          L109:
        if (this.elytraFly.autoJump.get() == 0) goto L136;
        this.mc.field_1690.field_1903.method_23481(1);
          L136:
        this.mc.field_1690.field_1894.method_23481(1);
        o1.method_36456(this.getYawDirection(o1));
        if (this.elytraFly.lockPitch.get() == 0) goto L186;
        o1.method_36457(this.elytraFly.pitch.get());
          L186:
        if (this.elytraFly.sprint.get() != 0) goto L222;
        if (o1.method_6128() == 0) goto L217;
        o1.method_5728(o1.method_24828());
        goto L222;
          L217:
        o1.method_5728(1);
          L222:
        if (this.rubberbanded == 0) goto L285;
        if (this.elytraFly.restart.get() == 0) goto L285;
        if (this.tickDelay <= 0) goto L262;
        this.tickDelay = this.tickDelay - 1;
        goto L285;
          L262:
        dev/sober/modules/elytrafly/BounceMode.sendStartFallFlying(o1);
        this.rubberbanded = 0;
        this.tickDelay = this.elytraFly.restartDelay.getInt();
          L285:
        return;
    }
    
     void onPreTick() {
            // stack=2 locals=2 len=20
        this.onPreTick();
        o1 = this.mc.field_1724;
        if (o1 == null) goto L41;
        if (dev/sober/modules/elytrafly/BounceMode.checkConditions(o1) == 0) goto L41;
        if (this.elytraFly.sprint.get() == 0) goto L41;
        o1.method_5728(1);
          L41:
        return;
    }
    
    private void unpress() {
            // stack=2 locals=1 len=18
        this.mc.field_1690.field_1894.method_23481(0);
        if (this.elytraFly.autoJump.get() == 0) goto L41;
        this.mc.field_1690.field_1903.method_23481(0);
          L41:
        return;
    }
    
     void onPositionPacket() {
            // stack=2 locals=2 len=12
        this.rubberbanded = 1;
        o1 = this.mc.field_1724;
        if (o1 == null) goto L21;
        o1.method_66281();
          L21:
        return;
    }
    
     void onPacketSend(class_2596 class_2596) {
            // stack=2 locals=3 len=21
        if ((class_2596 instanceof net/minecraft/class_2848) == 0) goto L46;
        o2 = ((net/minecraft/class_2848) class_2596);
        if (o2.method_12365() != net/minecraft/class_2848$class_2849.field_12982) goto L46;
        if (this.elytraFly.sprint.get() != 0) goto L46;
        this.mc.field_1724.method_5728(1);
          L46:
        return;
    }
    
    static boolean recastElytra(class_746 class_746) {
            // stack=1 locals=1 len=12
        if (dev/sober/modules/elytrafly/BounceMode.checkConditions(class_746) == 0) goto L20;
        if (dev/sober/modules/elytrafly/BounceMode.startGliding(class_746) == 0) goto L20;
        dev/sober/modules/elytrafly/BounceMode.sendStartFallFlying(class_746);
        return 1;
          L20:
        return 0;
    }
    
    static boolean checkConditions(class_746 class_746) {
            // stack=2 locals=3 len=35
        o1 = class_746.method_55667();
        if (o1.method_26164(net/minecraft/class_3481.field_22414) == 0) goto L29;
        if (o1.method_26164(net/minecraft/class_3481.field_63247) != 0) goto L29;
        goto L30;
          L29:
          L30:
        i2 = 0;
        if (class_746.method_31549().field_7479 != 0) goto L73;
        if (class_746.method_5765() != 0) goto L73;
        if (i2 != 0) goto L73;
        if (class_746.method_5799() != 0) goto L73;
        if (class_746.method_6059(net/minecraft/class_1294.field_5902) != 0) goto L73;
        goto L74;
          L73:
          L74:
        return 0;
    }
    
    private static boolean startGliding(class_746 class_746) {
            // stack=3 locals=3 len=28
        o1 = net/minecraft/class_1304.field_54086.iterator();
          L9:
        if (o1.hasNext() == 0) goto L62;
        o2 = ((net/minecraft/class_1304) o1.next());
        if (net/minecraft/class_1309.method_63624(class_746.method_6118(o2), o2) == 0) goto L59;
        java/util/Objects.requireNonNull(class_746);
        net/minecraft/class_310.method_1551().method_19537([lambda: run(class_746)]);
        return 1;
          L59:
        goto L9;
          L62:
        return 0;
    }
    
    private static void sendStartFallFlying(class_746 class_746) {
            // stack=5 locals=1 len=9
        new net/minecraft/class_2848(class_746, net/minecraft/class_2848$class_2849.field_12982);
        class_746.field_3944.method_52787(new net/minecraft/class_2848(class_746, net/minecraft/class_2848$class_2849.field_12982));
        return;
    }
    
    private float getYawDirection(class_746 class_746) {
            // stack=2 locals=5 len=46
        o2 = this.elytraFly.yawLockMode.get();
        o3 = o2;
        i4 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o3.equals('Smart') == 0) goto L77;
        i4 = 0;
        goto L77;
        if (o3.equals('Simple') == 0) goto L77;
        i4 = 1;
          L77:
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        goto L142;
        goto L142;
          L138:
          L142:
        return class_746.method_36454();
    }
    
     void onActivate() {
            // stack=3 locals=1 len=10
        this.prevFov = ((java/lang/Double) this.mc.field_1690.method_42454().method_41753()).doubleValue();
        return;
    }
    
     void onDeactivate() {
            // stack=4 locals=1 len=24
        this.unpress();
        this.rubberbanded = 0;
        if (Double.compare(this.prevFov, 0.0) == 0) goto L51;
        if (this.elytraFly.sprint.get() != 0) goto L51;
        this.mc.field_1690.method_42454().method_41748(java/lang/Double.valueOf(this.prevFov));
          L51:
        return;
    }
}
