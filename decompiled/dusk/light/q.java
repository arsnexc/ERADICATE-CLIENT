// === dusk/light/q   (dusk/light/q.class)
final class q extends java/lang/Object {
    private final String name;
    private final class_9799 bytes;
    private final List runs;
    private class_287 builder;
    private int builderSlot;
    private class_1921 builderType;
    private int vertices;
    private GpuBuffer vertexBuffer;
    
     void <init>(String s) {
            // stack=4 locals=2 len=17
        super();
        new net/minecraft/class_9799(65536);
        this.bytes = new net/minecraft/class_9799(65536);
        new java/util/ArrayList();
        this.runs = new java/util/ArrayList();
        this.name = s;
        return;
    }
    
     class_4588 consumer(int int, class_1921 class_1921) {
            // stack=6 locals=3 len=34
        if (this.builder == null) goto L28;
        if (this.builderSlot != int) goto L28;
        if (this.builderType != class_1921) goto L28;
        return this.builder;
          L28:
        this.endRun();
        new net/minecraft/class_287(this.bytes, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382, net/minecraft/class_290.field_1585);
        this.builder = new net/minecraft/class_287(this.bytes, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382, net/minecraft/class_290.field_1585);
        this.builderSlot = int;
        this.builderType = class_1921;
        return this.builder;
    }
    
     boolean isEmpty() {
            // stack=1 locals=1 len=6
        this.endRun();
        return this.runs.isEmpty();
    }
    
     boolean has(int int) {
            // stack=2 locals=4 len=22
        this.endRun();
        o2 = this.runs.iterator();
          L14:
        if (o2.hasNext() == 0) goto L46;
        o3 = ((dusk/light/q$e) o2.next());
        if (o3.slot != int) goto L43;
        return 1;
          L43:
        goto L14;
          L46:
        return 0;
    }
    
    private void endRun() {
            // stack=8 locals=4 len=51
        o1 = this.builder;
        if (o1 != null) goto L10;
        return;
          L10:
        this.builder = null;
        o2 = o1.method_60794();
        if (o2 == null) goto L83;
        if (this.builderType == null) goto L83;
        i3 = o2.method_60822().comp_750();
        new dusk/light/q$e(this.builderSlot, this.builderType, this.vertices, i3, o2);
        this.runs.add(new dusk/light/q$e(this.builderSlot, this.builderType, this.vertices, i3, o2));
        this.vertices = this.vertices + i3;
        goto L91;
          L83:
        if (o2 == null) goto L91;
        o2.close();
          L91:
        this.builderType = null;
        return;
    }
    
