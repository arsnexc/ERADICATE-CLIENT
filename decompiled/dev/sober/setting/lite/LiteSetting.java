// === dev/sober/setting/lite/LiteSetting   (dev/sober/setting/lite/LiteSetting.class)
abstract class LiteSetting extends java/lang/Object {
    private final String name;
    private final List listeners;
    private BooleanSupplier visible;
    private Setting built;
    private long revision;
    private boolean sessionOnly;
    
    protected void <init>(String s) {
            // stack=3 locals=2 len=14
        super();
        new java/util/ArrayList();
        this.listeners = new java/util/ArrayList();
        this.visible = [lambda: getAsBoolean()];
        this.name = s;
        return;
    }
    
    final String name() {
            // stack=1 locals=1 len=3
        return this.name;
    }
    
     LiteSetting onChange(Runnable runnable) {
            // stack=2 locals=2 len=7
        this.listeners.add(runnable);
        return this;
    }
    
     LiteSetting visibleWhen(BooleanSupplier booleanSupplier) {
            // stack=2 locals=2 len=13
        this.visible = booleanSupplier;
        if (this.built == null) goto L21;
        this.built.visible(booleanSupplier);
          L21:
        return this;
    }
    
    final boolean isVisible() {
            // stack=1 locals=1 len=4
        return this.visible.getAsBoolean();
    }
    
    final String id() {
            // stack=1 locals=1 len=3
        return this.name;
    }
    
    final long revision() {
            // stack=2 locals=1 len=3
        return this.revision;
    }
    
    final LiteSetting privateValue() {
            // stack=1 locals=1 len=2
        return this;
    }
    
    final LiteSetting sessionOnly() {
            // stack=2 locals=1 len=5
        this.sessionOnly = 1;
        return this;
    }
    
    final boolean isSessionOnly() {
            // stack=1 locals=1 len=3
        return this.sessionOnly;
    }
    
     void resetToDefault() {
            // stack=1 locals=1 len=7
        if (this.built == null) goto L14;
        this.built.reset();
          L14:
        return;
    }
    
    protected final void notifyChanged() {
            // stack=5 locals=3 len=21
        this.revision = this.revision + 1L;
        o1 = this.listeners.iterator();
          L20:
        if (o1.hasNext() == 0) goto L48;
        o2 = ((java/lang/Runnable) o1.next());
        o2.run();
        goto L20;
          L48:
        return;
    }
    
    protected abstract Setting create();
    
    final Setting build() {
            // stack=2 locals=1 len=16
        if (this.built != null) goto L27;
        this.built = this.create();
        this.built.visible(this.visible);
          L27:
        return this.built;
    }
    
    private static /*syn*/ boolean lambda$new$0() {
            // stack=1 locals=0 len=2
        return 1;
    }
}
