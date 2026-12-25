# Rendering layer

Two independent render stacks coexist: `dev.sober.render` (Sober) and the GL/NanoVG code in `dusk` (Dusk).

## Sober pipelines (built in `dev/sober/render/Render3D`)

Pipelines are constructed with `RenderPipeline.Builder` at class-init, not shipped as JSON:

| Pipeline field | Used for |
|---|---|
| `QUADS_PIPELINE` | flat world/HUD quads (ESP boxes, chunk overlays, wave fill) |
| `DEPTH_QUADS_PIPELINE` | quads that respect the depth buffer (world-anchored fills) |
| `LOGO_PIPELINE` | brand/watermark sprites, fixed size atlases in `LOGO_SIZES` |
| `DECAL_PIPELINE` | arbitrary decal textures keyed in `DECALS`, sized by `DECAL_SIZES` |
| `GLOW_PIPELINE / GLOW_XRAY_PIPELINE` | glow sprites; the X-RAY variant disables depth so glow shows through walls |
| `TINT_PIPELINE / TINT_XRAY_PIPELINE` | tinted overlays, same depth/no-depth split |

## GLSL

All shader source is commented by the author; the headers below are harvested straight from the files.

### Sober core shaders (`assets/sober/shaders`)

- **`assets/sober/shaders/core/glass_entity.fsh`** — 66 lines
- **`assets/sober/shaders/core/glass_entity.vsh`** — 40 lines
- **`assets/sober/shaders/core/liquid_glass.fsh`** — 113 lines, 1 loops
- **`assets/sober/shaders/core/radiance.fsh`** — 329 lines, 4 loops
  - Radiance: the light around what radiates, in one pass over the rectangles where there can be any (see
  - dev.sober.radiance.SoberRadiance). The distance field tells every pixel the way to the nearest edge, so:
  - line      a crisp line along the outside of each silhouette, anti-aliased at any width
  - halo      soft light around it, falling off with the true distance
  - wisps     (Aura) light that rises off them, longest where they face up, flowing like heat
- **`assets/sober/shaders/core/radiance_flood.fsh`** — 49 lines, 2 loops
  - One step of the jump flood, at half resolution: of the edges its neighbours at this step know the way to, a coarse
  - pixel keeps the nearest. Steps halve from the reach down to one pixel, so every coarse pixel within reach of an edge
  - ends up knowing the way to it (in pixels of the screen, from twice its position).
- **`assets/sober/shaders/core/radiance_mask.fsh`** — 20 lines
  - The silhouettes of what radiates: their slot (the draw's colour) wherever their texture is not see-through, cut out as
  - vanilla cuts out entities.
- **`assets/sober/shaders/core/radiance_mask.vsh`** — 18 lines
  - The silhouettes of what radiates (see dev.sober.radiance.RadianceMasks): the very triangles vanilla drew them with,
  - tested against the scene's depth (the pipeline's depth bias keeps their own surface in front of itself).
- **`assets/sober/shaders/core/radiance_rect.vsh`** — 12 lines
  - Two triangles over each rectangle the passes run over; the fragment shaders work from gl_FragCoord.
- **`assets/sober/shaders/core/radiance_refine.fsh`** — 57 lines, 4 loops
  - The distance field at full resolution: of the edges the coarse field knows the way to around a pixel, and of the edge
  - pixels right next to it, the nearest. Near the edges, where the line is drawn, that is exact; further out the coarse
  - field is within a fraction of a pixel, which the soft light never shows.
- **`assets/sober/shaders/core/radiance_seed.fsh`** — 32 lines, 2 loops
  - Where the coarse field (half resolution) starts: a coarse pixel over an edge of the silhouettes knows the way to it,
  - exactly, in pixels of the screen.
