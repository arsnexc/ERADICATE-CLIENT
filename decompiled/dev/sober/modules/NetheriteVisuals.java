// === dev/sober/modules/NetheriteVisuals   (dev/sober/modules/NetheriteVisuals.class)
final class NetheriteVisuals extends java/lang/Object {
    static final String DOTS;
    static final String CUBES;
    static final String PULSES;
    private static final long PULSE_NANOS;
    private static final float WAVE_SECONDS;
    private static final int MAX_WAVES;
    private static final int GLOW_LIMIT;
    private static final int DEBRIS_TRACERS;
    private static final int LABEL_LIMIT;
    private static final double PROBE_RADIUS;
    private static final int DOT_LIMIT;
    private static final int CUBE_LIMIT;
    private static final double MISSING_RADIUS;
    private static final int MISSING_LIMIT;
    private static final float PROBE_FRESH_TICKS;
    private static final float[] SHELL_INFLATE;
    private static final float[] SHELL_ALPHA;
    private final GlyphCanvas canvas;
    private final GlyphSwarm swarm;
    private final class_5819 random;
    private final List waves;
    private final List labels;
    private long lastFrame;
    private double pixel;
    
     void <init>() {
            // stack=4 locals=1 len=27
        super();
        new dev/sober/util/glyph/GlyphCanvas();
        this.canvas = new dev/sober/util/glyph/GlyphCanvas();
        new dev/sober/util/glyph/GlyphSwarm(128);
        this.swarm = new dev/sober/util/glyph/GlyphSwarm(128);
        this.random = net/minecraft/class_5819.method_43047();
        new java/util/ArrayList();
        this.waves = new java/util/ArrayList();
        new java/util/ArrayList();
        this.labels = new java/util/ArrayList();
        return;
    }
    
     void clear() {
            // stack=3 locals=1 len=13
        this.swarm.clear();
        this.waves.clear();
        this.labels.clear();
        this.lastFrame = 0L;
        return;
    }
    
     void burst(class_2338 class_2338, int int) {
            // stack=18 locals=14 len=160
        d3 = (double) class_2338.method_10263() + 0.5;
        d5 = (double) class_2338.method_10264() + 0.5;
        d7 = (double) class_2338.method_10260() + 0.5;
        if (this.waves.size() < 12) goto L56;
        this.waves.removeFirst();
          L56:
        new dev/sober/modules/NetheriteVisuals$Wave(d3, d5, d7, java/lang/System.nanoTime());
        this.waves.add(new dev/sober/modules/NetheriteVisuals$Wave(d3, d5, d7, java/lang/System.nanoTime()));
        i9 = dev/sober/util/glyph/GlyphTint.lift(int, 0.550000011920929);
        i10 = 0;
          L92:
        if (i10 >= 2) goto L181;
        this.swarm.spawn(0, d3 + (double) this.jitter(0.30000001192092896), d5 + 0.6, d7 + (double) this.jitter(0.30000001192092896), this.jitter(0.20000000298023224), 1.100000023841858, this.jitter(0.20000000298023224), 1.7999999523162842, 0.2199999988079071, this.jitter(0.30000001192092896), this.jitter(0.5), this.random.method_43057(), i9, 128);
        i10 += 1;
        goto L92;
          L181:
        i10 = 0;
          L184:
        if (i10 >= 10) goto L315;
        f11 = this.random.method_43057() * 6.2831854820251465;
        f12 = 2.200000047683716 + this.random.method_43057() * 1.600000023841858;
        i13 = dev/sober/util/glyph/GlyphTint.mix(int, 1, this.random.method_43057() * 0.5);
        this.swarm.spawn(3, d3, d5, d7, net/minecraft/class_3532.method_15362((double) f11) * f12, 1.2000000476837158 + this.random.method_43057() * 1.5, net/minecraft/class_3532.method_15374((double) f11) * f12, 0.800000011920929, 0.09000000357627869, f11, 2.799999952316284, this.random.method_43057(), i13, 128);
        i10 += 1;
        goto L184;
          L315:
        net/minecraft/class_310.method_1551().method_1483().method_4873(net/minecraft/class_1109.method_4757(net/minecraft/class_3417.field_26980, 1.2999999523162842, 0.8999999761581421));
        return;
    }
    
