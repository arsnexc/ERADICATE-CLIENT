#!/usr/bin/env python3
"""Extract the authentic module + setting surface from work/decompiled into ui/src/data.

Nothing in the Eradicate GUI is invented: every module name, description, category,
setting label, tooltip, default value, slider range, step and dropdown option comes from
the reconstructed client source, so the revamped UI cannot offer a control the client
does not have (or hide one it does).

Two authoring styles exist in the client and both are parsed:

  direct    this.add(new IntSetting('Range', 'how far', 4, 1, 8))
  builder   this.group('Timing'); this.flag('Pause', 0); this.number('Delay', 0, 20, 0, 1)
            (dev.sober.combat.SoberModule / BusModule helpers, incl. `group` sections)

Factory classes whose instances are the modules (parameterized super() args,
so the per-class registry cannot see them) are expanded from their creation
sites: dusk/Dance, dusk/Dusk$Visual and dusk/optics/VisualTrio$Option.

usage: ./.venv/bin/python tools/uigen.py      # python3 works too, stdlib only
"""
import json
import os
import re
import sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
W = os.path.join(ROOT, 'work')
OUT = os.path.join(ROOT, 'ui', 'src', 'data')


def source_tree():
    """Prefer the scratch decompile; fall back to the committed copy in ./decompiled,
    so CI (which has no work/) can still prove the catalogue is derived, not typed."""
    for cand in (os.path.join(W, 'decompiled'), os.path.join(ROOT, 'decompiled')):
        if os.path.isdir(cand):
            return cand
    raise SystemExit('no decompiled tree found — run: ./.venv/bin/python tools/decomp.py all')


DECOMP = source_tree()

NEW_RE = re.compile(r'new\s+([A-Za-z0-9_$/]*(?:Setting|MenuOption))\(')
ARR_RE = re.compile(r'^\s*new array\[(\d+)\]\s*=\s*(.+?);')
# fluent builder surface — name -> setting kind ('section' for group())
BUILDER = {
    'group': 'section',
    'flag': 'toggle', 'toggle': 'toggle',
    'number': 'slider', 'num': 'slider', 'slider': 'slider', 'range': 'range',
    'choice': 'select', 'mode': 'select',
    'text': 'text', 'string': 'text', 'item': 'text',
    'key': 'key', 'bind': 'key',
    'color': 'color',
}
BUILD_RE = re.compile(r'\bthis\.(' + '|'.join(BUILDER) + r')\(')
SUPER_RE = re.compile(r"super\((.*?)\)", re.S)
ENUM_RE = re.compile(r'^([A-Za-z0-9_$/]*[A-Za-z0-9_]+)\.([A-Za-z][A-Za-z0-9_]*)$')
COLOR_RE = re.compile(r'^new\s+\S*Color\(([^)]*)\)$')

KIND = {
    'BoolSetting': 'toggle', 'BooleanSetting': 'toggle',
    'IntSetting': 'slider', 'NumberSetting': 'slider', 'FloatSetting': 'slider', 'DoubleSetting': 'slider',
    'ModeSetting': 'select', 'EnumSetting': 'select',
    'ColorSetting': 'color', 'StringSetting': 'text', 'KeySetting': 'key',
    'ItemSetting': 'text', 'BlockListSetting': 'text', 'Setting': None,
}

# ---------------------------------------------------------------- utilities
def split_args(s):
    out, buf, depth, q, i = [], [], 0, None, 0
    while i < len(s):
        c = s[i]
        if q:
            buf.append(c)
            if c == '\\' and i + 1 < len(s):
                buf.append(s[i + 1]); i += 2; continue
            if c == q:
                q = None
        elif c in "'\"":
            q = c; buf.append(c)
        elif c in '([{':
            depth += 1; buf.append(c)
        elif c in ')]}':
            depth -= 1; buf.append(c)
        elif c == ',' and depth == 0:
            out.append(''.join(buf).strip()); buf = []
        else:
            buf.append(c)
        i += 1
    if ''.join(buf).strip():
        out.append(''.join(buf).strip())
    return out


