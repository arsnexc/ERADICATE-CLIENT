# 02 — Core runtime: modules, settings, events, persistence

Everything here was reconstructed from bytecode; `decompiled/` holds the full listing.

## 1. The module base classes

Three-layer hierarchy, and **two of the three carry different setting systems**:

```
dev.sober.module.Module                (abstract)         ← "heavy" settings (dev.sober.setting.*)
├── dev.sober.combat.SoberModule      (abstract)         ← fixed Category.COMBAT
├── dev.sober.modules.sc.ScWidget     (abstract)         ← HUD cards, Category.CLIENT
└── dev.sober.module.BusModule        (abstract)         ← Anubis "lite" settings + event bus

dev.sober.module.ModuleCategory       ← adapter enum-ish wrapper over Category
```

### `Module` — 9 fields, the shared contract

```java
abstract class Module {
    protected static MinecraftClient mc;      // bindClient() -> getInstance()
    final    String   name;                   // display name
    final    String   description;            // tooltip text
    final    Category category;
    private  List<Setting> settings;
    private  String   currentGroup = "General";
    private  boolean  enabled;
    private  int      key = 1;                // default = unbound sentinel
    private  long     enabledAt;

    protected void group(String g)                     { currentGroup = g; }
    protected <T extends Setting> T add(T setting)     { setting.setGroup(currentGroup); … }
    public    boolean isActive()      { return Exclusions.allow(enabled, this); }
    public    void toggle()           { setEnabled(!enabled); }
    public    void setEnabled(boolean want) {
        want = Exclusions.allow(want, this);
        if (enabled == want) return;
        enabled = want;
        if (want) { enabledAt = System.currentTimeMillis(); onEnable(); }
        else      { onDisable(); }
        Notifications.toggled(this);           // toast + optional chat line
    }
    public    void setEnabledSilently(boolean v) { enabled = Exclusions.allow(v, this); }
}
```

`Category` (enum, 10 values observed): `COMBAT, MOVEMENT, BASE_FINDING, DONUT, VISUALS,
CLIENT, CONFIG, EMODES, PLAYER, PACKS`.

`ModuleCategory` (used by the Anubis-derived `BusModule` subclasses) is a thin wrapper whose
constants are **deliberately aliased to the wrong-looking category** — this is how the port kept
its own grouping while reusing Sober's `Category`:

| ModuleCategory | maps to Category |
|---|---|
| `COMBAT` | COMBAT |
| `MISC` | VISUALS |
| `DONUT` | DONUT |
| `DONUT_MACROS` | DONUT |
| `RENDER` | BASE_FINDING |
| `CLIENT` | CLIENT |
| `MOVEMENT` | MOVEMENT |
| `BASE_RAID` | BASE_FINDING |
| `VISUALS` | VISUALS |

### `BusModule` — the Anubis lifecycle

```java
abstract class BusModule extends Module {
    private final List<ListenerHandle> listeners;   // torn down on disable
    private final List<LiteSetting>    liteSettings;
    private BooleanSetting notifications;           // lazily added, group "Notifications"
    private boolean registered, holdMode;
    private final String id;                        // kebab-case, config key

    protected BusModule(String id, String name, String desc, ModuleCategory cat)
    protected BusModule(String name, String desc, ModuleCategory cat) {
        this(name.toLowerCase(Locale.ROOT).replace(' ', '-'), name, desc, cat);
    }
    protected final <T extends LiteSetting> T addSetting(String id, T s) { register(s.build()); … }
    protected void on(EventType<?> t, Consumer<T> fn)                   // PRE
    protected void on(EventType<?> t, Stage stage, Consumer<T> fn)
    protected void on(EventType<?> t, Stage stage, EventPriority p, Consumer<T> fn)
    boolean persistEnabled()   { return true; }
    boolean enabledByDefault() { return false; }
    boolean inConfigs()        { return true; }
    int     settingsVersion()  { return 0; }
    void    migrateSettings(int from) { }
    boolean isAction()         { return false; }   // momentary, not a toggle
    void    onClick()          { }
}
```

