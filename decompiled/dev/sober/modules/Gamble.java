// === dev/sober/modules/Gamble   (dev/sober/modules/Gamble.class)
 class Gamble extends dev/sober/module/Module {
    
     void <init>() {
            // stack=4 locals=1 len=6
        super('Gamble', 'Ask to open DonutGlint in your browser.', dev/sober/module/Category.DONUT);
        return;
    }
    
     void onEnable() {
            // stack=2 locals=1 len=8
        this.setEnabledSilently(0);
        net/minecraft/class_407.method_49623(dev/sober/modules/Gamble.mc.field_1755, 'https://donutglint.com/');
        return;
    }
    
     boolean showInHud() {
            // stack=1 locals=1 len=2
        return 0;
    }
}