     void draw(GpuTextureView gpuTextureView, GpuTextureView gpuTextureView2, boolean boolean) {
            // stack=10 locals=18 len=255
        this.endRun();
        if (this.runs.isEmpty() == 0) goto L43;
        if (boolean == 0) goto L38;
        com/mojang/blaze3d/systems/RenderSystem.getDevice().createCommandEncoder().clearColorTexture(gpuTextureView.texture(), 0);
          L38:
        this.reset();
        return;
          L43:
        o4 = com/mojang/blaze3d/systems/RenderSystem.getDevice();
        o5 = o4.createCommandEncoder();
        i6 = net/minecraft/class_290.field_1585.getVertexSize();
        this.ensureBuffer(o4, (long) this.vertices * (long) i6);
        i7 = 0;
        o8 = this.runs.iterator();
          L94:
        if (o8.hasNext() == 0) goto L175;
        o9 = ((dusk/light/q$e) o8.next());
        o5.writeToBuffer(this.vertexBuffer.slice((long) o9.firstVertex * (long) i6, (long) o9.vertexCount * (long) i6), o9.mesh.method_60818());
        i7 = java/lang/Math.max(i7, o9.vertexCount / 4);
        goto L94;
          L175:
        o8 = com/mojang/blaze3d/systems/RenderSystem.getSequentialBuffer(com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382);
        o9 = o8.method_68274(i7 * 6);
        new org/joml/Matrix4f(com/mojang/blaze3d/systems/RenderSystem.getModelViewMatrix());
        o10 = new org/joml/Matrix4f(com/mojang/blaze3d/systems/RenderSystem.getModelViewMatrix());
        /* new com/mojang/blaze3d/buffers/GpuBufferSlice[] */
        o11 = new array;
        /* new net/minecraft/class_12247$class_12337[] */
        o12 = new array;
        i13 = 0;
          L232:
        if (i13 >= this.runs.size()) goto L360;
        o14 = ((dusk/light/q$e) this.runs.get(i13));
        if (o11[o14.slot] != null) goto L322;
        new org/joml/Vector4f((float) o14.slot / 255.0, 0.0f, 0.0f, 1.0f);
        new org/joml/Vector3f();
        new org/joml/Matrix4f();
        o11[o14.slot] = com/mojang/blaze3d/systems/RenderSystem.getDynamicUniforms().method_71106(o10, new org/joml/Vector4f((float) o14.slot / 255.0, 0.0f, 0.0f, 1.0f), new org/joml/Vector3f(), new org/joml/Matrix4f());
          L322:
        o12[i13] = ((net/minecraft/class_12247$class_12337) ((dusk/lighthooks/M1677) o14.outline).soberGlow$setup().method_75926().get('Sampler0'));
        i13 += 1;
        goto L232;
          L360:
        if (boolean == 0) goto L380;
        goto L383;
          L380:
          L383:
        i13 = [lambda: get(this)].createRenderPass(gpuTextureView, java/util/OptionalInt.of(0), java/util/OptionalInt.empty(), gpuTextureView2, java/util/OptionalDouble.empty());
        i13.setPipeline(dusk/light/Pipelines.RADIANCE_MASK);
        com/mojang/blaze3d/systems/RenderSystem.bindDefaultUniforms(i13);
        i13.setVertexBuffer(0, this.vertexBuffer);
        i13.setIndexBuffer(o9, o8.method_31924());
        o14 = 0;
          L438:
        if (o14 >= this.runs.size()) goto L551;
        o15 = ((dusk/light/q$e) this.runs.get(o14));
        o16 = o12[o14];
        if (o16 != null) goto L483;
        goto L545;
          L483:
        i13.setUniform('DynamicTransforms', o11[o15.slot]);
        i13.bindTexture('Sampler0', o16.comp_5226(), o16.comp_5227());
        i13.drawIndexed(o15.firstVertex, 0, o15.vertexCount / 4 * 6, 1);
          L545:
        o14 += 1;
        goto L438;
          L551:
        if (i13 == null) goto L595;
        i13.close();
        goto L595;
        o14 = o5;
        if (i13 == null) goto L592;
        i13.close();
        goto L592;
        o15 = this.runs.size();
        o14.addSuppressed(o15);
          L592:
        throw o14;
          L595:
        this.reset();
        goto L611;
        o17 = 128;
        this.reset();
        throw o17;
          L611:
        return;
    }
    
     void reset() {
            // stack=2 locals=3 len=24
        this.endRun();
        o1 = this.runs.iterator();
          L14:
        if (o1.hasNext() == 0) goto L43;
        o2 = ((dusk/light/q$e) o1.next());
        o2.mesh.close();
        goto L14;
          L43:
        this.runs.clear();
        this.vertices = 0;
        return;
    }
    
    private void ensureBuffer(GpuDevice gpuDevice, long long) {
            // stack=6 locals=6 len=36
        if (this.vertexBuffer == null) goto L20;
        // lcmp this.vertexBuffer.size() <=> long
        if (cmp < 0) goto L20;
        return;
          L20:
        l4 = 65536;
          L25:
        // lcmp l4 <=> long
        if (cmp >= 0) goto L41;
        l4 = l4 << 1;
        goto L25;
          L41:
        if (this.vertexBuffer == null) goto L55;
        this.vertexBuffer.close();
          L55:
        this.vertexBuffer = gpuDevice.createBuffer([lambda: get(this)], 40, l4);
        return;
    }
    
    private /*syn*/ String lambda$ensureBuffer$1() {
            // stack=1 locals=1 len=4
        return [lambda: makeConcatWithConstants(this.name)];
    }
    
    private /*syn*/ String lambda$draw$0() {
            // stack=1 locals=1 len=4
        return [lambda: makeConcatWithConstants(this.name)];
    }
    
    static void <clinit>() {
            // stack=0 locals=0 len=1
        return;
    }
}
