// === dev/sober/util/Chat   (dev/sober/util/Chat.class)
final class Chat extends java/lang/Object {
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void info(String s, String s2) {
            // stack=3 locals=2 len=5
        dev/sober/gui/Notifications.push(s, s2, dev/sober/gui/Notifications$Type.INFO);
        return;
    }
    
    static void success(String s, String s2) {
            // stack=3 locals=2 len=5
        dev/sober/gui/Notifications.push(s, s2, dev/sober/gui/Notifications$Type.SUCCESS);
        return;
    }
    
    static void warning(String s, String s2) {
            // stack=3 locals=2 len=5
        dev/sober/gui/Notifications.push(s, s2, dev/sober/gui/Notifications$Type.WARNING);
        return;
    }
    
    static void error(String s, String s2) {
            // stack=3 locals=2 len=5
        dev/sober/gui/Notifications.push(s, s2, dev/sober/gui/Notifications$Type.ERROR);
        return;
    }
}
