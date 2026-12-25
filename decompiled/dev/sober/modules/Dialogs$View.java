// === dev/sober/modules/Dialogs$View   (dev/sober/modules/Dialogs$View.class)
final class Dialogs$View extends java/lang/Record {
    private final class_11419 dialog;
    private final String title;
    private final List buttons;
    private final List body;
    private final List textInputs;
    private final List items;
    
     void <init>(class_11419 class_11419, String s, List list, List list2, List list3, List list4) {
            // stack=2 locals=7 len=21
        super();
        this.dialog = class_11419;
        this.title = s;
        this.buttons = list;
        this.body = list2;
        this.textInputs = list3;
        this.items = list4;
        return;
    }
    
     Dialogs$Button find(Predicate predicate) {
            // stack=2 locals=4 len=20
        o2 = this.buttons.iterator();
          L10:
        if (o2.hasNext() == 0) goto L44;
        o3 = ((dev/sober/modules/Dialogs$Button) o2.next());
        if (predicate.test(o3) == 0) goto L41;
        return o3;
          L41:
        goto L10;
          L44:
        return null;
    }
    
    /*vararg*/ Dialogs$Button labelled(String[] stringArr) {
            // stack=2 locals=8 len=58
        o2 = stringArr;
        i3 = o2.length;
        i4 = 0;
          L8:
        if (i4 >= i3) goto L54;
        o5 = o2[i4];
        o6 = dev/sober/modules/ServerText.key(o5);
        o7 = this.find([lambda: test(o6)]);
        if (o7 == null) goto L48;
        return o7;
          L48:
        i4 += 1;
        goto L8;
          L54:
        o2 = stringArr;
        i3 = o2.length;
        i4 = 0;
          L62:
        if (i4 >= i3) goto L108;
        o5 = o2[i4];
        o6 = dev/sober/modules/ServerText.key(o5);
        o7 = this.find([lambda: test(o6)]);
        if (o7 == null) goto L102;
        return o7;
          L102:
        i4 += 1;
        goto L62;
          L108:
        return null;
    }
    
     boolean titled(String s) {
            // stack=2 locals=2 len=5
        return this.title.contains(s);
    }
    
     String describe() {
            // stack=3 locals=4 len=42
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        o2 = this.buttons.iterator();
          L18:
        if (o2.hasNext() == 0) goto L75;
        o3 = ((dev/sober/modules/Dialogs$Button) o2.next());
        if (o3.label().isBlank() != 0) goto L58;
        o1.add(o3.label());
          L58:
        if (o1.size() < 12) goto L72;
        goto L75;
          L72:
        goto L18;
          L75:
        if (o1.isEmpty() == 0) goto L93;
        goto L99;
          L93:
          L99:
        return [lambda: makeConcatWithConstants('(none)', java/lang/String.join(', ', o1))];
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
    
     class_11419 dialog() {
            // stack=1 locals=1 len=3
        return this.dialog;
    }
    
     String title() {
            // stack=1 locals=1 len=3
        return this.title;
    }
    
     List buttons() {
            // stack=1 locals=1 len=3
        return this.buttons;
    }
    
     List body() {
            // stack=1 locals=1 len=3
        return this.body;
    }
    
     List textInputs() {
            // stack=1 locals=1 len=3
        return this.textInputs;
    }
    
     List items() {
            // stack=1 locals=1 len=3
        return this.items;
    }
    
    private static /*syn*/ boolean lambda$labelled$1(String s, Dialogs$Button dialogsButton) {
            // stack=2 locals=2 len=5
        return dialogsButton.key().contains(s);
    }
    
    private static /*syn*/ boolean lambda$labelled$0(String s, Dialogs$Button dialogsButton) {
            // stack=2 locals=2 len=5
        return dialogsButton.key().equals(s);
    }
}
