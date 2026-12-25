// === dusk/Plates$Card   (dusk/Plates$Card.class)
final class Plates$Card extends java/lang/Object {
     class_1297 entity;
     class_243 pos;
     double dist;
     float x;
     float y;
     float alpha;
    final Map pile;
    
     void <init>(class_1297 class_1297, class_243 class_243, double double, float float, float float2, float float3) {
            // stack=3 locals=8 len=26
        super();
        new java/util/LinkedHashMap();
        this.pile = new java/util/LinkedHashMap();
        this.entity = class_1297;
        this.pos = class_243;
        this.dist = double;
        this.x = float;
        this.y = float2;
        this.alpha = float3;
        return;
    }
    
     void append(class_1542 class_1542) {
            // stack=4 locals=3 len=15
        o2 = class_1542.method_6983();
        this.pile.merge(o2.method_7964().getString(), java/lang/Integer.valueOf(o2.method_7947()), [lambda: apply()]);
        return;
    }
    
     String name() {
            // stack=3 locals=5 len=55
        if (this.pile.isEmpty() == 0) goto L25;
        return this.entity.method_5476().getString();
          L25:
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        i2 = 0;
        o3 = this.pile.entrySet().iterator();
          L50:
        if (o3.hasNext() == 0) goto L117;
        o4 = ((java/util/Map$Entry) o3.next());
        if (o1.size() >= 3) goto L111;
        o1.add([lambda: makeConcatWithConstants(((java/lang/String) o4.getKey()), java/lang/String.valueOf(o4.getValue()))]);
        goto L114;
          L111:
        i2 += 1;
          L114:
        goto L50;
          L117:
        if (i2 <= 0) goto L136;
        goto L138;
          L136:
          L138:
        return [lambda: makeConcatWithConstants([lambda: makeConcatWithConstants(i2)], '')];
    }
}
