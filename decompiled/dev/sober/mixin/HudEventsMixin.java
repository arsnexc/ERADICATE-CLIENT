// === dev/sober/mixin/HudEventsMixin   (dev/sober/mixin/HudEventsMixin.class)
abstract class HudEventsMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$renderHudEvent(class_332 class_332, class_9779 class_9779, CallbackInfo callbackInfo) {
            // stack=3 locals=4 len=10
        dev/sober/event/impl/Render2DEvent.dispatch(class_332, class_9779.method_60637(0));
        dev/sober/gui/OverlayCanvas.renderProviders(class_332);
        return;
    }
}
