# 06 — Base finding, and the offline world-replay engine

This is the technically deepest part of the jar: it reconstructs a server's terrain **client-side
from a world seed**, and infers **human activity** from light and block-update data the vanilla
client already has but never shows.

Eight modules are in `Category.BASE_FINDING`: **Sus Chunks, Light Finder, Player ESP, Spawner Beam,
Auto Tool, Freecam, Freelook, Cord Finder**, backed by ~15 helper classes.

---

## 1. The seed-replay stack

```
dev.sober.util.SeedWorld      holds the reconstructed generator
   use(long seed)             rebuild everything for a seed
   seed() / generator() / noise() / registries()
   buildExact(NoiseRouter)    → class_6910 (DensityFunction)
   density(x,y,z)  caves(x,z)  solidNow(x,y,z)  ready()  cached()  pending()  failed()

dev.sober.util.SeedGeodes     amethyst geode placement from the seed
   prepare()  in(cx,cz)  generateNow(cx,cz)  generate(cx,cz)  stage(BlockState)

dev.sober.util.SeedCarvers    cave/carver carving from the seed
   in(cx,cz)  cut(cx,cy,cz)  carve(cx,cz,seed,NoiseRouter)

dev.sober.util.ExactDensity   (Flat / Interpolated) exact density-function evaluation cache
dev.sober.util.ChunkScanner   enumerates loaded chunks, off-thread work queue
dev.sober.util.GeodeClock     maps growth stage → elapsed time
dev.sober.util.AmethystLight  (from Anubis) light contributed by amethyst
dev.sober.util.ChunkTileOverlay / WorldQuads / seedscan.*   (from Anubis, per NOTICE.md)
```

### How the private generator internals are reached

Three independent techniques are combined:

**(a) Mixin accessors** on the vanilla classes (`dev/sober/mixin/`):

| Mixin | Target | Accessor |
|---|---|---|
| `ChunkGeneratorAccessor` | `class_2794` ChunkGenerator | `sober$indexedFeatures` |
| `ChunkLightProviderAccessor` | `class_3558` ChunkLightProvider | `sober$getLightStorage` |
| `LightStorageAccessor` | `class_3560` LightStorage | `sober$getStorage` |
| `ChunkToNibbleArrayMapAccessor` | `class_3556` ChunkToNibbleArrayMap | `sober$getArrays` |

**(b) Access widener** — `soberclient.accesswidener` (v2, *intermediary* namespace) opens exactly
four `DensityFunction` inner classes:

```
accessible class net/minecraft/class_6916$class_6927
accessible class net/minecraft/class_6916$class_6927$class_6928
accessible class net/minecraft/class_6916$class_7052
accessible class net/minecraft/class_6916$class_7049
```

That is what lets `SeedWorld.buildExact()` re-implement a density function instead of calling one.

**(c) A dynamic proxy** — `dev/sober/util/SeedGeodes` is the only class in the jar that calls
`java.lang.reflect.Proxy.newProxyInstance`, and it runs its work on a bounded pool:

```java
WORKER = Executors.newFixedThreadPool(max(1, min(2, Runtime.getRuntime().availableProcessors()/4)), …);
```

i.e. **at most 2 background threads**, deliberately throttled — paired with
`dev.sober.util.PerformanceBudget` and `dev.sober.util.TickWorkBudget` so generation replay cannot
stall the client.

### Recovered logic of `SeedGeodes.prepare()`

```java
if (!SeedWorld.ready()) return false;
if (forSeed != SeedWorld.seed()) { CHUNKS.clear(); PENDING.clear(); feature = null; index = 1; }
if (feature == null) {
    feature = SeedWorld.registries()
              .method_46762(class_7924.field_41245)     // FeatureSet key
              .method_46747(class_6812.field_35996);     // "minecraft:geode"?
    List indexed = ((ChunkGeneratorAccessor) SeedWorld.generator()).sober$indexedFeatures().get();
    int step = class_2893$class_2895.field_13171.ordinal();          // GenerationStep.Feature
    index = ((class_7510$class_6827) indexed.get(step)).comp_304()
              .applyAsInt(((class_6796) feature.comp_349()));        // feature index within step
    LOG.info("Seed geodes: amethyst geode is feature {} of step {}", index, step);
}
return true;
```

