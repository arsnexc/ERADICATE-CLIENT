#!/usr/bin/env python3
"""Generate docs/01-MODULES.md: one section per module, reconstructed from
work/registry.json + work/settings.json + work/mixins.json + the decompiled tree.
"""
import json
import os
import re
import sys
from collections import defaultdict

HERE = os.path.dirname(os.path.abspath(__file__))
W = os.path.join(HERE, '..', 'work')
D = os.path.join(HERE, '..', 'docs')

reg = json.load(open(os.path.join(W, 'registry.json')))
sets = json.load(open(os.path.join(W, 'settings.json')))
mix = json.load(open(os.path.join(W, 'mixins.json')))

CAT_ORDER = ['COMBAT', 'MOVEMENT', 'BASE_FINDING', 'DONUT', 'DONUT_MACROS', 'VISUALS',
             'CLIENT', 'CONFIG', 'EMODES', 'PLAYER', 'PACKS', 'None']

# ------------------------------------------------------------------ settings
TYPENAME = {
    'BoolSetting': 'bool', 'BooleanSetting': 'bool',
    'IntSetting': 'int', 'NumberSetting': 'float',
    'EnumSetting': 'enum', 'ModeSetting': 'mode',
    'StringSetting': 'text', 'ColorSetting': 'color',
    'KeySetting': 'keybind', 'ItemSetting': 'item',
    'BlockListSetting': 'block list', 'LiteSetting': 'lite',
}


def fmt(x):
    if isinstance(x, float):
        return ('%g' % round(x, 6))
    return str(x)


def setting_rows(cls):
    out = []
    for c in sets.get(cls, []):
        t = c['type']
        if t in ('MenuOptions$HoverStyle', 'MenuOptions$Style', 'Wave$Option',
                 'VisualTrio$Option', 'ClientWidgets$Style', 'CordFinder$PathStyle',
                 'Plates$Style', 'ItemGlow$Style', 'SoberModule$NumberOption',
                 'SoberModule$RangeOption', 'Setting', 'LiteSetting'):
            continue
        strs = [v for k, v in c['args'] if k == 'str']
        nums = [v for k, v in c['args'] if k == 'num']
        enums = [v.split('.')[-1] for k, v in c['args'] if k == 'enum']
        label = strs[0] if strs else (enums[0] if enums else '?')
        rest = list(strs[1:]) if strs else []
        desc = ''
        for i, x in enumerate(rest):
            if isinstance(x, str) and len(x) > 18 and x.count(' ') >= 2:
                desc = x
                del rest[i]
                break
        choices = rest
        rng = ''
        ns = [n for n in nums if isinstance(n, (int, float))]
        isbool = t in ('BoolSetting', 'BooleanSetting')
        if ns:
            d0 = ns[0]
            on = 'on' if d0 else 'off'
            if isbool:
                rng = f'**{on}**'
            elif len(ns) >= 3:
                rng = f'{fmt(d0)}  ({fmt(ns[1])}–{fmt(ns[2])})'
            elif len(ns) == 2:
                rng = f'{fmt(d0)}  (max {fmt(ns[1])})'
            else:
                rng = fmt(d0)
        if choices:
            ch = [str(c) for c in choices if str(c) != str(label)]
            if ch:
                rng = (rng + '  ·  ' if rng else '') + ' / '.join(ch[:9])
        if isbool and not rng:
            rng = '—'
        out.append((TYPENAME.get(t, t.lower().replace('setting', '')), label, desc, rng))
    seen, ded = set(), []
    for r in out:
        k = (r[0], r[1])
        if k in seen:
            continue
        seen.add(k)
        ded.append(r)
    return ded


# -------------------------------------------------------------------- mixins
bytarget = defaultdict(list)
for m in mix:
    for t in m['targets']:
        bytarget[t.split('/')[-1]].append(m)

CLS_NAME = {  # roles the JAR itself documents via readable mixin/accessor names
    'class_310': 'MinecraftClient', 'class_329': 'InGameHud', 'class_312': 'Mouse',
    'class_309': 'Keyboard', 'class_743': 'KeyboardInput', 'class_746': 'ClientPlayerEntity',
    'class_757': 'GameRenderer', 'class_636': 'ClientPlayerInteractionManager',
    'class_638': 'ClientWorld', 'class_634': 'ClientPlayNetworkHandler',
    'class_1297': 'Entity', 'class_1309': 'LivingEntity', 'class_1308': 'MobEntity',
    'class_2960': 'Identifier', 'class_243': 'Vec3d', 'class_2338': 'BlockPos',
    'class_1799': 'ItemStack', 'class_332': 'DrawContext', 'class_2680': 'BlockState',
    'class_1661': 'PlayerInventory', 'class_315': 'GameOptions', 'class_1802': 'Items',
    'class_2561': 'Text', 'class_4184': 'Camera', 'class_4597': 'Camera',
    'class_4970': 'Block', 'class_2794': 'ChunkGenerator', 'class_3558': 'ChunkLightProvider',
    'class_3556': 'ChunkToNibbleArrayMap', 'class_3560': 'LightStorage',
    'class_11473': 'DialogScreen', 'class_355': 'PlayerListHud',
    'class_5223': 'TextRenderer', 'class_465': 'Screen', 'class_1835': 'TridentItem',
    'class_5329': 'FluidRenderer', 'class_5635': 'PowderSnowBlock',
    'class_9779$class_9781': 'Timer/similar', 'class_2824': 'click-input/similar',
    'class_1657': 'attack/reach hook', 'class_10255': 'BoatEntity',
    'class_922': 'Item/BlockModelHooks', 'class_1007': 'HeldItemRender/similar',
}


