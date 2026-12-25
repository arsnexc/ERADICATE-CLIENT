// === dev/sober/setting/IntSetting   (dev/sober/setting/IntSetting.class)
 class IntSetting extends dev/sober/setting/Setting {
    final int min;
    final int max;
    
     void <init>(String s, String s2, int int, int int2, int int3) {
            // stack=4 locals=6 len=13
        super(s, s2, java/lang/Integer.valueOf(int));
        this.min = int2;
        this.max = int3;
        return;
    }
    
    protected Integer validate(Integer integer) {
            // stack=3 locals=2 len=10
        return java/lang/Integer.valueOf(java/lang/Math.max(this.min, java/lang/Math.min(this.max, integer.intValue())));
    }
    
     String display() {
            // stack=1 locals=1 len=6
        return java/lang/Integer.toString(((java/lang/Integer) this.value).intValue());
    }
    
     JsonElement save() {
            // stack=3 locals=1 len=7
        new com/google/gson/JsonPrimitive(((java/lang/Number) this.value));
        return new com/google/gson/JsonPrimitive(((java/lang/Number) this.value));
    }
    
     void load(JsonElement jsonElement) {
            // stack=3 locals=2 len=11
        if (jsonElement.isJsonPrimitive() == 0) goto L22;
        this.value = this.validate(java/lang/Integer.valueOf(jsonElement.getAsInt()));
          L22:
        return;
    }
    
    protected /*syn*/ /*bridge*/ Object validate(Object object) {
            // stack=2 locals=2 len=5
        return this.validate(((java/lang/Integer) object));
    }
}
