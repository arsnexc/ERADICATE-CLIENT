// === dev/sober/modules/Criticals   (dev/sober/modules/Criticals.class)
 class Criticals extends dev/sober/module/Module {
    private static Criticals instance;
    
     void <init>() {
            // stack=4 locals=1 len=8
        super('Criticals', 'Every hit on the ground lands as a critical hit.', dev/sober/module/Category.MOVEMENT);
        dev/sober/modules/Criticals.instance = this;
        return;
    }
    
    static void beforeAttack(class_1297 class_1297) {
            // stack=11 locals=9 len=66
        o1 = dev/sober/modules/Criticals.instance;
        o2 = dev/sober/modules/Criticals.mc.field_1724;
        if (o1 == null) goto L137;
        if (o1.isActive() == 0) goto L137;
        if (o2 == null) goto L137;
        if ((class_1297 instanceof net/minecraft/class_1309) == 0) goto L137;
        if (o2.method_24828() == 0) goto L137;
        if (o2.method_5799() != 0) goto L137;
        if (o2.method_5771() != 0) goto L137;
        if (o2.method_6101() != 0) goto L137;
        if (o2.method_5765() != 0) goto L137;
        d3 = o2.method_23317();
        d5 = o2.method_23318();
        d7 = o2.method_23321();
        new net/minecraft/class_2828$class_2829(d3, d5 + 0.0625, d7, 0, o2.field_5976);
        o2.field_3944.method_52787(new net/minecraft/class_2828$class_2829(d3, d5 + 0.0625, d7, 0, o2.field_5976));
        new net/minecraft/class_2828$class_2829(d3, d5, d7, 0, o2.field_5976);
        o2.field_3944.method_52787(new net/minecraft/class_2828$class_2829(d3, d5, d7, 0, o2.field_5976));
          L137:
        return;
    }
}
