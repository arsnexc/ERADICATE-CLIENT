// === dev/sober/gui/ScWidgets   (dev/sober/gui/ScWidgets.class)
final class ScWidgets extends java/lang/Object {
    private static final String SANS;
    private static final String SANS_LIGHT;
    private static final String MONO;
    private static final String[] DIRS;
    private static final int WHITE;
    private static final int SOFT;
    private static final int MUTED;
    private static final int TINT;
    private static final float MIN_SCALE;
    private static final float MAX_SCALE;
    private static final List WIDGETS;
    private static final List EXTRA;
    private static final Map EXTRA_ON;
    private static final Map SLIDE;
    private static final Map SAVED_ON;
    private static ScWidget dragging;
    private static ScSpotify volumeDrag;
    private static long lastVolumeSend;
    private static float grabDX;
    private static float grabDY;
    private static int lastSW;
    private static int lastSH;
    private static long lastFrame;
    private static boolean nameBroken;
    private static boolean effectsBroken;
    private static boolean pingBroken;
    private static final int CHIP_H;
    private static final int PAD;
    static final String MC_FONT;
    
    static void remember(Module module) {
            // stack=2 locals=1 len=5
        dev/sober/gui/ScWidgets.EXTRA.add(module);
        return;
    }
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static List create() {
            // stack=3 locals=2 len=79
        if (dev/sober/gui/ScWidgets.WIDGETS.isEmpty() == 0) goto L206;
        new dev/sober/modules/sc/ScWatermark();
        dev/sober/gui/ScWidgets.WIDGETS.add(new dev/sober/modules/sc/ScWatermark());
        new dev/sober/modules/sc/ScFps();
        dev/sober/gui/ScWidgets.WIDGETS.add(new dev/sober/modules/sc/ScFps());
        new dev/sober/modules/sc/ScPing();
        dev/sober/gui/ScWidgets.WIDGETS.add(new dev/sober/modules/sc/ScPing());
        new dev/sober/modules/sc/ScTps();
        dev/sober/gui/ScWidgets.WIDGETS.add(new dev/sober/modules/sc/ScTps());
        new dev/sober/modules/sc/ScSpeed();
        dev/sober/gui/ScWidgets.WIDGETS.add(new dev/sober/modules/sc/ScSpeed());
        new dev/sober/modules/sc/ScCoords();
        dev/sober/gui/ScWidgets.WIDGETS.add(new dev/sober/modules/sc/ScCoords());
        new dev/sober/modules/sc/ScClock();
        dev/sober/gui/ScWidgets.WIDGETS.add(new dev/sober/modules/sc/ScClock());
        new dev/sober/modules/sc/ScModuleList();
        dev/sober/gui/ScWidgets.WIDGETS.add(new dev/sober/modules/sc/ScModuleList());
        new dev/sober/modules/sc/ScEffects();
        dev/sober/gui/ScWidgets.WIDGETS.add(new dev/sober/modules/sc/ScEffects());
        new dev/sober/modules/sc/ScSpotify();
        dev/sober/gui/ScWidgets.WIDGETS.add(new dev/sober/modules/sc/ScSpotify());
        o0 = dev/sober/gui/ScWidgets.WIDGETS.iterator();
          L180:
        if (o0.hasNext() == 0) goto L206;
        o1 = ((dev/sober/modules/sc/ScWidget) o0.next());
        o1.resetLayout();
        goto L180;
          L206:
        return java/util/List.copyOf(dev/sober/gui/ScWidgets.WIDGETS);
    }
    
    static void render(class_332 class_332) {
            // stack=5 locals=16 len=174
        o1 = net/minecraft/class_310.method_1551();
        if (o1.field_1724 != null) goto L12;
        return;
          L12:
        i2 = (o1.field_1755 instanceof net/minecraft/class_408);
        if (i2 != 0) goto L42;
        if (o1.field_1690 == null) goto L42;
        if (o1.field_1690.field_1842 == 0) goto L42;
        return;
          L42:
        if (i2 != 0) goto L55;
        if (dev/sober/gui/ScWidgets.dragging == null) goto L55;
        dev/sober/gui/ScWidgets.endDrag();
          L55:
        l3 = java/lang/System.nanoTime();
        // lcmp dev/sober/gui/ScWidgets.lastFrame <=> 0L
        if (cmp != 0) goto L71;
        goto L85;
          L71:
          L85:
        f5 = java/lang/Math.min(4.0, (float) l3 - dev/sober/gui/ScWidgets.lastFrame / 16666667.0);
        dev/sober/gui/ScWidgets.lastFrame = l3;
        i6 = class_332.method_51421();
        i7 = class_332.method_51443();
        dev/sober/gui/ScWidgets.lastSW = i6;
        dev/sober/gui/ScWidgets.lastSH = i7;
        i8 = 0;
        o9 = dev/sober/gui/ScWidgets.WIDGETS.iterator();
          L126:
        if (o9.hasNext() == 0) goto L311;
        o10 = ((dev/sober/modules/sc/ScWidget) o9.next());
        i11 = o10.isActive();
        o12 = ((java/lang/Boolean) dev/sober/gui/ScWidgets.SAVED_ON.get(o10));
        if (o12 == null) goto L188;
        if (o12.booleanValue() == i11) goto L188;
        i8 = 1;
          L188:
        dev/sober/gui/ScWidgets.SAVED_ON.put(o10, java/lang/Boolean.valueOf(i11));
        if (i11 != 0) goto L212;
        goto L126;
          L212:
        if (dev/sober/gui/ScWidgets.measure(o10, o1, i2, f5) != 0) goto L227;
        goto L126;
          L227:
        o13 = dev/sober/gui/ScWidgets.box(o10, i6, i7);
        o14 = class_332.method_51448();
        o14.pushMatrix();
        o14.translate(o13[0], o13[1]);
        o14.scale(o10.scale, o10.scale);
        dev/sober/gui/ScWidgets.draw(o10, class_332, o1, i2);
        o14.popMatrix();
        goto L308;
        o15 = 1.0f;
        o14.popMatrix();
        throw o15;
          L308:
        goto L126;
          L311:
        o9 = dev/sober/gui/ScWidgets.EXTRA.iterator();
          L321:
        if (o9.hasNext() == 0) goto L391;
        o10 = ((dev/sober/module/Module) o9.next());
        i11 = o10.isActive();
        o12 = ((java/lang/Boolean) dev/sober/gui/ScWidgets.EXTRA_ON.put(o10, java/lang/Boolean.valueOf(i11)));
        if (o12 == null) goto L388;
        if (o12.booleanValue() == i11) goto L388;
        i8 = 1;
          L388:
        goto L321;
          L391:
        if (i8 == 0) goto L399;
        dev/sober/gui/ScWidgets.save();
          L399:
        return;
    }
    
