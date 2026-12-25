// === dev/sober/config/FriendStore   (dev/sober/config/FriendStore.class)
final class FriendStore extends java/lang/Object {
    private static final FriendStore INSTANCE;
    private static final Gson GSON;
    private static final Pattern VALID_NAME;
    private final Map friends;
    private boolean loaded;
    
    private void <init>() {
            // stack=3 locals=1 len=8
        super();
        new java/util/LinkedHashMap();
        this.friends = new java/util/LinkedHashMap();
        return;
    }
    
    static FriendStore getInstance() {
            // stack=1 locals=0 len=2
        return dev/sober/config/FriendStore.INSTANCE;
    }
    
    synchronized void reset() {
            // stack=2 locals=1 len=7
        this.friends.clear();
        this.loaded = 0;
        return;
    }
    
    static boolean isValidName(String s) {
            // stack=2 locals=1 len=11
        if (s == null) goto L21;
        if (dev/sober/config/FriendStore.VALID_NAME.matcher(s).matches() == 0) goto L21;
        goto L22;
          L21:
          L22:
        return 0;
    }
    
    synchronized boolean isFriend(String s) {
            // stack=3 locals=2 len=15
        this.ensureLoaded();
        if (s == null) goto L31;
        if (this.friends.containsKey(s.toLowerCase(java/util/Locale.ROOT)) == 0) goto L31;
        goto L32;
          L31:
          L32:
        return 0;
    }
    
    synchronized List all() {
            // stack=1 locals=1 len=7
        this.ensureLoaded();
        return java/util/List.copyOf(this.friends.values());
    }
    
    synchronized boolean add(String s) {
            // stack=3 locals=3 len=26
        this.ensureLoaded();
        if (s != null) goto L13;
        goto L17;
          L13:
          L17:
        o2 = s.trim();
        if (dev/sober/config/FriendStore.isValidName(o2) == 0) goto L51;
        if (this.friends.putIfAbsent(o2.toLowerCase(java/util/Locale.ROOT), o2) != null) goto L51;
        this.save();
        return 1;
          L51:
        return 0;
    }
    
    synchronized boolean remove(String s) {
            // stack=3 locals=2 len=17
        this.ensureLoaded();
        if (s == null) goto L33;
        if (this.friends.remove(s.toLowerCase(java/util/Locale.ROOT)) == null) goto L33;
        this.save();
        return 1;
          L33:
        return 0;
    }
    
    synchronized void replaceAll(Collection collection) {
            // stack=3 locals=5 len=37
        this.ensureLoaded();
        this.friends.clear();
        o2 = collection.iterator();
          L20:
        if (o2.hasNext() == 0) goto L85;
        o3 = ((java/lang/String) o2.next());
        if (o3 != null) goto L48;
        goto L52;
          L48:
          L52:
        o4 = o3.trim();
        if (dev/sober/config/FriendStore.isValidName(o4) == 0) goto L82;
        this.friends.putIfAbsent(o4.toLowerCase(java/util/Locale.ROOT), o4);
          L82:
        goto L20;
          L85:
        this.save();
        return;
    }
    
    private void ensureLoaded() {
            // stack=3 locals=7 len=86
        if (this.loaded != 0) goto L198;
        this.loaded = 1;
        this.friends.clear();
        o1 = dev/sober/config/FriendStore.path();
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.isRegularFile(0, new array) == 0) goto L198;
        o2 = java/nio/file/Files.newBufferedReader(o1);
        o3 = com/google/gson/JsonParser.parseReader(o2).getAsJsonObject();
        if (o3.has('friends') == 0) goto L152;
        if (o3.get('friends').isJsonArray() == 0) goto L152;
        o4 = o3.getAsJsonArray('friends').iterator();
          L81:
        if (o4.hasNext() == 0) goto L152;
        o5 = ((com/google/gson/JsonElement) o4.next());
        if (o5.isJsonPrimitive() == 0) goto L149;
        o6 = o5.getAsString().trim();
        if (dev/sober/config/FriendStore.isValidName(o6) == 0) goto L149;
        this.friends.putIfAbsent(o6.toLowerCase(java/util/Locale.ROOT), o6);
          L149:
        goto L81;
          L152:
        if (o2 == null) goto L185;
        o2.close();
        goto L185;
        o3 = o1;
        if (o2 == null) goto L183;
        o2.close();
        goto L183;
        o4 = <stack-empty>;
        o3.addSuppressed(o4);
          L183:
        throw o3;
          L185:
        goto L198;
        o2 = <stack-empty>;
        this.friends.clear();
          L198:
        return;
    }
    
    private void save() {
            // stack=6 locals=8 len=87
        new com/google/gson/JsonObject();
        o1 = new com/google/gson/JsonObject();
        o1.addProperty('version', java/lang/Integer.valueOf(1));
        new com/google/gson/JsonArray();
        o2 = new com/google/gson/JsonArray();
        o3 = this.friends.values().iterator();
          L41:
        if (o3.hasNext() == 0) goto L70;
        o4 = ((java/lang/String) o3.next());
        o2.add(o4);
        goto L41;
          L70:
        o1.add('friends', o2);
        o3 = dev/sober/config/FriendStore.path();
        /* new java/nio/file/attribute/FileAttribute[] */
        java/nio/file/Files.createDirectories(0, new array);
        o4 = o3.resolveSibling([lambda: makeConcatWithConstants(java/lang/String.valueOf(o3.getFileName()))]);
        /* new java/nio/file/OpenOption[] */
        o5 = java/nio/file/Files.newBufferedWriter(0, new array);
        dev/sober/config/FriendStore.GSON.toJson(o1, o5);
        if (o5 == null) goto L177;
        o5.close();
        goto L177;
        o6 = o4;
        if (o5 == null) goto L174;
        o5.close();
        goto L174;
        o7 = o3.getParent();
        o6.addSuppressed(o7);
          L174:
        throw o6;
          L177:
        /* new java/nio/file/CopyOption[] */
        new array[0] = java/nio/file/StandardCopyOption.REPLACE_EXISTING;
        java/nio/file/Files.move(o3, 1, new array);
        goto L199;
        o4 = o4;
          L199:
        return;
    }
    
    private static Path path() {
            // stack=2 locals=0 len=7
        return net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober').resolve('friends.json');
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=14
        new dev/sober/config/FriendStore();
        dev/sober/config/FriendStore.INSTANCE = new dev/sober/config/FriendStore();
        new com/google/gson/GsonBuilder();
        dev/sober/config/FriendStore.GSON = new com/google/gson/GsonBuilder().setPrettyPrinting().create();
        dev/sober/config/FriendStore.VALID_NAME = java/util/regex/Pattern.compile('[.*]?[A-Za-z0-9_]{1,16}');
        return;
    }
}
