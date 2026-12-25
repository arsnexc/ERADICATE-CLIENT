// === dusk/optics/VisualTrio   (dusk/optics/VisualTrio.class)
final class VisualTrio extends java/lang/Object implements net/fabricmc/api/ClientModInitializer {
    static final Map sliders;
    static final VisualTrio$Option tiny;
    static final VisualTrio$Option fire;
    static final VisualTrio$Option aspect;
    static final VisualTrio$Option particles;
    static final ColorSetting tint;
    static final IntSetting pop;
    static final IntSetting lift;
    static final IntSetting height;
    static final IntSetting width;
    static final BoolSetting smoke;
    static final IntSetting fov;
    static final List all;
    static Path file;
    static boolean ready;
    static long refresh;
    static long save;
    static VisualTrio$Shape shape;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean clear() {
            // stack=1 locals=0 len=9
        if (dusk/optics/VisualTrio.ready == 0) goto L19;
        if (dusk/optics/VisualTrio.particles.isActive() == 0) goto L19;
        goto L20;
          L19:
          L20:
        return 0;
    }
    
    static boolean noSmoke() {
            // stack=1 locals=0 len=14
        if (dusk/optics/VisualTrio.ready == 0) goto L34;
        if (dusk/optics/VisualTrio.fire.isActive() == 0) goto L34;
        if (((java/lang/Boolean) dusk/optics/VisualTrio.smoke.get()).booleanValue() == 0) goto L34;
        goto L35;
          L34:
          L35:
        return 0;
    }
    
