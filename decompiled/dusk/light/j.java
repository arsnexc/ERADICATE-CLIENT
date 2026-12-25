// === dusk/light/j   (dusk/light/j.class)
final class j extends java/lang/Object {
    private GpuTexture mask;
    private GpuTexture coarseA;
    private GpuTexture coarseB;
    private GpuTexture field;
     GpuTextureView maskView;
     GpuTextureView coarseAView;
     GpuTextureView coarseBView;
     GpuTextureView fieldView;
    private int width;
    private int height;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
     void ensure(int int, int int2) {
            // stack=9 locals=7 len=105
        if (this.mask == null) goto L24;
        if (this.width != int) goto L24;
        if (this.height != int2) goto L24;
        return;
          L24:
        this.close();
        o3 = com/mojang/blaze3d/systems/RenderSystem.getDevice();
        i4 = 13;
        i5 = int + 1 / 2;
        i6 = int2 + 1 / 2;
        this.mask = o3.createTexture([lambda: get()], i4, com/mojang/blaze3d/textures/TextureFormat.RED8, int, int2, 1, 1);
        this.coarseA = o3.createTexture([lambda: get()], i4, com/mojang/blaze3d/textures/TextureFormat.RGBA8, i5, i6, 1, 1);
        this.coarseB = o3.createTexture([lambda: get()], i4, com/mojang/blaze3d/textures/TextureFormat.RGBA8, i5, i6, 1, 1);
        this.field = o3.createTexture([lambda: get()], i4, com/mojang/blaze3d/textures/TextureFormat.RGBA8, int, int2, 1, 1);
        this.maskView = o3.createTextureView(this.mask);
        this.coarseAView = o3.createTextureView(this.coarseA);
        this.coarseBView = o3.createTextureView(this.coarseB);
        this.fieldView = o3.createTextureView(this.field);
        this.width = int;
        this.height = int2;
        return;
    }
    
     boolean fits(int int, int int2) {
            // stack=2 locals=3 len=15
        if (this.mask == null) goto L27;
        if (this.width != int) goto L27;
        if (this.height != int2) goto L27;
        goto L28;
          L27:
          L28:
        return 0;
    }
    
     void close() {
            // stack=2 locals=1 len=32
        if (this.mask != null) goto L8;
        return;
          L8:
        this.maskView.close();
        this.coarseAView.close();
        this.coarseBView.close();
        this.fieldView.close();
        this.mask.close();
        this.coarseA.close();
        this.coarseB.close();
        this.field.close();
        this.mask = null;
        return;
    }
    
    private static /*syn*/ String lambda$ensure$3() {
            // stack=1 locals=0 len=2
        return 'Sober Item Glow field';
    }
    
    private static /*syn*/ String lambda$ensure$2() {
            // stack=1 locals=0 len=2
        return 'Sober Item Glow coarse field B';
    }
    
    private static /*syn*/ String lambda$ensure$1() {
            // stack=1 locals=0 len=2
        return 'Sober Item Glow coarse field A';
    }
    
    private static /*syn*/ String lambda$ensure$0() {
            // stack=1 locals=0 len=2
        return 'Sober Item Glow mask';
    }
    
    static void <clinit>() {
            // stack=0 locals=0 len=1
        return;
    }
}