- **`assets/sober/shaders/core/rounded_texture.fsh`** — 28 lines
- **`assets/sober/shaders/core/sdf_shape.fsh`** — 62 lines
  - SoberClient GUI shapes drawn as signed distance fields: every edge is anti-aliased per screen pixel.
  - The quad's UV carries the data: floor(uv / 4) = (radius px, mode + 4 * param px), the rest is the 0..1 local position.
  - mode 0 = fill, 1 = outline, 2 = soft shadow (quad padded by param), 3 = glass rim (bright top, soft sides)
- **`assets/sober/shaders/core/shockwave.fsh`** — 312 lines, 1 loops
  - The moving ground of Shockwave (see dev.sober.shockwave.ShockRenderer), redrawn from the scene.
  - Where this pixel shows the top of a known column, its view ray is marched over the tiles as they are now (their tops
  - moved by the waves), one cell at a time, from a little above the ground to a little below it:
  - top    the ray meets a tile from above: the picture of that tile where it rested (read from a copy of the scene),
- **`assets/sober/shaders/core/shockwave.vsh`** — 11 lines
  - Six vertices: the rectangle of the screen the moving ground covers.
- **`assets/sober/shaders/core/splash_fx.fsh`** — 72 lines
- **`assets/sober/shaders/core/splash_fx.vsh`** — 18 lines
- **`assets/sober/shaders/core/water_item.fsh`** — 42 lines
- **`assets/sober/shaders/core/water_item.vsh`** — 42 lines
- **`assets/sober/shaders/icon_sdf.fsh`** — 19 lines
- **`assets/sober/shaders/include/radiance.glsl`** — 62 lines
  - Radiance (see dev.sober.radiance.SoberRadiance): a glowing outline of light around what radiates. Screen positions
  - are framebuffer pixels (gl_FragCoord, y up). Keep the limits in sync with SoberRadiance.
- **`assets/sober/shaders/include/shockwave.glsl`** — 17 lines
  - Shockwave (see dev.sober.shockwave.ShockRenderer). Positions are camera-relative, like the rest of the world; sizes
  - are in blocks. Keep the layout in sync with ShockRenderer.
- **`assets/sober/shaders/include/water_item.glsl`** — 57 lines
- **`assets/sober/shaders/post/motion_blur.fsh`** — 17 lines
- **`assets/sober/shaders/sdf_text.fsh`** — 18 lines

### Atmosphere shaders (`assets/soberair/shaders`)

- **`assets/soberair/shaders/core/weather_atmosphere.fsh`** — 58 lines, 1 loops
- **`assets/soberair/shaders/core/weather_atmosphere.vsh`** — 6 lines
- **`assets/soberair/shaders/core/weather_particles.fsh`** — 205 lines, 2 loops
- **`assets/soberair/shaders/core/weather_particles.vsh`** — 77 lines
- **`assets/soberair/shaders/core/weather_sky.fsh`** — 66 lines, 1 loops
  - The sky dome the wet ground mirrors where the scene has nothing to show (see dev.soberair.weather.WeatherSurface):
  - one texel per direction above the horizon. A direction in view takes the colour of the sky there; one out of view
  - slowly takes its neighbours', so the sky you last saw spreads to where you cannot see it.
- **`assets/soberair/shaders/core/weather_surface.fsh`** — 468 lines, 2 loops
  - The weather on the ground (see dev.soberair.weather.WeatherSurface). Every pixel's surface is found again from the
  - scene's depth; a top the weather reaches (its column in the rain map says up to where rain falls) takes its coat.
  - Rain turns the ground to glass: the blocks grow darker and richer under a film of water, standing water mirrors the
  - scene (traced through the depth) and the sky where the trace finds nothing, and falling drops ring it. Snow settles
  - as powder; fire leaves molten patches.
- **`assets/soberair/shaders/core/weather_surface.vsh`** — 8 lines
  - One triangle that covers the target.
- **`assets/soberair/shaders/include/weather_atmosphere.glsl`** — 8 lines
- **`assets/soberair/shaders/include/weather_surface.glsl`** — 29 lines
  - The frame of the ground pass (see dev.soberair.weather.WeatherSurface); keep in sync with it. Positions are
  - camera-relative, like the rest of the world; sizes are in blocks.

