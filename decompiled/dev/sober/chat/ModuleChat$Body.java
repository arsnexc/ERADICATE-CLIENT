// === dev/sober/chat/ModuleChat$Body   (dev/sober/chat/ModuleChat$Body.class)
final class ModuleChat$Body extends java/lang/Object {
    private final class_5250 root;
    
    private void <init>() {
            // stack=3 locals=1 len=8
        super();
        this.root = net/minecraft/class_2561.method_43473().method_54663(11184810);
        return;
    }
    
     ModuleChat$Body text(String s) {
            // stack=2 locals=2 len=8
        this.root.method_10852(net/minecraft/class_2561.method_43470(s));
        return this;
    }
    
     ModuleChat$Body name(String s) {
            // stack=3 locals=2 len=5
        return this.part(s, 16777215);
    }
    
     ModuleChat$Body danger(String s) {
            // stack=3 locals=2 len=5
        return this.part(s, 16733525);
    }
    
     ModuleChat$Body good(String s) {
            // stack=3 locals=2 len=5
        return this.part(s, 5635925);
    }
    
     ModuleChat$Body warn(String s) {
            // stack=3 locals=2 len=5
        return this.part(s, 16755200);
    }
    
     ModuleChat$Body value(Object object) {
            // stack=3 locals=2 len=6
        return this.part(java/lang/String.valueOf(object), 5636095);
    }
    
     ModuleChat$Body coords(int int, int int2, int int3) {
            // stack=4 locals=4 len=8
        return this.part([lambda: makeConcatWithConstants(int, int2, int3)], 5636095);
    }
    
     ModuleChat$Body append(class_2561 class_2561) {
            // stack=2 locals=2 len=7
        this.root.method_10852(class_2561);
        return this;
    }
    
     class_2561 build() {
            // stack=1 locals=1 len=4
        return this.root.method_27661();
    }
    
    private ModuleChat$Body part(String s, int int) {
            // stack=3 locals=3 len=10
        this.root.method_10852(net/minecraft/class_2561.method_43470(s).method_54663(int));
        return this;
    }
}
