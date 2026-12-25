# 05 — GUI layer (103 classes in `dev/sober/gui`)

The GUI is the largest single package in the jar and the most original code in it. `MenuOptions`
(the Click GUI) carries **39 settings of its own** — the client is as much a theming engine as a cheat.

## 1. Screens

| Class | Purpose | Evidence |
|---|---|---|
| `MenuOptions` | the Click GUI; registered as a module (`Category.CLIENT`, *"Opens the module menu."*) | `ModuleManager.get(MenuOptions.class) → SoberClient.MENU` |
| `PanelScreen` (+`Hit`,`Key`,`Tab`,`1`) | "Panel" menu style — one window, tabs, module cards | `Panel Width/Height/Scale` settings |
| `DropdownScreen` (+`Hit`,`Key`,`Kind`,`Panel`,`Timed`,`1`) | "Dropdown" style — floating category panels | Odin-derived animation timing (see below) |
| `SettingsPane` (+`Hit`,`Key`,`Kind`,`Palette`) | the settings surface inside a menu | `Module Settings` selector |
| `GlassScreen` (+`Hit`,`Open`,`Tab`) | "Liquid Glass" variant | `Format = Liquid Glass` |
| `GuiScreen` family via `class_465` | `SlotAccess` mixin gives slot access to any screen | `dev/sober/combat/mix/SlotAccess` |
| `BlockPickerScreen` | the block list picker for `BlockListSetting` | timing via `System.currentTimeMillis/nanoTime` |
| `ConfigPanel` (+`Button`) | *"Saved module switches"* — a `Module` in `Category.CONFIG` | registry |
| `Profiles` (+`Slot`) | config slot UI over `ConfigSlots` | 28-method `ConfigSlots` |
| `RegionMap` (+`Region`,`Server`) | Anubis-style region map | `NOTICE.md`, `RegionMap` module |
| `SkinTab` (+`Hit`) | skin change UI (Anubis "Skin Change") | `dusk/SkinLayout`, `Wardrobe` |
| `ColorWheel`, `LivePalette`, `UiTheme` (+`Preset`), `Theme` | theming | `Theme`, `Theme Color`, `Accent` settings |
| `Notifications` (+`Entry`,`Type`) | toast queue, `Notifications.toggled(module)` | called from `Module.setEnabled` |
| `MenuFace`, `ModuleIcons`, `Icons`, `ModuleMenu`, `OverlayCanvas` | rendering of module rows/icons | — |

## 2. The look: three "Format" styles, three themes

Recovered verbatim from the settings:

- **`Theme`** — *"Colors of the menu and the launcher. **Frost** is milky white glass, **Noir** is
  pure black and white, **Custom** uses your own color."* + `Theme Color`.
- **`Menu Style`** — *"**Panel** is one window with tabs and the modules as cards. **Dropdown** shows
  the floating category panels."*
- **`Format`** — *"Look of the dropdown menu, the HUD and the start menu. **Liquid Glass** draws clear
  see-through glass panels with a light rim and a soft shine."*
- **`Accent Mode`** — *"Static color, flowing rainbow or a galaxy shimmer."* + `Accent`, `Accent Speed`
  (5, 1–20).
- `Background Blur` — *"Blurs the game behind the menu for a frosted glass look. Uses the blur
  strength from the video settings."* (on by default)
- `Style Version` / `Look Version` ints (0–100) — **schema stamps** so layout migrations can run.

Glass is real shading, not a texture: `assets/sober/shaders/core/liquid_glass.fsh` (113 lines) does
`refract` + `fresnel`, `sdf_shape.fsh` draws every rounded rect/outline/shadow/glass-rim as a signed
distance field, and `radiance_*.fsh/vsh` implement a 5-pass **jump-flood signed distance field**
(seed → flood → refine → mask → rect) for the glow. See [04-RENDER.md](04-RENDER.md).

## 3. Animation timing is a documented Odin port

`NOTICE.md` states the GUI animation timings follow **Odin** by odtheking (BSD-3-Clause) —
*"panel and settings reveal, search collapse, hover and toggle blends, switch fill and the hover scale
of switches and buttons, with the cubic ease in out curve"* — in `dev.sober.gui.DropdownScreen`.
The `DropdownScreen$Timed` class and the `Animation Speed` setting (100 %, 25–300) are the surviving
implementation.

## 4. Typography — a full text engine

The client replaces Minecraft's font rather than overlaying it:

| Class | Role |
|---|---|
| `Fonts` (+`Family`,`Weight`) | registry over **94 bundled font files** in `assets/sober/font` |
| `SdfText`, `TypedText` (+`Glyph`,`Measure`,`Draw`,`Ghost`,`Arrivals`) | SDF text: `sdf_text.fsh`, `icon_sdf.fsh`; `Ghost` = placeholder text, `Measure` = width cache |
| `CrispText` (+`Atlas`,`Glyph`,`Page`,`Texture`) | bitmap-atlas text for small sizes |
| `ExactImage`, `SharpTexture`, `Smooth` (+`LinearTexture`), `MonoKit` | sampling policy per surface (nearest vs linear, mip) |
| `GuiQuads`/`GuiBatch` (+`Element`) | batched 2D quad submission to cut draw calls |
| `Drift`, `Panorama` (in `dusk`), `Backdrop` (+`Mapping`,`Texture`) | animated menu background |

