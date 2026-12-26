package dev.sober.music;

/**
 * Spotify desktop link for the Spotify widget. The original links to the
 * Spotify app on Windows by itself, no sign-in; that OS-level media
 * integration is not available to this build, so start/stop are quiet
 * no-ops keeping the widget's lifecycle faithful.
 */
public final class SpotifyLink {

    private SpotifyLink() {
    }

    public static void start() {
    }

    public static void stop() {
    }
}
