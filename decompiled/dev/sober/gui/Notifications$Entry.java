// === dev/sober/gui/Notifications$Entry   (dev/sober/gui/Notifications$Entry.class)
final class Notifications$Entry extends java/lang/Object {
    final String title;
    final String message;
    final Notifications$Type type;
    final float duration;
     float age;
     float shownY;
     float flip;
     float bump;
     int count;
     boolean toggle;
     boolean on;
     class_2960 icon;
    
     void <init>(String s, String s2, Notifications$Type notificationsType, float float) {
            // stack=2 locals=5 len=24
        super();
        this.shownY = 6.0;
        this.flip = 1.0f;
        this.count = 1;
        this.title = s;
        this.message = s2;
        this.type = notificationsType;
        this.duration = float;
        return;
    }
}
