// === dev/sober/gui/ModulePreview   (dev/sober/gui/ModulePreview.class)
final class ModulePreview extends java/lang/Object {
    private static final String[] names;
    private static final Map images;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static float ratio(Module module) {
            // stack=1 locals=1 len=7
        if (dev/sober/gui/ModulePreview.index(module) != 0) goto L12;
        goto L14;
          L12:
          L14:
        return 0.3444444537162781;
    }
    
    static int index(Module module) {
            // stack=2 locals=2 len=21
        if (module == null) goto L37;
        i1 = 0;
          L6:
        if (i1 >= dev/sober/gui/ModulePreview.names.length) goto L37;
        if (dev/sober/gui/ModulePreview.names[i1].equals(module.name) == 0) goto L31;
        return i1;
          L31:
        i1 += 1;
        goto L6;
          L37:
        return 1;
    }
    
    static boolean supports(Module module) {
            // stack=1 locals=1 len=7
        if (dev/sober/gui/ModulePreview.index(module) < 0) goto L11;
        goto L12;
          L11:
          L12:
        return 0;
    }
    
    static String subtitle(Module module) {
            // stack=2 locals=1 len=50
        if (dev/sober/gui/ModulePreview.index(module) != 2) goto L43;
        return dusk/Username.title(((dev/sober/module/Presets) module).presetName(((java/lang/Enum) ((dev/sober/setting/Setting) module.getSettings().getFirst()).get()).ordinal()), module);
          L43:
        if (dev/sober/gui/ModulePreview.index(module) != 0) goto L95;
        if (((java/lang/Enum) ((dev/sober/setting/Setting) module.getSettings().getFirst()).get()).ordinal() == 2) goto L95;
        return dusk/Username.title(((dev/sober/module/Presets) module).presetName(dusk/Dusk.finish.ordinal()), module);
          L95:
        if (dev/sober/gui/ModulePreview.supports(module) == 0) goto L120;
        goto L122;
          L120:
          L122:
        return dusk/Username.title('', module);
    }
    
    static String file(Module module) {
            // stack=2 locals=1 len=11
        return [lambda: makeConcatWithConstants(dev/sober/gui/ModulePreview.index(module), ((java/lang/Enum) ((dev/sober/setting/Setting) module.getSettings().getFirst()).get()).ordinal())];
    }
    
    static void image(class_332 class_332, String s, int int, int int2, int int3, int int4, int int5) {
            // stack=14 locals=8 len=22
        o7 = ((net/minecraft/class_2960) dev/sober/gui/ModulePreview.images.computeIfAbsent(s, [lambda: apply()]));
        class_332.method_25293(net/minecraft/class_10799.field_56883, o7, int, int2, 0.0f, 0.0f, int3, int4, 1, 1, 1, 1, int5);
        return;
    }
    
    static void draw(class_332 class_332, Module module, float float, float float2, float float3, float float4, float float5) {
            // stack=8 locals=16 len=132
        if (dusk/Username.draw(class_332, module, float, float2, float3, float4, float5) == 0) goto L17;
        return;
          L17:
        if (dev/sober/gui/ModulePreview.supports(module) == 0) goto L38;
        if (Float.compare(float3, 1.0f) < 0) goto L38;
        if (Float.compare(float4, 1.0f) >= 0) goto L39;
          L38:
        return;
          L39:
        i7 = java/lang/Math.round(float);
        i8 = java/lang/Math.round(float2);
        i9 = java/lang/Math.round(float3);
        i10 = java/lang/Math.round(float4);
        i11 = java/lang/Math.clamp((long) java/lang/Math.round(float5 * 255.0), 0, 255) << 24 | 16777215;
        if (dev/sober/gui/ModulePreview.index(module) == 0) goto L115;
        dev/sober/gui/ModulePreview.image(class_332, dev/sober/gui/ModulePreview.file(module), i7, i8, i9, i10, i11);
        return;
          L115:
        i12 = i11 >>> 24;
        dev/sober/gui/Smooth.rect(class_332, i7, i8, i9, i10, java/lang/Math.max(3, java/lang/Math.round((float) i10 * 0.09000000357627869)), i12 << 24 | 1052438);
        i13 = java/lang/Math.round((float) i10 * 0.800000011920929);
        i14 = i7 + i9 - i13 / 2;
        i15 = i8 + i10 - i13 / 2;
        dev/sober/gui/Smooth.glow(class_332, i7 + i9 / 2, i8 + i10 / 2, i10 / 2, i12 / 5 << 24 | 9996270);
        dusk/LiveGlint.draw(class_332, i14, i15, i13);
        return;
    }
    
    private static /*syn*/ class_2960 lambda$image$0(String s) {
            // stack=2 locals=1 len=5
        return net/minecraft/class_2960.method_60655('dusk', [lambda: makeConcatWithConstants(s)]);
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=36
        /* new java/lang/String[] */
        new array[0] = 'Custom Glint';
        new array[1] = 'Custom Sky';
        new array[2] = 'Custom Totems';
        new array[3] = 'Custom Pearls';
        new array[4] = 'Custom Name Tags';
        new array[5] = 'Custom Skins';
        new array[6] = 'Custom Weapons';
        dev/sober/gui/ModulePreview.names = new array;
        new java/util/HashMap();
        dev/sober/gui/ModulePreview.images = new java/util/HashMap();
        return;
    }
}
