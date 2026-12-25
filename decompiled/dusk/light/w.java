// === dusk/light/w   (dusk/light/w.class)
final class w extends java/lang/Object implements net/minecraft/class_11659 {
    private final class_11659 root;
    private final class_11785 target;
    private final w$a marker;
    
     void <init>(class_11659 class_11659, class_11785 class_11785, w$a wa) {
            // stack=2 locals=4 len=12
        super();
        this.root = class_11659;
        this.target = class_11785;
        this.marker = wa;
        return;
    }
    
     class_11785 method_73529(int int) {
            // stack=5 locals=2 len=12
        new dusk/light/w(this.root, this.root.method_73529(int), this.marker);
        return new dusk/light/w(this.root, this.root.method_73529(int), this.marker);
    }
    
    private int outline(int int, class_1921 class_1921) {
            // stack=1 locals=3 len=11
        if (int != 0) goto L11;
        if (class_1921.method_24295() == 0) goto L13;
          L11:
        return int;
          L13:
        return this.marker.marker();
    }
    
     void method_73490(class_3879 class_3879, Object object, class_4587 class_4587, class_1921 class_1921, int int, int int2, int int3, class_1058 class_1058, int int4, class_11683$class_11792 class_11683class_11792) {
            // stack=11 locals=12 len=27
        i11 = this.outline(int4, class_1921);
        if (i11 == int4) goto L28;
        this.marker.model(class_3879, class_4587);
          L28:
        this.target.method_73490(class_3879, object, class_4587, class_1921, int, int2, int3, class_1058, i11, class_11683class_11792);
        return;
    }
    
     void method_73494(class_630 class_630, class_4587 class_4587, class_1921 class_1921, int int, int int2, class_1058 class_1058, boolean boolean, boolean boolean2, int int3, class_11683$class_11792 class_11683class_11792, int int4) {
            // stack=12 locals=13 len=28
        i12 = this.outline(int4, class_1921);
        if (i12 == int4) goto L27;
        this.marker.part(class_630, class_4587);
          L27:
        this.target.method_73494(class_630, class_4587, class_1921, int, int2, class_1058, boolean, boolean2, int3, class_11683class_11792, i12);
        return;
    }
    
     void method_73480(class_4587 class_4587, class_811 class_811, int int, int int2, int int3, int[] intArr, List list, class_1921 class_1921, class_10444$class_10445 class_10444class_10445) {
            // stack=10 locals=11 len=26
        i10 = this.outline(int3, class_1921);
        if (i10 == int3) goto L29;
        this.marker.quads(list, class_4587);
          L29:
        this.target.method_73480(class_4587, class_811, int, int2, i10, intArr, list, class_1921, class_10444class_10445);
        return;
    }
    
     void method_73484(class_4587 class_4587, class_1921 class_1921, class_1087 class_1087, float float, float float2, float float3, int int, int int2, int int3) {
            // stack=10 locals=11 len=25
        i10 = this.outline(int3, class_1921);
        if (i10 == int3) goto L26;
        this.marker.block(class_4587);
          L26:
        this.target.method_73484(class_4587, class_1921, class_1087, float, float2, float3, int, int2, i10);
        return;
    }
    
     void submitBlockStateModel(class_4587 class_4587, Function function, class_1087 class_1087, float float, float float2, float float3, int int, int int2, int int3, class_1920 class_1920, class_2338 class_2338, class_2680 class_2680) {
            // stack=13 locals=14 len=31
        if (int3 == 0) goto L10;
        goto L19;
          L10:
          L19:
        i13 = this.marker.marker();
        if (i13 == int3) goto L38;
        this.marker.block(class_4587);
          L38:
        this.target.submitBlockStateModel(class_4587, function, class_1087, float, float2, float3, int, int2, i13, class_1920, class_2338, class_2680);
        return;
    }
    
     void method_73481(class_4587 class_4587, class_2680 class_2680, int int, int int2, int int3) {
            // stack=6 locals=7 len=24
        if (int3 == 0) goto L10;
        goto L19;
          L10:
          L19:
        i6 = this.marker.marker();
        if (i6 == int3) goto L38;
        this.marker.block(class_4587);
          L38:
        this.target.method_73481(class_4587, class_2680, int, int2, i6);
        return;
    }
    
     void submitBlock(class_4587 class_4587, class_2680 class_2680, int int, int int2, int int3, class_1920 class_1920, class_2338 class_2338) {
            // stack=8 locals=9 len=26
        if (int3 == 0) goto L10;
        goto L19;
          L10:
          L19:
        i8 = this.marker.marker();
        if (i8 == int3) goto L38;
        this.marker.block(class_4587);
          L38:
        this.target.submitBlock(class_4587, class_2680, int, int2, i8, class_1920, class_2338);
        return;
    }
    
     void method_73485(class_4587 class_4587, class_11791 class_11791) {
            // stack=3 locals=3 len=6
        this.target.method_73485(class_4587, class_11791);
        return;
    }
    
     void method_73483(class_4587 class_4587, class_1921 class_1921, class_11659$class_11660 class_11659class_11660) {
            // stack=4 locals=4 len=7
        this.target.method_73483(class_4587, class_1921, class_11659class_11660);
        return;
    }
    
     void method_73479(class_4587 class_4587, float float, List list) {
            // stack=4 locals=4 len=7
        this.target.method_73479(class_4587, float, list);
        return;
    }
    
     void method_73482(class_4587 class_4587, class_243 class_243, int int, class_2561 class_2561, boolean boolean, int int2, double double, class_12075 class_12075) {
            // stack=10 locals=10 len=12
        this.target.method_73482(class_4587, class_243, int, class_2561, boolean, int2, double, class_12075);
        return;
    }
    
     void method_73478(class_4587 class_4587, float float, float float2, class_5481 class_5481, boolean boolean, class_327$class_6415 class_327class_6415, int int, int int2, int int3, int int4) {
            // stack=11 locals=11 len=14
        this.target.method_73478(class_4587, float, float2, class_5481, boolean, class_327class_6415, int, int2, int3, int4);
        return;
    }
    
     void method_73488(class_4587 class_4587, class_10017 class_10017, Quaternionf quaternionf) {
            // stack=4 locals=4 len=7
        this.target.method_73488(class_4587, class_10017, quaternionf);
        return;
    }
    
     void method_73486(class_4587 class_4587, class_10017$class_10018 class_10017class_10018) {
            // stack=3 locals=3 len=6
        this.target.method_73486(class_4587, class_10017class_10018);
        return;
    }
    
     void method_74315(class_11659$class_11947 class_11659class_11947) {
            // stack=2 locals=2 len=5
        this.target.method_74315(class_11659class_11947);
        return;
    }
    
    static void <clinit>() {
            // stack=0 locals=0 len=1
        return;
    }
}
