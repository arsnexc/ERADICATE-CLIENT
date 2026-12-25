// === dev/sober/modules/HomeReset   (dev/sober/modules/HomeReset.class)
 class HomeReset extends dev/sober/module/Module {
    private final Setting home;
    private final Setting delay;
    private int timer;
    
     void <init>() {
            // stack=9 locals=1 len=28
        super('Home Reset', 'Deletes a home and sets it again where you stand, with one key press.', dev/sober/module/Category.DONUT);
        new dev/sober/setting/StringSetting('Home', 'Name or number of the home that gets reset.', '1');
        this.home = this.add(new dev/sober/setting/StringSetting('Home', 'Name or number of the home that gets reset.', '1'));
        new dev/sober/setting/IntSetting('Delay', 'Ticks between /delhome and /sethome.', 10, 0, 60);
        this.delay = this.add(new dev/sober/setting/IntSetting('Delay', 'Ticks between /delhome and /sethome.', 10, 0, 60));
        return;
    }
    
     void onEnable() {
            // stack=3 locals=1 len=32
        if (dev/sober/modules/HomeReset.mc.field_1724 == null) goto L51;
        if (this.name().isEmpty() != 0) goto L51;
        dev/sober/util/DonutUtils.command([lambda: makeConcatWithConstants(this.name())]);
        this.timer = ((java/lang/Integer) this.delay.get()).intValue();
        goto L76;
          L51:
        if (this.name().isEmpty() == 0) goto L71;
        /* new java/lang/Object[] */
        'Set a home name first.'.warning(0, new array);
          L71:
        this.setEnabled(0);
          L76:
        return;
    }
    
     void onTick() {
            // stack=6 locals=1 len=33
        if (dev/sober/modules/HomeReset.mc.field_1724 != null) goto L17;
        this.setEnabled(0);
        goto L65;
          L17:
        this.timer.timer = this.timer - 1;
        if (this > 0) goto L65;
        dev/sober/util/DonutUtils.command([lambda: makeConcatWithConstants(this.name())]);
        /* new java/lang/Object[] */
        new array[0] = this.name();
        'Home %s was reset here.'.info(1, new array);
        this.setEnabled(0);
          L65:
        return;
    }
    
    private String name() {
            // stack=2 locals=2 len=17
        o1 = ((java/lang/String) this.home.get()).trim();
        if (o1.startsWith('/') == 0) goto L34;
        goto L35;
          L34:
          L35:
        return o1;
    }
}
