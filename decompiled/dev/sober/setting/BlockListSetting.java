// === dev/sober/setting/BlockListSetting   (dev/sober/setting/BlockListSetting.class)
 class BlockListSetting extends dev/sober/setting/Setting {
    private final Map colors;
    
    /*vararg*/ void <init>(String s, String s2, class_2248[] class_2248Arr) {
            // stack=6 locals=4 len=16
        new java/util/LinkedHashSet(java/util/Arrays.asList(class_2248Arr));
        super(s, s2, java/util/Collections.unmodifiableSet(new java/util/LinkedHashSet(java/util/Arrays.asList(class_2248Arr))));
        new java/util/concurrent/ConcurrentHashMap();
        this.colors = new java/util/concurrent/ConcurrentHashMap();
        return;
    }
    
     boolean contains(class_2248 class_2248) {
            // stack=2 locals=2 len=6
        return ((java/util/Set) this.value).contains(class_2248);
    }
    
     void toggle(class_2248 class_2248) {
            // stack=3 locals=3 len=20
        new java/util/LinkedHashSet(((java/util/Collection) this.value));
        o2 = new java/util/LinkedHashSet(((java/util/Collection) this.value));
        if (o2.remove(class_2248) != 0) goto L33;
        o2.add(class_2248);
          L33:
        this.set(java/util/Collections.unmodifiableSet(o2));
        return;
    }
    
     void clear() {
            // stack=3 locals=1 len=7
        new java/util/LinkedHashSet();
        this.set(java/util/Collections.unmodifiableSet(new java/util/LinkedHashSet()));
        return;
    }
    
     Integer color(class_2248 class_2248) {
            // stack=2 locals=2 len=6
        return ((java/lang/Integer) this.colors.get(class_2248));
    }
    
     void setColor(class_2248 class_2248, Integer integer) {
            // stack=4 locals=3 len=19
        if (integer != null) goto L18;
        this.colors.remove(class_2248);
        goto L39;
          L18:
        this.colors.put(class_2248, java/lang/Integer.valueOf(integer.intValue() & 16777215));
          L39:
        return;
    }
    
     String display() {
            // stack=2 locals=1 len=14
        if (((java/util/Set) this.value).size() != 1) goto L21;
        goto L38;
          L21:
          L38:
        return [lambda: makeConcatWithConstants(((java/util/Set) this.value).size())];
    }
    
     JsonElement save() {
            // stack=7 locals=6 len=71
        new com/google/gson/JsonObject();
        o1 = new com/google/gson/JsonObject();
        new com/google/gson/JsonArray();
        o2 = new com/google/gson/JsonArray();
        o3 = ((java/util/Set) this.value).iterator();
          L29:
        if (o3.hasNext() == 0) goto L69;
        o4 = ((net/minecraft/class_2248) o3.next());
        o2.add(net/minecraft/class_7923.field_41175.method_10221(o4).toString());
        goto L29;
          L69:
        o1.add('blocks', o2);
        new com/google/gson/JsonObject();
        o3 = new com/google/gson/JsonObject();
        o4 = this.colors.entrySet().iterator();
          L100:
        if (o4.hasNext() == 0) goto L169;
        o5 = ((java/util/Map$Entry) o4.next());
        /* new java/lang/Object[] */
        new array[0] = o5.getValue();
        net/minecraft/class_7923.field_41175.method_10221(((net/minecraft/class_2248) o5.getKey())).toString().addProperty('%06X', java/lang/String.format(1, new array));
        goto L100;
          L169:
        o1.add('colors', o3);
        return o1;
    }
    
     void load(JsonElement jsonElement) {
            // stack=4 locals=8 len=123
        o2 = null;
        this.colors.clear();
        if (jsonElement.isJsonArray() == 0) goto L26;
        o2 = jsonElement.getAsJsonArray();
        goto L213;
          L26:
        if (jsonElement.isJsonObject() == 0) goto L213;
        o3 = jsonElement.getAsJsonObject();
        if (o3.has('blocks') == 0) goto L66;
        if (o3.get('blocks').isJsonArray() == 0) goto L66;
        o2 = o3.getAsJsonArray('blocks');
          L66:
        if (o3.has('colors') == 0) goto L213;
        if (o3.get('colors').isJsonObject() == 0) goto L213;
        o4 = o3.getAsJsonObject('colors').entrySet().iterator();
          L103:
        if (o4.hasNext() == 0) goto L213;
        o5 = ((java/util/Map$Entry) o4.next());
        o6 = net/minecraft/class_2960.method_12829(((java/lang/String) o5.getKey()));
        if (o6 == null) goto L210;
        if (net/minecraft/class_7923.field_41175.method_10250(o6) == 0) goto L210;
        this.colors.put(((net/minecraft/class_2248) net/minecraft/class_7923.field_41175.method_63535(o6)), java/lang/Integer.valueOf(java/lang/Integer.parseInt(((com/google/gson/JsonElement) o5.getValue()).getAsString(), 16) & 16777215));
        goto L210;
        o7 = <stack-empty>;
          L210:
        goto L103;
          L213:
        if (o2 == null) goto L312;
        new java/util/LinkedHashSet();
        o3 = new java/util/LinkedHashSet();
        o4 = o2.iterator();
          L231:
        if (o4.hasNext() == 0) goto L304;
        o5 = ((com/google/gson/JsonElement) o4.next());
        o6 = net/minecraft/class_2960.method_12829(o5.getAsString());
        if (o6 == null) goto L301;
        if (net/minecraft/class_7923.field_41175.method_10250(o6) == 0) goto L301;
        o3.add(((net/minecraft/class_2248) net/minecraft/class_7923.field_41175.method_63535(o6)));
          L301:
        goto L231;
          L304:
        this.value = java/util/Collections.unmodifiableSet(o3);
          L312:
        return;
    }
}
