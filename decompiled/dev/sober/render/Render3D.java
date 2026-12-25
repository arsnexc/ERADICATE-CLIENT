// === dev/sober/render/Render3D   (dev/sober/render/Render3D.class)
 class Render3D extends java/lang/Object {
    private static final RenderPipeline QUADS_PIPELINE;
    private static final RenderPipeline DEPTH_QUADS_PIPELINE;
    private static final RenderPipeline LOGO_PIPELINE;
    private static final RenderPipeline DECAL_PIPELINE;
    private static final RenderPipeline GLOW_PIPELINE;
    private static final RenderPipeline GLOW_XRAY_PIPELINE;
    static final String[] GLOW_KINDS;
    private static final RenderPipeline TINT_PIPELINE;
    private static final RenderPipeline TINT_XRAY_PIPELINE;
    private static final class_1921[] GLOW;
    private static boolean glowTextures;
    private final class_4588[] glowBuffers;
    private static final int[] LOGO_SIZES;
    private static final int[] DECAL_SIZES;
    private static final class_1921[] LOGOS;
    private static final Map DECALS;
    private static final class_1921 DEPTH_QUADS;
    private static final class_1921 QUADS;
    private static final class_1921 LINE_QUADS;
    private static final class_1921 DEPTH_LINE_QUADS;
    private static boolean logosCreated;
    private final class_4597$class_4598 immediate;
    private double camX;
    private double camY;
    private double camZ;
    private double lookX;
    private double lookY;
    private double lookZ;
    private double pixelScale;
    private double viewHalfAngle;
    private boolean depthTest;
    private class_4588 quads;
    private class_4588 depthQuads;
    private class_4588 lineQuads;
    private class_4588 depthLineQuads;
    private float lineWidth;
    private float alpha;
    private final double[] axes;
    private static long lastTracer;
    
     void <init>() {
            // stack=5 locals=6 len=130
        super();
        /* new net/minecraft/class_4588[] */
        dev/sober/render/Render3D.GLOW_KINDS.length * 4.glowBuffers = new array;
        this.pixelScale = 0.001;
        this.viewHalfAngle = 3.141592653589793;
        this.lineWidth = 2.0f;
        this.alpha = 1.0f;
        6.axes = new prim array;
        new java/util/LinkedHashMap();
        o1 = new java/util/LinkedHashMap();
        new net/minecraft/class_9799(1048576);
        o1.put(dev/sober/render/Render3D.DEPTH_QUADS, new net/minecraft/class_9799(1048576));
        new net/minecraft/class_9799(1048576);
        o1.put(dev/sober/render/Render3D.QUADS, new net/minecraft/class_9799(1048576));
        o2 = dev/sober/render/Render3D.LOGOS;
        i3 = o2.length;
        i4 = 0;
          L105:
        if (i4 >= i3) goto L142;
        o5 = o2[i4];
        new net/minecraft/class_9799(4096);
        o1.put(o5, new net/minecraft/class_9799(4096));
        i4 += 1;
        goto L105;
          L142:
        o2 = 1;
          L144:
        if (o2 >= dev/sober/render/Render3D.GLOW.length) goto L179;
        new net/minecraft/class_9799(262144);
        o1.put(dev/sober/render/Render3D.GLOW[o2], new net/minecraft/class_9799(262144));
        o2 += 2;
        goto L144;
          L179:
        o2 = 0;
          L181:
        if (o2 >= dev/sober/render/Render3D.GLOW.length) goto L216;
        new net/minecraft/class_9799(262144);
        o1.put(dev/sober/render/Render3D.GLOW[o2], new net/minecraft/class_9799(262144));
        o2 += 2;
        goto L181;
          L216:
        new net/minecraft/class_9799(2097152);
        o1.put(dev/sober/render/Render3D.LINE_QUADS, new net/minecraft/class_9799(2097152));
        new net/minecraft/class_9799(524288);
        o1.put(dev/sober/render/Render3D.DEPTH_LINE_QUADS, new net/minecraft/class_9799(524288));
        new net/minecraft/class_9799(65536);
        this.immediate = net/minecraft/class_4597.method_22992(o1, new net/minecraft/class_9799(65536));
        return;
    }
    
    private static void createLogos() {
            // stack=6 locals=21 len=222
        if (dev/sober/render/Render3D.logosCreated != 0) goto L415;
        dev/sober/render/Render3D.logosCreated = 1;
        o0 = net/minecraft/class_310.method_1551().method_1478().open(net/minecraft/class_2960.method_60655('sober', 'textures/logo_mask.png'));
        o1 = net/minecraft/class_1011.method_4309(o0);
        i2 = 0;
          L36:
        if (i2 >= dev/sober/render/Render3D.LOGO_SIZES.length) goto L365;
        i3 = dev/sober/render/Render3D.LOGO_SIZES[i2];
        new net/minecraft/class_1011(i3, i3, 0);
        o4 = new net/minecraft/class_1011(i3, i3, 0);
        i5 = o1.method_4307() / i3;
        i6 = 0;
          L73:
        if (i6 >= i3) goto L343;
        i7 = 0;
          L82:
        if (i7 >= i3) goto L337;
        l8 = 0L;
        l10 = 0L;
        l12 = 0L;
        l14 = 0L;
        i16 = 0;
          L103:
        if (i16 >= i5) goto L223;
        i17 = 0;
          L113:
        if (i17 >= i5) goto L217;
        i18 = o1.method_61940(i6 * i5 + i16, i7 * i5 + i17);
        i19 = i18 >>> 24;
        l8 = l8 + (long) i19;
        l10 = l10 + (long) i18 >> 16 & 255 * (long) i19;
        l12 = l12 + (long) i18 >> 8 & 255 * (long) i19;
        l14 = l14 + (long) i18 & 255 * (long) i19;
        i17 += 1;
        goto L113;
          L217:
        i16 += 1;
        goto L103;
          L223:
        i16 = i5 * i5;
        i17 = (int) l8 / (long) i16;
        // lcmp l8 <=> 0L
        if (cmp != 0) goto L252;
        goto L258;
          L252:
          L258:
        i18 = (int) l10 / l8;
        // lcmp l8 <=> 0L
        if (cmp != 0) goto L273;
        goto L279;
          L273:
          L279:
        i19 = (int) l12 / l8;
        // lcmp l8 <=> 0L
        if (cmp != 0) goto L294;
        goto L300;
          L294:
          L300:
        i20 = (int) l14 / l8;
        o4.method_61941(i6, i7, i17 << 24 | i18 << 16 | i19 << 8 | i20);
        i7 += 1;
        goto L82;
          L337:
        i6 += 1;
        goto L73;
          L343:
        dev/sober/gui/Smooth.register(net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(i3)]), o4);
        i2 += 1;
        goto L36;
          L365:
        o1.close();
        if (o0 == null) goto L400;
        o0.close();
        goto L400;
        o1 = 255;
        if (o0 == null) goto L398;
        o0.close();
        goto L398;
        i2 = 255;
        o1.addSuppressed(i2);
          L398:
        throw o1;
          L400:
        goto L415;
        o0 = 255;
        dev/sober/SoberClient.LOG.error('Could not load logo mask', o0);
          L415:
        return;
    }
    
    private static class_1921[] decalLayers(String s) {
            // stack=7 locals=9 len=120
        if (dev/sober/render/Render3D.DECALS.containsKey(s) == 0) goto L25;
        return (([Lnet/minecraft/class_1921;) dev/sober/render/Render3D.DECALS.get(s));
          L25:
        o1 = null;
        o2 = net/minecraft/class_310.method_1551().method_1478().open(net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(s)]));
        o3 = net/minecraft/class_1011.method_4309(o2);
        o4 = s.replace(47, 95);
        /* new net/minecraft/class_1921[] */
        o1 = new array;
        i5 = 0;
          L76:
        if (i5 >= dev/sober/render/Render3D.DECAL_SIZES.length) goto L204;
        i6 = dev/sober/render/Render3D.DECAL_SIZES[i5];
          L93:
        if (o3.method_4307() <= i6) goto L110;
        o3 = dev/sober/render/Render3D.half(o3);
        goto L93;
          L110:
        o7 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(o4, i6)]);
        new net/minecraft/class_1011(o3.method_4307(), o3.method_4323(), 0);
        o8 = new net/minecraft/class_1011(o3.method_4307(), o3.method_4323(), 0);
        o8.method_4317(o3);
        dev/sober/gui/Smooth.register(o7, o8);
        o1[i5] = net/minecraft/class_1921.method_75940([lambda: makeConcatWithConstants(o4, i6)], net/minecraft/class_12247.method_75927(dev/sober/render/Render3D.DECAL_PIPELINE).method_76560('Sampler0', o7, [lambda: get()]).method_75937().method_75938());
        i5 += 1;
        goto L76;
          L204:
        o3.close();
        if (o2 == null) goto L241;
        o2.close();
        goto L241;
        o3 = dev/sober/render/Render3D.DECAL_SIZES.length;
        if (o2 == null) goto L239;
        o2.close();
        goto L239;
        o4 = <stack-empty>;
        o3.addSuppressed(o4);
          L239:
        throw o3;
          L241:
        goto L258;
        o2 = <stack-empty>;
        dev/sober/SoberClient.LOG.error('Could not load decal {}', s, o2);
          L258:
        dev/sober/render/Render3D.DECALS.put(s, o1);
        return o1;
    }
    
    private static class_1011 half(class_1011 class_1011) {
            // stack=7 locals=17 len=177
        i1 = java/lang/Math.max(1, class_1011.method_4307() / 2);
        i2 = java/lang/Math.max(1, class_1011.method_4323() / 2);
        new net/minecraft/class_1011(i1, i2, 0);
        o3 = new net/minecraft/class_1011(i1, i2, 0);
        i4 = 0;
          L36:
        if (i4 >= i2) goto L291;
        i5 = 0;
          L45:
        if (i5 >= i1) goto L285;
        l6 = 0L;
        l8 = 0L;
        l10 = 0L;
        l12 = 0L;
        i14 = 0;
          L66:
        if (i14 >= 4) goto L189;
        i15 = class_1011.method_61940(java/lang/Math.min(class_1011.method_4307() - 1, i5 * 2 + i14 & 1), java/lang/Math.min(class_1011.method_4323() - 1, i4 * 2 + i14 >> 1));
        i16 = i15 >>> 24;
        l6 = l6 + (long) i16;
        l8 = l8 + (long) i15 >> 16 & 255 * (long) i16;
        l10 = l10 + (long) i15 >> 8 & 255 * (long) i16;
        l12 = l12 + (long) i15 & 255 * (long) i16;
        i14 += 1;
        goto L66;
          L189:
        // lcmp l6 <=> 0L
        if (cmp != 0) goto L200;
        goto L206;
          L200:
          L206:
        i14 = (int) l8 / l6;
        // lcmp l6 <=> 0L
        if (cmp != 0) goto L219;
        goto L225;
          L219:
          L225:
        i15 = (int) l10 / l6;
        // lcmp l6 <=> 0L
        if (cmp != 0) goto L238;
        goto L244;
          L238:
          L244:
        i16 = (int) l12 / l6;
        o3.method_61941(i5, i4, (int) l6 / 4 << 24 | i14 << 16 | i15 << 8 | i16);
        i5 += 1;
        goto L45;
          L285:
        i4 += 1;
        goto L36;
          L291:
        class_1011.close();
        return o3;
    }
    
     void decal(String s, double double, double double2, double double3, double double4, double double5, Color color) {
            // stack=9 locals=34 len=230
        color = this.apply(color);
        if (color.a() <= 0) goto L364;
        if (Double.compare(double4, 0.0) <= 0) goto L364;
        o13 = dev/sober/render/Render3D.decalLayers(s);
        if (o13 == null) goto L364;
        d14 = double4 / this.pixel(double, double2, double3);
        i16 = 0;
        i17 = dev/sober/render/Render3D.DECAL_SIZES.length - 1;
          L59:
        if (i17 < 0) goto L90;
        if (Double.compare((double) dev/sober/render/Render3D.DECAL_SIZES[i17], d14) < 0) goto L84;
        i16 = i17;
        goto L90;
          L84:
        i17 += 255;
        goto L59;
          L90:
        i17 = this.immediate.method_73477(o13[i16]);
        i18 = color.packed();
        d19 = double4 / 2.0;
        /* new [D[] */
        new prim array[0] = (-d19);
        new prim array[1] = (-d19);
        new prim array[2] = 0.0;
        new prim array[3] = 0.0;
        0[4] = new prim array;
        new prim array[0] = (-d19);
        new prim array[1] = d19;
        new prim array[2] = 0.0;
        new prim array[3] = 1.0;
        1[4] = new prim array;
        new prim array[0] = d19;
        new prim array[1] = d19;
        new prim array[2] = 1.0;
        new prim array[3] = 1.0;
        2[4] = new prim array;
        new prim array[0] = d19;
        new prim array[1] = (-d19);
        new prim array[2] = 1.0;
        new prim array[3] = 0.0;
        3[4] = new prim array;
        o21 = new array;
        d22 = java/lang/Math.cos(double5);
        d24 = java/lang/Math.sin(double5);
        o26 = o21;
        i27 = o26.length;
        i28 = 0;
          L251:
        if (i28 >= i27) goto L364;
        o29 = o26[i28];
        d30 = double + o29[0] * d22 - o29[1] * d24;
        d32 = double3 + o29[0] * d24 + o29[1] * d22;
        i17.method_22912((float) d30 - this.camX, (float) double2 - this.camY, (float) d32 - this.camZ).method_22913((float) o29[2], (float) o29[3]).method_39415(i18);
        i28 += 1;
        goto L251;
          L364:
        return;
    }
    
     void begin(class_243 class_243, float float, float float2) {
            // stack=9 locals=12 len=114
        this.camX = class_243.field_1352;
        this.camY = class_243.field_1351;
        this.camZ = class_243.field_1350;
        o4 = net/minecraft/class_243.method_1030(float, float2);
        this.lookX = o4.field_1352;
        this.lookY = o4.field_1351;
        this.lookZ = o4.field_1350;
        this.computeAxes();
        o5 = net/minecraft/class_310.method_1551();
        d6 = java/lang/Math.toRadians((double) ((java/lang/Integer) o5.field_1690.method_41808().method_41753()).intValue());
        this.pixelScale = 2.0 * java/lang/Math.tan(d6 / 2.0) / (double) java/lang/Math.max(1, o5.method_22683().method_4506());
        d8 = (double) o5.method_22683().method_4489() / (double) java/lang/Math.max(1, o5.method_22683().method_4506());
        d10 = java/lang/Math.min(java/lang/Math.toRadians(170.0), d6 * 1.5);
        this.viewHalfAngle = java/lang/Math.atan(java/lang/Math.tan(d10 / 2.0) * java/lang/Math.sqrt(1.0 + d8 * d8)) + java/lang/Math.toRadians(4.0);
        this.quads = null;
        this.depthQuads = null;
        this.lineQuads = null;
        this.depthLineQuads = null;
        this.depthTest = 0;
        java/util/Arrays.fill(this.glowBuffers, null);
        dev/sober/render/Render3D.createLogos();
        dev/sober/render/Render3D.createGlowTextures();
        return;
    }
    
     class_4588 glow(int int, boolean boolean) {
            // stack=4 locals=3 len=6
        return this.glow(int, boolean, 0);
    }
    
     class_4588 glow(int int, boolean boolean, boolean boolean2) {
            // stack=5 locals=5 len=38
        if (boolean == 0) goto L11;
        goto L12;
          L11:
          L12:
        if (boolean2 == 0) goto L23;
        goto L24;
          L23:
          L24:
        i4 = 1 + 0;
        if (this.glowBuffers[i4] != null) goto L57;
        this.glowBuffers[i4] = this.immediate.method_73477(dev/sober/render/Render3D.GLOW[i4]);
          L57:
        return this.glowBuffers[i4];
    }
    
     double camX() {
            // stack=2 locals=1 len=3
        return this.camX;
    }
    
     double camY() {
            // stack=2 locals=1 len=3
        return this.camY;
    }
    
     double camZ() {
            // stack=2 locals=1 len=3
        return this.camZ;
    }
    
     double pixelAt(double double, double double2, double double3) {
            // stack=7 locals=7 len=6
        return this.pixel(double, double2, double3);
    }
    
     float alpha() {
            // stack=1 locals=1 len=3
        return this.alpha;
    }
    
    private static void createGlowTextures() {
            // stack=2 locals=4 len=28
        if (dev/sober/render/Render3D.glowTextures != 0) goto L52;
        dev/sober/render/Render3D.glowTextures = 1;
        o0 = dev/sober/render/Render3D.GLOW_KINDS;
        i1 = o0.length;
        i2 = 0;
          L19:
        if (i2 >= i1) goto L52;
        o3 = o0[i2];
        dev/sober/gui/Smooth.register(net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(o3)]), dev/sober/render/Glow.texture(o3));
        i2 += 1;
        goto L19;
          L52:
        return;
    }
    
     void end() {
            // stack=2 locals=1 len=20
        this.immediate.method_22993();
        java/util/Arrays.fill(this.glowBuffers, null);
        this.quads = null;
        this.depthQuads = null;
        this.lineQuads = null;
        this.depthLineQuads = null;
        return;
    }
    
     void setDepthTest(boolean boolean) {
            // stack=2 locals=2 len=4
        this.depthTest = boolean;
        return;
    }
    
     class_243 cameraPos() {
            // stack=8 locals=1 len=10
        new net/minecraft/class_243(this.camX, this.camY, this.camZ);
        return new net/minecraft/class_243(this.camX, this.camY, this.camZ);
    }
    
     void setLineWidth(float float) {
            // stack=2 locals=2 len=4
        this.lineWidth = float;
        return;
    }
    
    private double depth(double double, double double2, double double3) {
            // stack=8 locals=7 len=26
        return java/lang/Math.max(0.05, double - this.camX * this.lookX + double2 - this.camY * this.lookY + double3 - this.camZ * this.lookZ);
    }
    
    private double pixel(double double, double double2, double double3) {
            // stack=7 locals=7 len=9
        return this.depth(double, double2, double3) * this.pixelScale;
    }
    
    private class_4588 lineQuads() {
            // stack=3 locals=1 len=27
        if (this.depthTest == 0) goto L33;
        if (this.depthLineQuads != null) goto L28;
        this.depthLineQuads = this.immediate.method_73477(dev/sober/render/Render3D.DEPTH_LINE_QUADS);
          L28:
        return this.depthLineQuads;
          L33:
        if (this.lineQuads != null) goto L54;
        this.lineQuads = this.immediate.method_73477(dev/sober/render/Render3D.LINE_QUADS);
          L54:
        return this.lineQuads;
    }
    
    private static void vertex(class_4588 class_4588, double double, double double2, double double3, int int) {
            // stack=5 locals=8 len=12
        class_4588.method_22912((float) double, (float) double2, (float) double3).method_39415(int);
        return;
    }
    
    private void strip(double double, double double2, double double3, double double4, double double5, double double6, int int, int int2) {
            // stack=28 locals=41 len=162
        d15 = double - this.camX;
        d17 = double2 - this.camY;
        d19 = double3 - this.camZ;
        d21 = double4 - this.camX;
        d23 = double5 - this.camY;
        d25 = double6 - this.camZ;
        d27 = d21 - d15;
        d29 = d23 - d17;
        d31 = d25 - d19;
        if (Double.compare(d27 * d27 + d29 * d29 + d31 * d31, 1e-12) < 0) goto L285;
        d33 = d29 * d19 - d31 * d17;
        d35 = d31 * d15 - d27 * d19;
        d37 = d27 * d17 - d29 * d15;
        d39 = java/lang/Math.sqrt(d33 * d33 + d35 * d35 + d37 * d37);
        if (Double.compare(d39, 1e-09) >= 0) goto L213;
        d33 = (-d31);
        d35 = 0.0;
        d37 = d27;
        d39 = java/lang/Math.sqrt(d33 * d33 + d37 * d37);
        if (Double.compare(d39, 1e-09) >= 0) goto L213;
        d33 = 1.0;
        d37 = 0.0;
        d39 = 1.0;
          L213:
        d33 = d33 / d39;
        d35 = d35 / d39;
        d37 = d37 / d39;
        dev/sober/render/Render3D.band(this.lineQuads(), d15, d17, d19, d21, d23, d25, d33, d35, d37, this.pixel(double, double2, double3), this.pixel(double4, double5, double6), this.lineWidth, int, int2);
          L285:
        return;
    }
    
    static class_1921 outlineLayer() {
            // stack=1 locals=0 len=2
        return dev/sober/render/Render3D.DEPTH_LINE_QUADS;
    }
    
    static double pixelScale() {
            // stack=6 locals=1 len=23
        o0 = net/minecraft/class_310.method_1551();
        return 2.0 * java/lang/Math.tan(java/lang/Math.toRadians((double) ((java/lang/Integer) o0.field_1690.method_41808().method_41753()).intValue()) / 2.0) / (double) java/lang/Math.max(1, o0.method_22683().method_4506());
    }
    
    static void edge(class_4588 class_4588, double double, double double2, double double3, double double4, double double5, double double6, class_243 class_243, float float, int int) {
            // stack=17 locals=16 len=13
        dev/sober/render/Render3D.edge(class_4588, double, double2, double3, double4, double5, double6, class_243, float, int, int);
        return;
    }
    
    static void edge(class_4588 class_4588, double double, double double2, double double3, double double4, double double5, double double6, class_243 class_243, float float, int int, int int2) {
            // stack=26 locals=37 len=116
        d17 = double4 - double;
        d19 = double5 - double2;
        d21 = double6 - double3;
        d23 = d19 * double3 - d21 * double2;
        d25 = d21 * double - d17 * double3;
        d27 = d17 * double2 - d19 * double;
        d29 = java/lang/Math.sqrt(d23 * d23 + d25 * d25 + d27 * d27);
        if (Double.compare(d29, 1e-09) < 0) goto L201;
        d31 = dev/sober/render/Render3D.pixelScale();
        d33 = java/lang/Math.max(0.05, double * class_243.field_1352 + double2 * class_243.field_1351 + double3 * class_243.field_1350) * d31;
        d35 = java/lang/Math.max(0.05, double4 * class_243.field_1352 + double5 * class_243.field_1351 + double6 * class_243.field_1350) * d31;
        dev/sober/render/Render3D.band(class_4588, double, double2, double3, double4, double5, double6, d23 / d29, d25 / d29, d27 / d29, d33, d35, float, int, int2);
          L201:
        return;
    }
    
    private static void band(class_4588 class_4588, double double, double double2, double double3, double double4, double double5, double double6, double double7, double double8, double double9, double double10, double double11, float float, int int, int int2) {
            // stack=11 locals=38 len=252
        d26 = java/lang/Math.max(0.25, (double) float / 2.0);
        d28 = d26 * double10;
        d30 = d26 * double11;
        d32 = d26 + 1.0 * double10;
        d34 = d26 + 1.0 * double11;
        i36 = int & 16777215;
        i37 = int2 & 16777215;
        dev/sober/render/Render3D.vertex(class_4588, double - double7 * d28, double2 - double8 * d28, double3 - double9 * d28, int);
        dev/sober/render/Render3D.vertex(class_4588, double4 - double7 * d30, double5 - double8 * d30, double6 - double9 * d30, int2);
        dev/sober/render/Render3D.vertex(class_4588, double4 + double7 * d30, double5 + double8 * d30, double6 + double9 * d30, int2);
        dev/sober/render/Render3D.vertex(class_4588, double + double7 * d28, double2 + double8 * d28, double3 + double9 * d28, int);
        dev/sober/render/Render3D.vertex(class_4588, double - double7 * d32, double2 - double8 * d32, double3 - double9 * d32, i36);
        dev/sober/render/Render3D.vertex(class_4588, double4 - double7 * d34, double5 - double8 * d34, double6 - double9 * d34, i37);
        dev/sober/render/Render3D.vertex(class_4588, double4 - double7 * d30, double5 - double8 * d30, double6 - double9 * d30, int2);
        dev/sober/render/Render3D.vertex(class_4588, double - double7 * d28, double2 - double8 * d28, double3 - double9 * d28, int);
        dev/sober/render/Render3D.vertex(class_4588, double + double7 * d28, double2 + double8 * d28, double3 + double9 * d28, int);
        dev/sober/render/Render3D.vertex(class_4588, double4 + double7 * d30, double5 + double8 * d30, double6 + double9 * d30, int2);
        dev/sober/render/Render3D.vertex(class_4588, double4 + double7 * d34, double5 + double8 * d34, double6 + double9 * d34, i37);
        dev/sober/render/Render3D.vertex(class_4588, double + double7 * d32, double2 + double8 * d32, double3 + double9 * d32, i36);
        return;
    }
    
     void lineGradient(double double, double double2, double double3, double double4, double double5, double double6, Color color, Color color2) {
            // stack=15 locals=15 len=27
        color = this.apply(color);
        color2 = this.apply(color2);
        if (color.a() > 0) goto L32;
        if (color2.a() <= 0) goto L56;
          L32:
        this.strip(double, double2, double3, double4, double5, double6, color.packed(), color2.packed());
          L56:
        return;
    }
    
     void line(double double, double double2, double double3, double double4, double double5, double double6, Color color) {
            // stack=15 locals=14 len=20
        color = this.apply(color);
        if (color.a() <= 0) goto L40;
        this.strip(double, double2, double3, double4, double5, double6, color.packed(), color.packed());
          L40:
        return;
    }
    
     void quadGradient(double double, double double2, double double3, double double4, double double5, double double6, double double7, double double8, double double9, double double10, double double11, double double12, Color color, Color color2, Color color3, Color color4) {
            // stack=7 locals=30 len=96
        o29 = this.quads();
        o29.method_22912((float) double - this.camX, (float) double2 - this.camY, (float) double3 - this.camZ).method_39415(this.apply(color).packed());
        o29.method_22912((float) double4 - this.camX, (float) double5 - this.camY, (float) double6 - this.camZ).method_39415(this.apply(color2).packed());
        o29.method_22912((float) double7 - this.camX, (float) double8 - this.camY, (float) double9 - this.camZ).method_39415(this.apply(color3).packed());
        o29.method_22912((float) double10 - this.camX, (float) double11 - this.camY, (float) double12 - this.camZ).method_39415(this.apply(color4).packed());
        return;
    }
    
     void logo(double double, double double2, double double3, double double4, double double5, Color color) {
            // stack=9 locals=32 len=225
        color = this.apply(color);
        if (color.a() <= 0) goto L352;
        if (Double.compare(double4, 0.0) <= 0) goto L352;
        d12 = double4 / this.pixel(double, double2, double3);
        i14 = 0;
        i15 = dev/sober/render/Render3D.LOGO_SIZES.length - 1;
          L47:
        if (i15 < 0) goto L78;
        if (Double.compare((double) dev/sober/render/Render3D.LOGO_SIZES[i15], d12) < 0) goto L72;
        i14 = i15;
        goto L78;
          L72:
        i15 += 255;
        goto L47;
          L78:
        i15 = this.immediate.method_73477(dev/sober/render/Render3D.LOGOS[i14]);
        i16 = color.packed();
        d17 = double4 / 2.0;
        /* new [D[] */
        new prim array[0] = (-d17);
        new prim array[1] = (-d17);
        new prim array[2] = 0.0;
        new prim array[3] = 0.0;
        0[4] = new prim array;
        new prim array[0] = (-d17);
        new prim array[1] = d17;
        new prim array[2] = 0.0;
        new prim array[3] = 1.0;
        1[4] = new prim array;
        new prim array[0] = d17;
        new prim array[1] = d17;
        new prim array[2] = 1.0;
        new prim array[3] = 1.0;
        2[4] = new prim array;
        new prim array[0] = d17;
        new prim array[1] = (-d17);
        new prim array[2] = 1.0;
        new prim array[3] = 0.0;
        3[4] = new prim array;
        o19 = new array;
        d20 = java/lang/Math.cos(double5);
        d22 = java/lang/Math.sin(double5);
        o24 = o19;
        i25 = o24.length;
        i26 = 0;
          L240:
        if (i26 >= i25) goto L352;
        o27 = o24[i26];
        d28 = double + o27[0] * d20 - o27[1] * d22;
        d30 = double3 + o27[0] * d22 + o27[1] * d20;
        i15.method_22912((float) d28 - this.camX, (float) double2 - this.camY, (float) d30 - this.camZ).method_22913((float) o27[2], (float) o27[3]).method_39415(i16);
        i26 += 1;
        goto L240;
          L352:
        return;
    }
    
     void cylinder(double double, double double2, double double3, double double4, double double5, Color color, Color color2, int int) {
            // stack=29 locals=29 len=68
        d14 = 6.283185307179586 / (double) int;
        i16 = 0;
          L12:
        if (i16 >= int) goto L124;
        d17 = (double) i16 * d14;
        d19 = d17 + d14;
        d21 = double + java/lang/Math.cos(d17) * double5;
        d23 = double2 + java/lang/Math.sin(d17) * double5;
        d25 = double + java/lang/Math.cos(d19) * double5;
        d27 = double2 + java/lang/Math.sin(d19) * double5;
        this.quadGradient(d21, double3, d23, d25, double3, d27, d25, double4, d27, d21, double4, d23, color, color, color2, color2);
        i16 += 1;
        goto L12;
          L124:
        return;
    }
    
    private int smoothSegments(double double, double double2, double double3, double double4, int int) {
            // stack=9 locals=12 len=21
        d10 = double4 / this.pixel(double, double2, double3);
        return (int) java/lang/Math.max((long) int, java/lang/Math.min(256, java/lang/Math.round(6.283185307179586 * d10 / 5.0)));
    }
    
    private void annulus(double double, double double2, double double3, double double4, double double5, Color color, Color color2, int int) {
            // stack=29 locals=29 len=84
        d14 = 6.283185307179586 / (double) int;
        i16 = 0;
          L12:
        if (i16 >= int) goto L144;
        d17 = (double) i16 * d14;
        d19 = d17 + d14;
        d21 = java/lang/Math.cos(d17);
        d23 = java/lang/Math.sin(d17);
        d25 = java/lang/Math.cos(d19);
        d27 = java/lang/Math.sin(d19);
        this.quadGradient(double + d21 * double4, double2, double3 + d23 * double4, double + d25 * double4, double2, double3 + d27 * double4, double + d25 * double5, double2, double3 + d27 * double5, double + d21 * double5, double2, double3 + d23 * double5, color, color, color2, color2);
        i16 += 1;
        goto L12;
          L144:
        return;
    }
    
     void disc(double double, double double2, double double3, double double4, double double5, Color color, Color color2, int int) {
            // stack=14 locals=17 len=69
        i14 = this.smoothSegments(double, double2, double3, double5, int);
        this.annulus(double, double2, double3, double4, double5, color, color2, i14);
        d15 = this.pixel(double, double2, double3) * 1.2;
        if (this.apply(color2).a() <= 0) goto L83;
        this.annulus(double, double2, double3, double5, double5 + d15, color2, color2.withAlpha(0), i14);
          L83:
        if (Double.compare(double4, d15) <= 0) goto L128;
        if (this.apply(color).a() <= 0) goto L128;
        this.annulus(double, double2, double3, double4 - d15, double4, color.withAlpha(0), color, i14);
          L128:
        return;
    }
    
     void ring(double double, double double2, double double3, double double4, Color color, int int) {
            // stack=17 locals=19 len=59
        i11 = this.smoothSegments(double, double2, double3, double4, int);
        d12 = 6.283185307179586 / (double) i11;
        i14 = 0;
          L26:
        if (i14 >= i11) goto L104;
        d15 = (double) i14 * d12;
        d17 = d15 + d12;
        this.line(double + java/lang/Math.cos(d15) * double4, double2, double3 + java/lang/Math.sin(d15) * double4, double + java/lang/Math.cos(d17) * double4, double2, double3 + java/lang/Math.sin(d17) * double4, color);
        i14 += 1;
        goto L26;
          L104:
        return;
    }
    
     class_4588 relativeQuads() {
            // stack=1 locals=1 len=3
        return this.quads();
    }
    
     int tint(int int) {
            // stack=2 locals=2 len=6
        return this.apply(dev/sober/render/Color.fromPacked(int)).packed();
    }
    
     double[] billboardBasis() {
            // stack=1 locals=1 len=3
        return this.billboardAxes();
    }
    
    private double[] billboardAxes() {
            // stack=1 locals=1 len=3
        return this.axes;
    }
    
    private void computeAxes() {
            // stack=6 locals=15 len=105
        d1 = (-this.lookZ);
        d3 = this.lookX;
        d5 = java/lang/Math.sqrt(d1 * d1 + d3 * d3);
        if (Double.compare(d5, 1e-06) >= 0) goto L39;
        d1 = 1.0;
        d3 = 0.0;
        d5 = 1.0;
          L39:
        d1 = d1 / d5;
        d3 = d3 / d5;
        d7 = (-d3) * this.lookY;
        d9 = d3 * this.lookX - d1 * this.lookZ;
        d11 = d1 * this.lookY;
        d13 = java/lang/Math.sqrt(d7 * d7 + d9 * d9 + d11 * d11);
        this.axes[0] = d1;
        this.axes[1] = 0.0;
        this.axes[2] = d3;
        this.axes[3] = d7 / d13;
        this.axes[4] = d9 / d13;
        this.axes[5] = d11 / d13;
        return;
    }
    
     void billboardGlow(double double, double double2, double double3, double double4, Color color, Color color2, int int) {
            // stack=9 locals=36 len=225
        d12 = double4 / this.pixel(double, double2, double3);
        if (Double.compare(d12, 0.4) < 0) goto L406;
        o14 = this.apply(color);
        o15 = this.apply(color2);
        if (o14.a() > 0) goto L54;
        if (o15.a() <= 0) goto L406;
          L54:
        int = (int) java/lang/Math.max(6, java/lang/Math.min((long) int, java/lang/Math.round(6.283185307179586 * d12 / 5.0)));
        o16 = this.billboardAxes();
        o17 = this.quads();
        d18 = 6.283185307179586 / (double) int;
        f20 = (float) double - this.camX;
        f21 = (float) double2 - this.camY;
        f22 = (float) double3 - this.camZ;
        i23 = 0;
          L134:
        if (i23 >= int) goto L406;
        d24 = (double) i23 * d18;
        d26 = d24 + d18;
        d28 = java/lang/Math.cos(d24) * double4;
        d30 = java/lang/Math.sin(d24) * double4;
        d32 = java/lang/Math.cos(d26) * double4;
        d34 = java/lang/Math.sin(d26) * double4;
        o17.method_22912(f20, f21, f22).method_39415(o14.packed());
        o17.method_22912(f20, f21, f22).method_39415(o14.packed());
        o17.method_22912((float) (double) f20 + o16[0] * d32 + o16[3] * d34, (float) (double) f21 + o16[1] * d32 + o16[4] * d34, (float) (double) f22 + o16[2] * d32 + o16[5] * d34).method_39415(o15.packed());
        o17.method_22912((float) (double) f20 + o16[0] * d28 + o16[3] * d30, (float) (double) f21 + o16[1] * d28 + o16[4] * d30, (float) (double) f22 + o16[2] * d28 + o16[5] * d30).method_39415(o15.packed());
        i23 += 1;
        goto L134;
          L406:
        return;
    }
    
     void billboardHalo(double double, double double2, double double3, double double4, int int, float float, int int2) {
            // stack=11 locals=38 len=499
        d12 = double4 / this.pixel(double, double2, double3);
        if (Double.compare(d12, 0.6) < 0) goto L824;
        if (Float.compare(float, 0.003000000026077032) <= 0) goto L824;
        i14 = (int) java/lang/Math.max(3, java/lang/Math.min(9, java/lang/Math.round(d12 / 5.0)));
        int2 = (int) java/lang/Math.max(8, java/lang/Math.min((long) int2, java/lang/Math.round(6.283185307179586 * d12 / 6.0)));
        o15 = this.billboardAxes();
        o16 = this.quads();
        f17 = (float) this.apply(dev/sober/render/Color.WHITE).a() / 255.0;
        f18 = (float) double - this.camX;
        f19 = (float) double2 - this.camY;
        f20 = (float) double3 - this.camZ;
        o21 = new prim array;
        i22 = 0;
          L151:
        if (i22 > i14) goto L357;
        d23 = (double) i22 / (double) i14;
        d25 = (double) float * f17 * java/lang/Math.exp(-4.0 * d23 * d23) * 1.0 - d23 * d23;
        d27 = java/lang/Math.max(0.0, 1.0 - d23 * 4.0) * 0.55;
        i29 = (int) java/lang/Math.round((double) int >> 16 & 255 + (double) 255 - int >> 16 & 255 * d27);
        i30 = (int) java/lang/Math.round((double) int >> 8 & 255 + (double) 255 - int >> 8 & 255 * d27);
        i31 = (int) java/lang/Math.round((double) int & 255 + (double) 255 - int & 255 * d27);
        o21[i22] = (int) java/lang/Math.round(java/lang/Math.max(0.0, java/lang/Math.min(1.0, d25)) * 255.0) << 24 | i29 << 16 | i30 << 8 | i31;
        i22 += 1;
        goto L151;
          L357:
        i22 = 6.283185307179586 / (double) int2;
        i24 = 0;
          L369:
        if (i24 >= i14) goto L824;
        d25 = double4 * (double) i24 / (double) i14;
        d27 = double4 * (double) i24 + 1 / (double) i14;
        i29 = 0;
          L405:
        if (i29 >= int2) goto L818;
        i30 = java/lang/Math.cos((double) i29 * i22);
        d32 = java/lang/Math.sin((double) i29 * i22);
        d34 = java/lang/Math.cos((double) i29 + 1 * i22);
        d36 = java/lang/Math.sin((double) i29 + 1 * i22);
        o16.method_22912((float) (double) f18 + o15[0] * i30 + o15[3] * d32 * d25, (float) (double) f19 + o15[1] * i30 + o15[4] * d32 * d25, (float) (double) f20 + o15[2] * i30 + o15[5] * d32 * d25).method_39415(o21[i24]);
        o16.method_22912((float) (double) f18 + o15[0] * i30 + o15[3] * d32 * d27, (float) (double) f19 + o15[1] * i30 + o15[4] * d32 * d27, (float) (double) f20 + o15[2] * i30 + o15[5] * d32 * d27).method_39415(o21[i24 + 1]);
        o16.method_22912((float) (double) f18 + o15[0] * d34 + o15[3] * d36 * d27, (float) (double) f19 + o15[1] * d34 + o15[4] * d36 * d27, (float) (double) f20 + o15[2] * d34 + o15[5] * d36 * d27).method_39415(o21[i24 + 1]);
        o16.method_22912((float) (double) f18 + o15[0] * d34 + o15[3] * d36 * d25, (float) (double) f19 + o15[1] * d34 + o15[4] * d36 * d25, (float) (double) f20 + o15[2] * d34 + o15[5] * d36 * d25).method_39415(o21[i24]);
        i29 += 1;
        goto L405;
          L818:
        i24 += 1;
        goto L369;
          L824:
        return;
    }
    
     void billboardRing(double double, double double2, double double3, double double4, Color color, int int) {
            // stack=17 locals=27 len=126
        o11 = this.billboardAxes();
        d12 = 6.283185307179586 / (double) int;
        i14 = 0;
          L18:
        if (i14 >= int) goto L196;
        d15 = (double) i14 * d12;
        d17 = d15 + d12;
        d19 = java/lang/Math.cos(d15) * double4;
        d21 = java/lang/Math.sin(d15) * double4;
        d23 = java/lang/Math.cos(d17) * double4;
        d25 = java/lang/Math.sin(d17) * double4;
        this.line(double + o11[0] * d19 + o11[3] * d21, double2 + o11[1] * d19 + o11[4] * d21, double3 + o11[2] * d19 + o11[5] * d21, double + o11[0] * d23 + o11[3] * d25, double2 + o11[1] * d23 + o11[4] * d25, double3 + o11[2] * d23 + o11[5] * d25, color);
        i14 += 1;
        goto L18;
          L196:
        return;
    }
    
     void beam(double double, double double2, double double3, double double4, double double5, Color color, double double6) {
            // stack=17 locals=18 len=176
        if (Double.compare(double4 - double3, 0.0) <= 0) goto L351;
        d14 = double3 + double4 - double3 * 0.55;
        o16 = color.withAlpha(0);
        new dev/sober/render/Color(255, 255, 255, color.a());
        o17 = new dev/sober/render/Color(255, 255, 255, color.a());
        this.cylinder(double, double2, double3, d14, double5 * 4.5, color.scaleAlpha(0.07 * double6), color.scaleAlpha(0.04 * double6), 24);
        this.cylinder(double, double2, d14, double4, double5 * 4.5, color.scaleAlpha(0.04 * double6), o16, 24);
        this.cylinder(double, double2, double3, d14, double5 * 2.2, color.scaleAlpha(0.2 * double6), color.scaleAlpha(0.12 * double6), 20);
        this.cylinder(double, double2, d14, double4, double5 * 2.2, color.scaleAlpha(0.12 * double6), o16, 20);
        this.cylinder(double, double2, double3, d14, double5, color.scaleAlpha(0.7), color.scaleAlpha(0.45), 16);
        this.cylinder(double, double2, d14, double4, double5, color.scaleAlpha(0.45), o16, 16);
        this.cylinder(double, double2, double3, d14, double5 * 0.35, o17.scaleAlpha(0.5), o17.scaleAlpha(0.25), 10);
        this.cylinder(double, double2, d14, double4, double5 * 0.35, o17.scaleAlpha(0.25), o17.withAlpha(0), 10);
        this.disc(double, double3 + 0.02, double2, 0.0, double5 * 6.0, color.scaleAlpha(0.3 * double6), o16, 32);
          L351:
        return;
    }
    
    private class_4588 quads() {
            // stack=3 locals=1 len=27
        if (this.depthTest == 0) goto L33;
        if (this.depthQuads != null) goto L28;
        this.depthQuads = this.immediate.method_73477(dev/sober/render/Render3D.DEPTH_QUADS);
          L28:
        return this.depthQuads;
          L33:
        if (this.quads != null) goto L54;
        this.quads = this.immediate.method_73477(dev/sober/render/Render3D.QUADS);
          L54:
        return this.quads;
    }
    
     void setAlpha(float float) {
            // stack=4 locals=2 len=8
        this.alpha = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float));
        return;
    }
    
    private Color apply(Color color) {
            // stack=3 locals=2 len=13
        if (Float.compare(this.alpha, 1.0f) < 0) goto L13;
        goto L22;
          L13:
          L22:
        return color.scaleAlpha((double) this.alpha);
    }
    
     void quad(double double, double double2, double double3, double double4, double double5, double double6, double double7, double double8, double double9, double double10, double double11, double double12, Color color) {
            // stack=7 locals=28 len=94
        color = this.apply(color);
        if (color.a() <= 0) goto L183;
        o26 = this.quads();
        i27 = color.packed();
        o26.method_22912((float) double - this.camX, (float) double2 - this.camY, (float) double3 - this.camZ).method_39415(i27);
        o26.method_22912((float) double4 - this.camX, (float) double5 - this.camY, (float) double6 - this.camZ).method_39415(i27);
        o26.method_22912((float) double7 - this.camX, (float) double8 - this.camY, (float) double9 - this.camZ).method_39415(i27);
        o26.method_22912((float) double10 - this.camX, (float) double11 - this.camY, (float) double12 - this.camZ).method_39415(i27);
          L183:
        return;
    }
    
     boolean inView(double double, double double2, double double3, double double4, double double5, double double6) {
            // stack=6 locals=35 len=151
        d13 = double + double4 / 2.0 - this.camX;
        d15 = double2 + double5 / 2.0 - this.camY;
        d17 = double3 + double6 / 2.0 - this.camZ;
        d19 = java/lang/Math.abs(double4 - double) / 2.0;
        d21 = java/lang/Math.abs(double5 - double2) / 2.0;
        d23 = java/lang/Math.abs(double6 - double3) / 2.0;
        d25 = java/lang/Math.sqrt(d19 * d19 + d21 * d21 + d23 * d23);
        d27 = java/lang/Math.sqrt(d13 * d13 + d15 * d15 + d17 * d17);
        if (Double.compare(d27, d25 + 1.0) > 0) goto L142;
        return 1;
          L142:
        if (Double.compare(this.viewHalfAngle, 1.5607963267948965) < 0) goto L189;
        if (Double.compare(d13 * this.lookX + d15 * this.lookY + d17 * this.lookZ, (-d25)) <= 0) goto L187;
        goto L188;
          L187:
          L188:
        return 0;
          L189:
        d29 = d13 * this.lookX + d15 * this.lookY + d17 * this.lookZ / d27;
        d31 = java/lang/Math.acos(java/lang/Math.max(-1.0, java/lang/Math.min(1.0, d29)));
        d33 = java/lang/Math.asin(java/lang/Math.min(1.0, d25 / d27));
        if (Double.compare(d31 - d33, this.viewHalfAngle) > 0) goto L265;
        goto L266;
          L265:
          L266:
        return 0;
    }
    
     void box(double double, double double2, double double3, double double4, double double5, double double6, Color color, Color color2, ShapeMode shapeMode) {
            // stack=16 locals=16 len=36
        if (this.inView(double, double2, double3, double4, double5, double6) == 0) goto L71;
        if (shapeMode.sides() == 0) goto L47;
        this.boxSides(double, double2, double3, double4, double5, double6, color.scaleAlpha(0.28));
          L47:
        if (shapeMode.lines() == 0) goto L71;
        this.boxLines(double, double2, double3, double4, double5, double6, color2);
          L71:
        return;
    }
    
     void box(class_238 class_238, Color color, Color color2, ShapeMode shapeMode) {
            // stack=16 locals=5 len=18
        this.box(class_238.field_1323, class_238.field_1322, class_238.field_1321, class_238.field_1320, class_238.field_1325, class_238.field_1324, color, color2, shapeMode);
        return;
    }
    
     void box(class_2338 class_2338, Color color, Color color2, ShapeMode shapeMode) {
            // stack=16 locals=5 len=30
        this.box((double) class_2338.method_10263(), (double) class_2338.method_10264(), (double) class_2338.method_10260(), (double) class_2338.method_10263() + 1, (double) class_2338.method_10264() + 1, (double) class_2338.method_10260() + 1, color, color2, shapeMode);
        return;
    }
    
     void boxLines(double double, double double2, double double3, double double4, double double5, double double6, Color color) {
            // stack=14 locals=14 len=115
        this.line(double, double2, double3, double4, double2, double3, color);
        this.line(double4, double2, double3, double4, double2, double6, color);
        this.line(double4, double2, double6, double, double2, double6, color);
        this.line(double, double2, double6, double, double2, double3, color);
        if (Double.compare(double5 - double2, 0.001) < 0) goto L203;
        this.line(double, double5, double3, double4, double5, double3, color);
        this.line(double4, double5, double3, double4, double5, double6, color);
        this.line(double4, double5, double6, double, double5, double6, color);
        this.line(double, double5, double6, double, double5, double3, color);
        this.line(double, double2, double3, double, double5, double3, color);
        this.line(double4, double2, double3, double4, double5, double3, color);
        this.line(double4, double2, double6, double4, double5, double6, color);
        this.line(double, double2, double6, double, double5, double6, color);
          L203:
        return;
    }
    
     void boxSides(double double, double double2, double double3, double double4, double double5, double double6, Color color) {
            // stack=26 locals=14 len=97
        this.quad(double, double2, double3, double4, double2, double3, double4, double2, double6, double, double2, double6, color);
        if (Double.compare(double5 - double2, 0.001) < 0) goto L167;
        this.quad(double, double5, double3, double, double5, double6, double4, double5, double6, double4, double5, double3, color);
        this.quad(double, double2, double3, double, double5, double3, double4, double5, double3, double4, double2, double3, color);
        this.quad(double, double2, double6, double4, double2, double6, double4, double5, double6, double, double5, double6, color);
        this.quad(double, double2, double3, double, double2, double6, double, double5, double6, double, double5, double3, color);
        this.quad(double4, double2, double3, double4, double5, double3, double4, double5, double6, double4, double2, double6, color);
          L167:
        return;
    }
    
     void tracer(double double, double double2, double double3, Color color) {
            // stack=10 locals=8 len=9
        this.tracer(double, double2, double3, color, 1.399999976158142, 1);
        return;
    }
    
     void niceBox(double double, double double2, double double3, double double4, double double5, double double6, int int, float float) {
            // stack=17 locals=26 len=124
        if (this.inView(double, double2, double3, double4, double5, double6) != 0) goto L18;
        return;
          L18:
        d15 = double + double4 / 2.0 - this.camX;
        d17 = double2 + double5 / 2.0 - this.camY;
        d19 = double3 + double6 / 2.0 - this.camZ;
        d21 = java/lang/Math.sqrt(d15 * d15 + d17 * d17 + d19 * d19);
        f23 = (float) java/lang/Math.max(0.35, 1.0 - d21 / 200.0) * float;
        o24 = dev/sober/render/Color.fromPacked(-16777216 | int);
        this.boxSides(double, double2, double3, double4, double5, double6, o24.withAlpha(java/lang/Math.round(42.0 * f23)));
        f25 = this.lineWidth;
        this.lineWidth = 4.5;
        this.boxLines(double, double2, double3, double4, double5, double6, o24.withAlpha(java/lang/Math.round(40.0 * f23)));
        this.lineWidth = 1.600000023841858;
        this.boxLines(double, double2, double3, double4, double5, double6, o24.lerp(dev/sober/render/Color.WHITE, 0.15).withAlpha(java/lang/Math.round(235.0 * f23)));
        this.lineWidth = f25;
        return;
    }
    
    static boolean tracersActive() {
            // stack=4 locals=0 len=10
        // lcmp java/lang/System.currentTimeMillis() - dev/sober/render/Render3D.lastTracer <=> 300
        if (cmp >= 0) goto L18;
        goto L19;
          L18:
          L19:
        return 0;
    }
    
     void tracer(double double, double double2, double double3, Color color, float float, boolean boolean) {
            // stack=9 locals=10 len=14
        dev/sober/render/Render3D.lastTracer = java/lang/System.currentTimeMillis();
        dev/sober/render/TracerHud.add(double, double2, double3, this.apply(color).packed(), java/lang/Math.max(1.0f, float));
        return;
    }
    
    private static /*syn*/ class_12137 lambda$static$2() {
            // stack=6 locals=0 len=8
        return com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75293(com/mojang/blaze3d/textures/AddressMode.CLAMP_TO_EDGE, com/mojang/blaze3d/textures/AddressMode.CLAMP_TO_EDGE, com/mojang/blaze3d/textures/FilterMode.LINEAR, com/mojang/blaze3d/textures/FilterMode.LINEAR, 0);
    }
    
    private static /*syn*/ class_12137 lambda$static$1() {
            // stack=6 locals=0 len=8
        return com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75293(com/mojang/blaze3d/textures/AddressMode.CLAMP_TO_EDGE, com/mojang/blaze3d/textures/AddressMode.CLAMP_TO_EDGE, com/mojang/blaze3d/textures/FilterMode.LINEAR, com/mojang/blaze3d/textures/FilterMode.LINEAR, 0);
    }
    
    private static /*syn*/ class_12137 lambda$decalLayers$0() {
            // stack=6 locals=0 len=8
        return com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75293(com/mojang/blaze3d/textures/AddressMode.CLAMP_TO_EDGE, com/mojang/blaze3d/textures/AddressMode.CLAMP_TO_EDGE, com/mojang/blaze3d/textures/FilterMode.LINEAR, com/mojang/blaze3d/textures/FilterMode.LINEAR, 0);
    }
    
    static void <clinit>() {
            // stack=7 locals=5 len=380
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        new array[0] = net/minecraft/class_10799.field_56860;
        dev/sober/render/Render3D.QUADS_PIPELINE = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sober', 'pipeline/esp_quads')).withCull(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(0).build();
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        new array[0] = net/minecraft/class_10799.field_56860;
        dev/sober/render/Render3D.DEPTH_QUADS_PIPELINE = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sober', 'pipeline/depth_quads')).withCull(0).withDepthWrite(0).build();
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        new array[0] = net/minecraft/class_10799.field_56864;
        dev/sober/render/Render3D.LOGO_PIPELINE = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sober', 'pipeline/esp_logo')).withCull(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(0).build();
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        new array[0] = net/minecraft/class_10799.field_56864;
        dev/sober/render/Render3D.DECAL_PIPELINE = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sober', 'pipeline/decal')).withCull(0).withDepthWrite(0).build();
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        new array[0] = net/minecraft/class_10799.field_56864;
        dev/sober/render/Render3D.GLOW_PIPELINE = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sober', 'pipeline/glow_add')).withCull(0).withDepthWrite(0).withBlend(com/mojang/blaze3d/pipeline/BlendFunction.LIGHTNING).build();
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        new array[0] = net/minecraft/class_10799.field_56864;
        dev/sober/render/Render3D.GLOW_XRAY_PIPELINE = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sober', 'pipeline/glow_add_xray')).withCull(0).withDepthWrite(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withBlend(com/mojang/blaze3d/pipeline/BlendFunction.LIGHTNING).build();
        /* new java/lang/String[] */
        new array[0] = 'dot';
        new array[1] = 'spark';
        new array[2] = 'ribbon';
        new array[3] = 'ring';
        new array[4] = 'puff';
        new array[5] = 'flake';
        dev/sober/render/Render3D.GLOW_KINDS = new array;
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        new array[0] = net/minecraft/class_10799.field_56864;
        dev/sober/render/Render3D.TINT_PIPELINE = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sober', 'pipeline/glow_tint')).withCull(0).withDepthWrite(0).withBlend(com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT).build();
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        new array[0] = net/minecraft/class_10799.field_56864;
        dev/sober/render/Render3D.TINT_XRAY_PIPELINE = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sober', 'pipeline/glow_tint_xray')).withCull(0).withDepthWrite(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withBlend(com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT).build();
        /* new net/minecraft/class_1921[] */
        dev/sober/render/Render3D.GLOW = new array;
        new prim array[0] = 256;
        new prim array[1] = 128;
        new prim array[2] = 64;
        new prim array[3] = 32;
        new prim array[4] = 16;
        dev/sober/render/Render3D.LOGO_SIZES = new prim array;
        new prim array[0] = 512;
        new prim array[1] = 256;
        new prim array[2] = 128;
        new prim array[3] = 64;
        new prim array[4] = 32;
        dev/sober/render/Render3D.DECAL_SIZES = new prim array;
        /* new net/minecraft/class_1921[] */
        dev/sober/render/Render3D.LOGOS = new array;
        new java/util/HashMap();
        dev/sober/render/Render3D.DECALS = new java/util/HashMap();
        i0 = 0;
          L497:
        if (i0 >= dev/sober/render/Render3D.GLOW_KINDS.length) goto L669;
        i1 = 0;
          L507:
        if (i1 >= 4) goto L663;
        o2 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(dev/sober/render/Render3D.GLOW_KINDS[i0])]);
        if (i1 & 2 == 0) goto L538;
        goto L539;
          L538:
          L539:
        i3 = 0;
        if (i1 & 1 == 0) goto L550;
        goto L551;
          L550:
          L551:
        i4 = 0;
        if (i3 == 0) goto L576;
        goto L579;
          L576:
          L579:
        if (i4 == 0) goto L590;
        goto L593;
          L590:
          L593:
        if (i4 == 0) goto L619;
        if (i3 == 0) goto L613;
        goto L632;
          L613:
        goto L632;
          L619:
        if (i3 == 0) goto L629;
        goto L632;
          L629:
          L632:
        dev/sober/render/Render3D.TINT_XRAY_PIPELINE[dev/sober/render/Render3D.TINT_PIPELINE] = net/minecraft/class_1921.method_75940(dev/sober/render/Render3D.GLOW_XRAY_PIPELINE, net/minecraft/class_12247.method_75927(dev/sober/render/Render3D.GLOW_PIPELINE).method_76560('Sampler0', o2, [lambda: get()]).method_75937().method_75938());
        i1 += 1;
        goto L507;
          L663:
        i0 += 1;
        goto L497;
          L669:
        i0 = 0;
          L671:
        if (i0 >= dev/sober/render/Render3D.LOGO_SIZES.length) goto L743;
        i1 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(dev/sober/render/Render3D.LOGO_SIZES[i0])]);
        dev/sober/render/Render3D.LOGOS[i0] = net/minecraft/class_1921.method_75940([lambda: makeConcatWithConstants(dev/sober/render/Render3D.LOGO_SIZES[i0])], net/minecraft/class_12247.method_75927(dev/sober/render/Render3D.LOGO_PIPELINE).method_76560('Sampler0', i1, [lambda: get()]).method_75937().method_75938());
        i0 += 1;
        goto L671;
          L743:
        dev/sober/render/Render3D.DEPTH_QUADS = net/minecraft/class_1921.method_75940('sober_depth_quads', net/minecraft/class_12247.method_75927(dev/sober/render/Render3D.DEPTH_QUADS_PIPELINE).method_75938());
        dev/sober/render/Render3D.QUADS = net/minecraft/class_1921.method_75940('sober_quads', net/minecraft/class_12247.method_75927(dev/sober/render/Render3D.QUADS_PIPELINE).method_75937().method_75938());
        dev/sober/render/Render3D.LINE_QUADS = net/minecraft/class_1921.method_75940('sober_line_quads', net/minecraft/class_12247.method_75927(dev/sober/render/Render3D.QUADS_PIPELINE).method_75937().method_75938());
        dev/sober/render/Render3D.DEPTH_LINE_QUADS = net/minecraft/class_1921.method_75940('sober_depth_line_quads', net/minecraft/class_12247.method_75927(dev/sober/render/Render3D.DEPTH_QUADS_PIPELINE).method_75930(net/minecraft/class_12245.field_63976).method_75937().method_75938());
        return;
    }
}
