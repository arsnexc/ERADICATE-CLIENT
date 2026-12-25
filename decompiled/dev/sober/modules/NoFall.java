// === dev/sober/modules/NoFall   (dev/sober/modules/NoFall.class)
 class NoFall extends dev/sober/module/Module {
    
     void <init>() {
            // stack=4 locals=1 len=6
        super('No Fall', 'You take no fall damage.', dev/sober/module/Category.MOVEMENT);
        return;
    }
    
     void onTick() {
            // stack=5 locals=2 len=39
        o1 = dev/sober/modules/NoFall.mc.field_1724;
        if (o1 == null) goto L84;
        if (o1.method_31549().field_7477 != 0) goto L84;
        if (o1.method_7325() != 0) goto L84;
        if (o1.method_6128() != 0) goto L84;
        if (o1.method_24828() != 0) goto L84;
        if (Double.compare(o1.field_6017, 2.0) <= 0) goto L84;
        if (Double.compare(o1.method_18798().field_1351, 0.0) >= 0) goto L84;
        new net/minecraft/class_2828$class_5911(1, o1.field_5976);
        o1.field_3944.method_52787(new net/minecraft/class_2828$class_5911(1, o1.field_5976));
          L84:
        return;
    }
}
