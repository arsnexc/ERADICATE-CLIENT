// === dusk/camhooks/GameRendererMixin   (dusk/camhooks/GameRendererMixin.class)
abstract class GameRendererMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private boolean sober$freecamHands(class_5498 class_5498, Operation operation) {
            // stack=5 locals=4 len=27
        /* new java/lang/Object[] */
        new array[0] = class_5498;
        if (((java/lang/Boolean) 1.call(new array)).booleanValue() == 0) goto L25;
        return 1;
          L25:
        o3 = ((dev/sober/modules/Freecam) dusk/Cameras.lookup(dev/sober/SoberClient.MODULES, class dev/sober/modules/Freecam));
        if (o3 == null) goto L52;
        if (o3.showsHands() == 0) goto L52;
        goto L53;
          L52:
          L53:
        return 0;
    }
}
