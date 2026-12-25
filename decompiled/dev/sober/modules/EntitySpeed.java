// === dev/sober/modules/EntitySpeed   (dev/sober/modules/EntitySpeed.class)
final class EntitySpeed extends dev/sober/module/BusModule {
    static EntitySpeed active;
    private final NumberSetting horizontalSpeed;
    private final BooleanSetting onlyOnGround;
    private final BooleanSetting inWater;
    
     void <init>() {
            // stack=9 locals=1 len=44
        super('entity-speed', 'Entity Speed', 'Makes you go faster horizontally when riding entities.', dev/sober/module/ModuleCategory.MOVEMENT);
        new dev/sober/setting/lite/NumberSetting('Horizontal Speed', 10.0, 0.0f, 50.0);
        this.horizontalSpeed = ((dev/sober/setting/lite/NumberSetting) this.addSetting('horizontal-speed', new dev/sober/setting/lite/NumberSetting('Horizontal Speed', 10.0, 0.0f, 50.0).step(0.5)));
        new dev/sober/setting/lite/BooleanSetting('Only On Ground', 0);
        this.onlyOnGround = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('only-on-ground', new dev/sober/setting/lite/BooleanSetting('Only On Ground', 0)));
        new dev/sober/setting/lite/BooleanSetting('In Water', 1);
        this.inWater = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('in-water', new dev/sober/setting/lite/BooleanSetting('In Water', 1)));
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=4
        dev/sober/modules/EntitySpeed.active = this;
        dev/sober/modules/entitycontrol/EntityControlVehicleHook.refresh();
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=4
        dev/sober/modules/EntitySpeed.active = null;
        dev/sober/modules/entitycontrol/EntityControlVehicleHook.refresh();
        return;
    }
    
     boolean appliesTo(class_1297 class_1297) {
            // stack=1 locals=2 len=21
        if (this.onlyOnGround.get() == 0) goto L24;
        if (class_1297.method_24828() != 0) goto L24;
        if (class_1297.method_70987() == 0) goto L45;
          L24:
        if (this.inWater.get() != 0) goto L41;
        if (class_1297.method_5799() != 0) goto L45;
          L41:
        goto L46;
          L45:
          L46:
        return 0;
    }
    
     double horizontalSpeed() {
            // stack=2 locals=1 len=5
        return (double) this.horizontalSpeed.get();
    }
}
