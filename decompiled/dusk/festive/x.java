// === dusk/festive/x   (dusk/festive/x.class)
final class x extends net/minecraft/class_3887 {
    private static final class_2960 WOOL;
    private static final class_1921 FELT;
    private static final class_1921 SHINE;
    
     void <init>(class_3883 class_3883) {
            // stack=2 locals=2 len=4
        super(class_3883);
        return;
    }
    
     void submit(class_4587 class_4587, class_11659 class_11659, int int, class_10055 class_10055, float float, float float2) {
            // stack=6 locals=10 len=51
        if (dusk/festive/r.wears(class_10055) != 0) goto L9;
        return;
          L9:
        o7 = ((net/minecraft/class_591) this.method_17165());
        o8 = dusk/festive/r.update(class_10055, o7);
        if (o8.vertices != 0) goto L36;
        return;
          L36:
        i9 = net/minecraft/class_922.method_23622(class_10055, 0.0f);
        class_4587.method_22903();
        o7.method_63512().method_22703(class_4587);
        o7.field_3398.method_22703(class_4587);
        class_11659.method_73483(class_4587, dusk/festive/x.FELT, [lambda: render(o8, int, i9)]);
        if (o8.glows == 0) goto L112;
        class_11659.method_73483(class_4587, dusk/festive/x.SHINE, [lambda: render(o8, int)]);
          L112:
        class_4587.method_22909();
        return;
    }
    
    /*syn*/ /*bridge*/ void method_4199(class_4587 class_4587, class_11659 class_11659, int int, class_10017 class_10017, float float, float float2) {
            // stack=7 locals=7 len=10
        this.submit(class_4587, class_11659, int, ((net/minecraft/class_10055) class_10017), float, float2);
        return;
    }
    
    private static /*syn*/ void lambda$submit$1(b$r br, int int, class_4587$class_4665 class_4587class_4665, class_4588 class_4588) {
            // stack=4 locals=4 len=6
        br.emitGlow(class_4587class_4665, class_4588, int);
        return;
    }
    
    private static /*syn*/ void lambda$submit$0(b$r br, int int, int int2, class_4587$class_4665 class_4587class_4665, class_4588 class_4588) {
            // stack=5 locals=5 len=7
        br.emit(class_4587class_4665, class_4588, int, int2);
        return;
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=10
        dusk/festive/x.WOOL = net/minecraft/class_2960.method_60656('textures/block/white_wool.png');
        dusk/festive/x.FELT = net/minecraft/class_12249.method_75994(dusk/festive/x.WOOL);
        dusk/festive/x.SHINE = net/minecraft/class_12249.method_76014(dusk/festive/x.WOOL);
        return;
    }
}
