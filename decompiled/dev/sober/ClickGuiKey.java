// === dev/sober/ClickGuiKey   (dev/sober/ClickGuiKey.class)
final class ClickGuiKey extends java/lang/Object {
    private static class_304 binding;
    private static class_3675$class_306 lastBound;
    private static int lastModuleKey;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void register() {
            // stack=7 locals=0 len=13
        new net/minecraft/class_304('key.sober.clickgui', net/minecraft/class_3675$class_307.field_1668, 344, net/minecraft/class_304$class_11900.method_74698(net/minecraft/class_2960.method_60655('sober', 'main')));
        dev/sober/ClickGuiKey.binding = net/fabricmc/fabric/api/client/keybinding/v1/KeyBindingHelper.registerKeyBinding(new net/minecraft/class_304('key.sober.clickgui', net/minecraft/class_3675$class_307.field_1668, 344, net/minecraft/class_304$class_11900.method_74698(net/minecraft/class_2960.method_60655('sober', 'main'))));
        return;
    }
    
    static void sync(class_310 class_310) {
            // stack=2 locals=2 len=14
        o1 = ((dev/sober/gui/MenuOptions) dev/sober/SoberClient.MODULES.get(class dev/sober/gui/MenuOptions));
        if (dev/sober/ClickGuiKey.binding == null) goto L30;
        if (o1 == null) goto L30;
        dev/sober/ClickGuiKey.push(class_310, o1.getKey());
          L30:
        return;
    }
    
    static void tick(class_310 class_310) {
            // stack=1 locals=1 len=10
          L0:
        if (dev/sober/ClickGuiKey.binding.method_1436() == 0) goto L25;
        if (class_310.field_1755 != null) goto L0;
        dev/sober/SoberClient.MENU.onEnable();
        goto L0;
          L25:
        return;
    }
    
    private static void push(class_310 class_310, int int) {
            // stack=2 locals=3 len=28
        if (int >= 0) goto L10;
        goto L17;
          L10:
          L17:
        o2 = net/minecraft/class_3675$class_307.field_1668.method_1447(int);
        dev/sober/ClickGuiKey.lastModuleKey = int;
        dev/sober/ClickGuiKey.lastBound = o2;
        if (net/fabricmc/fabric/api/client/keybinding/v1/KeyBindingHelper.getBoundKeyOf(dev/sober/ClickGuiKey.binding).equals(o2) != 0) goto L63;
        dev/sober/ClickGuiKey.binding.method_1422(o2);
        net/minecraft/class_304.method_1426();
        if (class_310.field_1690 == null) goto L63;
        class_310.field_1690.method_1640();
          L63:
        return;
    }
}
