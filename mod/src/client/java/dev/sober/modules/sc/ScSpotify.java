package dev.sober.modules.sc;

import dev.sober.module.Category;
import dev.sober.music.SpotifyLink;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.ColorSetting;
import dev.sober.setting.IntSetting;

import java.awt.Color;

public final class ScSpotify extends ScWidget {

    public final BoolSetting albumArt;
    public final BoolSetting bars;
    public final BoolSetting progress;
    public final BoolSetting buttons;
    public final BoolSetting volumeBar;
    public final BoolSetting mcFont;
    public final IntSetting volumeStep;
    public final ColorSetting titleColor;
    public final ColorSetting artistColor;
    public final ColorSetting accentColor;
    public final ColorSetting iconColor;
    public final ColorSetting tintColor;

    public ScSpotify() {
        super("Spotify", "Spotify player card. Links to the Spotify app on Windows by itself, no sign in. Open chat to use the buttons.",
                Category.VISUALS, 6, 30, true, true);
        group("Card");
        albumArt = add(new BoolSetting("Album Art", "Shows the cover of the song.", true));
        bars = add(new BoolSetting("Equalizer", "Little moving bars in the corner while music plays.", true));
        progress = add(new BoolSetting("Progress Bar", "Shows the time and a bar you can click to jump in the song.", true));
        buttons = add(new BoolSetting("Buttons", "Shuffle, back, play and pause, next and repeat.", true));
        volumeBar = add(new BoolSetting("Volume Bar", "Shows Spotify's own volume next to the buttons.", true));
        mcFont = add(new BoolSetting("Minecraft Font", "Uses Minecraft's pixel font on the card.", true));
        volumeStep = add(new IntSetting("Volume Step", "How much one scroll on the volume bar changes the volume, in percent.", 5, 1, 20));
        group("Card Colors");
        titleColor = add(new ColorSetting("Title Color", "Color of the song title.", new Color(255, 255, 255, 255)));
        artistColor = add(new ColorSetting("Artist Color", "Color of the artist name and times.", new Color(178, 184, 198, 255)));
        accentColor = add(new ColorSetting("Accent Color", "Play button, progress bar, equalizer and active shuffle or repeat.", new Color(255, 143, 171, 255)));
        iconColor = add(new ColorSetting("Button Color", "Color of the other buttons and the volume bar.", new Color(226, 230, 238, 255)));
        tintColor = add(new ColorSetting("Card Tint", "Color laid over the glass. Turn the alpha up for a solid card.", new Color(20, 18, 30, 60)));
        style();
    }

    @Override
    public void onEnable() {
        SpotifyLink.start();
    }
}
