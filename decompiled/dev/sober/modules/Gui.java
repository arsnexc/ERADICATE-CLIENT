// === dev/sober/modules/Gui   (dev/sober/modules/Gui.class)
final class Gui extends java/lang/Object {
    private static final int COMMAND_GAP_MS;
    final MacroWorker worker;
    
     void <init>(MacroWorker macroWorker) {
            // stack=2 locals=2 len=6
        super();
        this.worker = macroWorker;
        return;
    }
    
    static class_310 mc() {
            // stack=1 locals=0 len=2
        return net/minecraft/class_310.method_1551();
    }
    
    static class_746 player() {
            // stack=3 locals=1 len=12
        o0 = dev/sober/modules/Gui.mc().field_1724;
        if (o0 != null) goto L21;
        new java/lang/IllegalStateException('Not in a world');
        throw new java/lang/IllegalStateException('Not in a world');
          L21:
        return o0;
    }
    
     String title() {
            // stack=2 locals=1 len=6
        return ((java/lang/String) this.worker.call([lambda: get()]));
    }
    
     boolean containerOpen() {
            // stack=2 locals=1 len=7
        return ((java/lang/Boolean) this.worker.call([lambda: get()])).booleanValue();
    }
    
    static boolean containerOpenNow() {
            // stack=2 locals=1 len=18
        o0 = dev/sober/modules/Gui.mc().field_1724;
        if (o0 == null) goto L38;
        if (o0.field_7512 == o0.field_7498) goto L38;
        if ((dev/sober/modules/Gui.mc().field_1755 instanceof net/minecraft/class_465) == 0) goto L38;
        goto L39;
          L38:
          L39:
        return 0;
    }
    
     int syncId() {
            // stack=2 locals=1 len=7
        return ((java/lang/Integer) this.worker.call([lambda: get()])).intValue();
    }
    
    static List containerNow() {
            // stack=2 locals=4 len=42
        new java/util/ArrayList();
        o0 = new java/util/ArrayList();
        o1 = dev/sober/modules/Gui.mc().field_1724;
        if (o1 == null) goto L92;
        if (o1.field_7512 == o1.field_7498) goto L92;
        o2 = o1.field_7512.field_7761.iterator();
          L41:
        if (o2.hasNext() == 0) goto L90;
        o3 = ((net/minecraft/class_1735) o2.next());
        if ((o3.field_7871 instanceof net/minecraft/class_1661) == 0) goto L73;
        goto L90;
          L73:
        o0.add(o3.method_7677().method_7972());
        goto L41;
          L90:
        return o0;
          L92:
        return o0;
    }
    
     List container() {
            // stack=2 locals=1 len=6
        return ((java/util/List) this.worker.call([lambda: get()]));
    }
    
    static String fingerprintNow() {
            // stack=3 locals=4 len=51
        new java/lang/StringBuilder();
        o0 = new java/lang/StringBuilder();
        o1 = dev/sober/modules/Gui.mc().field_1724;
        if (o1 == null) goto L36;
        o0.append(o1.field_7512.field_7763).append(35);
          L36:
        o2 = dev/sober/modules/Gui.containerNow().iterator();
          L45:
        if (o2.hasNext() == 0) goto L118;
        o3 = ((net/minecraft/class_1799) o2.next());
        o0.append(net/minecraft/class_7923.field_41178.method_10221(o3.method_7909())).append(58).append(o3.method_7947()).append(58).append(o3.method_7964().getString()).append(124);
        goto L45;
          L118:
        return o0.toString();
    }
    
     String fingerprint() {
            // stack=2 locals=1 len=6
        return ((java/lang/String) this.worker.call([lambda: get()]));
    }
    
    static class_1799 slotNow(int int) {
            // stack=2 locals=2 len=15
        o1 = dev/sober/modules/Gui.containerNow();
        if (int < 0) goto L31;
        if (int >= o1.size()) goto L31;
        goto L34;
          L31:
          L34:
        return net/minecraft/class_1799.field_8037;
    }
    
    static int findNow(Predicate predicate, int int) {
            // stack=3 locals=4 len=30
        o2 = dev/sober/modules/Gui.containerNow();
        i3 = 0;
          L6:
        if (i3 >= o2.size()) goto L64;
        if (i3 >= int) goto L64;
        if (((net/minecraft/class_1799) o2.get(i3)).method_7960() != 0) goto L58;
        if (predicate.test(((net/minecraft/class_1799) o2.get(i3))) == 0) goto L58;
        return i3;
          L58:
        i3 += 1;
        goto L6;
          L64:
        return 1;
    }
    
