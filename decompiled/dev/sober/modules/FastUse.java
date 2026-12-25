// === dev/sober/modules/FastUse   (dev/sober/modules/FastUse.class)
 class FastUse extends dev/sober/module/Module {
    private final Setting mode;
    
     void <init>() {
            // stack=7 locals=1 len=16
        super('Fast Use', 'Removes the delay between placing blocks and throwing items while you hold right click.', dev/sober/module/Category.COMBAT);
        new dev/sober/setting/EnumSetting('Mode', 'All places and throws every item as fast as possible. Xp Bottles only speeds up throwing experience bottles.', dev/sober/modules/FastUse$Mode.All);
        this.mode = this.add(new dev/sober/setting/EnumSetting('Mode', 'All places and throws every item as fast as possible. Xp Bottles only speeds up throwing experience bottles.', dev/sober/modules/FastUse$Mode.All));
        return;
    }
    
     void onTick() {
            // stack=2 locals=2 len=30
        if (dev/sober/modules/FastUse.mc.field_1724 == null) goto L81;
        o1 = ((dusk/playerhooks/MinecraftClientAccessor) dev/sober/modules/FastUse.mc);
        if (o1.sober$getItemUseCooldown() <= 0) goto L81;
        if (this.mode.get() != dev/sober/modules/FastUse$Mode.XpBottles) goto L74;
        if (dev/sober/modules/FastUse.mc.field_1724.method_6047().method_31574(net/minecraft/class_1802.field_8287) != 0) goto L74;
        if (dev/sober/modules/FastUse.mc.field_1724.method_6079().method_31574(net/minecraft/class_1802.field_8287) == 0) goto L81;
          L74:
        o1.sober$setItemUseCooldown(0);
          L81:
        return;
    }
    
     String getInfoString() {
            // stack=1 locals=1 len=6
        return ((dev/sober/modules/FastUse$Mode) this.mode.get()).toString();
    }
}
