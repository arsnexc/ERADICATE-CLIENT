// === dev/sober/modules/RtpMethod   (dev/sober/modules/RtpMethod.class)
 class RtpMethod extends dev/sober/module/Module {
    private static final Pattern TIME;
    private final Setting command;
    private final Setting delay;
    private final Setting timeout;
    private final Setting maxTries;
    private final Setting mode;
    private final Setting testTries;
    private final Setting maxDistance;
    private final Setting square;
    private final Setting noWater;
    private final Setting notifyTries;
    private final Setting sound;
    private final Setting copy;
    private RtpMethod$Stage stage;
    private int tries;
    private long nextAt;
    private long deadline;
    private long sentAt;
    private long landedAt;
    private class_243 startPos;
    private class_638 startWorld;
    private class_243 landPos;
    private double best;
    
     void <init>() {
            // stack=10 locals=1 len=159
        super('RTP Method', 'Runs a random teleport command again and again until you land as close to 0 0 as it gets.', dev/sober/module/Category.DONUT);
        this.group('Command');
        new dev/sober/setting/StringSetting('Command', 'Command that gets sent, without the slash. For example rtp east, rtp west or rtp nether.', 'rtp east');
        this.command = this.add(new dev/sober/setting/StringSetting('Command', 'Command that gets sent, without the slash. For example rtp east, rtp west or rtp nether.', 'rtp east'));
        new dev/sober/setting/IntSetting('Delay', 'Seconds between two tries. Set it to the rtp cooldown of the server, a cooldown message in chat is detected automatically.', 12, 3, 120);
        this.delay = this.add(new dev/sober/setting/IntSetting('Delay', 'Seconds between two tries. Set it to the rtp cooldown of the server, a cooldown message in chat is detected automatically.', 12, 3, 120));
        new dev/sober/setting/IntSetting('Teleport Timeout', 'Seconds to wait for the teleport before trying again.', 20, 5, 60);
        this.timeout = this.add(new dev/sober/setting/IntSetting('Teleport Timeout', 'Seconds to wait for the teleport before trying again.', 20, 5, 60));
        new dev/sober/setting/IntSetting('Max Tries', 'Stops after this many tries. 0 means no limit.', 50, 0, 500);
        this.maxTries = this.add(new dev/sober/setting/IntSetting('Max Tries', 'Stops after this many tries. 0 means no limit.', 50, 0, 500));
        this.group('Good Coordinates');
        new dev/sober/setting/EnumSetting('Mode', 'Smart looks at a few test spots first and then stops at the first spot that is closer to 0 0 than all spots before. It does not have to be perfect, just as close as it gets. Max Distance only stops inside the max distance.', dev/sober/modules/RtpMethod$Mode.Smart);
        this.mode = this.add(new dev/sober/setting/EnumSetting('Mode', 'Smart looks at a few test spots first and then stops at the first spot that is closer to 0 0 than all spots before. It does not have to be perfect, just as close as it gets. Max Distance only stops inside the max distance.', dev/sober/modules/RtpMethod$Mode.Smart));
        new dev/sober/setting/IntSetting('Test Tries', 'Spots Smart only looks at to learn how close the rtp usually gets.', 5, 1, 30);
        this.testTries = this.add(new dev/sober/setting/IntSetting('Test Tries', 'Spots Smart only looks at to learn how close the rtp usually gets.', 5, 1, 30)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/modules/RtpMethod$1(this, 'Max Distance', 'Spots within this distance from 0 0 are always good and stop right away. Hold Ctrl and scroll for steps of 100 blocks.', 50, 1, 1000);
        this.maxDistance = this.add(new dev/sober/modules/RtpMethod$1(this, 'Max Distance', 'Spots within this distance from 0 0 are always good and stop right away. Hold Ctrl and scroll for steps of 100 blocks.', 50, 1, 1000));
        new dev/sober/setting/BoolSetting('Square Distance', 'Measures the distance like a square (the bigger one of X and Z) instead of a circle around 0 0.', 0);
        this.square = this.add(new dev/sober/setting/BoolSetting('Square Distance', 'Measures the distance like a square (the bigger one of X and Z) instead of a circle around 0 0.', 0));
        new dev/sober/setting/BoolSetting('No Ocean', 'Skips spots in oceans, rivers or water.', 0);
        this.noWater = this.add(new dev/sober/setting/BoolSetting('No Ocean', 'Skips spots in oceans, rivers or water.', 0));
        this.group('Messages');
        new dev/sober/setting/BoolSetting('Notify Tries', 'Shows every spot that gets skipped, its distance to 0 0 and the closest spot so far.', 1);
        this.notifyTries = this.add(new dev/sober/setting/BoolSetting('Notify Tries', 'Shows every spot that gets skipped, its distance to 0 0 and the closest spot so far.', 1));
        new dev/sober/setting/BoolSetting('Sound', 'Plays a sound when good coordinates are found.', 1);
        this.sound = this.add(new dev/sober/setting/BoolSetting('Sound', 'Plays a sound when good coordinates are found.', 1));
        new dev/sober/setting/BoolSetting('Copy Coords', 'Copies the good coordinates to your clipboard.', 0);
        this.copy = this.add(new dev/sober/setting/BoolSetting('Copy Coords', 'Copies the good coordinates to your clipboard.', 0));
        this.stage = dev/sober/modules/RtpMethod$Stage.SEND;
        this.best = 1.7976931348623157e+308;
        net/fabricmc/fabric/api/client/message/v1/ClientReceiveMessageEvents.GAME.register([lambda: onReceiveGameMessage(this)]);
        return;
    }
    
     void onEnable() {
            // stack=7 locals=3 len=69
        if (dev/sober/modules/RtpMethod.mc.field_1724 == null) goto L114;
        if (dev/sober/modules/RtpMethod.mc.field_1687 == null) goto L114;
        if (((java/lang/String) this.command.get()).isBlank() != 0) goto L114;
        this.tries = 0;
        this.best = 1.7976931348623157e+308;
        this.stage = dev/sober/modules/RtpMethod$Stage.SEND;
        this.nextAt = 0L;
        d1 = this.distance(dev/sober/modules/RtpMethod.mc.field_1724.method_73189());
        if (Double.compare(d1, this.limit()) > 0) goto L111;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf((int) d1);
        new array[1] = java/lang/Integer.valueOf((int) this.limit());
        'You are already %d blocks from 0 0, within the max distance of %d. Starting anyway.'.info(2, new array);
          L111:
        goto L146;
          L114:
        if (((java/lang/String) this.command.get()).isBlank() == 0) goto L141;
        /* new java/lang/Object[] */
        'Set a command first, for example rtp east.'.warning(0, new array);
          L141:
        this.setEnabled(0);
          L146:
        return;
    }
    
     void onGameLeft() {
            // stack=7 locals=1 len=20
        if (this.stage == dev/sober/modules/RtpMethod$Stage.TELEPORT) goto L43;
        this.stage = dev/sober/modules/RtpMethod$Stage.WAIT;
        this.nextAt = java/lang/System.currentTimeMillis() + (long) ((java/lang/Integer) this.delay.get()).intValue() * 1000;
          L43:
        return;
    }
    
    private double limit() {
            // stack=4 locals=1 len=9
        return (double) ((java/lang/Integer) this.maxDistance.get()).intValue() * 100.0;
    }
    
    private double distance(class_243 class_243) {
            // stack=6 locals=2 len=27
        if (((java/lang/Boolean) this.square.get()).booleanValue() == 0) goto L36;
        goto L58;
          L36:
          L58:
        return java/lang/Math.sqrt(class_243.field_1352 * class_243.field_1352 + class_243.field_1350 * class_243.field_1350);
    }
    
     void onTick() {
            // stack=4 locals=3 len=27
        l1 = java/lang/System.currentTimeMillis();
        switch (this.stage.ordinal()) {
          // (switch bodies unparsed)
        }
          L40:
        this.send(l1);
        goto L80;
          L48:
        this.waitTeleport(l1);
        goto L80;
          L56:
        this.check(l1);
        goto L80;
          L64:
        // lcmp l1 <=> this.nextAt
        if (cmp < 0) goto L80;
        this.stage = dev/sober/modules/RtpMethod$Stage.SEND;
          L80:
        return;
    }
    
    private void send(long long) {
            // stack=7 locals=4 len=115
        // lcmp long <=> this.nextAt
        if (cmp < 0) goto L236;
        if (((java/lang/Integer) this.maxTries.get()).intValue() <= 0) goto L131;
        if (this.tries < ((java/lang/Integer) this.maxTries.get()).intValue()) goto L131;
        if (Double.compare(this.best, 1.7976931348623157e+308) >= 0) goto L102;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf((int) this.limit());
        new array[1] = java/lang/Integer.valueOf(this.tries);
        new array[2] = java/lang/Integer.valueOf((int) this.best);
        'No spot within %d blocks after %d tries. The closest was %d blocks from 0 0.'.warning(3, new array);
        goto L123;
          L102:
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(this.tries);
        'No spot found after %d tries.'.warning(1, new array);
          L123:
        this.setEnabled(0);
        goto L236;
          L131:
        this.tries = this.tries + 1;
        this.startPos = dev/sober/modules/RtpMethod.mc.field_1724.method_73189();
        this.startWorld = dev/sober/modules/RtpMethod.mc.field_1687;
        this.sentAt = long;
        this.deadline = long + (long) ((java/lang/Integer) this.timeout.get()).intValue() * 1000;
        this.stage = dev/sober/modules/RtpMethod$Stage.TELEPORT;
        o3 = ((java/lang/String) this.command.get()).trim();
        if (o3.startsWith('/') == 0) goto L232;
        goto L233;
          L232:
          L233:
        dev/sober/util/DonutUtils.command(o3);
          L236:
        return;
    }
    
    private void waitTeleport(long long) {
            // stack=6 locals=4 len=58
        if (dev/sober/modules/RtpMethod.mc.field_1687 != this.startWorld) goto L36;
        if (Double.compare(dev/sober/modules/RtpMethod.mc.field_1724.method_73189().method_1025(this.startPos), 4096.0) <= 0) goto L40;
          L36:
        goto L41;
          L40:
          L41:
        i3 = 0;
        if (i3 == 0) goto L74;
        this.stage = dev/sober/modules/RtpMethod$Stage.CHECK;
        this.landedAt = long;
        this.landPos = dev/sober/modules/RtpMethod.mc.field_1724.method_73189();
        goto L125;
          L74:
        // lcmp long <=> this.deadline
        if (cmp < 0) goto L125;
        if (((java/lang/Boolean) this.notifyTries.get()).booleanValue() == 0) goto L120;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(this.tries);
        'Try %d: no teleport happened, trying again.'.info(1, new array);
          L120:
        this.retry(long);
          L125:
        return;
    }
    
    private void check(long long) {
            // stack=6 locals=11 len=134
        o3 = dev/sober/modules/RtpMethod.mc.field_1724.method_73189();
        if (Double.compare(o3.method_1025(this.landPos), 4096.0) <= 0) goto L35;
        this.landPos = o3;
        this.landedAt = long;
          L35:
        d4 = this.distance(o3);
        if (Double.compare(d4, this.limit()) > 0) goto L56;
        goto L57;
          L56:
          L57:
        i6 = 0;
        if (this.mode.get() != dev/sober/modules/RtpMethod$Mode.Smart) goto L76;
        goto L77;
          L76:
          L77:
        i7 = 0;
        if (i7 == 0) goto L108;
        if (this.tries > ((java/lang/Integer) this.testTries.get()).intValue()) goto L108;
        goto L109;
          L108:
          L109:
        i8 = 0;
        if (i7 == 0) goto L135;
        if (i8 != 0) goto L135;
        if (Double.compare(d4, this.best) >= 0) goto L135;
        goto L136;
          L135:
          L136:
        i9 = 0;
        if (i6 != 0) goto L223;
        if (i9 != 0) goto L223;
        if (i8 == 0) goto L175;
        goto L196;
          L175:
        if (i7 == 0) goto L193;
        goto L196;
          L193:
          L196:
        o10 = 'too far';
        this.best = java/lang/Math.min(this.best, d4);
        this.reject(long, d4, o10);
        goto L290;
          L223:
        if (((java/lang/Boolean) this.noWater.get()).booleanValue() == 0) goto L271;
        // lcmp long - this.landedAt <=> 1500
        if (cmp >= 0) goto L253;
        return;
          L253:
        if (this.wet() == 0) goto L271;
        this.reject(long, d4, 'water or ocean');
        return;
          L271:
        this.best = java/lang/Math.min(this.best, d4);
        this.found(d4);
          L290:
        return;
    }
    
    private boolean wet() {
            // stack=2 locals=3 len=41
        o1 = dev/sober/modules/RtpMethod.mc.field_1724.method_24515();
        if (dev/sober/modules/RtpMethod.mc.field_1724.method_5799() == 0) goto L24;
        return 1;
          L24:
        if (dev/sober/modules/RtpMethod.mc.field_1687.method_8316(o1.method_10074()).method_15767(net/minecraft/class_3486.field_15517) == 0) goto L48;
        return 1;
          L48:
        o2 = dev/sober/modules/RtpMethod.mc.field_1687.method_23753(o1);
        if (o2.method_40220(net/minecraft/class_6908.field_36509) != 0) goto L95;
        if (o2.method_40220(net/minecraft/class_6908.field_36508) != 0) goto L95;
        if (o2.method_40220(net/minecraft/class_6908.field_36511) == 0) goto L99;
          L95:
        goto L100;
          L99:
          L100:
        return 0;
    }
    
    private void reject(long long, double double, String s) {
            // stack=7 locals=7 len=54
        if (((java/lang/Boolean) this.notifyTries.get()).booleanValue() == 0) goto L95;
        o6 = dev/sober/modules/RtpMethod.mc.field_1724.method_24515();
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(this.tries);
        new array[1] = java/lang/Integer.valueOf(o6.method_10263());
        new array[2] = java/lang/Integer.valueOf(o6.method_10260());
        new array[3] = java/lang/Integer.valueOf((int) double);
        new array[4] = s;
        new array[5] = java/lang/Integer.valueOf((int) this.best);
        'Try %d: X %d Z %d is %d blocks from 0 0, %s. Closest so far: %d.'.info(6, new array);
          L95:
        this.retry(long);
        return;
    }
    
    private void retry(long long) {
            // stack=9 locals=3 len=21
        this.stage = dev/sober/modules/RtpMethod$Stage.WAIT;
        this.nextAt = java/lang/Math.max(long + 500, this.sentAt + (long) ((java/lang/Integer) this.delay.get()).intValue() * 1000);
        return;
    }
    
    private void found(double double) {
            // stack=7 locals=4 len=76
        o3 = dev/sober/modules/RtpMethod.mc.field_1724.method_24515();
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(this.tries);
        new array[1] = java/lang/Integer.valueOf(o3.method_10263());
        new array[2] = java/lang/Integer.valueOf(o3.method_10264());
        new array[3] = java/lang/Integer.valueOf(o3.method_10260());
        new array[4] = java/lang/Integer.valueOf((int) double);
        'Good spot after %d tries: X %d Y %d Z %d, only %d blocks from 0 0.'.info(5, new array);
        if (((java/lang/Boolean) this.sound.get()).booleanValue() == 0) goto L116;
        if (dev/sober/modules/RtpMethod.mc.method_1483() == null) goto L116;
        dev/sober/modules/RtpMethod.mc.method_1483().method_4873(net/minecraft/class_1109.method_4757(net/minecraft/class_3417.field_15195, 1.2000000476837158, 0.699999988079071));
          L116:
        if (((java/lang/Boolean) this.copy.get()).booleanValue() == 0) goto L158;
        dev/sober/modules/RtpMethod.mc.field_1774.method_1455([lambda: makeConcatWithConstants(o3.method_10263(), o3.method_10264(), o3.method_10260())]);
          L158:
        this.setEnabled(0);
        return;
    }
    
    private void onMessage(String s) {
            // stack=9 locals=13 len=157
        if (this.isActive() == 0) goto L347;
        if (this.stage != dev/sober/modules/RtpMethod$Stage.TELEPORT) goto L347;
        o2 = s.toLowerCase(java/util/Locale.ROOT);
        l3 = java/lang/System.currentTimeMillis();
        if (o2.contains('cancel') != 0) goto L294;
        if (o2.contains('abgebrochen') != 0) goto L294;
        if (o2.contains('cooldown') != 0) goto L99;
        if (o2.contains('wait') != 0) goto L99;
        if (o2.contains('warte') != 0) goto L99;
        if (o2.contains('again in') != 0) goto L99;
        if (o2.contains('erneut') == 0) goto L103;
          L99:
        goto L104;
          L103:
          L104:
        i5 = 0;
        if (i5 == 0) goto L291;
        l6 = (long) ((java/lang/Integer) this.delay.get()).intValue() * 1000;
        o8 = dev/sober/modules/RtpMethod.TIME.matcher(o2);
        if (o8.find() == 0) goto L215;
        l9 = java/lang/Long.parseLong(o8.group(1));
        o11 = o8.group(2);
        if (o11 == null) goto L187;
        if (o11.startsWith('m') == 0) goto L187;
        goto L188;
          L187:
          L188:
        i12 = 0;
        if (i12 == 0) goto L206;
        goto L209;
          L206:
          L209:
        l6 = java/lang/Math.min(l9, 60000 * 1000);
          L215:
        if (((java/lang/Boolean) this.notifyTries.get()).booleanValue() == 0) goto L258;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Long.valueOf(l6 + 1000 / 1000);
        'Cooldown, next try in %d seconds.'.info(1, new array);
          L258:
        this.tries = java/lang/Math.max(0, this.tries - 1);
        this.stage = dev/sober/modules/RtpMethod$Stage.WAIT;
        this.nextAt = l3 + l6 + 1000;
          L291:
        goto L347;
          L294:
        if (((java/lang/Boolean) this.notifyTries.get()).booleanValue() == 0) goto L331;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(this.tries);
        'Try %d: teleport was cancelled, trying again.'.info(1, new array);
          L331:
        this.stage = dev/sober/modules/RtpMethod$Stage.WAIT;
        this.nextAt = l3 + 2000;
          L347:
        return;
    }
    
     String getInfoString() {
            // stack=4 locals=1 len=21
        if (this.tries != 0) goto L9;
        return null;
          L9:
        if (Double.compare(this.best, 1.7976931348623157e+308) >= 0) goto L37;
        goto L46;
          L37:
          L46:
        return [lambda: makeConcatWithConstants(this.tries)];
    }
    
    private /*syn*/ void lambda$new$1(class_2561 class_2561, boolean boolean) {
            // stack=2 locals=3 len=7
        if (boolean != 0) goto L14;
        this.onMessage(class_2561.getString());
          L14:
        return;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=2 locals=1 len=9
        if (this.mode.get() != dev/sober/modules/RtpMethod$Mode.Smart) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=4
        dev/sober/modules/RtpMethod.TIME = java/util/regex/Pattern.compile('(\\d+)\\s*(s|sec|secs|second|seconds|sekunde|sekunden|m|min|mins|minute|minutes|minuten)?\\b');
        return;
    }
}
