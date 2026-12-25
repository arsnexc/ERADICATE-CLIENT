// === dev/sober/gui/SoberScreen   (dev/sober/gui/SoberScreen.class)
final class SoberScreen extends java/lang/Object {
    
    static void image(class_332 class_332, BrandTextures$Sprite brandTexturesSprite, float float, float float2, float float3, float float4, int int) {
            // stack=14 locals=8 len=52
        if (brandTexturesSprite == null) goto L93;
        o7 = class_332.method_51448();
        o7.pushMatrix();
        o7.translate(float, float2);
        o7.scale(float3 / (float) brandTexturesSprite.width(), float4 / (float) brandTexturesSprite.height());
        class_332.method_25293(net/minecraft/class_10799.field_56883, brandTexturesSprite.id(), 0, 0, 0.0f, 0.0f, brandTexturesSprite.width(), brandTexturesSprite.height(), brandTexturesSprite.width(), brandTexturesSprite.height(), brandTexturesSprite.width(), brandTexturesSprite.height(), int);
        o7.popMatrix();
          L93:
        return;
    }
}
