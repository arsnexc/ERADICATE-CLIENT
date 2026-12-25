// === dev/sober/gui/ModuleIcons   (dev/sober/gui/ModuleIcons.class)
final class ModuleIcons extends java/lang/Object {
    private static final Map CACHE;
    private static final class_2960 NONE;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static class_2960 of(Module module) {
            // stack=3 locals=2 len=14
        o1 = ((net/minecraft/class_2960) dev/sober/gui/ModuleIcons.CACHE.computeIfAbsent(module.name, [lambda: apply()]));
        if (o1 != dev/sober/gui/ModuleIcons.NONE) goto L32;
        goto L33;
          L32:
          L33:
        return o1;
    }
    
    private static /*syn*/ class_2960 lambda$of$0(String s) {
            // stack=3 locals=4 len=28
        o1 = s.toLowerCase(java/util/Locale.ROOT).replaceAll('[^a-z0-9]+', '_').replaceAll('^_+|_+$', '');
        o2 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(o1)]);
        if (net/minecraft/class_310.method_1551().method_1478().method_14486(o2).isPresent() == 0) goto L56;
        goto L59;
          L56:
          L59:
        return dev/sober/gui/ModuleIcons.NONE;
        o3 = o2;
        return dev/sober/gui/ModuleIcons.NONE;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=9
        new java/util/HashMap();
        dev/sober/gui/ModuleIcons.CACHE = new java/util/HashMap();
        dev/sober/gui/ModuleIcons.NONE = net/minecraft/class_2960.method_60655('sober', 'none');
        return;
    }
}
