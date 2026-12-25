// === dusk/cord/SurfaceMarks   (dusk/cord/SurfaceMarks.class)
final class SurfaceMarks extends java/lang/Object {
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static int y(int int, class_2338 class_2338) {
            // stack=6 locals=8 len=48
        o2 = net/minecraft/class_310.method_1551().field_1687;
        if (o2 != null) goto L13;
        return int;
          L13:
        i3 = class_2338.method_10263();
        i4 = class_2338.method_10260();
        i5 = -2147483648;
        i6 = 1;
          L31:
        if (i6 >= 16) goto L83;
        i7 = 1;
          L41:
        if (i7 >= 16) goto L77;
        i5 = java/lang/Math.max(i5, o2.method_8624(net/minecraft/class_2902$class_2903.field_13203, i3 + i6, i4 + i7));
        i7 += 4;
        goto L41;
          L77:
        i6 += 4;
        goto L31;
          L83:
        if (i5 > -63) goto L94;
        goto L96;
          L94:
          L96:
        return i5;
    }
}
