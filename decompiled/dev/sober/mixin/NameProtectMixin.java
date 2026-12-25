// === dev/sober/mixin/NameProtectMixin   (dev/sober/mixin/NameProtectMixin.class)
abstract class NameProtectMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static String sober$nameProtect(String s) {
            // stack=1 locals=1 len=3
        return dev/sober/modules/sc/NameProtect.replace(s);
    }
}
