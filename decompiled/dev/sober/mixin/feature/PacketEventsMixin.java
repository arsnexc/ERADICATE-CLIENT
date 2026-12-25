// === dev/sober/mixin/feature/PacketEventsMixin   (dev/sober/mixin/feature/PacketEventsMixin.class)
abstract class PacketEventsMixin extends java/lang/Object {
    private final BooleanSupplier sober$connectionActive;
    
     void <init>() {
            // stack=2 locals=1 len=7
        super();
        this.sober$connectionActive = [lambda: getAsBoolean(this)];
        return;
    }
    
    abstract boolean method_10758();
    
    abstract class_2598 method_36121();
    
    private void sober$onPacketReceive(ChannelHandlerContext channelHandlerContext, class_2596 class_2596, CallbackInfo callbackInfo) {
            // stack=2 locals=4 len=15
        if (this.method_36121() != net/minecraft/class_2598.field_11942) goto L32;
        if (dev/sober/event/impl/PacketReceiveNettyEvent.dispatchSync(class_2596) == 0) goto L24;
        callbackInfo.cancel();
        goto L32;
          L24:
        dev/sober/event/impl/PacketReceiveEvent.dispatchAsync(class_2596, this.sober$connectionActive);
          L32:
        return;
    }
    
    private void sober$onPacketSend(class_2596 class_2596, ChannelFutureListener channelFutureListener, boolean boolean, CallbackInfo callbackInfo) {
            // stack=2 locals=5 len=10
        if (this.method_36121() != net/minecraft/class_2598.field_11942) goto L22;
        if (dev/sober/event/impl/PacketSendEvent.dispatchSync(class_2596) == 0) goto L22;
        callbackInfo.cancel();
          L22:
        return;
    }
}
