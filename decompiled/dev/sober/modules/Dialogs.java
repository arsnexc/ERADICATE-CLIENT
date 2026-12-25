// === dev/sober/modules/Dialogs   (dev/sober/modules/Dialogs.class)
final class Dialogs extends java/lang/Object {
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static Dialogs$View current(class_310 class_310) {
            // stack=8 locals=10 len=186
        o2 = class_310.field_1755;
        if ((o2 instanceof net/minecraft/class_11473) == 0) goto L20;
        o1 = ((net/minecraft/class_11473) o2);
        goto L22;
          L20:
        return null;
          L22:
        o2 = ((dev/sober/mixin/DialogScreenAccessor) o1).sober$dialog();
        if (o2 != null) goto L38;
        return null;
          L38:
        new java/util/ArrayList();
        o3 = new java/util/ArrayList();
        if ((o2 instanceof net/minecraft/class_11426) == 0) goto L71;
        o4 = ((net/minecraft/class_11426) o2);
        o3.addAll(o4.comp_4317());
          L71:
        if ((o2 instanceof net/minecraft/class_11430) == 0) goto L98;
        o4 = ((net/minecraft/class_11430) o2);
        o3.addAll(o4.method_71698());
          L98:
        if ((o2 instanceof net/minecraft/class_11414) == 0) goto L132;
        o4 = ((net/minecraft/class_11414) o2);
        java/util/Objects.requireNonNull(o3);
        o4.comp_4395().ifPresent([lambda: accept(o3)]);
          L132:
        new java/util/ArrayList(o3.size());
        o4 = new java/util/ArrayList(o3.size());
        o5 = o3.iterator();
          L155:
        if (o5.hasNext() == 0) goto L226;
        o6 = ((net/minecraft/class_11519) o5.next());
        o7 = o6.comp_4390().comp_4298();
        o8 = dev/sober/modules/Dialogs.visibleText(o7);
        new dev/sober/modules/Dialogs$Button(o6, dev/sober/modules/ServerText.normalize(o8), dev/sober/modules/ServerText.key(o8), o7);
        o4.add(new dev/sober/modules/Dialogs$Button(o6, dev/sober/modules/ServerText.normalize(o8), dev/sober/modules/ServerText.key(o8), o7));
        goto L155;
          L226:
        new java/util/ArrayList();
        o5 = new java/util/ArrayList();
        new java/util/ArrayList();
        o6 = new java/util/ArrayList();
        o7 = o2.comp_4305().comp_4304().iterator();
          L260:
        if (o7.hasNext() == 0) goto L362;
        o8 = ((net/minecraft/class_11432) o7.next());
        if ((o8 instanceof net/minecraft/class_11435) == 0) goto L316;
        o9 = ((net/minecraft/class_11435) o8);
        o5.add(dev/sober/modules/ServerText.normalize(dev/sober/modules/Dialogs.visibleText(o9.comp_4330())));
          L316:
        if ((o8 instanceof net/minecraft/class_11434) == 0) goto L359;
        o9 = ((net/minecraft/class_11434) o8);
        o6.add(o9.comp_4324());
        o9.comp_4325().ifPresent([lambda: accept(o5)]);
          L359:
        goto L260;
          L362:
        new java/util/ArrayList();
        o7 = new java/util/ArrayList();
        o8 = o2.comp_4305().comp_4394().iterator();
          L387:
        if (o8.hasNext() == 0) goto L436;
        o9 = ((net/minecraft/class_11424) o8.next());
        if ((o9.comp_4313() instanceof net/minecraft/class_11444) == 0) goto L433;
        o7.add(o9.comp_4312());
          L433:
        goto L387;
          L436:
        new dev/sober/modules/Dialogs$View(o2, dev/sober/modules/ServerText.normalize(dev/sober/modules/Dialogs.visibleText(o2.comp_4305().comp_4301())), o4, o5, o7, o6);
        return new dev/sober/modules/Dialogs$View(o2, dev/sober/modules/ServerText.normalize(dev/sober/modules/Dialogs.visibleText(o2.comp_4305().comp_4301())), o4, o5, o7, o6);
    }
    
