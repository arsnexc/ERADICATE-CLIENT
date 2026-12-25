// === dusk/air/u$o   (dusk/air/u$o.class)
final class u$o extends java/lang/Object {
    private static final int CACHE;
    private final long[] keys;
    private final float[] heights;
    private final float[] expires;
    private final class_2338$class_2339 pos;
    
    private void <init>() {
            // stack=3 locals=1 len=20
        super();
        8192.keys = new prim array;
        8192.heights = new prim array;
        8192.expires = new prim array;
        new net/minecraft/class_2338$class_2339();
        this.pos = new net/minecraft/class_2338$class_2339();
        return;
    }
    
     void clear() {
            // stack=3 locals=1 len=9
        java/util/Arrays.fill(this.keys, -9223372036854775808);
        java/util/Arrays.fill(this.expires, 0.0f);
        return;
    }
    
     float height(class_638 class_638, double double, double double2, float float) {
            // stack=6 locals=12 len=52
        i7 = net/minecraft/class_3532.method_15357(double);
        i8 = net/minecraft/class_3532.method_15357(double2);
        l9 = (long) i7 << 32 ^ (long) i8 & 4294967295;
        i11 = i7 * 73428767 ^ i8 * 912931 & 8191;
        // lcmp this.keys[i11] <=> l9
        if (cmp != 0) goto L80;
        if (Float.compare(float, this.expires[i11]) >= 0) goto L80;
        return this.heights[i11];
          L80:
        return this.read(class_638, i7, i8, float);
    }
    
     float read(class_638 class_638, int int, int int2, float float) {
            // stack=6 locals=9 len=68
        l5 = (long) int << 32 ^ (long) int2 & 4294967295;
        i7 = int * 73428767 ^ int2 * 912931 & 8191;
        this.pos.method_10103(int, net/minecraft/class_3532.method_15357(dusk/air/u.camY), int2);
        if (class_638.method_22340(this.pos) == 0) goto L69;
        goto L71;
          L69:
          L71:
        f8 = nan;
        this.keys[i7] = l5;
        this.heights[i7] = f8;
        this.expires[i7] = float + 0.3499999940395355 + (float) i7 % 13 * 0.01899999938905239;
        return f8;
    }
    
     float exact(class_638 class_638, double double, float float, double double2) {
            // stack=5 locals=21 len=117
        i7 = net/minecraft/class_3532.method_15357(double);
        i8 = net/minecraft/class_3532.method_15357(double2);
        i9 = net/minecraft/class_3532.method_15375(float) - 1;
        i10 = 0;
          L25:
        if (i10 >= 3) goto L244;
        this.pos.method_10103(i7, i9, i8);
        o11 = class_638.method_8320(this.pos);
        o12 = o11.method_26227();
        if (o12.method_15769() == 0) goto L75;
        goto L89;
          L75:
          L89:
        f13 = (float) i9 + o12.method_15763(class_638, this.pos);
        o14 = o11.method_26218(class_638, this.pos);
        if (o14.method_1110() != 0) goto L224;
        d15 = double - (double) i7;
        d17 = double2 - (double) i8;
        o19 = o14.method_1090().iterator();
          L138:
        if (o19.hasNext() == 0) goto L224;
        o20 = ((net/minecraft/class_238) o19.next());
        if (Double.compare(d15, o20.field_1323) < 0) goto L221;
        if (Double.compare(d15, o20.field_1320) > 0) goto L221;
        if (Double.compare(d17, o20.field_1321) < 0) goto L221;
        if (Double.compare(d17, o20.field_1324) > 0) goto L221;
        f13 = java/lang/Math.max(f13, (float) (double) i9 + o20.field_1325);
          L221:
        goto L138;
          L224:
        if (java/lang/Float.isFinite(f13) == 0) goto L235;
        return f13;
          L235:
        i10 += 1;
        i9 += 255;
        goto L25;
          L244:
        return float - 1.0f;
    }
    
    static void <clinit>() {
            // stack=0 locals=0 len=1
        return;
    }
}
