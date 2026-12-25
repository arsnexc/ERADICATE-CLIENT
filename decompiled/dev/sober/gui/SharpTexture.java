// === dev/sober/gui/SharpTexture   (dev/sober/gui/SharpTexture.class)
final class SharpTexture extends java/lang/Object {
    private static final float STEP;
    private final class_2960 source;
    private final String key;
    private final Map levels;
    private final Map sizes;
    private class_1011 image;
    private boolean failed;
    
     void <init>(String s) {
            // stack=4 locals=2 len=27
        super();
        new java/util/HashMap();
        this.levels = new java/util/HashMap();
        new java/util/HashMap();
        this.sizes = new java/util/HashMap();
        this.source = net/minecraft/class_2960.method_60655('sober', s);
        this.key = s.replace(47, 95).replace('.png', '');
        return;
    }
    
    private boolean load() {
            // stack=4 locals=4 len=52
        if (this.image == null) goto L9;
        return 1;
          L9:
        if (this.failed == 0) goto L18;
        return 0;
          L18:
        o1 = net/minecraft/class_310.method_1551().method_1478().open(this.source);
        this.image = net/minecraft/class_1011.method_4309(o1);
        i2 = 1;
        if (o1 == null) goto L52;
        o1.close();
          L52:
        return i2;
        i2 = <stack-empty>;
        if (o1 == null) goto L72;
        o1.close();
        goto L72;
        o3 = <stack-empty>;
        i2.addSuppressed(o3);
          L72:
        throw i2;
        o1 = <stack-empty>;
        this.failed = 1;
        dev/sober/SoberClient.LOG.error('Could not load {}', this.source, o1);
        return 0;
    }
    
     float aspect() {
            // stack=2 locals=1 len=15
        if (this.load() == 0) goto L27;
        goto L28;
          L27:
          L28:
        return 1.0f;
    }
    
     void draw(class_332 class_332, float float, float float2, float float3, float float4, int int) {
            // stack=8 locals=7 len=10
        this.draw(class_332, float, float2, float3, float4, float3, int);
        return;
    }
    
     void draw(class_332 class_332, float float, float float2, float float3, float float4, float float5, int int) {
            // stack=14 locals=14 len=141
        if (int >>> 24 == 0) goto L265;
        if (Float.compare(float3, 0.0f) <= 0) goto L265;
        if (Float.compare(float4, 0.0f) <= 0) goto L265;
        if (this.load() == 0) goto L265;
        o8 = class_332.method_51448();
        f9 = (float) java/lang/Math.sqrt((double) o8.m00() * o8.m00() + o8.m01() * o8.m01());
        f10 = float5 * f9 * (float) net/minecraft/class_310.method_1551().method_22683().method_4495();
        if (Float.compare(f10, (float) this.image.method_4307()) < 0) goto L101;
        goto L131;
          L101:
          L131:
        i11 = java/lang/Math.max(0, (int) java/lang/Math.floor(java/lang/Math.log((double) f10 / (float) this.image.method_4307()) / java/lang/Math.log(0.8399999737739563)));
        o12 = ((net/minecraft/class_2960) this.levels.get(java/lang/Integer.valueOf(i11)));
        if (o12 != null) goto L165;
        o12 = this.create(i11);
          L165:
        o13 = (([I) this.sizes.get(java/lang/Integer.valueOf(i11)));
        o8.pushMatrix();
        o8.translate(float, float2);
        o8.scale(float3 / (float) o13[0], float4 / (float) o13[1]);
        class_332.method_25293(net/minecraft/class_10799.field_56883, o12, 0, 0, 0.0f, 0.0f, o13[0], o13[1], o13[0], o13[1], o13[0], o13[1], int);
        o8.popMatrix();
          L265:
        return;
    }
    
    private class_2960 create(int int) {
            // stack=6 locals=6 len=95
        i2 = java/lang/Math.max(1, java/lang/Math.round((float) this.image.method_4307() * (float) java/lang/Math.pow(0.8399999737739563, (double) int)));
        i3 = java/lang/Math.max(1, java/lang/Math.round((float) this.image.method_4323() * (float) java/lang/Math.pow(0.8399999737739563, (double) int)));
        if (int != 0) goto L108;
        new net/minecraft/class_1011(this.image.method_4307(), this.image.method_4323(), 0);
        o4 = new net/minecraft/class_1011(this.image.method_4307(), this.image.method_4323(), 0);
        o4.method_4317(this.image);
        i2 = this.image.method_4307();
        i3 = this.image.method_4323();
        goto L119;
          L108:
        o4 = dev/sober/gui/SharpTexture.downscale(this.image, i2, i3);
          L119:
        o5 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(this.key, int)]);
        dev/sober/gui/Smooth.register(o5, o4);
        this.levels.put(java/lang/Integer.valueOf(int), o5);
        new prim array[0] = i2;
        new prim array[1] = i3;
        java/lang/Integer.valueOf(int).put(2, new prim array);
        return o5;
    }
    
    static class_1011 downscale(class_1011 class_1011, int int, int int2) {
            // stack=8 locals=31 len=229
        i3 = class_1011.method_4307();
        i4 = class_1011.method_4323();
        f5 = (float) i3 / (float) int;
        f6 = (float) i4 / (float) int2;
        new net/minecraft/class_1011(int, int2, 0);
        o7 = new net/minecraft/class_1011(int, int2, 0);
        i8 = 0;
          L41:
        if (i8 >= int2) goto L401;
        f9 = (float) i8 * f6;
        f10 = f9 + f6;
        i11 = 0;
          L65:
        if (i11 >= int) goto L395;
        f12 = (float) i11 * f5;
        f13 = f12 + f5;
        d14 = 0.0;
        d16 = 0.0;
        d18 = 0.0;
        d20 = 0.0;
        d22 = 0.0;
        i24 = (int) f9;
          L106:
        if (i24 >= java/lang/Math.min(i4, (int) java/lang/Math.ceil((double) f10))) goto L293;
        f25 = java/lang/Math.min(f10, (float) i24 + 1) - java/lang/Math.max(f9, (float) i24);
        i26 = (int) f12;
          L149:
        if (i26 >= java/lang/Math.min(i3, (int) java/lang/Math.ceil((double) f13))) goto L287;
        f27 = f25 * java/lang/Math.min(f13, (float) i26 + 1) - java/lang/Math.max(f12, (float) i26);
        i28 = class_1011.method_61940(i26, i24);
        d29 = (double) i28 >>> 24 / 255.0 * (double) f27;
        d14 = d14 + d29;
        d16 = d16 + (double) i28 >> 16 & 255 * d29;
        d18 = d18 + (double) i28 >> 8 & 255 * d29;
        d20 = d20 + (double) i28 & 255 * d29;
        d22 = d22 + (double) f27;
        i26 += 1;
        goto L149;
          L287:
        i24 += 1;
        goto L106;
          L293:
        if (Double.compare(d14, 0.0) <= 0) goto L379;
        if (Double.compare(d22, 0.0) <= 0) goto L379;
        i24 = (int) java/lang/Math.round(java/lang/Math.min(1.0, d14 / d22) * 255.0);
        o7.method_61941(i11, i8, i24 << 24 | (int) java/lang/Math.round(d16 / d14) << 16 | (int) java/lang/Math.round(d18 / d14) << 8 | (int) java/lang/Math.round(d20 / d14));
        goto L389;
          L379:
        o7.method_61941(i11, i8, 0);
          L389:
        i11 += 1;
        goto L65;
          L395:
        i8 += 1;
        goto L41;
          L401:
        return o7;
    }
}
