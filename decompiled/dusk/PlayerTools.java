// === dusk/PlayerTools   (dusk/PlayerTools.class)
final class PlayerTools extends java/lang/Object {
    static final PlayerTools$Fire fire;
    static final PlayerTools$Roles roles;
    static final AutoTool tool;
    static final FastUse fast;
    static final Module[] items;
    static boolean loading;
    static final int[] keys;
    static final boolean[] down;
    static final boolean[] active;
    static boolean joined;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void register(ModuleManager moduleManager) {
            // stack=2 locals=5 len=20
        o1 = dusk/PlayerTools.items;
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
    
    static float offset(float float) {
            // stack=3 locals=1 len=18
        if (dusk/PlayerTools.fire.isActive() == 0) goto L36;
        goto L37;
          L36:
          L37:
        return float;
    }
    
    static class_2561 label(class_640 class_640, class_2561 class_2561) {
            // stack=4 locals=5 len=59
        if (dusk/PlayerTools.roles.isActive() == 0) goto L13;
        if (class_2561 != null) goto L15;
          L13:
        return class_2561;
          L15:
        o2 = net/minecraft/class_310.method_1551().field_1724;
        if (o2 == null) goto L43;
        if (class_640.method_2966().id().equals(o2.method_5667()) != 0) goto L45;
          L43:
        return class_2561;
          L45:
        o3 = ((dusk/PlayerTools$Rank) dusk/PlayerTools.roles.rank.get());
        switch (o3.ordinal()) {
          // (switch bodies unparsed)
        }
          L100:
        new java/lang/MatchException(null, null);
        throw new java/lang/MatchException(null, null);
          L110:
        goto L137;
          L115:
        goto L137;
          L120:
        goto L137;
          L125:
        goto L137;
          L130:
        goto L137;
          L135:
          L137:
        i4 = 7710719;
        return net/minecraft/class_2561.method_43470('').method_10852(net/minecraft/class_2561.method_43470([lambda: makeConcatWithConstants(java/lang/String.valueOf(o3))]).method_54663(i4)).method_10852(class_2561);
    }
    
    static void load(Properties properties) {
            // stack=4 locals=11 len=76
        dusk/PlayerTools.loading = 1;
        o1 = dusk/PlayerTools.items;
        i2 = o1.length;
        i3 = 0;
          L13:
        if (i3 >= i2) goto L163;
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
        o4.setEnabledSilently(java/lang/Boolean.parseBoolean(properties.getProperty([lambda: makeConcatWithConstants(o5)], 'false')));
        i3 += 1;
        goto L13;
          L163:
        dusk/PlayerTools.loading = 0;
        goto L179;
        o10 = <stack-empty>;
        dusk/PlayerTools.loading = 0;
        throw o10;
          L179:
        return;
    }
    
    static void save(Properties properties) {
            // stack=3 locals=6 len=55
        i1 = 0;
          L2:
        if (i1 >= dusk/PlayerTools.items.length) goto L132;
        o2 = dusk/PlayerTools.items[i1];
        o3 = [lambda: makeConcatWithConstants(o2.name)];
        properties.setProperty([lambda: makeConcatWithConstants(o3)], [lambda: makeConcatWithConstants(o2.getKey())]);
        properties.setProperty([lambda: makeConcatWithConstants(o3)], [lambda: makeConcatWithConstants(o2.isActive())]);
        o4 = o2.getSettings().iterator();
          L77:
        if (o4.hasNext() == 0) goto L126;
        o5 = ((dev/sober/setting/Setting) o4.next());
        properties.setProperty([lambda: makeConcatWithConstants(o3, o5.name)], o5.save().toString());
        goto L77;
          L126:
        i1 += 1;
        goto L2;
          L132:
        return;
    }
    
    static void tick(class_310 class_310) {
            // stack=3 locals=6 len=110
        if (class_310.field_1724 == null) goto L14;
        if (class_310.field_1687 != null) goto L31;
          L14:
        if (dusk/PlayerTools.joined == 0) goto L26;
        dusk/PlayerTools.tool.onGameLeft();
          L26:
        dusk/PlayerTools.joined = 0;
        return;
          L31:
        dusk/PlayerTools.joined = 1;
        i1 = 0;
        i2 = 0;
          L39:
        if (i2 >= dusk/PlayerTools.items.length) goto L182;
        o3 = dusk/PlayerTools.items[i2];
        i4 = o3.getKey();
        if (i4 < 32) goto L90;
        if (i4 > 348) goto L90;
        if (net/minecraft/class_3675.method_15987(class_310.method_22683(), i4) == 0) goto L90;
        goto L91;
          L90:
          L91:
        i5 = 0;
        if (dusk/PlayerTools.keys[i2] == i4) goto L115;
        dusk/PlayerTools.keys[i2] = i4;
        i1 = 1;
        goto L146;
          L115:
        if (i5 == 0) goto L146;
        if (dusk/PlayerTools.down[i2] != 0) goto L146;
        if (class_310.field_1755 != null) goto L146;
        if (class_310.method_1569() == 0) goto L146;
        o3.toggle();
          L146:
        dusk/PlayerTools.down[i2] = i5;
        if (dusk/PlayerTools.active[i2] == o3.isActive()) goto L176;
        dusk/PlayerTools.active[i2] = o3.isActive();
        i1 = 1;
          L176:
        i2 += 1;
        goto L39;
          L182:
        if (i1 == 0) goto L189;
        dusk/Dusk.save();
          L189:
        if (class_310.field_1755 != null) goto L233;
        if (class_310.method_1569() == 0) goto L233;
        if (dusk/PlayerTools.tool.isActive() == 0) goto L218;
        dusk/PlayerTools.tool.onTick();
          L218:
        if (dusk/PlayerTools.fast.isActive() == 0) goto L233;
        dusk/PlayerTools.fast.onTick();
          L233:
        return;
    }
    
    private static /*syn*/ void lambda$static$0(Object object) {
            // stack=1 locals=1 len=4
        if (dusk/PlayerTools.loading != 0) goto L9;
        dusk/Dusk.save();
          L9:
        return;
    }
    
    static void <clinit>() {
            // stack=4 locals=6 len=77
        new dusk/PlayerTools$Fire();
        dusk/PlayerTools.fire = new dusk/PlayerTools$Fire();
        new dusk/PlayerTools$Roles();
        dusk/PlayerTools.roles = new dusk/PlayerTools$Roles();
        new dev/sober/modules/AutoTool();
        dusk/PlayerTools.tool = new dev/sober/modules/AutoTool();
        new dev/sober/modules/FastUse();
        dusk/PlayerTools.fast = new dev/sober/modules/FastUse();
        /* new dev/sober/module/Module[] */
        new array[0] = dusk/PlayerTools.tool;
        new array[1] = dusk/PlayerTools.fast;
        new array[2] = dusk/PlayerTools.fire;
        new array[3] = dusk/PlayerTools.roles;
        dusk/PlayerTools.items = new array;
        o0 = dusk/PlayerTools.items;
        i1 = o0.length;
        i2 = 0;
          L80:
        if (i2 >= i1) goto L142;
        o3 = o0[i2];
        o4 = o3.getSettings().iterator();
          L100:
        if (o4.hasNext() == 0) goto L136;
        o5 = ((dev/sober/setting/Setting) o4.next());
        o5.onChanged([lambda: accept()]);
        goto L100;
          L136:
        i2 += 1;
        goto L80;
          L142:
        dusk/PlayerTools.keys = new prim array;
        dusk/PlayerTools.down = new prim array;
        dusk/PlayerTools.active = new prim array;
        return;
    }
}
