// === dusk/feather/l$r   (dusk/feather/l$r.class)
final class l$r extends java/lang/Record {
    private final float[] primaries;
    private final float primaryWidth;
    private final float[] secondaries;
    private final float secondaryWidth;
    private final float[] tertials;
    private final float tertialWidth;
    private final m$w primary;
    private final m$v primaryShape;
    private final m$w secondary;
    private final m$v secondaryShape;
    private final m$w tertial;
    private final m$v tertialShape;
    private final m$w covert;
    private final m$v covertShape;
    private final m$w down;
    private final m$v downShape;
    private final float sheen;
    private final float fan;
    private final float camber;
    private final float glow;
    
    private void <init>(float[] floatArr, float float, float[] floatArr2, float float2, float[] floatArr3, float float3, m$w mw, m$v mv, m$w mw2, m$v mv2, m$w mw3, m$v mv3, m$w mw4, m$v mv4, m$w mw5, m$v mv5, float float4, float float5, float float6, float float7) {
            // stack=2 locals=21 len=63
        super();
        this.primaries = floatArr;
        this.primaryWidth = float;
        this.secondaries = floatArr2;
        this.secondaryWidth = float2;
        this.tertials = floatArr3;
        this.tertialWidth = float3;
        this.primary = mw;
        this.primaryShape = mv;
        this.secondary = mw2;
        this.secondaryShape = mv2;
        this.tertial = mw3;
        this.tertialShape = mv3;
        this.covert = mw4;
        this.covertShape = mv4;
        this.down = mw5;
        this.downShape = mv5;
        this.sheen = float4;
        this.fan = float5;
        this.camber = float6;
        this.glow = float7;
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
    
     float[] primaries() {
            // stack=1 locals=1 len=3
        return this.primaries;
    }
    
     float primaryWidth() {
            // stack=1 locals=1 len=3
        return this.primaryWidth;
    }
    
     float[] secondaries() {
            // stack=1 locals=1 len=3
        return this.secondaries;
    }
    
     float secondaryWidth() {
            // stack=1 locals=1 len=3
        return this.secondaryWidth;
    }
    
     float[] tertials() {
            // stack=1 locals=1 len=3
        return this.tertials;
    }
    
     float tertialWidth() {
            // stack=1 locals=1 len=3
        return this.tertialWidth;
    }
    
     m$w primary() {
            // stack=1 locals=1 len=3
        return this.primary;
    }
    
     m$v primaryShape() {
            // stack=1 locals=1 len=3
        return this.primaryShape;
    }
    
     m$w secondary() {
            // stack=1 locals=1 len=3
        return this.secondary;
    }
    
     m$v secondaryShape() {
            // stack=1 locals=1 len=3
        return this.secondaryShape;
    }
    
     m$w tertial() {
            // stack=1 locals=1 len=3
        return this.tertial;
    }
    
     m$v tertialShape() {
            // stack=1 locals=1 len=3
        return this.tertialShape;
    }
    
     m$w covert() {
            // stack=1 locals=1 len=3
        return this.covert;
    }
    
     m$v covertShape() {
            // stack=1 locals=1 len=3
        return this.covertShape;
    }
    
     m$w down() {
            // stack=1 locals=1 len=3
        return this.down;
    }
    
     m$v downShape() {
            // stack=1 locals=1 len=3
        return this.downShape;
    }
    
     float sheen() {
            // stack=1 locals=1 len=3
        return this.sheen;
    }
    
     float fan() {
            // stack=1 locals=1 len=3
        return this.fan;
    }
    
     float camber() {
            // stack=1 locals=1 len=3
        return this.camber;
    }
    
     float glow() {
            // stack=1 locals=1 len=3
        return this.glow;
    }
}
