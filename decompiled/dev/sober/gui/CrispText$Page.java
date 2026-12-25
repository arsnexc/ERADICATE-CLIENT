// === dev/sober/gui/CrispText$Page   (dev/sober/gui/CrispText$Page.class)
final class CrispText$Page extends java/lang/Object {
    final class_2960 id;
    final class_1011 image;
    final CrispText$Texture texture;
     boolean dirty;
    
     void <init>(class_2960 class_2960, int int) {
            // stack=6 locals=3 len=28
        super();
        this.id = class_2960;
        new net/minecraft/class_1011(int, int, 1);
        this.image = new net/minecraft/class_1011(int, int, 1);
        new dev/sober/gui/CrispText$Texture(class_2960, this.image);
        this.texture = new dev/sober/gui/CrispText$Texture(class_2960, this.image);
        net/minecraft/class_310.method_1551().method_1531().method_4616(class_2960, this.texture);
        return;
    }
}
