// === dusk/air/l   (dusk/air/l.class)
final class l extends java/lang/Object {
    static final int SIZE;
    private static final int SLOTS;
    private static final int REACH;
    private static final int SLOT_BYTES;
    private static final int BIAS;
    private static final float READS_PER_SECOND;
    private static final float NEAR_PER_SECOND;
    private static final int FILL_PER_FRAME;
    private static final int KNOWN;
    private static final int WATER;
    private static final int LEAVES;
    private static final int OTHER_FLUID;
    private final long[] held;
    private final byte[][] texels;
    private final int[] visits;
    private final long[] heights;
    private final boolean[] dirty;
    private final int[] queue;
    private int queued;
    private final byte[] scratch;
    private int[] spiral;
    private int spiralReach;
    private int cursor;
    private float reads;
    private float nearReads;
    private int lastChunkX;
    private int lastChunkZ;
    private int knownColumns;
    private GpuTexture texture;
    private GpuTextureView view;
    private ByteBuffer upload;
    
     void <init>() {
            // stack=3 locals=1 len=42
        super();
        4096.held = new prim array;
        /* new [B[] */
        4096.texels = new array;
        4096.visits = new prim array;
        4096.heights = new prim array;
        4096.dirty = new prim array;
        4096.queue = new prim array;
        1024.scratch = new prim array;
        0.spiral = new prim array;
        this.spiralReach = 1;
        java/util/Arrays.fill(this.held, -9223372036854775808);
        return;
    }
    
     GpuTextureView view() {
            // stack=1 locals=1 len=3
        return this.view;
    }
    
     int knownColumns() {
            // stack=1 locals=1 len=3
        return this.knownColumns;
    }
    
     void clear() {
            // stack=3 locals=1 len=37
        java/util/Arrays.fill(this.held, -9223372036854775808);
        java/util/Arrays.fill(this.visits, 0);
        java/util/Arrays.fill(this.dirty, 0);
        this.queued = 0;
        this.cursor = 0;
        this.knownColumns = 0;
        if (this.texture == null) goto L72;
        this.texture.close();
        this.view.close();
        this.texture = null;
        this.view = null;
          L72:
        return;
    }
    
     void scan(class_638 class_638, int int, int int2, int int3, float float) {
            // stack=5 locals=10 len=146
        i6 = java/lang/Math.min(int3 + 1, 31);
        if (i6 == this.spiralReach) goto L26;
        this.spiral(i6);
          L26:
        if (java/lang/Math.abs(int - this.lastChunkX) > 2) goto L52;
        if (java/lang/Math.abs(int2 - this.lastChunkZ) <= 2) goto L57;
          L52:
        this.cursor = 0;
          L57:
        this.lastChunkX = int;
        this.lastChunkZ = int2;
        this.nearReads = java/lang/Math.min(this.nearReads + float * 15.0, 1.0f);
        if (Float.compare(this.nearReads, 1.0f) < 0) goto L142;
        this.nearReads = 0.0f;
        i7 = 1;
          L102:
        if (i7 > 1) goto L142;
        i8 = 1;
          L111:
        if (i8 > 1) goto L136;
        this.read(class_638, int + i8, int2 + i7);
        i8 += 1;
        goto L111;
          L136:
        i7 += 1;
        goto L102;
          L142:
        if (this.knownColumns >= 20736) goto L160;
        i7 = 160;
        goto L198;
          L160:
        this.reads = java/lang/Math.min(this.reads + float * 2400.0, 160.0);
        i7 = (int) this.reads;
        this.reads = this.reads - (float) i7;
          L198:
        i8 = 0;
          L201:
        if (i8 >= i7) goto L267;
        if (this.spiral.length <= 0) goto L267;
        i9 = this.spiral[this.cursor];
        this.cursor = this.cursor + 1 % this.spiral.length;
        this.read(class_638, int + (short) i9 >> 16, int2 + (short) i9);
        i8 += 1;
        goto L201;
          L267:
        return;
    }
    
