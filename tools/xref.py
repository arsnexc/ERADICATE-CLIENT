#!/usr/bin/env python3
"""Cross-reference / discovery helper for the Sober Client JAR.

  tools/xref.py callers  <Class.method>      who references this member
  tools/xref.py callees  <Class>             what this class references
  tools/xref.py usedby   <Class>             classes referencing this type
  tools/xref.py new      <Class>             classes that instantiate it
  tools/xref.py ann      <AnnotationName>    classes/methods carrying it
  tools/xref.py strings  <regex>             classes with matching string constants
  tools/xref.py impl     <Interface>         implementors
  tools/xref.py ext      <Class>             subclasses
  tools/xref.py list     [package-prefix]    class listing
"""
import json
import os
import re
import subprocess
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.join(HERE, '..', '.venv', 'lib', 'python3.11', 'site-packages'))
sys.path.insert(0, HERE)
from jawa.cf import ClassFile                                            # noqa: E402
from decomp import cn, tn                                                # noqa: E402

JAR = os.path.join(HERE, '..', 'work', 'jar')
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


_cache = {}


def load(rel):
    if rel not in _cache:
        with open(os.path.join(JAR, rel), 'rb') as fh:
            cf = ClassFile(fh)
        rec = {'name': cf.this.name.value, 'refs': set(), 'strings': [],
               'anns': set(), 'super': None, 'ifs': set(), 'news': set()}
        if cf.super_:
            rec['super'] = cn(cf.super_)
        for i in cf.interfaces:
            rec['ifs'].add(cn(i))
        for c in cf.constants:
            k = getattr(c, 'key', None) or type(c).__name__
            if k == 'String':
                rec['strings'].append(c.string.value)
            elif k in ('MethodReference', 'FieldReference'):
                try:
                    rec['refs'].add(f"{cn(c.class_)}.{c.name_and_type.name.value}")
                except Exception:
                    pass
            elif k == 'ConstantClass':
                rec['news'].add(cn(c))
        for a in cf.attributes.find(name='RuntimeVisibleAnnotations'):
            for an in getattr(a, 'annotations', []) or []:
                try:
                    rec['anns'].add(tn(an.type.value))
                except Exception:
                    pass
        for m in cf.methods:
            rec['mnames'] = [x.name.value for x in cf.methods]
            for a in m.attributes.find(name='RuntimeVisibleAnnotations'):
                for an in getattr(a, 'annotations', []) or []:
                    try:
                        rec['anns'].add(f"{m.name.value}:{tn(an.type.value)}")
                    except Exception:
                        pass
        _cache[rel] = rec
    return _cache[rel]


def main():
    if len(sys.argv) < 3:
        print(__doc__)
        return
    cmd, pat = sys.argv[1], sys.argv[2]
    rx = re.compile(pat, re.I)
    for rel in classes():
        r = load(rel)
        n = r['name']
        if cmd == 'callers':
            if '.' in pat:
                hits = [x for x in r['refs'] if x.lower() == pat.lower()]
                if hits:
                    print(f'{n:70} {sorted(hits)[0]}')
        elif cmd == 'callees':
            if n.lower().endswith(pat.lower().replace('.', '/')) or pat.lower() in n.lower():
                print(f'--- {n}')
                for x in sorted(r['refs']):
                    print('   ', x)
        elif cmd == 'usedby':
            if any(x.lower().split('.')[-1] == pat.lower() or pat.lower() in x.lower()
                   for x in r['news'] | {k.split('.')[0] for k in r['refs']}):
                print(n)
        elif cmd == 'new':
            for c in r['news']:
                if c.split('/')[-1].lower() == pat.lower():
                    print(f'{n:70} new {c}')
        elif cmd == 'ann':
            for a in r['anns']:
                if pat.lower() in a.lower():
                    print(f'{n:70} {a}')
        elif cmd == 'strings':
            hits = [s for s in r['strings'] if rx.search(s)]
            if hits:
                print(f'--- {n}  ({len(hits)})')
                for s in hits[:40]:
                    print('    ', repr(s))
        elif cmd == 'impl':
            for i in r['ifs']:
                if i.split('/')[-1].lower() == pat.lower():
                    print(n)
        elif cmd == 'ext':
            if r['super'] and r['super'].split('/')[-1].lower() == pat.lower():
                print(n)
        elif cmd == 'list':
            if pat.lower() in n.lower():
                print(f'{n:70} ext={r["super"].split("/")[-1] if r["super"] else "-":24} '
                      f'impl={",".join(x.split("/")[-1] for x in r["ifs"])[:40]}')


if __name__ == '__main__':
    main()
