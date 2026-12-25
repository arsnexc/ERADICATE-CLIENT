# 00 — Overview

## 1. Identity of the artifact

```
fabric.mod.json
  id            soberclient
  version       1.0.0
  name          Sober Client
  author        yepestein
  license       GPL-3.0-only
  environment   client
  icon          assets/sober/icon.png
  depends       fabricloader >= 0.18.4 · fabric-api · minecraft 1.21.11 · java >= 21
  accessWidener soberclient.accesswidener
  mixins        12 configs (see docs/03-MIXINS.md)
```

`NOTICE.md` in the jar root:

> SoberClient — Copyright (C) 2026 **Violet**. Modified and distributed as Sober Client by
> **yepestein**, 2026.

The description field is the authors' own summary, and it is accurate:

> "Sober Client: base finding, DonutSMP utilities and visuals. Right Shift opens the menu.
> Includes Player ESP, Light Finder, Sus Chunks, Spawner Beam, Activity Inspector, Cord Finder,
> shaders, custom glints, totems, skies, pearls, skins and name tags, plus the SC HUD: separate
> glass cards you can drag and resize in chat. Includes client-side Atmosphere weather and the
> Sober combat module suite."

**Packaging facts:** the jar has **no `META-INF/MANIFEST.MF`** and **no signatures** — so it is
not an executable jar (`java -jar` will not run it) and it was not built by a standard
`gradlew build` alone; the entries were re-packed. Entry timestamps are 2026-12-18/19, with the
bundled LWJGL natives retaining 2023-09-16 timestamps.

## 2. Three codebases, one jar

This is the single most important structural fact about the file.

| Lineage | Packages | Origin | Naming |
|---|---|---|---|
| **Sober core** | `dev.sober.*` except `combat` | Port of **Anubis 0.9.9 / 0.9.9.1 / 0.9.9.3** by *4ldenz* (GPL-3.0) plus original work, per `NOTICE.md` | readable, 4.7 % short names |
| **Combat donor** | `dev.sober.combat.*` (37 classes) | Donor jar `Sober-Player-PvP-Fire-Particles-1.21.11.jar` | readable |
| **Dusk** | `dusk.*` (272 classes) | A separate **NanoVG-based client** used as "the base" | 29 % single-letter / numeric names |

`META-INF/Sober-Combat-Atmosphere.txt` states the merge in the authors' own words:

> "Integrated from user-supplied `Sober-Player-PvP-Fire-Particles-1.21.11.jar` (SoberClient,
> copyright 2026 Violet, GPL-3.0-only). Includes its Sober combat suite (**21 modules**) and local
> Atmosphere weather module, rendering hooks, shaders, and sound resources.
> **Krypton-master.zip was used as a module inventory only**; no Krypton loader, native binaries,
> or unrelated classes were imported. **The NanoVG client is the base**; existing visual and GUI
> code/resources are retained. Combat modules use the existing **Addons** registration/keybind/
> settings bridge. … Static validation: bytecode analysis and internal class references checked,
> **no Minecraft runtime launch**."

Independent corroboration from this analysis:

- `dev/sober/combat/` contains exactly **21 `*Module` classes** plus the `SoberModule` base —
  matching the claimed "combat suite (21 modules)" precisely.
- `dusk/bridge/Addons` is the registration hub the note describes: 40+ `add(new dev.sober.modules.X())`
  calls live there, and `ModuleManager.get()/byName()` **delegate back into `dusk.bridge.Addons`**.
- Three GLSL files reference `dev.sober.radiance.SoberRadiance`, `dev.sober.radiance.RadianceMasks`
  and `dev.sober.shockwave.ShockRenderer` — **classes that do not exist in the jar.** The shipped
  equivalents are `dusk/cord/Shaders` and `dusk/Wave`. This is direct evidence that the `dusk.*`
  code was originally `dev.sober.*` and was **renamed/rebranded**, leaving the source comments behind.
  See [08-DUSK.md](08-DUSK.md).

## 3. Boot sequence

`fabric.mod.json` declares **12 client entrypoints**, run by FabricLoader in this order:

```
dev.sober.SoberClient            ← the orchestrator
dusk.light.Entry
dusk.cord.CordFinder
dusk.cord.Shaders
dusk.cord.ClientWidgets
dusk.StreamHud
dusk.cord.ClearView
dusk.optics.VisualTrio
dusk.bridge.Addons               ← registers the Sober module set
dusk.bridge.BaseFindingPort
dusk.cord.FieldKit
dev.sober.combat.Combat          ← registers the 21 combat modules
```

`dev.sober.SoberClient.onInitializeClient()` (reconstructed):

```java
public class SoberClient implements ClientModInitializer {
    static final Logger    LOG     = LogUtils.getLogger();
    static final ModuleManager MODULES = new ModuleManager();
    static final Config      CONFIG    = new Config(MODULES);
    static       MenuOptions MENU;

    public void onInitializeClient() {
        Module.bindClient();                 // Module.mc = MinecraftClient.getInstance()
        MENU = new MenuOptions();            // "Click GUI" is itself a Module
        ClickGuiKey.register();              // key.sober.clickgui, category "sober"
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            dusk.Cameras.tick(mc);
            dusk.PlayerTools.tick(mc);
            ClickGuiKey.tick(mc);
            dusk.air.o.tick(mc);             // Atmosphere
        });
        dusk.Dusk.register(MODULES);         // dusk visuals become Sober modules
    }
}
```

Notes recovered from bytecode:

- `Module.bindClient()` is idempotent (`if (mc == null)`).
- `SoberClient.migrate()` is a stub returning `false`.
- `MenuOptions` (the Click GUI) **is registered as a module** — `ModuleManager.get(Class)`
  short-circuits `MenuOptions.class` to `SoberClient.MENU`.
- Registration is decentralised: `dusk.bridge.Addons.add(...)` registers the Anubis/Sober set,
  but `dusk/cord/FieldKit`, `ClientWidgets`, `StreamHud`, `optics/VisualTrio`, `cord/CordFinder`,
  `cord/Shaders`, `cord/ClearView` and `dusk/Dusk` each call `SoberClient.MODULES.add(...)` for
  the modules they own (several build them in loops, so the count varies with config).

## 4. Subsystem map

```
dev/sober/
  SoberClient, Config, ConfigSlots, ResetAll, ClickGuiKey   bootstrap + persistence
  module/        Module, BusModule, ModuleManager, ModuleRegistry, ModuleCategory,
                 Category, Exclusions, Presets, Status, CombatMacroLock, HudOverlayProvider
  modules/       124 classes — 56 base modules + sc/ (SC HUD widgets) +
                 elytrafly/ + speed/ strategy subclasses
  combat/        37 classes — 21 SoberModule combat features + mix/ (7 mixins)
  setting/       9 "heavy" settings  ← Int/Bool/Enum/String/Color/Key/Item/BlockListSetting
  setting/lite/  12 Anubis "lite" settings ← Boolean/Number/Mode/String/Color/Key + LiteSetting
  event/         22 classes — EventBus, EventType, pooled events, Stage, EventPriority
  event/impl/    12 concrete events (Tick, Render2D/3D, Packet*, PlayerMove/Attack, Key/Mouse, ModuleToggle)
  gui/           103 classes — the whole UI layer (Click GUI, HUD, screens, fonts, SDF text)
  render/        Render3D, Color, Glow, ChunkMarker, ShapeMode, TracerHud
  mixin/         22 + mixin/feature/ 27 — Anubis-derived feature mixins + MC accessors
  util/          26 + netherite/6 + seedscan + glyph/5 + spotify + pvp
                 SeedGeodes, SeedCarvers, SeedWorld, ExactDensity, ChunkScanner,
                 LightLeak, FoglessLines, GeodeClock, PerformanceBudget, …
  input/         ModuleKeybinds, SoberKeyPolling
  chat/          ModuleChat (announces module state changes in chat)
  music/         SpotifyLink (drives dusk/SoberSpotify.ps1)
  config/        FriendStore

dusk/            the renamed second client (see 08-DUSK.md)
  Atmosphere, Cameras, Choreo, Dance, Fullbright, GlintFilter, ItemGlow, Landing,
  LiveGlint, NvgCanvas, NowPlaying, Panorama, Plates, PlayerTools, SkinLayout,
  SkyMotion, StreamGlass, StreamHud, Username, Wardrobe, Wave, Wheel, Dusk, BeatsCard
  air/ airhooks/ bridge/ camhooks/ cord/ festive/ gifts/ impact/ light/ lighthooks/
  mix/ optics/ playerhooks/ toys/ wave/ wavehooks/ wearhooks/
org/lwjgl/nanovg 51 classes — bundled LWJGL 3.3.3 NanoVG binding (+1 native DLL)
```

## 5. What the client is actually for

Ranked by how much of the jar they occupy:

1. **Base finding / raid prep** (8 modules + the whole `util/seedscan` + `util/netherite`
   machinery): locate other players' builds and spawners on DonutSMP from world seed + light
   + chunk activity heuristics. → [06-BASE-FINDING.md](06-BASE-FINDING.md)
2. **DonutSMP economy and command automation** (16 DONUT modules): auction sniping, auto
   sell/buy, panic-sell-and-pay, fake balance/stats, auto relog/RTP, staff stream monitoring.
   → [07-DONUT.md](07-DONUT.md)
3. **Combat** (22 modules): auto totem/crystal/anchor, hitboxes, reach, trigger bot, mace/spear/elytra
   swaps — a standard Minecraft PvP feature set.
4. **Movement** (24 modules): fly, speed, Jesus, spider, boat noclip, elytra fly with 3 flight modes.
5. **Cosmetic/visual** (12+11 modules): custom glints, skies, totems, pearls, name tags, cosmetics,
   weather, shockwaves, the SC HUD, and a Spotify overlay.

## 6. Legal and safety posture

- The jar **is** GPL-3.0-only and ships `LICENSE`, `LICENSE_anubis`, `NOTICE.md`, four credit files
  and `FONT-LICENSES.txt`. `NOTICE.md` is an unusually complete third-party attribution document
  (Anubis, Odin BSD-3, LWJGL/NanoVG, 13 fonts under OFL/Apache/UFL, Ouranos skyboxes, a Sketchfab
  CC-BY-4.0 model, the Unshaded Blocks pack).
- Reconstructing source from this jar is expressly consistent with the license — GPL-3.0 code must
  be redistributable in source form; `NOTICE.md` even documents *which* upstream releases each module
  came from.
- **No malicious behaviour was found.** See [09-SECURITY.md](09-SECURITY.md) for the exhaustive
  network / process / file surface and for the two caveats that do exist (PowerShell child processes
  for Spotify, and a user-configurable Discord webhook in Auction Sniper).
- Using it on a multiplayer server is a **bannable offence** and several modules (Auto Sell, Panic
  Pay, Auction Sniper) **send real commands and real money transactions** — the authors flag this
  themselves: *"Imported configs never change Auction Sniper, Auto Sell or Panic Order, because
  they send commands."*