`settingsVersion()` + `migrateSettings(int)` give **per-module setting migrations** — the
`id` string is the stable config key so a renamed module keeps its options.

### `ModuleManager`

```java
final class ModuleManager {
    private final List<Module> modules;
    private final Set<Integer> heldKeys;      // dead: isBound(int) returns false

    void add(Module m)                        { modules.add(m); }
    List<Module> all()                        { return Collections.unmodifiableList(modules); }
    List<Module> inCategory(Category c)       { linear filter }
    Module get(Class<?> k) {
        if (k == MenuOptions.class) return SoberClient.MENU;   // the Click GUI is a module
        return dusk.bridge.Addons.find(this, k);               // ← dusk owns the lookup
    }
    Module byName(String n)                   { return dusk.bridge.Addons.byName(this, n); }
    void pollKeybinds(MinecraftClient mc)     { /* delegated */ }
    void onTick() / onRender(Render3D r)      { /* delegated */ }
}
```

**Key structural finding:** `ModuleManager` is a *dumb list*. All real behaviour — keybind polling,
lookup by name, render dispatch — was moved into `dusk.bridge.Addons`. The two clients are joined
at exactly that seam (see [08-DUSK.md](08-DUSK.md)).

### `Exclusions` — a hard-coded kill switch

`dev.sober.module.Exclusions` blocks 13 modules **by simple class name**, and no `.class` exists
for any of them, so this is a retired-feature guard rather than dead code:

```
UnshadedBlocks  RealisticWater  RenderDistanceToggle  McLaren  MainMenu  ActivityInspector
AmethystBypass  BedrockVoidESP  BlockEntityESP        SkeletonESP  SuspiciousESP  JetSki  AntiTrap
```

```java
static boolean blocked(Module m) {
    String n = m.getClass().getName();
    return n.startsWith("dev.sober.modules.") && names.contains(n.substring(18));
}
static boolean add(List<Module> l, Module m) {
    if (!blocked(m)) { return l.add(m); }
    retired.put(m.getClass(), m);   // kept reachable, never registered
    return false;
}
static boolean allow(boolean want, Module m) { return want && !blocked(m); }
```

Because `isActive()`/`setEnabled()`/`toggle()` all funnel through `allow()`, **a config file or a
keybind cannot switch these on**. The one surviving functional descendant is the Activity Inspector,
re-shipped as `dusk/cord/FieldKit$Activity` (a different package, so not blocked) — see
[06-BASE-FINDING.md](06-BASE-FINDING.md).

## 2. Two settings systems that coexist

| | `dev.sober.setting.*` | `dev.sober.setting.lite.*` |
|---|---|---|
| Origin | Sober's own | Anubis 0.9.9.x port |
| Used by | `Module` subclasses (Donut, Base finding, Visuals, SC HUD) | `BusModule` subclasses (Movement, some Donut) |
| Base | `Setting` | `LiteSetting` |
| Kinds | `IntSetting` (114), `BoolSetting` (115), `EnumSetting` (49), `StringSetting` (32), `ColorSetting` (25), `KeySetting` (12), `ItemSetting` (5), `BlockListSetting` (1) | `BooleanSetting` (52), `NumberSetting` (38), `ModeSetting` (12), `StringSetting` (12), `ColorSetting` (2), `KeySetting` (2) |
| Fields | `name, description, defaultValue, value, group, visible, onChanged` | `name, listeners, visible, built, revision, sessionOnly` |
| Lifecycle | `validate() / display() / save() / load()` | `create() / build() / id() / revision() / notifyChanged()` |

`LiteSetting.revision` + `sessionOnly` implement **lazy, version-tracked binding**: the setting
object is constructed fluently (`new NumberSetting("Speed",0.1,0,10).step(0.05)`), then `build()`
snapshots it into the module. This is why the decompiled constructors show chained `.step(...)` calls.