     void upload(GpuDevice gpuDevice, CommandEncoder commandEncoder) {
            // stack=10 locals=6 len=149
        if (this.texture != null) goto L156;
        this.texture = gpuDevice.createTexture([lambda: get()], 13, com/mojang/blaze3d/textures/TextureFormat.RGBA8, 1024, 1024, 1, 1);
        this.view = gpuDevice.createTextureView(this.texture);
        commandEncoder.clearColorTexture(this.texture, 0);
        if (this.upload != null) goto L77;
        goto L81;
          L77:
          L81:
        org/lwjgl/system/MemoryUtil.memAlloc(1024).upload = this.upload;
        this.queued = 0;
        i3 = 0;
          L91:
        if (i3 >= this.held.length) goto L156;
        // lcmp this.held[i3] <=> -9223372036854775808
        if (cmp == 0) goto L122;
        goto L123;
          L122:
          L123:
        i3[1] = 0;
        if (this.dirty[i3] == 0) goto L150;
        this.queued.queued = this.queued + 1;
        this.queue[this] = i3;
          L150:
        i3 += 1;
        goto L91;
          L156:
        i3 = 0;
          L158:
        if (i3 >= this.queued) goto L289;
        i4 = this.queue[i3];
        this.dirty[i4] = 0;
        o5 = this.upload.clear();
        // lcmp this.held[i4] <=> -9223372036854775808
        if (cmp == 0) goto L215;
        if (this.texels[i4] != null) goto L230;
          L215:
        org/lwjgl/system/MemoryUtil.memSet(org/lwjgl/system/MemoryUtil.memAddress0(o5), 0, 1024);
        goto L246;
          L230:
        o5.put(this.texels[i4]).flip();
          L246:
        commandEncoder.writeToTexture(this.texture, o5, net/minecraft/class_1011$class_1012.field_4997, 0, 0, i4 % 64 * 16, i4 / 64 * 16, 16, 16);
        i3 += 1;
        goto L158;
          L289:
        this.queued = 0;
        return;
    }
    
     void close() {
            // stack=2 locals=1 len=12
        this.clear();
        if (this.upload == null) goto L23;
        org/lwjgl/system/MemoryUtil.memFree(this.upload);
        this.upload = null;
          L23:
        return;
    }
    
    private void read(class_638 class_638, int int, int int2) {
            // stack=6 locals=27 len=400
        i4 = int & 63 + int2 & 63 * 64;
        l5 = (long) int << 32 | (long) int2 & 4294967295;
        o7 = class_638.method_2935().method_2857(int, int2, net/minecraft/class_2806.field_12803, 0);
        if (o7 == null) goto L56;
        if (o7.method_12223() == 0) goto L98;
          L56:
        // lcmp this.held[i4] <=> l5
        if (cmp != 0) goto L97;
        this.held[i4] = -9223372036854775808;
        this.knownColumns = this.knownColumns - 256;
        this.mark(i4);
          L97:
        return;
          L98:
        // lcmp this.held[i4] <=> l5
        if (cmp == 0) goto L115;
        goto L116;
          L115:
          L116:
        i8 = 0;
        if (i8 == 0) goto L127;
        goto L134;
          L127:
          L134:
        o9 = this.texels[i4];
        if (i8 != 0) goto L159;
        i4[this.visits[i4]] = this.visits[i4] + 1;
        if (this.visits & 15 != 0) goto L163;
          L159:
        goto L164;
          L163:
          L164:
        i10 = 0;
        o11 = dusk/air/l.heightmap(o7, net/minecraft/class_2902$class_2903.field_13197);
        o12 = dusk/air/l.heightmap(o7, net/minecraft/class_2902$class_2903.field_13203);
        l13 = dusk/air/l.hash(o11.method_12598(), o12.method_12598());
        if (i10 != 0) goto L220;
        // lcmp this.heights[i4] <=> l13
        if (cmp != 0) goto L220;
        return;
          L220:
        this.heights[i4] = l13;
        i15 = int >> 6 & 3 | int2 >> 6 & 3 << 2;
        o16 = this.scratch;
        i17 = i8;
        i18 = 0;
          L259:
        if (i18 >= 16) goto L645;
        i19 = 0;
          L269:
        if (i19 >= 16) goto L639;
        i20 = i18 * 16 + i19 * 4;
        i21 = o11.method_12603(i19, i18);
        i22 = o12.method_12603(i19, i18);
        i23 = java/lang/Math.clamp((long) i21 + 2048, 0, 4095);
        i24 = java/lang/Math.clamp((long) i22 + 2048, 0, 4095);
        if (i10 != 0) goto L426;
        if (o9 == null) goto L426;
        if (o9[i20] & 255 | o9[i20 + 1] & 15 << 8 != i23) goto L426;
        if (o9[i20 + 2] & 255 | o9[i20 + 3] & 15 << 8 != i24) goto L426;
        i25 = o9[i20 + 1] & 240;
        goto L509;
          L426:
        i25 = 128;
        if (i21 <= class_638.method_31607()) goto L456;
        goto L462;
          L456:
          L462:
        o26 = net/minecraft/class_3612.field_15906.method_15785();
        if (o26.method_15769() != 0) goto L495;
        if (o26.method_15767(net/minecraft/class_3486.field_15517) == 0) goto L490;
        goto L492;
          L490:
          L492:
        i25 = 64 | 16;
          L495:
        if (i22 >= i21) goto L509;
        i25 = i25 | 32;
          L509:
        o16[i20] = (byte) i23;
        o16[i20 + 1] = (byte) i23 >> 8 | i25;
        o16[i20 + 2] = (byte) i24;
        o16[i20 + 3] = (byte) i24 >> 8 | i15 << 4;
        if (i17 != 0) goto L633;
        if (o9[i20] != o16[i20]) goto L630;
        if (o9[i20 + 1] != o16[i20 + 1]) goto L630;
        if (o9[i20 + 2] != o16[i20 + 2]) goto L630;
        if (o9[i20 + 3] == o16[i20 + 3]) goto L633;
          L630:
        i17 = 1;
          L633:
        i19 += 1;
        goto L269;
          L639:
        i18 += 1;
        goto L259;
          L645:
        if (i17 != 0) goto L651;
        return;
          L651:
        if (this.texels[i4] != null) goto L673;
        i4[1024] = new prim array;
          L673:
        java/lang/System.arraycopy(o16, 0, this.texels[i4], 0, 1024);
        // lcmp this.held[i4] <=> -9223372036854775808
        if (cmp != 0) goto L716;
        this.knownColumns = this.knownColumns + 256;
          L716:
        this.held[i4] = l5;
        this.mark(i4);
        return;
    }
    