     void render(class_310 class_310, float float, class_243 class_243, List list, List list2, AdvancedFinder advancedFinder, NetheriteVisuals$Options netheriteVisualsOptions) {
            // stack=7 locals=14 len=109
        l8 = java/lang/System.nanoTime();
        // lcmp this.lastFrame <=> 0L
        if (cmp != 0) goto L18;
        goto L36;
          L18:
          L36:
        f10 = java/lang/Math.min(0.10000000149011612, (float) l8 - this.lastFrame / 1000000000.0);
        this.lastFrame = l8;
        this.swarm.step(f10);
        this.canvas.begin(class_310.field_1773.method_19418());
        this.pixel = dev/sober/util/FoglessLines.pixelScale(float);
        i11 = dev/sober/util/glyph/GlyphTint.alpha(netheriteVisualsOptions.near(), 1.0f);
        i12 = dev/sober/util/glyph/GlyphTint.lift(i11, 0.550000011920929);
        f13 = 0.5 + 0.5 * net/minecraft/class_3532.method_15374((double) (float) l8 % 1400000000 / 1400000000.0 * 6.2831854820251465);
        this.labels.clear();
        this.drawRevealed(class_243, list2, netheriteVisualsOptions, i11, i12, f13);
        this.drawWaves(l8, i11, i12);
        if (netheriteVisualsOptions.showProbes() == 0) goto L178;
        this.drawProbes(class_243, advancedFinder, netheriteVisualsOptions, i11, i12, f13);
          L178:
        this.drawSections(list, netheriteVisualsOptions, i12, f13);
        this.drawTracers(list, netheriteVisualsOptions);
        this.swarm.draw(this.canvas, 1.0f, 1);
        this.canvas.submit(1);
        return;
    }
    
     void overlay(OverlayCanvas overlayCanvas, float float, float float2) {
            // stack=6 locals=8 len=37
        o4 = net/minecraft/class_310.method_1551();
        o5 = this.labels.iterator();
          L16:
        if (o5.hasNext() == 0) goto L83;
        o6 = ((dev/sober/modules/NetheriteVisuals$Label) o5.next());
        o7 = dev/sober/gui/WorldLabel.project(o4, o6.pos(), float, float2);
        if (o7 == null) goto L80;
        dev/sober/gui/WorldLabel.drawText(overlayCanvas, o7[0], o7[1], o6.primary(), o6.secondary(), 1.0f);
          L80:
        goto L16;
          L83:
        return;
    }
    
     boolean hasLabels() {
            // stack=1 locals=1 len=8
        if (this.labels.isEmpty() != 0) goto L16;
        goto L17;
          L16:
          L17:
        return 0;
    }
    
    private static int tint(NetheriteVisuals$Options netheriteVisualsOptions, double double) {
            // stack=6 locals=4 len=18
        f3 = (float) net/minecraft/class_3532.method_15350(double / netheriteVisualsOptions.fade(), 0.0, 1.0);
        return dev/sober/util/glyph/GlyphTint.alpha(dev/sober/util/glyph/GlyphTint.mix(netheriteVisualsOptions.near(), netheriteVisualsOptions.far(), f3), 1.0f);
    }
    
    private void drawSections(List list, NetheriteVisuals$Options netheriteVisualsOptions, int int, float float) {
            // stack=4 locals=7 len=42
        o5 = list.iterator();
          L8:
        if (o5.hasNext() == 0) goto L52;
        o6 = ((dev/sober/modules/NetheriteVisuals$Section) o5.next());
        if (Float.compare(o6.progress(), 0.0f) < 0) goto L49;
        this.drawScanning(o6, int, float);
          L49:
        goto L8;
          L52:
        o5 = list.iterator();
          L60:
        if (o5.hasNext() == 0) goto L102;
        o6 = ((dev/sober/modules/NetheriteVisuals$Section) o5.next());
        if (Float.compare(o6.progress(), 0.0f) >= 0) goto L99;
        this.drawCandidate(o6, netheriteVisualsOptions);
          L99:
        goto L60;
          L102:
        return;
    }
    