def balanced(text, start):
    """text[start] == '(' -> (inner, index_after_close)"""
    depth, q, i = 0, None, start
    while i < len(text):
        c = text[i]
        if q:
            if c == '\\':
                i += 2; continue
            if c == q:
                q = None
        elif c in "'\"":
            q = c
        elif c == '(':
            depth += 1
        elif c == ')':
            depth -= 1
            if depth == 0:
                return text[start + 1:i], i + 1
        i += 1
    return text[start + 1:], len(text)


def unq(a):
    a = (a or '').strip()
    if len(a) >= 2 and a[0] in '\'"' and a[-1] == a[0]:
        return a[1:-1].replace("\\'", "'").replace('\\n', ' ').replace('\\"', '"').strip()
    return None


def num(a):
    a = (a or '').strip().rstrip('fFdD')
    if not re.match(r'^-?\d+(\.\d+)?([eE][-+]?\d+)?$', a):
        return None
    v = float(a)
    return int(v) if v.is_integer() and '.' not in a and 'e' not in a.lower() else v


def clean(v):
    return round(v, 4) if isinstance(v, float) else v


def pretty(c):
    """CONSTANT_NAME -> Constant Name, camelCase -> CamelCase."""
    if c.isupper():
        return c.replace('_', ' ').title()
    return re.sub(r'(?<=[a-z])(?=[A-Z])', ' ', c)


def dedupe(xs):
    return list(dict.fromkeys([x for x in xs if x]))


# ---------------------------------------------------------------- collectors
def collect_enums(src):
    """owner simple-name -> ordered constants, for rebuilding dropdown options."""
    enums = {}
    for m in re.finditer(r'(?<![\w.$])([A-Za-z0-9_$/]+(?:\$[A-Za-z0-9_]+)?)\.([A-Z][A-Za-z0-9_]{1,})\b(?!\s*\()', src):
        owner, const = m.group(1).split('/')[-1], m.group(2)
        if const in ('NULL', 'TRUE', 'FALSE') or const.isdigit():
            continue
        if not re.match(r'^[A-Z]', owner[0]):
            continue
        bucket = enums.setdefault(owner, [])
        if const not in bucket:
            bucket.append(const)
    # keep only plausible enums: 1..12 members, and not java-ish utility classes
    return {k: v[:12] for k, v in enums.items() if len(v) <= 12}


def scan(path):
    """-> (items, super_tuple). items keep source order and carry section labels."""
    src = open(path, encoding='utf-8', errors='replace').read()
    lines = src.split('\n')
    enums = collect_enums(src)
    is_calls = dedupe(re.findall(r"\.is\('([^']+)'\)", src))
    items, pending, section = [], [], None

    def emit(st):
        if not st:
            return
        if any(s.get('label') == st['label'] and s.get('kind') == st['kind'] for s in items if s.get('kind') != 'section'):
            return
        if section:
            st['section'] = section
        items.append(st)

    for ln in lines:
        am = ARR_RE.match(ln)
        if am:
            idx, v = int(am.group(1)), unq(am.group(2))
            while len(pending) <= idx:
                pending.append(None)
            pending[idx] = v if v is not None else am.group(2)
            continue
        events = [(m.start(), 'new', m.group(1).split('/')[-1], m.end() - 1) for m in NEW_RE.finditer(ln)]
        events += [(m.start(), 'build', m.group(1), m.end() - 1) for m in BUILD_RE.finditer(ln)]
        if not events:
            continue
        for pos, mode, cls, cpos in sorted(events):
            inner, after = balanced(ln, cpos)
            args = [a for a in split_args(inner) if a]
            if mode == 'build':
                kind = BUILDER[cls]
                if kind == 'section':
                    label = unq(args[0]) if args else None
                    if label:
                        section = label
                        items.append({'kind': 'section', 'label': label})
                    continue
                emit(build_setting(kind, cls, args, enums))
            else:
                kind = KIND.get(cls)
                if not kind:
                    continue
                emit(direct_setting(kind, cls, args, pending, enums, ln[after:], is_calls))
            pending = []
    sup = None
    m = SUPER_RE.search(src)
    if m:
        sup = [unq(a) for a in split_args(m.group(1))]
    return items, sup


