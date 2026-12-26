package dev.sober.util;

import dev.sober.gui.Notifications;

/** Module chat helpers: in the original they surface as toast notifications. */
public final class Chat {

    private Chat() {
    }

    public static void info(String title, String message) {
        Notifications.push(title, message, Notifications.Type.INFO);
    }

    public static void success(String title, String message) {
        Notifications.push(title, message, Notifications.Type.SUCCESS);
    }

    public static void warning(String title, String message) {
        Notifications.push(title, message, Notifications.Type.WARNING);
    }

    public static void error(String title, String message) {
        Notifications.push(title, message, Notifications.Type.ERROR);
    }
}
