# 08 — The second codebase: `dusk.*`

272 of the 716 first-party classes live under `dusk/`, not `dev/sober/`. They are not a library and
not a rebrand of the same code — they are **a different client** that was merged in, with its own
modules, mixins, shaders, assets, persistence and a text-rendering engine Sober doesn't use.

## 1. Proof it is a separate, renamed codebase

**The jar says so itself.** `META-INF/Sober-Combat-Atmosphere.txt`:

> "**The NanoVG client is the base**; existing visual and GUI code/resources are retained. Combat
> modules use the existing **Addons** registration/keybind/settings bridge. Atmosphere persists in
> the existing **Dusk visuals** file."

**Class naming density diverges sharply:**

| | classes | short / single-letter / numeric names |
|---|---|---|
| `dev/sober/**` | 444 | 21 (4.7 %) |
| `dusk/**` | 272 | 79 (29.0 %) |

`dusk` carries names like `dusk/air/o`, `dusk/air/o$m`, `dusk/feather/m`, `dusk/light/q`,
`dusk/light/q$e`, `dusk/cord/f`, `dusk/cord/l`, `dusk/cord/u`, plus 18 mixins named
`M1423, M1439, M1605, M1670…M1677, M1692…M1696, M1786…M1791`.

⚠️ Those `M####` numbers are **not** the intermediary IDs of their targets — verified against the
extracted mixin map (`M1439 → class_922`, `M1605 → class_630`, `M1786 → class_9976`). They are a
private numbering scheme, so they can't be used to guess the target.

**The smoking gun — stale comments naming classes that don't exist.** Three GLSL files in
`assets/sober/shaders` cite Java classes by their *original* names:

| Cited in shader | Exists in jar? | Actual shipped class |
|---|---|---|
| `dev.sober.radiance.SoberRadiance` | ❌ | `dusk/cord/Shaders` (Lumen) |
| `dev.sober.radiance.RadianceMasks` | ❌ | `dusk/cord/Shaders` |
| `dev.sober.shockwave.ShockRenderer` | ❌ | `dusk/Wave` |

So the `dusk` code was **written as `dev.sober.*`**, then moved to a new package name — while the
Sober-authored shaders that reference it were left behind in Sober's asset namespace.

**Two of everything.** Independent render stacks, independent font engines, independent persistence:

| Concern | `dev.sober` | `dusk` |
|---|---|---|
| 2D/HUD drawing | `Render3D` + `RenderPipeline` + `SdfText`/`CrispText` | `NvgCanvas` (**LWJGL NanoVG**) + `StreamGlass` |
| Config | `soberclient.json`, `sober-sc-hud.properties` | `dusk-visuals.properties`, `sober-widgets.properties`, `sober-lumen.properties`, `sober-optics.properties`, `sober-music.properties`, `sober-toys.properties`, `sober-gifts.properties`, `sober-clear-view.*`, `sober-pack-sky.txt`, `sober-gui-theme.txt` |
| Asset namespace | `assets/sober` | `assets/dusk` (244 textures, 53 models, 53 item JSONs — 44 MB) |
| Module base | `Module` / `BusModule` | registers into Sober's `ModuleManager` via `Addons` |

## 2. The seam: `dusk/bridge/`

Only two classes, and they are the entire join between the codebases.

### `dusk/bridge/Addons` (330 ln) — registration, keybinds, settings, sharing

```
id(Module)            stable string id
secret(String name)   → name.toLowerCase(ROOT).contains("api key")
belongs(Module, Cat)  → category match, with an AutoTool exception into BASE_FINDING
find(mm, Class)       ← ModuleManager.get() delegates here
byName(mm, String)    ← ModuleManager.byName() delegates here
share(Module)         export/import eligibility
add(Module)           register into SoberClient.MODULES
save()                persist dusk-side state
tick(MinecraftClient) drive the dusk modules
```

`Addons` contains the **master registration list** — 40+ explicit `add(new dev.sober.modules.X())`
calls in `onInitializeClient()`, in this order (recovered verbatim):

