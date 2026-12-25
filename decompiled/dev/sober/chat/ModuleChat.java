// === dev/sober/chat/ModuleChat   (dev/sober/chat/ModuleChat.class)
final class ModuleChat extends java/lang/Object {
    private static final String HEADER;
    private static final int DARK_GREY;
    private static final int GREY;
    private static final int WHITE;
    private static final int DANGER;
    private static final int GOOD;
    private static final int WARN;
    private static final int VALUE;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static ModuleChat$Body body() {
            // stack=2 locals=0 len=4
        new dev/sober/chat/ModuleChat$Body();
        return new dev/sober/chat/ModuleChat$Body();
    }
    
    static void send(BusModule busModule, class_2561 class_2561) {
            // stack=2 locals=2 len=5
        dev/sober/chat/ModuleChat.onClientThread([lambda: run(busModule, class_2561)]);
        return;
    }
    
    static void send(BusModule busModule, ModuleChat$Body moduleChatBody) {
            // stack=2 locals=2 len=5
        dev/sober/chat/ModuleChat.send(busModule, moduleChatBody.build());
        return;
    }
    
    static void send(BusModule busModule, String s) {
            // stack=2 locals=2 len=5
        dev/sober/chat/ModuleChat.send(busModule, net/minecraft/class_2561.method_43470(s));
        return;
    }
    
    static void actionBar(BusModule busModule, ModuleChat$Body moduleChatBody) {
            // stack=2 locals=3 len=8
        o2 = moduleChatBody.build();
        dev/sober/chat/ModuleChat.onClientThread([lambda: run(busModule, o2)]);
        return;
    }
    
    static void toggleLine(BusModule busModule, ModuleChat$Body moduleChatBody) {
            // stack=0 locals=2 len=1
        return;
    }
    
    private static void addLine(BusModule busModule, class_2561 class_2561) {
            // stack=3 locals=3 len=13
        o2 = net/minecraft/class_310.method_1551();
        if (o2.field_1705 == null) goto L26;
        o2.field_1705.method_1743().method_1812(dev/sober/chat/ModuleChat.line(busModule, class_2561));
          L26:
        return;
    }
    
    private static class_5250 line(BusModule busModule, class_2561 class_2561) {
            // stack=4 locals=2 len=36
        return net/minecraft/class_2561.method_43473().method_10852(net/minecraft/class_2561.method_43470('[').method_54663(5592405)).method_10852(net/minecraft/class_2561.method_43470('SoberClient').method_54663(dev/sober/gui/Theme.accent() & 16777215)).method_10852(net/minecraft/class_2561.method_43470('] ').method_54663(5592405)).method_10852(net/minecraft/class_2561.method_43470(busModule.name()).method_54663(16777215)).method_10852(net/minecraft/class_2561.method_43470(' : ').method_54663(5592405)).method_10852(net/minecraft/class_2561.method_43473().method_54663(11184810).method_10852(class_2561));
    }
    
    private static void onClientThread(Runnable runnable) {
            // stack=2 locals=2 len=12
        o1 = net/minecraft/class_310.method_1551();
        if (o1.method_18854() == 0) goto L20;
        runnable.run();
        goto L25;
          L20:
        o1.execute(runnable);
          L25:
        return;
    }
    
    private static /*syn*/ void lambda$actionBar$1(BusModule busModule, class_2561 class_2561) {
            // stack=3 locals=3 len=16
        o2 = net/minecraft/class_310.method_1551();
        if (busModule.notificationsOn() == 0) goto L31;
        if (o2.field_1705 == null) goto L31;
        o2.field_1705.method_1758(dev/sober/chat/ModuleChat.line(busModule, class_2561), 0);
          L31:
        return;
    }
    
    private static /*syn*/ void lambda$send$0(BusModule busModule, class_2561 class_2561) {
            // stack=2 locals=2 len=7
        if (busModule.notificationsOn() == 0) goto L12;
        dev/sober/chat/ModuleChat.addLine(busModule, class_2561);
          L12:
        return;
    }
}