502 setting constructions were recovered across 107 classes; the per-module tables in
[01-MODULES.md](01-MODULES.md) are generated from them.

## 3. Event bus

`dev.sober.event` (22 classes) is the Anubis event system, kept intact per `NOTICE.md`.

```
EventBus      INSTANCE, subscriptions, asyncQueue, failedTasks,
              FACTORY_TYPE, HANDLER_SPECS, TYPE_CACHE
              register / unregister / buildEntries / castListener / scan / isHandler / resolveTypeFor
EventType<T>  name + dispatch(List, T)
EventPool / PooledEventType / PooledCancellableEventType   ← allocation-free reuse
CancellableEvent / CancellableEventType
Stage         { PRE, POST }
EventPriority { LOWEST, LOW, NORMAL, HIGH, HIGHEST } + fromInt(int)
Listener / ListenerHandle / ListenerList(+Handles) / HandlerSpec
LambdaListenerFactory   ← invokedynamic-generated dispatch, avoids reflection per call
ListenerErrorReporter
```

`LambdaListenerFactory` + `HANDLER_SPECS` + `TYPE_CACHE` mean the bus **generates a lambda form per
listener** (LambdaMetafactory) and caches the resolved `EventType`, so an event dispatch is a plain
interface call. `EventPool` recycles pooled event objects — both are latency choices for a
per-tick/per-packet hot path.

**12 concrete events** (`dev.sober.event.impl`):

| Event | Fired from | Used by |
|---|---|---|
| `TickEvent` | `TickEventsMixin` (`class_310` tick), PRE/POST stages | Fly, ElytraFly, most movement |
| `Render3DEvent` | `WorldRenderEvents.END_MAIN` / `InGameHudMixin` | ESP, tracers, beams, chunk overlays |
| `Render2DEvent` | HUD render | HUD widgets, labels |
| `PacketSendEvent`, `PacketReceiveEvent` | `NetworkEventsMixin` (`class_634`) | Velocity, NoFall, Criticals, FakePay, FakeStats, AutoSell |
| `PacketReceiveNettyEvent` | `PacketEventsMixin` (`class_2535` = Connection, `method_10770(Lio/netty/channel/ChannelHandlerContext;I)V`) | Fly (earliest possible intercept, before MC decodes) |
| `PacketAppliedEvent` | after packet application | chunk/scan modules |
| `PlayerMoveEvent` | `PlayerMoveEventsMixin` (`class_746`) | Speed, Jesus, movement bypasses |
| `PlayerAttackEntityEvent` | `PlayerAttackMixin` (`class_1657`, `method_7324`) | KillAura, Criticals, Reach |
| `KeyInputEvent`, `MouseInputEvent` | `KeyEventsMixin` (`class_309`), `MouseEventsMixin` (`class_312`) | hotkeys, ClickTp, macros |
| `ModuleToggleEvent` | `Module.setEnabled` | HUD module list, chat announce |

**Why two packet hooks matter:** `PacketEventsMixin` targets Netty's `Connection` channel handler,
so `PacketReceiveNettyEvent` fires *before* Minecraft parses the packet — that is what lets `Fly`
suppress the server's own vertical-velocity writes (`suppressFlightVerticalInput`) rather than
reacting to them after the fact.

## 4. Input and keybinds

- `dev.sober.ClickGuiKey` registers a Fabric `KeyBinding` with translation key
  **`key.sober.clickgui`**, category **`sober`**, default **`main`** — the Right Shift mentioned in
  the mod description. `sync(mc)` + `tick(mc)` poll it each client tick.
- `dev.sober.input.ModuleKeybinds` adds mouse support via `MOUSE_OFFSET` and `isBindable(int)`,
  so a module key can be a mouse button, not only a keyboard key.
- `dev.sober.input.SoberKeyPolling` centralises GLFW polling so held-mode (`holdMode`) modules
  behave as push-to-talk.