```
AuctionSniper, AutoSell, AutoShop, RtpMethod, RelogMethod, AutoReconnect, AutoLog,
FakeStats, FakePay, StaffLive, Gamble, NetheriteFinder, PanicPay, HomeReset, KeyHomesetter,
FlySpeed, Boatfly, Fly, Speed, Sprint, Jesus, Spider, ElytraFly, ElytraSwap, BoatNoclip,
EntityControl, EntitySpeed, AutoWalk, AutoJump, ClickTp, Sneak, NoJumpDelay, TridentBoost,
KillAura, Criticals, Velocity, NoFall, Reach, SpeedMine, AutoMine
```

Two design findings fall out of this file:

**(a) A privacy filter on config sharing.** `secret()` excludes any setting whose label contains
`api key` from export — and it is called from both the export path (`L134`) and the import path
(`L132`). So a pasted share code never carries a key the user typed.

**(b) Command-sending modules never travel in share codes.** `share(Module)` returns `false` for
every `Category.DONUT` module in this exact list:

```
Gamble, PanicPay, AutoShop, RtpMethod, RelogMethod, HomeReset, KeyHomesetter,
AuctionSniper, AutoSell, AutoReconnect
```

This is the machine-readable version of the UI sentence *"Imported configs never change Auction
Sniper, Auto Sell or Panic Order, because they send commands."* The real rule is broader — ten
modules, covering anything that issues commands, teleports, or spends money.

### `dusk/bridge/BaseFindingPort` (276 ln)

```
removeOldHud()        retire Sober's own HUD widgets
disableOldWidgets()
port()                install the Anubis-derived finders in their place
render(), onBlockUpdate(), report()
registers: WorldRenderEvents.END_MAIN, ClientChunkEvents.CHUNK_LOAD,
           ClientPlayConnectionEvents.DISCONNECT
```

This explains the duplicate entries in the registry: **Sober's original base-finding code is still
present but disabled**, and the Anubis port is switched in. `NOTICE.md` says as much for *Tracers*,
*Block ESP*, *Prime Chunk Finder* and *SusChunk* ("replacing Sober Client's own"). The port also
writes to `System.err` (an `Addons`/`BaseFindingPort`/`ClearView`/`ClientWidgets`/`Collection`
pattern — this codebase logs with `System.err`, Sober logs with slf4j `LOG`, another tell that the
two were written separately).

## 3. What `dusk` contributes

### Visuals as modules (registered into Sober's manager)

