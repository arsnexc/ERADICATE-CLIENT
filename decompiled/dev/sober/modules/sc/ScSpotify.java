// === dev/sober/modules/sc/ScSpotify   (dev/sober/modules/sc/ScSpotify.class)
final class ScSpotify extends dev/sober/modules/sc/ScWidget {
    final Setting albumArt;
    final Setting bars;
    final Setting progress;
    final Setting buttons;
    final Setting volumeBar;
    final Setting mcFont;
    final Setting volumeStep;
    final Setting titleColor;
    final Setting artistColor;
    final Setting accentColor;
    final Setting iconColor;
    final Setting tintColor;
    
     void <init>() {
            // stack=12 locals=1 len=170
        super('Spotify', 'Spotify player card. Links to the Spotify app on Windows by itself, no sign in. Open chat to use the buttons.', dev/sober/module/Category.VISUALS, 6, 30, 1, 1);
        this.group('Card');
        new dev/sober/setting/BoolSetting('Album Art', 'Shows the cover of the song.', 1);
        this.albumArt = this.add(new dev/sober/setting/BoolSetting('Album Art', 'Shows the cover of the song.', 1));
        new dev/sober/setting/BoolSetting('Equalizer', 'Little moving bars in the corner while music plays.', 1);
        this.bars = this.add(new dev/sober/setting/BoolSetting('Equalizer', 'Little moving bars in the corner while music plays.', 1));
        new dev/sober/setting/BoolSetting('Progress Bar', 'Shows the time and a bar you can click to jump in the song.', 1);
        this.progress = this.add(new dev/sober/setting/BoolSetting('Progress Bar', 'Shows the time and a bar you can click to jump in the song.', 1));
        new dev/sober/setting/BoolSetting('Buttons', 'Shuffle, back, play and pause, next and repeat.', 1);
        this.buttons = this.add(new dev/sober/setting/BoolSetting('Buttons', 'Shuffle, back, play and pause, next and repeat.', 1));
        new dev/sober/setting/BoolSetting('Volume Bar', "Shows Spotify's own volume next to the buttons.", 1);
        this.volumeBar = this.add(new dev/sober/setting/BoolSetting('Volume Bar', "Shows Spotify's own volume next to the buttons.", 1));
        new dev/sober/setting/BoolSetting('Minecraft Font', "Uses Minecraft's pixel font on the card.", 1);
        this.mcFont = this.add(new dev/sober/setting/BoolSetting('Minecraft Font', "Uses Minecraft's pixel font on the card.", 1));
        new dev/sober/setting/IntSetting('Volume Step', 'How much one scroll on the volume bar changes the volume, in percent.', 5, 1, 20);
        this.volumeStep = this.add(new dev/sober/setting/IntSetting('Volume Step', 'How much one scroll on the volume bar changes the volume, in percent.', 5, 1, 20));
        this.group('Card Colors');
        new dev/sober/render/Color(255, 255, 255, 255);
        new dev/sober/setting/ColorSetting('Title Color', 'Color of the song title.', new dev/sober/render/Color(255, 255, 255, 255));
        this.titleColor = this.add(new dev/sober/setting/ColorSetting('Title Color', 'Color of the song title.', new dev/sober/render/Color(255, 255, 255, 255)));
        new dev/sober/render/Color(178, 184, 198, 255);
        new dev/sober/setting/ColorSetting('Artist Color', 'Color of the artist name and times.', new dev/sober/render/Color(178, 184, 198, 255));
        this.artistColor = this.add(new dev/sober/setting/ColorSetting('Artist Color', 'Color of the artist name and times.', new dev/sober/render/Color(178, 184, 198, 255)));
        new dev/sober/render/Color(255, 143, 171, 255);
        new dev/sober/setting/ColorSetting('Accent Color', 'Play button, progress bar, equalizer and active shuffle or repeat.', new dev/sober/render/Color(255, 143, 171, 255));
        this.accentColor = this.add(new dev/sober/setting/ColorSetting('Accent Color', 'Play button, progress bar, equalizer and active shuffle or repeat.', new dev/sober/render/Color(255, 143, 171, 255)));
        new dev/sober/render/Color(226, 230, 238, 255);
        new dev/sober/setting/ColorSetting('Button Color', 'Color of the other buttons and the volume bar.', new dev/sober/render/Color(226, 230, 238, 255));
        this.iconColor = this.add(new dev/sober/setting/ColorSetting('Button Color', 'Color of the other buttons and the volume bar.', new dev/sober/render/Color(226, 230, 238, 255)));
        new dev/sober/render/Color(20, 18, 30, 60);
        new dev/sober/setting/ColorSetting('Card Tint', 'Color laid over the glass. Turn the alpha up for a solid card.', new dev/sober/render/Color(20, 18, 30, 60));
        this.tintColor = this.add(new dev/sober/setting/ColorSetting('Card Tint', 'Color laid over the glass. Turn the alpha up for a solid card.', new dev/sober/render/Color(20, 18, 30, 60)));
        this.style();
        return;
    }
    
     void onEnable() {
            // stack=0 locals=1 len=2
        dev/sober/music/SpotifyLink.start();
        return;
    }
}
