#!/usr/bin/env python3
"""Definitive module registry.

Simulates the operand stack of every Module subclass constructor until the
first super() call, so the exact (id, name, description, category) arguments
are recovered instead of every constant in the method.
"""
import json
import os
import sys
from collections import defaultdict

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.join(HERE, '..', '.venv', 'lib', 'python3.11', 'site-packages'))
sys.path.insert(0, HERE)
from jawa.cf import ClassFile                                            # noqa: E402
from decomp import cn, tn, split_desc_args                               # noqa: E402
from modules import classes, loadcf                                      # noqa: E402

JAR = os.path.join(HERE, '..', 'work', 'jar')
BASES = {'dev/sober/module/Module': 'Module',
         'dev/sober/module/BusModule': 'BusModule',
         'dev/sober/combat/SoberModule': 'SoberModule',
         'dev/sober/modules/sc/ScWidget': 'ScWidget',
         'dev/sober/module/Exclusions': 'Exclusions'}


def super_args(cf, m):
    """Stack-simulate until the first invokespecial <init> of a different class."""
    if not m.code:
        return None, None
    args, ret = split_desc_args(m.descriptor.value)
    static = m.access_flags.to_dict().get('acc_static')
    slot = 0 if static else 1
    param = {}
    for a in args:
        param[slot] = ('param', tn(a))
        slot += 1 if a not in 'JD' else 2
    st = []
    for i in m.code.disassemble():
        mn = i.mnemonic
        ops = i.operands
        idx = ops[0].value if ops else None
        if mn in ('ldc', 'ldc_w', 'ldc2_w'):
            c = cf.cp.get(idx)
            k = getattr(c, 'key', None) or type(c).__name__
            st.append(('str', c.string.value) if k == 'String' else
                      ('class', cn(c)) if k == 'ConstantClass' else ('const', k))
        elif mn.startswith('iconst_'):
            st.append(('int', int(mn[-1])))
        elif mn in ('bipush', 'sipush'):
            st.append(('int', idx))
        elif mn == 'aconst_null':
            st.append(('null', None))
        elif mn in ('getstatic', 'putstatic', 'getfield', 'putfield'):
            c = cf.cp.get(idx)
            try:
                owner, nm = cn(c.class_), c.name_and_type.name.value
            except Exception:
                owner, nm = '?', '?'
            if mn == 'getstatic':
                st.append(('enum', f'{owner}.{nm}'))
            elif mn == 'getfield':
                st.pop()
                st.append(('field', nm))
            else:
                st.pop()
                if mn == 'putstatic':
                    st and 0
                else:
                    st.pop()
        elif mn.startswith('aload'):
            v = int(mn[-1]) if mn[-1].isdigit() else (idx or 0)
            st.append(param.get(v, ('ref', 'v%d' % v)))
        elif mn.startswith('iload'):
            v = int(mn[-1]) if mn[-1].isdigit() else (idx or 0)
            st.append(param.get(v, ('ival', v)))
        elif mn.startswith(('fload', 'dload', 'lload')):
            v = int(mn[-1]) if mn[-1].isdigit() else (idx or 0)
            st.append(('num', v))
        elif mn in ('dup', 'dup_x1', 'dup_x2', 'dup2', 'dup2_x1', 'dup2_x2'):
            k = 2 if mn.startswith('dup2') else 1
            for e in list(st)[-k:]:
                st.append(e)
        elif mn == 'pop':
            st and st.pop()
        elif mn in ('invokespecial', 'invokevirtual', 'invokestatic', 'invokeinterface'):
            c = cf.cp.get(idx)
            try:
                nm, d = c.name_and_type.name.value, c.name_and_type.descriptor.value
                owner = cn(c.class_)
            except Exception:
                continue
            a2, r2 = split_desc_args(d)
            n = len(a2) + (0 if mn == 'invokestatic' else 1)
            popped = st[-n:] if len(st) >= n else st[:]
            del st[len(st) - min(n, len(st)):]
            if mn == 'invokespecial' and nm == '<init>' and owner != cf.this.name.value:
                return popped, owner
            st.append(('call', f'{owner.split("/")[-1]}.{nm}'))
        elif mn in ('invokedynamic',):
            c = cf.cp.get(idx)
            try:
                d = c.name_and_type.descriptor.value
                a3, _ = split_desc_args(d)
                del st[len(st) - min(len(a3), len(st)):]
            except Exception:
                pass
            st.append(('lambda', 'lambda'))
        elif mn.startswith(('iadd', 'isub', 'imul', 'fadd', 'fsub', 'fmul', 'fdiv',
                            'dadd', 'dsub', 'dmul', 'ddiv', 'ior', 'iand')):
            if len(st) >= 2:
                st.pop()
                st.pop()
            st.append(('num', '?'))
    return None, None


