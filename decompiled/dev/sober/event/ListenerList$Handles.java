// === dev/sober/event/ListenerList$Handles   (dev/sober/event/ListenerList$Handles.class)
final class ListenerList$Handles extends java/lang/Object {
    private ListenerHandle[] handles;
    
    private void <init>() {
            // stack=2 locals=1 len=7
        super();
        /* new dev/sober/event/ListenerHandle[] */
        4.handles = new array;
        return;
    }
    
     Consumer[] insert(Consumer[] consumerArr, ListenerHandle listenerHandle) {
            // stack=6 locals=8 len=95
        i3 = consumerArr.length;
        i4 = listenerHandle.priority().value;
        i5 = 0;
        i6 = i3;
          L18:
        if (i5 >= i6) goto L68;
        i7 = i5 + i6 >>> 1;
        if (this.handles[i7].priority().value < i4) goto L61;
        i5 = i7 + 1;
        goto L65;
          L61:
        i6 = i7;
          L65:
        goto L18;
          L68:
        if (i3 != this.handles.length) goto L94;
        this.handles = (([Ldev/sober/event/ListenerHandle;) java/util/Arrays.copyOf(this.handles, i3 * 2));
          L94:
        java/lang/System.arraycopy(this.handles, i5, this.handles, i5 + 1, i3 - i5);
        this.handles[i5] = listenerHandle;
        /* new java/util/function/Consumer[] */
        i7 = new array;
        java/lang/System.arraycopy(consumerArr, 0, i7, 0, i5);
        i7[i5] = listenerHandle.callback();
        java/lang/System.arraycopy(consumerArr, i5, i7, i5 + 1, i3 - i5);
        return i7;
    }
    
     Consumer[] remove(Consumer[] consumerArr, ListenerHandle listenerHandle) {
            // stack=6 locals=6 len=63
        i3 = consumerArr.length;
        i4 = this.indexOf(consumerArr, listenerHandle);
        if (i4 >= 0) goto L18;
        return consumerArr;
          L18:
        java/lang/System.arraycopy(this.handles, i4 + 1, this.handles, i4, i3 - i4 - 1);
        this.handles[i3 - 1] = null;
        if (i3 != 1) goto L59;
        return dev/sober/event/ListenerList.none();
          L59:
        /* new java/util/function/Consumer[] */
        o5 = new array;
        java/lang/System.arraycopy(consumerArr, 0, o5, 0, i4);
        java/lang/System.arraycopy(consumerArr, i4 + 1, o5, i4, i3 - i4 - 1);
        return o5;
    }
    
    private int indexOf(Consumer[] consumerArr, ListenerHandle listenerHandle) {
            // stack=2 locals=5 len=26
        o3 = listenerHandle.callback();
        i4 = 0;
          L8:
        if (i4 >= consumerArr.length) goto L43;
        if (consumerArr[i4] != o3) goto L37;
        if (this.handles[i4] != listenerHandle) goto L37;
        return i4;
          L37:
        i4 += 1;
        goto L8;
          L43:
        return 1;
    }
    
     ListenerHandle of(Consumer[] consumerArr, Consumer consumer) {
            // stack=2 locals=4 len=20
        i3 = 0;
          L2:
        if (i3 >= consumerArr.length) goto L28;
        if (consumerArr[i3] != consumer) goto L22;
        return this.handles[i3];
          L22:
        i3 += 1;
        goto L2;
          L28:
        return null;
    }
}
