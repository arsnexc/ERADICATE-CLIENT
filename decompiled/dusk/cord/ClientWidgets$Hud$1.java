// === dusk/cord/ClientWidgets$Hud$1   (dusk/cord/ClientWidgets$Hud$1.class)
 class ClientWidgets$Hud$1 extends dusk/cord/ClientWidgets$Widget {
    final /*syn*/ Setting val$show;
    final /*syn*/ ClientWidgets$Hud this$1;
    
     void <init>(ClientWidgets$Hud clientWidgetsHud, String s, String s2, Setting setting) {
            // stack=4 locals=5 len=13
        this.this$1 = clientWidgetsHud;
        this.val$show = setting;
        super(clientWidgetsHud.this$0, s, s2);
        return;
    }
    
     boolean isActive() {
            // stack=1 locals=1 len=16
        if (this.this$1.this$0.hud.isActive() == 0) goto L36;
        if (((java/lang/Boolean) this.val$show.get()).booleanValue() == 0) goto L36;
        goto L37;
          L36:
          L37:
        return 0;
    }
}
