// === dev/sober/Config   (dev/sober/Config.class)
final class Config extends java/lang/Object {
    private static final Gson GSON;
    private static final Map LEGACY;
    private static final int BACKUPS;
    private final Path file;
    private final Path backups;
    private final ModuleManager modules;
    private final Map unread;
    private boolean readable;
    
     void <init>(ModuleManager moduleManager) {
            // stack=3 locals=2 len=28
        super();
        this.file = net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('soberclient.json');
        this.backups = net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober').resolve('backups');
        new java/util/HashMap();
        this.unread = new java/util/HashMap();
        this.readable = 1;
        this.modules = moduleManager;
        return;
    }
    
     void load() {
            // stack=0 locals=1 len=1
        return;
    }
    
     boolean loadedCleanly(Module module) {
            // stack=1 locals=2 len=2
        return 0;
    }
    
    private void backup() {
            // stack=0 locals=1 len=1
        return;
    }
    
     JsonObject toJson() {
            // stack=1 locals=1 len=2
        return null;
    }
    
     void apply(JsonObject jsonObject, Predicate predicate, Predicate predicate2) {
            // stack=0 locals=4 len=1
        return;
    }
    
     void resetTo(JsonObject jsonObject) {
            // stack=0 locals=2 len=1
        return;
    }
    
     void save() {
            // stack=0 locals=1 len=1
        return;
    }
    
    private static /*syn*/ boolean lambda$resetTo$2(Module module) {
            // stack=1 locals=1 len=2
        return 0;
    }
    
    private static /*syn*/ boolean lambda$resetTo$1(Module module) {
            // stack=1 locals=1 len=2
        return 0;
    }
    
    private static /*syn*/ boolean lambda$backup$0(Path path) {
            // stack=1 locals=1 len=2
        return 0;
    }
    
    static void <clinit>() {
            // stack=0 locals=0 len=1
        return;
    }
}