| Module | Verbatim description | Notable settings |
|---|---|---|
| `dusk/Dusk` | *"Dusk Visuals"* group: Custom Glint, Custom Sky, Custom Totems | `glint.speed` (0–200), `glint.strength` (0–100), `glint.texture` = "Galaxy"; arrays `titles/choices/colors/enabled/modes/files`; `Dusk$Visual` is built in a loop |
| `dusk/Atmosphere` | "Local rain or snowfall with wind and ground effects." | `Precipitation` preset, `Range` (24, 8–40), "How much rain or snow falls.", "Strength of passing gusts.", "Particle size" |
| `dusk/Plates` | "Style names, health and nearby item labels." (536 ln, 16 settings) | `Style` = "Frosted glass, a solid pill or only the name", `Faces` ("Their face next to the name (mobs get an icon)"), `Health`, `Item range` (12, 4–128, *"including through walls"*), `Player & mob range` (128, 4–512), `Through walls`, `Group piles`, `Shrink with distance (%)`, `Team colours` |
| `dusk/Wardrobe` | "Wear animated wings and festive hats on your player." | `Wings`, `Wing design`, `Wing colour`, `Size (%)` (100, 50–160), `Glow (%)`, `At rest`, `Beat on jump`, `Replace elytra`, `Christmas Hat`, `Hat design`, `Floppy` + `Wardrobe$Keys` ("Creamy Keys": keyboard press/release sounds, 112 audio files) |
| `dusk/Wave` | "Send a ripple of light across the ground when you land." | `Palette` ("Choose the wave colours"), `Colour`, `Strength (%)`; `shockwave.fsh` is 312 lines of ground ray-marching |
| `dusk/ItemGlow` | "Light up held items, hands, dropped items and creatures." | `Style` = "Glow, rising aura or a clean outline", `Choice` ("Choose the light colours"), `Amount`, `Mobs` |
| `dusk/Fullbright` | "Brighten dark areas without changing video settings." | "Minimum light level in dark areas." |
| `dusk/cord/Shaders` | "**Lumen lighting, contact shadows and block detail.**" | `Look` = "Natural daylight, warm Amber or cool Alpine"; persists to `sober-lumen.properties` |
| `dusk/cord/ClearView` | "Choose which weather and fluid effects to clear." | "Hide rain and rain splashes, **including Atmosphere rain**", "Remove underwater haze, tint and screen overlay", "Clear the view while submerged in lava" |
| `dusk/cord/ClientWidgets` | HUD widgets (1,353 ln — the largest class in the jar) | sub-modules `Frames`(FPS), `Position`(coords), `Clicks`(CPS), `Keyboard`, `Creamy`(input sounds), `Hud` ("Choose Clean, Combat or Explore. Open chat to drag or scroll…"); keeps `staff`, `notice`, `live` fields → it renders StaffLive's output; measures `BPS`, `Region`, `Staff`, `Live`, `HotMoney` |
| `dusk/optics/VisualTrio` | "Sober visuals" group | `Tiny Totem` ("Shrink only the totem pop animation."), `Custom Fire`; backed by 9 hooks in `dusk/optics/hooks` |
| `dusk/PlayerTools` | +`$Fire` (Low Fire), `$Roles` (Fake Roles), `$Rank` | tab-list and overlay edits |
| `dusk/Cameras` | camera module | `dusk/camhooks/*` (5 mixins, incl. `CameraMixin` with 4 `@Shadow` fields) |
| `dusk/StreamHud` | +`$Player` (Spotify), `$Songs` (Emote Music) | prefix "Sober music", error "Music settings could not be saved" |
| `dusk/light/Entry` | Light Finder's dusk-side renderer (21 ln) | one `WorldRenderEvents.BEFORE_TRANSLUCENT` hook |
| `dusk/cord/FieldKit` | 4 sub-modules, Activity Inspector | see [06-BASE-FINDING.md](06-BASE-FINDING.md) |

### Motion-precision cosmetics (not cheats, but notable)

`dusk/Choreo` (372 ln) and `dusk/Dance` (248 ln) ship named emote sequences with their own prose
descriptions: *"Citrus Rush — Quick knee drops, wide arm sweeps and a high double punch."*,
*"Ribbon Swing — Swing both hands past the hips and switch the leading shoulder."*,
*"Neon Shuffle"*, *"Billy Bounce Remix — Double bounce with heel lifts and swinging arms."*,
*"Side Glide"*. `dusk/Dance` feeds `StreamHud$Songs` ("Loop a local track while dancing"), and
`dev/sober/music/SpotifyLink` can set Spotify's per-app volume from it.

### Menu/branding layer

