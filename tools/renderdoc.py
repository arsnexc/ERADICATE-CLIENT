#!/usr/bin/env python3
"""docs/04-RENDER.md — render pipelines, GLSL (with the author's own header
comments harvested), NanoVG bridge, fonts and the asset catalogue."""
import json
import os
import re
from collections import defaultdict

HERE = os.path.dirname(os.path.abspath(__file__))
W = os.path.join(HERE, '..', 'work')
J = os.path.join(W, 'jar')
D = os.path.join(HERE, '..', 'docs')
os.makedirs(D, exist_ok=True)


def header(path, n=14):
    out = []
    for line in open(path, errors='replace').read().split('\n')[:80]:
        t = line.strip()
        if t.startswith('//'):
            out.append(t[2:].strip())
        elif t and not t.startswith('#version') and not t.startswith('#moj_import'):
            break
        if len(out) >= n:
            break
    return out


def glsl_section(root, label):
    o = [f'### {label}', '']
    files = []
    for base, _, fs in os.walk(root):
        for f in fs:
            if f.endswith(('.fsh', '.vsh', '.glsl')):
                files.append(os.path.join(base, f))
    for p in sorted(files):
        rel = os.path.relpath(p, J)
        lines = open(p, errors='replace').read().split('\n')
        h = header(p)
        loops = len(re.findall(r'\bfor\s*\(', '\n'.join(lines)))
        tex = len(set(re.findall(r'\btexture\s*\(', '\n'.join(lines))))
        o.append(f'- **`{rel}`** — {len(lines)} lines'
                 + (f', {loops} loops' if loops else ''))
        for x in h[:6]:
            if x:
                o.append(f'  - {x}')
    o.append('')
    return o


def assets():
    o = ['## Bundled assets', '',
         'The JAR carries **58.7 MB**, of which ~60 MB is content, not code.', '']
    groups = defaultdict(lambda: [0, 0])
    for base, _, fs in os.walk(os.path.join(J, 'assets')):
        for f in fs:
            p = os.path.join(base, f)
            rel = os.path.relpath(p, os.path.join(J, 'assets'))
            key = '/'.join(rel.split('/')[:2])
            groups[key][0] += 1
            groups[key][1] += os.path.getsize(p)
    o.append('| Namespace / folder | Files | Size |')
    o.append('|---|---|---|')
    for k, (n, b) in sorted(groups.items(), key=lambda x: -x[1][1]):
        o.append(f'| `assets/{k}` | {n} | {b/1048576:.1f} MB |')
    tot = sum(v[1] for v in groups.values())
    o.append(f'| **total** | **{sum(v[0] for v in groups.values())}** | '
             f'**{tot/1048576:.1f} MB** |')
    o.append('')
    fonts = sorted(os.listdir(os.path.join(J, 'assets/sober/font')))
    o.append(f'**Fonts ({len(fonts)}):** ' + ', '.join('`' + f + '`' for f in fonts[:40]) + '…')
    o.append('')
    gl = sorted(f[:-4] for f in os.listdir(os.path.join(J, 'assets/dusk/textures/glints'))
                if f.endswith('.png'))
    o.append(f'**Custom glint textures ({len(gl)}):** ' + ', '.join('`' + g + '`' for g in gl[:40]) + '…')
    o.append('')
    sky = sorted(f[:-4] for f in os.listdir(os.path.join(J, 'assets/dusk/textures/world'))
                 if f.endswith('.png'))
    o.append(f'**Sky/world textures ({len(sky)}):** ' + ', '.join('`' + s + '`' for s in sky[:30]) + '…')
    o.append('')
    return o


def main():
    o = ['# Rendering layer', '',
         'Two independent render stacks coexist: `dev.sober.render` (Sober) and the '
         'GL/NanoVG code in `dusk` (Dusk).', '']
    o += ['## Sober pipelines (built in `dev/sober/render/Render3D`)', '',
          'Pipelines are constructed with `RenderPipeline.Builder` at class-init, not shipped as JSON:',
          '']
    o.append('| Pipeline field | Used for |')
    o.append('|---|---|')
    for f, why in [
        ('QUADS_PIPELINE', 'flat world/HUD quads (ESP boxes, chunk overlays, wave fill)'),
        ('DEPTH_QUADS_PIPELINE', 'quads that respect the depth buffer (world-anchored fills)'),
        ('LOGO_PIPELINE', 'brand/watermark sprites, fixed size atlases in `LOGO_SIZES`'),
        ('DECAL_PIPELINE', 'arbitrary decal textures keyed in `DECALS`, sized by `DECAL_SIZES`'),
        ('GLOW_PIPELINE / GLOW_XRAY_PIPELINE', 'glow sprites; the X-RAY variant disables depth so glow shows through walls'),
        ('TINT_PIPELINE / TINT_XRAY_PIPELINE', 'tinted overlays, same depth/no-depth split'),
    ]:
        o.append(f'| `{f}` | {why} |')
    o.append('')
    o += ['## GLSL', '',
          'All shader source is commented by the author; the headers below are harvested '
          'straight from the files.', '']
    o += glsl_section(os.path.join(J, 'assets/sober/shaders'), 'Sober core shaders (`assets/sober/shaders`)')
    o += glsl_section(os.path.join(J, 'assets/soberair/shaders'), 'Atmosphere shaders (`assets/soberair/shaders`)')
    o += glsl_section(os.path.join(J, 'assets/sobercord/shaders'), 'Cord shaders (`assets/sobercord/shaders`)')
    o += assets()
    open(os.path.join(D, '04-RENDER.md'), 'w').write('\n'.join(o) + '\n')
    print('wrote docs/04-RENDER.md', len(o), 'lines')


if __name__ == '__main__':
    main()
