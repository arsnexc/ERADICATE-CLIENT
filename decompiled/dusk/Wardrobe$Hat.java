// === dusk/Wardrobe$Hat   (dusk/Wardrobe$Hat.class)
 class Wardrobe$Hat extends java/lang/Object {
    final Wardrobe$Tint colour;
    final Wave$Option floppy;
    
     void <init>() {
            // stack=4 locals=1 len=17
        super();
        new dusk/Wardrobe$Tint(dusk/Wardrobe.instance.hatColour);
        this.colour = new dusk/Wardrobe$Tint(dusk/Wardrobe.instance.hatColour);
        new dusk/Wave$Option(dusk/Wardrobe.instance.swing);
        this.floppy = new dusk/Wave$Option(dusk/Wardrobe.instance.swing);
        return;
    }
    
     boolean wearing() {
            // stack=1 locals=1 len=13
        if (dusk/Wardrobe.instance.isActive() == 0) goto L31;
        if (((java/lang/Boolean) dusk/Wardrobe.instance.hat.get()).booleanValue() == 0) goto L31;
        goto L32;
          L31:
          L32:
        return 0;
    }
    
     i selected() {
            // stack=2 locals=1 len=8
        return dusk/festive/i.values()[((dusk/Wardrobe$Cap) dusk/Wardrobe.instance.cap.get()).ordinal()];
    }
}
