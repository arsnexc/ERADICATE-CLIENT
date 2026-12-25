// === dusk/NvgCanvas$GlState   (dusk/NvgCanvas$GlState.class)
final class NvgCanvas$GlState extends java/lang/Object {
     int drawFbo;
     int readFbo;
    final int[] viewport;
    final int[] scissorBox;
     int program;
     int vao;
     int arrayBuffer;
     int packBuffer;
     int unpackBuffer;
     int uniformBuffer;
     int ubo0;
     long ubo0Start;
     long ubo0Size;
     int activeTexture;
     int texture0;
     int sampler0;
     boolean blend;
     boolean cull;
     boolean depthTest;
     boolean stencilTest;
     boolean scissorTest;
     boolean logicOp;
     int blendSrcRgb;
     int blendDstRgb;
     int blendSrcAlpha;
     int blendDstAlpha;
     int blendEqRgb;
     int blendEqAlpha;
    final int[] colorMask;
     boolean depthMask;
     int cullMode;
     int frontFace;
     int stencilWriteMask;
     int stencilFunc;
     int stencilRef;
     int stencilValueMask;
     int stencilFail;
     int stencilPassDepthFail;
     int stencilPassDepthPass;
    final float[] clearColor;
     int clearStencil;
     int unpackAlignment;
     int unpackRowLength;
     int unpackSkipPixels;
     int unpackSkipRows;
     int packAlignment;
     int packRowLength;
     int packSkipPixels;
     int packSkipRows;
    
    private void <init>() {
            // stack=2 locals=1 len=19
        super();
        4.viewport = new prim array;
        4.scissorBox = new prim array;
        4.colorMask = new prim array;
        4.clearColor = new prim array;
        return;
    }
    
