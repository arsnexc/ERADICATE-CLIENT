// === dusk/Wardrobe$Wings   (dusk/Wardrobe$Wings.class)
 class Wardrobe$Wings extends java/lang/Object {
    final Wardrobe$Tint colour;
    final Wardrobe$Amount glow;
    final Wave$Option elytra;
    
     void <init>() {
            // stack=4 locals=1 len=24
        super();
        new dusk/Wardrobe$Tint(dusk/Wardrobe.instance.wingColour);
        this.colour = new dusk/Wardrobe$Tint(dusk/Wardrobe.instance.wingColour);
        new dusk/Wardrobe$Amount(dusk/Wardrobe.instance.brightness);
        this.glow = new dusk/Wardrobe$Amount(dusk/Wardrobe.instance.brightness);
        new dusk/Wave$Option(dusk/Wardrobe.instance.replace);
        this.elytra = new dusk/Wave$Option(dusk/Wardrobe.instance.replace);
        return;
    }
    
     boolean enabled() {
            // stack=1 locals=1 len=13
        if (dusk/Wardrobe.instance.isActive() == 0) goto L31;
        if (((java/lang/Boolean) dusk/Wardrobe.instance.wings.get()).booleanValue() == 0) goto L31;
        goto L32;
          L31:
          L32:
        return 0;
    }
    
     boolean restsOpen() {
            // stack=2 locals=1 len=9
        if (dusk/Wardrobe.instance.rest.get() != dusk/Wardrobe$Rest.Unfolded) goto L19;
        goto L20;
          L19:
          L20:
        return 0;
    }
    
     boolean flapOnJump() {
            // stack=1 locals=1 len=6
        return ((java/lang/Boolean) dusk/Wardrobe.instance.jump.get()).booleanValue();
    }
    
     float size() {
            // stack=2 locals=1 len=9
        return (float) ((java/lang/Integer) dusk/Wardrobe.instance.size.get()).intValue() * 0.009999999776482582;
    }
    
     f selected() {
            // stack=2 locals=1 len=8
        return dusk/feather/f.values()[((dusk/Wardrobe$Design) dusk/Wardrobe.instance.design.get()).ordinal()];
    }
}