    private static class_2902 heightmap(class_2818 class_2818, class_2902$class_2903 class_2902class_2903) {
            // stack=4 locals=2 len=14
        if (class_2818.method_39295(class_2902class_2903) != 0) goto L16;
        class_2818.method_12005(class_2902class_2903, 0, 0);
          L16:
        return class_2818.method_12032(class_2902class_2903);
    }
    
    private static long hash(long[] longArr, long[] longArr2) {
            // stack=4 locals=9 len=48
        l2 = -3750763034362895579;
        o4 = longArr;
        i5 = o4.length;
        i6 = 0;
          L15:
        if (i6 >= i5) goto L44;
        l7 = o4[i6];
        l2 = l2 ^ l7 * 1099511628211;
        i6 += 1;
        goto L15;
          L44:
        o4 = longArr2;
        i5 = o4.length;
        i6 = 0;
          L55:
        if (i6 >= i5) goto L84;
        l7 = o4[i6];
        l2 = l2 ^ l7 * 1099511628211;
        i6 += 1;
        goto L55;
          L84:
        return l2;
    }
    
    private void mark(int int) {
            // stack=5 locals=2 len=22
        if (this.dirty[int] != 0) goto L33;
        this.dirty[int] = 1;
        this.queued.queued = this.queued + 1;
        this.queue[this] = int;
          L33:
        return;
    }
    
    private void spiral(int int) {
            // stack=5 locals=7 len=87
        i2 = int * 2 + 1;
        /* new java/lang/Integer[] */
        o3 = new array;
        i4 = 0;
        i5 = (-int);
          L20:
        if (i5 > int) goto L91;
        i6 = (-int);
          L30:
        if (i6 > int) goto L85;
        if (i6 * i6 + i5 * i5 > int + 1 * int + 1) goto L79;
        i4 += 1;
        o3[i4] = java/lang/Integer.valueOf(i6 << 16 | i5 & 65535);
          L79:
        i6 += 1;
        goto L30;
          L85:
        i5 += 1;
        goto L20;
          L91:
        java/util/Arrays.sort(o3, 0, i4, [lambda: compare()]);
        i4.spiral = new prim array;
        i5 = 0;
          L114:
        if (i5 >= i4) goto L141;
        this.spiral[i5] = o3[i5].intValue();
        i5 += 1;
        goto L114;
          L141:
        this.spiralReach = int;
        this.cursor = 0;
        return;
    }
    
    private static int distance(int int) {
            // stack=3 locals=3 len=16
        i1 = (short) int >> 16;
        i2 = (short) int;
        return i1 * i1 + i2 * i2;
    }
    
    private static /*syn*/ int lambda$spiral$1(Integer integer, Integer integer2) {
            // stack=2 locals=2 len=8
        return java/lang/Integer.compare(dusk/air/l.distance(integer.intValue()), dusk/air/l.distance(integer2.intValue()));
    }
    
    private static /*syn*/ String lambda$upload$0() {
            // stack=1 locals=0 len=2
        return 'Sober rain map';
    }
    
    static void <clinit>() {
            // stack=0 locals=0 len=1
        return;
    }
}
