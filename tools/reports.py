#!/usr/bin/env python3
"""Generate the data-driven docs: mixin map + full class inventory."""
import json
import os
import re
from collections import defaultdict, Counter

HERE = os.path.dirname(os.path.abspath(__file__))
W = os.path.join(HERE, '..', 'work')
D = os.path.join(HERE, '..', 'docs')
os.makedirs(D, exist_ok=True)

mix = json.load(open(os.path.join(W, 'mixins.json')))
reg = json.load(open(os.path.join(W, 'registry.json')))

CLS = {
    'class_310': 'MinecraftClient', 'class_329': 'InGameHud', 'class_312': 'Mouse',
    'class_309': 'Keyboard', 'class_743': 'KeyboardInput', 'class_746': 'ClientPlayerEntity',
    'class_757': 'GameRenderer', 'class_636': 'ClientPlayerInteractionManager',
    'class_638': 'ClientWorld', 'class_634': 'ClientPlayNetworkHandler',
    'class_1297': 'Entity', 'class_1309': 'LivingEntity', 'class_1308': 'MobEntity',
    'class_2960': 'Identifier', 'class_243': 'Vec3d', 'class_2338': 'BlockPos',
    'class_1799': 'ItemStack', 'class_332': 'DrawContext', 'class_2680': 'BlockState',
    'class_1661': 'PlayerInventory', 'class_315': 'GameOptions', 'class_1802': 'Items',
    'class_2561': 'Text', 'class_4184': 'Camera', 'class_4970': 'Block',
    'class_2794': 'ChunkGenerator', 'class_3558': 'ChunkLightProvider',
    'class_3556': 'ChunkToNibbleArrayMap', 'class_3560': 'LightStorage',
    'class_11473': 'DialogScreen', 'class_355': 'PlayerListHud', 'class_5223': 'TextRenderer',
    'class_465': 'Screen', 'class_1835': 'TridentItem', 'class_5329': 'FluidRenderer',
    'class_5635': 'PowderSnowBlock', 'class_10255': 'BoatEntity', 'class_2535': 'Connection',
    'class_630': 'PlayerListEntry', 'class_640': 'PlayerList', 'class_758': 'World',
    'class_761': 'ServerWorld', 'class_765': 'LivingEntity', 'class_1684': 'ThrownEntity',
    'class_1776': 'EnderPearlItem', 'class_1921': 'LightBlockEntity',
    'class_979': 'HeldItemRenderer', 'class_1007': 'HeldItemRenderer/similar',
    'class_922': 'ItemRenderer/similar', 'class_591': 'PlayerEntity/similar',
    'class_4603': 'GameOverlayRenderer', 'class_4618': 'ChunkRenderer/similar',
    'class_324': 'SpriteAtlasSource', 'class_702': 'ParticleManager',
    'class_773': 'EntityRenderer', 'class_898': 'EntityRenderer', 'class_897': 'PlayerEntity',
    'class_4597': 'Camera', 'class_408': 'ChatScreen', 'class_9976': 'WeatherRenderer/similar',
    'class_9975': 'SkyRenderer/similar', 'class_304': 'KeyBinding',
    'class_630': 'PlayerListEntry', 'class_636': 'ClientPlayerInteractionManager',
    'class_12247': 'ItemRenderer/similar', 'class_11228': 'GlintProgram/similar',
    'class_11246': 'GlintQueue/similar', 'class_10442': 'Items/similar',
    'class_9779$class_9781': 'Timer step', 'class_2824': 'ClickInput',
    'class_1657': 'attack/reach target',
}

ANN_DOES = {
    'Inject': 'run code at HEAD/TAIL/RETURN or an @At point',
    'Redirect': 'replace a call target',
    'ModifyArg': 'change one argument of a call',
    'ModifyArgs': 'change all arguments of a call',
    'ModifyVariable': 'rewrite a local variable',
    'ModifyConstant': 'rewrite a constant',
    'ModifyReturnValue': 'transform the returned value',
    'Accessor': 'expose a private field (getter/setter)',
    'Invoker': 'expose a private method',
    'Shadow': 'declare an existing member to reference it',
    'Overwrite': 'replace a whole method',
    'Dynamic': 'bind a renamed member',
}


def at_str(at):
    """Render a nested @At (or list of them) compactly."""
    if not at:
        return ''
    if isinstance(at, list):
        return ' @ ' + ', '.join(at_str(x)[2:] for x in at)
    if isinstance(at, dict):
        v = at
        if 'type' in v and 'values' in v:            # wrapped annotation
            v = v['values']
        val = str(v.get('value', '')).replace('Type.', '')
        tgt = v.get('target') or v.get('methodName') or ''
        shift = v.get('shift', '')
        s = f' @{(" " if val else "")}{val}'
        if tgt:
            s += f' {tgt}'
        if shift and str(shift) not in ('0', 'None'):
            s += f' shift={shift}'
        return s
    return f' @ {at}'


def name(t):
    t = t.split('/')[-1]
    return f'{t} → {CLS[t]}' if t in CLS else t