def build():
    mods = []
    for rel in classes():
        cf = loadcf(os.path.join(JAR, rel))
        name = cf.this.name.value
        # find the module base in the hierarchy
        chain, cur = [], name
        seen = set()
        base = None
        while cur and cur not in seen:
            seen.add(cur)
            p = os.path.join(JAR, cur + '.class')
            if not os.path.exists(p):
                break
            c2 = loadcf(p)
            chain.append(cur)
            for b, lbl in BASES.items():
                if cur == b and cur != name:
                    base = lbl
            if base:
                break
            cur = cn(c2.super_) if c2.super_ else ''
        if not base:
            continue
        init = next((m for m in cf.methods
                     if m.name.value == '<init>'
                     and not m.access_flags.to_dict().get('acc_static')), None)
        popped, owner = super_args(cf, init) if init else (None, None)
        vals = []
        cat = None
        if popped:
            for kind, v in popped:
                if kind == 'str':
                    vals.append(v)
                elif kind == 'enum':
                    cat = v.split('.')[-1]
                elif kind == 'int':
                    vals.append(v)
                else:
                    vals.append(None)
        mods.append({'class': name, 'base': base, 'superOwner': owner,
                     'raw': vals, 'category': cat, 'file': rel})
    return mods


def norm(m):
    v = [x for x in m['raw'] if isinstance(x, str)]
    iv = [x for x in m['raw'] if isinstance(x, (int,))]
    b = m['base']
    if b == 'BusModule':
        mid = v[0] if v else None
        nm = v[1] if len(v) > 1 else (m['class'].split('/')[-1])
        ds = v[2] if len(v) > 2 else None
    elif b == 'ScWidget':
        mid, nm, ds = None, (v[0] if v else None), (v[1] if len(v) > 1 else None)
    elif b == 'SoberModule':
        mid, nm, ds = None, (v[0] if v else None), (v[1] if len(v) > 1 else None)
    else:
        mid, nm, ds = None, (v[0] if v else None), (v[1] if len(v) > 1 else None)
    cat = m['category']
    if cat is None and b == 'SoberModule':
        cat = 'COMBAT'
    if cat is None and b == 'ScWidget':
        cat = 'CLIENT'
    return mid, nm, ds, cat, iv


def main():
    mods = build()
    out = []
    for m in mods:
        mid, nm, ds, cat, iv = norm(m)
        if nm is None:
            continue
        out.append({'class': m['class'], 'base': m['base'], 'id': mid, 'name': nm,
                    'description': ds, 'category': cat, 'extra': iv, 'file': m['file']})
    out.sort(key=lambda r: (str(r['category']), r['class']))
    json.dump(out, open(os.path.join(HERE, '..', 'work', 'registry.json'), 'w'), indent=1)
    c = defaultdict(int)
    for o in out:
        c[o['category']] += 1
    print('modules recovered:', len(out))
    for k, v in sorted(c.items(), key=lambda x: -x[1]):
        print(f'   {str(k):16} {v}')


if __name__ == '__main__':
    main()