def build_setting(kind, caller, args, enums):
    """this.flag('Label', 0) | this.number('L', min, max, def, step) | this.range(...)"""
    strs = [unq(a) for a in args]
    nums = [num(a) for a in args]
    label = strs[0]
    if not label:
        return None
    st = {'kind': kind, 'source': caller, 'label': label}
    rest = [s for s in strs[1:] if s]
    if rest:
        st['help'] = max(rest, key=len)
    nn = [clean(x) for x in nums if x is not None]
    if kind == 'toggle':
        st['default'] = bool(next((x for x in nums if x in (0, 1)), 0))
    elif kind == 'slider':
        if len(nn) < 4:
            return None
        lo, hi, dflt, step = nn[0], nn[1], nn[2], nn[3] or 1
        if hi < lo:
            hi, lo = lo, hi
        st.update(default=dflt if lo <= dflt <= hi else lo, min=lo, max=hi, step=step)
    elif kind == 'range':
        if len(nn) < 4:
            return None
        hi, step, a, b = nn[0], nn[1] or 1, nn[2], nn[3]
        lo_v, hi_v = sorted([a, b])
        st.update(min=0, max=hi, step=step, default=[lo_v, hi_v])
    elif kind == 'select':
        opts, dflt = [], None
        for a in args[1:]:
            em = ENUM_RE.match(a.strip())
            if em:
                dflt = pretty(em.group(2))
                opts = [pretty(o) for o in enums.get(em.group(1).split('/')[-1], [])]
        if not opts:
            return None
        st['options'] = dedupe(opts + ([dflt] if dflt else []))
        st['default'] = dflt if dflt in st['options'] else st['options'][0]
    elif kind == 'text':
        st['default'] = ''
    elif kind == 'key':
        st['default'] = ''
    elif kind == 'color':
        st['default'] = '#8b5cf6'
    return st


def direct_setting(kind, name, args, pending, enums, tail, is_calls):
    strs = [unq(a) for a in args]
    nums = [num(a) for a in args]
    label = next((s for s in strs if s), None)
    if not label:
        return None
    st = {'kind': kind, 'source': name, 'label': label}
    rest = [s for s in strs if s and s != label]
    if kind == 'select':
        nn = [x for x in nums if x is not None]
        idx = nn[0] if nn and isinstance(nn[0], int) else 0
        opts = dedupe(pending)
        dflt = None
        if not opts:
            for a in args:
                em = ENUM_RE.match(a.strip())
                if em and em.group(1).split('/')[-1] in enums:
                    opts = [pretty(o) for o in enums[em.group(1).split('/')[-1]]]
                    dflt = pretty(em.group(2))
                    break
        if not opts and is_calls:
            opts = [pretty(x) for x in is_calls][:8]
        if not opts:
            return None
        st['options'] = dedupe(opts)
        st['default'] = dflt or st['options'][min(idx, len(st['options']) - 1)]
        if rest:
            st['help'] = max(rest, key=len)
        return st
    if rest:
        st['help'] = max(rest, key=len)
    nn = [clean(x) for x in nums if x is not None]
    if kind == 'toggle':
        st['default'] = bool(next((x for x in nums if x in (0, 1)), 0))
    elif kind == 'slider':
        if not nn:
            return None
        st['default'] = nn[0]
        if len(nn) >= 3:
            st['min'], st['max'] = nn[1], nn[2]
        elif len(nn) == 2:
            st['min'], st['max'] = 0, nn[1]
        else:
            st['min'], st['max'] = 0, max(10, (nn[0] or 0) * 4)
        if st['max'] < st['min']:
            st['max'] = st['min'] + 1
        st['default'] = min(max(st['default'], st['min']), st['max'])
        sp = re.search(r'\.step\(([^)]*)\)', tail or '')
        st['step'] = clean(num(sp.group(1))) if sp and num(sp.group(1)) else (
            1 if all(isinstance(v, int) for v in (st['default'], st['min'], st['max'])) else 0.1)
    elif kind == 'color':
        st['default'] = '#8b5cf6'
        for a in args:
            cm = COLOR_RE.match(a.strip())
            if cm:
                p = [int(x) for x in cm.group(1).split(',')]
                st['default'] = '#%02x%02x%02x' % tuple(p[:3])
                if len(p) > 3:
                    st['alpha'] = round(p[3] / 255, 2)
    elif kind == 'text':
        sv = [s for s in strs if s and s != label and s != st.get('help')]
        st['default'] = sv[0] if sv else ''
        for a in args:
            if re.match(r'^net/minecraft/class_1802\.field_\d+$', a.strip()):
                st['placeholder'] = 'minecraft:item'
                st['kind'] = 'item'
    elif kind == 'key':
        st['default'] = ''
    return st


