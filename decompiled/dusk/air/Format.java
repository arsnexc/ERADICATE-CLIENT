// === dusk/air/Format   (dusk/air/Format.class)
final class Format extends java/lang/Object {
    static final VertexFormatElement POS_LOCAL;
    static final VertexFormatElement UV_SIZE;
    static final VertexFormatElement RADII;
    static final VertexFormatElement PARAMS;
    static final VertexFormatElement CLIP;
    static final VertexFormatElement EXTRA;
    static final VertexFormatElement COLOR2;
    static final VertexFormat UI;
    static final int VERTEX_SIZE;
    static final int QUAD_SIZE;
    static final VertexFormat AMBIENCE;
    static final int AMBIENCE_VERTEX_SIZE;
    static final int OFF_POS_LOCAL;
    static final int OFF_UV_SIZE;
    static final int OFF_RADII;
    static final int OFF_PARAMS;
    static final int OFF_CLIP;
    static final int OFF_EXTRA;
    static final int OFF_COLOR;
    static final int OFF_COLOR2;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static VertexFormatElement allocate(VertexFormatElement$Type vertexFormatElementType, VertexFormatElement$Usage vertexFormatElementUsage, int int) {
            // stack=5 locals=4 len=22
        i3 = 31;
          L3:
        if (i3 <= 6) goto L31;
        if (com/mojang/blaze3d/vertex/VertexFormatElement.byId(i3) != null) goto L25;
        return com/mojang/blaze3d/vertex/VertexFormatElement.register(i3, 0, vertexFormatElementType, vertexFormatElementUsage, int);
          L25:
        i3 += 255;
        goto L3;
          L31:
        new java/lang/IllegalStateException('Sober: no free vertex format element ids left');
        throw new java/lang/IllegalStateException('Sober: no free vertex format element ids left');
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=109
        dusk/air/Format.POS_LOCAL = dusk/air/Format.allocate(com/mojang/blaze3d/vertex/VertexFormatElement$Type.FLOAT, com/mojang/blaze3d/vertex/VertexFormatElement$Usage.GENERIC, 4);
        dusk/air/Format.UV_SIZE = dusk/air/Format.allocate(com/mojang/blaze3d/vertex/VertexFormatElement$Type.FLOAT, com/mojang/blaze3d/vertex/VertexFormatElement$Usage.GENERIC, 4);
        dusk/air/Format.RADII = dusk/air/Format.allocate(com/mojang/blaze3d/vertex/VertexFormatElement$Type.FLOAT, com/mojang/blaze3d/vertex/VertexFormatElement$Usage.GENERIC, 4);
        dusk/air/Format.PARAMS = dusk/air/Format.allocate(com/mojang/blaze3d/vertex/VertexFormatElement$Type.FLOAT, com/mojang/blaze3d/vertex/VertexFormatElement$Usage.GENERIC, 4);
        dusk/air/Format.CLIP = dusk/air/Format.allocate(com/mojang/blaze3d/vertex/VertexFormatElement$Type.FLOAT, com/mojang/blaze3d/vertex/VertexFormatElement$Usage.GENERIC, 4);
        dusk/air/Format.EXTRA = dusk/air/Format.allocate(com/mojang/blaze3d/vertex/VertexFormatElement$Type.FLOAT, com/mojang/blaze3d/vertex/VertexFormatElement$Usage.GENERIC, 4);
        dusk/air/Format.COLOR2 = dusk/air/Format.allocate(com/mojang/blaze3d/vertex/VertexFormatElement$Type.UBYTE, com/mojang/blaze3d/vertex/VertexFormatElement$Usage.COLOR, 4);
        dusk/air/Format.UI = com/mojang/blaze3d/vertex/VertexFormat.builder().add('PosLocal', dusk/air/Format.POS_LOCAL).add('UvSize', dusk/air/Format.UV_SIZE).add('Radii', dusk/air/Format.RADII).add('Params', dusk/air/Format.PARAMS).add('Clip', dusk/air/Format.CLIP).add('Extra', dusk/air/Format.EXTRA).add('Color', com/mojang/blaze3d/vertex/VertexFormatElement.COLOR).add('Color2', dusk/air/Format.COLOR2).build();
        dusk/air/Format.VERTEX_SIZE = dusk/air/Format.UI.getVertexSize();
        dusk/air/Format.QUAD_SIZE = dusk/air/Format.VERTEX_SIZE * 4;
        dusk/air/Format.AMBIENCE = com/mojang/blaze3d/vertex/VertexFormat.builder().add('Center', dusk/air/Format.POS_LOCAL).add('Shape', dusk/air/Format.UV_SIZE).add('Orient', dusk/air/Format.RADII).add('Color', com/mojang/blaze3d/vertex/VertexFormatElement.COLOR).add('Color2', dusk/air/Format.COLOR2).build();
        dusk/air/Format.AMBIENCE_VERTEX_SIZE = dusk/air/Format.AMBIENCE.getVertexSize();
        if (dusk/air/Format.VERTEX_SIZE == 104) goto L263;
        new java/lang/IllegalStateException([lambda: makeConcatWithConstants(dusk/air/Format.VERTEX_SIZE)]);
        throw new java/lang/IllegalStateException([lambda: makeConcatWithConstants(dusk/air/Format.VERTEX_SIZE)]);
          L263:
        if (dusk/air/Format.AMBIENCE_VERTEX_SIZE == 56) goto L287;
        new java/lang/IllegalStateException([lambda: makeConcatWithConstants(dusk/air/Format.AMBIENCE_VERTEX_SIZE)]);
        throw new java/lang/IllegalStateException([lambda: makeConcatWithConstants(dusk/air/Format.AMBIENCE_VERTEX_SIZE)]);
          L287:
        return;
    }
}