`dusk/Panorama` (379 ln, incl. a *"Winter Veil"* scene — the Snowy Forest title screen from
`NOTICE.md`, a CC-BY-4.0 Sketchfab model), `dusk/Landing` (pearl landing effects: *"Impact Burst —
A small ring of sparks when your pearl lands."*, *"Impact Sound — A soft amethyst chime on landing."*),
`dusk/Username` (*"Press Enter to look up a Java skin. Clear or choose a preset to reset."*,
validation "Invalid username"), `dusk/SkinLayout`, `dusk/GlintFilter` (*"Enchanted Only — On for
enchanted items and books…"*), `dusk/LiveGlint`, `dusk/SkyMotion` (*"Animate the ten panoramic
skies. Turn off to freeze the scene."*, *"Shooting Stars"*, *"Minecraft Clouds"*).

## 4. The NanoVG detour (why a jar ships a `.dll`)

`NANOVG-CREDITS.txt` is explicit:

> "This jar bundles the LWJGL 3.3.3 NanoVG binding (`org.lwjgl.nanovg`) and its **Windows x64 native
> library**."

- **51** `org/lwjgl/nanovg/*.class` files shipped into the jar (normally a separate Maven artifact)
- `windows/x64/org/lwjgl/nanovg/lwjgl_nanovg.dll` — **526,848 bytes**, dated 2023-09-16
- `META-INF/{linux,macos,windows}/{arch}/org/lwjgl/nanovg/*.{so,dylib,dll}.sha1` — only the
  **SHA-1 sidecars** for the other 7 platforms were kept; the native binaries themselves were not
  → the bundle was pruned to Windows x64, and the hash files were left behind
- exactly **2** dusk classes reference `org.lwjgl.nanovg`: `dusk/NvgCanvas` (431 ln) and
  `dusk/BeatsCard` (535 ln)

`NvgCanvas` API recovered: `available, needCjk, fallback, font, systemFont, copy, recreateTexture,
ensureTarget` + inner `GlState`, `Painter`. `needCjk`/`systemFont`/`fallback` mean it loads an
**OS font at runtime** to render CJK glyphs — it is a genuine text stack, not a wrapper around
Minecraft's font.

`BeatsCard` instantiates **three** `NvgCanvas` objects (`card`, `lyric`, +1) — the Anubis-derived
Spotify HUD: *"media session, synced lyrics from lrclib.net, album art, media keys"* with the
*"Anubis card drawing in `dev.sober.gui.SpotifyPanel`"* (that class is **not** in the jar; the
function moved to `dusk/BeatsCard` + `dusk/NowPlaying`, another rename artefact).

## 5. Dusk-side network and process surface

`dusk/NowPlaying` (458 ln) is the only dusk class that touches the outside world:

```
HttpClient.newBuilder().connectTimeout(6s).followRedirects(NORMAL)
GET https://lrclib.net/api/get?…   /  https://lrclib.net/api/search?…
User-Agent: "SoberClient/1.0 (Minecraft mod; synced lyrics)"
Accept: application/json
→ parses "syncedLyrics"
ProcessBuilder:  %SystemRoot%\…\powershell.exe -NoLogo -NoProfile -NonInteractive
                 -Command <contents of /dusk/Media.ps1 with PARENTID→own PID>
                 .redirectError(DISCARD).start()
```

## 6. Subpackage index

| Package | Files | Role |
|---|---|---|
| `dusk/` (top) | 73 | the visual modules listed above + `Dusk` orchestrator |
| `dusk/cord/` | 41 (+12 `input/`) | "Cord": FieldKit, Shaders/Lumen, ClearView, ClientWidgets, CordFinder, KeyBed |
| `dusk/air/` | 17 (+5 `airhooks/`) | "Air": Atmosphere weather/sky rendering (`dusk/air/o` is the tick entry) |
| `dusk/feather/` | 22 | cosmetics model/geometry layer (`dusk/feather/m`) |
| `dusk/mix/` | 13 | `dusk.mixins.json` — glint, sky, clouds, outfits, plates |
| `dusk/light/` | 13 (+8 `lighthooks/`) | Light Finder renderer + fullbright hooks |
| `dusk/optics/` | 6 (+9 `hooks/`) | particle/model visual edits |
| `dusk/festive/`, `dusk/gifts/` | 10, 8 | holiday content (`sober-gifts.properties`) |
| `dusk/toys/` | 6 | `sober-toys.properties` |
| `dusk/wave/` + `wavehooks/` | 6, 4 | shockwave ground shader |
| `dusk/wearhooks/`, `camhooks/`, `playerhooks/`, `impact/`, `bridge/` | 6, 5, 3, 3, 2 | the mixins bridging dusk features into Minecraft, plus the two bridge classes |
