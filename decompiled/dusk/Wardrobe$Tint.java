// === dusk/Wardrobe$Tint   (dusk/Wardrobe$Tint.class)
final class Wardrobe$Tint extends java/lang/Record {
    private final ColorSetting s;
    
     void <init>(ColorSetting colorSetting) {
            // stack=2 locals=2 len=6
        super();
        this.s = colorSetting;
        return;
    }
    
     Integer get() {
            // stack=1 locals=1 len=7
        return java/lang/Integer.valueOf(((dev/sober/render/Color) this.s.get()).packed());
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
    
     ColorSetting s() {
            // stack=1 locals=1 len=3
        return this.s;
    }
}
