// === dev/sober/gui/Smooth$LinearTexture   (dev/sober/gui/Smooth$LinearTexture.class)
final class Smooth$LinearTexture extends net/minecraft/class_1043 {
    
     void <init>(Supplier supplier, class_1011 class_1011) {
            // stack=3 locals=3 len=5
        super(supplier, class_1011);
        return;
    }
    
     class_12137 method_75484() {
            // stack=6 locals=1 len=8
        return com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75293(com/mojang/blaze3d/textures/AddressMode.CLAMP_TO_EDGE, com/mojang/blaze3d/textures/AddressMode.CLAMP_TO_EDGE, com/mojang/blaze3d/textures/FilterMode.LINEAR, com/mojang/blaze3d/textures/FilterMode.LINEAR, 0);
    }
}
