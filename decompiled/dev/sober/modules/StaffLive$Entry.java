// === dev/sober/modules/StaffLive$Entry   (dev/sober/modules/StaffLive$Entry.class)
final class StaffLive$Entry extends java/lang/Record {
    private final String name;
    private final String platform;
    private final String badge;
    private final int color;
    private final boolean live;
    private final boolean enabled;
    private final String link;
    
     void <init>(String s, String s2, String s3, int int, boolean boolean, boolean boolean2, String s4) {
            // stack=2 locals=8 len=24
        super();
        this.name = s;
        this.platform = s2;
        this.badge = s3;
        this.color = int;
        this.live = boolean;
        this.enabled = boolean2;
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
    
     String name() {
            // stack=1 locals=1 len=3
        return this.name;
    }
    
     String platform() {
            // stack=1 locals=1 len=3
        return this.platform;
    }
    
     String badge() {
            // stack=1 locals=1 len=3
        return this.badge;
    }
    
     int color() {
            // stack=1 locals=1 len=3
        return this.color;
    }
    
     boolean live() {
            // stack=1 locals=1 len=3
        return this.live;
    }
    
     boolean enabled() {
            // stack=1 locals=1 len=3
        return this.enabled;
    }
    
     String link() {
            // stack=1 locals=1 len=3
        return this.link;
    }
}
