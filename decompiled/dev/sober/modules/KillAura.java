// === dev/sober/modules/KillAura   (dev/sober/modules/KillAura.class)
 class KillAura extends dev/sober/module/Module {
    private final Setting range;
    private final Setting charge;
    private final Setting players;
    private final Setting friends;
    private final Setting mobs;
    private final Setting animals;
    private final Setting walls;
    private final Setting rotate;
    private final Setting weaponOnly;
    private class_1309 target;
    
     void <init>() {
            // stack=9 locals=1 len=113
        super('Kill Aura', 'Hits the closest player or mob around you on its own.', dev/sober/module/Category.MOVEMENT);
        new dev/sober/setting/IntSetting('Range', 'Players and mobs within this many blocks get hit.', 4, 2, 6);
        this.range = this.add(new dev/sober/setting/IntSetting('Range', 'Players and mobs within this many blocks get hit.', 4, 2, 6));
        new dev/sober/setting/IntSetting('Charge', 'Hits once your attack is charged this many percent. 100 gives full damage.', 100, 10, 100);
        this.charge = this.add(new dev/sober/setting/IntSetting('Charge', 'Hits once your attack is charged this many percent. 100 gives full damage.', 100, 10, 100));
        this.group('Targets');
        new dev/sober/setting/BoolSetting('Players', 'Hits players.', 1);
        this.players = this.add(new dev/sober/setting/BoolSetting('Players', 'Hits players.', 1));
        new dev/sober/setting/BoolSetting('Ignore Friends', 'Never hits players on your friend list.', 1);
        java/util/Objects.requireNonNull(this.players);
        this.friends = this.add(new dev/sober/setting/BoolSetting('Ignore Friends', 'Never hits players on your friend list.', 1)).visible([lambda: getAsBoolean(this.players)]);
        new dev/sober/setting/BoolSetting('Mobs', 'Hits hostile mobs.', 1);
        this.mobs = this.add(new dev/sober/setting/BoolSetting('Mobs', 'Hits hostile mobs.', 1));
        new dev/sober/setting/BoolSetting('Animals', 'Hits animals and other peaceful mobs.', 0);
        this.animals = this.add(new dev/sober/setting/BoolSetting('Animals', 'Hits animals and other peaceful mobs.', 0));
        new dev/sober/setting/BoolSetting('Through Walls', 'Also hits what you cannot see.', 0);
        this.walls = this.add(new dev/sober/setting/BoolSetting('Through Walls', 'Also hits what you cannot see.', 0));
        this.group('Behaviour');
        new dev/sober/setting/BoolSetting('Rotate', 'Turns your view to the target before every hit.', 1);
        this.rotate = this.add(new dev/sober/setting/BoolSetting('Rotate', 'Turns your view to the target before every hit.', 1));
        new dev/sober/setting/BoolSetting('Weapons Only', 'Only hits while you hold a sword, axe, mace or trident.', 0);
        this.weaponOnly = this.add(new dev/sober/setting/BoolSetting('Weapons Only', 'Only hits while you hold a sword, axe, mace or trident.', 0));
        return;
    }
    
     void onDisable() {
            // stack=2 locals=1 len=4
        this.target = null;
        return;
    }
    
     void onTick() {
            // stack=3 locals=2 len=74
        this.target = null;
        o1 = dev/sober/modules/KillAura.mc.field_1724;
        if (o1 == null) goto L171;
        if (dev/sober/modules/KillAura.mc.field_1687 == null) goto L171;
        if (dev/sober/modules/KillAura.mc.field_1761 == null) goto L171;
        if (dev/sober/modules/KillAura.mc.field_1755 != null) goto L171;
        if (o1.method_7325() != 0) goto L171;
        if (o1.method_6115() != 0) goto L171;
        if (((java/lang/Boolean) this.weaponOnly.get()).booleanValue() == 0) goto L83;
        if (dev/sober/modules/CombatItems.isWeapon(o1.method_6047()) == 0) goto L171;
          L83:
        this.target = this.find(o1);
        if (this.target == null) goto L171;
        if (Float.compare(o1.method_7261(0.5) * 100.0, (float) ((java/lang/Integer) this.charge.get()).intValue()) < 0) goto L171;
        if (((java/lang/Boolean) this.rotate.get()).booleanValue() == 0) goto L150;
        dev/sober/modules/KillAura.face(o1, this.target);
          L150:
        dev/sober/modules/KillAura.mc.field_1761.method_2918(o1, this.target);
        o1.method_6104(net/minecraft/class_1268.field_5808);
          L171:
        return;
    }
    
    private class_1309 find(class_746 class_746) {
            // stack=4 locals=13 len=75
        o2 = class_746.method_33571();
        d3 = (double) ((java/lang/Integer) this.range.get()).intValue() * (double) ((java/lang/Integer) this.range.get()).intValue();
        o5 = null;
        d6 = 1.7976931348623157e+308;
        o8 = dev/sober/modules/KillAura.mc.field_1687.method_18112().iterator();
          L59:
        if (o8.hasNext() == 0) goto L171;
        o9 = ((net/minecraft/class_1297) o8.next());
        if ((o9 instanceof net/minecraft/class_1309) == 0) goto L168;
        o10 = ((net/minecraft/class_1309) o9);
        if (this.wanted(o10) == 0) goto L168;
        d11 = o2.method_1025(dev/sober/modules/KillAura.closest(o10.method_5829(), o2));
        if (Double.compare(d11, d3) > 0) goto L168;
        if (Double.compare(d11, d6) >= 0) goto L168;
        if (((java/lang/Boolean) this.walls.get()).booleanValue() != 0) goto L160;
        if (class_746.method_6057(o10) == 0) goto L168;
          L160:
        o5 = o10;
        d6 = d11;
          L168:
        goto L59;
          L171:
        return o5;
    }
    
    private boolean wanted(class_1309 class_1309) {
            // stack=2 locals=3 len=58
        if (class_1309 == dev/sober/modules/KillAura.mc.field_1724) goto L31;
        if (class_1309.method_5805() == 0) goto L31;
        if (class_1309.method_7325() != 0) goto L31;
        if ((class_1309 instanceof net/minecraft/class_1531) == 0) goto L33;
          L31:
        return 0;
          L33:
        if ((class_1309 instanceof net/minecraft/class_1657) == 0) goto L48;
        o2 = ((net/minecraft/class_1657) class_1309);
        goto L84;
          L48:
        if ((class_1309 instanceof net/minecraft/class_1569) == 0) goto L68;
        goto L78;
          L68:
          L78:
        goto L137;
          L84:
        if (((java/lang/Boolean) this.players.get()).booleanValue() == 0) goto L136;
        if (((java/lang/Boolean) this.friends.get()).booleanValue() == 0) goto L132;
        if (dev/sober/config/FriendStore.getInstance().isFriend(o2.method_7334().name()) != 0) goto L136;
          L132:
        goto L137;
          L136:
          L137:
        return 0;
    }
    
    private static class_243 closest(class_238 class_238, class_243 class_243) {
            // stack=12 locals=2 len=25
        new net/minecraft/class_243(net/minecraft/class_3532.method_15350(class_243.field_1352, class_238.field_1323, class_238.field_1320), net/minecraft/class_3532.method_15350(class_243.field_1351, class_238.field_1322, class_238.field_1325), net/minecraft/class_3532.method_15350(class_243.field_1350, class_238.field_1321, class_238.field_1324));
        return new net/minecraft/class_243(net/minecraft/class_3532.method_15350(class_243.field_1352, class_238.field_1323, class_238.field_1320), net/minecraft/class_3532.method_15350(class_243.field_1351, class_238.field_1322, class_238.field_1325), net/minecraft/class_3532.method_15350(class_243.field_1350, class_238.field_1321, class_238.field_1324));
    }
    
    private static void face(class_746 class_746, class_1309 class_1309) {
            // stack=8 locals=12 len=78
        o2 = class_746.method_33571();
        o3 = class_1309.method_5829().method_1005();
        d4 = o3.field_1352 - o2.field_1352;
        d6 = o3.field_1351 - o2.field_1351;
        d8 = o3.field_1350 - o2.field_1350;
        f10 = (float) java/lang/Math.toDegrees(java/lang/Math.atan2(d8, d4)) - 90.0;
        f11 = (float) (-java/lang/Math.toDegrees(java/lang/Math.atan2(d6, java/lang/Math.sqrt(d4 * d4 + d8 * d8))));
        class_746.method_36456(class_746.method_36454() + net/minecraft/class_3532.method_15393(f10 - class_746.method_36454()));
        class_746.method_36457(net/minecraft/class_3532.method_15363(f11, -90.0, 90.0));
        new net/minecraft/class_2828$class_2831(class_746.method_36454(), class_746.method_36455(), class_746.method_24828(), class_746.field_5976);
        class_746.field_3944.method_52787(new net/minecraft/class_2828$class_2831(class_746.method_36454(), class_746.method_36455(), class_746.method_24828(), class_746.field_5976));
        return;
    }
    
     String getInfoString() {
            // stack=1 locals=1 len=10
        if (this.target != null) goto L11;
        goto L23;
          L11:
          L23:
        return this.target.method_5477().getString();
    }
}