### Cord shaders (`assets/sobercord/shaders`)

- **`assets/sobercord/shaders/core/liquid.fsh`** — 41 lines
- **`assets/sobercord/shaders/core/lumen.fsh`** — 70 lines, 1 loops

## Bundled assets

The JAR carries **58.7 MB**, of which ~60 MB is content, not code.

| Namespace / folder | Files | Size |
|---|---|---|
| `assets/dusk/textures` | 244 | 42.5 MB |
| `assets/sober/textures` | 104 | 5.8 MB |
| `assets/sober/font` | 94 | 5.4 MB |
| `assets/sobercord/textures` | 79 | 1.8 MB |
| `assets/soberair/sounds` | 6 | 1.0 MB |
| `assets/soberkeys/sounds` | 112 | 0.7 MB |
| `assets/sober/sounds` | 37 | 0.2 MB |
| `assets/sobercord/sounds` | 13 | 0.1 MB |
| `assets/sober/shaders` | 24 | 0.1 MB |
| `assets/sober/icon.png` | 1 | 0.0 MB |
| `assets/soberair/shaders` | 9 | 0.0 MB |
| `assets/soberkeys/sounds.json` | 1 | 0.0 MB |
| `assets/sobercord/shaders` | 2 | 0.0 MB |
| `assets/dusk/models` | 53 | 0.0 MB |
| `assets/dusk/items` | 53 | 0.0 MB |
| `assets/sober/sounds.json` | 1 | 0.0 MB |
| `assets/soberair/sounds.json` | 1 | 0.0 MB |
| `assets/sobercord/sounds.json` | 1 | 0.0 MB |
| `assets/sober/lang` | 1 | 0.0 MB |
| **total** | **836** | **57.8 MB** |

**Fonts (94):** `blackopsone-regular.ttf`, `blackopsone_regular.json`, `blackopsone_regular_hd.json`, `caveat-bold.ttf`, `caveat-regular.ttf`, `caveat_bold.json`, `caveat_bold_hd.json`, `caveat_regular.json`, `caveat_regular_hd.json`, `consolas_bold.json`, `consolas_bold_hd.json`, `consolas_regular.json`, `consolas_regular_hd.json`, `eduqldhand-bold.ttf`, `eduqldhand-regular.ttf`, `eduqldhand_bold.json`, `eduqldhand_bold_hd.json`, `eduqldhand_regular.json`, `eduqldhand_regular_hd.json`, `geist-medium.ttf`, `geist-semibold.ttf`, `geist_label.json`, `geist_medium.json`, `geist_medium_hd.json`, `geist_semibold.json`, `geist_semibold_hd.json`, `geist_text.json`, `inter-bold.ttf`, `inter-regular.ttf`, `inter_bold.json`, `inter_bold_hd.json`, `inter_regular.json`, `inter_regular_hd.json`, `isometra-regular.ttf`, `isometra_regular.json`, `isometra_regular_hd.json`, `montserrat-black.ttf`, `montserrat-bold.ttf`, `montserrat-medium.ttf`, `montserrat-regular.ttf`…

**Custom glint textures (18):** `aqua`, `borealis_xxvi`, `copper`, `fancy`, `fire`, `galaxy`, `gamma`, `golden`, `ice`, `jade`, `mirror`, `pink`, `purple_default`, `rainbow`, `scarlet_crimson`, `shockblue`, `summer`, `sunset`…

**Sky/world textures (43):** `azure`, `eclipse`, `ice`, `mars`, `meteor`, `moon0`, `moon4`, `moon7`, `moon9`, `packsky0`, `packsky1`, `packsky2`, `packsky3`, `packsky4`, `packsky5`, `packsky6`, `packsky7`, `packsky8`, `packsky9`, `packveil0`, `packveil1`, `packveil2`, `packveil3`, `packveil4`, `packveil5`, `packveil6`, `packveil7`, `packveil8`, `packveil9`, `saturn`…

