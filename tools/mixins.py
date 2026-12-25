#!/usr/bin/env python3
"""Mixin map: target classes + every injector (annotation, target method, at=, …).

Java stores @Mixin/@Inject with CLASS retention, i.e. in RuntimeInvisible-
Annotations, which `jawa` exposes as an unparsed UnknownAttribute. So the
annotation table is decoded here directly from the classfile bytes per JVMS §4.7.
"""
import json
import os
import sys
from collections import defaultdict

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.join(HERE, '..', '.venv', 'lib', 'python3.11', 'site-packages'))
sys.path.insert(0, HERE)
from jawa.cf import ClassFile                                            # noqa: E402
from decomp import cn, tn                                                # noqa: E402

JAR = os.path.join(HERE, '..', 'work', 'jar')
INJECTORS = {'Inject', 'Redirect', 'ModifyArg', 'ModifyArgs', 'ModifyVariable',
             'ModifyConstant', 'ModifyReturnValue', 'ModifyReturnValueWith',
             'Overwrite', 'Accessor', 'Invoker', 'Shadow', 'Dynamic', 'Mixin'}
TAGS = {b'B': 'byte', b'C': 'char', b'D': 'double', b'F': 'float', b'I': 'int',
        b'J': 'long', b'S': 'short', b'Z': 'bool', b's': 'str', b'c': 'class',
        b'e': 'enum', b'@': 'ann', b'[': 'array'}


class R:
    def __init__(self, b):
        self.b, self.i = b, 0

    def u1(self):
        v = self.b[self.i]
        self.i += 1
        return v

    def u2(self):
        v = int.from_bytes(self.b[self.i:self.i + 2], 'big')
        self.i += 2
        return v

    def u4(self):
        v = int.from_bytes(self.b[self.i:self.i + 4], 'big')
        self.i += 4
        return v


def utf(cp, i):
    c = cp.get(i)
    return c.value if c is not None and hasattr(c, 'value') else f'#{i}'


def parse_anns(raw, cp):
    """Decode an RuntimeIn(,vis)ibleAnnotations attribute body."""
    r = R(raw)
    n = r.u2()
    out = []
    for _ in range(n):
        out.append(read_ann(r, cp))
    return out


def read_ann(r, cp):
    t = utf(cp, r.u2())
    npairs = r.u2()
    d = {}
    for _ in range(npairs):
        k = utf(cp, r.u2())
        d[k] = read_val(r, cp)
    return {'type': tn(t), 'values': d}


def read_val(r, cp):
    tag = bytes([r.u1()])
    idx = r.u2()
    if tag == b'[':
        return [read_val(r, cp) for _ in range(idx)]
    if tag == b'@':
        r.i -= 2
        return read_ann(r, cp)
    if tag == b'e':
        ty = utf(cp, idx)
        nm = utf(cp, r.u2())
        return f'{tn(ty)}.{nm}'
    if tag == b'c':
        return tn(utf(cp, idx)) + '.class'
    if tag == b's':
        return utf(cp, idx)
    c = cp.get(idx)
    if tag == b'J':
        return c.value if c else idx
    if tag == b'D' or tag == b'F':
        if c is not None and hasattr(c, 'value'):
            v = c.value
            if tag == b'F':
                import struct
                return struct.unpack('>f', struct.pack('>i', v))[0] if isinstance(v, int) else v
            return v
        return idx
    return c.value if c is not None and hasattr(c, 'value') else idx


def load(p):
    with open(p, 'rb') as fh:
        cf = ClassFile(fh)
    cf.cp = {c.index: c for c in cf.constants if getattr(c, 'index', None) is not None}
    return cf


def attrinfo(owner, cf):
    info = getattr(owner, '_attrinfo', None)
    if info is None:
        info = {}
        cp = getattr(owner, 'cp', None) or cf.cp
        try:
            for a in owner.attributes:
                try:
                    nm = a.name.value if hasattr(a.name, 'value') else str(a.name)
                except Exception:
                    continue
                info[nm] = (getattr(a, 'info', None), cp)
        except Exception:
            pass
        try:
            owner._attrinfo = info
        except Exception:
            pass
    return info


def anns_for(owner, cf=None):
    out = []
    for nm in ('RuntimeInvisibleAnnotations', 'RuntimeVisibleAnnotations'):
        ent = attrinfo(owner, cf).get(nm) if cf or hasattr(owner, 'cp') else None
        if not ent:
            continue
        raw, cp = ent
        if raw:
            try:
                out += parse_anns(raw, cp)
            except Exception:
                pass
    return out


def main():
    rows = []
    for base, _, files in os.walk(JAR):
        for fn in files:
            if not fn.endswith('.class'):
                continue
            p = os.path.join(base, fn)
            rel = os.path.relpath(p, JAR).replace(os.sep, '/')
            if not rel.startswith(('dev/', 'dusk/')):
                continue
            try:
                cf = load(os.path.join(JAR, rel))
            except Exception as e:
                print('!! parse', rel, e)
                continue
            ca = anns_for(cf, cf)
            mx = [a for a in ca if a['type'] == 'Mixin']
            if not mx:
                continue
            targets = []
            for a in mx:
                for k in ('value', 'targets', 'client', 'server'):
                    v = a['values'].get(k)
                    if v:
                        targets += v if isinstance(v, list) else [v]
            ent = {'class': cf.this.name.value,
                   'targets': sorted(set(t.replace('.class', '') for t in targets)),
                   'inject': []}
            for m in cf.methods:
                for a in anns_for(m, cf):
                    if a['type'] not in INJECTORS or a['type'] == 'Mixin':
                        continue
                    rec = {'ann': a['type'], 'method': m.name.value,
                           'desc': m.descriptor.value}
                    for k, v in a['values'].items():
                        if isinstance(v, str) and len(v) > 160:
                            v = v[:160] + '…'
                        rec[k] = v
                    ent['inject'].append(rec)
            for f in cf.fields:
                for a in anns_for(f, cf):
                    if a['type'] in INJECTORS:
                        ent.setdefault('shadows', []).append(
                            {'ann': a['type'], 'field': f.name.value,
                             'desc': f.descriptor.value})
        # append inside loop after building ent
            rows.append(ent)
    rows.sort(key=lambda r: r['class'])
    json.dump(rows, open(os.path.join(HERE, '..', 'work', 'mixins.json'), 'w'), indent=1)
    bypkg = defaultdict(int)
    ninj = 0
    for r in rows:
        bypkg[r['class'].rsplit('/', 1)[0]] += 1
        ninj += len(r['inject'])
    print('mixin classes:', len(rows), ' injector methods:', ninj)
    for p, n in sorted(bypkg.items(), key=lambda x: -x[1]):
        print(f'   {p:32} {n}')


if __name__ == '__main__':
    main()