     void onInitializeClient() {
            // stack=5 locals=5 len=127
        dusk/optics/VisualTrio.file = net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-optics.properties');
        new java/util/Properties();
        o1 = new java/util/Properties();
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.exists(0, new array) == 0) goto L99;
        /* new java/nio/file/OpenOption[] */
        o2 = java/nio/file/Files.newInputStream(0, new array);
        o1.load(o2);
        if (o2 == null) goto L88;
        o2.close();
        goto L88;
        o3 = dusk/optics/VisualTrio.file;
        if (o2 == null) goto L86;
        o2.close();
        goto L86;
        o4 = dusk/optics/VisualTrio.file;
        o3.addSuppressed(o4);
          L86:
        throw o3;
          L88:
        goto L99;
        o2 = <stack-empty>;
        java/lang/System.err.println(o2);
          L99:
        o2 = dusk/optics/VisualTrio.sliders.entrySet().iterator();
          L113:
        if (o2.hasNext() == 0) goto L202;
        o3 = ((java/util/Map$Entry) o2.next());
        if (o1.containsKey(o3.getKey()) == 0) goto L199;
        o4 = ((dev/sober/setting/IntSetting) o3.getValue());
        o4.set(java/lang/Integer.valueOf(java/lang/Math.clamp((long) java/lang/Integer.parseInt(o1.getProperty(((java/lang/String) o3.getKey()))), o4.min, o4.max)));
        goto L199;
        o4 = <stack-empty>;
          L199:
        goto L113;
          L202:
        dusk/optics/VisualTrio.smoke.set(java/lang/Boolean.valueOf(java/lang/Boolean.parseBoolean(o1.getProperty('noSmoke'))));
        if (o1.containsKey('tint') == 0) goto L251;
        dusk/optics/VisualTrio.tint.set(dev/sober/render/Color.fromPacked(java/lang/Integer.parseInt(o1.getProperty('tint'))));
        goto L251;
        o2 = <stack-empty>;
          L251:
        o2 = dusk/optics/VisualTrio.all.iterator();
          L260:
        if (o2.hasNext() == 0) goto L304;
        o3 = ((dusk/optics/VisualTrio$Option) o2.next());
        dev/sober/SoberClient.MODULES.add(o3);
        o3.setEnabledSilently(java/lang/Boolean.parseBoolean(o1.getProperty(o3.key)));
        goto L260;
          L304:
        dusk/optics/VisualTrio.updateShape();
        dusk/optics/VisualTrio.ready = 1;
        return;
    }
    
    static void changed(VisualTrio$Option visualTrioOption) {
            // stack=4 locals=1 len=15
        if (dusk/optics/VisualTrio.ready != 0) goto L7;
        return;
          L7:
        dusk/optics/VisualTrio.save = java/lang/System.nanoTime() + 200000000;
        if (visualTrioOption != dusk/optics/VisualTrio.fire) goto L34;
        dusk/optics/VisualTrio.refresh = java/lang/System.nanoTime() + 350000000;
          L34:
        return;
    }
    
    static void updateShape() {
            // stack=6 locals=0 len=35
        if (dusk/optics/VisualTrio.fire.isActive() == 0) goto L82;
        new dusk/optics/VisualTrio$Shape((float) ((java/lang/Integer) dusk/optics/VisualTrio.width.get()).intValue() * 0.009999999776482582, (float) ((java/lang/Integer) dusk/optics/VisualTrio.height.get()).intValue() * 0.009999999776482582, (float) ((java/lang/Integer) dusk/optics/VisualTrio.lift.get()).intValue() * 0.009999999776482582, ((dev/sober/render/Color) dusk/optics/VisualTrio.tint.get()).packed());
        goto L83;
          L82:
          L83:
        dusk/optics/VisualTrio.shape = null;
        return;
    }
    
    static void tick(class_310 class_310) {
            // stack=4 locals=7 len=111
        l1 = java/lang/System.nanoTime();
        // lcmp dusk/optics/VisualTrio.refresh <=> 0L
        if (cmp == 0) goto L55;
        // lcmp l1 <=> dusk/optics/VisualTrio.refresh
        if (cmp < 0) goto L55;
        dusk/optics/VisualTrio.refresh = 0L;
        o3 = dusk/optics/VisualTrio.shape;
        dusk/optics/VisualTrio.updateShape();
        if (java/util/Objects.equals(o3, dusk/optics/VisualTrio.shape) != 0) goto L55;
        if (class_310.field_1687 == null) goto L55;
        class_310.field_1769.method_3279();
          L55:
        // lcmp dusk/optics/VisualTrio.save <=> 0L
        if (cmp == 0) goto L267;
        // lcmp l1 <=> dusk/optics/VisualTrio.save
        if (cmp < 0) goto L267;
        dusk/optics/VisualTrio.save = 0L;
        new java/util/Properties();
        o3 = new java/util/Properties();
        o4 = dusk/optics/VisualTrio.all.iterator();
          L93:
        if (o4.hasNext() == 0) goto L138;
        o5 = ((dusk/optics/VisualTrio$Option) o4.next());
        o3.setProperty(o5.key, [lambda: makeConcatWithConstants(o5.isActive())]);
        goto L93;
          L138:
        o3.setProperty('noSmoke', ((java/lang/Boolean) dusk/optics/VisualTrio.smoke.get()).toString());
        o3.setProperty('tint', java/lang/String.valueOf(((dev/sober/render/Color) dusk/optics/VisualTrio.tint.get()).packed()));
        dusk/optics/VisualTrio.sliders.forEach([lambda: accept(o3)]);
        /* new java/nio/file/OpenOption[] */
        o4 = java/nio/file/Files.newOutputStream(0, new array);
        o3.store(o4, 'Sober visuals');
        if (o4 == null) goto L254;
        o4.close();
        goto L254;
        o5 = dusk/optics/VisualTrio.file;
        if (o4 == null) goto L251;
        o4.close();
        goto L251;
        o6 = <stack-empty>;
        o5.addSuppressed(o6);
          L251:
        throw o5;
          L254:
        goto L267;
        o4 = <stack-empty>;
        java/lang/System.err.println(o4);
          L267:
        return;
    }
    
    static int baseFov(int int) {
            // stack=1 locals=1 len=10
        if (dusk/optics/VisualTrio.aspect.isActive() == 0) goto L24;
        goto L25;
          L24:
          L25:
        return int;
    }
    
    static float size(class_1799 class_1799) {
            // stack=2 locals=1 len=19
        if (dusk/optics/VisualTrio.tiny.isActive() == 0) goto L43;
        if (class_1799 == null) goto L43;
        if (class_1799.method_31574(net/minecraft/class_1802.field_8288) == 0) goto L43;
        goto L44;
          L43:
          L44:
        return 1.0f;
    }
    
    static class_1087 fireModel(class_1087 class_1087, class_2680 class_2680) {
            // stack=4 locals=4 len=25
        o2 = dusk/optics/VisualTrio.shape;
        if (o2 == null) goto L12;
        if (class_1087 != null) goto L14;
          L12:
        return class_1087;
          L14:
        o3 = class_2680.method_26204();
        if (o3 == net/minecraft/class_2246.field_10036) goto L33;
        if (o3 != net/minecraft/class_2246.field_22089) goto L45;
          L33:
        new dusk/optics/VisualTrio$Flame(class_1087, o2);
        goto L46;
          L45:
          L46:
        return class_1087;
    }
    
    static int color() {
            // stack=2 locals=1 len=11
        o0 = dusk/optics/VisualTrio.shape;
        if (o0 != null) goto L12;
        goto L20;
          L12:
          L20:
        return o0.argb | -16777216;
    }
    
    static long map(long long, class_1058 class_1058, class_1058 class_10582) {
            // stack=3 locals=6 len=32
        f4 = net/minecraft/class_5611.method_76641(long) - class_1058.method_4594() / class_1058.method_4577() - class_1058.method_4594();
        f5 = net/minecraft/class_5611.method_76642(long) - class_1058.method_4593() / class_1058.method_4575() - class_1058.method_4593();
        return net/minecraft/class_5611.method_76640(class_10582.method_4580(f4), class_10582.method_4570(f5));
    }
    
    private static /*syn*/ void lambda$tick$0(Properties properties, String s, IntSetting intSetting) {
            // stack=3 locals=3 len=9
        properties.setProperty(s, [lambda: makeConcatWithConstants(java/lang/String.valueOf(intSetting.get()))]);
        return;
    }
    
    static void <clinit>() {
            // stack=7 locals=0 len=90
        new java/util/LinkedHashMap();
        dusk/optics/VisualTrio.sliders = new java/util/LinkedHashMap();
        new dusk/optics/VisualTrio$Option('tiny', 'Tiny Totem', 'Shrink only the totem pop animation.');
        dusk/optics/VisualTrio.tiny = new dusk/optics/VisualTrio$Option('tiny', 'Tiny Totem', 'Shrink only the totem pop animation.');
        new dusk/optics/VisualTrio$Option('fire', 'Custom Fire', 'Shape regular and soul fire in the world. Changes apply after dragging.');
        dusk/optics/VisualTrio.fire = new dusk/optics/VisualTrio$Option('fire', 'Custom Fire', 'Shape regular and soul fire in the world. Changes apply after dragging.');
        new dusk/optics/VisualTrio$Option('aspect', 'Aspect', 'Set the base field of view while keeping movement and zoom effects.');
        dusk/optics/VisualTrio.aspect = new dusk/optics/VisualTrio$Option('aspect', 'Aspect', 'Set the base field of view while keeping movement and zoom effects.');
        new dusk/optics/VisualTrio$Option('particles', 'Particles', 'Hide crystal and anchor blasts, explosion debris, anchor sparks and flame particles.');
        dusk/optics/VisualTrio.particles = new dusk/optics/VisualTrio$Option('particles', 'Particles', 'Hide crystal and anchor blasts, explosion debris, anchor sparks and flame particles.');
        dusk/optics/VisualTrio.tint = dusk/optics/VisualTrio.fire.tint();
        dusk/optics/VisualTrio.pop = dusk/optics/VisualTrio.tiny.slider('pop', 'Pop size (%)', '100 is normal size.', 28, 5, 100);
        dusk/optics/VisualTrio.lift = dusk/optics/VisualTrio.fire.slider('lift', 'Floor offset (%)', 'Vertical offset in percent of a block. Zero rests on the ground.', 0, -50, 100);
        dusk/optics/VisualTrio.height = dusk/optics/VisualTrio.fire.slider('height', 'Flame height (%)', 'Scale flame height from the base.', 58, 10, 175);
        dusk/optics/VisualTrio.width = dusk/optics/VisualTrio.fire.slider('width', 'Flame width (%)', 'Scale flame width around the center of the block.', 90, 20, 150);
        dusk/optics/VisualTrio.smoke = dusk/optics/VisualTrio.fire.smoke();
        dusk/optics/VisualTrio.fov = dusk/optics/VisualTrio.aspect.slider('fov', 'FOV', 'Base field of view in degrees.', 90, 30, 140);
        dusk/optics/VisualTrio.all = java/util/List.of(dusk/optics/VisualTrio.tiny, dusk/optics/VisualTrio.fire, dusk/optics/VisualTrio.aspect, dusk/optics/VisualTrio.particles);
        return;
    }
}