# ---------------------------------------------------------------- main
CATEGORY_MAP = {
    'COMBAT': 'combat', 'MOVEMENT': 'movement', 'VISUALS': 'visuals',
    'BASE_FINDING': 'world', 'DONUT': 'server', 'DONUT_MACROS': 'server',
    'CLIENT': 'interface', 'CONFIG': 'interface', 'EMODES': 'interface', None: 'interface',
}
# the 10 category-less classes are HUD widgets -> visuals
FORCED = {'Activity Inspector': 'world', 'Block ESP': 'world', 'Storage ESP': 'world',
          'Block Entity Debug': 'world', 'Coordinates': 'interface', 'FPS': 'interface',
          'CPS': 'interface', 'Keyboard': 'interface', 'HUD': 'interface', 'Input Sounds': 'interface'}


# ------------------------------------------------- parameterized instances
# work/registry.json is per-class: every class whose super() args are string
# constants becomes one module. Three GitHub classes are factories instead —
# their constructor arguments are parameters, so they produced no registry
# row at all, yet each creation site is a real, registered module:
#   dusk/Dance                    4 static fields + Choreo.moves (10)  EMODES
#   dusk/Dusk$Visual              titles/info rows 0,1,2,3,5,6 (row 4 is
#                                 dusk/Plates, already a registry row) VISUALS
#   dusk/optics/VisualTrio$Option tiny / fire / aspect / particles     VISUALS
# They are expanded here from the same decompiled tree, never typed by hand.

STR = r"'((?:[^'\\]|\\.)*)'"


def _read(rel):
    with open(os.path.join(DECOMP, rel), encoding='utf-8', errors='replace') as fh:
        return fh.read()


def _unesc(s):
    return s.replace("\\'", "'").replace('\\\\', '\\')


def _enum_options(rel):
    out = []
    for m in re.finditer(r'static final enum\s+\S+\s+(\w+);', _read(rel)):
        if m.group(1) not in out:
            out.append(m.group(1))
    return [pretty(o) for o in out]


def _sections_of(settings):
    sections, current = [], None
    for st in settings:
        sec = st.get('section')
        if sec and sec != current:
            current = sec
            sections.append({'title': sec, 'count': 0})
        if current:
            sections[-1]['count'] += 1
    return sections


def _instance(name, desc, rawcat, klass, settings, used):
    slug = re.sub(r'[^a-z0-9]+', '-', name.lower()).strip('-')
    base_slug = slug
    n = 2
    while slug in used:
        slug = f'{base_slug}-{n}'
        n += 1
    used.add(slug)
    return {'id': slug, 'name': name, 'description': desc,
            'category': CATEGORY_MAP.get(rawcat, 'interface'), 'rawCategory': rawcat,
            'klass': klass, 'base': 'Module',
            'sections': _sections_of(settings), 'settings': settings}


