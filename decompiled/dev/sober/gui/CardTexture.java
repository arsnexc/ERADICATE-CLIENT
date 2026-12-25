// === dev/sober/gui/CardTexture   (dev/sober/gui/CardTexture.class)
final class CardTexture extends java/lang/Object {
    private static int counter;
    private final class_2960 id;
    
    private void <init>(class_2960 class_2960) {
            // stack=2 locals=2 len=6
        super();
        this.id = class_2960;
        return;
    }
    
     class_2960 id() {
            // stack=1 locals=1 len=3
        return this.id;
    }
    
    static CardTexture fromPixels(ByteBuffer byteBuffer, int int) {
            // stack=6 locals=10 len=99
        new net/minecraft/class_1011(int, int, 0);
        o2 = new net/minecraft/class_1011(int, int, 0);
        i3 = 0;
          L13:
        if (i3 >= int) goto L130;
        i4 = 0;
          L21:
        if (i4 >= int) goto L124;
        i5 = i3 * int + i4 * 4;
        i6 = byteBuffer.get(i5) & 255;
        i7 = byteBuffer.get(i5 + 1) & 255;
        i8 = byteBuffer.get(i5 + 2) & 255;
        i9 = byteBuffer.get(i5 + 3) & 255;
        o2.method_61941(i4, i3, i9 << 24 | i6 << 16 | i7 << 8 | i8);
        i4 += 1;
        goto L21;
          L124:
        i3 += 1;
        goto L13;
          L130:
        dev/sober/gui/CardTexture.counter = dev/sober/gui/CardTexture.counter + 1;
        i3 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(dev/sober/gui/CardTexture.counter)]);
        new net/minecraft/class_1043([lambda: get()], o2);
        net/minecraft/class_310.method_1551().method_1531().method_4616(i3, new net/minecraft/class_1043([lambda: get()], o2));
        new dev/sober/gui/CardTexture(i3);
        return new dev/sober/gui/CardTexture(i3);
    }
    
     void release() {
            // stack=2 locals=1 len=6
        net/minecraft/class_310.method_1551().method_1531().method_4615(this.id);
        return;
    }
    
    private static /*syn*/ String lambda$fromPixels$0() {
            // stack=1 locals=0 len=2
        return 'sober spotify cover';
    }
}
