// === dusk/StreamHud$Player   (dusk/StreamHud$Player.class)
final class StreamHud$Player extends dev/sober/module/Module {
    final BoolSetting sky;
    final BoolSetting recent;
    final IntSetting x;
    final IntSetting y;
    final IntSetting elevation;
    final IntSetting sync;
    
     void <init>() {
            // stack=8 locals=1 len=106
        super('Spotify', 'Now playing from the Spotify desktop app on Windows.', dev/sober/module/Category.VISUALS);
        new dev/sober/setting/BoolSetting('Sky Lyrics', 'Send track title and artist to LRCLIB for synced lyrics in the sky.', 0);
        this.sky = new dev/sober/setting/BoolSetting('Sky Lyrics', 'Send track title and artist to LRCLIB for synced lyrics in the sky.', 0);
        new dev/sober/setting/BoolSetting('Recent tracks', 'Show up to three previous tracks from this session.', 1);
        this.recent = new dev/sober/setting/BoolSetting('Recent tracks', 'Show up to three previous tracks from this session.', 1);
        new dev/sober/setting/IntSetting('Horizontal (%)', 'Position across the screen.', 50, 0, 100);
        this.x = new dev/sober/setting/IntSetting('Horizontal (%)', 'Position across the screen.', 50, 0, 100);
        new dev/sober/setting/IntSetting('Vertical (%)', 'Position down the screen.', 2, 0, 100);
        this.y = new dev/sober/setting/IntSetting('Vertical (%)', 'Position down the screen.', 2, 0, 100);
        new dev/sober/setting/IntSetting('Sky angle', 'Height of the lyric line above the horizon.', 20, 5, 65);
        this.elevation = new dev/sober/setting/IntSetting('Sky angle', 'Height of the lyric line above the horizon.', 20, 5, 65);
        new dev/sober/setting/IntSetting('Lyrics offset (ms)', 'Positive values show lines earlier.', 0, -3000, 3000);
        this.sync = new dev/sober/setting/IntSetting('Lyrics offset (ms)', 'Positive values show lines earlier.', 0, -3000, 3000);
        this.add(this.recent);
        this.add(this.x);
        this.add(this.y);
        this.add(this.sky);
        java/util/Objects.requireNonNull(this.sky);
        this.add(this.elevation.visible([lambda: getAsBoolean(this.sky)]));
        java/util/Objects.requireNonNull(this.sky);
        this.add(this.sync.visible([lambda: getAsBoolean(this.sky)]));
        return;
    }
    
     boolean bindable() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     void onEnable() {
            // stack=2 locals=1 len=11
        dusk/StreamHud.media.lyrics = ((java/lang/Boolean) this.sky.get()).booleanValue();
        dusk/StreamHud.media.start();
        dusk/StreamHud.save();
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=4
        dusk/StreamHud.media.stop();
        dusk/StreamHud.save();
        return;
    }
}
