// === dusk/gifts/Custom   (dusk/gifts/Custom.class)
final class Custom extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void tab(class_332 class_332, int int, int int2) {
            // stack=6 locals=5 len=25
        i3 = class_332.method_51421() / 2 - 27;
        i4 = class_332.method_51443() - 25;
        dev/sober/gui/MenuFace.dropdown(class_332, net/minecraft/class_310.method_1551().field_1772, 'Packs', i3 + 26, i4 + 6, 1);
        return;
    }
    
    static boolean enter(class_437 class_437, class_11909 class_11909) {
            // stack=4 locals=2 len=48
        if (class_11909.method_74245() != 0) goto L75;
        if (Double.compare(class_11909.comp_4798(), (double) class_437.field_22789 / 2 - 27) < 0) goto L75;
        if (Double.compare(class_11909.comp_4798(), (double) class_437.field_22789 / 2 + 27) >= 0) goto L75;
        if (Double.compare(class_11909.comp_4799(), (double) class_437.field_22790 - 25) < 0) goto L75;
        if (Double.compare(class_11909.comp_4799(), (double) class_437.field_22790 - 6) < 0) goto L77;
          L75:
        return 0;
          L77:
        dusk/gifts/Custom.showSidebar();
        return 1;
    }
    
    private static void showSidebar() {
            // stack=2 locals=0 len=5
        net/minecraft/class_310.method_1551().method_1507(dev/sober/gui/GlassScreen.openCategory(dev/sober/module/Category.PACKS));
        return;
    }
}
