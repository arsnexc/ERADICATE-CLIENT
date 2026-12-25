// === dev/sober/gui/Backdrop$Texture   (dev/sober/gui/Backdrop$Texture.class)
final class Backdrop$Texture extends net/minecraft/class_1044 {
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
     void use(GpuTexture gpuTexture, GpuTextureView gpuTextureView) {
            // stack=3 locals=3 len=12
        this.field_56974 = gpuTexture;
        this.field_60597 = gpuTextureView;
        this.field_63613 = com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75294(com/mojang/blaze3d/textures/FilterMode.LINEAR);
        return;
    }
    
     void close() {
            // stack=0 locals=1 len=1
        return;
    }
}