    static String nameOf(class_1799 class_1799) {
            // stack=1 locals=1 len=4
        return dev/sober/modules/ServerText.normalize(class_1799.method_7964());
    }
    
     void click(int int, int int2, class_1713 class_1713) {
            // stack=4 locals=4 len=8
        this.worker.run([lambda: run(int, int2, class_1713)]);
        return;
    }
    
     void clickInventory(int int, int int2, class_1713 class_1713) {
            // stack=4 locals=4 len=8
        this.worker.run([lambda: run(int, int2, class_1713)]);
        return;
    }
    
     void closeInventory() {
            // stack=2 locals=1 len=5
        this.worker.run([lambda: run()]);
        return;
    }
    
     void command(String s) {
            // stack=3 locals=2 len=10
        this.worker.run([lambda: run(s)]);
        this.worker.sleep(200);
        return;
    }
    
     void closeAll() {
            // stack=2 locals=3 len=22
        i1 = 0;
          L2:
        if (i1 >= 4) goto L45;
        i2 = ((java/lang/Boolean) this.worker.call([lambda: get()])).booleanValue();
        if (i2 != 0) goto L31;
        return;
          L31:
        this.worker.ticks(2);
        i1 += 1;
        goto L2;
          L45:
        return;
    }
    
     boolean waitChange(String s, long long) {
            // stack=4 locals=4 len=7
        return this.worker.waitFor([lambda: getAsBoolean(s)], long);
    }
    
    private static /*syn*/ boolean lambda$waitChange$7(String s) {
            // stack=2 locals=1 len=8
        if (dev/sober/modules/Gui.fingerprintNow().equals(s) != 0) goto L14;
        goto L15;
          L14:
          L15:
        return 0;
    }
    
    private static /*syn*/ Boolean lambda$closeAll$6() {
            // stack=2 locals=1 len=34
        o0 = dev/sober/modules/Gui.mc().field_1724;
        if (o0 != null) goto L16;
        return java/lang/Boolean.valueOf(0);
          L16:
        if (o0.field_7512 == o0.field_7498) goto L36;
        o0.method_7346();
        return java/lang/Boolean.valueOf(1);
          L36:
        if (dev/sober/modules/Gui.mc().field_1755 == null) goto L71;
        if ((dev/sober/modules/Gui.mc().field_1755 instanceof net/minecraft/class_418) != 0) goto L71;
        dev/sober/modules/Gui.mc().field_1755.method_25419();
        return java/lang/Boolean.valueOf(1);
          L71:
        return java/lang/Boolean.valueOf(0);
    }
    
    private static /*syn*/ void lambda$command$5(String s) {
            // stack=2 locals=1 len=5
        dev/sober/modules/Gui.player().field_3944.method_45730(s);
        return;
    }
    
    private static /*syn*/ void lambda$closeInventory$4() {
            // stack=4 locals=1 len=17
        o0 = dev/sober/modules/Gui.player();
        if (o0.field_7512 != o0.field_7498) goto L36;
        new net/minecraft/class_2815(o0.field_7498.field_7763);
        o0.field_3944.method_52787(new net/minecraft/class_2815(o0.field_7498.field_7763));
          L36:
        return;
    }
    
    private static /*syn*/ void lambda$clickInventory$3(int int, int int2, class_1713 class_1713) {
            // stack=6 locals=4 len=13
        o3 = dev/sober/modules/Gui.player();
        dev/sober/modules/Gui.mc().field_1761.method_2906(o3.field_7498.field_7763, int, int2, class_1713, o3);
        return;
    }
    
    private static /*syn*/ void lambda$click$2(int int, int int2, class_1713 class_1713) {
            // stack=6 locals=5 len=15
        o3 = dev/sober/modules/Gui.player();
        o4 = o3.field_7512;
        dev/sober/modules/Gui.mc().field_1761.method_2906(o4.field_7763, int, int2, class_1713, o3);
        return;
    }
    
    private static /*syn*/ Integer lambda$syncId$1() {
            // stack=1 locals=0 len=5
        return java/lang/Integer.valueOf(dev/sober/modules/Gui.player().field_7512.field_7763);
    }
    
    private static /*syn*/ String lambda$title$0() {
            // stack=1 locals=0 len=10
        if (dev/sober/modules/Gui.mc().field_1755 != null) goto L15;
        goto L27;
          L15:
          L27:
        return dev/sober/modules/ServerText.normalize(dev/sober/modules/Gui.mc().field_1755.method_25440());
    }
}
