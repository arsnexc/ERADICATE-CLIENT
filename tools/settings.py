#!/usr/bin/env python3
"""Per-class setting extraction.

Simulates the operand stack of every method and records each constructor call
whose type name ends in Setting/Option, together with its constant arguments
(label, description, default, min, max, ...). This reconstructs the full
option surface of every module.
"""
import json
import os
import sys
from collections import defaultdict

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.join(HERE, '..', '.venv', 'lib', 'python3.11', 'site-packages'))
sys.path.insert(0, HERE)
from decomp import cn, tn, split_desc_args                               # noqa: E402
from modules import classes, loadcf                                      # noqa: E402
from registry import super_args                                          # noqa: E402

JAR = os.path.join(HERE, '..', 'work', 'jar')


def ctor_calls(cf, m):
    """All constructor calls in a method with their constant args."""
    if not m.code:
        return []
    args, ret = split_desc_args(m.descriptor.value)
    static = m.access_flags.to_dict().get('acc_static')
    slot = 0 if static else 1
    param = {}
    for a in args:
        param[slot] = ('param', tn(a))
        slot += 2 if a in 'JD' else 1
    st, out = [], []
    newtype = None
    for i in m.code.disassemble():
        mn = i.mnemonic
        idx = i.operands[0].value if i.operands else None
        if mn == 'new':
            c = cf.cp.get(idx)
            newtype = cn(c) if c else None
            st.append(('new', newtype))
        elif mn in ('ldc', 'ldc_w', 'ldc2_w'):
            c = cf.cp.get(idx)
            k = getattr(c, 'key', None) or type(c).__name__
            st.append(('str', c.string.value) if k == 'String' else
                      ('num', c.value) if k in ('Integer', 'Float', 'Long', 'Double') else
                      ('class', cn(c)) if k == 'ConstantClass' else ('const', k))
        elif mn.startswith('iconst_'):
            st.append(('num', int(mn[-1])))
        elif mn in ('bipush', 'sipush'):
            st.append(('num', idx))
        elif mn in ('getstatic',):
            c = cf.cp.get(idx)
            try:
                st.append(('enum', f'{cn(c.class_)}.{c.name_and_type.name.value}'))
            except Exception:
                st.append(('static', '?'))
        elif mn.startswith('aload') or mn.startswith('iload'):
            v = int(mn[-1]) if mn[-1].isdigit() else (idx or 0)
            st.append(param.get(v, ('ref', f'v{v}')))
        elif mn in ('dup', 'dup_x1', 'dup_x2', 'dup2', 'dup2_x1', 'dup2_x2'):
            k = 2 if mn.startswith('dup2') else 1
            for e in list(st)[-k:]:
                st.append(e)
        elif mn == 'pop':
            st and st.pop()
        elif mn.startswith(('iadd', 'isub', 'imul', 'fadd', 'fsub', 'fmul', 'fdiv',
                            'dadd', 'dsub', 'dmul', 'ddiv', 'iand', 'ior', 'ishl',
                            'ineg', 'fneg', 'dneg', 'irem', 'idiv')):
            n = 2 if not mn.endswith('neg') else 1
            for _ in range(min(n, len(st))):
                st.pop()
            st.append(('num', '?'))
        elif mn in ('invokespecial', 'invokevirtual', 'invokestatic', 'invokeinterface'):
            c = cf.cp.get(idx)
            try:
                nm, d, owner = (c.name_and_type.name.value,
                                c.name_and_type.descriptor.value, cn(c.class_))
            except Exception:
                continue
            a2, r2 = split_desc_args(d)
            n = len(a2) + (0 if mn == 'invokestatic' else 1)
            popped = st[-n:] if len(st) >= n else st[:]
            del st[len(st) - min(n, len(st)):]
            if mn == 'invokespecial' and nm == '<init>' and \
                    (owner.split('/')[-1].endswith(('Setting', 'Option', 'Style'))):
                out.append({'type': owner.split('/')[-1],
                            'owner': owner,
                            'args': [(k, v) for k, v in popped]})
                st.append(('obj', owner.split('/')[-1]))
                continue
            st.append(('call', f'{owner.split("/")[-1]}.{nm}'))
        elif mn == 'invokedynamic':
            c = cf.cp.get(idx)
            try:
                a3, _ = split_desc_args(c.name_and_type.descriptor.value)
                del st[len(st) - min(len(a3), len(st)):]
            except Exception:
                pass
            st.append(('lambda', 'lambda'))
        elif mn.startswith('astore'):
            st and st.pop()
    return out


def main():
    result = defaultdict(list)
    for rel in classes():
        cf = loadcf(os.path.join(JAR, rel))
        allc = []
        for m in cf.methods:
            try:
                allc.extend(ctor_calls(cf, m))
            except Exception:
                pass
        if allc:
            result[cf.this.name.value] = allc
    json.dump(result, open(os.path.join(HERE, '..', 'work', 'settings.json'), 'w'), indent=1)
    tot = sum(len(v) for v in result.values())
    kinds = defaultdict(int)
    for v in result.values():
        for c in v:
            kinds[c['type']] += 1
    print(f'classes with settings: {len(result)}   setting ctors: {tot}')
    for k, n in sorted(kinds.items(), key=lambda x: -x[1]):
        print(f'   {k:26} {n}')


if __name__ == '__main__':
    main()
