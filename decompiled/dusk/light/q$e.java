// === dusk/light/q$e   (dusk/light/q$e.class)
final class q$e extends java/lang/Record {
    private final int slot;
    private final class_1921 outline;
    private final int firstVertex;
    private final int vertexCount;
    private final class_9801 mesh;
    
    private void <init>(int int, class_1921 class_1921, int int2, int int3, class_9801 class_9801) {
            // stack=2 locals=6 len=18
        super();
        this.slot = int;
        this.outline = class_1921;
        this.firstVertex = int2;
        this.vertexCount = int3;
        this.mesh = class_9801;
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
    
     int slot() {
            // stack=1 locals=1 len=3
        return this.slot;
    }
    
     class_1921 outline() {
            // stack=1 locals=1 len=3
        return this.outline;
    }
    
     int firstVertex() {
            // stack=1 locals=1 len=3
        return this.firstVertex;
    }
    
     int vertexCount() {
            // stack=1 locals=1 len=3
        return this.vertexCount;
    }
    
     class_9801 mesh() {
            // stack=1 locals=1 len=3
        return this.mesh;
    }
    
    static void <clinit>() {
            // stack=0 locals=0 len=1
        return;
    }
}