So the client determines **which amethyst-geode feature index the server's generator uses**, and
from then on can answer "is there a geode at chunk (x,z), and what stage is its amethyst in" purely
from the seed.

---

## 2. Sus Chunks — activity inference from amethyst growth

`dev/sober/modules/SusChunks` (1,353 lines of bytecode, config key **`ported_sus_chunks`**,
ported from Anubis' *Better Sus Chunk* by 4ldenz per `NOTICE.md`).

> **Description:** "Finds where players spent hours from how far the amethyst geodes round them grew
> since the seed made them."

The mechanism is a neat exploit of how `BlockEntity`-free crops grow: **amethyst advances its
growth stage only on random block ticks, and a chunk only receives random ticks while players are
nearby.** So a geode that grew faster than the seed says it should = people were there.

Methods recovered: `needed, sim, seed, place, biome, readSection, addLights, flag, silentGeodes,
hours, build, top, renderHud, tag`.

Reading: `readSection` pulls the section nibble arrays via the light accessors; `addLights`
accumulates light; `hours(...)` converts (actual stage − expected stage from `SeedGeodes.stage`)
into **approximate player-hours**; `flag`/`tag` decide whether a chunk is "sus"; `build`/`top`
emit the geometry; `renderHud` draws the summary.

Settings (all recovered verbatim):

| Setting | Type | Default / range | Help text |
|---|---|---|---|
| Seed | text | `6608149111735331168` | World seed of the server. |
| Sensitivity | int | 6 (1–10) | "Higher marks spots where people spent less time. Amethyst is fully grown after about 3 to 6 hours, so 1 marks only geodes that are surely full; 10 marks half an hour." |
| Mined Geodes | bool | **on** | Also count geodes someone broke amethyst out of (they were right there). |
| Fill Opacity | int | 22 (0–100) | How strong the marked ground is filled in, in percent. |
| Edge Opacity | int | 85 (0–100) | How strong the glowing edge is, in percent. |
| Color | color | — | Color of sus chunks. |
| Show Geodes | bool | **off** | Show every geode in range with how long players have been near it. |
| Marker Y | int | 64 (−64…320) | The height the flat chunk markers sit at. |
| Labels | bool | **off** | Floating text over the markers. Off: just the flat chunk markers. |
| Notifications | bool | **on** | Say in chat when a new sus area is found. |

`NOTICE.md` records that **two variants** ship under the same class name: *SusChunk* (flat overlay +
optional tracers + render distance/radar) and *SusChunks* = Anubis' full Better Sus Chunk with all
detection settings but "plain filled chunks" styling. Inner types `Area`, `Flag`, `Obs`
(observation) survive in the jar.

## 3. Light Finder — player-placed light sources

`dev/sober/modules/LightFinder` (321 lines) + `dusk/light/Entry` and `dusk/lighthooks/*`
(8 mixins, incl. `M1605 → class_630`, `M1677 → class_1921` = LightBlockEntity).

> "Finds torches, lanterns and other placed lights underground."

It sweeps block-light levels rather than trusting the render: `arrays` grabs the nibble arrays,
`collectStep` accumulates within a tick budget, `finish` publishes. Settings (verbatim help text):

- `Only show light below this Y level.` / `Minimum block light level to show.`
- `Horizontal range in chunks.` / `Limit of rendered blocks to keep the framerate up.`
- `Ticks between light scans.`
- `Sources marks each light (torch, lantern, glowstone). Lit Area outlines the space they light up.`
- `Color for light level 1.` … `Color for light level 15.` (a level ramp, not a single colour)

Because random ticks and light updates only happen near players, a bright underground light map with
no natural source is a base — this is the second, independent signal for the same problem Sus
Chunks solves.

`dev.sober.util.LightLeak` and `FoglessLines` support the drawing; `AmethystLight` (from Anubis)
subtracts the light amethyst itself emits so geodes don't read as bases.

## 4. Netherite Finder + AdvancedFinder

**Netherite Finder** (`dev/sober/modules/NetheriteFinder`, `BusModule`, id
**`netherite-finder`**, `HudOverlayProvider`): per `NOTICE.md`, ported from Anubis 0.9.9.1's Donut
category.

> "Boxes Nether chunk sections hiding ancient debris."

Split across: `NetheriteFinder` (module, 245 ln — `onRevealed, onCandidate, flushNotifications,
clearPending, distanceSq`), `dev/sober/util/netherite/*` (6 classes, incl.
`NetheriteChunkTracker` with a `worlds` map keyed on **`smp_nether`**) and `NetheriteVisuals`
(388 ln — two draw styles, strings `Cubes` and `Pulses`, distance label format `%.0fm`).
Settings include `Near Color`, `Far Color` (default `-34304`), `Fade Distance` (`fade-distance`) —
colour-coded by distance so a raider can pick the nearest debris field.

**AdvancedFinder** (`dev/sober/modules/AdvancedFinder`, 560 ln, not a `Module` subclass — a helper)
has inner `Probe`, `ProbeVisitor`, `MissingVisitor`, `Scan` and the strings
`Ancient debris`, `found`, `Not in the Nether`, `Hotbar needs an empty or non-tool slot`,
`Section`, `clean`: a **manual, slot-aware probe** that walks chunk sections with whatever tool you
are holding, distinct from the passive visual finder.

## 5. Spawner Beam and Player ESP

**Spawner Beam** (`dev/sober/modules/SpawnerBeam`, 259 ln) — `scan`, `found`, `flushAlerts`.
> "Shoots a beacon like beam into the sky above every mob spawner."
Settings: `Beam Color`, `Rainbow`, `Beam Height` (blocks), `Beam Width` (*tenths* of a block),
"The beam slowly breathes.", plus an out-of-range/alert option. Reads spawner block entities out of
the loaded chunk map (`field_10260` = BlockPos.getX) — a standard but effective raid-prep tool.

**Player ESP** (`dev/sober/modules/PlayerESP`, 162 ln) — the Anubis **Tracers** and **Block ESP**
were also ported and replaced Sober's own (per `NOTICE.md`); `dev.sober.render.TracerHud` and
`dev.sober.esp` carry that. Settings: `Shape Mode` (how players are drawn), `Color`,
`Distance Color` ("Close players turn red, far ones stay in your color"), `Tracers` ("Line from your
crosshair to every player"), `Through Walls`, plus a proximity notification — the same
"someone showed up" signal `Staff Live` provides by other means.

## 6. Freecam / Freelook — scouting without moving

- **Freecam** (7 settings): fly the camera while the player stays put — used to look inside a base
  without entering it.
- **Freelook** (4 settings): camera-only rotation, "The camera goes to …". Implemented through
  `dusk/camhooks/CameraMixin` (`class_4184`, 4 `@Shadow` fields + 1 `@Inject … @At TAIL`),
  `EntityLookMixin` (`class_1297`), `MouseMixin` (`class_312`), `KeyboardInputMixin` (`class_743`)
  and `GameRendererMixin`. `dusk/Cameras` is itself registered as a module.
  `Fly.isFreecamActive()` shows the movement modules deliberately suppress themselves during Freecam
  so the player doesn't drift.

## 7. Cord Finder — automated flight to coordinates

`dusk/cord/CordFinder` (716 ln) is a **base-raid navigation** module rather than a finder:

> "Enter X Y Z for each dimension. Blank disables a target."

| Setting | Type | Default / range | Help text |
|---|---|---|---|
| (per-dimension) | text | empty | "Block coordinates, e.g. -120 64 350. Clear to remove." |
| Color | color | `rgb(53,230,255,255)` | Beam and guide color |
| Beam | enum | `Beacon` | Destination marker |
| Path | enum | `Arrows` | Direct line through terrain |
| Auto Fly | bool | **off** | "Cruise at target Y and climb over water. Enable Block Dodge for terrain." |
| Block Dodge | bool | **off** | "Steer around terrain during Auto Fly. Water checks stay on." |
| Auto Rockets | bool | **off** | "Paced boosts at checkpoints and on slow detours." |
| Boost gap | int | 3 (2–8) | Minimum seconds between rockets |
| Auto Refill | bool | **off** | "Swap inventory rockets into the chosen slot when the hotbar runs out" |
| Rocket slot | int | 9 (1–9) | "Hotbar position, counted from the left" |

Persistence: `config/sober-cord-finder.json`. `Auto Fly` + `Auto Rockets` + `Auto Refill` make this
a fully autonomous elytra-rocket autopilot to a coordinate — it composes `ElytraFly`'s machinery
(see `dusk/cord/KeyBed`, also a registered module).

## 8. FieldKit — the retired "ActivityInspector", reborn

`Exclusions` blocks a module named `ActivityInspector`, and the feature returns as
**`dusk/cord/FieldKit`** (907 ln) in a package the blocklist cannot see, which is exactly what
`META-INF/Sober-FieldKit.txt` claims:

> "Sober FieldKit. **Independent implementation** of block, storage and block entity finding plus
> the Activity Inspector."

It registers **four** modules into `SoberClient.MODULES` (in a loop, so `FieldKit$Blocks`,
`FieldKit$Storage`, `FieldKit$Debug`, `FieldKit$Activity`):

| Module | Help text |
|---|---|
| Activity Inspector | "Flag nearby grass and kelp changes. Flagged chunks show as …" |
| Block ESP | "Select ores, building blocks or custom IDs." |
| Storage ESP | "Highlight selected containers in loaded chunks." |
| Block Entity Debug | "Highlight loaded block entities and inspect updates locally." |

The Activity Inspector's data source is two mixins on the packet/world path:

```
dusk/cord/input/FieldUpdates → class_634 ClientPlayNetworkHandler
     @Inject method_11094 @At RETURN      (block updates arriving from the server)
dusk/cord/input/FieldSignals → class_638 ClientWorld
     @Inject method_16109 @At HEAD        (client-side block updates)
```

It diffs arriving block-update packets for **grass/kelp/snow and support-block changes**, which is a
*behavioural* signal: those blocks only change when a player is present. Methods `game, family, say,
near, put, spread, plant, change, update` plus the geometry helpers `vector, box, line, quad, vertex`
and the string `shulker_box`/`Shulkers` (storage classification) reconstruct it. Persists to
`config/sober-field-kit.json`.

## 9. Render-side support for base finding

| Helper | Role |
|---|---|
| `dev.sober.render.Render3D` | the immediate-mode quad/line/glow API every finder draws through |
| `dev.sober.render.ChunkMarker` | flat per-chunk quads (Sus Chunks, radar) |
| `dev.sober.render.Glow` (`Glow$Draw`) | glow sprites, X-RAY pipelines |
| `dev.sober.render.ShapeMode` | the shared "Shape Mode" box/outline/corner selector |
| `dev.sober.render.TracerHud` | crosshair→target lines |
| `dev.sober.util.WorldQuads`, `ChunkTileOverlay` | Anubis batched quad builders |
| `dev.sober.util.ShaderOverlay`, `dev.sober.util.FoglessLines` | shader-assisted overlays |
| `assets/sober/shaders/core/radiance_*` | the 5-pass jump-flood distance field that gives these overlays their glow (see [04-RENDER.md](04-RENDER.md)) |
