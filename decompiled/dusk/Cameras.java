// === dusk/Cameras   (dusk/Cameras.class)
final class Cameras extends java/lang/Object {
    static final Freelook look;
    static final Freecam fly;
    static final Module[] both;
    static boolean loading;
    static final int[] previous;
    static final boolean[] down;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static Module lookup(ModuleManager moduleManager, Class class) {
            // stack=2 locals=2 len=7
        if (class != class dev/sober/modules/Freecam) goto L12;
        goto L15;
          L12:
          L15:
        return dusk/Cameras.look;
    }
    
    static void exclusive(Module module) {
            // stack=2 locals=1 len=12
        if (module != dusk/Cameras.fly) goto L16;
        dusk/Cameras.look.onGameLeft();
        goto L31;
          L16:
        if (dusk/Cameras.fly.isActive() == 0) goto L31;
        dusk/Cameras.fly.onGameLeft();
          L31:
        return;
    }
    
    static void register(ModuleManager moduleManager) {
            // stack=2 locals=5 len=20
        o1 = dusk/Cameras.both;
        i2 = o1.length;
        i3 = 0;
          L9:
        if (i3 >= i2) goto L31;
        o4 = o1[i3];
        moduleManager.add(o4);
        i3 += 1;
        goto L9;
          L31:
        return;
    }
    
    static void load(Properties properties) {
            // stack=4 locals=11 len=68
        dusk/Cameras.loading = 1;
        o1 = dusk/Cameras.both;
        i2 = o1.length;
        i3 = 0;
          L13:
        if (i3 >= i2) goto L142;
        o4 = o1[i3];
        o5 = [lambda: makeConcatWithConstants(o4.name)];
        o4.setKey(java/lang/Integer.parseInt(properties.getProperty([lambda: makeConcatWithConstants(o5)], '-1')));
        goto L61;
        o6 = <stack-empty>;
          L61:
        o6 = o4.getSettings().iterator();
          L73:
        if (o6.hasNext() == 0) goto L136;
        o7 = ((dev/sober/setting/Setting) o6.next());
        o8 = properties.getProperty([lambda: makeConcatWithConstants(o5, o7.name)]);
        if (o8 == null) goto L133;
        o7.load(com/google/gson/JsonParser.parseString(o8));
        goto L133;
        o9 = <stack-empty>;
          L133:
        goto L73;
          L136:
        i3 += 1;
        goto L13;
          L142:
        dusk/Cameras.loading = 0;
        goto L158;
        o10 = <stack-empty>;
        dusk/Cameras.loading = 0;
        throw o10;
          L158:
        return;
    }
    
    static void save(Properties properties) {
            // stack=3 locals=8 len=51
        o1 = dusk/Cameras.both;
        i2 = o1.length;
        i3 = 0;
          L9:
        if (i3 >= i2) goto L121;
        o4 = o1[i3];
        o5 = [lambda: makeConcatWithConstants(o4.name)];
        properties.setProperty([lambda: makeConcatWithConstants(o5)], [lambda: makeConcatWithConstants(o4.getKey())]);
        o6 = o4.getSettings().iterator();
          L65:
        if (o6.hasNext() == 0) goto L115;
        o7 = ((dev/sober/setting/Setting) o6.next());
        properties.setProperty([lambda: makeConcatWithConstants(o5, o7.name)], o7.save().toString());
        goto L65;
          L115:
        i3 += 1;
        goto L9;
          L121:
        return;
    }
    
    static void tick(class_310 class_310) {
            // stack=3 locals=6 len=85
        i1 = 0;
        if (class_310.field_1724 == null) goto L16;
        if (class_310.field_1687 != null) goto L56;
          L16:
        if (dusk/Cameras.fly.isActive() == 0) goto L31;
        dusk/Cameras.fly.onGameLeft();
          L31:
        if (dusk/Cameras.look.isActive() != 0) goto L49;
        if (dusk/Cameras.look.exiting() == 0) goto L55;
          L49:
        dusk/Cameras.look.onGameLeft();
          L55:
        return;
          L56:
        i2 = 0;
          L58:
        if (i2 >= 2) goto L175;
        o3 = dusk/Cameras.both[i2];
        i4 = o3.getKey();
        if (i4 < 32) goto L106;
        if (i4 > 348) goto L106;
        if (net/minecraft/class_3675.method_15987(class_310.method_22683(), i4) == 0) goto L106;
        goto L107;
          L106:
          L107:
        i5 = 0;
        if (dusk/Cameras.previous[i2] == i4) goto L131;
        dusk/Cameras.previous[i2] = i4;
        i1 = 1;
        goto L162;
          L131:
        if (i5 == 0) goto L162;
        if (dusk/Cameras.down[i2] != 0) goto L162;
        if (class_310.field_1755 != null) goto L162;
        if (class_310.method_1569() == 0) goto L162;
        o3.toggle();
          L162:
        dusk/Cameras.down[i2] = i5;
        i2 += 1;
        goto L58;
          L175:
        if (i1 == 0) goto L182;
        dusk/Dusk.save();
          L182:
        return;
    }
    
    private static /*syn*/ void lambda$static$0(Object object) {
            // stack=1 locals=1 len=4
        if (dusk/Cameras.loading != 0) goto L9;
        dusk/Dusk.save();
          L9:
        return;
    }
    
    static void <clinit>() {
            // stack=4 locals=6 len=66
        new dev/sober/modules/Freelook();
        dusk/Cameras.look = new dev/sober/modules/Freelook();
        new dev/sober/modules/Freecam();
        dusk/Cameras.fly = new dev/sober/modules/Freecam();
        /* new dev/sober/module/Module[] */
        new array[0] = dusk/Cameras.look;
        new array[1] = dusk/Cameras.fly;
        dusk/Cameras.both = new array;
        new prim array[0] = 1;
        new prim array[1] = 1;
        dusk/Cameras.previous = new prim array;
        dusk/Cameras.down = new prim array;
        o0 = dusk/Cameras.both;
        i1 = o0.length;
        i2 = 0;
          L68:
        if (i2 >= i1) goto L130;
        o3 = o0[i2];
        o4 = o3.getSettings().iterator();
          L88:
        if (o4.hasNext() == 0) goto L124;
        o5 = ((dev/sober/setting/Setting) o4.next());
        o5.onChanged([lambda: accept()]);
        goto L88;
          L124:
        i2 += 1;
        goto L68;
          L130:
        return;
    }
}
