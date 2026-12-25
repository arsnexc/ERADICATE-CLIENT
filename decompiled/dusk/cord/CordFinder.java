// === dusk/cord/CordFinder   (dusk/cord/CordFinder.class)
final class CordFinder extends dev/sober/module/Module implements net/fabricmc/api/ClientModInitializer {
    private final Setting interval;
    private final Setting slotNumber;
    private final Setting refill;
    private final BoostPace pace;
    private class_490 refillScreen;
    private int retry;
    private final Setting overworld;
    private final Setting nether;
    private final Setting end;
    private final Setting color;
    private final Setting beam;
    private final Setting path;
    private Path file;
    private final BlockDodge dodge;
    private final Setting steer;
    private final Setting boost;
    private final Setting dodgeEnabled;
    private class_243 target;
    private class_243 previous;
    private class_243 start;
    private class_243 forward;
    private class_243 side;
    private class_243 up;
    private class_1937 world;
    private Object rider;
    private double length;
    private final Route$Checkpoints checkpoints;
    private double yawRate;
    private double pitchRate;
    private boolean levelGuide;
    
     void <init>() {
            // stack=12 locals=1 len=145
        super('Cord Finder', 'Enter X Y Z for each dimension. Blank disables a target.', dev/sober/module/Category.BASE_FINDING);
        new dusk/cord/BoostPace();
        this.pace = new dusk/cord/BoostPace();
        new dusk/cord/BlockDodge();
        this.dodge = new dusk/cord/BlockDodge();
        new dusk/cord/Route$Checkpoints();
        this.checkpoints = new dusk/cord/Route$Checkpoints();
        this.group('Destinations (X Y Z)');
        this.overworld = this.destination('Overworld');
        this.nether = this.destination('Nether');
        this.end = this.destination('End');
        this.group('Appearance');
        new dev/sober/render/Color(53, 230, 255, 255);
        new dev/sober/setting/ColorSetting('Color', 'Beam and guide color', new dev/sober/render/Color(53, 230, 255, 255));
        this.color = this.add(new dev/sober/setting/ColorSetting('Color', 'Beam and guide color', new dev/sober/render/Color(53, 230, 255, 255)));
        new dev/sober/setting/EnumSetting('Beam', 'Destination marker', dusk/cord/CordFinder$Beam.Beacon);
        this.beam = this.add(new dev/sober/setting/EnumSetting('Beam', 'Destination marker', dusk/cord/CordFinder$Beam.Beacon));
        new dev/sober/setting/EnumSetting('Path', 'Direct line through terrain', dusk/cord/CordFinder$PathStyle.Arrows);
        this.path = this.add(new dev/sober/setting/EnumSetting('Path', 'Direct line through terrain', dusk/cord/CordFinder$PathStyle.Arrows));
        this.group('Elytra - hold sneak to pause');
        new dev/sober/setting/BoolSetting('Auto Fly', 'Cruise at target Y and climb over water. Enable Block Dodge for terrain.', 0);
        this.steer = this.add(new dev/sober/setting/BoolSetting('Auto Fly', 'Cruise at target Y and climb over water. Enable Block Dodge for terrain.', 0));
        new dev/sober/setting/BoolSetting('Block Dodge', 'Steer around terrain during Auto Fly. Water checks stay on.', 0);
        this.dodgeEnabled = this.add(new dev/sober/setting/BoolSetting('Block Dodge', 'Steer around terrain during Auto Fly. Water checks stay on.', 0));
        new dev/sober/setting/BoolSetting('Auto Rockets', 'Paced boosts at checkpoints and on slow detours.', 0);
        this.boost = this.add(new dev/sober/setting/BoolSetting('Auto Rockets', 'Paced boosts at checkpoints and on slow detours.', 0));
        new dev/sober/setting/IntSetting('Boost gap', 'Minimum seconds between rockets', 3, 2, 8);
        this.interval = this.add(new dev/sober/setting/IntSetting('Boost gap', 'Minimum seconds between rockets', 3, 2, 8));
        new dev/sober/setting/BoolSetting('Auto Refill', 'Swap inventory rockets into the chosen slot when the hotbar runs out', 0);
        this.refill = this.add(new dev/sober/setting/BoolSetting('Auto Refill', 'Swap inventory rockets into the chosen slot when the hotbar runs out', 0));
        new dev/sober/setting/IntSetting('Rocket slot', 'Hotbar position, counted from the left', 9, 1, 9);
        this.slotNumber = this.add(new dev/sober/setting/IntSetting('Rocket slot', 'Hotbar position, counted from the left', 9, 1, 9));
        return;
    }
    
