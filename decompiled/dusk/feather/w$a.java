// === dusk/feather/w$a   (dusk/feather/w$a.class)
final class w$a extends net/minecraft/class_1044 {
    
     void <init>(String s, class_1011[] class_1011Arr, class_12137 class_12137) {
            // stack=11 locals=8 len=63
        super();
        o4 = com/mojang/blaze3d/systems/RenderSystem.getDevice();
        this.field_56974 = o4.createTexture([lambda: get(s)], 5, com/mojang/blaze3d/textures/TextureFormat.RGBA8, class_1011Arr[0].method_4307(), class_1011Arr[0].method_4323(), 1, class_1011Arr.length);
        this.field_60597 = o4.createTextureView(this.field_56974);
        this.field_63613 = class_12137;
        o5 = o4.createCommandEncoder();
        i6 = 0;
          L77:
        if (i6 >= class_1011Arr.length) goto L126;
        o7 = class_1011Arr[i6];
        o5.writeToTexture(this.field_56974, o7, i6, 0, 0, 0, o7.method_4307(), o7.method_4323(), 0, 0);
        i6 += 1;
        goto L77;
          L126:
        return;
    }
    
    private static /*syn*/ String lambda$new$0(String s) {
            // stack=1 locals=1 len=2
        return s;
    }
}
