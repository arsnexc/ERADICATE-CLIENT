// === dusk/cord/ScHudInput   (dusk/cord/ScHudInput.class)
final class ScHudInput extends java/lang/Object {
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void editor(class_332 class_332, int int, int int2) {
            // stack=3 locals=4 len=18
        dusk/cord/ClientWidgets.editor(class_332, int, int2);
        goto L10;
        o3 = <stack-empty>;
          L10:
        dev/sober/gui/ScWidgets.editor(class_332, int, int2);
        goto L35;
        o3 = <stack-empty>;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o3))]);
          L35:
        return;
    }
    
    static boolean grab(int int, int int2) {
            // stack=2 locals=3 len=12
        if (dev/sober/gui/ScWidgets.grab(int, int2) == 0) goto L10;
        return 1;
          L10:
        goto L14;
        o2 = <stack-empty>;
          L14:
        return dusk/cord/ClientWidgets.grab(int, int2);
    }
    
    static List soundsOnly(Object object, Object object2, Object object3, Object object4, Object object5, Object object6) {
            // stack=1 locals=6 len=3
        return java/util/List.of(object6);
    }
    
    static boolean scroll(int int, int int2, double double) {
            // stack=4 locals=5 len=14
        if (dev/sober/gui/ScWidgets.scroll(int, int2, double) == 0) goto L11;
        return 1;
          L11:
        goto L16;
        o4 = <stack-empty>;
          L16:
        return dusk/cord/ClientWidgets.scroll(int, int2, double);
    }
}