    private Setting destination(String s) {
            // stack=6 locals=2 len=9
        new dev/sober/setting/StringSetting(s, 'Block coordinates, e.g. -120 64 350. Clear to remove.', '');
        return this.add(new dev/sober/setting/StringSetting(s, 'Block coordinates, e.g. -120 64 350. Clear to remove.', ''));
    }
    
     void onInitializeClient() {
            // stack=3 locals=5 len=103
        dev/sober/SoberClient.MODULES.add(this);
        o1 = net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-cord-finder.json');
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.isRegularFile(0, new array) == 0) goto L187;
        o2 = com/google/gson/JsonParser.parseString(java/nio/file/Files.readString(o1)).getAsJsonObject();
        o3 = this.getSettings().iterator();
          L56:
        if (o3.hasNext() == 0) goto L105;
        o4 = ((dev/sober/setting/Setting) o3.next());
        if (o2.has(o4.name) == 0) goto L102;
        o4.load(o2.get(o4.name));
          L102:
        goto L56;
          L105:
        if (o2.has('Block Dodge') != 0) goto L144;
        if (o2.has('blockDodge') == 0) goto L144;
        this.dodgeEnabled.set(java/lang/Boolean.valueOf(o2.get('blockDodge').getAsBoolean()));
          L144:
        if (o2.has('enabled') == 0) goto L168;
        this.setEnabledSilently(o2.get('enabled').getAsBoolean());
          L168:
        goto L187;
        o2 = o1;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o2))]);
          L187:
        this.file = o1;
        o2 = this.getSettings().iterator();
          L202:
        if (o2.hasNext() == 0) goto L235;
        o3 = ((dev/sober/setting/Setting) o2.next());
        o3.onChanged([lambda: accept(this)]);
        goto L202;
          L235:
        net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents.END_CLIENT_TICK.register([lambda: onEndTick(this)]);
        net/fabricmc/fabric/api/client/rendering/v1/world/WorldRenderEvents.END_MAIN.register([lambda: endMain(this)]);
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=3
        this.save();
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=5
        this.resetRoute();
        this.save();
        return;
    }
    
    private void save() {
            // stack=3 locals=4 len=48
        if (this.file != null) goto L8;
        return;
          L8:
        new com/google/gson/JsonObject();
        o1 = new com/google/gson/JsonObject();
        o2 = this.getSettings().iterator();
          L26:
        if (o2.hasNext() == 0) goto L60;
        o3 = ((dev/sober/setting/Setting) o2.next());
        o1.add(o3.name, o3.save());
        goto L26;
          L60:
        o1.addProperty('enabled', java/lang/Boolean.valueOf(this.isActive()));
        /* new java/nio/file/OpenOption[] */
        java/nio/file/Files.writeString(o1.toString(), 0, new array);
        goto L109;
        o1 = this.file;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o1))]);
          L109:
        return;
    }
    
    private static class_310 client() {
            // stack=1 locals=0 len=2
        return net/minecraft/class_310.method_1551();
    }
    
    static class_243 parse(String s) {
            // stack=10 locals=5 len=63
        o1 = s.trim().split('(?:\\s*,\\s*|\\s+)');
        if (o1.length == 3) goto L19;
        return null;
          L19:
        i2 = java/lang/Integer.parseInt(o1[0]);
        i3 = java/lang/Integer.parseInt(o1[1]);
        i4 = java/lang/Integer.parseInt(o1[2]);
        // lcmp java/lang/Math.abs((long) i2) <=> 30000000
        if (cmp > 0) goto L80;
        // lcmp java/lang/Math.abs((long) i4) <=> 30000000
        if (cmp > 0) goto L80;
        if (i3 < -2048) goto L80;
        if (i3 <= 2047) goto L82;
          L80:
        return null;
          L82:
        new net/minecraft/class_243((double) i2 + 0.5, (double) i3, (double) i4 + 0.5);
        return new net/minecraft/class_243((double) i2 + 0.5, (double) i3, (double) i4 + 0.5);
        i2 = <stack-empty>;
        return null;
    }
    
    private void resetSteering() {
            // stack=6 locals=1 len=10
        this.dodge.reset();
        this.pitchRate = 0.0;
        this.yawRate = 0.0;
        return;
    }
    
    private void resetRoute() {
            // stack=5 locals=1 len=21
        this.resetSteering();
        this.pace.cancel();
        null.start = null;
        this.previous = this;
        this.target = this;
        this.world = null;
        this.rider = null;
        return;
    }
    
    private double height() {
            // stack=2 locals=1 len=9
        if (this.beam.get() != dusk/cord/CordFinder$Beam.Post) goto L19;
        goto L22;
          L19:
          L22:
        return 96.0;
    }
    
    private void anchor(class_243 class_243) {
            // stack=10 locals=3 len=83
        this.checkpoints.reset();
        if (((java/lang/Boolean) this.steer.get()).booleanValue() == 0) goto L40;
        if (dusk/cord/CordFinder.client().field_1724.method_6128() == 0) goto L40;
        goto L41;
          L40:
          L41:
        1.levelGuide = 0;
        if (this.levelGuide == 0) goto L77;
        new net/minecraft/class_243(class_243.field_1352, this.target.field_1351, class_243.field_1350);
        goto L78;
          L77:
          L78:
        new net/minecraft/class_243(class_243.field_1352, this.target.field_1351, class_243.field_1350).start = class_243;
        o2 = this.target.method_1020(this.start);
        this.length = o2.method_1033();
        this.forward = o2.method_1029();
        new net/minecraft/class_243(0.0, 1.0, 0.0);
        this.side = this.forward.method_1036(new net/minecraft/class_243(0.0, 1.0, 0.0)).method_1029();
        if (Double.compare(this.side.method_1027(), 0.01) >= 0) goto L161;
        new net/minecraft/class_243(1.0, 0.0, 0.0);
        this.side = new net/minecraft/class_243(1.0, 0.0, 0.0);
          L161:
        this.up = this.side.method_1036(this.forward);
        return;
    }
    
    private static int findRocket(class_746 class_746, int int, int int2) {
            // stack=2 locals=4 len=18
        i3 = int;
          L2:
        if (i3 >= int2) goto L32;
        if (class_746.method_31548().method_5438(i3).method_31574(net/minecraft/class_1802.field_8639) == 0) goto L26;
        return i3;
          L26:
        i3 += 1;
        goto L2;
          L32:
        return 1;
    }
    
    private boolean mayRefill(class_310 class_310) {
            // stack=3 locals=3 len=77
        o2 = class_310.field_1724;
        if (o2 == null) goto L174;
        if (o2 != this.rider) goto L174;
        if (class_310.field_1687 != this.world) goto L174;
        if (o2.method_5805() == 0) goto L174;
        if (o2.method_6128() == 0) goto L174;
        if (o2.method_7325() != 0) goto L174;
        if (o2.method_6115() != 0) goto L174;
        if (o2.method_5715() != 0) goto L174;
        if (o2.method_5799() != 0) goto L174;
        if (class_310.method_1569() == 0) goto L174;
        if (class_310.field_1761 == null) goto L174;
        if (this.isActive() == 0) goto L174;
        if (((java/lang/Boolean) this.boost.get()).booleanValue() == 0) goto L174;
        if (((java/lang/Boolean) this.refill.get()).booleanValue() == 0) goto L174;
        if (o2.field_7512 != o2.field_7498) goto L174;
        if (o2.field_7498.method_34255().method_7960() == 0) goto L174;
        if (o2.method_6079().method_31574(net/minecraft/class_1802.field_8639) != 0) goto L174;
        if (dusk/cord/CordFinder.findRocket(o2, 0, 9) >= 0) goto L174;
        goto L175;
          L174:
          L175:
        return 0;
    }
    
    private void refillTick(class_310 class_310) {
            // stack=6 locals=5 len=65
        o2 = this.refillScreen;
        this.refillScreen = null;
        if (class_310.field_1755 == o2) goto L19;
        return;
          L19:
        if (this.mayRefill(class_310) != 0) goto L40;
        if (class_310.field_1755 != o2) goto L39;
        o2.method_25419();
          L39:
        return;
          L40:
        i3 = dusk/cord/CordFinder.findRocket(class_310.field_1724, 9, 36);
        if (i3 < 0) goto L96;
        class_310.field_1761.method_2906(class_310.field_1724.field_7498.field_7763, i3, ((java/lang/Integer) this.slotNumber.get()).intValue() - 1, net/minecraft/class_1713.field_7791, class_310.field_1724);
          L96:
        if (class_310.field_1755 != o2) goto L128;
        o2.method_25419();
        goto L128;
        o4 = <stack-empty>;
        if (class_310.field_1755 != o2) goto L125;
        o2.method_25419();
          L125:
        throw o4;
          L128:
        return;
    }
    
    private void tick(class_310 class_310) {
            // stack=14 locals=28 len=595
        if (this.refillScreen == null) goto L13;
        this.refillTick(class_310);
        return;
          L13:
        if (this.retry <= 0) goto L30;
        this.retry = this.retry - 1;
          L30:
        o2 = class_310.field_1724;
        if (this.isActive() == 0) goto L88;
        if (o2 == null) goto L88;
        if (class_310.field_1687 == null) goto L88;
        if (o2.method_5805() == 0) goto L88;
        if (o2.method_7325() != 0) goto L88;
        if (class_310.field_1755 != null) goto L88;
        if (class_310.method_1493() != 0) goto L88;
        if (class_310.method_1569() != 0) goto L93;
          L88:
        this.resetRoute();
        return;
          L93:
        o3 = class_310.field_1687.method_27983();
        if (o3.equals(net/minecraft/class_1937.field_25179) == 0) goto L118;
        goto L153;
          L118:
        if (o3.equals(net/minecraft/class_1937.field_25180) == 0) goto L135;
        goto L153;
          L135:
        if (o3.equals(net/minecraft/class_1937.field_25181) == 0) goto L152;
        goto L153;
          L152:
          L153:
        o4 = null;
        if (o4 != null) goto L164;
        goto L175;
          L164:
          L175:
        o5 = dusk/cord/CordFinder.parse(((java/lang/String) o4.get()));
        if (o5 != null) goto L187;
        this.resetRoute();
        return;
          L187:
        o6 = o2.method_73189();
        if (this.world != class_310.field_1687) goto L240;
        if (this.rider != o2) goto L240;
        if (o5.equals(this.target) == 0) goto L240;
        if (Double.compare(this.previous.method_1025(o6), 4096.0) <= 0) goto L275;
          L240:
        this.resetRoute();
        this.world = class_310.field_1687;
        this.rider = o2;
        this.target = o5;
        this.previous = o6;
        this.anchor(o6);
          L275:
        o7 = this.previous.method_1020(o5);
        o8 = o6.method_1020(this.previous);
        this.previous = o6;
        if (dusk/cord/Route.touches(o7.field_1352, o7.field_1351, o7.field_1350, o8.field_1352, o8.field_1351, o8.field_1350, this.height()) == 0) goto L369;
        this.resetRoute();
        o4.set('');
        class_310.field_1705.method_1758(net/minecraft/class_2561.method_43470('Point reached'), 0);
        return;
          L369:
        o9 = o6.method_1020(this.start);
        if (this.levelGuide == 0) goto L407;
        new net/minecraft/class_243(o9.field_1352, 0.0, o9.field_1350);
        o9 = new net/minecraft/class_243(o9.field_1352, 0.0, o9.field_1350);
          L407:
        d10 = o9.method_1026(this.forward);
        if (((java/lang/Boolean) this.steer.get()).booleanValue() == 0) goto L449;
        if (o2.method_6128() == 0) goto L449;
        goto L450;
          L449:
          L450:
        if (1 != 0) goto L496;
        if (Double.compare(d10, -12.0) < 0) goto L496;
        if (Double.compare(d10, this.length) >= 0) goto L496;
        if (Double.compare(o9.method_1020(this.forward.method_1021(d10)).method_1027(), 144.0) <= 0) goto L505;
          L496:
        this.anchor(o6);
        d10 = 0.0;
          L505:
        switch (((dusk/cord/CordFinder$PathStyle) this.path.get()).ordinal()) {
          // (switch bodies unparsed)
        }
          L548:
        new java/lang/MatchException(null, null);
        throw new java/lang/MatchException(null, null);
          L558:
        goto L567;
          L562:
        goto L567;
          L566:
          L567:
        i12 = 0;
        i13 = this.checkpoints.cross(d10, this.length, i12);
        if (o2.method_6128() == 0) goto L607;
        if (o2.method_5715() != 0) goto L607;
        if (o2.method_5799() == 0) goto L619;
          L607:
        this.resetSteering();
        this.pace.cancel();
        return;
          L619:
        o14 = o5.method_1020(o6);
        o15 = o2.method_18798();
        d16 = o14.method_37267();
        i18 = 0;
        if (((java/lang/Boolean) this.steer.get()).booleanValue() == 0) goto L924;
        if (Double.compare(d16, 0.1) > 0) goto L677;
        goto L694;
          L677:
          L694:
        d19 = java/lang/Math.toDegrees(java/lang/Math.atan2((-o14.field_1352), o14.field_1350));
        d21 = dusk/cord/FlightPlan.cruise(o14.field_1351, o15.field_1351);
        new dusk/cord/FlightPlan$Heading(d19, d21);
        o23 = new dusk/cord/FlightPlan$Heading(d19, d21);
        i18 = this.dodge.waterAhead(class_310, o23);
        if (i18 == 0) goto L760;
        new dusk/cord/FlightPlan$Heading(d19, java/lang/Math.min(-23.0, d21));
        o23 = new dusk/cord/FlightPlan$Heading(d19, java/lang/Math.min(-23.0, d21));
          L760:
        if (((java/lang/Boolean) this.dodgeEnabled.get()).booleanValue() != 0) goto L781;
        if (i18 == 0) goto L820;
          L781:
        o23 = this.dodge.choose(class_310, o23, java/lang/Math.max(12.0, o14.method_1033()));
        if (o23 != null) goto L827;
        this.pitchRate = 0.0;
        this.yawRate = 0.0;
        return;
          L820:
        this.dodge.reset();
          L827:
        this.yawRate = dusk/cord/FlightPlan.ease(dusk/cord/FlightPlan.wrap(o23.yaw() - (double) o2.method_36454()), this.yawRate, 6.0);
        if (i18 == 0) goto L882;
        goto L885;
          L882:
          L885:
        o23.pitch() - (double) o2.method_36455().pitchRate = dusk/cord/FlightPlan.ease(this.pitchRate, 5.0, 3.0);
        o2.method_36456((float) (double) o2.method_36454() + this.yawRate);
        o2.method_36457((float) (double) o2.method_36455() + this.pitchRate);
        goto L928;
          L924:
        this.resetSteering();
          L928:
        if (((java/lang/Boolean) this.boost.get()).booleanValue() == 0) goto L958;
        if (class_310.field_1761 == null) goto L958;
        if (o2.method_6115() == 0) goto L966;
          L958:
        this.pace.cancel();
        return;
          L966:
        if (this.retry != 0) goto L1019;
        if (this.mayRefill(class_310) == 0) goto L1019;
        if (dusk/cord/CordFinder.findRocket(o2, 9, 36) < 0) goto L1019;
        this.retry = 40;
        new net/minecraft/class_490(o2);
        this.refillScreen = new net/minecraft/class_490(o2);
        class_310.method_1507(this.refillScreen);
        return;
          L1019:
        d19 = java/lang/System.nanoTime();
        if (this.dodge.diverting() != 0) goto L1039;
        if (i18 == 0) goto L1043;
          L1039:
        goto L1044;
          L1043:
          L1044:
        d21 = 0;
        if (this.pace.ready(d19, ((java/lang/Integer) this.interval.get()).intValue(), i13, d21, o15.method_1033(), o14.method_1033()) != 0) goto L1086;
        return;
          L1086:
        if (i18 == 0) goto L1103;
        if (Float.compare(o2.method_36455(), -12.0) <= 0) goto L1103;
        return;
          L1103:
        if (d21 != 0) goto L1128;
        if (Double.compare(o2.method_5720().method_1026(o14.method_1029()), 0.85) >= 0) goto L1128;
        return;
          L1128:
        if (this.dodge.clearForBoost(class_310, d21) != 0) goto L1142;
        return;
          L1142:
        o22 = o2.method_31548();
        o23 = o22.method_67532();
        o24 = net/minecraft/class_1268.field_5808;
        if (o2.method_6047().method_31574(net/minecraft/class_1802.field_8639) != 0) goto L1271;
        if (o2.method_6079().method_31574(net/minecraft/class_1802.field_8639) == 0) goto L1194;
        o24 = net/minecraft/class_1268.field_5810;
        goto L1271;
          L1194:
        if (((java/lang/Boolean) this.refill.get()).booleanValue() != 0) goto L1211;
        return;
          L1211:
        i25 = ((java/lang/Integer) this.slotNumber.get()).intValue() - 1;
        if (o22.method_5438(i25).method_31574(net/minecraft/class_1802.field_8639) == 0) goto L1249;
        goto L1256;
          L1249:
          L1256:
        i26 = dusk/cord/CordFinder.findRocket(o2, 0, 9);
        if (i26 >= 0) goto L1264;
        return;
          L1264:
        o22.method_61496(i26);
          L1271:
        if (class_310.field_1761.method_2919(o2, o24).method_23665() == 0) goto L1298;
        this.pace.used(d19);
          L1298:
        if (o22.method_67532() == o23) goto L1340;
        o22.method_61496(o23);
        goto L1340;
        o27 = i25;
        if (o22.method_67532() == o23) goto L1337;
        o22.method_61496(o23);
          L1337:
        throw o27;
          L1340:
        return;
    }
    
    private static int tint(int int, double double) {
            // stack=7 locals=3 len=10
        return int | (int) java/lang/Math.clamp(double, 0.0, 255.0) << 24;
    }
    
    private void draw() {
            // stack=16 locals=34 len=663
        if (this.target == null) goto L33;
        if (dusk/cord/CordFinder.client().field_1687 != this.world) goto L33;
        if (dusk/cord/CordFinder.client().field_1724 == this.rider) goto L34;
          L33:
        return;
          L34:
        o1 = dusk/cord/CordFinder.client().field_1773.method_19418();
        o2 = o1.method_71156();
        o3 = this.target.method_1020(o2);
        i4 = ((dev/sober/render/Color) this.color.get()).packed() & 16777215;
        i5 = ((dev/sober/render/Color) this.color.get()).lerp(dev/sober/render/Color.WHITE, 0.72).packed() & 16777215;
        d6 = (double) java/lang/System.nanoTime() * 1e-09;
        o8 = dusk/cord/Gfx.begin();
        d9 = o2.method_1020(this.start).method_1026(this.forward);
        if (this.path.get() == dusk/cord/CordFinder$PathStyle.Off) goto L571;
        d11 = dusk/cord/Route.first(d9);
        d13 = d11;
          L161:
        if (Double.compare(d13, java/lang/Math.min(this.length - 3.0, d11 + 200.0)) >= 0) goto L571;
        d15 = d13 - d9;
        d17 = dusk/cord/Route.fade(d15) * dusk/cord/Route.fade(201.0 - d15 * 0.3);
        if (Double.compare(d17, 0.0) > 0) goto L222;
        goto L560;
          L222:
        if (this.levelGuide == 0) goto L254;
        goto L257;
          L254:
          L257:
        o19 = 0.0.method_1031(0.0, 0.8, 0.0);
        if (this.path.get() == dusk/cord/CordFinder$PathStyle.Tunnel) goto L514;
        i20 = 0;
          L279:
        if (i20 >= 2) goto L514;
        o21 = o19.method_1019(this.up.method_1021(0.24 - (double) i20 * 0.58)).method_1020(this.forward.method_1021((double) i20 * 0.55));
        d22 = d17 * 0.85 + 0.15 * java/lang/Math.sin(d6 * 3.0 - d13 * 0.04 - (double) i20 * 0.6) * 1.0 - (double) i20 * 0.45;
        i24 = 1;
          L377:
        if (i24 > 1) goto L508;
        o25 = o21.method_1019(this.side.method_1021(0.94 * (double) i24)).method_1020(this.forward.method_1021(1.1)).method_1020(this.up.method_1021(0.48));
        this.line(o8, o25, o21, 0.23, dusk/cord/CordFinder.tint(i4, 38.0 * d22));
        this.line(o8, o25, o21, 0.105, dusk/cord/CordFinder.tint(i4, 230.0 * d22));
        this.line(o8, o25, o21, 0.041, dusk/cord/CordFinder.tint(i5, 245.0 * d22));
        i24 += 2;
        goto L377;
          L508:
        i20 += 1;
        goto L279;
          L514:
        if (this.path.get() == dusk/cord/CordFinder$PathStyle.Arrows) goto L560;
        this.ring(o8, o19, this.side, this.up, 2.4, 0.045, dusk/cord/CordFinder.tint(i4, 155.0 * d17));
          L560:
        d13 = d13 + 25.0;
        goto L161;
          L571:
        d11 = this.height();
        d13 = o3.method_1031(0.0, d11, 0.0);
        d14 = 0.5 + 0.5 * java/lang/Math.sin(d6 * 3.4);
        d16 = java/lang/Math.clamp(o3.method_37267() * 0.002, 1.0, 3.0);
        i18 = 6;
          L627:
        if (i18 < 1) goto L693;
        this.line(o8, o3, d13, d16 * 0.09 + (double) i18 * i18 * 0.018 * 0.91 + 0.17 * d14, dusk/cord/CordFinder.tint(i4, (double) 12 + 6 - i18 * 6));
        i18 += 255;
        goto L627;
          L693:
        this.line(o8, o3, d13, d16 * 0.107, dusk/cord/CordFinder.tint(i4, 206.0));
        this.line(o8, o3, d13, d16 * 0.026 + 0.018 * d14, dusk/cord/CordFinder.tint(i5, 193.0 + 60.0 * d14));
        new net/minecraft/class_243(1.0, 0.0, 0.0);
        i18 = new net/minecraft/class_243(1.0, 0.0, 0.0);
        new net/minecraft/class_243(0.0, 0.0, 1.0);
        o19 = new net/minecraft/class_243(0.0, 0.0, 1.0);
        this.ring(o8, o3.method_1031(0.0, 0.05, 0.0), i18, o19, 1.05, 0.036, dusk/cord/CordFinder.tint(i4, 211.0));
        i20 = d6 * 0.65 % 1.0;
        this.ring(o8, o3.method_1031(0.0, 0.06, 0.0), i18, o19, 1.05 + i20 * 1.65, 0.05, dusk/cord/CordFinder.tint(i4, 175.0 * 1.0 - i20));
        if (this.beam.get() != dusk/cord/CordFinder$Beam.Post) goto L882;
        goto L883;
          L882:
          L883:
        d22 = 5;
        i23 = 0;
          L888:
        if (i23 >= d22) goto L1130;
        i24 = i20 + (double) i23 / (double) d22;
        d26 = java/lang/Math.sin(i24 * 3.141592653589793);
        o28 = o3.method_1031(0.0, d11 * i24, 0.0);
        d29 = d11 / (double) d22 * 0.11;
        this.line(o8, o28.method_1031(0.0, (-d29), 0.0), o28.method_1031(0.0, d29, 0.0), d16 * 0.14, dusk/cord/CordFinder.tint(i5, 110.0 * d26));
        f31 = (float) d16 * 0.65 + d26 * 0.6;
        o32 = o1.method_35689();
        o33 = o1.method_19336();
        dusk/cord/Gfx.softDisc(o8, (float) o28.field_1352, (float) o28.field_1351, (float) o28.field_1350, o32.x() * f31, o32.y() * f31, o32.z() * f31, o33.x() * f31, o33.y() * f31, o33.z() * f31, dusk/cord/CordFinder.tint(i4, d26 * (double) ((dev/sober/render/Color) this.color.get()).a() * 0.68), 20);
        i23 += 1;
        goto L888;
          L1130:
        if (this.beam.get() != dusk/cord/CordFinder$Beam.Post) goto L1193;
        this.line(o8, d13.method_1020(this.side.method_1021(0.65)), d13.method_1019(this.side.method_1021(0.65)), 0.09, dusk/cord/CordFinder.tint(i5, 244.0));
        goto L1376;
          L1193:
        if (this.beam.get() != dusk/cord/CordFinder$Beam.Lightning) goto L1376;
        i23 = 0;
          L1209:
        if (i23 >= 3) goto L1376;
        i24 = o3;
        o25 = 1;
          L1221:
        if (o25 > 20) goto L1370;
        d26 = (double) i23 * 2.094 + (double) o25 * 0.35 + d6 * 0.9;
        o28 = java/lang/Math.sin((double) o25 * 3.141592653589793 / 20.0) * 1.3 + 0.54 * java/lang/Math.sin((double) o25 * 73 + d6 * 8.0);
        o30 = o3.method_1031(o28 * java/lang/Math.cos(d26), (double) o25, o28 * java/lang/Math.sin(d26));
        this.line(o8, i24, o30, 0.08, dusk/cord/CordFinder.tint(i4, 91.0));
        this.line(o8, i24, o30, 0.022, dusk/cord/CordFinder.tint(i5, 209.0));
        i24 = o30;
        o25 += 1;
        goto L1221;
          L1370:
        i23 += 1;
        goto L1209;
          L1376:
        dusk/cord/Gfx.draw(dusk/cord/Gfx.BLEND_NO_DEPTH, o8);
        return;
    }
    
    private void ring(class_287 class_287, class_243 class_243, class_243 class_2432, class_243 class_2433, double double, double double2, int int) {
            // stack=7 locals=15 len=46
        o10 = class_243.method_1019(class_2432.method_1021(double));
        i11 = 1;
          L15:
        if (i11 > 32) goto L92;
        d12 = (double) i11 * 3.141592653589793 / 16.0;
        o14 = class_243.method_1019(class_2432.method_1021(double * java/lang/Math.cos(d12))).method_1019(class_2433.method_1021(double * java/lang/Math.sin(d12)));
        this.line(class_287, o10, o14, double2, int);
        o10 = o14;
        i11 += 1;
        goto L15;
          L92:
        return;
    }
    
    private void line(class_287 class_287, class_243 class_243, class_243 class_2432, double double, int int) {
            // stack=8 locals=10 len=66
        i7 = int >>> 24 * ((dev/sober/render/Color) this.color.get()).a() / 255;
        int = int & 16777215 | i7 << 24;
        o8 = class_243.method_1036(class_2432).method_1029();
        if (Double.compare(o8.method_1027(), 0.01) >= 0) goto L73;
        new net/minecraft/class_243(1.0, 0.0, 0.0);
        o8 = new net/minecraft/class_243(1.0, 0.0, 0.0);
          L73:
        o9 = o8.method_1021(double);
        dusk/cord/CordFinder.vertex(class_287, class_243.method_1019(o9), int);
        dusk/cord/CordFinder.vertex(class_287, class_2432.method_1019(o9), int);
        dusk/cord/CordFinder.vertex(class_287, class_2432.method_1020(o9), int);
        dusk/cord/CordFinder.vertex(class_287, class_243.method_1020(o9), int);
        return;
    }
    
    private static void vertex(class_287 class_287, class_243 class_243, int int) {
            // stack=5 locals=3 len=15
        class_287.method_22912((float) class_243.field_1352, (float) class_243.field_1351, (float) class_243.field_1350).method_39415(int);
        return;
    }
    
    private /*syn*/ void lambda$onInitializeClient$1(WorldRenderContext worldRenderContext) {
            // stack=1 locals=2 len=12
        if (this.isActive() == 0) goto L29;
        if (dusk/cord/CordFinder.client().field_1687 == null) goto L29;
        if (dusk/cord/CordFinder.client().field_1724 == null) goto L29;
        this.draw();
          L29:
        return;
    }
    
    private /*syn*/ void lambda$onInitializeClient$0(Object object) {
            // stack=1 locals=2 len=6
        this.dodge.reset();
        this.save();
        return;
    }
}
