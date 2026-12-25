// === dev/sober/modules/BoatNoclip   (dev/sober/modules/BoatNoclip.class)
final class BoatNoclip extends dev/sober/module/BusModule {
    static BoatNoclip active;
    private final NumberSetting speed;
    private final NumberSetting speedInsideBlocks;
    private final NumberSetting verticalSpeed;
    private final NumberSetting fallSpeed;
    private class_10255 noclipBoat;
    
     void <init>() {
            // stack=9 locals=1 len=67
        super('boat-noclip', 'Boat Noclip', 'Fly your boat through blocks and entities.', dev/sober/module/ModuleCategory.MOVEMENT);
        new dev/sober/setting/lite/NumberSetting('Speed', 10.0, 0.0f, 50.0);
        this.speed = ((dev/sober/setting/lite/NumberSetting) this.addSetting('speed', new dev/sober/setting/lite/NumberSetting('Speed', 10.0, 0.0f, 50.0).step(0.5)));
        new dev/sober/setting/lite/NumberSetting('Speed Inside Blocks', 5.0, 0.0f, 50.0);
        this.speedInsideBlocks = ((dev/sober/setting/lite/NumberSetting) this.addSetting('speed-inside-blocks', new dev/sober/setting/lite/NumberSetting('Speed Inside Blocks', 5.0, 0.0f, 50.0).step(0.5)));
        new dev/sober/setting/lite/NumberSetting('Vertical Speed', 6.0, 0.0f, 20.0);
        this.verticalSpeed = ((dev/sober/setting/lite/NumberSetting) this.addSetting('vertical-speed', new dev/sober/setting/lite/NumberSetting('Vertical Speed', 6.0, 0.0f, 20.0).step(0.5)));
        new dev/sober/setting/lite/NumberSetting('Fall Speed', 0.0f, 0.0f, 10.0);
        this.fallSpeed = ((dev/sober/setting/lite/NumberSetting) this.addSetting('fall-speed', new dev/sober/setting/lite/NumberSetting('Fall Speed', 0.0f, 0.0f, 10.0).step(0.10000000149011612)));
        return;
    }
    
     void onEnable() {
            // stack=4 locals=2 len=19
        o1 = ((dev/sober/modules/Boatfly) dev/sober/module/ModuleRegistry.get(class dev/sober/modules/Boatfly));
        if (o1 == null) goto L18;
        o1.setEnabled(0);
          L18:
        dev/sober/modules/BoatNoclip.active = this;
        dev/sober/modules/entitycontrol/EntityControlVehicleHook.refresh();
        this.on(dev/sober/event/impl/TickEvent.TYPE, dev/sober/event/Stage.PRE, [lambda: accept(this)]);
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=6
        dev/sober/modules/BoatNoclip.active = null;
        dev/sober/modules/entitycontrol/EntityControlVehicleHook.refresh();
        this.releaseBoat();
        return;
    }
    
    private void onPreTick(TickEvent tickEvent) {
            // stack=2 locals=3 len=16
        o2 = net/minecraft/class_310.method_1551().field_1724;
        if (this.noclipBoat == null) goto L33;
        if (o2 == null) goto L29;
        if (o2.method_5854() == this.noclipBoat) goto L33;
          L29:
        this.releaseBoat();
          L33:
        return;
    }
    
    private void releaseBoat() {
            // stack=2 locals=1 len=11
        if (this.noclipBoat == null) goto L15;
        this.noclipBoat.field_5960 = 0;
          L15:
        this.noclipBoat = null;
        return;
    }
    
     class_243 boatMovement(class_10255 class_10255, class_746 class_746) {
            // stack=8 locals=9 len=81
        if (this.noclipBoat == class_10255) goto L17;
        this.releaseBoat();
        this.noclipBoat = class_10255;
          L17:
        class_10255.field_5960 = 1;
        if (dev/sober/modules/BoatNoclip.isInsideBlock(class_10255, class_746) == 0) goto L41;
        goto L49;
          L41:
          L49:
        d3 = (double) this.speed.get();
        o5 = dev/sober/modules/entitycontrol/EntityControlVehicleHook.horizontalVelocity(class_746, d3);
        o6 = net/minecraft/class_310.method_1551();
        d7 = 0.0;
        if (dev/sober/modules/entitycontrol/EntityControlVehicleHook.isPhysicallyDown(o6.field_1690.field_1903) == 0) goto L96;
        d7 = d7 + (double) this.verticalSpeed.get() / 20.0;
          L96:
        if (dev/sober/modules/entitycontrol/EntityControlVehicleHook.isPhysicallyDown(o6.field_1690.field_1867) == 0) goto L130;
        d7 = d7 - (double) this.verticalSpeed.get() / 20.0;
        goto L147;
          L130:
        d7 = d7 - (double) this.fallSpeed.get() / 20.0;
          L147:
        new net/minecraft/class_243(o5.field_1352, d7, o5.field_1350);
        return new net/minecraft/class_243(o5.field_1352, d7, o5.field_1350);
    }
    
    private static boolean isInsideBlock(class_10255 class_10255, class_746 class_746) {
            // stack=7 locals=11 len=123
        o2 = net/minecraft/class_310.method_1551().field_1687;
        if (o2 != null) goto L13;
        return 0;
          L13:
        o3 = class_10255.method_5829();
        o4 = o3.method_1002(0.0, 0.05, 0.0).method_1009(0.5, 0.0, 0.5);
        new net/minecraft/class_2338$class_2339();
        o5 = new net/minecraft/class_2338$class_2339();
        i6 = net/minecraft/class_3532.method_15357(o4.field_1323);
          L58:
        if (i6 > net/minecraft/class_3532.method_15357(o4.field_1320)) goto L200;
        i7 = net/minecraft/class_3532.method_15357(o4.field_1322);
          L81:
        if (i7 > net/minecraft/class_3532.method_15357(o4.field_1325)) goto L194;
        i8 = net/minecraft/class_3532.method_15357(o4.field_1321);
          L104:
        if (i8 > net/minecraft/class_3532.method_15357(o4.field_1324)) goto L188;
        o9 = o2.method_8320(o5.method_10103(i6, i7, i8));
        if (o9.method_26215() != 0) goto L182;
        o10 = o9.method_26194(o2, o5, net/minecraft/class_3726.method_16194());
        if (o10.method_1110() != 0) goto L182;
        if (o3.method_994(o10.method_1107().method_996(o5)) == 0) goto L182;
        return 1;
          L182:
        i8 += 1;
        goto L104;
          L188:
        i7 += 1;
        goto L81;
          L194:
        i6 += 1;
        goto L58;
          L200:
        i6 = o2.method_8335(class_10255, o4).iterator();
          L214:
        if (i6.hasNext() == 0) goto L286;
        i7 = ((net/minecraft/class_1297) i6.next());
        if (i7 == class_746) goto L283;
        if (i7.method_5626(class_10255) != 0) goto L283;
        if (class_10255.method_5626(i7) != 0) goto L283;
        if (i7.method_5805() == 0) goto L283;
        if (i7.method_5829().method_994(o4) == 0) goto L283;
        return 1;
          L283:
        goto L214;
          L286:
        return 0;
    }
}
