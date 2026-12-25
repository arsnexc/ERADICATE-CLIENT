// === dev/sober/modules/Jesus   (dev/sober/modules/Jesus.class)
final class Jesus extends dev/sober/module/BusModule {
    static Jesus active;
    private static final String SOLID;
    private static final String IGNORE;
    private static final double ASCEND_SPEED;
    private final BooleanSetting powderSnow;
    private final ModeSetting waterMode;
    private final BooleanSetting dipIfBurning;
    private final BooleanSetting dipOnSneakWater;
    private final BooleanSetting dipOnFallWater;
    private final NumberSetting dipFallHeightWater;
    private final ModeSetting lavaMode;
    private final BooleanSetting dipIfFireResistant;
    private final BooleanSetting dipOnSneakLava;
    private final BooleanSetting dipOnFallLava;
    private final NumberSetting dipFallHeightLava;
    private int ascending;
    private boolean inBubbleColumn;
    
     void <init>() {
            // stack=11 locals=1 len=207
        super('jesus', 'Jesus', 'Walk on liquids and powder snow like Jesus.', dev/sober/module/ModuleCategory.MOVEMENT);
        new dev/sober/setting/lite/BooleanSetting('Powder Snow', 1);
        this.powderSnow = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('powder-snow', new dev/sober/setting/lite/BooleanSetting('Powder Snow', 1)));
        /* new java/lang/String[] */
        new array[0] = 'Solid';
        new array[1] = 'Ignore';
        'Water Mode' = new dev/sober/setting/lite/ModeSetting('Solid', 2, new array);
        this.waterMode = ((dev/sober/setting/lite/ModeSetting) 'water-mode'.addSetting(new dev/sober/setting/lite/ModeSetting{}, new dev/sober/setting/lite/ModeSetting{}));
        new dev/sober/setting/lite/BooleanSetting('Dip If Burning', 1);
        this.dipIfBurning = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('dip-if-burning', new dev/sober/setting/lite/BooleanSetting('Dip If Burning', 1)));
        new dev/sober/setting/lite/BooleanSetting('Water Dip On Sneak', 1);
        this.dipOnSneakWater = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('water-dip-on-sneak', new dev/sober/setting/lite/BooleanSetting('Water Dip On Sneak', 1)));
        new dev/sober/setting/lite/BooleanSetting('Water Dip On Fall', 1);
        this.dipOnFallWater = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('water-dip-on-fall', new dev/sober/setting/lite/BooleanSetting('Water Dip On Fall', 1)));
        new dev/sober/setting/lite/NumberSetting('Water Dip Fall Height', 4.0, 1.0f, 255.0);
        this.dipFallHeightWater = ((dev/sober/setting/lite/NumberSetting) this.addSetting('water-dip-fall-height', new dev/sober/setting/lite/NumberSetting('Water Dip Fall Height', 4.0, 1.0f, 255.0).step(1.0f)));
        /* new java/lang/String[] */
        new array[0] = 'Solid';
        new array[1] = 'Ignore';
        'Lava Mode' = new dev/sober/setting/lite/ModeSetting('Solid', 2, new array);
        this.lavaMode = ((dev/sober/setting/lite/ModeSetting) 'lava-mode'.addSetting(new dev/sober/setting/lite/ModeSetting{}, new dev/sober/setting/lite/ModeSetting{}));
        new dev/sober/setting/lite/BooleanSetting('Dip If Resistant', 1);
        this.dipIfFireResistant = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('dip-if-resistant', new dev/sober/setting/lite/BooleanSetting('Dip If Resistant', 1)));
        new dev/sober/setting/lite/BooleanSetting('Lava Dip On Sneak', 1);
        this.dipOnSneakLava = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('lava-dip-on-sneak', new dev/sober/setting/lite/BooleanSetting('Lava Dip On Sneak', 1)));
        new dev/sober/setting/lite/BooleanSetting('Lava Dip On Fall', 1);
        this.dipOnFallLava = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('lava-dip-on-fall', new dev/sober/setting/lite/BooleanSetting('Lava Dip On Fall', 1)));
        new dev/sober/setting/lite/NumberSetting('Lava Dip Fall Height', 4.0, 1.0f, 255.0);
        this.dipFallHeightLava = ((dev/sober/setting/lite/NumberSetting) this.addSetting('lava-dip-fall-height', new dev/sober/setting/lite/NumberSetting('Lava Dip Fall Height', 4.0, 1.0f, 255.0).step(1.0f)));
        this.ascending = 10;
        this.dipIfBurning.visibleWhen([lambda: getAsBoolean(this)]);
        this.dipOnSneakWater.visibleWhen([lambda: getAsBoolean(this)]);
        this.dipOnFallWater.visibleWhen([lambda: getAsBoolean(this)]);
        this.dipFallHeightWater.visibleWhen([lambda: getAsBoolean(this)]);
        this.dipIfFireResistant.visibleWhen([lambda: getAsBoolean(this)]);
        this.dipOnSneakLava.visibleWhen([lambda: getAsBoolean(this)]);
        this.dipOnFallLava.visibleWhen([lambda: getAsBoolean(this)]);
        this.dipFallHeightLava.visibleWhen([lambda: getAsBoolean(this)]);
        return;
    }
    
     void onEnable() {
            // stack=4 locals=1 len=12
        this.inBubbleColumn = 0;
        dev/sober/modules/Jesus.active = this;
        this.on(dev/sober/event/impl/TickEvent.TYPE, dev/sober/event/Stage.POST, [lambda: accept(this)]);
        return;
    }
    
     void onDisable() {
            // stack=2 locals=1 len=6
        dev/sober/modules/Jesus.active = null;
        this.inBubbleColumn = 0;
        return;
    }
    
    private void onPostTick(TickEvent tickEvent) {
            // stack=4 locals=8 len=119
        i2 = this.inBubbleColumn;
        this.inBubbleColumn = 0;
        o3 = net/minecraft/class_310.method_1551();
        o4 = o3.field_1724;
        if (o4 == null) goto L280;
        if (o3.field_1687 == null) goto L280;
        if (o4.method_20232() != 0) goto L280;
        if (o4.method_5799() == 0) goto L57;
        if (this.waterShouldBeSolid(o4) == 0) goto L280;
          L57:
        if (o4.method_5771() == 0) goto L74;
        if (this.lavaShouldBeSolid(o4) == 0) goto L280;
          L74:
        if (o4.method_5765() == 0) goto L90;
        goto L92;
          L90:
          L92:
        o5 = o4;
        if (o5 == null) goto L280;
        if (i2 == 0) goto L142;
        if (o3.field_1690.field_1903.method_1434() == 0) goto L280;
        if (Double.compare(o5.method_18798().field_1351, 0.11) >= 0) goto L280;
        dev/sober/modules/Jesus.setVelocityY(o5, 0.11);
        goto L280;
          L142:
        if (o5.method_5799() != 0) goto L267;
        if (o5.method_5771() != 0) goto L267;
        o6 = o3.field_1687.method_8320(o5.method_24515().method_10074());
        i7 = ((java/lang/Boolean) o6.method_61767(net/minecraft/class_2741.field_12508, java/lang/Boolean.valueOf(0))).booleanValue();
        if (this.ascending != 0) goto L213;
        dev/sober/modules/Jesus.setVelocityY(o5, 0.11);
        goto L254;
          L213:
        if (this.ascending != 1) goto L254;
        if (o6.method_27852(net/minecraft/class_2246.field_10382) != 0) goto L248;
        if (o6.method_27852(net/minecraft/class_2246.field_10164) != 0) goto L248;
        if (i7 == 0) goto L254;
          L248:
        dev/sober/modules/Jesus.setVelocityY(o5, 0.0);
          L254:
        this.ascending = this.ascending + 1;
        goto L280;
          L267:
        dev/sober/modules/Jesus.setVelocityY(o5, 0.11);
        this.ascending = 0;
          L280:
        return;
    }
    
    private static void setVelocityY(class_1297 class_1297, double double) {
            // stack=7 locals=4 len=11
        o3 = class_1297.method_18798();
        class_1297.method_18800(o3.field_1352, double, o3.field_1350);
        return;
    }
    
    private boolean waterShouldBeSolid(class_746 class_746) {
            // stack=4 locals=2 len=58
        if (class_746.method_7325() != 0) goto L17;
        if (class_746.method_31549().field_7479 == 0) goto L19;
          L17:
        return 0;
          L19:
        if ((class_746.method_5854() instanceof net/minecraft/class_10255) == 0) goto L31;
        return 0;
          L31:
        if (dev/sober/modules/Fly.active == null) goto L39;
        return 0;
          L39:
        if (this.dipIfBurning.get() == 0) goto L58;
        if (class_746.method_5809() == 0) goto L58;
        return 0;
          L58:
        if (this.dipOnSneakWater.get() == 0) goto L85;
        if (net/minecraft/class_310.method_1551().field_1690.field_1832.method_1434() == 0) goto L85;
        return 0;
          L85:
        if (this.dipOnFallWater.get() == 0) goto L115;
        if (Double.compare(class_746.field_6017, (double) this.dipFallHeightWater.getInt()) <= 0) goto L115;
        goto L124;
          L115:
          L124:
        return this.waterMode.is('Solid');
    }
    
    private boolean lavaShouldBeSolid(class_746 class_746) {
            // stack=4 locals=2 len=56
        if (class_746.method_7325() != 0) goto L17;
        if (class_746.method_31549().field_7479 == 0) goto L19;
          L17:
        return 0;
          L19:
        if ((class_746.method_5854() instanceof net/minecraft/class_4985) == 0) goto L31;
        return 0;
          L31:
        if (this.isLavaDangerous(class_746) == 0) goto L53;
        if (this.lavaMode.is('Solid') == 0) goto L53;
        return 1;
          L53:
        if (this.dipOnSneakLava.get() == 0) goto L80;
        if (net/minecraft/class_310.method_1551().field_1690.field_1832.method_1434() == 0) goto L80;
        return 0;
          L80:
        if (this.dipOnFallLava.get() == 0) goto L110;
        if (Double.compare(class_746.field_6017, (double) this.dipFallHeightLava.getInt()) <= 0) goto L110;
        goto L119;
          L110:
          L119:
        return this.lavaMode.is('Solid');
    }
    
    private boolean isLavaDangerous(class_746 class_746) {
            // stack=6 locals=3 len=28
        if (this.dipIfFireResistant.get() != 0) goto L12;
        return 1;
          L12:
        o2 = class_746.method_6112(net/minecraft/class_1294.field_5918);
        if (o2 != null) goto L28;
        goto L53;
          L28:
        if (Double.compare((double) o2.method_5584(), 300.0 * class_746.method_45325(net/minecraft/class_5134.field_51579)) > 0) goto L52;
        goto L53;
          L52:
          L53:
        return 0;
    }
    
     boolean canWalkOnFluid(class_3610 class_3610) {
            // stack=2 locals=4 len=39
        o2 = net/minecraft/class_310.method_1551().field_1724;
        if (o2 == null) goto L77;
        if (o2.method_5681() != 0) goto L77;
        o3 = class_3610.method_15772();
        if (o3 == net/minecraft/class_3612.field_15910) goto L37;
        if (o3 != net/minecraft/class_3612.field_15909) goto L49;
          L37:
        if (this.waterShouldBeSolid(o2) == 0) goto L49;
        goto L76;
          L49:
        if (o3 == net/minecraft/class_3612.field_15908) goto L63;
        if (o3 != net/minecraft/class_3612.field_15907) goto L75;
          L63:
        if (this.lavaShouldBeSolid(o2) == 0) goto L75;
        goto L76;
          L75:
          L76:
        return 0;
          L77:
        return 0;
    }
    
     class_265 collisionShape(class_1941 class_1941, class_2680 class_2680, class_2338 class_2338, class_265 class_265) {
            // stack=6 locals=8 len=80
        o5 = class_2680.method_26227();
        if (o5.method_15769() == 0) goto L17;
        return class_265;
          L17:
        o6 = net/minecraft/class_310.method_1551();
        if (class_1941 != o6.field_1687) goto L173;
        if (o6.method_18854() == 0) goto L173;
        o7 = o6.field_1724;
        if (o7 != null) goto L54;
        return class_265;
          L54:
        if (class_2680.method_27852(net/minecraft/class_2246.field_10382) != 0) goto L75;
        if (o5.method_15772() != net/minecraft/class_3612.field_15910) goto L112;
          L75:
        if (o7.method_5799() != 0) goto L112;
        if (this.waterShouldBeSolid(o7) == 0) goto L112;
        if (Double.compare((double) class_2338.method_10264(), o7.method_23318() - 1.0) > 0) goto L112;
        return net/minecraft/class_259.method_1077();
          L112:
        if (class_2680.method_27852(net/minecraft/class_2246.field_10164) == 0) goto L170;
        if (o7.method_5771() != 0) goto L170;
        if (this.lavaShouldBeSolid(o7) == 0) goto L170;
        if (this.isLavaDangerous(o7) != 0) goto L164;
        if (Double.compare((double) class_2338.method_10264(), o7.method_23318() - 1.0) > 0) goto L170;
          L164:
        goto L172;
          L170:
          L172:
        return class_265;
          L173:
        return class_265;
    }
    
     boolean canWalkOnPowderSnow() {
            // stack=1 locals=1 len=4
        return this.powderSnow.get();
    }
    
     void markInBubbleColumn() {
            // stack=2 locals=1 len=4
        this.inBubbleColumn = 1;
        return;
    }
    
    private /*syn*/ boolean lambda$new$7() {
            // stack=2 locals=1 len=13
        if (this.lavaMode.is('Solid') == 0) goto L26;
        if (this.dipOnFallLava.get() == 0) goto L26;
        goto L27;
          L26:
          L27:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$6() {
            // stack=2 locals=1 len=5
        return this.lavaMode.is('Solid');
    }
    
    private /*syn*/ boolean lambda$new$5() {
            // stack=2 locals=1 len=5
        return this.lavaMode.is('Solid');
    }
    
    private /*syn*/ boolean lambda$new$4() {
            // stack=2 locals=1 len=5
        return this.lavaMode.is('Solid');
    }
    
    private /*syn*/ boolean lambda$new$3() {
            // stack=2 locals=1 len=13
        if (this.waterMode.is('Solid') == 0) goto L26;
        if (this.dipOnFallWater.get() == 0) goto L26;
        goto L27;
          L26:
          L27:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$2() {
            // stack=2 locals=1 len=5
        return this.waterMode.is('Solid');
    }
    
    private /*syn*/ boolean lambda$new$1() {
            // stack=2 locals=1 len=5
        return this.waterMode.is('Solid');
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=2 locals=1 len=5
        return this.waterMode.is('Solid');
    }
}
