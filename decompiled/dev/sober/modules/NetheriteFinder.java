// === dev/sober/modules/NetheriteFinder   (dev/sober/modules/NetheriteFinder.class)
final class NetheriteFinder extends dev/sober/module/BusModule implements dev/sober/module/HudOverlayProvider {
    private static final int MAX_RENDERED_SECTIONS;
    private static final long NOTIFY_COOLDOWN_MS;
    private final ColorSetting color;
    private final ColorSetting farColor;
    private final NumberSetting fade;
    private final NumberSetting range;
    private final BooleanSetting tracers;
    private final NumberSetting tracerCount;
    private final BooleanSetting advanced;
    private final BooleanSetting showProbes;
    private final ModeSetting probeStyle;
    private final NumberSetting missingFrom;
    private final AdvancedFinder advancedFinder;
    private final NetheriteVisuals visuals;
    private int pendingCount;
    private class_2338 nearestPending;
    private double nearestPendingDistanceSq;
    private long lastNotifyAt;
    
     void <init>() {
            // stack=11 locals=1 len=194
        super('netherite-finder', 'Netherite Finder', 'Boxes Nether chunk sections hiding ancient debris.', dev/sober/module/ModuleCategory.DONUT);
        new dev/sober/setting/lite/ColorSetting('Near Color', -34304);
        this.color = ((dev/sober/setting/lite/ColorSetting) this.addSetting('color', new dev/sober/setting/lite/ColorSetting('Near Color', -34304)));
        new dev/sober/setting/lite/ColorSetting('Far Color', -11688961);
        this.farColor = ((dev/sober/setting/lite/ColorSetting) this.addSetting('far-color', new dev/sober/setting/lite/ColorSetting('Far Color', -11688961)));
        new dev/sober/setting/lite/NumberSetting('Fade Distance', 192.0, 32.0, 512.0);
        this.fade = ((dev/sober/setting/lite/NumberSetting) this.addSetting('fade-distance', new dev/sober/setting/lite/NumberSetting('Fade Distance', 192.0, 32.0, 512.0).step(8.0)));
        new dev/sober/setting/lite/NumberSetting('Range', 512.0, 64.0, 1024.0);
        this.range = ((dev/sober/setting/lite/NumberSetting) this.addSetting('range', new dev/sober/setting/lite/NumberSetting('Range', 512.0, 64.0, 1024.0).step(1.0f)));
        new dev/sober/setting/lite/BooleanSetting('Chunk Tracers', 1);
        this.tracers = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('tracers', new dev/sober/setting/lite/BooleanSetting('Chunk Tracers', 1)));
        new dev/sober/setting/lite/NumberSetting('Tracer Count', 3.0, 1.0f, 8.0);
        this.tracerCount = ((dev/sober/setting/lite/NumberSetting) this.addSetting('tracer-count', new dev/sober/setting/lite/NumberSetting('Tracer Count', 3.0, 1.0f, 8.0).step(1.0f)));
        new dev/sober/setting/lite/BooleanSetting('Advanced Finder', 0);
        this.advanced = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('advanced-finder', new dev/sober/setting/lite/BooleanSetting('Advanced Finder', 0)));
        new dev/sober/setting/lite/BooleanSetting('Show Probes', 1);
        this.showProbes = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('show-probes', new dev/sober/setting/lite/BooleanSetting('Show Probes', 1)));
        /* new java/lang/String[] */
        new array[0] = 'Dots';
        new array[1] = 'Cubes';
        new array[2] = 'Pulses';
        'Probe Style' = new dev/sober/setting/lite/ModeSetting('Dots', 3, new array);
        this.probeStyle = ((dev/sober/setting/lite/ModeSetting) 'probe-style'.addSetting(new dev/sober/setting/lite/ModeSetting{}, new dev/sober/setting/lite/ModeSetting{}));
        new dev/sober/setting/lite/NumberSetting('Mark Missing From %', 60.0, 30.0, 100.0);
        this.missingFrom = ((dev/sober/setting/lite/NumberSetting) this.addSetting('missing-from', new dev/sober/setting/lite/NumberSetting('Mark Missing From %', 60.0, 30.0, 100.0).step(5.0)));
        new dev/sober/modules/AdvancedFinder(this);
        this.advancedFinder = new dev/sober/modules/AdvancedFinder(this);
        new dev/sober/modules/NetheriteVisuals();
        this.visuals = new dev/sober/modules/NetheriteVisuals();
        this.usesNotifications().set(0);
        java/util/Objects.requireNonNull(this.tracers);
        this.tracerCount.visibleWhen([lambda: getAsBoolean(this.tracers)]);
        java/util/Objects.requireNonNull(this.advanced);
        this.showProbes.visibleWhen([lambda: getAsBoolean(this.advanced)]);
        this.probeStyle.visibleWhen([lambda: getAsBoolean(this)]);
        this.missingFrom.visibleWhen([lambda: getAsBoolean(this)]);
        return;
    }
    
     void onEnable() {
            // stack=3 locals=1 len=12
        this.clearPending();
        this.lastNotifyAt = 0L;
        dev/sober/util/netherite/NetheriteChunkTracker.setListener([lambda: onCandidate(this)]);
        dev/sober/util/netherite/NetheriteChunkTracker.setRevealListener([lambda: onRevealed(this)]);
        return;
    }
    
     void onDisable() {
            // stack=2 locals=1 len=12
        dev/sober/util/netherite/NetheriteChunkTracker.setListener(null);
        dev/sober/util/netherite/NetheriteChunkTracker.setRevealListener(null);
        this.advancedFinder.reset(net/minecraft/class_310.method_1551());
        this.visuals.clear();
        return;
    }
    
    private void onRevealed(class_2338 class_2338) {
            // stack=3 locals=2 len=13
        if (this.advancedFinder.onRevealed(class_2338) == 0) goto L26;
        this.visuals.burst(class_2338, this.color.argb());
          L26:
        return;
    }
    
    private void onCandidate(NetheriteChunkTracker$Candidate netheriteChunkTrackerCandidate) {
            // stack=7 locals=6 len=66
        if (this.notificationsOn() == 0) goto L119;
        new net/minecraft/class_2338(netheriteChunkTrackerCandidate.chunkX() << 4 + 8, netheriteChunkTrackerCandidate.sectionY() << 4 + 8, netheriteChunkTrackerCandidate.chunkZ() << 4 + 8);
        o2 = new net/minecraft/class_2338(netheriteChunkTrackerCandidate.chunkX() << 4 + 8, netheriteChunkTrackerCandidate.sectionY() << 4 + 8, netheriteChunkTrackerCandidate.chunkZ() << 4 + 8);
        this.pendingCount = this.pendingCount + 1;
        o3 = net/minecraft/class_310.method_1551();
        if (o3.field_1724 == null) goto L88;
        goto L89;
          L88:
          L89:
        d4 = 0.0;
        if (this.nearestPending == null) goto L108;
        if (Double.compare(d4, this.nearestPendingDistanceSq) >= 0) goto L119;
          L108:
        this.nearestPending = o2;
        this.nearestPendingDistanceSq = d4;
          L119:
        return;
    }
    
     void onTick(TickEvent tickEvent) {
            // stack=2 locals=3 len=33
        this.flushNotifications();
        o2 = net/minecraft/class_310.method_1551();
        this.advancedFinder.maintain(o2);
        if (this.advanced.get() == 0) goto L54;
        if (this.advancedFinder.armed() != 0) goto L43;
        this.advancedFinder.arm();
          L43:
        this.advancedFinder.tick(o2);
        goto L72;
          L54:
        if (this.advancedFinder.armed() == 0) goto L72;
        this.advancedFinder.disarm(o2);
          L72:
        return;
    }
    
    private void flushNotifications() {
            // stack=5 locals=3 len=54
        if (this.pendingCount == 0) goto L125;
        if (this.notificationsOn() != 0) goto L21;
        this.clearPending();
        goto L125;
          L21:
        l1 = java/lang/System.currentTimeMillis();
        // lcmp l1 - this.lastNotifyAt <=> 2000
        if (cmp < 0) goto L125;
        if (this.pendingCount != 1) goto L66;
        goto L69;
          L66:
          L69:
        dev/sober/chat/ModuleChat.send(dev/sober/chat/ModuleChat.body().value(java/lang/Integer.valueOf(this.pendingCount)), ' '.text([lambda: makeConcatWithConstants('s ')]).good('found').text(', nearest at ').coords(this.nearestPending.method_10263(), this.nearestPending.method_10264(), this.nearestPending.method_10260()));
        this.clearPending();
        this.lastNotifyAt = l1;
          L125:
        return;
    }
    
    private void clearPending() {
            // stack=3 locals=1 len=10
        this.pendingCount = 0;
        this.nearestPending = null;
        this.nearestPendingDistanceSq = 1.7976931348623157e+308;
        return;
    }
    
     void onRender3D(Render3DEvent render3DEvent) {
            // stack=16 locals=18 len=166
        o2 = net/minecraft/class_310.method_1551();
        if (o2.field_1687 == null) goto L375;
        if (o2.field_1724 == null) goto L375;
        if (dev/sober/util/netherite/NetheriteChunkTracker.isNether(o2.field_1687) == 0) goto L375;
        o3 = o2.field_1724.method_5836(render3DEvent.partialTick);
        d4 = (double) this.range.get();
        new java/util/ArrayList();
        o6 = new java/util/ArrayList();
        o7 = dev/sober/util/netherite/NetheriteChunkTracker.snapshot().iterator();
          L69:
        if (o7.hasNext() == 0) goto L222;
        o8 = ((dev/sober/util/netherite/NetheriteChunkTracker$Candidate) o7.next());
        if (this.advancedFinder.isDone(o8) != 0) goto L219;
        d9 = (double) o8.chunkX() * 16.0;
        d11 = (double) o8.sectionY() * 16.0;
        d13 = (double) o8.chunkZ() * 16.0;
        new net/minecraft/class_238(d9, d11, d13, d9 + 16.0, d11 + 16.0, d13 + 16.0);
        o15 = new net/minecraft/class_238(d9, d11, d13, d9 + 16.0, d11 + 16.0, d13 + 16.0);
        d16 = java/lang/Math.sqrt(dev/sober/modules/NetheriteFinder.distanceSq(o15, o3));
        if (Double.compare(d16, d4) > 0) goto L219;
        new dev/sober/modules/NetheriteVisuals$Section(o15, d16, this.advancedFinder.progress(o8));
        o6.add(new dev/sober/modules/NetheriteVisuals$Section(o15, d16, this.advancedFinder.progress(o8)));
          L219:
        goto L69;
          L222:
        o6.sort(java/util/Comparator.comparingDouble([lambda: applyAsDouble()]));
        if (o6.size() <= 128) goto L263;
        o6 = o6.subList(0, 128);
          L263:
        if (this.tracers.get() == 0) goto L328;
        goto L329;
          L328:
          L329:
        this.color.argb() = new dev/sober/modules/NetheriteVisuals$Options(this.farColor.argb(), (double) this.fade.get(), d4, this.probeStyle.get(), this.missingFrom.get() / 100.0, this.tracerCount.getInt(), 0, this.showProbes.get());
        o7 = new dev/sober/modules/NetheriteVisuals$Options{};
        this.visuals.render(o2, render3DEvent.partialTick, o3, o6, java/util/List.copyOf(this.advancedFinder.revealed()), this.advancedFinder, o7);
        goto L382;
          L375:
        this.visuals.clear();
          L382:
        return;
    }
    
     boolean isHudOverlayEnabled() {
            // stack=1 locals=1 len=11
        if (this.isEnabled() == 0) goto L21;
        if (this.visuals.hasLabels() == 0) goto L21;
        goto L22;
          L21:
          L22:
        return 0;
    }
    
     void renderHudOverlay(OverlayCanvas overlayCanvas, float float, float float2) {
            // stack=4 locals=4 len=7
        this.visuals.overlay(overlayCanvas, float, float2);
        return;
    }
    
    private static double distanceSq(class_238 class_238, class_243 class_243) {
            // stack=8 locals=8 len=54
        d2 = java/lang/Math.max(0.0, java/lang/Math.max(class_238.field_1323 - class_243.field_1352, class_243.field_1352 - class_238.field_1320));
        d4 = java/lang/Math.max(0.0, java/lang/Math.max(class_238.field_1322 - class_243.field_1351, class_243.field_1351 - class_238.field_1325));
        d6 = java/lang/Math.max(0.0, java/lang/Math.max(class_238.field_1321 - class_243.field_1350, class_243.field_1350 - class_238.field_1324));
        return d2 * d2 + d4 * d4 + d6 * d6;
    }
    
    private /*syn*/ boolean lambda$new$1() {
            // stack=1 locals=1 len=12
        if (this.advanced.get() == 0) goto L24;
        if (this.showProbes.get() == 0) goto L24;
        goto L25;
          L24:
          L25:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=1 locals=1 len=12
        if (this.advanced.get() == 0) goto L24;
        if (this.showProbes.get() == 0) goto L24;
        goto L25;
          L24:
          L25:
        return 0;
    }
}
