#!/usr/bin/env python3
"""Sober Client JAR reverse-engineering helper.

Pure-python class introspection built on `jawa`:
  * index    -> machine readable inventory of every class/member/annotation
  * dump     -> human readable disassembly of one or many classes
  * strings  -> constant-pool strings per class (labels, keys, urls, ...)
  * grep     -> search bytecode semantics (string, call, annotation, class ref)

Usage:
  tools/jre.py index                       > work/index.json
  tools/jre.py dump  dev.sober.modules.Fly
  tools/jre.py dump  dev/sober/modules     (whole package)
  tools/jre.py strings dev.sober.modules
  tools/jre.py grep --call MinecraftClient
  tools/jre.py grep --str "Sus Chunk"
"""
import json
import os
import re
import sys
from collections import defaultdict

sys.path.insert(0, os.path.join(os.path.dirname(os.path.abspath(__file__)),
                               '../.venv/lib/python3.11/site-packages'))
try:
    from jawa.cf import ClassFile
except Exception:                                       # pragma: no cover
    import traceback
    traceback.print_exc()
    sys.exit("jawa missing: python3 -m venv .venv && .venv/bin/pip install jawa")

ROOT = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', 'work', 'jar')
FIRST_PARTY = ('dev/', 'dusk/')

ACC = [(0x0001, 'public'), (0x0002, 'private'), (0x0004, 'protected'),
       (0x0008, 'static'), (0x0010, 'final'), (0x0020, 'synchronized'),
       (0x0040, 'volatile/bridge'), (0x0080, 'vararg/transient'),
       (0x0100, 'native'), (0x0200, 'interface'), (0x0400, 'abstract'),
       (0x0800, 'synthetic'), (0x1000, 'annotation'),
       (0x2000, 'enum'), (0x4000, 'module')]


def flags(acc):
    out = []
    for bit, name in ACC:
        if acc & bit:
            out.append(name.split('/')[0])
    return ' '.join(out)


def all_classes(root=ROOT, first_party_only=True):
    out = []
    for base, dirs, files in os.walk(root):
        for fn in files:
            if not fn.endswith('.class'):
                continue
            rel = os.path.relpath(os.path.join(base, fn), root)
            if first_party_only and not rel.startswith(FIRST_PARTY):
                continue
            out.append(rel.replace(os.sep, '/'))
    return sorted(out)


def parse(path):
    with open(path if os.path.isabs(path) else os.path.join(ROOT, path), 'rb') as fh:
        return ClassFile(fh)


# ---------------------------------------------------------------- annotations
def ann_values(a):
    """Flatten a Java annotation into {name: value-repr}."""
    d = {}
    try:
        for ev in a.evalues:
            d[ev.name.string.value] = repr_value(ev.value)
    except Exception:
        pass
    return d


def repr_value(v):
    try:
        if v is None:
            return None
        t = v.tag
        if t == 'STRING':
            return v.const_value_index.string.value
        if t in ('INT', 'FLOAT', 'DOUBLE', 'LONG'):
            return v.const_value_index
        if t == 'CLASS':
            return v.name_index.string.value
        if t == 'ENUM':
            return f"{v.type_name.string.value}.{v.const_name.string.value}"
        if t == 'ARRAY':
            return [repr_value(e) for e in v.values]
        if t == 'ANNOTATION':
            return ann_values(v.annotation)
        if t == 'BOOLEAN':
            return bool(v.const_value_index)
        return str(v)
    except Exception:
        return '<unparsed>'


def annotations_of(cf):
    out = []
    for a in (cf.attributes.get('RuntimeVisibleAnnotations') or []):
        out.append({'type': a.type.string.value, 'values': ann_values(a)})
    return out


def member_annotations(attrs):
    out = []
    for a in (attrs.get('RuntimeVisibleAnnotations') or []):
        out.append({'type': a.type.string.value, 'values': ann_values(a)})
    return out


