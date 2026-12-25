// === dusk/gifts/Prizes   (dusk/gifts/Prizes.class)
final class Prizes extends java/lang/Object {
    static final Collection items;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static class_2960 tex(int int) {
            // stack=2 locals=1 len=5
        return net/minecraft/class_2960.method_60655('sobercord', [lambda: makeConcatWithConstants(int)]);
    }
    
    static class_2960 apply(class_2960 class_2960, class_2960 class_29602) {
            // stack=2 locals=4 len=40
        i2 = dusk/gifts/PackLoot.reel.book.active;
        if (dusk/gifts/Prizes.items.active >= 0) goto L23;
        if (i2 < 0) goto L39;
          L23:
        if (class_29602 == null) goto L39;
        if (class_29602.method_12836().equals('minecraft') != 0) goto L41;
          L39:
        return class_2960;
          L41:
        o3 = class_29602.method_12832();
        if (o3.equals('textures/misc/enchanted_glint_item.png') != 0) goto L64;
        if (o3.equals('textures/misc/enchanted_glint_armor.png') == 0) goto L87;
          L64:
        if (i2 < 0) goto L75;
        goto L88;
          L75:
        goto L88;
          L87:
          L88:
        return class_2960;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=9
        new dusk/gifts/Collection(net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-gifts.properties'));
        dusk/gifts/Prizes.items = new dusk/gifts/Collection(net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-gifts.properties'));
        return;
    }
}
