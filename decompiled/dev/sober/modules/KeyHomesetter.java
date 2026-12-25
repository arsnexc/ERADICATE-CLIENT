// === dev/sober/modules/KeyHomesetter   (dev/sober/modules/KeyHomesetter.class)
 class KeyHomesetter extends dev/sober/module/Module {
    private final Setting cycle;
    private final Setting homes;
    private final Setting home;
    private int next;
    
     void <init>() {
            // stack=9 locals=1 len=48
        super('Key Homesetter', 'Sets a home where you stand each time you press the key.', dev/sober/module/Category.DONUT);
        new dev/sober/setting/BoolSetting('Cycle Homes', 'Each press sets the next home number, from 1 up to Homes, then starts at 1 again.', 0);
        this.cycle = this.add(new dev/sober/setting/BoolSetting('Cycle Homes', 'Each press sets the next home number, from 1 up to Homes, then starts at 1 again.', 0));
        new dev/sober/setting/IntSetting('Homes', 'How many home numbers Cycle Homes goes through.', 3, 1, 10);
        java/util/Objects.requireNonNull(this.cycle);
        this.homes = this.add(new dev/sober/setting/IntSetting('Homes', 'How many home numbers Cycle Homes goes through.', 3, 1, 10)).visible([lambda: getAsBoolean(this.cycle)]);
        new dev/sober/setting/StringSetting('Home', 'Name or number of the home that gets set.', '1');
        this.home = this.add(new dev/sober/setting/StringSetting('Home', 'Name or number of the home that gets set.', '1')).visible([lambda: getAsBoolean(this)]);
        return;
    }
    
     void onEnable() {
            // stack=6 locals=2 len=34
        o1 = this.name();
        if (dev/sober/modules/KeyHomesetter.mc.field_1724 == null) goto L47;
        if (o1.isEmpty() != 0) goto L47;
        dev/sober/util/DonutUtils.command([lambda: makeConcatWithConstants(o1)]);
        /* new java/lang/Object[] */
        new array[0] = o1;
        'Home %s set here.'.info(1, new array);
        goto L64;
          L47:
        if (o1.isEmpty() == 0) goto L64;
        /* new java/lang/Object[] */
        'Set a home name first.'.warning(0, new array);
          L64:
        this.setEnabled(0);
        return;
    }
    
    private String name() {
            // stack=3 locals=2 len=39
        if (((java/lang/Boolean) this.cycle.get()).booleanValue() == 0) goto L48;
        this.next = this.next % ((java/lang/Integer) this.homes.get()).intValue() + 1;
        return java/lang/String.valueOf(this.next);
          L48:
        o1 = ((java/lang/String) this.home.get()).trim();
        if (o1.startsWith('/') == 0) goto L82;
        goto L83;
          L82:
          L83:
        return o1;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=1 locals=1 len=10
        if (((java/lang/Boolean) this.cycle.get()).booleanValue() != 0) goto L20;
        goto L21;
          L20:
          L21:
        return 0;
    }
}