    static String visibleText(class_2561 class_2561) {
            // stack=2 locals=2 len=10
        new java/lang/StringBuilder();
        o1 = new java/lang/StringBuilder();
        dev/sober/modules/Dialogs.appendVisible(class_2561, o1);
        return o1.toString();
    }
    
    private static void appendVisible(class_2561 class_2561, StringBuilder sb) {
            // stack=2 locals=4 len=26
        if ((class_2561.method_10851() instanceof net/minecraft/class_11722) != 0) goto L30;
        class_2561.method_10851().method_27659([lambda: accept(sb)]);
          L30:
        o2 = class_2561.method_10855().iterator();
          L42:
        if (o2.hasNext() == 0) goto L69;
        o3 = ((net/minecraft/class_2561) o2.next());
        dev/sober/modules/Dialogs.appendVisible(o3, sb);
        goto L42;
          L69:
        return;
    }
    
    static boolean press(class_310 class_310, Dialogs$View dialogsView, Dialogs$Button dialogsButton, Map map) {
            // stack=5 locals=11 len=88
        o5 = class_310.field_1755;
        if ((o5 instanceof net/minecraft/class_11473) == 0) goto L221;
        o4 = ((net/minecraft/class_11473) o5);
        if (((dev/sober/mixin/DialogScreenAccessor) o4).sober$dialog() == dialogsView.dialog()) goto L40;
        return 0;
          L40:
        new java/util/HashMap();
        o5 = new java/util/HashMap();
        o6 = dialogsView.dialog().comp_4305().comp_4394().iterator();
          L68:
        if (o6.hasNext() == 0) goto L193;
        o7 = ((net/minecraft/class_11424) o6.next());
        o10 = o7.comp_4313();
        if ((o10 instanceof net/minecraft/class_11444) == 0) goto L150;
        o8 = ((net/minecraft/class_11444) o10);
        o5.put(o7.comp_4312(), net/minecraft/class_11521$class_11522.method_72070(((java/lang/String) map.getOrDefault(o7.comp_4312(), o8.comp_4354()))));
        goto L190;
          L150:
        o10 = o7.comp_4313();
        if ((o10 instanceof net/minecraft/class_11437) == 0) goto L190;
        o9 = ((net/minecraft/class_11437) o10);
        o5.put(o7.comp_4312(), dev/sober/modules/Dialogs.booleanValue(o9));
          L190:
        goto L68;
          L193:
        o6 = dialogsButton.raw().comp_4391().flatMap([lambda: apply(o5)]);
        o4.method_72141(o6);
        return 1;
          L221:
        return 0;
    }
    
    static void close(class_310 class_310) {
            // stack=1 locals=3 len=12
        o2 = class_310.field_1755;
        if ((o2 instanceof net/minecraft/class_11473) == 0) goto L21;
        o1 = ((net/minecraft/class_11473) o2);
        o1.method_25419();
          L21:
        return;
    }
    
    private static class_11521$class_11522 booleanValue(class_11437 class_11437) {
            // stack=4 locals=2 len=9
        i1 = class_11437.comp_4333();
        new dev/sober/modules/Dialogs$1(i1, class_11437);
        return new dev/sober/modules/Dialogs$1(i1, class_11437);
    }
    
    private static boolean isGreen(int int) {
            // stack=2 locals=4 len=29
        i1 = int >> 16 & 255;
        i2 = int >> 8 & 255;
        i3 = int & 255;
        if (i2 < 192) goto L49;
        if (i1 >= 144) goto L49;
        if (i3 >= 144) goto L49;
        goto L50;
          L49:
          L50:
        return 0;
    }
    
    private static /*syn*/ Optional lambda$press$2(Map map, class_11521 class_11521) {
            // stack=2 locals=2 len=4
        return class_11521.method_72068(map);
    }
    
    private static /*syn*/ Optional lambda$appendVisible$1(StringBuilder sb, String s) {
            // stack=2 locals=2 len=6
        sb.append(s);
        return java/util/Optional.empty();
    }
    
    private static /*syn*/ void lambda$current$0(List list, class_11435 class_11435) {
            // stack=2 locals=2 len=8
        list.add(dev/sober/modules/ServerText.normalize(dev/sober/modules/Dialogs.visibleText(class_11435.comp_4330())));
        return;
    }
}
