// === dusk/wave/v   (dusk/wave/v.class)
final class v extends java/lang/Object {
    private static final int ABOVE;
    private static final int BELOW;
    private static final long KEEP_NANOS;
    private static final float NONE;
    private final Long2FloatOpenHashMap known;
    private final class_2338$class_2339 pos;
    private long since;
    
     void <init>() {
            // stack=3 locals=1 len=17
        super();
        new it/unimi/dsi/fastutil/longs/Long2FloatOpenHashMap();
        this.known = new it/unimi/dsi/fastutil/longs/Long2FloatOpenHashMap();
        new net/minecraft/class_2338$class_2339();
        this.pos = new net/minecraft/class_2338$class_2339();
        this.known.defaultReturnValue(-3.4028234663852886e+38);
        return;
    }
    
     void clear() {
            // stack=1 locals=1 len=4
        this.known.clear();
        return;
    }
    
     void tick(long long) {
            // stack=4 locals=3 len=14
        // lcmp long - this.since <=> 400000000
        if (cmp <= 0) goto L25;
        this.since = long;
        this.known.clear();
          L25:
        return;
    }
    
     float top(class_1922 class_1922, int int, int int2, double double) {
            // stack=5 locals=11 len=48
        i6 = net/minecraft/class_3532.method_15357(double);
        l7 = (long) int & 4194303 << 42 | (long) int2 & 4194303 << 20 | (long) i6 & 1048575;
        f9 = this.known.get(l7);
        if (Float.compare(f9, -3.4028234663852886e+38) == 0) goto L55;
        return f9;
          L55:
        f10 = this.scan(class_1922, int, int2, i6);
        this.known.put(l7, f10);
        return f10;
    }
    
    private float scan(class_1922 class_1922, int int, int int2, int int3) {
            // stack=5 locals=10 len=84
        i5 = 0;
        i6 = int3 + 2;
          L9:
        if (i6 < int3 - 3) goto L177;
        o7 = class_1922.method_8320(this.pos.method_10103(int, i6, int2));
        if (o7.method_26215() == 0) goto L51;
        i5 = 1;
        goto L171;
          L51:
        if (o7.method_26227().method_15769() != 0) goto L65;
        return nan;
          L65:
        o8 = o7.method_26218(class_1922, this.pos);
        if (o8.method_1110() != 0) goto L114;
        if (o7.method_26225() == 0) goto L114;
        if (net/minecraft/class_2248.method_9501(o8.method_20538(net/minecraft/class_2350.field_11036), net/minecraft/class_2350.field_11036) == 0) goto L114;
        goto L115;
          L114:
          L115:
        i9 = 0;
        if (i9 == 0) goto L146;
        if (i5 == 0) goto L143;
        goto L145;
          L143:
          L145:
        return nan;
          L146:
        if (o7.method_26220(class_1922, this.pos).method_1110() == 0) goto L168;
        i5 = 1;
        goto L171;
          L168:
        return nan;
          L171:
        i6 += 255;
        goto L9;
          L177:
        return nan;
    }
    
    static void <clinit>() {
            // stack=0 locals=0 len=1
        return;
    }
}
