// === dusk/feather/d   (dusk/feather/d.class)
final class d extends net/minecraft/class_3887 {
    private static final class_1921 SURFACE;
    private static final class_1921 LIGHT;
    
     void <init>(class_3883 class_3883) {
            // stack=2 locals=2 len=4
        super(class_3883);
        return;
    }
    
     void submit(class_4587 class_4587, class_11659 class_11659, int int, class_10055 class_10055, float float, float float2) {
            // stack=6 locals=10 len=58
        if (dusk/feather/e.wears(class_10055) == 0) goto L14;
        if (dusk/feather/w.ready() != 0) goto L15;
          L14:
        return;
          L15:
        o7 = dusk/feather/e.update(class_10055, int);
        if (o7.quads() != 0) goto L32;
        return;
          L32:
        i8 = net/minecraft/class_922.method_23622(class_10055, 0.0f);
        class_4587.method_22903();
        o9 = ((net/minecraft/class_591) this.method_17165());
        o9.method_63512().method_22703(class_4587);
        o9.field_3391.method_22703(class_4587);
        dusk/feather/e.drawn(class_10055, class_4587.method_23760().method_23761(), o7);
        class_11659.method_73483(class_4587, dusk/feather/d.SURFACE, [lambda: render(o7, int, i8)]);
        if (dusk/feather/e.glows(o7) == 0) goto L130;
        class_11659.method_73483(class_4587, dusk/feather/d.LIGHT, [lambda: render(o7)]);
          L130:
        class_4587.method_22909();
        return;
    }
    
    /*syn*/ /*bridge*/ void method_4199(class_4587 class_4587, class_11659 class_11659, int int, class_10017 class_10017, float float, float float2) {
            // stack=7 locals=7 len=10
        this.submit(class_4587, class_11659, int, ((net/minecraft/class_10055) class_10017), float, float2);
        return;
    }
    
    private static /*syn*/ void lambda$submit$1(l l, class_4587$class_4665 class_4587class_4665, class_4588 class_4588) {
            // stack=3 locals=3 len=6
        dusk/feather/e.emitGlow(l, class_4587class_4665, class_4588);
        return;
    }
    
    private static /*syn*/ void lambda$submit$0(l l, int int, int int2, class_4587$class_4665 class_4587class_4665, class_4588 class_4588) {
            // stack=5 locals=5 len=7
        dusk/feather/e.emitSurface(l, class_4587class_4665, class_4588, int, int2);
        return;
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=7
        dusk/feather/d.SURFACE = net/minecraft/class_12249.method_75994(dusk/feather/w.ALBEDO);
        dusk/feather/d.LIGHT = net/minecraft/class_12249.method_76014(dusk/feather/w.GLOW);
        return;
    }
}