    private void drawCandidate(NetheriteVisuals$Section netheriteVisualsSection, NetheriteVisuals$Options netheriteVisualsOptions) {
            // stack=9 locals=6 len=45
        d3 = net/minecraft/class_3532.method_15350(netheriteVisualsSection.distance() / netheriteVisualsOptions.fade(), 0.0, 1.0);
        i5 = dev/sober/modules/NetheriteVisuals.tint(netheriteVisualsOptions, netheriteVisualsSection.distance());
        this.box(netheriteVisualsSection.box(), dev/sober/util/glyph/GlyphTint.alpha(i5, (float) 0.95 - 0.3 * d3), (float) 2.4 - 0.8 * d3);
        this.faces(netheriteVisualsSection.box(), dev/sober/util/glyph/GlyphTint.alpha(i5, (float) 0.07 - 0.03 * d3));
        return;
    }
    
    private void drawScanning(NetheriteVisuals$Section netheriteVisualsSection, int int, float float) {
            // stack=26 locals=9 len=146
        o4 = netheriteVisualsSection.box();
        this.box(o4, dev/sober/util/glyph/GlyphTint.alpha(int, 0.6000000238418579 + 0.4000000059604645 * float), 3.200000047683716);
        this.faces(o4, dev/sober/util/glyph/GlyphTint.alpha(int, 0.05000000074505806));
        d5 = o4.field_1322 + o4.field_1325 - o4.field_1322 * (double) netheriteVisualsSection.progress();
        i7 = dev/sober/util/glyph/GlyphTint.alpha(int, 0.20000000298023224);
        this.canvas.quad(o4.field_1323, d5, o4.field_1321, o4.field_1320, d5, o4.field_1321, o4.field_1320, d5, o4.field_1324, o4.field_1323, d5, o4.field_1324, i7);
        this.canvas.quad(o4.field_1323, d5, o4.field_1321, o4.field_1323, d5, o4.field_1324, o4.field_1320, d5, o4.field_1324, o4.field_1320, d5, o4.field_1321, i7);
        i8 = dev/sober/util/glyph/GlyphTint.alpha(int, 0.949999988079071);
        this.line(o4.field_1323, d5, o4.field_1321, o4.field_1320, d5, o4.field_1321, i8, 2.4000000953674316);
        this.line(o4.field_1320, d5, o4.field_1321, o4.field_1320, d5, o4.field_1324, i8, 2.4000000953674316);
        this.line(o4.field_1320, d5, o4.field_1324, o4.field_1323, d5, o4.field_1324, i8, 2.4000000953674316);
        this.line(o4.field_1323, d5, o4.field_1324, o4.field_1323, d5, o4.field_1321, i8, 2.4000000953674316);
        return;
    }
    
    private void drawTracers(List list, NetheriteVisuals$Options netheriteVisualsOptions) {
            // stack=11 locals=8 len=71
        i3 = 0;
        o4 = list.iterator();
          L10:
        if (o4.hasNext() == 0) goto L167;
        o5 = ((dev/sober/modules/NetheriteVisuals$Section) o4.next());
        if (i3 < netheriteVisualsOptions.tracerCount()) goto L43;
        goto L167;
          L43:
        if (Double.compare(o5.distance(), 1.0) < 0) goto L164;
        o6 = o5.box().method_1005();
        dev/sober/util/TracerEngine.draw(o6, dev/sober/util/glyph/GlyphTint.alpha(dev/sober/modules/NetheriteVisuals.tint(netheriteVisualsOptions, o5.distance()), 0.8500000238418579));
        if (Float.compare(o5.progress(), 0.0f) < 0) goto L113;
        goto L114;
          L113:
          L114:
        o7 = null;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(o5.distance());
        o6 = new dev/sober/modules/NetheriteVisuals$Label(java/util/Locale.ROOT, java/lang/String.format('%.0fm', 1, new array), o7);
        i3 += 1;
          L164:
        goto L10;
          L167:
        return;
    }
    
