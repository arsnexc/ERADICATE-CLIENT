// === dev/sober/setting/Setting   (dev/sober/setting/Setting.class)
abstract class Setting extends java/lang/Object {
    final String name;
    final String description;
    protected final Object defaultValue;
    protected Object value;
    private String group;
    private BooleanSupplier visible;
    private Consumer onChanged;
    
    protected void <init>(String s, String s2, Object object) {
            // stack=2 locals=4 len=21
        super();
        this.group = 'General';
        this.visible = [lambda: getAsBoolean()];
        this.name = s;
        this.description = s2;
        this.defaultValue = object;
        this.value = object;
        return;
    }
    
     Object get() {
            // stack=1 locals=1 len=3
        return this.value;
    }
    
     void set(Object object) {
            // stack=2 locals=3 len=25
        if (object == null) goto L50;
        o2 = this.validate(object);
        if (o2 == null) goto L50;
        if (o2.equals(this.value) != 0) goto L50;
        this.value = o2;
        if (this.onChanged == null) goto L50;
        this.onChanged.accept(this.value);
          L50:
        return;
    }
    
     void reset() {
            // stack=2 locals=1 len=5
        this.set(this.defaultValue);
        return;
    }
    
     JsonElement defaultJson() {
            // stack=2 locals=4 len=21
        o1 = this.value;
        this.value = this.defaultValue;
        o2 = this.save();
        this.value = o1;
        return o2;
        o3 = <stack-empty>;
        this.value = o1;
        throw o3;
    }
    
     void apply(JsonElement jsonElement) {
            // stack=2 locals=3 len=23
        o2 = this.value;
        this.load(jsonElement);
        if (this.onChanged == null) goto L48;
        if (this.value == null) goto L48;
        if (this.value.equals(o2) != 0) goto L48;
        this.onChanged.accept(this.value);
          L48:
        return;
    }
    
    protected Object validate(Object object) {
            // stack=1 locals=2 len=2
        return object;
    }
    
     Setting visible(BooleanSupplier booleanSupplier) {
            // stack=2 locals=2 len=5
        this.visible = booleanSupplier;
        return this;
    }
    
     Setting onChanged(Consumer consumer) {
            // stack=2 locals=2 len=5
        this.onChanged = consumer;
        return this;
    }
    
     void setGroup(String s) {
            // stack=2 locals=2 len=4
        this.group = s;
        return;
    }
    
     String getGroup() {
            // stack=1 locals=1 len=3
        return this.group;
    }
    
     boolean isVisible() {
            // stack=1 locals=1 len=4
        return this.visible.getAsBoolean();
    }
    
    abstract String display();
    
    abstract JsonElement save();
    
    abstract void load(JsonElement jsonElement);
    
    private static /*syn*/ boolean lambda$new$0() {
            // stack=1 locals=0 len=2
        return 1;
    }
}