def gen_mixins():
    o = ['# Mixin injection map', '',
         f'{len(mix)} mixin classes, {sum(len(m["inject"]) for m in mix)} injector methods, '
         'declared by 12 mixin configs.', '']
    cfgs = {
        'sober-donut.mixins.json': ('dev/sober/mixin', "Sober's own Minecraft hooks: events, "
                                    'chunk/light accessors for base finding, Anubis feature mixins'),
        'sobercombat.mixins.json': ('dev/sober/combat/mix', 'Combat suite hooks'),
        'sober-player.mixins.json': ('dusk/playerhooks', 'Player tools (fire overlay, tab role)'),
        'sober-cameras.mixins.json': ('dusk/camhooks', 'Camera / freelook / input hooks'),
        'sober-wear.mixins.json': ('dusk/wearhooks', 'Cosmetics and keybind/step hooks'),
        'sober-light.mixins.json': ('dusk/lighthooks', 'Light finder + fullbright hooks'),
        'sober-wave.mixins.json': ('dusk/wavehooks', 'Shockwave module hooks'),
        'sober-air.mixins.json': ('dusk/airhooks', 'Atmosphere / weather / sky hooks'),
        'sober-optics.mixins.json': ('dusk/optics/hooks', 'Visual particle/model hooks'),
        'soberwidgets.mixins.json': ('dusk/cord/input', 'HUD widgets, clear-view, field kit signals'),
        'pearl-impact.mixins.json': ('dusk/impact', 'Ender pearl trajectory/impact visuals'),
        'dusk.mixins.json': ('dusk/mix', 'Dusk visuals: glint, sky, clouds, outfits, plates'),
    }
    bypkg = defaultdict(list)
    for m in mix:
        bypkg[m['class'].rsplit('/', 1)[0]].append(m)
    o.append('| Config | Package | Purpose | Mixins | Injectors |')
    o.append('|---|---|---|---|---|')
    for f, (pkg, why) in cfgs.items():
        n = len(bypkg.get(pkg, []))
        inj = sum(len(m['inject']) for m in bypkg.get(pkg, []))
        o.append(f'| `{f}` | `{pkg}` | {why} | {n} | {inj} |')
    o.append('')
    o.append('## Injector vocabulary used here')
    o.append('')
    seen = Counter(a['ann'] for m in mix for a in m['inject'])
    o.append('| Annotation | Count | What it does |')
    o.append('|---|---|---|')
    for k, n in seen.most_common():
        o.append(f'| `@{k}` | {n} | {ANN_DOES.get(k, "")} |')
    o.append('')
    for f, (pkg, why) in cfgs.items():
        ms = bypkg.get(pkg, [])
        if not ms:
            continue
        o.append(f'\n## `{f}` → package `{pkg}`\n')
        o.append('| Mixin | Targets | Injectors |')
        o.append('|---|---|---|')
        for m in sorted(ms, key=lambda x: x['class']):
            tg = ', '.join(name(t) for t in m['targets']) or '—'
            inj = []
            for a in m['inject']:
                mm = a.get('method') or a.get('target') or a['method']
                tgt = mm if isinstance(mm, str) else '/'.join(map(str, mm))
                ats = at_str(a.get('at'))
                extra = ''
                if a.get('callees'):
                    extra = ' callees=' + (','.join(map(str, a['callees'])) if isinstance(a['callees'], list) else str(a['callees']))
                if a.get('constants'):
                    extra += f" const={a['constants']}"
                if a.get('ordinal') not in (None, -2):
                    extra += f" ordinal={a['ordinal']}"
                inj.append(f"`@{a['ann']}` {tgt}{ats}{extra}")
            o.append(f'| `{m["class"].split("/")[-1]}` | {tg} | ' +
                     ('<br>'.join(inj) if inj else '—') + ' |')
    open(os.path.join(D, '03-MIXINS.md'), 'w').write('\n'.join(o) + '\n')
    return len(o)


def gen_inventory():
    rows = []
    for base, _, files in os.walk(os.path.join(W, 'jar')):
        for fn in files:
            if not fn.endswith('.class'):
                continue
            rel = os.path.relpath(os.path.join(base, fn), os.path.join(W, 'jar'))
            rows.append(rel.replace(os.sep, '/')[:-6])
    bypkg = defaultdict(list)
    for r in rows:
        bypkg[r.rsplit('/', 1)[0]].append(r.split('/')[-1])
    reg_by_cls = {x['class']: x for x in reg}
    roots = defaultdict(int)
    for r in rows:
        roots[r.split('/', 1)[0]] += 1
    first = sum(v for k, v in roots.items() if k in ('dev', 'dusk'))
    o = [f'# Class inventory ({first} first-party classes, {len(rows)} in JAR)', '',
         'Every class file in the JAR, grouped by package. '
         '`★` marks a class the registry recognises as a user-facing module. '
         '`dev/sober` and `dusk` are first-party; the rest are bundled.', '',
         '| tree | classes | |', '|---|---|---|']
    for k in sorted(roots, key=lambda x: -roots[x]):
        o.append(f"| `{k}` | {roots[k]} | {'**first-party**' if k in ('dev','dusk') else 'bundled LWJGL NanoVG Java bindings'} |")
    o += ['', f'**{len(rows)} classes in {len(bypkg)} packages.**']
    for p in sorted(bypkg):
        cs = sorted(bypkg[p])
        o.append(f'\n## `{p}`  ({len(cs)})')
        line = []
        for c in cs:
            full = f'{p}/{c}'
            star = '★' if full in reg_by_cls else ''
            line.append(f'`{c}`{star}')
        o.append('  ' + '  '.join(line))
    open(os.path.join(D, '11-CLASS-INVENTORY.md'), 'w').write('\n'.join(o) + '\n')
    return len(rows)


if __name__ == '__main__':
    print('mixins doc lines:', gen_mixins())
    print('inventory classes:', gen_inventory())