    private void drawProbes(class_243 class_243, AdvancedFinder advancedFinder, NetheriteVisuals$Options netheriteVisualsOptions, int int, int int2, float float) {
            // stack=10 locals=11 len=45
        i7 = dev/sober/util/glyph/GlyphTint.mix(int2, 1, 0.5);
        advancedFinder.forEachMissing(class_243, 32.0, 1600, netheriteVisualsOptions.missingFrom(), [lambda: visit(this, float, i7)]);
        i8 = dev/sober/util/glyph/GlyphTint.mix(int2, 1, 0.6000000238418579);
        o9 = netheriteVisualsOptions.probeStyle();
        if ('Cubes'.equals(o9) == 0) goto L68;
        goto L71;
          L68:
          L71:
        i10 = 1800;
        advancedFinder.forEachProbe(class_243, 12.0, i10, netheriteVisualsOptions.missingFrom(), [lambda: visit(this, i8, int, o9)]);
        return;
    }
    
    private void drawRevealed(class_243 class_243, List list, NetheriteVisuals$Options netheriteVisualsOptions, int int, int int2, float float) {
            // stack=11 locals=14 len=120
        new java/util/ArrayList(list);
        o7 = new java/util/ArrayList(list);
        o7.sort(java/util/Comparator.comparingDouble([lambda: applyAsDouble(class_243)]));
        i8 = 0;
          L29:
        if (i8 >= o7.size()) goto L269;
        o9 = ((net/minecraft/class_2338) o7.get(i8));
        d10 = java/lang/Math.sqrt(o9.method_19770(class_243));
        if (Double.compare(d10, netheriteVisualsOptions.range()) <= 0) goto L79;
        goto L269;
          L79:
        new net/minecraft/class_238(o9);
        o12 = new net/minecraft/class_238(o9);
        if (i8 >= 32) goto L152;
        i13 = 0;
          L100:
        if (i13 >= dev/sober/modules/NetheriteVisuals.SHELL_INFLATE.length) goto L152;
        this.faces(o12.method_1014((double) dev/sober/modules/NetheriteVisuals.SHELL_INFLATE[i13]), dev/sober/util/glyph/GlyphTint.alpha(int, dev/sober/modules/NetheriteVisuals.SHELL_ALPHA[i13] * 0.699999988079071 + 0.30000001192092896 * float));
        i13 += 1;
        goto L100;
          L152:
        this.faces(o12, dev/sober/util/glyph/GlyphTint.alpha(int, 0.30000001192092896));
        this.box(o12, dev/sober/util/glyph/GlyphTint.alpha(int2, 0.949999988079071), 2.5999999046325684);
        i13 = o12.method_1005();
        if (i8 >= 3) goto L207;
        dev/sober/util/TracerEngine.draw(i13, dev/sober/util/glyph/GlyphTint.alpha(int, 0.800000011920929));
          L207:
        if (i8 >= 8) goto L263;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(d10);
        i13.method_1031(0.0, 0.9, 0.0) = new dev/sober/modules/NetheriteVisuals$Label(java/util/Locale.ROOT, java/lang/String.format('%.0fm', 1, new array), null);
          L263:
        i8 += 1;
        goto L29;
          L269:
        return;
    }
    
    private void drawWaves(long long, int int, int int2) {
            // stack=13 locals=11 len=96
        o5 = this.waves.iterator();
          L11:
        if (o5.hasNext() == 0) goto L194;
        o6 = ((dev/sober/modules/NetheriteVisuals$Wave) o5.next());
        f7 = (float) long - o6.born() / 1000000000.0 / 0.8999999761581421;
        if (Float.compare(f7, 1.0f) < 0) goto L67;
        o5.remove();
        goto L191;
          L67:
        f8 = 1.0f - 1.0f - f7 * 1.0f - f7 * 1.0f - f7;
        f9 = 0.4000000059604645 + 2.5999999046325684 * f8;
        f10 = 1.0f - f7 * 1.0f - f7;
        this.canvas.ring(o6.x(), o6.y(), o6.z(), f9 * 0.8600000143051147, f9, 48, dev/sober/util/glyph/GlyphTint.alpha(int2, f10 * 0.8999999761581421));
        this.canvas.ring(o6.x(), o6.y(), o6.z(), f9, f9 * 1.25, 48, dev/sober/util/glyph/GlyphTint.alpha(int, f10 * 0.30000001192092896));
          L191:
        goto L11;
          L194:
        return;
    }
    
