// === dusk/cord/KeyBed   (dusk/cord/KeyBed.class)
final class KeyBed extends java/lang/Record {
    private final int code;
    private final String label;
    private final int x;
    private final int y;
    private final int width;
    static final List KEYS;
    
     void <init>(int int, String s, int int2, int int3, int int4) {
            // stack=2 locals=6 len=18
        super();
        this.code = int;
        this.label = s;
        this.x = int2;
        this.y = int3;
        this.width = int4;
        return;
    }
    
    private static void row(int int, String s) {
            // stack=9 locals=10 len=74
        i2 = 9;
        o3 = s.split(' ');
        i4 = o3.length;
        i5 = 0;
          L17:
        if (i5 >= i4) goto L119;
        o6 = o3[i5];
        o7 = o6.split(':');
        if (o7.length <= 2) goto L56;
        goto L58;
          L56:
          L58:
        i8 = 12;
        i9 = java/lang/Integer.parseInt(o7[0]);
        if (i9 <= 0) goto L108;
        new dusk/cord/KeyBed(i9, o7[1], i2, 8 + int * 12, i8 - 1);
        dusk/cord/KeyBed.KEYS.add(new dusk/cord/KeyBed(i9, o7[1], i2, 8 + int * 12, i8 - 1));
          L108:
        i2 = i2 + i8;
        i5 += 1;
        goto L17;
          L119:
        if (i2 <= 201) goto L135;
        new java/lang/AssertionError(s);
        throw new java/lang/AssertionError(s);
          L135:
        return;
    }
    
    final String toString() {
            // stack=1 locals=1 len=3
        return [lambda: toString(this)];
    }
    
    final int hashCode() {
            // stack=1 locals=1 len=3
        return [lambda: hashCode(this)];
    }
    
    final boolean equals(Object object) {
            // stack=2 locals=2 len=4
        return [lambda: equals(this, object)];
    }
    
     int code() {
            // stack=1 locals=1 len=3
        return this.code;
    }
    
     String label() {
            // stack=1 locals=1 len=3
        return this.label;
    }
    
     int x() {
            // stack=1 locals=1 len=3
        return this.x;
    }
    
     int y() {
            // stack=1 locals=1 len=3
        return this.y;
    }
    
     int width() {
            // stack=1 locals=1 len=3
        return this.width;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=23
        new java/util/ArrayList();
        dusk/cord/KeyBed.KEYS = new java/util/ArrayList();
        dusk/cord/KeyBed.row(0, '256:Esc 0:_:4 290:F1 291:F2 292:F3 293:F4 0:_:4 294:F5 295:F6 296:F7 297:F8 0:_:4 298:F9 299:F10 300:F11 301:F12 260:Ins 261:Del');
        dusk/cord/KeyBed.row(1, '96:~ 49:1 50:2 51:3 52:4 53:5 54:6 55:7 56:8 57:9 48:0 45:- 61:= 259:Back:24 268:Home');
        dusk/cord/KeyBed.row(2, '258:Tab:18 81:Q 87:W 69:E 82:R 84:T 89:Y 85:U 73:I 79:O 80:P 91:[ 93:] 92:\\:18 266:PgUp');
        dusk/cord/KeyBed.row(3, "280:Caps:21 65:A 83:S 68:D 70:F 71:G 72:H 74:J 75:K 76:L 59:; 39:' 257:Enter:27 267:PgDn");
        dusk/cord/KeyBed.row(4, '340:Shift:27 90:Z 88:X 67:C 86:V 66:B 78:N 77:M 44:, 46:. 47:/ 344:Shift:21 265:Up 269:End');
        dusk/cord/KeyBed.row(5, '341:Ctrl:15 343:Win:15 342:Alt:15 32:_:75 346:Alt 348:Fn 345:Ctrl 263:Left 264:Down 262:Right');
        return;
    }
}