- `dev.sober.module.BusModule.setKeybind(int)` and `setHoldMode(boolean)` are the module-side API;
  `dusk.bridge.Addons` performs the actual polling (the credits file says the combat modules reuse
  "the existing Addons registration/keybind/settings bridge").

## 5. Persistence

`dev.sober.Config` is constructed **before** any module registers
(`new Config(MODULES)` in `<clinit>`) and does its own `backup()`; the concrete files are written
by each subsystem. Complete inventory, all under `FabricLoader.getInstance().getConfigDir()`:

| File | Owner | Format |
|---|---|---|
| `soberclient.json` | main module/setting state | JSON |
| `soberclient-dropdown.json` | `DropdownScreen` panel layout | JSON |
| `sober-combat.json` | the 21 combat modules | JSON |
| `sober-cord-finder.json` | Cord Finder per-dimension targets | JSON |
| `sober-field-kit.json` | FieldKit block/storage/entity lists | JSON |
| `sober-widgets.properties` | Dusk HUD widgets | java.util.Properties |
| `sober-sc-hud.properties` | the SC HUD card positions/sizes | Properties |
| `sober-optics.properties` | VisualTrio/ParticleTrio | Properties |
| `sober-lumen.properties` | cord Shaders (Lumen lighting) | Properties |
| `sober-music.properties` | Spotify overlay | Properties |
| `sober-donut-movement.properties` | Donut movement modules | Properties |
| `sober-module-slots.properties` | named config slots | Properties |
| `sober-gifts.properties` | festive/gift modules | Properties |
| `sober-packs.properties` | unshaded/pack state | Properties |
| `sober-clear-view.txt` / `.properties` | ClearView selections | text + Properties |
| `sober-gui-theme.txt` | active GUI theme | text |
| `sober-pack-sky.txt` | selected pack sky | text |
| `dusk-visuals.properties` | Dusk visual modules | Properties |
| `sober/friends.json` | friend list (PlayerESP / AutoLog) | JSON |
| `sober/backup*` | `Config.backup()` | copies |
| `sober-backups/` | `ResetAll` moves old files here | — |

`java.util.Properties` is the storage type for most Dusk modules — `dusk/Dusk.install()` does
`props.load(...)` then calls `Atmosphere.load(p)`, `SkyMotion.load(p)`, `Plates.load(p)`,
`PlayerTools.load(p)`, `Cameras.load(p)`, `Wardrobe.load(p)`, `ItemGlow.load(p)`, `Wave.load(p)`,
`Username.load(p)`, `Landing.load(p)`, `GlintFilter.load(p)`, and reads `glint.speed`
(default 100, clamped 0–200), `glint.strength` (100, 0–100) and `glint.texture` (`"Galaxy"`).

### `ConfigSlots` — shareable config codes

28 methods, including `FORMAT`, `PREFIX`, `OLD_PREFIX`, `export`, `importCode`, `importJson`,
`sensitive`, `version`, `flag`, `number`, `text`, `stamp`, `unpack`, `store`. This is the base-62-ish
share-code system surfaced in the GUI (`dev/sober/gui/PublicCodes`).

`sensitive(...)` exists because of a policy the authors state verbatim in a UI string:

> "Imported configs never change Auction Sniper, Auto Sell or Panic Order, because they send commands."

so those three modules are **excluded from import/export**.

### `ResetAll`

> "Resets SoberClient completely, like the very first start: every module, every setting, every
> keybind, the HUD and menu layout, your saved configs, friends and areas. **Press it twice within
> 5 seconds. Your old files are moved to config/sober-backups, nothing is deleted.**"

`capture()` → `moveFiles()` → `run()`: destructive-reset-with-relocation, double-confirm.

## 6. Notifications and chat

`dev.sober.gui.Notifications` (`Entry`, `Type`) renders toasts and receives `toggled(Module)`.
`dev.sober.chat.ModuleChat` (`Body`) prints module state changes to chat — the counterpart of each
module's `usesNotifications()` lite setting.
