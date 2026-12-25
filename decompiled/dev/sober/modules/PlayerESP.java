// === dev/sober/modules/PlayerESP   (dev/sober/modules/PlayerESP.class)
 class PlayerESP extends dev/sober/module/Module {
    private final Setting shapeMode;
    private final Setting color;
    private final Setting distanceColor;
    private final Setting tracers;
    private final Setting throughWalls;
    private final Setting invisible;
    private final Setting notify;
    private final Setting notifyLeave;
    private final Setting cooldown;
    private final Set present;
    private final Map lastAlert;
    
     void <init>() {
            // stack=12 locals=1 len=120
        super('Player ESP', 'Highlights other players and notifies you when someone shows up.', dev/sober/module/Category.BASE_FINDING);
        this.group('Render');
        new dev/sober/setting/EnumSetting('Shape Mode', 'How players are drawn.', dev/sober/render/ShapeMode.Both);
        this.shapeMode = this.add(new dev/sober/setting/EnumSetting('Shape Mode', 'How players are drawn.', dev/sober/render/ShapeMode.Both));
        new dev/sober/render/Color(176, 140, 240, 255);
        new dev/sober/setting/ColorSetting('Color', 'Color of the player boxes.', new dev/sober/render/Color(176, 140, 240, 255));
        this.color = this.add(new dev/sober/setting/ColorSetting('Color', 'Color of the player boxes.', new dev/sober/render/Color(176, 140, 240, 255)));
        new dev/sober/setting/BoolSetting('Distance Color', 'Close players turn red, far ones stay in your color.', 1);
        this.distanceColor = this.add(new dev/sober/setting/BoolSetting('Distance Color', 'Close players turn red, far ones stay in your color.', 1));
        new dev/sober/setting/BoolSetting('Tracers', 'Line from your crosshair to every player.', 0);
        this.tracers = this.add(new dev/sober/setting/BoolSetting('Tracers', 'Line from your crosshair to every player.', 0));
        new dev/sober/setting/BoolSetting('Through Walls', 'Boxes are visible through blocks.', 1);
        this.throughWalls = this.add(new dev/sober/setting/BoolSetting('Through Walls', 'Boxes are visible through blocks.', 1));
        new dev/sober/setting/BoolSetting('Invisible Players', 'Also shows players with an invisibility effect or potion.', 1);
        this.invisible = this.add(new dev/sober/setting/BoolSetting('Invisible Players', 'Also shows players with an invisibility effect or potion.', 1));
        this.group('Alerts');
        new dev/sober/setting/BoolSetting('Notify', 'Notification when a player comes into render distance.', 1);
        this.notify = this.add(new dev/sober/setting/BoolSetting('Notify', 'Notification when a player comes into render distance.', 1));
        new dev/sober/setting/BoolSetting('Notify Leave', 'Notification when a player leaves render distance.', 0);
        this.notifyLeave = this.add(new dev/sober/setting/BoolSetting('Notify Leave', 'Notification when a player leaves render distance.', 0));
        new dev/sober/setting/IntSetting('Cooldown', 'Seconds before the same player can notify again.', 30, 0, 300);
        this.cooldown = this.add(new dev/sober/setting/IntSetting('Cooldown', 'Seconds before the same player can notify again.', 30, 0, 300));
        new java/util/HashSet();
        this.present = new java/util/HashSet();
        new java/util/HashMap();
        this.lastAlert = new java/util/HashMap();
        return;
    }
    
     void onEnable() {
            // stack=2 locals=3 len=30
        this.present.clear();
        if (dev/sober/modules/PlayerESP.mc.field_1687 == null) goto L79;
        o1 = dev/sober/modules/PlayerESP.mc.field_1687.method_18456().iterator();
          L33:
        if (o1.hasNext() == 0) goto L79;
        o2 = ((net/minecraft/class_1657) o1.next());
        if (o2 == dev/sober/modules/PlayerESP.mc.field_1724) goto L76;
        this.present.add(o2.method_5667());
          L76:
        goto L33;
          L79:
        return;
    }
    
     void onGameLeft() {
            // stack=1 locals=1 len=4
        this.present.clear();
        return;
    }
    
     void onTick() {
            // stack=7 locals=7 len=145
        new java/util/HashSet();
        o1 = new java/util/HashSet();
        l2 = java/lang/System.currentTimeMillis();
        o4 = dev/sober/modules/PlayerESP.mc.field_1687.method_18456().iterator();
          L28:
        if (o4.hasNext() == 0) goto L217;
        o5 = ((net/minecraft/class_1657) o4.next());
        if (o5 == dev/sober/modules/PlayerESP.mc.field_1724) goto L214;
        o6 = o5.method_5667();
        o1.add(o6);
        if (this.present.contains(o6) != 0) goto L214;
        if (((java/lang/Boolean) this.notify.get()).booleanValue() == 0) goto L214;
        // lcmp l2 - ((java/lang/Long) this.lastAlert.getOrDefault(o6, java/lang/Long.valueOf(0L))).longValue() <=> (long) ((java/lang/Integer) this.cooldown.get()).intValue() * 1000
        if (cmp < 0) goto L214;
        this.lastAlert.put(o6, java/lang/Long.valueOf(l2));
        /* new java/lang/Object[] */
        new array[0] = o5.method_5477().getString();
        new array[1] = java/lang/Long.valueOf(java/lang/Math.round(java/lang/Math.sqrt(o5.method_5858(dev/sober/modules/PlayerESP.mc.field_1724))));
        '%s spotted, %d blocks away.'.info(2, new array);
          L214:
        goto L28;
          L217:
        if (((java/lang/Boolean) this.notifyLeave.get()).booleanValue() == 0) goto L339;
        o4 = this.present.iterator();
          L244:
        if (o4.hasNext() == 0) goto L339;
        o5 = ((java/util/UUID) o4.next());
        if (o1.contains(o5) != 0) goto L336;
        if (dev/sober/modules/PlayerESP.mc.method_1562() != null) goto L290;
        goto L301;
          L290:
          L301:
        o6 = dev/sober/modules/PlayerESP.mc.method_1562().method_2871(o5);
        /* new java/lang/Object[] */
        if (o6 == null) goto L329;
        goto L332;
          L329:
          L332:
        0[o6.method_2966().name()] = 'A player';
        1.info(new array, new array);
          L336:
        goto L244;
          L339:
        this.present.clear();
        this.present.addAll(o1);
        return;
    }
    
     void onRender(Render3D render3D) {
            // stack=10 locals=10 len=125
        f2 = dev/sober/modules/PlayerESP.mc.method_61966().method_60637(1);
        if (((java/lang/Boolean) this.throughWalls.get()).booleanValue() != 0) goto L34;
        goto L35;
          L34:
          L35:
        1.setDepthTest(0);
        o3 = dev/sober/modules/PlayerESP.mc.field_1687.method_18456().iterator();
          L53:
        if (o3.hasNext() == 0) goto L303;
        o4 = ((net/minecraft/class_1657) o3.next());
        if (o4 == dev/sober/modules/PlayerESP.mc.field_1724) goto L300;
        if (o4.method_5767() == 0) goto L116;
        if (o4.method_5851() != 0) goto L116;
        if (((java/lang/Boolean) this.invisible.get()).booleanValue() == 0) goto L300;
          L116:
        o5 = o4.method_30950(f2).method_1020(o4.method_73189());
        o6 = o4.method_5829().method_997(o5).method_1014(0.05);
        o7 = ((dev/sober/render/Color) this.color.get());
        if (((java/lang/Boolean) this.distanceColor.get()).booleanValue() == 0) goto L230;
        d8 = java/lang/Math.min(1.0, java/lang/Math.sqrt(o4.method_5858(dev/sober/modules/PlayerESP.mc.field_1724)) / 48.0);
        new dev/sober/render/Color(255, 70, 90, o7.a());
        o7 = new dev/sober/render/Color(255, 70, 90, o7.a()).lerp(o7, d8);
          L230:
        render3D.box(o6, o7, o7, ((dev/sober/render/ShapeMode) this.shapeMode.get()));
        if (((java/lang/Boolean) this.tracers.get()).booleanValue() == 0) goto L300;
        d8 = o6.method_1005();
        render3D.tracer(d8.field_1352, d8.field_1351, d8.field_1350, o7.scaleAlpha(0.8));
          L300:
        goto L53;
          L303:
        render3D.setDepthTest(0);
        return;
    }
    
     String getInfoString() {
            // stack=1 locals=1 len=11
        if (this.present.isEmpty() == 0) goto L16;
        goto L28;
          L16:
          L28:
        return java/lang/String.valueOf(this.present.size());
    }
}
