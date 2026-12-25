// === dusk/PlayerTools$Fire   (dusk/PlayerTools$Fire.class)
final class PlayerTools$Fire extends dev/sober/module/Module {
    final IntSetting height;
    
     void <init>() {
            // stack=8 locals=1 len=21
        super('Low Fire', 'Lower the fire overlay without changing fire in the world.', dev/sober/module/Category.VISUALS);
        new dev/sober/setting/IntSetting('Fire height (%)', 'Height of the first-person flames. 100 is vanilla.', 30, 0, 100);
        this.height = new dev/sober/setting/IntSetting('Fire height (%)', 'Height of the first-person flames. 100 is vanilla.', 30, 0, 100);
        this.add(this.height);
        return;
    }
}
