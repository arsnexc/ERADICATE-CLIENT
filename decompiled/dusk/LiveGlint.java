// === dusk/LiveGlint   (dusk/LiveGlint.class)
final class LiveGlint extends java/lang/Object {
    private static final Object KEY;
    private static class_1799 sword;
    private static boolean building;
    private static boolean drawing;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static int mode(int int) {
            // stack=1 locals=1 len=9
        if (dusk/LiveGlint.drawing == 0) goto L14;
        if (int != 0) goto L14;
        goto L18;
          L14:
          L18:
        return dusk/Dusk.mode(int);
    }
    
    static boolean sample(Object object) {
            // stack=2 locals=1 len=9
        if (dusk/LiveGlint.building == 0) goto L17;
        if (object != dusk/LiveGlint.sword) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    static void tag(class_11245 class_11245) {
            // stack=2 locals=1 len=7
        if (dusk/LiveGlint.building == 0) goto L16;
        class_11245.method_72121().method_70946(dusk/LiveGlint.KEY);
          L16:
        return;
    }
    
    static void start(class_11540 class_11540) {
            // stack=2 locals=3 len=21
        o2 = class_11540.method_72239();
        if ((o2 instanceof java/util/List) == 0) goto L42;
        o1 = ((java/util/List) o2);
        if (o1.isEmpty() != 0) goto L42;
        if (o1.getLast() != dusk/LiveGlint.KEY) goto L42;
        goto L43;
          L42:
          L43:
        dusk/LiveGlint.drawing = 0;
        return;
    }
    
    static void stop() {
            // stack=1 locals=0 len=3
        dusk/LiveGlint.drawing = 0;
        return;
    }
    
    static void draw(class_332 class_332, int int, int int2, int int3) {
            // stack=4 locals=6 len=53
        if (dusk/LiveGlint.sword != null) goto L19;
        new net/minecraft/class_1799(net/minecraft/class_1802.field_22022);
        dusk/LiveGlint.sword = new net/minecraft/class_1799(net/minecraft/class_1802.field_22022);
          L19:
        o4 = class_332.method_51448();
        o4.pushMatrix();
        o4.translate((float) int, (float) int2);
        o4.scale((float) int3 / 16.0, (float) int3 / 16.0);
        dusk/LiveGlint.building = 1;
        class_332.method_51427(dusk/LiveGlint.sword, 0, 0);
        dusk/LiveGlint.building = 0;
        o4.popMatrix();
        goto L98;
        o5 = <stack-empty>;
        dusk/LiveGlint.building = 0;
        o4.popMatrix();
        throw o5;
          L98:
        return;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=5
        new java/lang/Object();
        dusk/LiveGlint.KEY = new java/lang/Object();
        return;
    }
}