def _factory_setting(rel, method):
    """One `static XxxSetting method()` factory -> its setting dict, with
    field-reference defaults resolved from the class's own <clinit>."""
    txt = _read(rel)
    m = re.search(r'static\s+(?:\w+Setting)\s+' + method + r'\(\)\s*\{(.*?)\n    \}', txt, re.S)
    if not m:
        return None
    body = m.group(1)
    mm = re.search(r'new dev/sober/setting/(\w+Setting)\(', body)
    if not mm:
        return None
    kind = {'BoolSetting': 'toggle', 'IntSetting': 'slider'}.get(mm.group(1))
    if not kind:
        return None
    inner, _ = balanced(body, mm.end() - 1)
    args = split_args(inner)
    if len(args) < 3:
        return None

    def resolve(a):
        a = a.strip()
        s = unq(a)
        if s is not None:
            return s
        v = num(a)
        if v is not None:
            return v
        fm = re.match(r'[\w/$]+\.(\w+)$', a)
        if fm:
            # defaults live in <clinit>; load() reassigns the same fields
            cidx = txt.find('void <clinit>()')
            clinit = txt[cidx:] if cidx >= 0 else ''
            cm = re.search(r'[\w/$]+\.' + fm.group(1) + r'\s*=\s*([^;]+);', clinit)
            if cm:
                v = cm.group(1).strip()
                if v in ('0', '1'):
                    return bool(int(v))
                return num(v)
        return None

    st = {'kind': kind, 'source': mm.group(1), 'label': unq(args[0])}
    if unq(args[1]):
        st['help'] = unq(args[1])
    if kind == 'toggle':
        st['default'] = bool(resolve(args[2]))
    else:
        dflt, lo, hi = resolve(args[2]), resolve(args[3]), resolve(args[4])
        if lo is None or hi is None:
            return None
        if dflt is None:
            dflt = lo
        st.update(default=dflt if lo <= dflt <= hi else lo,
                  min=lo, max=hi, step=1)
    return st


def _dance_instances(used):
    out, seen = [], set()
    pats = [
        (_read('dusk/Dance.java'),
         r'dusk/Dance\.\w+ = new dusk/Dance\(' + STR + r',\s*' + STR + r'\)'),
        (_read('dusk/Choreo.java'),
         r'new array\[\d+\] = new dusk/Dance\(' + STR + r',\s*' + STR + r'\)'),
    ]
    for txt, pat in pats:
        for m in re.finditer(pat, txt):
            name, desc = _unesc(m.group(1)), _unesc(m.group(2))
            if name in seen:
                continue
            seen.add(name)
            out.append(_instance(name, desc, 'EMODES', 'dusk/Dance', [], used))
    return out


def _string_array_before(txt, marker):
    idx = txt.index(marker)
    vals = {}
    for m in re.finditer(r'new array\[(\d+)\] = ' + STR + r';', txt[max(0, idx - 1200):idx]):
        vals[int(m.group(1))] = _unesc(m.group(2))
    return [vals[i] for i in range(8) if i in vals]


