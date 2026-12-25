// === dusk/optics/hooks/TotemPop   (dusk/optics/hooks/TotemPop.class)
abstract class TotemPop extends java/lang/Object {
    private class_1799 field_59972;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$pop(Args args) {
            // stack=4 locals=4 len=27
        f2 = dusk/optics/VisualTrio.size(this.field_59972);
        if (Float.compare(f2, 1.0f) == 0) goto L48;
        i3 = 0;
          L16:
        if (i3 >= 3) goto L48;
        args.set(i3, java/lang/Float.valueOf(((java/lang/Float) args.get(i3)).floatValue() * f2));
        i3 += 1;
        goto L16;
          L48:
        return;
    }
}
