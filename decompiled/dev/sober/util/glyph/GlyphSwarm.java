// === dev/sober/util/glyph/GlyphSwarm   (dev/sober/util/glyph/GlyphSwarm.class)
final class GlyphSwarm extends java/lang/Object {
    static final byte ANKH;
    static final byte SCARAB;
    static final byte GRAIN;
    static final byte SPARK;
    static final int WORST_QUADS;
    private static final double CULL_DISTANCE_SQR;
    private static final double DETAIL_DISTANCE_SQR;
    private static final float HALO_SCALE;
    private static final float HALO_ALPHA;
    private final int capacity;
    private final double[] x;
    private final double[] y;
    private final double[] z;
    private final float[] vx;
    private final float[] vy;
    private final float[] vz;
    private final float[] age;
    private final float[] life;
    private final float[] size;
    private final float[] rot;
    private final float[] spin;
    private final float[] seed;
    private final byte[] kind;
    private final int[] color;
    private int count;
    
     void <init>(int int) {
            // stack=2 locals=2 len=62
        super();
        this.capacity = int;
        int.x = new prim array;
        int.y = new prim array;
        int.z = new prim array;
        int.vx = new prim array;
        int.vy = new prim array;
        int.vz = new prim array;
        int.age = new prim array;
        int.life = new prim array;
        int.size = new prim array;
        int.rot = new prim array;
        int.spin = new prim array;
        int.seed = new prim array;
        int.kind = new prim array;
        int.color = new prim array;
        return;
    }
    
     int count() {
            // stack=1 locals=1 len=3
        return this.count;
    }
    
     void clear() {
            // stack=2 locals=1 len=4
        this.count = 0;
        return;
    }
    
     void spawn(byte byte, double double, double double2, double double3, float float, float float2, float float3, float float4, float float5, float float6, float float7, float float8, int int, int int2) {
            // stack=4 locals=20 len=96
        i18 = java/lang/Math.min(this.capacity, java/lang/Math.max(1, int2));
        if (this.count >= i18) goto L40;
        this.count.count = this.count + 1;
        i19 = this;
        goto L46;
          L40:
        i19 = this.oldest();
          L46:
        this.x[i19] = double;
        this.y[i19] = double2;
        this.z[i19] = double3;
        this.vx[i19] = float;
        this.vy[i19] = float2;
        this.vz[i19] = float3;
        this.age[i19] = 0.0f;
        this.life[i19] = java/lang/Math.max(0.05000000074505806, float4);
        this.size[i19] = float5;
        this.rot[i19] = float6;
        this.spin[i19] = float7;
        this.seed[i19] = float8;
        this.kind[i19] = byte;
        this.color[i19] = int;
        return;
    }
    
     void trim(int int) {
            // stack=3 locals=2 len=12
          L0:
        if (this.count <= java/lang/Math.max(0, int)) goto L23;
        this.remove(this.oldest());
        goto L0;
          L23:
        return;
    }
    
     void step(float float) {
            // stack=6 locals=10 len=273
        if (Float.compare(float, 0.0f) <= 0) goto L445;
        i2 = this.count - 1;
          L13:
        if (i2 < 0) goto L445;
        f3 = this.age[i2] + float;
        if (Float.compare(f3, this.life[i2]) < 0) goto L45;
        this.remove(i2);
        goto L439;
          L45:
        this.age[i2] = f3;
        switch (this.kind[i2]) {
          // (switch bodies unparsed)
        }
          L84:
        f4 = 1.600000023841858;
        f5 = 0.699999988079071;
        this.vx[i2] = this.vx[i2] + net/minecraft/class_3532.method_15374((double) f3 * 2.299999952316284 + this.seed[i2] * 6.0) * 0.3499999940395355 * float;
        this.vz[i2] = this.vz[i2] + net/minecraft/class_3532.method_15362((double) f3 * 1.899999976158142 + this.seed[i2] * 6.0) * 0.3499999940395355 * float;
        goto L290;
          L167:
        f4 = 0.800000011920929;
        f5 = -1.100000023841858;
        if (Float.compare(this.seed[i2], 0.5) <= 0) goto L192;
        goto L194;
          L192:
          L194:
        f6 = -1.7999999523162842 * float;
        f7 = net/minecraft/class_3532.method_15362((double) f6);
        f8 = net/minecraft/class_3532.method_15374((double) f6);
        f9 = this.vx[i2] * f7 - this.vz[i2] * f8;
        this.vz[i2] = this.vx[i2] * f8 + this.vz[i2] * f7;
        this.vx[i2] = f9;
        goto L290;
          L271:
        f4 = 0.8999999761581421;
        f5 = -6.5;
        goto L290;
          L282:
        f4 = 3.4000000953674316;
        f5 = -1.600000023841858;
          L290:
        f6 = java/lang/Math.max(0.0f, 1.0f - f4 * float);
        this.vx[i2] = this.vx[i2] * f6;
        this.vy[i2] = this.vy[i2] * f6 + f5 * float;
        this.vz[i2] = this.vz[i2] * f6;
        this.x[i2] = this.x[i2] + (double) this.vx[i2] * float;
        this.y[i2] = this.y[i2] + (double) this.vy[i2] * float;
        this.z[i2] = this.z[i2] + (double) this.vz[i2] * float;
        this.rot[i2] = this.rot[i2] + this.spin[i2] * float;
          L439:
        i2 += 255;
        goto L13;
          L445:
        return;
    }
    
     void draw(GlyphCanvas glyphCanvas, float float, boolean boolean) {
            // stack=5 locals=4 len=7
        this.draw(glyphCanvas, float, boolean, null);
        return;
    }
    
