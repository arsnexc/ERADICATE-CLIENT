// === dev/sober/setting/ColorSetting   (dev/sober/setting/ColorSetting.class)
 class ColorSetting extends dev/sober/setting/Setting {
    private float hue;
    private float saturation;
    
     void <init>(String s, String s2, Color color) {
            // stack=4 locals=4 len=9
        super(s, s2, color);
        this.hue = -1.0;
        return;
    }
    
     void setChannel(int int, int int2) {
            // stack=7 locals=5 len=58
        o3 = ((dev/sober/render/Color) this.value);
        i4 = java/lang/Math.max(0, java/lang/Math.min(255, int2));
        switch (int) {
          // (switch bodies unparsed)
        }
          L48:
        new dev/sober/render/Color(i4, o3.g(), o3.b(), o3.a());
        goto L141;
          L72:
        new dev/sober/render/Color(o3.r(), i4, o3.b(), o3.a());
        goto L141;
          L96:
        new dev/sober/render/Color(o3.r(), o3.g(), i4, o3.a());
        goto L141;
          L120:
        new dev/sober/render/Color(o3.r(), o3.g(), o3.b(), i4);
          L141:
        new dev/sober/render/Color(o3.r(), o3.g(), i4, o3.a()).set(new dev/sober/render/Color(o3.r(), o3.g(), o3.b(), i4));
        return;
    }
    
     float[] hsv() {
            // stack=5 locals=2 len=73
        o1 = ((dev/sober/render/Color) this.value).toHsv();
        if (Float.compare(this.hue, 0.0f) >= 0) goto L34;
        this.hue = o1[0];
        this.saturation = o1[1];
          L34:
        if (Float.compare(o1[2], 0.0010000000474974513) <= 0) goto L69;
        if (Float.compare(o1[1], 0.0010000000474974513) <= 0) goto L69;
        this.hue = o1[0];
        this.saturation = o1[1];
        goto L85;
          L69:
        if (Float.compare(o1[2], 0.0010000000474974513) <= 0) goto L85;
        this.saturation = o1[1];
          L85:
        new prim array[0] = this.hue;
        new prim array[1] = this.saturation;
        new prim array[2] = o1[2];
        return new prim array;
    }
    
     void setHsv(float float, float float2, float float3) {
            // stack=5 locals=4 len=17
        this.hue = float;
        this.saturation = float2;
        this.set(dev/sober/render/Color.fromHsv(float, float2, float3, ((dev/sober/render/Color) this.value).a()));
        return;
    }
    
     void setAlpha(int int) {
            // stack=3 locals=2 len=8
        this.set(((dev/sober/render/Color) this.value).withAlpha(int));
        return;
    }
    
     boolean setHex(String s) {
            // stack=7 locals=5 len=100
        o2 = s.trim();
        if (o2.startsWith('#') == 0) goto L23;
        o2 = o2.substring(1);
        goto L42;
          L23:
        if (o2.regionMatches(1, 0, '0x', 0, 2) == 0) goto L42;
        o2 = o2.substring(2);
          L42:
        if (o2.matches('[0-9a-fA-F]{3}|[0-9a-fA-F]{6}|[0-9a-fA-F]{8}') != 0) goto L53;
        return 0;
          L53:
        if (o2.length() != 3) goto L97;
        o2 = [lambda: makeConcatWithConstants(o2.charAt(0), o2.charAt(0), o2.charAt(1), o2.charAt(1), o2.charAt(2), o2.charAt(2))];
          L97:
        i3 = java/lang/Integer.parseInt(o2.substring(0, 6), 16);
        if (o2.length() != 8) goto L133;
        goto L143;
          L133:
          L143:
        i4 = ((dev/sober/render/Color) this.value).a();
        this.hue = -1.0;
        new dev/sober/render/Color(i3 >> 16 & 255, i3 >> 8 & 255, i3 & 255, i4);
        this.set(new dev/sober/render/Color(i3 >> 16 & 255, i3 >> 8 & 255, i3 & 255, i4));
        return 1;
    }
    
     int channel(int int) {
            // stack=1 locals=2 len=22
        switch (int) {
          // (switch bodies unparsed)
        }
          L28:
        goto L77;
          L41:
        goto L77;
          L54:
        goto L77;
          L67:
          L77:
        return ((dev/sober/render/Color) this.value).a();
    }
    
     String display() {
            // stack=5 locals=1 len=29
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(((dev/sober/render/Color) this.value).r());
        new array[1] = java/lang/Integer.valueOf(((dev/sober/render/Color) this.value).g());
        new array[2] = java/lang/Integer.valueOf(((dev/sober/render/Color) this.value).b());
        return java/lang/String.format(3, new array);
    }
    
     JsonElement save() {
            // stack=3 locals=1 len=9
        new com/google/gson/JsonPrimitive(java/lang/Integer.valueOf(((dev/sober/render/Color) this.value).packed()));
        return new com/google/gson/JsonPrimitive(java/lang/Integer.valueOf(((dev/sober/render/Color) this.value).packed()));
    }
    
     void load(JsonElement jsonElement) {
            // stack=2 locals=2 len=9
        if (jsonElement.isJsonPrimitive() == 0) goto L18;
        this.value = dev/sober/render/Color.fromPacked(jsonElement.getAsInt());
          L18:
        return;
    }
}
