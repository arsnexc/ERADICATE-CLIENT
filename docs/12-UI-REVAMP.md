# 12 — UI revamp: the Eradicate interface (v2.0)

> **What this artifact is.** A complete rebuild of the client's interface in
> [`ui/`](../ui) — runnable, tested, deployed by GitHub Actions — designed against the
> aesthetic.pub menu the reference client ships, using **only** module and setting data
> recovered in [01](01-MODULES.md)–[08](08-DUSK.md). It is not a reskin of the old Click GUI:
> none of `dev/sober/gui/*` survives into it, and every number in it traces back to the JAR.
> §9 gives the porting map for the in-game Java screens.

---

## 1. What was thrown away

The shipped interface is **103 classes in `dev/sober/gui`** plus `dusk/cord/ClientWidgets`. It
renders custom SDF/bitmap text, its own quad batches, a 94-file font catalogue and 112 `.ogg`
keyboard sounds. The revamp keeps the *behaviour* those classes implement and drops the
implementation:

| Old class | Role | Fate |
|---|---|---|
| `PanelScreen`, `GlassScreen`, `DropdownScreen`, `ModuleMenu` | the menu itself | replaced by `App.tsx` + `Canvas.tsx` |
| `SettingsPane` (765 lines of layout maths) | setting rows | replaced by `SettingControl.tsx` |
| `MenuOptions` (39 settings) | interface options | replaced by `theme.ts` tokens |
| `SdfText`, `CrispText`, `Fonts`, `MonoKit`, `TypedText` | text stack | browser text; `--font` / `--mono` |
| `GuiBatch`, `GuiQuads`, `CardTexture`, `SharpTexture`, `ExactImage`, `Backdrop` | custom draw path | CSS |
| `ColorWheel`, `LivePalette`, `UiTheme`, `Theme`, `ScreenStyle` | theming | `theme.ts` + `tokens.css` |
| `UiSounds`, `ClientWidgets$ClickSound` | 112 samples | synthesised in `audio.ts`, no assets |
| `Icons`, `ModuleIcons` | glyph table | `data/icons.tsx` |
| `RegionMap`, `BlockPickerScreen`, `WorldLabel`, `SkinTab`, `PublicCodes`, `Storm`, `Drift` | satellites | not carried over (§8) |

## 2. Design rules read off the reference

The reference menu is monochrome, dense but unhurried, and states nothing twice. The rules I
extracted and implemented:

1. **One dark canvas, no panels inside panels.** Cards float on the page background; only menus
   get glass (`--blur`, `--glass`).
2. **Ink, not colour, carries hierarchy** — `--ink` / `--ink-2` / `--ink-3` / `--ink-4`; accent
   appears in exactly four places (active rail tick, enabled switch glow, focus ring, badges).
3. **Disabled ≠ hidden.** Off modules stay in the grid, dimmed, with their settings still legible
   (`opacity .62`, full on hover) — the reference shows settings for off modules.
4. **Icons are hairline strokes at one weight** (1.7 px on a 24 px grid, `currentColor`).
5. **A switch for enabling, a checkbox for settings.** Two different affordances, never mixed.
6. **Numeric controls are slider + explicit value box**, right-aligned, mono, carrying the unit
   the label implies (`10.0m`, `180°`, `22%`, `2t`).
7. **Advanced affordances stay invisible until asked for**: the `⋯` per row appears on hover only.
8. **Search is global, the rail is local.** One field filters across all categories and shows the
   reason it matched.
9. **Type is tight and small**: 11–19 px, negative tracking, uppercase micro-labels at +0.13em.
10. **Nothing is decorative that could be a state.** The badges on the rail are enabled counts;
    the chip next to search is a hit count.

### 2b. Cross-checked against the rest of the genre

The reference menu was compared with five other current client interfaces so the result feels
native to the ecosystem rather than like a web dashboard wearing a Minecraft costume:

| Source | Convention taken from it |
|---|---|
| [Hontun](https://hontun.xyz/) (Meteor addon, six GUI looks) | `Ctrl+F` finds **any module or setting**; a live `palette-color` that retints without restart; a light mode for the GUI only; a corner-radius control; dependent settings shown as an indented tree |
| [THE Client](https://github.com/preetgori09-lang/meteor-client-THEClient-addon) (Meteor GUI redesign) | rounded glassy panels with hairline borders and soft shadows; **violet → cyan** accent gradient (`#7C5CFF → #22D3EE`) on headers, sliders, separators and pills; animated gradient state while enabled |
| [MORGUE-CLIENT](https://github.com/quincey-ys/MORGUE-CLIENT) (standalone Fabric client) | full-screen workspace instead of a floating draggable box: left category rail + responsive one-to-four-column module cards + dedicated settings pages; eased hover, animated switches, short opening reveals |
| [autobreakerclient](https://github.com/codeingsss/autobreakerclient) | blur from the game's own post effect rather than textures; **fixed, centred window with tabs down the left**; independently draggable HUD widgets |
| [minecraft-clickgui-fabric](https://github.com/rendivaidevis-rgb/minecraft-clickgui-fabric) | the whole control vocabulary: `Right Shift` open/close, mouse wheel scroll, click to toggle, `Esc` out, search bar to filter |

Which lands these decisions: the accent gradient's second stop is cyan (`shift()` in `theme.ts`)
while a single accent stays monochrome; `Right Shift` **opens and closes the menu** and the game
shows a single pill when it is closed (it does *not* dump you on the landing page);
`Corner radius` is a live token; rows and cards reveal with a short staggered animation.
Two conventions are still open as work: a dependency tree for `visibleWhen(...)` settings
(§12) and draggable HUD anchors.

## 3. Anatomy

```
┌────┬──────────────────────────────────────────────────────────────────────┐
│ Ⓔ  │ 🔍 Search for module…  [CTRL+F]      42/130 on   📁 ⌨ 🎨 👁 ▦▤  👤 ✦ │
│    ├──────────────────────────────────────────────────────────────────────┤
│CORE│ Combat                                                                │
│ ⚔²²│ ┌────────────────────────┐ ┌────────────────────────┐                │
│ 🏃²⁴│ │ ◈ Auto Crystal     ○──│ │ ◈ Auto Totem       ●──│                │
│ 👁¹²│ │ Place or break crystals │ │ ── Controls ──        │                │
│ ◉¹²│ │ ── Controls ──         │ │ Slot      [1]         │                │
│ 🎁¹⁷│ │ Action key  [MOUSE 1]  │ │ ── Timing ──          │                │
│ ── │ │ ── Timing ──           │ │ Refill delay ──●── 8t │                │
│SYS │ │ Place delay ──●── 0t   │ │ …                     │                │
│ ⚙¹⁹│ │ ⋯ ⋯                    │ └────────────────────────┘                │
│ </>│ └────────────────────────┘                                            │
└────┴──────────────────────────────────────────────────────────────────────┘
  .app grid: 72px rail | 1fr canvas, 60px top bar
```

| File | Responsibility |
|---|---|
| [`ui/src/App.tsx`](../ui/src/App.tsx) | shell, `Backdrop` scene, HUD toggle keys, toasts |
| [`components/TopBar.tsx`](../ui/src/components/TopBar.tsx) | global search, counters, the four panel buttons, layout segment, profile |
| [`components/Rail.tsx`](../ui/src/components/Rail.tsx) | Core/System groups, seven tabs, enabled-count badges |
| [`components/Canvas.tsx`](../ui/src/components/Canvas.tsx) | category grid **or** cross-category search results, empty state |
| [`components/ModuleCard.tsx`](../ui/src/components/ModuleCard.tsx) | header, description, setting groups, per-module menu |
| [`components/SettingControl.tsx`](../ui/src/components/SettingControl.tsx) | toggle / slider / range / select / colour / text / item / keybind |
| [`components/Menu.tsx`](../ui/src/components/Menu.tsx) | one popover primitive, portalled to `body` |
| [`components/Panels.tsx`](../ui/src/components/Panels.tsx) | configs, interface/theme, keybinds, account |
| [`components/Hud.tsx`](../ui/src/components/Hud.tsx) | the in-game layer, driven by real module state |
| [`components/Scripts.tsx`](../ui/src/components/Scripts.tsx) | Lua console tab (the reference's script surface) |
| [`components/Landing.tsx`](../ui/src/components/Landing.tsx) | marketing page in the same tokens |
| [`lib/store.tsx`](../ui/src/lib/store.tsx) | reducer + persistence (enabled, values, binds, theme) |
| [`lib/config.ts`](../ui/src/lib/config.ts) | export/import + the share policy inherited from `Addons` |
| [`lib/search.ts`](../ui/src/lib/search.ts) | ranked search, exact → prefix → word → substring → id → fuzzy |
| [`lib/format.ts`](../ui/src/lib/format.ts) | units, decimals, snapping, key names |
| [`lib/theme.ts`](../ui/src/lib/theme.ts) | theme tokens, accent maths, `applyTheme` |
| [`lib/audio.ts`](../ui/src/lib/audio.ts) | five synthesised sound packs |
| [`data/icons.tsx`](../ui/src/data/icons.tsx) | 80 glyph paths + a 40-rule module→glyph resolver |
| [`data/categories.ts`](../ui/src/data/categories.ts) | the seven rail tabs |
| `data/modules.json` | **generated** — 130 modules, 557 settings |

## 4. Where the content comes from

`tools/uigen.py` re-reads the reconstructed source and emits the catalogue. The UI renders that
file and nothing else, so it cannot invent a control:

```
$ python3 tools/uigen.py
modules 130 | settings 557 {'toggle': 241, 'slider': 172, 'select': 67, 'color': 22,
                           'text': 34, 'range': 3, 'key': 15, 'item': 3}
sections 100 | modules without settings 22
categories {'movement': 24, 'combat': 22, 'interface': 33, 'server': 17, 'world': 12, 'visuals': 22}
```

Both authoring styles in the client are parsed: direct construction
(`this.add(new IntSetting('Sensitivity', 'Higher marks spots…', 6, 1, 10))`) and the builder
surface (`this.group('Timing'); this.number('Place delay', 0, 20, 0, 1)`), including:

- `group()` labels → the section headings inside cards (**100 of them**, e.g. Auto Crystal's
  Controls/Options/Timing)
- parameterized factory classes → expanded from their creation sites, since a per-class
  registry sees no string constants in their `super()` calls: `dusk/Dance` (4 static dances +
  `Choreo.moves`' 10), `dusk/Dusk$Visual` (the `Dusk.titles`/`info` rows; row 4 is `dusk/Plates`)
  and `dusk/optics/VisualTrio$Option` (Tiny Totem, Custom Fire, Aspect, Particles) — 24 modules
- `ModeSetting`'s hidden `String[]` → rebuilt from `new array[i] = 'x'` sites, else the enum
  constants the `EnumSetting` default points at, else the `.is('Value')` comparisons
- `ColorSetting(new Color(139, 92, 246, 255))` → the interface accent default
- `range(label, max, step, lo, hi)` → dual-handle sliders (Trigger Bot's `Hit delay 9–11t`)
- 291 settings keep their verbatim help text as tooltips and in the `⋯` menu
- duplicate names (`FPS` exists in the HUD suite and the client suite) get suffixed ids
  (`fps`, `fps-interface`), which is why 130 modules ⇒ 130 unique ids

`Click GUI` alone carries 39 settings; 16 modules carry ten or more.

## 5. Design system

| Token group | Values |
|---|---|
| Surfaces | `--bg #0e0e0e` (canvas gradients `#111111`→`#090909`), `--panel #111111`, `--card #121212`→`#131313` on, `--field #181818`, `--track #272727` — near-black greys only, no hue |
| Ink | `--ink #f4f4f6` → `--ink-4 #4a4a52` (4 steps) |
| Accent | **white** (`#ffffff`) — the reference's on-state; there is no coloured accent anywhere in the chrome (derived `-soft / -line` are white alphas) |
| Themes | **noir** (default) and **glide** (graphite) — both near-black; there is no light theme |
| Accent modes | static / rainbow / galaxy — animated gradient on fills, avatar and logo |
| Geometry | `--rail 72px`, `--topbar 60px`, `--r-lg 18px` (live slider, 0–26 px), `--row-h 40px`, `--col 380px` |
| Density | compact / normal / roomy (gap, padding, row height, radius together) |
| Motion | 150 ms default, killable with `data-motion="0"` |
| Glass | `--blur 18px`, `--glass` — off via `data-blur="0"` |

Every theme knob is a `data-*` attribute swap on `<html>`; no component knows which theme is
active. That is the opposite of the old `UiTheme`/`LivePalette`, which recomputed colours per
frame in Java.

## 6. Behaviour spec

| Input | Result |
|---|---|
| `Ctrl`/`Cmd` + `F` | focus global search |
| type in search | cross-category ranked results, grouped, with the match reason as a chip |
| `Esc` | clear query, close any panel |
| click card header | expand the card (all settings + reset/bind actions) |
| double-click header | toggle the module |
| switch | enable/disable, plays the sound pack's "on/off" gesture |
| `⋯` on a row | reset to default · help text · copy value |
| click a keycap, press any key | bind; right-click clears |
| `Right Shift` | **open / close the menu**, exactly like `ClickGuiKey` in the JAR — closing leaves the game with just the HUD and one pill |
| `\` | hide/show the HUD layer |
| `Ctrl` + `F`, then type | jumps straight into cross-category results |
| rail badge | enabled count per category, live |

## 7. Configs, and the policy inherited from the client

`lib/config.ts` reproduces what `dusk/bridge/Addons` enforces in the JAR:

- **`serialize()` drops every command-sending DONUT module** — Gamble, Panic Order/Pay, Auto Shop,
  RTP Method, Relog Method, Home Reset, Key Homesetter, Auction Sniper, Auto Sell, Auto Reconnect
  (exactly the ten in `Addons.share`'s exclusion set). Their enabled state, values and binds never
  leave the machine, and an export records them in `skipped`.
- **anything whose label matches `api[ -]?key` is stripped**, in both directions — `Addons.secret()`
  tests `s.toLowerCase(ROOT).contains("api key")`.
- **`mergeImport()` refuses unknown ids, unknown setting labels and foreign `client` tags**, and
  reports what it kept.
- The UI says so in the copy, echoing the client's own string: *"Imported configs never change
  Auction Sniper, Auto Sell or Panic Order, because they send commands."*

Four built-in presets (Crystal, Base hunt, Donut, Clean HUD) activate real module ids.
Local storage holds state (`eradicate.v2.*`); export/import go through a JSON file or clipboard.

## 8. Deliberately not carried over

`RegionMap` (the world-map screen), `BlockPickerScreen`, `SkinTab`, `PublicCodes`,
`Notifications`' toast stack, and the 94-file font catalogue. Two of these are dead weight for a
different reason: `GLINT/TOTEM/PEARL` credits show the packs are vendored textures, and
`docs/08-DUSK.md` shows the widget configs are split across two codebases. The revamp exposes the
HUD widgets that survive (watermark, array list, FPS/PING/TPS/CPS/XYZ/clock, keystrokes) and leaves
region mapping to a future screen.

## 9. Porting the design back into the game

| New token / component | Java side to write it against |
|---|---|
| `--ink`, `--accent`, `--r-lg`, `--row-h` | `UiTheme`/`ScreenStyle` → one `Theme` record fed from `MenuOptions` |
| `ModuleCard` + `SettingControl` | replace `PanelScreen`/`SettingsPane` with a card list; keep the `Setting` API in [02-CORE.md](02-CORE.md) untouched |
| `SdfText` | still needed in-game; map `--font`/`--mono` onto `Fonts.Family` weights |
| `--glass`/`--blur` | `Backdrop` already blurs the framebuffer; bind `data-blur` to `MenuOptions."Background Blur"` |
| `data/icons.tsx` glyph set | `ModuleIcons` — same names, one stroke width |
| `audio.ts` packs | `UiSounds` — same five pack names, so the setting label is unchanged |
| share policy in `config.ts` | already enforced server-side of the file format by `Addons.share/secret`; mirror the same two functions |

Nothing in `dev.sober.setting.*` needs to change: the catalogue proves every module's surface is
expressible with the seven controls this UI renders.

## 10. Verification

```
$ cd ui && npm run typecheck && npm test && npm run build
  Test Files  4 passed (4)
  Tests  22 passed (22)
✓ built in 1.28s
  dist/assets/index-*.css  27.01 kB │ gzip:  6.37 kB
  dist/assets/index-*.js  290.75 kB │ gzip: 84.98 kB
```

The 22 tests are not UI trivia:

- `data.test.ts` — 130 modules, unique ids, every module in exactly one tab, every setting kind
  renderable, every slider's default inside its own range, every select non-empty, >500 settings
  and >20 grouped modules so the file cannot be replaced by a stub.
- `config.test.ts` — command modules absent from exports and ignored on import, api-key labels
  stripped, foreign client tags rejected, invented setting keys dropped, the shielded set has
  exactly the ten names from `Addons.share`.
- `search.test.ts` — ranking order, description and setting-label hits, fuzzy bound, empty on junk.
- `format.test.ts` — unit inference, number/range formatting, step snapping and clamping.

## 11. Automation

| Workflow | Trigger | Does |
|---|---|---|
| [`ci.yml`](../.github/workflows/ci.yml) | every push + PR | re-runs `tools/uigen.py` and **fails if `modules.json` differs** (no hand-editing the catalogue), then typecheck → tests → build, gz-size budget 400 kB, uploads `dist` |
| [`pages.yml`](../.github/workflows/pages.yml) | push to `main` | tests + builds + deploys `ui/dist` to GitHub Pages (enable *Settings → Pages → GitHub Actions* once) |
| [`release.yml`](../.github/workflows/release.yml) | tag `v*` | builds, zips the interface, attaches the catalogue JSON, opens a release with generated notes |
| [`dependabot.yml`](../.github/dependabot.yml) | monthly | npm + action updates, grouped minor/patch |

Cut the major release with:

```bash
git tag v2.0.0 && git push origin v2.0.0
```

## 12. Open work, in order

1. **`visibleWhen` dependency tree.** The JAR records which settings hide behind which
   (`this.noSneak.visibleWhen([lambda: getAsBoolean(this.elytra)])`). `uigen.py` sees the call but
   discards the lambda; resolving those field references into a parent id would let the GUI indent
   dependent rows like Hontun does.
2. **Draggable HUD anchors.** `ClientWidgets$Position` persisted per-widget coordinates; the web
   `Hud.tsx` still uses fixed corners. The reducer shape is ready for it (`values` per module).
3. **Two settings stacks → one.** 303 constructions use `dev.sober.setting.*`, 106 use
   `dev.sober.setting.lite.*`; the UI already renders both identically, which is the argument for
   merging them in Java.
4. **The Java port.** §9 is the map; `MenuOptions` keeps its 39 settings and simply gains the
   `radius`/`blur`/`accent-mode` values this design system exposes.

## 12. Running it

```bash
cd ui
npm install
npm run dev            # http://localhost:5173
npm run data           # regenerate modules.json from the decompiled tree
```
