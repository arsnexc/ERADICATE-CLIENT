// === dev/sober/setting/ItemSetting   (dev/sober/setting/ItemSetting.class)
 class ItemSetting extends dev/sober/setting/Setting {
    private final Predicate filter;
    
     void <init>(String s, String s2, class_1792 class_1792) {
            // stack=5 locals=4 len=7
        this(s, s2, class_1792, [lambda: test()]);
        return;
    }
    
     void <init>(String s, String s2, class_1792 class_1792, Predicate predicate) {
            // stack=4 locals=5 len=9
        super(s, s2, class_1792);
        this.filter = predicate;
        return;
    }
    
     boolean accepts(class_1792 class_1792) {
            // stack=2 locals=2 len=5
        return this.filter.test(class_1792);
    }
    
     boolean setFromId(String s) {
            // stack=3 locals=5 len=56
        o2 = s.trim().toLowerCase().replace(32, 95);
        if (o2.isEmpty() == 0) goto L24;
        return 0;
          L24:
        if (o2.contains(':') == 0) goto L37;
        goto L43;
          L37:
          L43:
        o3 = net/minecraft/class_2960.method_12829([lambda: makeConcatWithConstants(o2)]);
        if (o3 == null) goto L120;
        if (net/minecraft/class_7923.field_41178.method_10250(o3) == 0) goto L120;
        o4 = ((net/minecraft/class_1792) net/minecraft/class_7923.field_41178.method_63535(o3));
        if (o4 != net/minecraft/class_1802.field_8162) goto L96;
        if (o2.endsWith('air') != 0) goto L96;
        return 0;
          L96:
        if (this.filter.test(o4) != 0) goto L112;
        return 0;
          L112:
        this.set(o4);
        return 1;
          L120:
        return 0;
    }
    
    protected class_1792 validate(class_1792 class_1792) {
            // stack=2 locals=2 len=9
        if (this.filter.test(class_1792) == 0) goto L17;
        goto L18;
          L17:
          L18:
        return null;
    }
    
     String id() {
            // stack=2 locals=1 len=7
        return net/minecraft/class_7923.field_41178.method_10221(((net/minecraft/class_1792) this.value)).method_12832();
    }
    
     String display() {
            // stack=1 locals=1 len=6
        return ((net/minecraft/class_1792) this.value).method_63680().getString();
    }
    
     JsonElement save() {
            // stack=4 locals=1 len=10
        new com/google/gson/JsonPrimitive(net/minecraft/class_7923.field_41178.method_10221(((net/minecraft/class_1792) this.value)).toString());
        return new com/google/gson/JsonPrimitive(net/minecraft/class_7923.field_41178.method_10221(((net/minecraft/class_1792) this.value)).toString());
    }
    
     void load(JsonElement jsonElement) {
            // stack=2 locals=4 len=27
        if (jsonElement.isJsonPrimitive() == 0) goto L62;
        o2 = net/minecraft/class_2960.method_12829(jsonElement.getAsString());
        if (o2 == null) goto L62;
        if (net/minecraft/class_7923.field_41178.method_10250(o2) == 0) goto L62;
        o3 = ((net/minecraft/class_1792) net/minecraft/class_7923.field_41178.method_63535(o2));
        if (this.filter.test(o3) == 0) goto L62;
        this.value = o3;
          L62:
        return;
    }
    
    protected /*syn*/ /*bridge*/ Object validate(Object object) {
            // stack=2 locals=2 len=5
        return this.validate(((net/minecraft/class_1792) object));
    }
    
    private static /*syn*/ boolean lambda$new$0(class_1792 class_1792) {
            // stack=1 locals=1 len=2
        return 1;
    }
}