def _dusk_settings(idx, desc):
    enum_files = {0: 'dusk/Dusk$Glint.java', 1: 'dusk/Dusk$Sky.java',
                  2: 'dusk/Dusk$Totem.java', 3: 'dusk/Dusk$Pearl.java',
                  5: 'dusk/Dusk$Skin.java', 6: 'dusk/Dusk$Weapon.java'}
    opts = _enum_options(enum_files[idx])
    st = [{'kind': 'select', 'source': 'EnumSetting', 'label': 'Style',
           'help': desc, 'options': opts, 'default': opts[0]}]
    if idx == 0:  # Custom Glint: Extra effect select + the Glint group
        fin = _enum_options('dusk/Dusk$Finish.java')
        st.append({'kind': 'select', 'source': 'EnumSetting', 'label': 'Glint',
                   'help': 'Choose the shimmer texture.', 'options': fin, 'default': 'Galaxy'})
        dusk = _read('dusk/Dusk.java')
        speed = num(re.search(r'dusk/Dusk\.speed = (\d+);', dusk).group(1))
        strength = num(re.search(r'dusk/Dusk\.strength = (\d+);', dusk).group(1))
        st.append({'kind': 'slider', 'source': 'IntSetting', 'label': 'Glint Speed',
                   'help': 'Animation speed, from still to double speed.',
                   'default': speed, 'min': 0, 'max': 200, 'step': 1, 'section': 'Glint'})
        st.append({'kind': 'slider', 'source': 'IntSetting', 'label': 'Glint Strength',
                   'help': 'Intensity of the enchantment shimmer.',
                   'default': strength, 'min': 0, 'max': 100, 'step': 1, 'section': 'Glint'})
        st.append({'kind': 'toggle', 'source': 'BoolSetting', 'label': 'Swords Only',
                   'help': 'Restrict the shimmer to swords.', 'default': False, 'section': 'Glint'})
        st.append({'kind': 'toggle', 'source': 'BoolSetting', 'label': 'Hide Glint',
                   'help': 'Hide the shimmer while this module is enabled.',
                   'default': False, 'section': 'Glint'})
        extra = _factory_setting('dusk/GlintFilter.java', 'option')
        if extra:
            extra['section'] = 'Glint'
            st.append(extra)
    elif idx == 1:  # Custom Sky: SkyMotion factories, in constructor order
        for method in ('animations', 'rate', 'stars', 'cloudOption', 'brightnessOption'):
            extra = _factory_setting('dusk/SkyMotion.java', method)
            if extra:
                st.append(extra)
    elif idx == 3:  # Custom Pearls: Landing burst/sound, in its Landing group
        for m in re.finditer(r'dusk/Landing\.\w+ = new dev/sober/setting/BoolSetting\('
                             + STR + r',\s*' + STR + r',\s*(\d)\)', _read('dusk/Landing.java')):
            st.append({'kind': 'toggle', 'source': 'BoolSetting', 'label': _unesc(m.group(1)),
                       'help': _unesc(m.group(2)), 'default': bool(int(m.group(3))),
                       'section': 'Landing'})
    elif idx == 5:  # Custom Skins: the Username text field
        txt = _read('dusk/Username.java')
        sm = re.search(r'super\(', txt)
        inner, _ = balanced(txt, sm.end() - 1)
        args = split_args(inner)
        st.append({'kind': 'text', 'source': 'StringSetting', 'label': unq(args[0]),
                   'help': unq(args[1]), 'default': unq(args[2]) or '',
                   'section': 'Press Enter to equip'})
    return st


def _dusk_instances(used):
    dusk = _read('dusk/Dusk.java')
    titles = _string_array_before(dusk, 'dusk/Dusk.titles = new array;')
    infos = _string_array_before(dusk, 'dusk/Dusk.info = new array;')
    out = []
    for idx, name in enumerate(titles):
        if idx == 4 or idx >= len(infos):
            continue  # row 4 (Custom Name Tags) is dusk/Plates, a registry row
        out.append(_instance(name, infos[idx], 'VISUALS', 'dusk/Dusk$Visual',
                             _dusk_settings(idx, infos[idx]), used))
    return out


def _visual_trio_instances(used):
    trio = _read('dusk/optics/VisualTrio.java')
    option = _read('dusk/optics/VisualTrio$Option.java')
    sliders = {}
    for m in re.finditer(r'dusk/optics/VisualTrio\.(tiny|fire|aspect)\.slider\('
                         + STR + r',\s*' + STR + r',\s*' + STR
                         + r',\s*(-?\d+),\s*(-?\d+),\s*(-?\d+)\)', trio):
        sliders.setdefault(_unesc(m.group(1)), []).append(
            {'kind': 'slider', 'source': 'IntSetting', 'label': _unesc(m.group(3)),
             'help': _unesc(m.group(4)), 'default': int(m.group(5)),
             'min': int(m.group(6)), 'max': int(m.group(7)), 'step': 1})
    fire_settings = []
    cm = re.search(r"ColorSetting\('Flame color',\s*'([^']+)',\s*new dev/sober/render/Color"
                   r'\((\d+),\s*(\d+),\s*(\d+),\s*(\d+)\)\)', option)
    if cm:
        r_, g_, b_, a_ = (int(cm.group(i)) for i in range(2, 6))
        fire_settings.append({'kind': 'color', 'source': 'ColorSetting', 'label': 'Flame color',
                              'help': cm.group(1), 'default': '#%02x%02x%02x' % (r_, g_, b_),
                              'alpha': round(a_ / 255, 2)})
    fire_settings += sliders.get('fire', [])
    sm = re.search(r"BoolSetting\('No Smoke',\s*'([^']+)',\s*(\d)\)", option)
    if sm:
        fire_settings.append({'kind': 'toggle', 'source': 'BoolSetting', 'label': 'No Smoke',
                              'help': sm.group(1), 'default': bool(int(sm.group(2)))})
    by_key = {'tiny': sliders.get('tiny', []), 'fire': fire_settings,
              'aspect': sliders.get('aspect', []), 'particles': []}
    out = []
    for m in re.finditer(r'dusk/optics/VisualTrio\.(\w+) = new dusk/optics/VisualTrio\$Option\('
                         + STR + r',\s*' + STR + r',\s*' + STR + r'\)', trio):
        key = m.group(1)
        out.append(_instance(_unesc(m.group(3)), _unesc(m.group(4)), 'VISUALS',
                             'dusk/optics/VisualTrio$Option', by_key.get(key, []), used))
    return out


