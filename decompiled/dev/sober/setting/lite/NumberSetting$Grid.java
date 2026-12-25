// === dev/sober/setting/lite/NumberSetting$Grid   (dev/sober/setting/lite/NumberSetting$Grid.class)
final class NumberSetting$Grid extends dev/sober/setting/IntSetting {
    final /*syn*/ NumberSetting this$0;
    
     void <init>(NumberSetting numberSetting, String s, int int, int int2) {
            // stack=6 locals=5 len=15
        this.this$0 = numberSetting;
        super(s, '', java/lang/Math.max(0, java/lang/Math.min(int2, int)), 0, int2);
        return;
    }
    
     String display() {
            // stack=1 locals=1 len=4
        return this.this$0.formatted();
    }
}