    static void editor(class_332 class_332, int int, int int2) {
            // stack=8 locals=16 len=258
        o3 = net/minecraft/class_310.method_1551();
        if (dev/sober/gui/ScWidgets.volumeDrag == null) goto L106;
        i4 = 0;
        if (org/lwjgl/glfw/GLFW.glfwGetMouseButton(o3.method_22683().method_4490(), 0) != 1) goto L32;
        goto L33;
          L32:
          L33:
        i4 = 0;
        goto L40;
        o5 = 1;
          L40:
        if (i4 == 0) goto L102;
        o5 = dev/sober/gui/ScWidgets.box(dev/sober/gui/ScWidgets.volumeDrag, dev/sober/gui/ScWidgets.lastSW, dev/sober/gui/ScWidgets.lastSH);
        l6 = java/lang/System.currentTimeMillis();
        // lcmp l6 - dev/sober/gui/ScWidgets.lastVolumeSend <=> 90
        if (cmp <= 0) goto L99;
        dev/sober/gui/ScSpotifyCard.volumeAt((float) int - o5[0] / dev/sober/gui/ScWidgets.volumeDrag.scale);
        dev/sober/gui/ScWidgets.lastVolumeSend = l6;
          L99:
        goto L106;
          L102:
        dev/sober/gui/ScWidgets.volumeDrag = null;
          L106:
        if (dev/sober/gui/ScWidgets.dragging == null) goto L245;
        i4 = 1;
        if (org/lwjgl/glfw/GLFW.glfwGetMouseButton(o3.method_22683().method_4490(), 0) != 1) goto L134;
        goto L135;
          L134:
          L135:
        i4 = 0;
        goto L142;
        o5 = 1;
          L142:
        if (i4 == 0) goto L242;
        o5 = dev/sober/gui/ScWidgets.dragging.w * dev/sober/gui/ScWidgets.dragging.scale;
        l6 = dev/sober/gui/ScWidgets.dragging.h * dev/sober/gui/ScWidgets.dragging.scale;
        f7 = dev/sober/gui/ScWidgets.clamp((float) int - dev/sober/gui/ScWidgets.grabDX, 0.0f, java/lang/Math.max(0.0f, (float) dev/sober/gui/ScWidgets.lastSW - o5));
        f8 = dev/sober/gui/ScWidgets.clamp((float) int2 - dev/sober/gui/ScWidgets.grabDY, 0.0f, java/lang/Math.max(0.0f, (float) dev/sober/gui/ScWidgets.lastSH - l6));
        dev/sober/gui/ScWidgets.place(dev/sober/gui/ScWidgets.dragging, f7, f8, dev/sober/gui/ScWidgets.lastSW, dev/sober/gui/ScWidgets.lastSH);
        goto L245;
          L242:
        dev/sober/gui/ScWidgets.endDrag();
          L245:
        i4 = dev/sober/gui/ScWidgets.hit(int, int2);
        o5 = dev/sober/gui/ScWidgets.WIDGETS.iterator();
          L262:
        if (o5.hasNext() == 0) goto L556;
        l6 = ((dev/sober/modules/sc/ScWidget) o5.next());
        if (l6.isActive() != 0) goto L295;
        goto L262;
          L295:
        f7 = dev/sober/gui/ScWidgets.box(l6, dev/sober/gui/ScWidgets.lastSW, dev/sober/gui/ScWidgets.lastSH);
        f8 = java/lang/Math.round(f7[0]) - 2;
        i9 = java/lang/Math.round(f7[1]) - 2;
        i10 = java/lang/Math.round(l6.w * l6.scale) + 4;
        i11 = java/lang/Math.round(l6.h * l6.scale) + 4;
        if (l6 != dev/sober/gui/ScWidgets.dragging) goto L380;
        goto L396;
          L380:
        if (l6 != i4) goto L393;
        goto L396;
          L393:
          L396:
        i12 = 1358954495;
        dev/sober/gui/Smooth.outline(class_332, f8, i9, i10, i11, java/lang/Math.round(9.0 * l6.scale) + 2, i12);
        if (l6 == i4) goto L441;
        if (l6 != dev/sober/gui/ScWidgets.dragging) goto L553;
          L441:
        o13 = [lambda: makeConcatWithConstants(l6.name, java/lang/Math.round(l6.scale * 100.0))];
        f14 = dev/sober/gui/ScWidgets.width(o13, 'geist-medium.ttf', 6.0, 0.0f);
        if (i9 - 11 >= 0) goto L497;
        goto L502;
          L497:
          L502:
        i15 = i9 - 11;
        dev/sober/gui/Smooth.rect(class_332, f8, i15, java/lang/Math.round(f14 + 8.0), 10, 4, -1342177280);
        dev/sober/gui/ScWidgets.text(class_332, o13, 'geist-medium.ttf', (float) f8 + 4, (float) i15 + 7.0, 6.0, 0.0f, 1);
          L553:
        goto L262;
          L556:
        return;
    }
    
    static boolean grab(int int, int int2) {
            // stack=3 locals=7 len=70
        o2 = dev/sober/gui/ScWidgets.hit(int, int2);
        if (o2 != null) goto L12;
        return 0;
          L12:
        o3 = dev/sober/gui/ScWidgets.box(o2, dev/sober/gui/ScWidgets.lastSW, dev/sober/gui/ScWidgets.lastSH);
        if ((o2 instanceof dev/sober/modules/sc/ScSpotify) == 0) goto L91;
        o4 = ((dev/sober/modules/sc/ScSpotify) o2);
        f5 = (float) int - o3[0] / o2.scale;
        f6 = (float) int2 - o3[1] / o2.scale;
        if (dev/sober/gui/ScSpotifyCard.click(o4, f5, f6) == 0) goto L91;
        if (dev/sober/gui/ScSpotifyCard.overVolume(f5, f6) == 0) goto L89;
        dev/sober/gui/ScWidgets.volumeDrag = o4;
          L89:
        return 1;
          L91:
        dev/sober/gui/ScWidgets.dragging = o2;
        dev/sober/gui/ScWidgets.grabDX = (float) int - o3[0];
        dev/sober/gui/ScWidgets.grabDY = (float) int2 - o3[1];
        return 1;
    }
    
