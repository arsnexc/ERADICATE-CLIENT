// === dusk/festive/b$r   (dusk/festive/b$r.class)
final class b$r extends java/lang/Object {
    private static final int MAX;
    final float[] position;
    final float[] normal;
    final float[] uv;
    final int[] colour;
    final int[] glow;
     int vertices;
     boolean glows;
    
     void <init>() {
            // stack=2 locals=1 len=23
        super();
        5760.position = new prim array;
        5760.normal = new prim array;
        3840.uv = new prim array;
        1920.colour = new prim array;
        1920.glow = new prim array;
        return;
    }
    
     void clear() {
            // stack=2 locals=1 len=7
        this.vertices = 0;
        this.glows = 0;
        return;
    }
    
     void emit(class_4587$class_4665 class_4587class_4665, class_4588 class_4588, int int, int int2) {
            // stack=7 locals=6 len=89
        i5 = 0;
          L3:
        if (i5 >= this.vertices) goto L153;
        class_4588.method_56824(class_4587class_4665, this.position[i5 * 3] / 16.0, this.position[i5 * 3 + 1] / 16.0, this.position[i5 * 3 + 2] / 16.0).method_39415(this.colour[i5]).method_22913(this.uv[i5 * 2], this.uv[i5 * 2 + 1]).method_22922(int2).method_60803(int).method_60831(class_4587class_4665, this.normal[i5 * 3], this.normal[i5 * 3 + 1], this.normal[i5 * 3 + 2]);
        i5 += 1;
        goto L3;
          L153:
        return;
    }
    
     void emitGlow(class_4587$class_4665 class_4587class_4665, class_4588 class_4588, int int) {
            // stack=7 locals=6 len=107
        i4 = 0;
          L3:
        if (i4 >= this.vertices) goto L188;
        if (this.glow[i4] >>> 24 > 2) goto L29;
        goto L182;
          L29:
        i5 = i4;
          L33:
        if (i5 >= i4 + 4) goto L182;
        class_4588.method_56824(class_4587class_4665, this.position[i5 * 3] / 16.0, this.position[i5 * 3 + 1] / 16.0, this.position[i5 * 3 + 2] / 16.0).method_39415(this.glow[i5]).method_22913(this.uv[i5 * 2], this.uv[i5 * 2 + 1]).method_22922(0).method_60803(int).method_60831(class_4587class_4665, this.normal[i5 * 3], this.normal[i5 * 3 + 1], this.normal[i5 * 3 + 2]);
        i5 += 1;
        goto L33;
          L182:
        i4 += 4;
        goto L3;
          L188:
        return;
    }
    
    private void vertex(Vector3f vector3f, Vector3f vector3f2, float float, float float2, int int, int int2) {
            // stack=4 locals=8 len=96
        if (this.vertices < 1920) goto L11;
        return;
          L11:
        this.vertices.vertices = this.vertices + 1;
        i7 = this;
        this.position[i7 * 3] = vector3f.x;
        this.position[i7 * 3 + 1] = vector3f.y;
        this.position[i7 * 3 + 2] = vector3f.z;
        this.normal[i7 * 3] = vector3f2.x;
        this.normal[i7 * 3 + 1] = vector3f2.y;
        this.normal[i7 * 3 + 2] = vector3f2.z;
        this.uv[i7 * 2] = float;
        this.uv[i7 * 2 + 1] = float2;
        this.colour[i7] = int;
        this.glow[i7] = int2;
        return;
    }
}
