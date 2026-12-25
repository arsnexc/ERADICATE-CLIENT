#!/usr/bin/env python3
"""Extract the module registry from bytecode.

For every subclass of dev/sober/module/Module (directly or via BusModule/SoberModule)
recover the (id, name, description, category) tuple passed to its super constructor,
plus the settings it declares. Also lists what each dusk entrypoint registers.
"""
import json
import os
import re
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.join(HERE, '..', '.venv', 'lib', 'python3.11', 'site-packages'))
sys.path.insert(0, HERE)
from jawa.cf import ClassFile                                            # noqa: E402
from decomp import cn, tn, split_desc_args                               # noqa: E402

JAR = os.path.join(HERE, '..', 'work', 'jar')
_cf = {}


def loadcf(path):
    if path not in _cf:
        with open(path, 'rb') as fh:
            cf = ClassFile(fh)
        cf.cp = {c.index: c for c in cf.constants if getattr(c, 'index', None) is not None}
        _cf[path] = cf
    return _cf[path]
FP = ('dev/sober/', 'dusk/')


def classes():
    out = []
    for base, _, files in os.walk(JAR):
        for fn in files:
            if fn.endswith('.class'):
                rel = os.path.relpath(os.path.join(base, fn), JAR).replace(os.sep, '/')
                if rel.startswith(FP):
                    out.append(rel)
    return sorted(out)


def cph(cf, i):
    c = cf.cp.get(i)
    if c is None:
        return None
    k = getattr(c, 'key', None) or type(c).__name__
    if k == 'String':
        return ('str', c.string.value)
    if k == 'ConstantClass':
        return ('class', cn(c))
    if k == 'Integer':
        return ('int', c.value)
    return ('?', k)


def consts_before_init(cf, m):
    """Walk a constructor, collecting the constant args of the super()/this() call."""
    if not m.code:
        return None, None
    ins = list(m.code.disassemble())
    seen = []
    for i in ins:
        mn = i.mnemonic
        if mn in ('ldc', 'ldc_w', 'ldc2_w', 'bipush', 'sipush'):
            v = i.operands[0].value if i.operands else None
            c = cf.cp.get(v)
            k = getattr(c, 'key', None) or type(c).__name__
            if k == 'String':
                seen.append(c.string.value)
            elif k == 'ConstantClass':
                seen.append('@class:' + cn(c))
            elif k == 'Integer':
                seen.append(c.value)
            else:
                seen.append('?')
        elif mn in ('iconst_m1',):
            seen.append(-1)
        elif mn.startswith('iconst_'):
            seen.append(int(mn[-1]))
        elif mn == 'getstatic':
            c = cf.cp.get(i.operands[0].value)
            if c is not None:
                try:
                    seen.append('@enum:' + cn(c.class_) + '.' + c.name_and_type.name.value)
                except Exception:
                    seen.append('@static?')
        elif mn == 'invokespecial':
            c = cf.cp.get(i.operands[0].value)
            try:
                if c.name_and_type.name.value == '<init>':
                    return seen, cn(c.class_)
            except Exception:
                pass
            seen = []          # args of an inner call, not ours
            continue
        elif mn in ('new', 'dup', 'aload_0', 'aload_1', 'aload_2', 'astore_1',
                    'astore_2', 'invokedynamic'):
            continue
        elif mn.startswith('aload'):
            continue
        else:
            seen.append('‹' + mn + '›')
    return seen, None


SET_RES = [
    re.compile(r"new[^\n]*?(Boolean|Number|Mode|String|Color|Key|List|Vec|Block)Setting"),
]


def settings_of(cf, m):
    """Pull the literal setting declarations out of a constructor."""
    out = []
    if not m.code:
        return out
    ins = list(m.code.disassemble())
    i = 0
    while i < len(ins):
        mn = ins[i].mnemonic
        if mn == 'new':
            c = cf.cp.get(ins[i].operands[0].value)
            nm = cn(c).split('/')[-1] if c else '?'
            if nm.endswith('Setting') or nm.endswith('Option') or nm.endswith('Config'):
                lits = []
                j = i + 1
                depth = 0
                while j < len(ins) and j < i + 40:
                    x = ins[j]
                    if x.mnemonic in ('ldc', 'ldc_w'):
                        v = cph(cf, x.operands[0].value)
                        if v and v[0] in ('str', 'int'):
                            lits.append(v[1])
                    elif x.mnemonic.startswith('iconst_'):
                        lits.append(int(x.mnemonic[-1]))
                    elif x.mnemonic == 'invokespecial' and depth == 0:
                        cc = cf.cp.get(x.operands[0].value)
                        if cc is not None and cc.name_and_type.name.value == '<init>':
                            break
                    j += 1
                out.append((nm, lits[:6]))
        i += 1
    return out


def main():
    rows = []
    for rel in classes():
        cf = loadcf(os.path.join(JAR, rel))
        sup = cn(cf.super_) if cf.super_ else ''
        chain = [sup]
        for _ in range(6):
            p = chain[-1]
            if not p or p == 'java/lang/Object':
                break
            q = os.path.join(JAR, p + '.class')
            if not os.path.exists(q):
                break
            nxt = loadcf(q)
            chain.append(cn(nxt.super_) if nxt.super_ else '')
        if 'dev/sober/module/Module' not in chain:
            continue
        init = next((m for m in cf.methods if m.name.value == '<init>'
                     and not m.access_flags.to_dict().get('acc_static')), None)
        args, supowner = consts_before_init(cf, init) if init else (None, None)
        sets = settings_of(cf, init) if init else []
        rows.append({
            'class': cf.this.name.value,
            'extends': sup,
            'superInitOwner': supowner,
            'ctorArgs': args,
            'settings': [s[0] for s in sets],
            'settingLiterals': sets,
        })
    json.dump(rows, sys.stdout, indent=1, default=str)


if __name__ == '__main__':
    main()