     void save() {
            // stack=3 locals=1 len=209
        this.drawFbo = org/lwjgl/opengl/GL33C.glGetInteger(36006);
        this.readFbo = org/lwjgl/opengl/GL33C.glGetInteger(36010);
        org/lwjgl/opengl/GL33C.glGetIntegerv(2978, this.viewport);
        org/lwjgl/opengl/GL33C.glGetIntegerv(3088, this.scissorBox);
        this.program = org/lwjgl/opengl/GL33C.glGetInteger(35725);
        this.vao = org/lwjgl/opengl/GL33C.glGetInteger(34229);
        this.arrayBuffer = org/lwjgl/opengl/GL33C.glGetInteger(34964);
        this.packBuffer = org/lwjgl/opengl/GL33C.glGetInteger(35053);
        this.unpackBuffer = org/lwjgl/opengl/GL33C.glGetInteger(35055);
        this.uniformBuffer = org/lwjgl/opengl/GL33C.glGetInteger(35368);
        this.ubo0 = org/lwjgl/opengl/GL33C.glGetIntegeri(35368, 0);
        this.ubo0Start = org/lwjgl/opengl/GL33C.glGetInteger64i(35369, 0);
        this.ubo0Size = org/lwjgl/opengl/GL33C.glGetInteger64i(35370, 0);
        this.activeTexture = org/lwjgl/opengl/GL33C.glGetInteger(34016);
        org/lwjgl/opengl/GL33C.glActiveTexture(33984);
        this.texture0 = org/lwjgl/opengl/GL33C.glGetInteger(32873);
        this.sampler0 = org/lwjgl/opengl/GL33C.glGetInteger(35097);
        org/lwjgl/opengl/GL33C.glActiveTexture(this.activeTexture);
        this.blend = org/lwjgl/opengl/GL33C.glIsEnabled(3042);
        this.cull = org/lwjgl/opengl/GL33C.glIsEnabled(2884);
        this.depthTest = org/lwjgl/opengl/GL33C.glIsEnabled(2929);
        this.stencilTest = org/lwjgl/opengl/GL33C.glIsEnabled(2960);
        this.scissorTest = org/lwjgl/opengl/GL33C.glIsEnabled(3089);
        this.logicOp = org/lwjgl/opengl/GL33C.glIsEnabled(3058);
        this.blendSrcRgb = org/lwjgl/opengl/GL33C.glGetInteger(32969);
        this.blendDstRgb = org/lwjgl/opengl/GL33C.glGetInteger(32968);
        this.blendSrcAlpha = org/lwjgl/opengl/GL33C.glGetInteger(32971);
        this.blendDstAlpha = org/lwjgl/opengl/GL33C.glGetInteger(32970);
        this.blendEqRgb = org/lwjgl/opengl/GL33C.glGetInteger(32777);
        this.blendEqAlpha = org/lwjgl/opengl/GL33C.glGetInteger(34877);
        org/lwjgl/opengl/GL33C.glGetIntegerv(3107, this.colorMask);
        if (org/lwjgl/opengl/GL33C.glGetInteger(2930) == 0) goto L299;
        goto L300;
          L299:
          L300:
        1.depthMask = 0;
        this.cullMode = org/lwjgl/opengl/GL33C.glGetInteger(2885);
        this.frontFace = org/lwjgl/opengl/GL33C.glGetInteger(2886);
        this.stencilWriteMask = org/lwjgl/opengl/GL33C.glGetInteger(2968);
        this.stencilFunc = org/lwjgl/opengl/GL33C.glGetInteger(2962);
        this.stencilRef = org/lwjgl/opengl/GL33C.glGetInteger(2967);
        this.stencilValueMask = org/lwjgl/opengl/GL33C.glGetInteger(2963);
        this.stencilFail = org/lwjgl/opengl/GL33C.glGetInteger(2964);
        this.stencilPassDepthFail = org/lwjgl/opengl/GL33C.glGetInteger(2965);
        this.stencilPassDepthPass = org/lwjgl/opengl/GL33C.glGetInteger(2966);
        org/lwjgl/opengl/GL33C.glGetFloatv(3106, this.clearColor);
        this.clearStencil = org/lwjgl/opengl/GL33C.glGetInteger(2961);
        this.unpackAlignment = org/lwjgl/opengl/GL33C.glGetInteger(3317);
        this.unpackRowLength = org/lwjgl/opengl/GL33C.glGetInteger(3314);
        this.unpackSkipPixels = org/lwjgl/opengl/GL33C.glGetInteger(3316);
        this.unpackSkipRows = org/lwjgl/opengl/GL33C.glGetInteger(3315);
        this.packAlignment = org/lwjgl/opengl/GL33C.glGetInteger(3333);
        this.packRowLength = org/lwjgl/opengl/GL33C.glGetInteger(3330);
        this.packSkipPixels = org/lwjgl/opengl/GL33C.glGetInteger(3332);
        this.packSkipRows = org/lwjgl/opengl/GL33C.glGetInteger(3331);
        return;
    }
    
