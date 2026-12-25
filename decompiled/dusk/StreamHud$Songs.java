// === dusk/StreamHud$Songs   (dusk/StreamHud$Songs.class)
final class StreamHud$Songs extends dev/sober/module/Module {
    final IntSetting level;
    
     void <init>() {
            // stack=8 locals=1 len=21
        super('Emote Music', 'Loop a local track while dancing.', dev/sober/module/Category.EMODES);
        new dev/sober/setting/IntSetting('Volume (%)', 'Also follows the Jukebox volume.', 45, 0, 100);
        this.level = new dev/sober/setting/IntSetting('Volume (%)', 'Also follows the Jukebox volume.', 45, 0, 100);
        this.add(this.level);
        return;
    }
    
     boolean bindable() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     void onEnable() {
            // stack=0 locals=1 len=2
        dusk/StreamHud.save();
        return;
    }
    
     void onDisable() {
            // stack=0 locals=1 len=2
        dusk/StreamHud.save();
        return;
    }
}