GUI/game font is user-selectable:
- `Menu Font` (*"Ubuntu is the default. The HUD always uses Ubuntu."*), `Menu Weight`
- `Game Font` (*"Font for the whole game: chat, menus, tooltips and signs."*), `Game Weight`

Bundled faces per `FONT-LICENSES.txt`: Inter, Montserrat, Source Sans Pro, Nunito, Xuong, Isometra,
Roboto Mono, Edu QLD Hand, Black Ops One, Caveat (OFL-1.1), Roboto (Apache-2.0), Ubuntu (UFL-1.0),
plus Geist (OFL, arrived with the Anubis port).

`dev/sober/util/glyph/` (5 classes) is the low-level glyph shaping used by the SDF path.

## 5. Sound design

`UiSounds` (+ inner enum) plays per-interaction sounds from **37 files** in `assets/sober/sounds`,
selected by `Sound Pack`:

> **Glass** — *"iOS style pack: soft glassy ticks, switch clicks, airy open and close chimes and a
> chime for the Dynamic Island."*
> **Glide** — *"soft rising tone when the menu opens, a falling one when it closes, a small click when
> modules turn on or off and calm, soft tones for clicks, switches and typing."*
> **Pulse** — *"a tick with a soft tone when modules turn on or off, a light swish for clicks and a
> short tock when the menu opens."*
> **Silk** — *"soft, clean tones."*  **Minecraft** — *"uses the game sounds."*

Toggles: `Open/Close` (on), `Hover` (on), `Hover Sound` (*"Changing it plays a preview"*),
`Clicks & Toggles` (on), `Module On/Off` (off; *"With Glide and Pulse it only plays in the menu, not
on keybinds"*), `Master Volume` (70 %, 0–100).

Separate sound namespaces exist for other features: `assets/soberkeys/sounds` (**112 files**) =
Creamy Keys keyboard sounds, `assets/sobercord/sounds` (13), `assets/soberair/sounds` (6) =
Atmosphere.

## 6. Input override behaviour

`Override Keys` (on by default) is the most consequential UI setting:

> *"Keys you bind to modules only toggle the module and no longer trigger Minecraft or server actions,
> for example G for the DonutSMP quick actions menu."*

Mechanically this lives in `dev/sober/mixin/feature/KeyEventsMixin` (`@Inject class_309.method_1466`,
i.e. `Keyboard.onKey`) and `MouseEventsMixin` (`class_312.method_1598`), plus
`dusk/cord/input/KeyboardHook` / `MouseHook` and `dusk/wearhooks/Keys`. Implemented as
consume-on-match, so a bound module swallows the vanilla key.

## 7. The SC HUD — draggable glass cards

Distinct from Dusk's widgets. `dev/sober/modules/sc/` holds a `ScWidget` base (**extends `Module`**,
`Category.CLIENT`) and 10 concrete cards, each with a fixed default anchor:

| Widget | Description (verbatim) |
|---|---|
| `ScWatermark` | "SC logo and the client name on a glass card." (+ `Player Name`) |
| `ScClock` | "The time on its own glass card." |
| `ScCoords` | "Your block coordinates on a glass card." |
| `ScFps` | "Frame rate on its own glass card." |
| `ScPing` | "Your ping on its own glass card." |
| `ScTps` | "Server tick rate on its own glass card, when the server se…" |
| `ScSpeed` | "Horizontal blocks per second on its own glass card." |
| `ScEffects` | "Active potion effects with time left on a glass card." |
| `ScModuleList` | "Active modules on a glass card." |
| `ScSpotify` | "Spotify player card. Links to the Spotify app on Windows b…" |
| `NameProtect` | "Hides your Minecraft username and shows the name you type …" |

`ScWidget` carries the drag/resize state the mod description advertises —
`defaultX, defaultY, defaultRight, defaultBottom, edgeX, edgeY, scale, right, bottom, placed, w, h`,
plus `style()` adding the shared **`Glass`** setting
(*"How strong the liquid glass is, in percent."*, 90, 10–100).
Layout persists to `config/sober-sc-hud.properties`; `dev/sober/gui/ScWidgets` (+`Metrics`) measures them.

`Glass` is the same shader knob as the menu, so HUD cards and the Click GUI share one visual language.

## 8. Region map

`RegionMap` is an Anubis 0.9.9.0/0.9.9.1 port — `NOTICE.md` says it follows "the Anubis region map
layout, region data, player indicator, info panel and legend" and the Anubis license text ships as
`LICENSE_anubis`. It uses `ChunkScanner.loadedChunks()` and the `sober` font for labels, and draws
through `Render3D`/`WorldQuads`.

## 9. Two HUD systems side by side

| | SC HUD (`dev.sober.modules.sc`) | Dusk widgets (`dusk/cord/ClientWidgets`) |
|---|---|---|
| Model | one `Module` per card | one module with sub-toggles |
| File | `sober-sc-hud.properties` | `sober-widgets.properties` |
| Look | liquid-glass SDF cards | measured rows (`measure(label,value)`) |
| Notable | watermark, coords, TPS, effects | `Clicks` (CPS), `Frames` (FPS), `Position`, `Keyboard`, `Creamy` (input sounds), `Hud` (*"Choose Clean, Combat or Explore. Open chat to drag or scro…"*) |
| Hooks | `Render2DEvent` | `class_309`/`class_312` hooks + `ChatEditor` (`class_408`) for in-chat dragging |

The "open chat and drag/resize" interaction lives in `dusk/cord/input/ChatEditor`
(3 injectors on `class_408` = ChatScreen) — chat is used as a free transform mode.