    static boolean scroll(int int, int int2, double double) {
            // stack=7 locals=10 len=135
        o4 = dev/sober/gui/ScWidgets.hit(int, int2);
        if (o4 != null) goto L14;
        return 0;
          L14:
        o5 = dev/sober/gui/ScWidgets.box(o4, dev/sober/gui/ScWidgets.lastSW, dev/sober/gui/ScWidgets.lastSH);
        if ((o4 instanceof dev/sober/modules/sc/ScSpotify) == 0) goto L90;
        o6 = ((dev/sober/modules/sc/ScSpotify) o4);
        f7 = (float) int - o5[0] / o4.scale;
        f8 = (float) int2 - o5[1] / o4.scale;
        if (dev/sober/gui/ScSpotifyCard.overVolume(f7, f8) == 0) goto L90;
        dev/sober/gui/ScSpotifyCard.scrollVolume(o6, double);
        return 1;
          L90:
        o6 = o5[0] + o4.w * o4.scale / 2.0f;
        f7 = o5[1] + o4.h * o4.scale / 2.0f;
        o4.scale = dev/sober/gui/ScWidgets.clamp((float) java/lang/Math.round(o4.scale + (float) double * 0.10000000149011612 * 10.0) / 10.0, 0.5, 3.0);
        f8 = o4.w * o4.scale;
        f9 = o4.h * o4.scale;
        dev/sober/gui/ScWidgets.place(o4, dev/sober/gui/ScWidgets.clamp(o6 - f8 / 2.0f, 0.0f, java/lang/Math.max(0.0f, (float) dev/sober/gui/ScWidgets.lastSW - f8)), dev/sober/gui/ScWidgets.clamp(f7 - f9 / 2.0f, 0.0f, java/lang/Math.max(0.0f, (float) dev/sober/gui/ScWidgets.lastSH - f9)), dev/sober/gui/ScWidgets.lastSW, dev/sober/gui/ScWidgets.lastSH);
        dev/sober/gui/ScWidgets.save();
        return 1;
    }
    
    private static ScWidget hit(int int, int int2) {
            // stack=4 locals=5 len=72
        i2 = dev/sober/gui/ScWidgets.WIDGETS.size() - 1;
          L11:
        if (i2 < 0) goto L127;
        o3 = ((dev/sober/modules/sc/ScWidget) dev/sober/gui/ScWidgets.WIDGETS.get(i2));
        if (o3.isActive() == 0) goto L121;
        if (Float.compare(o3.w, 0.0f) > 0) goto L47;
        goto L121;
          L47:
        o4 = dev/sober/gui/ScWidgets.box(o3, dev/sober/gui/ScWidgets.lastSW, dev/sober/gui/ScWidgets.lastSH);
        if (Float.compare((float) int, o4[0]) < 0) goto L121;
        if (Float.compare((float) int2, o4[1]) < 0) goto L121;
        if (Float.compare((float) int, o4[0] + o3.w * o3.scale) > 0) goto L121;
        if (Float.compare((float) int2, o4[1] + o3.h * o3.scale) > 0) goto L121;
        return o3;
          L121:
        i2 += 255;
        goto L11;
          L127:
        return null;
    }
    
    private static void endDrag() {
            // stack=1 locals=0 len=4
        dev/sober/gui/ScWidgets.dragging = null;
        dev/sober/gui/ScWidgets.save();
        return;
    }
    
    private static float[] box(ScWidget scWidget, int int, int int2) {
            // stack=8 locals=7 len=67
        f3 = scWidget.w * scWidget.scale;
        f4 = scWidget.h * scWidget.scale;
        if (scWidget.right == 0) goto L40;
        goto L44;
          L40:
          L44:
        f5 = scWidget.edgeX;
        if (scWidget.bottom == 0) goto L66;
        goto L70;
          L66:
          L70:
        f6 = scWidget.edgeY;
        new prim array[0] = dev/sober/gui/ScWidgets.clamp(f5, 0.0f, java/lang/Math.max(0.0f, (float) int - f3));
        new prim array[1] = dev/sober/gui/ScWidgets.clamp(f6, 0.0f, java/lang/Math.max(0.0f, (float) int2 - f4));
        return new prim array;
    }
    
    private static void place(ScWidget scWidget, float float, float float2, int int, int int2) {
            // stack=4 locals=7 len=71
        f5 = scWidget.w * scWidget.scale;
        f6 = scWidget.h * scWidget.scale;
        if (Float.compare(float + f5 / 2.0f, (float) int / 2.0f) <= 0) goto L41;
        goto L42;
          L41:
          L42:
        1.right = 0;
        if (Float.compare(float2 + f6 / 2.0f, (float) int2 / 2.0f) <= 0) goto L65;
        goto L66;
          L65:
          L66:
        1.bottom = 0;
        if (scWidget.right == 0) goto L87;
        goto L88;
          L87:
          L88:
        (float) int - float - f5.edgeX = float;
        if (scWidget.bottom == 0) goto L110;
        goto L111;
          L110:
          L111:
        (float) int2 - float2 - f6.edgeY = float2;
        return;
    }
    