def label(t):
    iid = t.split('/')[-1]
    n = CLS_NAME.get(iid)
    return f'`{iid}`' + (f' ({n})' if n else '')


def mixins_for(cls):
    simple = cls.split('/')[-1]
    hits = [m for m in mix if m['class'].startswith(cls.rsplit('/', 1)[0]) and simple in m['class']]
    return hits


# --------------------------------------------------------------------- body
def key_facts(cls):
    p = os.path.join(W, 'decompiled', cls + '.java')
    if not os.path.exists(p):
        return None
    src = open(p).read()
    lines = src.count('\n')
    ms = re.findall(r'^\s{4}(?:(?:private|protected|public|static|final|synchronized|abstract|native)\s+)*'
                    r'[\w$.\[\]<>,]+\s+(\w+)\(', src, re.M)
    calls = sorted(set(re.findall(r'net/minecraft/(class_\d+)', src)))
    subs = sorted(set(re.findall(r'/sober/(\w+)', src)))
    evs = sorted(set(re.findall(r'dev/sober/event/impl/(\w+)', src)))
    conns = sorted(set(re.findall(r'(class_\d+\.\w+)', src)))
    skip = {'if', 'for', 'while', 'return', 'new', 'super', 'this', 'switch', 'catch'}
    return {'methods': [m for m in ms if m not in skip and not m.startswith('lambda')],
            'mc': calls, 'sober': subs, 'events': evs, 'lines': lines}


def main():
    os.makedirs(D, exist_ok=True)
    by_cat = defaultdict(list)
    for r in reg:
        by_cat[str(r['category'])].append(r)
    out = []
    out.append('# Module registry — every module in the client\n')
    out.append('Auto-reconstructed from bytecode: `tools/registry.py` simulates the '
               'operand stack of every\n`Module` subclass constructor to recover the exact '
               '`super(id, name, description, category)`\narguments, and `tools/settings.py` '
               'does the same for every `*Setting` constructor.\n')
    tot = len(reg)
    out.append(f'**{tot} module classes recovered.**\n')
    out.append('| Category | Count |')
    out.append('|---|---|')
    for c in CAT_ORDER:
        if c in by_cat:
            out.append(f'| {c} | {len(by_cat[c])} |')
    out.append('')
    for c in CAT_ORDER:
        if c not in by_cat:
            continue
        out.append(f'\n---\n\n## Category: `{c}`  ({len(by_cat[c])} modules)\n')
        for r in sorted(by_cat[c], key=lambda x: x['class']):
            cls = r['class']
            info = key_facts(cls)
            sr = setting_rows(cls)
            out.append(f'\n### {r["name"] or cls.split("/")[-1]}\n')
            out.append('| | |')
            out.append('|---|---|')
            out.append(f'| Class | `{cls}` |')
            if r.get('id'):
                out.append(f'| Module id | `{r["id"]}` |')
            out.append(f'| Extends | `{r["base"]}` |')
            if r.get('description'):
                out.append(f'| Description | {r["description"]} |')
            out.append(f'| Settings | {len(sr)} |')
            if info and isinstance(info, dict):
                out.append(f'| Methods | {len(info["methods"])} · '
                           f'{info["lines"]} lines of bytecode |')
                if info.get('events'):
                    out.append(f'| Events | {", ".join("`"+e+"`" for e in info["events"])} |')
                if info.get('mc'):
                    out.append(f'| Minecraft hooks | {", ".join("`"+m+"`" for m in info["mc"][:10])} |')
                mm = [m for m in mix if m['class'].startswith(cls) or
                      m['class'] == cls.replace('$', '/')]
                if mm:
                    out.append(f'| Mixins | {", ".join("`"+x["class"].split("/")[-1]+"`" for x in mm[:8])} |')
            if sr:
                out.append('')
                out.append('| Setting | Type | Default / range | Notes |')
                out.append('|---|---|---|---|')
                for t, lab, desc, rng in sr:
                    rng = rng.replace('|', '/')
                    out.append(f'| {lab} | {t} | {rng.replace(chr(124), "/")} | {desc} |')
            if info and info.get('methods'):
                out.append('')
                out.append(f'Methods: ' + ', '.join(
                    f'`{m}`' for m in sorted(set(info['methods']))[:28]))
            out.append('')
    open(os.path.join(D, '01-MODULES.md'), 'w').write('\n'.join(out) + '\n')
    print('wrote docs/01-MODULES.md',
          len('\n'.join(out).split('\n')), 'lines', tot, 'modules')


if __name__ == '__main__':
    main()
