// === dev/sober/util/spotify/AlbumArt   (dev/sober/util/spotify/AlbumArt.class)
final class AlbumArt extends java/lang/Object {
    private static final int MAX_SOURCE_SIDE;
    private final int size;
    private final byte[] rgba;
    
    private void <init>(int int, byte[] byteArr) {
            // stack=2 locals=3 len=9
        super();
        this.size = int;
        this.rgba = byteArr;
        return;
    }
    
    static AlbumArt decode(byte[] byteArr, int int) {
            // stack=5 locals=10 len=164
        if (byteArr == null) goto L330;
        if (byteArr.length == 0) goto L330;
        if (int <= 0) goto L330;
        o2 = org/lwjgl/system/MemoryUtil.memAlloc(byteArr.length);
        o3 = null;
        o4 = org/lwjgl/system/MemoryStack.stackPush();
        o2.put(byteArr).flip();
        o6 = o4.mallocInt(1);
        o7 = o4.mallocInt(1);
        o8 = o4.mallocInt(1);
        if (org/lwjgl/stb/STBImage.stbi_info_from_memory(o2, o6, o7, o8) != 0) goto L78;
        o5 = null;
        goto L284;
          L78:
        if (o6.get(0) <= 0) goto L164;
        if (o7.get(0) <= 0) goto L164;
        if (o6.get(0) > 4096) goto L164;
        if (o7.get(0) > 4096) goto L164;
        o3 = org/lwjgl/stb/STBImage.stbi_load_from_memory(o2, o6, o7, o8, 4);
        if (o3 != null) goto L142;
        o5 = null;
        goto L255;
          L142:
        o5 = dev/sober/util/spotify/AlbumArt.crop(o3, o6.get(0), o7.get(0), int);
        goto L226;
          L164:
        o5 = null;
        goto L197;
        o6 = <stack-empty>;
        if (o4 == null) goto L194;
        o4.close();
        goto L194;
        o7 = <stack-empty>;
        o6.addSuppressed(o7);
          L194:
        throw o6;
          L197:
        if (o4 == null) goto L207;
        o4.close();
          L207:
        o6 = o5;
        if (o3 == null) goto L219;
        org/lwjgl/stb/STBImage.stbi_image_free(o3);
          L219:
        org/lwjgl/system/MemoryUtil.memFree(o2);
        return o6;
          L226:
        if (o4 == null) goto L236;
        o4.close();
          L236:
        o6 = o5;
        if (o3 == null) goto L248;
        org/lwjgl/stb/STBImage.stbi_image_free(o3);
          L248:
        org/lwjgl/system/MemoryUtil.memFree(o2);
        return o6;
          L255:
        if (o4 == null) goto L265;
        o4.close();
          L265:
        o6 = o5;
        if (o3 == null) goto L277;
        org/lwjgl/stb/STBImage.stbi_image_free(o3);
          L277:
        org/lwjgl/system/MemoryUtil.memFree(o2);
        return o6;
          L284:
        if (o4 == null) goto L294;
        o4.close();
          L294:
        o6 = o5;
        if (o3 == null) goto L306;
        org/lwjgl/stb/STBImage.stbi_image_free(o3);
          L306:
        org/lwjgl/system/MemoryUtil.memFree(o2);
        return o6;
        o9 = <stack-empty>;
        if (o3 == null) goto L323;
        org/lwjgl/stb/STBImage.stbi_image_free(o3);
          L323:
        org/lwjgl/system/MemoryUtil.memFree(o2);
        throw o9;
          L330:
        return null;
    }
    
    static AlbumArt crop(ByteBuffer byteBuffer, int int, int int2, int int3) {
            // stack=8 locals=27 len=244
        i4 = java/lang/Math.min(int, int2);
        i5 = int - i4 / 2;
        i6 = int2 - i4 / 2;
        i7 = java/lang/Math.min(i4, int3);
        o8 = new prim array;
        i9 = 0;
        i10 = 0;
          L48:
        if (i10 >= i7) goto L396;
        i11 = i6 + (int) (long) i10 * (long) i4 / (long) i7;
        i12 = java/lang/Math.max(i11 + 1, i6 + (int) (long) i10 + 1 * (long) i4 / (long) i7);
        i13 = 0;
          L101:
        if (i13 >= i7) goto L390;
        i14 = i5 + (int) (long) i13 * (long) i4 / (long) i7;
        i15 = java/lang/Math.max(i14 + 1, i5 + (int) (long) i13 + 1 * (long) i4 / (long) i7);
        l16 = 0L;
        l18 = 0L;
        l20 = 0L;
        l22 = 0L;
        i24 = i11;
          L167:
        if (i24 >= i12) goto L281;
        i25 = i24 * int + i14 * 4;
        i26 = i14;
          L189:
        if (i26 >= i15) goto L275;
        l16 = l16 + (long) byteBuffer.get(i25) & 255;
        l18 = l18 + (long) byteBuffer.get(i25 + 1) & 255;
        l20 = l20 + (long) byteBuffer.get(i25 + 2) & 255;
        l22 = l22 + (long) byteBuffer.get(i25 + 3) & 255;
        i26 += 1;
        i25 += 4;
        goto L189;
          L275:
        i24 += 1;
        goto L167;
          L281:
        i24 = (long) i12 - i11 * (long) i15 - i14;
        i9 += 1;
        o8[i9] = (byte) (int) l16 + i24 / 2 / i24;
        i9 += 1;
        o8[i9] = (byte) (int) l18 + i24 / 2 / i24;
        i9 += 1;
        o8[i9] = (byte) (int) l20 + i24 / 2 / i24;
        i9 += 1;
        o8[i9] = (byte) (int) l22 + i24 / 2 / i24;
        i13 += 1;
        goto L101;
          L390:
        i10 += 1;
        goto L48;
          L396:
        new dev/sober/util/spotify/AlbumArt(i7, o8);
        return new dev/sober/util/spotify/AlbumArt(i7, o8);
    }
    
     int size() {
            // stack=1 locals=1 len=3
        return this.size;
    }
    
     int byteSize() {
            // stack=1 locals=1 len=4
        return this.rgba.length;
    }
    
     void copyTo(ByteBuffer byteBuffer) {
            // stack=2 locals=2 len=6
        byteBuffer.put(this.rgba);
        return;
    }
}
