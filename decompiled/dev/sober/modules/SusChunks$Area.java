// === dev/sober/modules/SusChunks$Area   (dev/sober/modules/SusChunks$Area.class)
final class SusChunks$Area extends java/lang/Object {
     LongOpenHashSet chunks;
     double hours;
     boolean atLeast;
     int geodes;
     int mined;
     double cx;
     double cz;
     float shown;
     float[] verts;
     int[] quads;
     int[] colors;
     int quadCount;
     float[] edges;
     float[] edgeAlpha;
     int edgeCount;
     int builtFor;
     String lights;
    
     void <init>() {
            // stack=3 locals=1 len=31
        super();
        new it/unimi/dsi/fastutil/longs/LongOpenHashSet();
        this.chunks = new it/unimi/dsi/fastutil/longs/LongOpenHashSet();
        0.verts = new prim array;
        0.quads = new prim array;
        0.colors = new prim array;
        0.edges = new prim array;
        0.edgeAlpha = new prim array;
        this.builtFor = 1;
        return;
    }
}
