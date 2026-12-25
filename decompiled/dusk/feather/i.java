// === dusk/feather/i   (dusk/feather/i.class)
final class i extends java/lang/Object {
    private static final Object IRIS;
    private static final MethodHandle SHADOW_PASS;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean drawing() {
            // stack=2 locals=1 len=13
        if (dusk/feather/i.IRIS == null) goto L12;
        if (dusk/feather/i.SHADOW_PASS != null) goto L14;
          L12:
        return 0;
          L14:
        return dusk/feather/i.SHADOW_PASS.invoke(dusk/feather/i.IRIS);
        o0 = <stack-empty>;
        return 0;
    }
    
    static void <clinit>() {
            // stack=4 locals=3 len=43
        o0 = null;
        o1 = null;
        if (net/fabricmc/loader/api/FabricLoader.getInstance().isModLoaded('iris') == 0) goto L77;
        o2 = java/lang/Class.forName('net.irisshaders.iris.api.v0.IrisApi');
        /* new java/lang/Class[] */
        /* new java/lang/Object[] */
        o0 = null.invoke(0, new array);
        o1 = java/lang/invoke/MethodHandles.publicLookup().findVirtual(o2, 'isRenderingShadowPass', java/lang/invoke/MethodType.methodType(java/lang/Boolean.TYPE));
        goto L77;
        o2 = 'getInstance'.getMethod(0, new array);
        dusk/Wardrobe.LOGGER.warn('Sober could not ask Iris whether it draws its shadows', o2);
        o0 = null;
        o1 = null;
          L77:
        dusk/feather/i.IRIS = o0;
        dusk/feather/i.SHADOW_PASS = o1;
        return;
    }
}