    private static boolean measure(ScWidget scWidget, class_310 class_310, boolean boolean, float float) {
            // stack=6 locals=11 len=281
        if ((scWidget instanceof dev/sober/modules/sc/ScSpotify) == 0) goto L46;
        o4 = ((dev/sober/modules/sc/ScSpotify) scWidget);
        dev/sober/music/SpotifyLink.start();
        if (dev/sober/music/SpotifyLink.connected != 0) goto L28;
        if (boolean != 0) goto L28;
        return 0;
          L28:
        scWidget.w = 172.0;
        scWidget.h = dev/sober/gui/ScSpotifyCard.height(o4);
        return 1;
          L46:
        if ((scWidget instanceof dev/sober/modules/sc/ScWatermark) == 0) goto L179;
        o4 = ((dev/sober/modules/sc/ScWatermark) scWidget);
        f5 = dev/sober/gui/ScWidgets.logoWidth(14.0);
        if (((java/lang/Boolean) o4.showName.get()).booleanValue() == 0) goto L94;
        goto L95;
          L94:
          L95:
        o6 = null;
        if (o6 != null) goto L121;
        goto L133;
          L121:
          L133:
        f7 = java/lang/Math.max(0.0f, dev/sober/gui/ScWidgets.width(o6, 'robotomono-medium.ttf', 6.400000095367432, 0.0f));
        scWidget.w = 9.0 + f5 + 8.0 + f7 + 11.0;
        if (o6 != null) goto L171;
        goto L174;
          L171:
          L174:
        24.0.h = 31.0;
        return 1;
          L179:
        if ((scWidget instanceof dev/sober/modules/sc/ScModuleList) == 0) goto L366;
        o4 = ((dev/sober/modules/sc/ScModuleList) scWidget);
        f5 = dev/sober/gui/ScWidgets.shownModules(o4, float);
        if (f5.isEmpty() == 0) goto L246;
        if (boolean != 0) goto L216;
        return 0;
          L216:
        scWidget.w = dev/sober/gui/ScWidgets.width('Module List', 'geist-medium.ttf', 6.800000190734863, 0.0f) + 12.0;
        scWidget.h = 22.0;
        return 1;
          L246:
        o6 = 0.0f;
        f7 = 0.0f;
        o8 = f5.iterator();
          L261:
        if (o8.hasNext() == 0) goto L344;
        o9 = ((dev/sober/module/Module) o8.next());
        f10 = dev/sober/gui/ScWidgets.ease(((java/lang/Float) dev/sober/gui/ScWidgets.SLIDE.get(o9)));
        o6 = java/lang/Math.max(o6, dev/sober/gui/ScWidgets.rowWidth(o9, ((java/lang/Boolean) o4.info.get()).booleanValue()) * f10);
        f7 = f7 + 11.0 * f10;
        goto L261;
          L344:
        scWidget.w = o6 + 12.0;
        scWidget.h = f7 + 10.0;
        return 1;
          L366:
        if ((scWidget instanceof dev/sober/modules/sc/ScEffects) == 0) goto L548;
        o4 = dev/sober/gui/ScWidgets.effectRows(class_310);
        if (o4.isEmpty() == 0) goto L425;
        if (boolean != 0) goto L395;
        return 0;
          L395:
        scWidget.w = dev/sober/gui/ScWidgets.width('Effects', 'geist-medium.ttf', 6.599999904632568, 0.0f) + 12.0;
        scWidget.h = 22.0;
        return 1;
          L425:
        f5 = 0.0f;
        o6 = 0.0f;
        f7 = o4.iterator();
          L440:
        if (f7.hasNext() == 0) goto L507;
        o8 = (([Ljava/lang/String;) f7.next());
        f5 = java/lang/Math.max(f5, dev/sober/gui/ScWidgets.width(o8[0], 'geist-medium.ttf', 6.599999904632568, 0.0f));
        o6 = java/lang/Math.max(o6, dev/sober/gui/ScWidgets.width(o8[1], 'robotomono-medium.ttf', 6.300000190734863, 0.0f));
        goto L440;
          L507:
        scWidget.w = 6.0 + f5 + 12.0 + o6 + 6.0;
        scWidget.h = (float) o4.size() * 11 + 10;
        return 1;
          L548:
        o4 = dev/sober/gui/ScWidgets.chip(scWidget, class_310);
        if (o4 != null) goto L562;
        return 0;
          L562:
        scWidget.w = 7.0 + dev/sober/gui/ScWidgets.width(o4[0], 'geist-medium.ttf', 6.5, 0.0f) + 6.0 + dev/sober/gui/ScWidgets.width(o4[1], 'robotomono-medium.ttf', 6.599999904632568, 0.0f) + 7.0;
        scWidget.h = 15.0;
        return 1;
    }
    
    private static void draw(ScWidget scWidget, class_332 class_332, class_310 class_310, boolean boolean) {
            // stack=9 locals=18 len=435
        i4 = java/lang/Math.round(scWidget.w);
        i5 = java/lang/Math.round(scWidget.h);
        f6 = scWidget.glassStrength();
        if ((scWidget instanceof dev/sober/modules/sc/ScSpotify) == 0) goto L66;
        o7 = ((dev/sober/modules/sc/ScSpotify) scWidget);
        dev/sober/gui/ScWidgets.glass(class_332, 0, 0, i4, i5, 10, f6);
        dev/sober/gui/ScSpotifyCard.draw(class_332, o7, i4, i5, scWidget.scale);
        return;
          L66:
        if ((scWidget instanceof dev/sober/modules/sc/ScWatermark) == 0) goto L281;
        o7 = ((dev/sober/modules/sc/ScWatermark) scWidget);
        dev/sober/gui/ScWidgets.glass(class_332, 0, 0, i4, i5, 9, f6);
        f8 = 14.0;
        f9 = dev/sober/gui/ScWidgets.logoWidth(f8);
        o10 = dev/sober/gui/BrandTextures.fit('sc_logo', f8 * dev/sober/gui/Smooth.pixelsPerUnit(class_332) * 2.0f * scWidget.scale);
        if (o10 == null) goto L154;
        dev/sober/gui/SoberScreen.image(class_332, o10, 9.0, (float) i5 - f8 / 2.0f, f9, f8, 1);
          L154:
        i11 = java/lang/Math.round(9.0 + f9 + 8.0);
        dev/sober/gui/Smooth.rect(class_332, i11 - 5, 7, 1, i5 - 14, 0, 654311423);
        if (((java/lang/Boolean) o7.showName.get()).booleanValue() == 0) goto L216;
        goto L217;
          L216:
          L217:
        o12 = null;
        if (o12 != null) goto L240;
        goto L243;
          L240:
          L243:
        dev/sober/gui/ScWidgets.shadowed('SoberClient', 'geist-semibold.ttf', (float) i11, 15.0, 13.0, 8.0, 0.20000000298023224, 1);
        if (o12 == null) goto L280;
        dev/sober/gui/ScWidgets.shadowed(class_332, o12, 'robotomono-medium.ttf', (float) i11, 23.5, 6.400000095367432, 0.0f, -5656643);
          L280:
        return;
          L281:
        if ((scWidget instanceof dev/sober/modules/sc/ScModuleList) == 0) goto L596;
        o7 = ((dev/sober/modules/sc/ScModuleList) scWidget);
        dev/sober/gui/ScWidgets.glass(class_332, 0, 0, i4, i5, 8, f6);
        f8 = dev/sober/gui/ScWidgets.shownModules(o7, 0.0f);
        if (f8.isEmpty() == 0) goto L350;
        dev/sober/gui/ScWidgets.shadowed(class_332, 'Module List', 'geist-medium.ttf', 6.0, 14.0, 6.800000190734863, 0.0f, -5656643);
        return;
          L350:
        f9 = ((java/lang/Boolean) o7.info.get()).booleanValue();
        o10 = 5.0;
        i11 = f8.iterator();
          L380:
        if (i11.hasNext() == 0) goto L595;
        o12 = ((dev/sober/module/Module) i11.next());
        f13 = dev/sober/gui/ScWidgets.ease(((java/lang/Float) dev/sober/gui/ScWidgets.SLIDE.get(o12)));
        i14 = java/lang/Math.round(255.0 * f13);
        f15 = dev/sober/gui/ScWidgets.rowWidth(o12, f9);
        if (scWidget.right == 0) goto L468;
        goto L480;
          L468:
          L480:
        f16 = 6.0 - 1.0f - f13 * 14.0;
        dev/sober/gui/ScWidgets.shadowed(class_332, o12.name, 'geist-medium.ttf', f16, o10 + 6.599999904632568, 6.800000190734863, 0.0f, dev/sober/gui/ScWidgets.alpha(1, i14));
        if (f9 == 0) goto L525;
        goto L526;
          L525:
          L526:
        o17 = null;
        if (o17 == null) goto L581;
        dev/sober/gui/ScWidgets.shadowed(class_332, o17, 'robotomono-medium.ttf', f16 + dev/sober/gui/ScWidgets.width(o12.name, 'geist-medium.ttf', 6.800000190734863, 0.0f) + 4.0, o10 + 6.599999904632568, 6.099999904632568, 0.0f, dev/sober/gui/ScWidgets.alpha(-5656643, i14));
          L581:
        o10 = o10 + 11.0 * f13;
        goto L380;
          L595:
        return;
          L596:
        if ((scWidget instanceof dev/sober/modules/sc/ScEffects) == 0) goto L826;
        dev/sober/gui/ScWidgets.glass(class_332, 0, 0, i4, i5, 8, f6);
        o7 = dev/sober/gui/ScWidgets.effectRows(class_310);
        if (o7.isEmpty() == 0) goto L657;
        dev/sober/gui/ScWidgets.shadowed(class_332, 'Effects', 'geist-medium.ttf', 6.0, 14.0, 6.599999904632568, 0.0f, -5656643);
        return;
          L657:
        // lcmp java/lang/System.currentTimeMillis() / 400 % 2 <=> 0L
        if (cmp != 0) goto L677;
        goto L678;
          L677:
          L678:
        f8 = 0;
        f9 = 5.0;
        o10 = o7.iterator();
          L694:
        if (o10.hasNext() == 0) goto L825;
        i11 = (([Ljava/lang/String;) o10.next());
        dev/sober/gui/ScWidgets.shadowed(class_332, i11[0], 'geist-medium.ttf', 6.0, f9 + 6.599999904632568, 6.599999904632568, 0.0f, 1);
        o12 = dev/sober/gui/ScWidgets.width(i11[1], 'robotomono-medium.ttf', 6.300000190734863, 0.0f);
        if (i11[2].equals('1') == 0) goto L808;
        if (f8 == 0) goto L808;
        goto L811;
          L808:
          L811:
        dev/sober/gui/ScWidgets.shadowed(i11[1], 'robotomono-medium.ttf', (float) i4 - 6 - o12, f9 + 6.599999904632568, 6.300000190734863, 0.0f, -5656643, -1775634);
        f9 = f9 + 11.0;
        goto L694;
          L825:
        return;
          L826:
        o7 = dev/sober/gui/ScWidgets.chip(scWidget, class_310);
        if (o7 != null) goto L839;
        return;
          L839:
        dev/sober/gui/ScWidgets.glass(class_332, 0, 0, i4, i5, 7, f6);
        dev/sober/gui/ScWidgets.shadowed(class_332, o7[0], 'geist-medium.ttf', 7.0, 10.0, 6.5, 0.0f, -5656643);
        f8 = dev/sober/gui/ScWidgets.width(o7[1], 'robotomono-medium.ttf', 6.599999904632568, 0.0f);
        dev/sober/gui/ScWidgets.shadowed(class_332, o7[1], 'robotomono-medium.ttf', (float) i4 - 7 - f8, 10.100000381469727, 6.599999904632568, 0.0f, -1775634);
        return;
    }
    
    private static String[] chip(ScWidget scWidget, class_310 class_310) {
            // stack=10 locals=5 len=189
        o2 = class_310.field_1724;
        if ((scWidget instanceof dev/sober/modules/sc/ScFps) == 0) goto L33;
        /* new java/lang/String[] */
        new array[0] = 'FPS';
        new array[1] = java/lang/Integer.toString(class_310.method_47599());
        return new array;
          L33:
        if ((scWidget instanceof dev/sober/modules/sc/ScPing) == 0) goto L76;
        i3 = dev/sober/gui/ScWidgets.ping(class_310, o2);
        /* new java/lang/String[] */
        new array[0] = 'Ping';
        if (i3 >= 0) goto L68;
        goto L74;
          L68:
          L74:
        1['--'] = [lambda: makeConcatWithConstants(i3)];
        return new array;
          L76:
        if ((scWidget instanceof dev/sober/modules/sc/ScTps) == 0) goto L133;
        i3 = dev/sober/gui/ScWidgets$Metrics.tps();
        /* new java/lang/String[] */
        new array[0] = 'TPS';
        if (Double.compare(i3, 0.0) > 0) goto L111;
        goto L131;
          L111:
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(i3);
          L131:
        '--'[java/util/Locale.ROOT] = java/lang/String.format('%.1f', 1, new array);
        return 1;
          L133:
        if ((scWidget instanceof dev/sober/modules/sc/ScSpeed) == 0) goto L177;
        /* new java/lang/String[] */
        new array[0] = 'Speed';
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(dev/sober/gui/ScWidgets$Metrics.bps(o2));
        1[java/util/Locale.ROOT] = java/lang/String.format('%.1f b/s', 1, new array);
        return new array;
          L177:
        if ((scWidget instanceof dev/sober/modules/sc/ScCoords) == 0) goto L291;
        i3 = ((dev/sober/modules/sc/ScCoords) scWidget);
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf((int) java/lang/Math.floor(o2.method_23317()));
        new array[1] = java/lang/Integer.valueOf((int) java/lang/Math.floor(o2.method_23318()));
        new array[2] = java/lang/Integer.valueOf((int) java/lang/Math.floor(o2.method_23321()));
        o4 = java/lang/String.format('%d  %d  %d', 3, new array);
        if (((java/lang/Boolean) i3.facing.get()).booleanValue() == 0) goto L275;
        o4 = [lambda: makeConcatWithConstants(o4, dev/sober/gui/ScWidgets.facing(o2))];
          L275:
        /* new java/lang/String[] */
        new array[0] = 'XYZ';
        new array[1] = o4;
        return new array;
          L291:
        if ((scWidget instanceof dev/sober/modules/sc/ScClock) == 0) goto L361;
        i3 = ((dev/sober/modules/sc/ScClock) scWidget);
        if (((java/lang/Boolean) i3.twelveHour.get()).booleanValue() == 0) goto L331;
        goto L337;
          L331:
          L337:
        o4 = java/time/format/DateTimeFormatter.ofPattern('HH:mm');
        /* new java/lang/String[] */
        new array[0] = 'Time';
        new array[1] = java/time/LocalTime.now().format(o4);
        return new array;
          L361:
        return null;
    }
    
    private static List shownModules(ScModuleList scModuleList, float float) {
            // stack=5 locals=7 len=111
        new java/util/ArrayList();
        o2 = new java/util/ArrayList();
        o3 = dev/sober/SoberClient.MODULES.all().iterator();
          L20:
        if (o3.hasNext() == 0) goto L199;
        o4 = ((dev/sober/module/Module) o3.next());
        if (o4.isActive() == 0) goto L68;
        if (o4.showInHud() == 0) goto L68;
        if ((o4 instanceof dev/sober/modules/sc/ScWidget) != 0) goto L68;
        goto L69;
          L68:
          L69:
        i5 = 0;
        f6 = ((java/lang/Float) dev/sober/gui/ScWidgets.SLIDE.getOrDefault(o4, java/lang/Float.valueOf(0.0f))).floatValue();
        if (Float.compare(float, 0.0f) <= 0) goto L178;
        if (i5 == 0) goto L110;
        goto L111;
          L110:
          L111:
        f6 = 1.0f + 0.0f - f6 * java/lang/Math.min(1.0f, 0.2199999988079071 * float);
        if (i5 == 0) goto L138;
        goto L139;
          L138:
          L139:
        if (Float.compare(java/lang/Math.abs(1.0f - 0.0f), 0.009999999776482582) >= 0) goto L162;
        if (i5 == 0) goto L159;
        goto L160;
          L159:
          L160:
        f6 = 0.0f;
          L162:
        dev/sober/gui/ScWidgets.SLIDE.put(o4, java/lang/Float.valueOf(f6));
          L178:
        if (Float.compare(f6, 0.009999999776482582) <= 0) goto L196;
        o2.add(o4);
          L196:
        goto L20;
          L199:
        o3 = ((java/lang/Boolean) scModuleList.info.get()).booleanValue();
        if (scModuleList.sort.get() != dev/sober/modules/sc/ScModuleList$Sort.Alphabetical) goto L243;
        o2.sort(java/util/Comparator.comparing([lambda: apply()]));
        goto L258;
          L243:
        o2.sort(java/util/Comparator.comparingDouble([lambda: applyAsDouble(o3)]));
          L258:
        return o2;
    }
    
    private static float rowWidth(Module module, boolean boolean) {
            // stack=5 locals=4 len=28
        f2 = dev/sober/gui/ScWidgets.width(module.name, 'geist-medium.ttf', 6.800000190734863, 0.0f);
        if (boolean == 0) goto L26;
        goto L27;
          L26:
          L27:
        o3 = null;
        if (o3 == null) goto L49;
        f2 = f2 + dev/sober/gui/ScWidgets.width(o3, 'robotomono-medium.ttf', 6.099999904632568, 0.0f) + 4.0;
          L49:
        return f2;
    }
    
    private static String info(Module module) {
            // stack=1 locals=2 len=15
        o1 = module.getInfoString();
        if (o1 == null) goto L16;
        if (o1.isBlank() == 0) goto L20;
          L16:
        goto L21;
          L20:
          L21:
        return o1;
        o1 = null;
        return null;
    }
    
    private static List effectRows(class_310 class_310) {
            // stack=7 locals=9 len=103
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        if (dev/sober/gui/ScWidgets.effectsBroken == 0) goto L16;
        return o1;
          L16:
        o2 = class_310.field_1724.method_6026();
        goto L34;
        o3 = <stack-empty>;
        dev/sober/gui/ScWidgets.effectsBroken = 1;
        return o1;
          L34:
        if (o2 != null) goto L40;
        return o1;
          L40:
        o3 = o2.iterator();
          L47:
        if (o3.hasNext() == 0) goto L210;
        o4 = ((net/minecraft/class_1293) o3.next());
        o5 = dev/sober/gui/ScWidgets.effectName(o4);
        i6 = o4.method_5578();
        if (i6 <= 0) goto L102;
        o5 = [lambda: makeConcatWithConstants(o5, dev/sober/gui/ScWidgets.roman(i6 + 1))];
          L102:
        i7 = o4.method_5584();
        if (i7 >= 0) goto L120;
        goto L159;
          L120:
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(i7 / 1200);
        new array[1] = java/lang/Integer.valueOf(i7 / 20 % 60);
          L159:
        o8 = java/lang/String.format('%d:%02d', 2, new array);
        /* new java/lang/String[] */
        new array[0] = o5;
        new array[1] = o8;
        if (i7 < 0) goto L197;
        if (i7 >= 200) goto L197;
        goto L200;
          L197:
          L200:
        2['1'] = '0';
        new array.add(new array);
        goto L47;
          L210:
        return o1;
    }
    
    private static String effectName(class_1293 class_1293) {
            // stack=1 locals=3 len=20
        o1 = ((net/minecraft/class_1291) class_1293.method_5579().comp_349());
        o2 = o1.method_5560().getString();
        if (o2 == null) goto L36;
        if (o2.isBlank() != 0) goto L36;
        return o2;
          L36:
        goto L40;
        o1 = <stack-empty>;
          L40:
        return 'Effect';
    }
    
    private static String playerName(class_746 class_746) {
            // stack=1 locals=2 len=13
        if (dev/sober/gui/ScWidgets.nameBroken == 0) goto L8;
        return null;
          L8:
        return class_746.method_5477().getString();
        o1 = <stack-empty>;
        dev/sober/gui/ScWidgets.nameBroken = 1;
        return null;
    }
    
    private static int ping(class_310 class_310, class_746 class_746) {
            // stack=2 locals=4 len=28
        if (dev/sober/gui/ScWidgets.pingBroken == 0) goto L8;
        return 1;
          L8:
        o2 = class_310.method_1562();
        if (o2 != null) goto L19;
        return 1;
          L19:
        o3 = o2.method_2871(class_746.method_5667());
        if (o3 != null) goto L36;
        goto L40;
          L36:
          L40:
        return o3.method_2959();
        o2 = 1;
        dev/sober/gui/ScWidgets.pingBroken = 1;
        return 1;
    }
    
    private static String facing(class_746 class_746) {
            // stack=3 locals=2 len=19
        f1 = class_746.method_5705(1.0f) % 360.0 + 360.0 % 360.0;
        return dev/sober/gui/ScWidgets.DIRS[java/lang/Math.round(f1 / 45.0) & 7];
    }
    
    private static String roman(int int) {
            // stack=1 locals=1 len=23
        switch (int) {
          // (switch bodies unparsed)
        }
          L52:
        goto L110;
          L58:
        goto L110;
          L64:
        goto L110;
          L70:
        goto L110;
          L76:
        goto L110;
          L82:
        goto L110;
          L88:
        goto L110;
          L94:
        goto L110;
          L100:
        goto L110;
          L106:
          L110:
        return java/lang/Integer.toString(int);
    }
    
    private static Path file() {
            // stack=2 locals=0 len=5
        return net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-sc-hud.properties');
    }
    
    static void load() {
            // stack=4 locals=5 len=161
        new java/util/Properties();
        o0 = new java/util/Properties();
        o1 = dev/sober/gui/ScWidgets.file();
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.exists(0, new array) == 0) goto L70;
        /* new java/nio/file/OpenOption[] */
        o2 = java/nio/file/Files.newInputStream(0, new array);
        o0.load(o2);
        if (o2 == null) goto L70;
        o2.close();
        goto L70;
        o3 = o1;
        if (o2 == null) goto L68;
        o2.close();
        goto L68;
        o4 = o1;
        o3.addSuppressed(o4);
          L68:
        throw o3;
          L70:
        goto L89;
        o1 = <stack-empty>;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o1))]);
          L89:
        o1 = dev/sober/gui/ScWidgets.WIDGETS.iterator();
          L98:
        if (o1.hasNext() == 0) goto L300;
        o2 = ((dev/sober/modules/sc/ScWidget) o1.next());
        o3 = [lambda: makeConcatWithConstants(o2.getClass().getSimpleName())];
        if (o0.containsKey([lambda: makeConcatWithConstants(o3)]) == 0) goto L240;
        o2.edgeX = java/lang/Float.parseFloat(o0.getProperty([lambda: makeConcatWithConstants(o3)]));
        o2.edgeY = java/lang/Float.parseFloat(o0.getProperty([lambda: makeConcatWithConstants(o3)]));
        o2.right = java/lang/Boolean.parseBoolean(o0.getProperty([lambda: makeConcatWithConstants(o3)]));
        o2.bottom = java/lang/Boolean.parseBoolean(o0.getProperty([lambda: makeConcatWithConstants(o3)]));
        o2.scale = dev/sober/gui/ScWidgets.clamp(java/lang/Float.parseFloat(o0.getProperty([lambda: makeConcatWithConstants(o3)], '1')), 0.5, 3.0);
          L240:
        goto L249;
        o4 = <stack-empty>;
        o2.resetLayout();
          L249:
        o4 = java/lang/Boolean.parseBoolean(o0.getProperty([lambda: makeConcatWithConstants(o3)], 'true'));
        if (o4 == o2.isActive()) goto L282;
        o2.setEnabledSilently(o4);
          L282:
        dev/sober/gui/ScWidgets.SAVED_ON.put(o2, java/lang/Boolean.valueOf(o4));
        goto L98;
          L300:
        o1 = dev/sober/gui/ScWidgets.EXTRA.iterator();
          L309:
        if (o1.hasNext() == 0) goto L381;
        o2 = ((dev/sober/module/Module) o1.next());
        o3 = java/lang/Boolean.parseBoolean(o0.getProperty([lambda: makeConcatWithConstants(o2.getClass().getSimpleName())], 'false'));
        if (o3 == o2.isActive()) goto L364;
        o2.setEnabledSilently(o3);
          L364:
        dev/sober/gui/ScWidgets.EXTRA_ON.put(o2, java/lang/Boolean.valueOf(o3));
        goto L309;
          L381:
        return;
    }
    
    static void save() {
            // stack=3 locals=5 len=131
        new java/util/Properties();
        o0 = new java/util/Properties();
        o1 = dev/sober/gui/ScWidgets.WIDGETS.iterator();
          L17:
        if (o1.hasNext() == 0) goto L160;
        o2 = ((dev/sober/modules/sc/ScWidget) o1.next());
        o3 = [lambda: makeConcatWithConstants(o2.getClass().getSimpleName())];
        o0.setProperty([lambda: makeConcatWithConstants(o3)], java/lang/Float.toString(o2.edgeX));
        o0.setProperty([lambda: makeConcatWithConstants(o3)], java/lang/Float.toString(o2.edgeY));
        o0.setProperty([lambda: makeConcatWithConstants(o3)], java/lang/Boolean.toString(o2.right));
        o0.setProperty([lambda: makeConcatWithConstants(o3)], java/lang/Boolean.toString(o2.bottom));
        o0.setProperty([lambda: makeConcatWithConstants(o3)], java/lang/Float.toString(o2.scale));
        o0.setProperty([lambda: makeConcatWithConstants(o3)], java/lang/Boolean.toString(o2.isActive()));
        goto L17;
          L160:
        o1 = dev/sober/gui/ScWidgets.EXTRA.iterator();
          L169:
        if (o1.hasNext() == 0) goto L215;
        o2 = ((dev/sober/module/Module) o1.next());
        o0.setProperty([lambda: makeConcatWithConstants(o2.getClass().getSimpleName())], java/lang/Boolean.toString(o2.isActive()));
        goto L169;
          L215:
        o1 = dev/sober/gui/ScWidgets.file();
        /* new java/nio/file/attribute/FileAttribute[] */
        java/nio/file/Files.createDirectories(0, new array);
        /* new java/nio/file/OpenOption[] */
        o2 = java/nio/file/Files.newOutputStream(0, new array);
        o0.store(o2, 'SC HUD layout');
        if (o2 == null) goto L283;
        o2.close();
        goto L283;
        o3 = o1;
        if (o2 == null) goto L281;
        o2.close();
        goto L281;
        o4 = o1.getParent();
        o3.addSuppressed(o4);
          L281:
        throw o3;
          L283:
        goto L302;
        o1 = <stack-empty>;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o1))]);
          L302:
        return;
    }
    
    private static float logoWidth(float float) {
            // stack=2 locals=2 len=19
        o1 = dev/sober/gui/BrandTextures.get('sc_logo');
        if (o1 != null) goto L19;
        goto L32;
          L19:
          L32:
        return float * (float) o1.width() / (float) o1.height();
    }
    
    private static void glass(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float) {
            // stack=9 locals=10 len=78
        f7 = java/lang/Math.max(2.0f, java/lang/Math.min(13.0, (float) java/lang/Math.min(int3, int4) * 0.12999999523162842));
        i8 = dev/sober/gui/Backdrop.glass(class_332, int, int2, int3, int4, int5, float, f7, 724241);
        goto L51;
        o9 = <stack-empty>;
        i8 = 0;
          L51:
        if (i8 != 0) goto L82;
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, dev/sober/gui/ScWidgets.alpha(1382173, java/lang/Math.round(150.0 * float)));
          L82:
        dev/sober/gui/Smooth.rect(class_332, int + int5, int2 + 1, java/lang/Math.max(0, int3 - int5 * 2), 1, 0, dev/sober/gui/ScWidgets.alpha(1, java/lang/Math.round(44.0 * float)));
        dev/sober/gui/Smooth.outline(class_332, int, int2, int3, int4, int5, dev/sober/gui/ScWidgets.alpha(1, java/lang/Math.round(58.0 * float)));
        return;
    }
    
    static float width(String s, String s2, float float, float float2) {
            // stack=4 locals=5 len=40
        if ('minecraft'.equals(s2) == 0) goto L35;
        o4 = net/minecraft/class_310.method_1551();
        return (float) o4.field_1772.method_27525(net/minecraft/class_2561.method_43470(s)) * float / 8.0;
          L35:
        if (dev/sober/gui/CrispText.canDisplay(s, s2) == 0) goto L51;
        return dev/sober/gui/CrispText.width(s, s2, float, float2);
          L51:
        o4 = net/minecraft/class_310.method_1551();
        return (float) o4.field_1772.method_27525(net/minecraft/class_2561.method_43470(s)) * float / 8.600000381469727;
    }
    
    static void shadowed(class_332 class_332, String s, String s2, float float, float float2, float float3, float float4, int int) {
            // stack=10 locals=8 len=44
        if ('minecraft'.equals(s2) == 0) goto L24;
        dev/sober/gui/ScWidgets.mcText(class_332, s, float, float2, float3, int, 1);
        return;
          L24:
        dev/sober/gui/ScWidgets.text(class_332, s, s2, float + 0.5, float2 + 0.6000000238418579, float3, float4, dev/sober/gui/ScWidgets.alpha(-16777216, int >>> 24 * 110 / 255));
        dev/sober/gui/ScWidgets.text(class_332, s, s2, float, float2, float3, float4, int);
        return;
    }
    
    static void text(class_332 class_332, String s, String s2, float float, float float2, float float3, float float4, int int) {
            // stack=8 locals=9 len=44
        if ('minecraft'.equals(s2) == 0) goto L24;
        dev/sober/gui/ScWidgets.mcText(class_332, s, float, float2, float3, int, 0);
        return;
          L24:
        if (dev/sober/gui/CrispText.canDisplay(s, s2) == 0) goto L50;
        dev/sober/gui/CrispText.draw(class_332, s, s2, float, float2, float3, float4, int);
        goto L84;
          L50:
        o8 = net/minecraft/class_310.method_1551();
        class_332.method_51439(o8.field_1772, net/minecraft/class_2561.method_43470(s), java/lang/Math.round(float), java/lang/Math.round(float2 - 7.0), int, 0);
          L84:
        return;
    }
    
    private static void mcText(class_332 class_332, String s, float float, float float2, float float3, int int, boolean boolean) {
            // stack=7 locals=11 len=47
        o7 = net/minecraft/class_310.method_1551();
        f8 = float3 / 8.0;
        o9 = class_332.method_51448();
        o9.pushMatrix();
        o9.translate(float, float2 - 7.0 * f8);
        o9.scale(f8, f8);
        class_332.method_51439(o7.field_1772, net/minecraft/class_2561.method_43470(s), 0, 0, int, boolean);
        o9.popMatrix();
        goto L89;
        o10 = <stack-empty>;
        o9.popMatrix();
        throw o10;
          L89:
        return;
    }
    
    private static float ease(Float float) {
            // stack=4 locals=2 len=17
        if (float != null) goto L8;
        goto L12;
          L8:
          L12:
        f1 = float.floatValue();
        return 1.0f - 1.0f - f1 * 1.0f - f1;
    }
    
    private static float clamp(float float, float float2, float float3) {
            // stack=3 locals=3 len=6
        return java/lang/Math.max(float2, java/lang/Math.min(float3, float));
    }
    
    private static int alpha(int int, int int2) {
            // stack=3 locals=2 len=12
        return java/lang/Math.max(0, java/lang/Math.min(255, int2)) << 24 | int & 16777215;
    }
    
    private static /*syn*/ double lambda$shownModules$1(boolean boolean, Module module) {
            // stack=2 locals=2 len=6
        return (double) (-dev/sober/gui/ScWidgets.rowWidth(module, boolean));
    }
    
    private static /*syn*/ String lambda$shownModules$0(Module module) {
            // stack=2 locals=1 len=5
        return module.name.toLowerCase(java/util/Locale.ROOT);
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=60
        /* new java/lang/String[] */
        new array[0] = 'S';
        new array[1] = 'SW';
        new array[2] = 'W';
        new array[3] = 'NW';
        new array[4] = 'N';
        new array[5] = 'NE';
        new array[6] = 'E';
        new array[7] = 'SE';
        dev/sober/gui/ScWidgets.DIRS = new array;
        new java/util/ArrayList();
        dev/sober/gui/ScWidgets.WIDGETS = new java/util/ArrayList();
        new java/util/ArrayList();
        dev/sober/gui/ScWidgets.EXTRA = new java/util/ArrayList();
        new java/util/HashMap();
        dev/sober/gui/ScWidgets.EXTRA_ON = new java/util/HashMap();
        new java/util/HashMap();
        dev/sober/gui/ScWidgets.SLIDE = new java/util/HashMap();
        new java/util/HashMap();
        dev/sober/gui/ScWidgets.SAVED_ON = new java/util/HashMap();
        dev/sober/gui/ScWidgets.lastSW = 1;
        dev/sober/gui/ScWidgets.lastSH = 1;
        return;
    }
}
