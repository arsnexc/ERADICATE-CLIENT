// === dusk/feather/w   (dusk/feather/w.class)
final class w extends java/lang/Object {
    static final class_2960 ALBEDO;
    static final class_2960 GLOW;
    private static final int LEVELS;
    private static CompletableFuture painting;
    private static long paintedFrom;
    private static long paintMillis;
    private static w$a albedo;
    private static w$a glow;
    private static class_12137 sampler;
    private static boolean broken;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void prepare() {
            // stack=2 locals=0 len=12
        if (dusk/feather/w.painting != null) goto L35;
        if (dusk/feather/w.albedo != null) goto L35;
        if (dusk/feather/w.broken != 0) goto L35;
        dusk/feather/w.paintedFrom = java/lang/System.nanoTime();
        dusk/feather/w.painting = java/util/concurrent/CompletableFuture.supplyAsync([lambda: get()]);
          L35:
        return;
    }
    
    static boolean ready() {
            // stack=7 locals=4 len=100
        if (dusk/feather/w.albedo == null) goto L8;
        return 1;
          L8:
        if (dusk/feather/w.broken == 0) goto L16;
        return 0;
          L16:
        dusk/feather/w.prepare();
        if (dusk/feather/w.painting == null) goto L34;
        if (dusk/feather/w.painting.isDone() != 0) goto L36;
          L34:
        return 0;
          L36:
        o0 = ((dusk/feather/w$n) dusk/feather/w.painting.join());
        dusk/feather/w.painting = null;
        o1 = com/mojang/blaze3d/systems/RenderSystem.getDevice();
        if (dusk/feather/w.sampler != null) goto L101;
        i2 = java/lang/Math.max(1, java/lang/Math.min(8, o1.getMaxSupportedAnisotropy()));
        dusk/feather/w.sampler = o1.createSampler(com/mojang/blaze3d/textures/AddressMode.CLAMP_TO_EDGE, com/mojang/blaze3d/textures/AddressMode.CLAMP_TO_EDGE, com/mojang/blaze3d/textures/FilterMode.LINEAR, com/mojang/blaze3d/textures/FilterMode.LINEAR, i2, java/util/OptionalDouble.empty());
          L101:
        new dusk/feather/w$a('Sober wing feathers', o0.albedo, dusk/feather/w.sampler);
        dusk/feather/w.albedo = new dusk/feather/w$a('Sober wing feathers', o0.albedo, dusk/feather/w.sampler);
        new dusk/feather/w$a('Sober wing glow', o0.glow, dusk/feather/w.sampler);
        dusk/feather/w.glow = new dusk/feather/w$a('Sober wing glow', o0.glow, dusk/feather/w.sampler);
        o0.close();
        goto L153;
        o3 = <stack-empty>;
        o0.close();
        throw o3;
          L153:
        i2 = net/minecraft/class_310.method_1551();
        i2.method_1531().method_4616(dusk/feather/w.ALBEDO, dusk/feather/w.albedo);
        i2.method_1531().method_4616(dusk/feather/w.GLOW, dusk/feather/w.glow);
        dusk/Wardrobe.LOGGER.info('Sober wings: feathers painted in {} ms, on the GPU {} ms after they were asked for', java/lang/Long.valueOf(dusk/feather/w.paintMillis), java/lang/Long.valueOf(java/lang/System.nanoTime() - dusk/feather/w.paintedFrom / 1000000));
        return 1;
        o0 = <stack-empty>;
        dusk/Wardrobe.LOGGER.error('Sober wings: the feathers could not be made', o0);
        dusk/feather/w.broken = 1;
        return 0;
    }
    
    static GpuTextureView albedoView() {
            // stack=1 locals=0 len=7
        if (dusk/feather/w.albedo != null) goto L10;
        goto L16;
          L10:
          L16:
        return dusk/feather/w.albedo.method_71659();
    }
    
    static GpuTextureView glowView() {
            // stack=1 locals=0 len=7
        if (dusk/feather/w.glow != null) goto L10;
        goto L16;
          L10:
          L16:
        return dusk/feather/w.glow.method_71659();
    }
    
    static class_12137 sampler() {
            // stack=1 locals=0 len=2
        return dusk/feather/w.sampler;
    }
    
    static void dump(Path path) {
            // stack=5 locals=2 len=26
        o1 = dusk/feather/m.paint();
        /* new java/nio/file/attribute/FileAttribute[] */
        java/nio/file/Files.createDirectories(0, new array);
        dusk/feather/w.save(o1[0], 2048, 1024, path.resolve('feathers.png'));
        dusk/feather/w.save(o1[1], 1024, 512, path.resolve('glow.png'));
        return;
    }
    
    private static void save(int[] intArr, int int, int int2, Path path) {
            // stack=6 locals=7 len=49
        new net/minecraft/class_1011(int, int2, 0);
        o4 = new net/minecraft/class_1011(int, int2, 0);
        i5 = 0;
          L15:
        if (i5 >= int2) goto L60;
        i6 = 0;
          L24:
        if (i6 >= int) goto L54;
        o4.method_61941(i6, i5, intArr[i5 * int + i6]);
        i6 += 1;
        goto L24;
          L54:
        i5 += 1;
        goto L15;
          L60:
        o4.method_4314(path);
        o4.close();
        goto L96;
        i5 = <stack-empty>;
        o4.close();
        goto L93;
        i6 = <stack-empty>;
        i5.addSuppressed(i6);
          L93:
        throw i5;
          L96:
        return;
    }
    
    private static class_1011[] levels(int[] intArr, int int, int int2) {
            // stack=6 locals=11 len=76
        /* new net/minecraft/class_1011[] */
        o3 = new array;
        i4 = int;
        i5 = int2;
        o6 = intArr;
        i7 = 0;
          L17:
        if (i7 >= 5) goto L140;
        new net/minecraft/class_1011(i4, i5, 0);
        o8 = new net/minecraft/class_1011(i4, i5, 0);
        i9 = 0;
          L40:
        if (i9 >= i5) goto L89;
        i10 = 0;
          L50:
        if (i10 >= i4) goto L83;
        o8.method_61941(i10, i9, o6[i9 * i4 + i10]);
        i10 += 1;
        goto L50;
          L83:
        i9 += 1;
        goto L40;
          L89:
        o3[i7] = o8;
        if (i7 + 1 >= 5) goto L134;
        o6 = dusk/feather/m.halve(o6, i4, i5);
        i4 = java/lang/Math.max(1, i4 / 2);
        i5 = java/lang/Math.max(1, i5 / 2);
          L134:
        i7 += 1;
        goto L17;
          L140:
        return o3;
    }
    
    private static /*syn*/ w$n lambda$prepare$0() {
            // stack=6 locals=4 len=28
        l0 = java/lang/System.nanoTime();
        o2 = dusk/feather/m.paint();
        new dusk/feather/w$n(dusk/feather/w.levels(o2[0], 2048, 1024), dusk/feather/w.levels(o2[1], 1024, 512));
        o3 = new dusk/feather/w$n(dusk/feather/w.levels(o2[0], 2048, 1024), dusk/feather/w.levels(o2[1], 1024, 512));
        dusk/feather/w.paintMillis = java/lang/System.nanoTime() - l0 / 1000000;
        return o3;
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=7
        dusk/feather/w.ALBEDO = dusk/Wardrobe.id('wings/feathers');
        dusk/feather/w.GLOW = dusk/Wardrobe.id('wings/glow');
        return;
    }
}
