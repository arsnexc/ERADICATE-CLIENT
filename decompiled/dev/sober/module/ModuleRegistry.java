// === dev/sober/module/ModuleRegistry   (dev/sober/module/ModuleRegistry.class)
final class ModuleRegistry extends java/lang/Object {
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static Module get(Class class) {
            // stack=2 locals=1 len=4
        return dev/sober/SoberClient.MODULES.get(class);
    }
    
    static List all() {
            // stack=2 locals=4 len=28
        new java/util/ArrayList();
        o0 = new java/util/ArrayList();
        o1 = dev/sober/SoberClient.MODULES.all().iterator();
          L20:
        if (o1.hasNext() == 0) goto L62;
        o2 = ((dev/sober/module/Module) o1.next());
        if ((o2 instanceof dev/sober/module/BusModule) == 0) goto L59;
        o3 = ((dev/sober/module/BusModule) o2);
        o0.add(o3);
          L59:
        goto L20;
          L62:
        return o0;
    }
}
