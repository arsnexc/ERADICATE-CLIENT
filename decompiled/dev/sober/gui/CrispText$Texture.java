// === dev/sober/gui/CrispText$Texture   (dev/sober/gui/CrispText$Texture.class)
final class CrispText$Texture extends net/minecraft/class_1043 {
    
     void <init>(class_2960 class_2960, class_1011 class_1011) {
            // stack=3 locals=3 len=9
        java/util/Objects.requireNonNull(class_2960);
        super([lambda: get(class_2960)], class_1011);
        return;
    }
    
     class_12137 method_75484() {
            // stack=6 locals=1 len=8
        return com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75293(com/mojang/blaze3d/textures/AddressMode.CLAMP_TO_EDGE, com/mojang/blaze3d/textures/AddressMode.CLAMP_TO_EDGE, com/mojang/blaze3d/textures/FilterMode.LINEAR, com/mojang/blaze3d/textures/FilterMode.LINEAR, 0);
    }
}
