// === dev/sober/util/ShaderOverlay   (dev/sober/util/ShaderOverlay.class)
final class ShaderOverlay extends java/lang/Object {
    private static final MethodHandle SHADER_PACK_IN_USE;
    private static final class_12185 COLLECTOR;
    private static class_11286 projectionBuffer;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static MethodHandle irisProbe() {
            // stack=4 locals=2 len=31
        if (net/fabricmc/loader/api/FabricLoader.getInstance().isModLoaded('iris') != 0) goto L15;
        return null;
          L15:
        o0 = java/lang/Class.forName('net.irisshaders.iris.api.v0.IrisApi');
        /* new java/lang/Class[] */
        /* new java/lang/Object[] */
        o1 = null.invoke(0, new array);
        return java/lang/invoke/MethodHandles.publicLookup().findVirtual(o0, 'isShaderPackInUse', java/lang/invoke/MethodType.methodType(java/lang/Boolean.TYPE)).bindTo(o1);
        o0 = 'getInstance'.getMethod(0, new array);
        return null;
    }
    
    static boolean shaderPackInUse() {
            // stack=1 locals=1 len=10
        if (dev/sober/util/ShaderOverlay.SHADER_PACK_IN_USE != null) goto L8;
        return 0;
          L8:
        return dev/sober/util/ShaderOverlay.SHADER_PACK_IN_USE.invokeExact();
        o0 = <stack-empty>;
        return 0;
    }
    
    static class_12180$class_12181 capture() {
            // stack=1 locals=0 len=12
        if (dev/sober/util/ShaderOverlay.shaderPackInUse() != 0) goto L8;
        return null;
          L8:
        if (dev/sober/util/ShaderOverlay.pending() == 0) goto L21;
        dev/sober/util/ShaderOverlay.COLLECTOR.method_75558();
          L21:
        return net/minecraft/class_12180.method_75554(dev/sober/util/ShaderOverlay.COLLECTOR);
    }
    
    static boolean pending() {
            // stack=1 locals=0 len=8
        if (dev/sober/util/ShaderOverlay.COLLECTOR.method_75560().isEmpty() != 0) goto L18;
        goto L19;
          L18:
          L19:
        return 0;
    }
    
    static void render(class_4184 class_4184, Matrix4f mat, Matrix4f mat2, GpuBufferSlice gpuBufferSlice, GpuBufferSlice gpuBufferSlice2) {
            // stack=5 locals=16 len=149
        if (dev/sober/util/ShaderOverlay.pending() == 0) goto L365;
        new net/minecraft/class_12160();
        o5 = new net/minecraft/class_12160();
        new net/minecraft/class_12160();
        o6 = new net/minecraft/class_12160();
        l7 = net/minecraft/class_156.method_658();
        o9 = dev/sober/util/ShaderOverlay.COLLECTOR.method_75558().iterator();
          L42:
        if (o9.hasNext() == 0) goto L99;
        o10 = ((net/minecraft/class_12185$class_12186) o9.next());
        if (o10.method_75562() == 0) goto L82;
        goto L84;
          L82:
          L84:
        o6.method_75531(o5, o10.method_75857(l7));
        goto L42;
          L99:
        if (o5.method_76659() == 0) goto L115;
        if (o6.method_76659() != 0) goto L365;
          L115:
        new net/minecraft/class_12075();
        o9 = new net/minecraft/class_12075();
        o9.field_63079 = class_4184.method_19332();
        o9.field_63078 = class_4184.method_71156();
        o9.field_63077 = class_4184.method_19328();
        new org/joml/Quaternionf(class_4184.method_23767());
        o9.field_63081 = new org/joml/Quaternionf(class_4184.method_23767());
        o10 = net/minecraft/class_310.method_1551();
        if (dev/sober/util/ShaderOverlay.projectionBuffer != null) goto L190;
        new net/minecraft/class_11286('sober overlay');
        dev/sober/util/ShaderOverlay.projectionBuffer = new net/minecraft/class_11286('sober overlay');
          L190:
        o11 = o10.method_22940().method_23000();
        new net/minecraft/class_4587();
        o12 = new net/minecraft/class_4587();
        o13 = com/mojang/blaze3d/systems/RenderSystem.getModelViewStack();
        o14 = com/mojang/blaze3d/systems/RenderSystem.getShaderFog();
        com/mojang/blaze3d/systems/RenderSystem.backupProjectionMatrix();
        com/mojang/blaze3d/systems/RenderSystem.setProjectionMatrix(dev/sober/util/ShaderOverlay.projectionBuffer.method_71123(mat2), net/minecraft/class_10366.field_54953);
        o13.pushMatrix();
        o13.mul(mat);
        if (o5.method_76659() != 0) goto L277;
        com/mojang/blaze3d/systems/RenderSystem.setShaderFog(gpuBufferSlice);
        o5.method_75477(o12, o11, o9, mat);
        o11.method_22993();
          L277:
        if (o6.method_76659() != 0) goto L329;
        com/mojang/blaze3d/systems/RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(o10.method_1522().method_30278(), 1.0);
        com/mojang/blaze3d/systems/RenderSystem.setShaderFog(gpuBufferSlice2);
        o6.method_75477(o12, o11, o9, mat);
        o11.method_22993();
          L329:
        o13.popMatrix();
        com/mojang/blaze3d/systems/RenderSystem.restoreProjectionMatrix();
        com/mojang/blaze3d/systems/RenderSystem.setShaderFog(o14);
        goto L365;
        o15 = o10.method_75563();
        o13.popMatrix();
        com/mojang/blaze3d/systems/RenderSystem.restoreProjectionMatrix();
        com/mojang/blaze3d/systems/RenderSystem.setShaderFog(o14);
        throw o15;
          L365:
        return;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=7
        dev/sober/util/ShaderOverlay.SHADER_PACK_IN_USE = dev/sober/util/ShaderOverlay.irisProbe();
        new net/minecraft/class_12185();
        dev/sober/util/ShaderOverlay.COLLECTOR = new net/minecraft/class_12185();
        return;
    }
}