# ------------------------------------------------------------------- index
def index(rel):
    cf = parse(rel)
    cls = cf.this_class.name.string.value
    rec = {
        'class': cls,
        'path': rel,
        'super': cf.super_class.name.string.value if cf.super_class else None,
        'interfaces': [i.name.string.value for i in cf.interfaces],
        'access': flags(cf.access_flags),
        'classAnnotations': annotations_of(cf),
        'fields': [],
        'methods': [],
        'strings': [],
    }
    if cf.outer_class:
        try:
            rec['outer'] = cf.outer_class.name.string.value
        except Exception:
            pass
    for f in cf.fields:
        rec['fields'].append({'name': f.name.string.value,
                              'desc': f.descriptor.string.value,
                              'access': flags(f.access_flags),
                              'ann': member_annotations(f.attributes)})
    for m in cf.methods:
        insns = []
        code = m.attributes.get('Code')
        if code:
            for i in code.bytecode:
                insns.append(i.mnemonic)
        rec['methods'].append({'name': m.name.string.value,
                               'desc': m.descriptor.string.value,
                               'access': flags(m.access_flags),
                               'ann': member_annotations(m.attributes),
                               'len': len(insns),
                               'ops': insns})
    seen = set()
    for c in cf.constant_pool:
        if c.key == 'String':
            s = c.string.value
            if s not in seen:
                seen.add(s)
                rec['strings'].append(s)
        elif c.key == 'Class':
            rec.setdefault('classRefs', []).append(c.name.string.value)
        elif c.key in ('Methodref', 'InterfaceMethodref', 'Fieldref'):
            rec.setdefault('refs', []).append(
                f"{c.class_.name.string.value}.{c.name_and_type.name.string.value}"
                f"{c.name_and_type.descriptor.string.value}")
    return rec


def cmd_index(argv):
    data = {}
    for rel in all_classes():
        try:
            data[rel] = index(rel)
        except Exception as e:
            data[rel] = {'class': rel, 'error': str(e)}
    json.dump(data, sys.stdout)


# ------------------------------------------------------------------- disasm
def disasm_method(m):
    lines = []
    code = m.attributes.get('Code')
    lines.append(f"  {flags(m.access_flags)} {m.descriptor.string.value} "
                 f"{m.name.string.value}()".rstrip())
    for a in member_annotations(m.attributes):
        lines.append(f"    @{a['type']} {_compact(a['values'])}")
    if not code:
        return lines
    lines.append(f"    stack={code.max_stack} locals={code.max_locals} "
                 f"attrs={len(code.attributes)}")
    exc = code.attributes.get('Exceptions')
    if exc:
        lines.append(f"    throws: {[e.const_class_index().name.string.value for e in exc.exceptions]}")
    for i in code.bytecode:
        op = i.mnemonic
        txt = ''
        try:
            if op in ('ldc', 'ldc_w', 'ldc2_w'):
                c = i.raw.constant_pool_entry
                txt = ('STRING %r' % c.string.value) if c.key == 'String' else \
                      ('CLASS ' + c.name.string.value) if c.key == 'Class' else \
                      ('METHOD ' + f"{c.class_.name.string.value}.{c.name_and_type.name.string.value}"
                       if c.key in ('Methodref', 'InterfaceMethodref', 'Fieldref') else c.key)
                if c.key in ('Methodref', 'InterfaceMethodref', 'Fieldref'):
                    nt = c.name_and_type
                    txt = ('%s %s.%s%s' % ('FIELD' if c.key == 'Fieldref' else 'METHOD',
                                           c.class_.name.string.value,
                                           nt.name.string.value,
                                           nt.descriptor.string.value))
            elif op in ('getfield', 'putfield', 'getstatic', 'putstatic'):
                c = i.raw.constant_pool_entry
                txt = 'FIELD %s.%s %s' % (c.class_.name.string.value,
                                          c.name_and_type.name.string.value,
                                          c.name_and_type.descriptor.string.value)
            elif op in ('invokevirtual', 'invokespecial', 'invokestatic',
                        'invokeinterface', 'invokedynamic'):
                c = i.raw.constant_pool_entry
                if c.key == 'MethodHandle':
                    txt = 'HANDLE '
                else:
                    txt = 'METHOD %s.%s%s' % (c.class_.name.string.value,
                                              c.name_and_type.name.string.value,
                                              c.name_and_type.descriptor.string.value)
            elif op in ('new', 'anewarray', 'checkcast', 'instanceof', 'multianewarray'):
                txt = 'CLASS ' + i.raw.constant_pool_entry().name.string.value
            elif op == 'iload' or op.startswith(('istore', 'fload', 'dload', 'aload',
                                                 'astore', 'lload', 'fstore', 'dstore',
                                                 'lstore', 'iinc')):
                txt = '#%s' % getattr(i.raw, 'index', getattr(i.raw, 'increment', ''))
            elif op in ('goto', 'if', 'ifeq', 'ifne', 'iflt', 'ifge', 'ifgt', 'ifle',
                        'if_icmpeq', 'if_icmpne', 'if_icmplt', 'if_icmpge', 'if_icmpgt',
                        'if_icmple', 'if_acmpeq', 'if_acmpne', 'ifnull', 'ifnonnull',
                        'jsr', 'tableswitch_offset'):
                txt = '-> %+d' % (i.raw.target.offset - i.offset if hasattr(i.raw, 'target') else 0)
        except Exception:
            txt = '<operand unparsed>'
        lines.append(f"      {i.offset:4d}: {op:<16} {txt}")
    return lines


