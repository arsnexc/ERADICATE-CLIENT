// === dev/sober/modules/SpawnerBeam   (dev/sober/modules/SpawnerBeam.class)
 class SpawnerBeam extends dev/sober/module/Module {
    private final Setting color;
    private final Setting rainbow;
    private final Setting height;
    private final Setting width;
    private final Setting pulse;
    private final Setting outline;
    private final Setting throughWalls;
    private final Setting tracers;
    private final Setting notify;
    private final Map spawners;
    private final ArrayDeque queue;
    private int perTick;
    private int ticks;
    private int pendingAlerts;
    private class_2338 pendingPos;
    
     void <init>() {
            // stack=12 locals=1 len=125
        super('Spawner Beam', 'Shoots a beacon like beam into the sky above every mob spawner.', dev/sober/module/Category.BASE_FINDING);
        this.group('Beam');
        new dev/sober/render/Color(170, 110, 255, 255);
        new dev/sober/setting/ColorSetting('Beam Color', 'Color of the beam above spawners.', new dev/sober/render/Color(170, 110, 255, 255));
        this.color = this.add(new dev/sober/setting/ColorSetting('Beam Color', 'Color of the beam above spawners.', new dev/sober/render/Color(170, 110, 255, 255)));
        new dev/sober/setting/BoolSetting('Rainbow', 'Rainbow colored beams.', 0);
        this.rainbow = this.add(new dev/sober/setting/BoolSetting('Rainbow', 'Rainbow colored beams.', 0));
        new dev/sober/setting/IntSetting('Beam Height', 'Height of the beam in blocks.', 120, 10, 320);
        this.height = this.add(new dev/sober/setting/IntSetting('Beam Height', 'Height of the beam in blocks.', 120, 10, 320));
        new dev/sober/setting/IntSetting('Beam Width', 'Thickness of the beam in tenths of a block.', 4, 1, 10);
        this.width = this.add(new dev/sober/setting/IntSetting('Beam Width', 'Thickness of the beam in tenths of a block.', 4, 1, 10));
        new dev/sober/setting/BoolSetting('Pulse', 'The beam slowly breathes.', 1);
        this.pulse = this.add(new dev/sober/setting/BoolSetting('Pulse', 'The beam slowly breathes.', 1));
        new dev/sober/setting/BoolSetting('Outline', 'Box around the spawner itself.', 1);
        this.outline = this.add(new dev/sober/setting/BoolSetting('Outline', 'Box around the spawner itself.', 1));
        new dev/sober/setting/BoolSetting('Through Walls', 'Beams are visible through blocks.', 1);
        this.throughWalls = this.add(new dev/sober/setting/BoolSetting('Through Walls', 'Beams are visible through blocks.', 1));
        new dev/sober/setting/BoolSetting('Tracers', 'Line from your crosshair to every spawner.', 0);
        this.tracers = this.add(new dev/sober/setting/BoolSetting('Tracers', 'Line from your crosshair to every spawner.', 0));
        this.group('Alerts');
        new dev/sober/setting/BoolSetting('Notify', 'Notification when a new spawner is found.', 1);
        this.notify = this.add(new dev/sober/setting/BoolSetting('Notify', 'Notification when a new spawner is found.', 1));
        new java/util/HashMap();
        this.spawners = new java/util/HashMap();
        new java/util/ArrayDeque();
        this.queue = new java/util/ArrayDeque();
        this.perTick = 16;
        return;
    }
    
     void onEnable() {
            // stack=3 locals=3 len=22
        this.spawners.clear();
        this.ticks = 0;
        o1 = dev/sober/util/ChunkScanner.loadedChunks().iterator();
          L23:
        if (o1.hasNext() == 0) goto L51;
        o2 = ((net/minecraft/class_2818) o1.next());
        this.scan(o2, 0);
        goto L23;
          L51:
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=4
        this.spawners.clear();
        return;
    }
    
     void onGameLeft() {
            // stack=2 locals=1 len=10
        this.spawners.clear();
        this.pendingAlerts = 0;
        this.pendingPos = null;
        return;
    }
    
     void onChunkLoad(class_2818 class_2818) {
            // stack=3 locals=2 len=5
        this.scan(class_2818, 1);
        return;
    }
    
     void onBlockUpdate(class_2338 class_2338, class_2680 class_2680, class_2680 class_26802) {
            // stack=3 locals=4 len=19
        if (class_26802.method_27852(net/minecraft/class_2246.field_10260) == 0) goto L19;
        this.found(class_2338, 1);
        goto L40;
          L19:
        if (class_2680.method_27852(net/minecraft/class_2246.field_10260) == 0) goto L40;
        this.spawners.remove(class_2338);
          L40:
        return;
    }
    
     void onTick() {
            // stack=4 locals=5 len=165
        if (this.ticks % 60 != 0) goto L14;
        this.flushAlerts();
          L14:
        this.ticks = this.ticks + 1;
        if (dev/sober/modules/SpawnerBeam.mc.field_1724 == null) goto L378;
        if (dev/sober/modules/SpawnerBeam.mc.field_1687 == null) goto L378;
        if (this.queue.isEmpty() == 0) goto L127;
        if (this.ticks % 100 != 0) goto L127;
        o1 = dev/sober/util/ChunkScanner.loadedChunks().iterator();
          L71:
        if (o1.hasNext() == 0) goto L105;
        o2 = ((net/minecraft/class_2818) o1.next());
        this.queue.add(o2.method_12004());
        goto L71;
          L105:
        this.perTick = java/lang/Math.max(16, this.queue.size() + 37 / 38);
          L127:
        o1 = 0;
          L129:
        if (o1 >= this.perTick) goto L209;
        if (this.queue.isEmpty() != 0) goto L209;
        o2 = ((net/minecraft/class_1923) this.queue.poll());
        if (dev/sober/modules/SpawnerBeam.mc.field_1687.method_2935().method_12123(o2.field_9181, o2.field_9180) == 0) goto L203;
        this.scan(dev/sober/modules/SpawnerBeam.mc.field_1687.method_8497(o2.field_9181, o2.field_9180), 1);
          L203:
        o1 += 1;
        goto L129;
          L209:
        if (this.ticks % 40 != 0) goto L378;
        o1 = dev/sober/modules/SpawnerBeam.mc.field_1724.method_31476();
        o2 = dev/sober/modules/SpawnerBeam.mc.field_1690.method_38521() + 2;
        o3 = this.spawners.keySet().iterator();
          L256:
        if (o3.hasNext() == 0) goto L378;
        o4 = ((net/minecraft/class_2338) o3.next());
        if (java/lang/Math.abs(o4.method_10263() >> 4 - o1.field_9181) > o2) goto L369;
        if (java/lang/Math.abs(o4.method_10260() >> 4 - o1.field_9180) > o2) goto L369;
        if (dev/sober/modules/SpawnerBeam.mc.field_1687.method_8393(o4.method_10263() >> 4, o4.method_10260() >> 4) == 0) goto L375;
        if (dev/sober/modules/SpawnerBeam.mc.field_1687.method_8320(o4).method_27852(net/minecraft/class_2246.field_10260) != 0) goto L375;
        o3.remove();
        goto L375;
          L369:
        o3.remove();
          L375:
        goto L256;
          L378:
        return;
    }
    
    private void scan(class_2818 class_2818, boolean boolean) {
            // stack=3 locals=5 len=23
        o3 = class_2818.method_12214().values().iterator();
          L15:
        if (o3.hasNext() == 0) goto L59;
        o4 = ((net/minecraft/class_2586) o3.next());
        if ((o4 instanceof net/minecraft/class_2636) == 0) goto L56;
        this.found(o4.method_11016().method_10062(), boolean);
          L56:
        goto L15;
          L59:
        return;
    }
    
    private void found(class_2338 class_2338, boolean boolean) {
            // stack=4 locals=3 len=44
        if (this.spawners.putIfAbsent(class_2338, java/lang/Long.valueOf(java/lang/System.currentTimeMillis())) != null) goto L103;
        if (boolean == 0) goto L103;
        if (((java/lang/Boolean) this.notify.get()).booleanValue() == 0) goto L103;
        this.pendingAlerts = this.pendingAlerts + 1;
        if (this.pendingPos == null) goto L98;
        if (dev/sober/modules/SpawnerBeam.mc.field_1724 == null) goto L103;
        if (Double.compare(dev/sober/modules/SpawnerBeam.mc.field_1724.method_5707(class_2338.method_46558()), dev/sober/modules/SpawnerBeam.mc.field_1724.method_5707(this.pendingPos.method_46558())) >= 0) goto L103;
          L98:
        this.pendingPos = class_2338;
          L103:
        return;
    }
    
    private void flushAlerts() {
            // stack=6 locals=1 len=76
        if (this.pendingAlerts == 0) goto L145;
        if (this.pendingPos == null) goto L145;
        if (this.pendingAlerts != 1) goto L75;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(this.pendingPos.method_10263());
        new array[1] = java/lang/Integer.valueOf(this.pendingPos.method_10264());
        new array[2] = java/lang/Integer.valueOf(this.pendingPos.method_10260());
        'Spawner found at %d, %d, %d'.info(3, new array);
        goto L135;
          L75:
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(this.pendingAlerts);
        new array[1] = java/lang/Integer.valueOf(this.pendingPos.method_10263());
        new array[2] = java/lang/Integer.valueOf(this.pendingPos.method_10264());
        new array[3] = java/lang/Integer.valueOf(this.pendingPos.method_10260());
        '%d spawners found, closest at %d, %d, %d'.info(4, new array);
          L135:
        this.pendingAlerts = 0;
        this.pendingPos = null;
          L145:
        return;
    }
    
     void onRender(Render3D render3D) {
            // stack=18 locals=24 len=274
        if (this.spawners.isEmpty() != 0) goto L581;
        l2 = java/lang/System.currentTimeMillis();
        if (((java/lang/Boolean) this.throughWalls.get()).booleanValue() != 0) goto L37;
        goto L38;
          L37:
          L38:
        1.setDepthTest(0);
        o4 = this.spawners.entrySet().iterator();
          L57:
        if (o4.hasNext() == 0) goto L571;
        o5 = ((java/util/Map$Entry) o4.next());
        o6 = ((net/minecraft/class_2338) o5.getKey());
        d7 = java/lang/Math.min(1.0, (double) l2 - ((java/lang/Long) o5.getValue()).longValue() / 900.0);
        d7 = 1.0 - java/lang/Math.pow(1.0 - d7, 3.0);
        d9 = (double) o6.method_10263() * 0.37 + (double) o6.method_10260() * 0.61 % 6.283185307179586;
        if (((java/lang/Boolean) this.pulse.get()).booleanValue() == 0) goto L209;
        goto L212;
          L209:
          L212:
        d11 = 0.5;
        if (((java/lang/Boolean) this.rainbow.get()).booleanValue() == 0) goto L252;
        goto L268;
          L252:
          L268:
        o13 = ((dev/sober/render/Color) this.color.get()).withAlpha(255);
        d14 = (double) o6.method_10263() + 0.5;
        d16 = (double) o6.method_10260() + 0.5;
        d18 = (double) o6.method_10264() + 1;
        d20 = d18 + (double) ((java/lang/Integer) this.height.get()).intValue() * d7;
        d22 = (double) ((java/lang/Integer) this.width.get()).intValue() / 20.0 * 0.9 + 0.1 * d11;
        render3D.beam(d14, d16, d18, d20, d22, o13.scaleAlpha(d7), 0.75 + 0.25 * d11);
        if (((java/lang/Boolean) this.outline.get()).booleanValue() == 0) goto L523;
        render3D.boxSides((double) o6.method_10263(), (double) o6.method_10264(), (double) o6.method_10260(), (double) o6.method_10263() + 1, (double) o6.method_10264() + 1, (double) o6.method_10260() + 1, o13.scaleAlpha(0.14 * d7));
        render3D.setLineWidth(2.0f + (float) d11);
        render3D.boxLines((double) o6.method_10263(), (double) o6.method_10264(), (double) o6.method_10260(), (double) o6.method_10263() + 1, (double) o6.method_10264() + 1, (double) o6.method_10260() + 1, o13.scaleAlpha(d7));
          L523:
        if (((java/lang/Boolean) this.tracers.get()).booleanValue() == 0) goto L568;
        render3D.tracer(d14, (double) o6.method_10264() + 0.5, d16, o13.scaleAlpha(0.8 * d7));
          L568:
        goto L57;
          L571:
        render3D.setLineWidth(2.0f);
        render3D.setDepthTest(0);
          L581:
        return;
    }
    
     String getInfoString() {
            // stack=1 locals=1 len=11
        if (this.spawners.isEmpty() == 0) goto L16;
        goto L28;
          L16:
          L28:
        return java/lang/String.valueOf(this.spawners.size());
    }
}
