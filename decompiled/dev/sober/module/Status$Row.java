// === dev/sober/module/Status$Row   (dev/sober/module/Status$Row.class)
final class Status$Row extends java/lang/Record {
    private final String title;
    private final String detail;
    private final String badge;
    private final int badgeColor;
    private final String link;
    
     void <init>(String s, String s2, String s3, int int, String s4) {
            // stack=2 locals=6 len=18
        super();
        this.title = s;
        this.detail = s2;
        this.badge = s3;
        this.badgeColor = int;
        this.link = s4;
        return;
    }
    
    final String toString() {
            // stack=1 locals=1 len=3
        return [lambda: toString(this)];
    }
    
    final int hashCode() {
            // stack=1 locals=1 len=3
        return [lambda: hashCode(this)];
    }
    
    final boolean equals(Object object) {
            // stack=2 locals=2 len=4
        return [lambda: equals(this, object)];
    }
    
     String title() {
            // stack=1 locals=1 len=3
        return this.title;
    }
    
     String detail() {
            // stack=1 locals=1 len=3
        return this.detail;
    }
    
     String badge() {
            // stack=1 locals=1 len=3
        return this.badge;
    }
    
     int badgeColor() {
            // stack=1 locals=1 len=3
        return this.badgeColor;
    }
    
     String link() {
            // stack=1 locals=1 len=3
        return this.link;
    }
}
