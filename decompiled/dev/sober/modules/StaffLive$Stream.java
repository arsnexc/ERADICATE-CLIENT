// === dev/sober/modules/StaffLive$Stream   (dev/sober/modules/StaffLive$Stream.class)
final class StaffLive$Stream extends java/lang/Record {
    private final String name;
    private final StaffLive$Platform platform;
    private final String handle;
    private final String link;
    private final Supplier enabled;
    
    private void <init>(String s, StaffLive$Platform staffLivePlatform, String s2, String s3, Supplier supplier) {
            // stack=2 locals=6 len=18
        super();
        this.name = s;
        this.platform = staffLivePlatform;
        this.handle = s2;
        this.link = s3;
        this.enabled = supplier;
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
    
     StaffLive$Platform platform() {
            // stack=1 locals=1 len=3
        return this.platform;
    }
    
     String handle() {
            // stack=1 locals=1 len=3
        return this.handle;
    }
    
     String link() {
            // stack=1 locals=1 len=3
        return this.link;
    }
    
     Supplier enabled() {
            // stack=1 locals=1 len=3
        return this.enabled;
    }
}