    private void line(double double, double double2, double double3, double double4, double double5, double double6, int int, float float) {
            // stack=17 locals=15 len=14
        this.canvas.ribbon(double, double2, double3, double4, double5, double6, int, float, this.pixel);
        return;
    }
    
    private void box(class_238 class_238, int int, float float) {
            // stack=15 locals=4 len=193
        this.line(class_238.field_1323, class_238.field_1322, class_238.field_1321, class_238.field_1320, class_238.field_1322, class_238.field_1321, int, float);
        this.line(class_238.field_1320, class_238.field_1322, class_238.field_1321, class_238.field_1320, class_238.field_1322, class_238.field_1324, int, float);
        this.line(class_238.field_1320, class_238.field_1322, class_238.field_1324, class_238.field_1323, class_238.field_1322, class_238.field_1324, int, float);
        this.line(class_238.field_1323, class_238.field_1322, class_238.field_1324, class_238.field_1323, class_238.field_1322, class_238.field_1321, int, float);
        this.line(class_238.field_1323, class_238.field_1325, class_238.field_1321, class_238.field_1320, class_238.field_1325, class_238.field_1321, int, float);
        this.line(class_238.field_1320, class_238.field_1325, class_238.field_1321, class_238.field_1320, class_238.field_1325, class_238.field_1324, int, float);
        this.line(class_238.field_1320, class_238.field_1325, class_238.field_1324, class_238.field_1323, class_238.field_1325, class_238.field_1324, int, float);
        this.line(class_238.field_1323, class_238.field_1325, class_238.field_1324, class_238.field_1323, class_238.field_1325, class_238.field_1321, int, float);
        this.line(class_238.field_1323, class_238.field_1322, class_238.field_1321, class_238.field_1323, class_238.field_1325, class_238.field_1321, int, float);
        this.line(class_238.field_1320, class_238.field_1322, class_238.field_1321, class_238.field_1320, class_238.field_1325, class_238.field_1321, int, float);
        this.line(class_238.field_1320, class_238.field_1322, class_238.field_1324, class_238.field_1320, class_238.field_1325, class_238.field_1324, int, float);
        this.line(class_238.field_1323, class_238.field_1322, class_238.field_1324, class_238.field_1323, class_238.field_1325, class_238.field_1324, int, float);
        return;
    }
    
    private void faces(class_238 class_238, int int) {
            // stack=26 locals=3 len=163
        this.face(class_238.field_1323, class_238.field_1322, class_238.field_1321, class_238.field_1320, class_238.field_1322, class_238.field_1321, class_238.field_1320, class_238.field_1322, class_238.field_1324, class_238.field_1323, class_238.field_1322, class_238.field_1324, int);
        this.face(class_238.field_1323, class_238.field_1325, class_238.field_1321, class_238.field_1320, class_238.field_1325, class_238.field_1321, class_238.field_1320, class_238.field_1325, class_238.field_1324, class_238.field_1323, class_238.field_1325, class_238.field_1324, int);
        this.face(class_238.field_1323, class_238.field_1322, class_238.field_1321, class_238.field_1320, class_238.field_1322, class_238.field_1321, class_238.field_1320, class_238.field_1325, class_238.field_1321, class_238.field_1323, class_238.field_1325, class_238.field_1321, int);
        this.face(class_238.field_1323, class_238.field_1322, class_238.field_1324, class_238.field_1320, class_238.field_1322, class_238.field_1324, class_238.field_1320, class_238.field_1325, class_238.field_1324, class_238.field_1323, class_238.field_1325, class_238.field_1324, int);
        this.face(class_238.field_1323, class_238.field_1322, class_238.field_1321, class_238.field_1323, class_238.field_1322, class_238.field_1324, class_238.field_1323, class_238.field_1325, class_238.field_1324, class_238.field_1323, class_238.field_1325, class_238.field_1321, int);
        this.face(class_238.field_1320, class_238.field_1322, class_238.field_1321, class_238.field_1320, class_238.field_1322, class_238.field_1324, class_238.field_1320, class_238.field_1325, class_238.field_1324, class_238.field_1320, class_238.field_1325, class_238.field_1321, int);
        return;
    }
    
