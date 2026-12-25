// === dev/sober/modules/AutoMine   (dev/sober/modules/AutoMine.class)
 class AutoMine extends dev/sober/module/Module {
    
     void <init>() {
            // stack=4 locals=1 len=6
        super('Auto Mine', 'Keeps mining the block you look at, like holding left click, until you turn the module off. Pauses while a menu is open.', dev/sober/module/Category.DONUT);
        return;
    }
    
     void onTick() {
            // stack=2 locals=1 len=14
        if (dev/sober/modules/AutoMine.mc.field_1724 == null) goto L35;
        if (dev/sober/modules/AutoMine.mc.field_1755 != null) goto L31;
        goto L32;
          L31:
          L32:
        1.method_23481(0);
          L35:
        return;
    }
    
     void onDisable() {
            // stack=2 locals=1 len=9
        if (dev/sober/modules/AutoMine.mc.field_1690 == null) goto L22;
        dev/sober/modules/AutoMine.mc.field_1690.field_1886.method_23481(0);
          L22:
        return;
    }
}