     void restore() {
            // stack=7 locals=1 len=250
        org/lwjgl/opengl/GL33C.glBindFramebuffer(36009, this.drawFbo);
        org/lwjgl/opengl/GL33C.glBindFramebuffer(36008, this.readFbo);
        org/lwjgl/opengl/GL33C.glViewport(this.viewport[0], this.viewport[1], this.viewport[2], this.viewport[3]);
        org/lwjgl/opengl/GL33C.glScissor(this.scissorBox[0], this.scissorBox[1], this.scissorBox[2], this.scissorBox[3]);
        org/lwjgl/opengl/GL33C.glUseProgram(this.program);
        org/lwjgl/opengl/GL33C.glBindVertexArray(this.vao);
        org/lwjgl/opengl/GL33C.glBindBuffer(34962, this.arrayBuffer);
        org/lwjgl/opengl/GL33C.glBindBuffer(35051, this.packBuffer);
        org/lwjgl/opengl/GL33C.glBindBuffer(35052, this.unpackBuffer);
        if (this.ubo0 == 0) goto L150;
        // lcmp this.ubo0Size <=> 0L
        if (cmp <= 0) goto L150;
        org/lwjgl/opengl/GL33C.glBindBufferRange(35345, 0, this.ubo0, this.ubo0Start, this.ubo0Size);
        goto L160;
          L150:
        org/lwjgl/opengl/GL33C.glBindBufferBase(35345, 0, this.ubo0);
          L160:
        org/lwjgl/opengl/GL33C.glBindBuffer(35345, this.uniformBuffer);
        org/lwjgl/opengl/GL33C.glActiveTexture(33984);
        org/lwjgl/opengl/GL33C.glBindTexture(3553, this.texture0);
        org/lwjgl/opengl/GL33C.glBindSampler(0, this.sampler0);
        org/lwjgl/opengl/GL33C.glActiveTexture(this.activeTexture);
        dusk/NvgCanvas$GlState.toggle(3042, this.blend);
        dusk/NvgCanvas$GlState.toggle(2884, this.cull);
        dusk/NvgCanvas$GlState.toggle(2929, this.depthTest);
        dusk/NvgCanvas$GlState.toggle(2960, this.stencilTest);
        dusk/NvgCanvas$GlState.toggle(3089, this.scissorTest);
        dusk/NvgCanvas$GlState.toggle(3058, this.logicOp);
        org/lwjgl/opengl/GL33C.glBlendFuncSeparate(this.blendSrcRgb, this.blendDstRgb, this.blendSrcAlpha, this.blendDstAlpha);
        org/lwjgl/opengl/GL33C.glBlendEquationSeparate(this.blendEqRgb, this.blendEqAlpha);
        if (this.colorMask[0] == 0) goto L302;
        goto L303;
          L302:
          L303:
        if (this.colorMask[1] == 0) goto L316;
        goto L317;
          L316:
          L317:
        if (this.colorMask[2] == 0) goto L330;
        goto L331;
          L330:
          L331:
        if (this.colorMask[3] == 0) goto L344;
        goto L345;
          L344:
          L345:
        org/lwjgl/opengl/GL33C.glColorMask(1, 0, 1, 0);
        org/lwjgl/opengl/GL33C.glDepthMask(this.depthMask);
        org/lwjgl/opengl/GL33C.glCullFace(this.cullMode);
        org/lwjgl/opengl/GL33C.glFrontFace(this.frontFace);
        org/lwjgl/opengl/GL33C.glStencilMask(this.stencilWriteMask);
        org/lwjgl/opengl/GL33C.glStencilFunc(this.stencilFunc, this.stencilRef, this.stencilValueMask);
        org/lwjgl/opengl/GL33C.glStencilOp(this.stencilFail, this.stencilPassDepthFail, this.stencilPassDepthPass);
        org/lwjgl/opengl/GL33C.glClearColor(this.clearColor[0], this.clearColor[1], this.clearColor[2], this.clearColor[3]);
        org/lwjgl/opengl/GL33C.glClearStencil(this.clearStencil);
        org/lwjgl/opengl/GL33C.glPixelStorei(3317, this.unpackAlignment);
        org/lwjgl/opengl/GL33C.glPixelStorei(3314, this.unpackRowLength);
        org/lwjgl/opengl/GL33C.glPixelStorei(3316, this.unpackSkipPixels);
        org/lwjgl/opengl/GL33C.glPixelStorei(3315, this.unpackSkipRows);
        org/lwjgl/opengl/GL33C.glPixelStorei(3333, this.packAlignment);
        org/lwjgl/opengl/GL33C.glPixelStorei(3330, this.packRowLength);
        org/lwjgl/opengl/GL33C.glPixelStorei(3332, this.packSkipPixels);
        org/lwjgl/opengl/GL33C.glPixelStorei(3331, this.packSkipRows);
        return;
    }
    
    private static void toggle(int int, boolean boolean) {
            // stack=1 locals=2 len=8
        if (boolean == 0) goto L11;
        org/lwjgl/opengl/GL33C.glEnable(int);
        goto L15;
          L11:
        org/lwjgl/opengl/GL33C.glDisable(int);
          L15:
        return;
    }
}