    private void face(double double, double double2, double double3, double double4, double double5, double double6, double double7, double double8, double double9, double double10, double double11, double double12, int int) {
            // stack=26 locals=26 len=33
        this.canvas.quad(double, double2, double3, double4, double5, double6, double7, double8, double9, double10, double11, double12, int);
        this.canvas.quad(double, double2, double3, double10, double11, double12, double7, double8, double9, double4, double5, double6, int);
        return;
    }
    
    private float jitter(float float) {
            // stack=2 locals=2 len=10
        return this.random.method_43057() * 2.0f - 1.0f * float;
    }
    
    private static /*syn*/ double lambda$drawRevealed$2(class_243 class_243, class_2338 class_2338) {
            // stack=2 locals=2 len=4
        return class_2338.method_19770(class_243);
    }
    
    private /*syn*/ void lambda$drawProbes$1(int int, int int2, String s, int int3, int int4, int int5, int int6) {
            // stack=17 locals=18 len=122
        f8 = java/lang/Math.min(1.0f, (float) int6 / 14.0);
        i9 = dev/sober/util/glyph/GlyphTint.mix(int, int2, f8);
        d10 = (double) int3 + 0.5;
        d12 = (double) int4 + 0.5;
        d14 = (double) int5 + 0.5;
        if ('Cubes'.equals(s) == 0) goto L128;
        d16 = 0.2 - 0.1 * (double) f8;
        new net/minecraft/class_238(d10 - d16, d12 - d16, d14 - d16, d10 + d16, d12 + d16, d14 + d16);
        this.faces(new net/minecraft/class_238(d10 - d16, d12 - d16, d14 - d16, d10 + d16, d12 + d16, d14 + d16), dev/sober/util/glyph/GlyphTint.alpha(i9, 0.6499999761581421 - 0.30000001192092896 * f8));
        goto L227;
          L128:
        this.canvas.sprite(dev/sober/util/glyph/GlyphShapes.DIAMOND, d10, d12, d14, 0.12999999523162842 - 0.05999999865889549 * f8, 0.0f, dev/sober/util/glyph/GlyphTint.alpha(i9, 0.949999988079071 - 0.5 * f8));
        if ('Pulses'.equals(s) == 0) goto L227;
        if (Float.compare(f8, 1.0f) >= 0) goto L227;
        this.canvas.sprite(dev/sober/util/glyph/GlyphShapes.HALO, d10, d12, d14, 0.15000000596046448 + 0.550000011920929 * f8, 0.0f, dev/sober/util/glyph/GlyphTint.alpha(int, 0.550000011920929 * 1.0f - f8 * 1.0f - f8));
          L227:
        return;
    }
    
    private /*syn*/ void lambda$drawProbes$0(float float, int int, int int2, int int3, int int4) {
            // stack=14 locals=6 len=30
        this.canvas.sprite(dev/sober/util/glyph/GlyphShapes.DIAMOND, (double) int2 + 0.5, (double) int3 + 0.5, (double) int4 + 0.5, 0.10999999940395355 + 0.05000000074505806 * float, 0.0f, dev/sober/util/glyph/GlyphTint.alpha(int, 0.5 + 0.44999998807907104 * float));
        return;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=31
        new prim array[0] = 0.05999999865889549;
        new prim array[1] = 0.1599999964237213;
        new prim array[2] = 0.30000001192092896;
        dev/sober/modules/NetheriteVisuals.SHELL_INFLATE = new prim array;
        new prim array[0] = 0.1599999964237213;
        new prim array[1] = 0.07999999821186066;
        new prim array[2] = 0.03999999910593033;
        dev/sober/modules/NetheriteVisuals.SHELL_ALPHA = new prim array;
        return;
    }
}
