// === dusk/cord/Shaders   (dusk/cord/Shaders.class)
final class Shaders extends dev/sober/module/Module implements net/fabricmc/api/ClientModInitializer {
    private final Setting look;
    private final Path state;
    private final RenderPipeline[] variants;
    private class_6367 copy;
    private boolean ready;
    
     void <init>() {
            // stack=7 locals=1 len=32
        super('Shaders', 'Lumen lighting, contact shadows and block detail.', dev/sober/module/Category.VISUALS);
        this.state = net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-lumen.properties');
        /* new com/mojang/blaze3d/pipeline/RenderPipeline[] */
        6.variants = new array;
        new dev/sober/setting/EnumSetting('Look', 'Natural daylight, warm Amber or cool Alpine', dusk/cord/Shaders$Look.Natural);
        this.look = this.add(new dev/sober/setting/EnumSetting('Look', 'Natural daylight, warm Amber or cool Alpine', dusk/cord/Shaders$Look.Natural));
        this.look.onChanged([lambda: accept(this)]);
        return;
    }
    
     void onInitializeClient() {
            // stack=4 locals=4 len=73
        dev/sober/SoberClient.MODULES.add(this);
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.isRegularFile(0, new array) == 0) goto L129;
        /* new java/nio/file/OpenOption[] */
        o1 = java/nio/file/Files.newInputStream(0, new array);
        new java/util/Properties();
        o2 = new java/util/Properties();
        o2.load(o1);
        this.look.set(dusk/cord/Shaders$Look.valueOf(o2.getProperty('look', 'Natural')));
        this.setEnabledSilently(java/lang/Boolean.parseBoolean(o2.getProperty('nativeEnabled', 'false')));
        if (o1 == null) goto L110;
        o1.close();
        goto L110;
        o2 = this.state;
        if (o1 == null) goto L108;
        o1.close();
        goto L108;
        o3 = this.state;
        o2.addSuppressed(o3);
          L108:
        throw o2;
          L110:
        goto L129;
        o1 = <stack-empty>;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o1))]);
          L129:
        this.ready = 1;
        net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientLifecycleEvents.CLIENT_STOPPING.register([lambda: onClientStopping(this)]);
        net/fabricmc/fabric/api/client/rendering/v1/world/WorldRenderEvents.END_MAIN.register([lambda: endMain(this)]);
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=3
        this.save();
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=5
        this.release();
        this.save();
        return;
    }
    
    private void release() {
            // stack=2 locals=1 len=10
        if (this.copy == null) goto L19;
        this.copy.method_1238();
        this.copy = null;
          L19:
        return;
    }
    
    private void save() {
            // stack=3 locals=5 len=59
        if (this.ready != 0) goto L8;
        return;
          L8:
        new java/util/Properties();
        o1 = new java/util/Properties();
        o1.setProperty('look', ((dusk/cord/Shaders$Look) this.look.get()).name());
        o1.setProperty('nativeEnabled', java/lang/Boolean.toString(this.isActive()));
        /* new java/nio/file/OpenOption[] */
        o2 = java/nio/file/Files.newOutputStream(0, new array);
        o1.store(o2, 'Sober Lumen');
        if (o2 == null) goto L103;
        o2.close();
        goto L103;
        o3 = this.state;
        if (o2 == null) goto L101;
        o2.close();
        goto L101;
        o4 = <stack-empty>;
        o3.addSuppressed(o4);
          L101:
        throw o3;
          L103:
        goto L122;
        o2 = <stack-empty>;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o2))]);
          L122:
        return;
    }
    
    private RenderPipeline pipeline(boolean boolean) {
            // stack=6 locals=3 len=69
        if (boolean == 0) goto L21;
        goto L22;
          L21:
          L22:
        i2 = 3 + 0;
        if (this.variants[i2] != null) goto L150;
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        if (boolean == 0) goto L98;
        goto L99;
          L98:
          L99:
        0[com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sobercord', [lambda: makeConcatWithConstants(i2)])).withVertexShader('core/screenquad').withFragmentShader(net/minecraft/class_2960.method_60655('sobercord', 'core/lumen')).withShaderDefine('LOOK', i2 % 3)] = 'SUBMERGED'.withShaderDefine(1, 0).withUniform('Projection', net/minecraft/class_10789.field_60031).withSampler('Scene').withSampler('Depth').withDepthWrite(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withCull(0).withVertexFormat(net/minecraft/class_290.field_60033, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379).build();
          L150:
        return this.variants[i2];
    }
    
    private void render(class_310 class_310) {
            // stack=10 locals=9 len=143
        o2 = class_310.method_1522();
        if (o2.field_1482 <= 0) goto L26;
        if (o2.field_1481 <= 0) goto L26;
        if (o2.method_71640() != null) goto L27;
          L26:
        return;
          L27:
        o3 = com/mojang/blaze3d/systems/RenderSystem.getDevice();
        if (dusk/cord/ClearView.on() != 0) goto L58;
        if (class_310.field_1773.method_19418().method_19334() != net/minecraft/class_5636.field_27886) goto L58;
        goto L59;
          L58:
          L59:
        o4 = 1.pipeline(0);
        if (o3.precompilePipeline(o4).isValid() != 0) goto L91;
        new java/lang/IllegalStateException('Lumen compile failed');
        throw new java/lang/IllegalStateException('Lumen compile failed');
          L91:
        if (this.copy != null) goto L124;
        new net/minecraft/class_6367('Lumen scene', o2.field_1482, o2.field_1481, 0);
        this.copy = new net/minecraft/class_6367('Lumen scene', o2.field_1482, o2.field_1481, 0);
        goto L167;
          L124:
        if (this.copy.field_1482 != o2.field_1482) goto L152;
        if (this.copy.field_1481 == o2.field_1481) goto L167;
          L152:
        this.copy.method_1234(o2.field_1482, o2.field_1481);
          L167:
        o5 = o3.createCommandEncoder();
        o5.copyTextureToTexture(o2.method_30277(), this.copy.method_30277(), 0, 0, 0, 0, 0, o2.field_1482, o2.field_1481);
        o6 = o5.createRenderPass([lambda: get()], o2.method_71639(), java/util/OptionalInt.empty());
        o6.setPipeline(o4);
        com/mojang/blaze3d/systems/RenderSystem.bindDefaultUniforms(o6);
        o6.bindTexture('Scene', this.copy.method_71639(), com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75294(com/mojang/blaze3d/textures/FilterMode.LINEAR));
        o6.bindTexture('Depth', o2.method_71640(), com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75294(com/mojang/blaze3d/textures/FilterMode.NEAREST));
        o6.draw(0, 3);
        if (o6 == null) goto L343;
        o6.close();
        goto L343;
        o7 = this;
        if (o6 == null) goto L340;
        o6.close();
        goto L340;
        o8 = <stack-empty>;
        o7.addSuppressed(o8);
          L340:
        throw o7;
          L343:
        return;
    }
    
    private static /*syn*/ String lambda$render$3() {
            // stack=1 locals=0 len=2
        return 'Lumen';
    }
    
    private /*syn*/ void lambda$onInitializeClient$2(WorldRenderContext worldRenderContext) {
            // stack=3 locals=4 len=23
        if (this.isActive() != 0) goto L8;
        return;
          L8:
        o2 = net/minecraft/class_310.method_1551();
        this.render(o2);
        goto L44;
        o3 = <stack-empty>;
        this.setEnabled(0);
        o3.printStackTrace();
        o2.field_1705.method_1758(net/minecraft/class_2561.method_43470('Lumen disabled after a render error. Check the log.'), 0);
          L44:
        return;
    }
    
    private /*syn*/ void lambda$onInitializeClient$1(class_310 class_310) {
            // stack=1 locals=2 len=3
        this.release();
        return;
    }
    
    private /*syn*/ void lambda$new$0(Shaders$Look shadersLook) {
            // stack=1 locals=2 len=3
        this.save();
        return;
    }
}