def _compact(d, n=200):
    s = json.dumps(d, default=str)
    return s if len(s) <= n else s[:n] + '...'


def one_class(rel, methods=True):
    cf = parse(rel)
    out = []
    out.append('=' * 78)
    out.append(f"CLASS {cf.this_class.name.string.value}  [{rel}]")
    if cf.super_class:
        out.append(f"  extends {cf.super_class.name.string.value}")
    if cf.interfaces:
        out.append("  implements " + ', '.join(i.name.string.value for i in cf.interfaces))
    for a in annotations_of(cf):
        out.append(f"  @{a['type']} {_compact(a['values'], 400)}")
    out.append(f"  fields ({len(cf.fields)}):")
    for f in cf.fields:
        ann = member_annotations(f.attributes)
        out.append(f"    {flags(f.access_flags):<28} {f.descriptor.string.value:<40} "
                   f"{f.name.string.value}" +
                   ('   ' + ' '.join('@' + a['type'].split('/')[-1] for a in ann) if ann else ''))
    out.append(f"  methods ({len(cf.methods)}):")
    for m in cf.methods:
        if methods:
            out.extend(disasm_method(m))
        else:
            out.append(f"  {flags(m.access_flags)} {m.descriptor.string.value} {m.name.string.value}()")
    return '\n'.join(out)


def cmd_dump(argv):
    if not argv:
        sys.exit('dump <class-or-package>')
    target = argv[0].replace('.', '/')
    hits = [c for c in all_classes()
            if c == target + '.class' or c.startswith(target + '/')
            or c[:-6].replace('/', '.') == argv[0]]
    if not hits:
        sys.exit(f'no match for {argv[0]} ({len(hits)})')
    for h in hits:
        try:
            print(one_class(h, methods='--no-code' not in argv))
        except Exception as e:
            print(f'!! {h}: {e}')


def cmd_strings(argv):
    target = argv[0].replace('.', '/') if argv else ''
    for c in all_classes():
        if target and not (c.startswith(target + '/') or c[:-6] == target):
            continue
        cf = parse(c)
        ss = []
        for k in cf.constant_pool:
            if k.key == 'String' and k.string.value not in ss:
                ss.append(k.string.value)
        if ss:
            print(f'--- {cf.this_class.name.string.value} ({len(ss)})')
            for s in ss:
                print('   ', repr(s))


def cmd_grep(argv):
    mode, pat = None, None
    i = 0
    while i < len(argv):
        if argv[i].startswith('--'):
            mode = argv[i][2:]
            pat = argv[i + 1] if i + 1 < len(argv) else ''
            i += 2
        else:
            i += 1
    if not mode:
        sys.exit('grep --str|--call|--ann|--field|--class <pattern>')
    rx = re.compile(pat, re.I) if mode in ('str',) else None
    needle = pat.lower()
    for c in all_classes():
        cf = parse(c)
        name = cf.this_class.name.string.value
        hits = []
        if mode == 'str':
            for k in cf.constant_pool:
                if k.key == 'String' and rx and rx.search(k.string.value):
                    hits.append(repr(k.string.value))
        elif mode in ('call', 'field'):
            for k in cf.constant_pool:
                if k.key in ('Methodref', 'InterfaceMethodref', 'Fieldref'):
                    s = f"{k.class_.name.string.value}.{k.name_and_type.name.string.value}"
                    if needle in s.lower():
                        hits.append(s)
        elif mode == 'class':
            for k in cf.constant_pool:
                if k.key == 'Class' and needle in k.name.string.value.lower():
                    hits.append(k.name.string.value)
        elif mode == 'ann':
            for a in annotations_of(cf):
                if needle in a['type'].lower():
                    hits.append(a['type'])
        if hits:
            print(f'--- {name}')
            for h in sorted(set(hits)):
                print('    ', h)


CMDS = {'index': cmd_index, 'dump': cmd_dump, 'strings': cmd_strings, 'grep': cmd_grep}

if __name__ == '__main__':
    if len(sys.argv) < 2 or sys.argv[1] not in CMDS:
        print(__doc__)
        sys.exit(1)
    CMDS[sys.argv[1]](sys.argv[2:])