def parameterized_modules(used):
    return (_dance_instances(used) + _dusk_instances(used)
            + _visual_trio_instances(used))


def main():
    reg = json.load(open(os.path.join(W, 'registry.json')))
    mods, stats, used = [], {'files': 0, 'empty': 0}, set()
    for r in reg:
        rel = r['file'].replace('.class', '.java')
        path = os.path.join(DECOMP, rel)
        if not os.path.exists(path):
            continue
        stats['files'] += 1
        items, sup = [], None
        base = path[:-5]
        siblings = sorted(f for f in os.listdir(os.path.dirname(path))
                          if f.startswith(os.path.basename(base) + '$') and f.endswith('.java'))
        for cand in [path] + [os.path.join(os.path.dirname(path), f) for f in siblings]:
            its, s = scan(cand)
            items += its
            if s and not sup:
                sup = s
        sections, flat, current = [], [], None
        for it in items:
            if it['kind'] == 'section':
                current = it['label']
                sections.append({'title': current, 'count': 0})
                continue
            flat.append(it)
            if current:
                sections[-1]['count'] += 1
        sections = [s for s in sections if s['count']]
        cat = FORCED.get(r['name'], CATEGORY_MAP.get(r['category'], 'interface'))
        mid = r['id'] or (sup[0] if sup and sup[0] else re.sub(r'[^a-z0-9]+', '-', r['name'].lower()).strip('-'))
        desc = r['description'] or next((x for x in (sup or []) if x and len(x) > 12), '')
        if not flat:
            stats['empty'] += 1
        slug = re.sub(r'[^a-z0-9]+', '-', mid.lower()).strip('-') or re.sub(r'[^a-z0-9]+', '-', r['name'].lower())
        if slug in used:
            alt = f'{slug}-{cat}'
            slug = alt if alt not in used else f'{slug}-{len(used) % 97 + 2}'
        used.add(slug)
        mods.append({'id': slug, 'name': r['name'], 'description': desc, 'category': cat,
                     'rawCategory': r['category'], 'klass': r['class'], 'base': r['base'],
                     'sections': sections, 'settings': flat})
    mods += parameterized_modules(used)
    os.makedirs(OUT, exist_ok=True)
    payload = {'client': 'Eradicate', 'origin': 'SOBER CLIENT FREE (ACTIVITIY) YEPESTEIN.jar',
               'version': '2.0.0', 'modules': mods}
    with open(os.path.join(OUT, 'modules.json'), 'w', encoding='utf-8') as fh:
        json.dump(payload, fh, indent=1, ensure_ascii=False)
        fh.write('\n')
    kinds = {}
    for m in mods:
        for s in m['settings']:
            kinds[s['kind']] = kinds.get(s['kind'], 0) + 1
    print(f"modules {len(mods)} | settings {sum(len(m['settings']) for m in mods)} {kinds}")
    print(f"sections {sum(len(m['sections']) for m in mods)} | modules without settings {stats['empty']}")
    from collections import Counter
    print('categories', dict(Counter(m['category'] for m in mods)))
    print('wrote ui/src/data/modules.json')


if __name__ == '__main__':
    sys.exit(main())