     void draw(GlyphCanvas glyphCanvas, float float, boolean boolean, class_4604 class_4604) {
            // stack=17 locals=22 len=254
        i5 = 0;
          L3:
        if (i5 >= this.count) goto L505;
        d6 = this.x[i5];
        d8 = this.y[i5];
        d10 = this.z[i5];
        if (Double.compare(glyphCanvas.depth(d6, d8, d10), 0.05) < 0) goto L499;
        d12 = glyphCanvas.distanceSqr(d6, d8, d10);
        if (Double.compare(d12, 9216.0) > 0) goto L499;
        f14 = this.age[i5] / this.life[i5];
        f15 = java/lang/Math.min(1.0f, f14 * 9.0) * 1.0f - f14 * f14;
        f16 = this.size[i5];
        f17 = 1.0f;
        switch (this.kind[i5]) {
          // (switch bodies unparsed)
        }
          L160:
        o18 = dev/sober/util/glyph/GlyphShapes.ANKH;
        f16 = f16 * dev/sober/util/glyph/GlyphSwarm.bloom(java/lang/Math.min(1.0f, f14 * 5.0)) * 1.0f - 0.3499999940395355 * f14;
        goto L298;
          L193:
        o18 = dev/sober/util/glyph/GlyphShapes.SCARAB;
        f17 = 0.7200000286102295 + 0.2800000011920929 * java/lang/Math.abs(net/minecraft/class_3532.method_15374((double) this.age[i5] * 15.0 + this.seed[i5] * 9.0));
        goto L298;
          L237:
        o18 = dev/sober/util/glyph/GlyphShapes.GRAIN;
        goto L298;
          L245:
        o18 = dev/sober/util/glyph/GlyphShapes.SPARK;
        f16 = f16 * 1.0f - 0.6000000238418579 * f14;
        f15 = f15 * 0.75 + 0.25 * net/minecraft/class_3532.method_15374((double) this.age[i5] * 23.0 + this.seed[i5] * 12.0);
          L298:
        f19 = f15 * float;
        if (Float.compare(f19, 0.012000000104308128) < 0) goto L499;
        if (class_4604 == null) goto L385;
        if (boolean == 0) goto L331;
        goto L333;
          L331:
          L333:
        d20 = (double) 2.299999952316284 * 1.5;
        new net/minecraft/class_238(d6 - d20, d8 - d20, d10 - d20, d6 + d20, d8 + d20, d10 + d20);
        if (class_4604.method_23093(new net/minecraft/class_238(d6 - d20, d8 - d20, d10 - d20, d6 + d20, d8 + d20, d10 + d20)) != 0) goto L385;
        goto L499;
          L385:
        d20 = this.color[i5];
        if (Double.compare(d12, 484.0) >= 0) goto L407;
        goto L408;
          L407:
          L408:
        i21 = 0;
        if (boolean == 0) goto L448;
        if (i21 == 0) goto L448;
        glyphCanvas.sprite(dev/sober/util/glyph/GlyphShapes.OCTAGON, d6, d8, d10, f16 * 2.299999952316284, 0.0f, dev/sober/util/glyph/GlyphTint.alpha(d20, f19 * 0.17000000178813934));
          L448:
        if (i21 != 0) goto L466;
        if (o18 == dev/sober/util/glyph/GlyphShapes.GRAIN) goto L466;
        o18 = dev/sober/util/glyph/GlyphShapes.DIAMOND;
          L466:
        glyphCanvas.sprite(o18, d6, d8, d10, f16 * f17, f16, this.rot[i5], dev/sober/util/glyph/GlyphTint.alpha(d20, f19));
          L499:
        i5 += 1;
        goto L3;
          L505:
        return;
    }
    
    private static float bloom(float float) {
            // stack=3 locals=2 len=20
        f1 = float - 1.0f;
        return 1.0f + 2.200000047683716 * f1 * f1 * f1 + 1.2000000476837158 * f1 * f1;
    }
    
    private int oldest() {
            // stack=3 locals=5 len=32
        i1 = 0;
        f2 = -1.0;
        i3 = 0;
          L8:
        if (i3 >= this.count) goto L49;
        f4 = this.age[i3] / this.life[i3];
        if (Float.compare(f4, f2) <= 0) goto L43;
        f2 = f4;
        i1 = i3;
          L43:
        i3 += 1;
        goto L8;
          L49:
        return i1;
    }
    
    private void remove(int int) {
            // stack=4 locals=3 len=124
        this.count - 1.count = this.count - 1;
        i2 = this;
        if (int == i2) goto L185;
        this.x[int] = this.x[i2];
        this.y[int] = this.y[i2];
        this.z[int] = this.z[i2];
        this.vx[int] = this.vx[i2];
        this.vy[int] = this.vy[i2];
        this.vz[int] = this.vz[i2];
        this.age[int] = this.age[i2];
        this.life[int] = this.life[i2];
        this.size[int] = this.size[i2];
        this.rot[int] = this.rot[i2];
        this.spin[int] = this.spin[i2];
        this.seed[int] = this.seed[i2];
        this.kind[int] = this.kind[i2];
        this.color[int] = this.color[i2];
          L185:
        return;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        dev/sober/util/glyph/GlyphSwarm.WORST_QUADS = java/lang/Math.max(java/lang/Math.max(dev/sober/util/glyph/GlyphShapes.ANKH.length, dev/sober/util/glyph/GlyphShapes.SCARAB.length), java/lang/Math.max(dev/sober/util/glyph/GlyphShapes.SPARK.length, java/lang/Math.max(dev/sober/util/glyph/GlyphShapes.GRAIN.length, dev/sober/util/glyph/GlyphShapes.DIAMOND.length))) + dev/sober/util/glyph/GlyphShapes.OCTAGON.length / 8;
        return;
    }
}
