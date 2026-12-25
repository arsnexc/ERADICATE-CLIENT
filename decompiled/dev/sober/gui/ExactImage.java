// === dev/sober/gui/ExactImage   (dev/sober/gui/ExactImage.class)
final class ExactImage extends java/lang/Object {
    private final class_2960 source;
    private final String key;
    private class_1011 image;
    private boolean failed;
    private class_2960 current;
    private int shownW;
    private int texW;
    private int texH;
    private static int instances;
    
     void <init>(String s) {
            // stack=5 locals=2 len=23
        super();
        this.source = net/minecraft/class_2960.method_60655('sober', s);
        dev/sober/gui/ExactImage.instances = dev/sober/gui/ExactImage.instances + 1;
        this.key = [lambda: makeConcatWithConstants(s.replace(47, 95).replace('.png', ''), dev/sober/gui/ExactImage.instances)];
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
    
     void draw(class_332 class_332, float float, float float2, float float3, int int) {
            // stack=14 locals=15 len=136
        if (int >>> 24 == 0) goto L268;
        if (Float.compare(float3, 0.0f) <= 0) goto L268;
        if (this.load() == 0) goto L268;
        o6 = class_332.method_51448();
        o7 = net/minecraft/class_310.method_1551().method_22683();
        f8 = (float) o7.method_4506() / (float) java/lang/Math.max(1, o7.method_4502());
        f9 = (float) java/lang/Math.sqrt((double) o6.m00() * o6.m00() + o6.m01() * o6.m01());
        i10 = java/lang/Math.max(1, java/lang/Math.round(float3 * f9 * f8));
        i11 = java/lang/Math.max(1, java/lang/Math.round((float) i10 * this.image.method_4323() / (float) this.image.method_4307()));
        if (this.current == null) goto L147;
        if (i10 == this.shownW) goto L155;
          L147:
        this.rebuild(i10, i11);
          L155:
        new org/joml/Vector2f();
        o12 = o6.transformPosition(float, float2, new org/joml/Vector2f());
        i13 = java/lang/Math.round(o12.x * f8);
        i14 = java/lang/Math.round(o12.y * f8);
        o6.pushMatrix();
        o6.identity();
        o6.scale(1.0f / f8, 1.0f / f8);
        class_332.method_25293(net/minecraft/class_10799.field_56883, this.current, i13, i14, 0.0f, 0.0f, i10, i11, this.texW, this.texH, this.texW, this.texH, int);
        o6.popMatrix();
          L268:
        return;
    }
    
    private void rebuild(int int, int int2) {
            // stack=5 locals=4 len=59
        if (int < this.image.method_4307()) goto L45;
        new net/minecraft/class_1011(this.image.method_4307(), this.image.method_4323(), 0);
        o3 = new net/minecraft/class_1011(this.image.method_4307(), this.image.method_4323(), 0);
        o3.method_4317(this.image);
        goto L55;
          L45:
        o3 = dev/sober/gui/SharpTexture.downscale(this.image, int, int2);
          L55:
        if (this.current == null) goto L75;
        net/minecraft/class_310.method_1551().method_1531().method_4615(this.current);
          L75:
        this.current = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(this.key, int)]);
        dev/sober/gui/Smooth.register(this.current, o3);
        this.shownW = int;
        this.texW = o3.method_4307();
        this.texH = o3.method_4323();
        return;
    }
}
