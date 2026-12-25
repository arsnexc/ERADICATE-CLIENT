#!/usr/bin/env python3
"""Bytecode -> pseudo-Java renderer for the Sober Client JAR.

No JVM is available in this sandbox, so this is a from-scratch stack-simulating
decompiler built on `jawa`'s class reader. Output is pseudo-source: real
structure where the stack machine allows it, labelled jumps where it does not.

  tools/decomp.py all                    # -> work/decompiled/**/*.java
  tools/decomp.py cls dev.sober.modules.Fly
  tools/decomp.py tree                   # package -> class summary
"""
import os
import re
import sys

sys.path.insert(0, os.path.join(os.path.dirname(os.path.abspath(__file__)),
                                '..', '.venv', 'lib', 'python3.11', 'site-packages'))
from jawa.cf import ClassFile                                            # noqa: E402

JAR = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', 'work', 'jar')
OUT = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', 'work', 'decompiled')
FIRST_PARTY = ('dev/sober/', 'dusk/')

# ---------------------------------------------------------------- descriptors
def split_desc_args(d):
    """'(ILjava/lang/String;[[J)V' -> ['I','Ljava/lang/String;','[[J'], 'V'"""
    inner = d[1:d.rindex(')')]
    ret = d[d.rindex(')') + 1:]
    args, i = [], 0
    while i < len(inner):
        j = i
        while inner[j] == '[':
            j += 1
        if inner[j] == 'L':
            j = inner.index(';', j) + 1
        else:
            j += 1
        args.append(inner[i:j])
        i = j
    return args, ret


def sz(t):
    return 2 if t in ('J', 'D') else 1


def tn(d):
    """descriptor -> java-ish type name"""
    base = 0
    while d.startswith('['):
        d = d[1:]
        base += 1
    if d == 'V':
        n = 'void'
    elif d == 'Z':
        n = 'boolean'
    elif d == 'B':
        n = 'byte'
    elif d == 'S':
        n = 'short'
    elif d == 'I':
        n = 'int'
    elif d == 'J':
        n = 'long'
    elif d == 'F':
        n = 'float'
    elif d == 'D':
        n = 'double'
    elif d.startswith('L'):
        n = d[1:-1].split('/')[-1]
    else:
        n = d
    return n + '[]' * base


# ----------------------------------------------------------------- class file
class Cls:
    def __init__(self, path):
        self.path = path
        with open(os.path.join(JAR, path), 'rb') as fh:
            self.cf = ClassFile(fh)
        self.cp = {}
        for c in self.cf.constants:
            idx = getattr(c, 'index', None)
            if idx is not None:
                self.cp[idx] = c
        self.cf.cp = self.cp
        self.name = self.cf.this.name.value
        self.simple = self.name.split('/')[-1]

    def utf(self, i):
        c = self.cp.get(i)
        return c.string.value if getattr(c, 'key', None) == 'String' else \
            (c.value if c is not None else '?')

    def sstr(self, i):
        c = self.cp.get(i)
        if c is None:
            return f'string#{i}'
        k = getattr(c, 'key', None) or type(c).__name__
        if k == 'String':
            return c.string.value
        if k in ('ConstantClass', 'Class'):
            return cn(c)
        if k in ('Integer', 'Float'):
            return str(c.value)
        return f'<{k} {i}>'


def cn(c):
    """ConstantClass -> binary name"""
    n = getattr(c, 'name', None)
    return n.value if hasattr(n, 'value') else str(n)


def ref_str(cf, c):
    k = getattr(c, 'key', None) or type(c).__name__
    if k == 'FieldReference':
        return f"{cn(c.class_)}.{c.name_and_type.name.value}:{tn(c.name_and_type.descriptor.value)}"
    if k in ('MethodReference', 'InterfaceMethodReference'):
        return f"{cn(c.class_)}.{c.name_and_type.name.value}{c.name_and_type.descriptor.value}"
    if k == 'InvokeDynamic':
        return f"invokedynamic bootstrap#{c.bootstrap_method_attr_index} " \
               f"{c.name_and_type.name.value}{c.name_and_type.descriptor.value}"
    if k == 'MethodType':
        return f"MethodType{c.descriptor_index}"
    if k == 'MethodHandle':
        return f"MethodHandle kind={c.reference_kind} -> {ref_str(None, cf.cp.get(c.reference_index))}"
    return k


class Decomp:
    def __init__(self, cls, show_cp=False):
        self.c = cls
        self.cf = cls.cf
        self.out = []
        self.stack = []
        self.n = 0
        self.labels = {}
        self.local_names = {}
        self.show_cp = show_cp
        self.tmp = 0
        self.parent = cn(self.cf.super_) if self.cf.super_ else ''
        self.out.append(f'// === {cls.name}   ({cls.path})')

    # -------- helpers
    def emit(self, s):
        self.out.append('    ' * self.n + s)

    def push(self, e):
        self.stack.append(e)

    def pop(self):
        return self.stack.pop() if self.stack else '<stack-empty>'

    def lname(self, i, t):
        if i not in self.local_names:
            p = {'Z': 'b', 'B': 'by', 'S': 'sh', 'I': 'i', 'J': 'l', 'F': 'f',
                 'D': 'd', 'V': 'v'}.get(t, 's' if t == 'Ljava/lang/String;' else 'o')
            self.local_names[i] = f'{p}{i}'
        return self.local_names[i]

    # -------- main
    def run(self):
        cf = self.cf
        sup = cn(cf.super_) if cf.super_ else None
        ifs = [cn(i) for i in cf.interfaces]
        for a in cf.attributes.find(name='RuntimeVisibleAnnotations'):
            for an in getattr(a, 'annotations', []) or []:
                self.emit(f'@{tn(an.type.value)}{ann(cf, an)}')
        acc = flags(cf.access_flags)
        kind = 'interface' if 'interface' in acc else 'class'
        head = '%s %s %s' % (acc, kind, self.c.simple)
        if sup and sup != 'java.lang.Object':
            head += f' extends {short(sup)}'
        if ifs:
            head += (' implements ' if kind == 'class' else ' extends ') + \
                    ', '.join(short(x) for x in ifs)
        self.emit(head + ' {')
        self.n = 1
        for f in cf.fields:
            anns = member_ann(cf, f.attributes)
            for a in anns:
                self.emit(a)
            self.emit(f'{flags(f.access_flags)} {tn(f.descriptor.value)} '
                      f'{f.name.value};')
        for m in cf.methods:
            self.emit('')
            for a in member_ann(cf, m.attributes):
                self.emit(a)
            self.method(m)
        self.n = 0
        self.emit('}')
        return '\n'.join(self.out)

    def method(self, m):
        args, ret = split_desc_args(m.descriptor.value)
        static = 'static' in flags(m.access_flags)
        names, used = [], set()
        slot = 0 if static else 1
        for a in args:
            base = argname(a)
            nm = base
            k = 2
            while nm in used:
                nm = f'{base}{k}'
                k += 1
            used.add(nm)
            names.append(nm)
            slot += sz(a)
        sig = f'{flags(m.access_flags)} {tn(ret)} {m.name.value}(' + \
              ', '.join(f'{tn(a)} {n}' for a, n in zip(args, names)) + ')'
        if not m.code:
            self.emit(sig + ';')
            return
        self.emit(sig + ' {')
        self.n = 2
        self.stack = []
        self.local_names = {}
        slot = 0
        if not static:
            self.local_names[0] = 'this'
            slot = 1
        for a, nm in zip(args, names):
            self.local_names[slot] = nm
            slot += sz(a)
        code = m.code
        ins = list(code.disassemble())
        targets = set()
        for i in ins:
            pos = i.pos
            for o in i.operands:
                if getattr(getattr(o, 'op_type', None), 'name', '') in \
                        ('JUMP_OFFSET', 'BRANCH_OFFSET') or i.mnemonic.startswith(
                        ('goto', 'if', 'jsr')):
                    pass
            if i.mnemonic in ('goto', 'jsr') or i.mnemonic.startswith('if') \
                    or i.mnemonic in ('tableswitch', 'lookupswitch', 'ret'):
                for v in jump_targets(i):
                    targets.add(v)
        self.emit(f'    // stack={code.max_stack} locals={code.max_locals} '
                  f'len={len(code.code) if hasattr(code, "code") else len(ins)}')
        for i in ins:
            pos = i.pos
            if pos in targets:
                self.emit(f'  L{pos}:')
            try:
                self.one(i)
            except Exception as e:
                self.emit(f'// ! {i.mnemonic}: {type(e).__name__}: {e}')
                while len(self.stack) > 64:
                    self.stack.pop()
        self.n = 1
        self.emit('}')

    def one(self, i):
        pos = i.pos
        mn = i.mnemonic
        cf = self.cf
        ops = i.operands
        idx = ops[0].value if ops else None
        S = self

        def cp():
            return cf.cp.get(idx)

        def const_repr():
            c = cp()
            k = getattr(c, 'key', None) or type(c).__name__ if c else 'None'
            if k == 'String':
                return repr(c.string.value)
            if k == 'ConstantClass':
                return 'class ' + short(cn(c))
            if k in ('Integer', 'Float', 'Long', 'Double'):
                return str(c.value)
            if k == 'MethodType':
                return tn(cf.cp.get(c.descriptor_index).value) if c else '?'
            return f'<{k}>'
        if mn.startswith('aconst'):
            S.push('null')
        elif mn.startswith('iconst_'):
            S.push(mn[-1])
        elif mn == 'lconst_0' or mn == 'lconst_1':
            S.push(mn[-1] + 'L')
        elif mn == 'fconst_0' or mn == 'fconst_1' or mn == 'fconst_2':
            S.push(mn[-1] + '.0f')
        elif mn == 'dconst_0' or mn == 'dconst_1':
            S.push(mn[-1] + '.0')
        elif mn in ('bipush', 'sipush'):
            S.push(str(idx))
        elif mn in ('ldc', 'ldc_w', 'ldc2_w'):
            S.push(const_repr())
        elif mn in ARRAY_LOAD:
            ix, ar = S.pop(), S.pop()
            S.push(f'{ar}[{ix}]')
        elif mn in ARRAY_STORE:
            v, ix, ar = S.pop(), S.pop(), S.pop()
            S.emit(f'{ar}[{ix}] = {v};')
        elif mn in DIRECT_LOAD or mn in DIRECT_STORE or re.match(r'^[a-z](load|store)_\d$', mn):
            is_l = 'load' in mn
            t = mn[0]
            v = int(mn[-1]) if mn[-1].isdigit() else (ops[0].value if ops else 0)
            ty = {'a': 'Ljava/lang/Object;', 'i': 'I', 'l': 'J', 'f': 'F', 'd': 'D'}[t]
            name = S.lname(v, ty)
            if is_l:
                S.push(name)
            else:
                S.emit(f'{name} = {S.pop()};')
        elif mn in ('iinc',):
            S.emit(f'{S.lname(idx, "I")} += {ops[1].value if len(ops) > 1 else 1};')
        elif mn in ('pop', 'pop2'):
            for _ in range(2 if mn == 'pop2' else 1):
                v = S.pop()
                if isinstance(v, Expr):
                    S.emit(f'{v};')
        elif mn in ('dup', 'dup_x1', 'dup_x2', 'dup2', 'dup2_x1', 'dup2_x2'):
            k = 2 if mn.startswith('dup2') else 1
            for e in list(S.stack)[-k:]:
                S.push(Expr(e) if isinstance(e, Expr) else e)
        elif mn.startswith('swap'):
            if len(S.stack) >= 2:
                S.stack[-1], S.stack[-2] = S.stack[-2], S.stack[-1]
        elif mn in ('getstatic', 'putstatic', 'getfield', 'putfield'):
            c = cp()
            nm = c.name_and_type.name.value if c else '?'
            tgt = short(cn(c.class_)) if c else '?'
            if mn == 'getstatic':
                S.push(f'{tgt}.{nm}')
            elif mn == 'getfield':
                S.push(f'{S.pop()}.{nm}')
            elif mn == 'putstatic':
                S.emit(f'{tgt}.{nm} = {S.pop()};')
            else:
                v = S.pop()
                r = S.pop()
                S.emit(f'{r}.{nm} = {v};')
        elif mn == 'new':
            c = cp()
            S.push(NEW(short(cn(c)) if c else '?'))
        elif mn in ('anewarray', 'multianewarray'):
            c = cp()
            S.emit(f'/* new {short(cn(c)) if c else "?"}[] */')
            S.push('new array')
        elif mn in ('newarray',):
            S.push('new prim array')
        elif mn == 'arraylength':
            S.push(f'{S.pop()}.length')
        elif mn.startswith('invoke'):
            self.invoke(mn, cp(), cp())
        elif mn == 'checkcast':
            S.push(f'(({short(cn(cp()))}) {S.pop()})')
        elif mn == 'instanceof':
            S.push(f'({S.pop()} instanceof {short(cn(cp()))})')
        elif mn in ('athrow',):
            S.emit(f'throw {S.pop()};')
        elif mn == 'return':
            S.emit('return;')
        elif mn.endswith('return'):
            S.emit(f'return {S.pop()};')
        elif mn.startswith('if_') or mn in ('ifnull', 'ifnonnull', 'ifeq', 'ifne',
                                           'iflt', 'ifle', 'ifgt', 'ifge'):
            self.cond(mn, pos, i)
        elif mn == 'goto':
            S.emit(f'goto L{jt(i)};')
        elif mn == 'tableswitch':
            self.sw(pos, i, 'table')
        elif mn == 'lookupswitch':
            self.sw(pos, i, 'lookup')
        elif mn in ('lcmp',):
            b, a = S.pop(), S.pop()
            S.emit(f'// lcmp {a} <=> {b}')
            S.push('cmp')
        elif mn in ('i2l','i2f','i2d','l2i','l2f','l2d','f2i','f2l','f2d','d2i','d2l','d2f','i2b','i2c','i2s'):
            CAST = {'i2l':'long','i2f':'float','i2d':'double','l2i':'int','l2f':'float',
                    'l2d':'double','f2i':'int','f2l':'long','f2d':'double','d2i':'int',
                    'd2l':'long','d2f':'float','i2b':'byte','i2c':'char','i2s':'short'}
            S.push('(%s) %s' % (CAST[mn], S.pop()))
        elif re.match(r'^i(cmp(lt|le|eq|ne|ge|gt))$', mn):
            sym = {'lt': '<', 'le': '<=', 'eq': '==', 'ne': '!=', 'ge': '>=', 'gt': '>'}
            b, a = S.pop(), S.pop()
            S.push('(%s %s %s)' % (a, sym[mn[5:]], b))
        elif re.match(r'^a(cmp(eq|ne))$', mn):
            b, a = S.pop(), S.pop()
            S.push('(%s %s %s)' % (a, '==' if mn[5:] == 'eq' else '!=', b))
        elif mn in BIN:
            b, a = S.pop(), S.pop()
            S.push(BIN[mn] % (a, b))
        elif mn in ('ineg','lneg','fneg','dneg'):
            S.push(f'(-{S.pop()})')
        elif mn in ('i2l','l2i','i2f','i2d','f2i','f2l','f2d','d2i','d2l','d2f',
                    'i2b','i2c','i2s'):
            CAST = {'i2l':'long','l2i':'int','i2f':'float','i2d':'double','f2i':'int',
                    'f2l':'long','f2d':'double','d2i':'int','d2l':'long','d2f':'float',
                    'i2b':'byte','i2c':'char','i2s':'short'}
            S.push('(%s) %s' % (CAST[mn], S.pop()))
        elif mn in ('fcmpl','fcmpg','dcmpl','dcmpg','lcmp'):
            b, a = S.pop(), S.pop()
            S.push(f'Float.compare({a}, {b})' if mn.startswith('f') else
                   f'Double.compare({a}, {b})' if mn.startswith('d') else
                   f'Long.compare({a}, {b})')
        elif mn == 'land':
            pass
        elif mn in ('ineg', 'cneg', 'fneg', 'dneg', 'lneg'):
            S.push(f'(-{S.pop()})')
        elif mn == 'nop':
            pass
        elif mn == 'monitorenter':
            S.emit(f'synchronized ({S.pop()}) {{ /* ... */ }}')
        elif mn == 'monitorexit':
            pass
        else:
            S.emit(f'// ?? {mn} (idx={idx})  stack_tail={S.stack[-2:]}')
            if ops:
                S.push(f'/* {mn} */')

    def cond(self, mn, pos, i):
        op = {'ifeq': '== 0', 'ifne': '!= 0', 'iflt': '< 0', 'ifge': '>= 0',
              'ifgt': '> 0', 'ifle': '<= 0', 'ifnull': '== null',
              'ifnonnull': '!= null'}.get(mn)
        if op:
            S = self.pop()
            self.emit(f'if ({S} {op}) goto L{jt(i)};')
        else:
            b, a = self.pop(), self.pop()
            sym = {'if_icmpeq': '==', 'if_icmpne': '!=', 'if_icmplt': '<',
                   'if_icmpge': '>=', 'if_icmpgt': '>', 'if_icmple': '<=',
                   'if_acmpeq': '==', 'if_acmpne': '!='}.get(mn, '?')
            self.emit(f'if ({a} {sym} {b}) goto L{jt(i)};')

    def sw(self, pos, i, kind):
        v = self.pop()
        raw = getattr(i, 'raw', None) or getattr(i, 'operands', None)
        self.emit(f'switch ({v}) {{')
        try:
            if kind == 'table':
                for k, t in zip(range(raw.low, raw.high + 1), raw.offsets):
                    self.emit(f'  case {k}: goto L{pos + t};')
            else:
                for k, t in zip(raw.keys, raw.offsets):
                    self.emit(f'  case {k}: goto L{pos + t};')
            self.emit(f'  default: goto L{pos + raw.default};')
        except Exception:
            self.emit('  // (switch bodies unparsed)')
        self.emit('}')

    def invoke(self, mn, c, _):
        if c is None:
            self.emit('// invoke on null cp')
            return
        k = getattr(c, 'key', None) or type(c).__name__
        if k == 'InvokeDynamic':
            return self.indy(c)
        nm = c.name_and_type.name.value
        d = c.name_and_type.descriptor.value
        owner = short(cn(c.class_))
        args, ret = split_desc_args(d)
        n = len(args)
        popped = [self.pop() for _ in range(n)]
        popped.reverse()
        call = ', '.join(popped)
        if mn in ('invokespecial', 'invokevirtual', 'invokeinterface'):
            recv = self.pop()
            if isinstance(recv, NEW):
                if nm == '<init>':
                    expr = f'new {recv.cls}({call})'
                else:
                    expr = f'{recv.cls}.{nm}({call})'
                for j, e in enumerate(self.stack):
                    if e is recv:
                        self.stack[j] = expr
                        break
                if ret != 'V':
                    self.push(expr)
                else:
                    self.emit(f'{expr};')
                return
            if nm == '<init>':
                if recv == 'this':
                    kw = 'super' if owner == self.parent else 'this'
                    self.emit(f'{kw}({call});')
                    return
                expr = f'{recv} = new {owner}({call})'
            else:
                expr = f'{recv}.{nm}({call})'
        elif mn == 'invokestatic':
            expr = f'{owner}.{nm}({call})'
        else:
            expr = f'{nm}({call})   // {mn}'
        if ret == 'V':
            self.emit(f'{expr};')
        else:
            self.push(Expr(expr))

    def indy(self, c):
        nt = c.name_and_type
        nm = nt.name.value
        d = nt.descriptor.value
        args, ret = split_desc_args(d)
        bsm_idx = c.bootstrap_method_attr_index
        b = None
        for a in self.cf.attributes.find(name='BootstrapMethods'):
            try:
                bms = getattr(a, 'bootstrap_methods', None) or list(a)
                b = bms[bsm_idx]
            except Exception:
                b = None
        bs = 'lambda'
        if b is not None:
            try:
                mr = self.cf.cp.get(b.method_handle.reference_index)
                bs = f"{short(cn(mr.class_))}.{mr.name_and_type.name.value}"
            except Exception:
                pass
        popped = [self.pop() for _ in range(len(args))]
        popped.reverse()
        self.push(f'[{bs}: {nm}({", ".join(popped)})]')


def argname(desc):
    """Give a parameter a readable name from its type."""
    t = tn(desc)
    t = t.replace('[]', 'Arr')
    t = re.sub(r'[^A-Za-z0-9_]', '', t)
    if t in ('void',):
        t = 'v'
    special = {'MinecraftClient': 'mc', 'ClientPlayerEntity': 'player',
               'World': 'world', 'LivingEntity': 'entity', 'Entity': 'entity',
               'PlayerEntity': 'player', 'BlockPos': 'pos', 'ItemStack': 'stack',
               'String': 's', 'StringBuilder': 'sb', 'Identifier': 'id',
               'Matrix4f': 'mat', 'RenderLayer': 'layer', 'Vec3d': 'vec'}
    base = special.get(t, t[:1].lower() + t[1:])
    return base or 'a'



ARRAY_LOAD = {'iaload', 'laload', 'faload', 'daload', 'aaload', 'baload', 'caload', 'saload'}
ARRAY_STORE = {'iastore', 'lastore', 'fastore', 'dastore', 'aastore', 'bastore',
               'castore', 'sastore'}
DIRECT_LOAD = {'iload', 'lload', 'fload', 'dload', 'aload'}
DIRECT_STORE = {'istore', 'lstore', 'fstore', 'dstore', 'astore'}

BIN = {'iadd': '%s + %s', 'ladd': '%s + %s', 'fadd': '%s + %s', 'dadd': '%s + %s', 'isub': '%s - %s', 'lsub': '%s - %s', 'fsub': '%s - %s', 'dsub': '%s - %s', 'imul': '%s * %s', 'lmul': '%s * %s', 'fmul': '%s * %s', 'dmul': '%s * %s', 'idiv': '%s / %s', 'ldiv': '%s / %s', 'fdiv': '%s / %s', 'ddiv': '%s / %s', 'irem': '%s %% %s', 'lrem': '%s %% %s', 'frem': '%s %% %s', 'drem': '%s %% %s', 'iand': '%s & %s', 'land': '%s & %s', 'ior': '%s | %s', 'lor': '%s | %s', 'ixor': '%s ^ %s', 'lxor': '%s ^ %s', 'ishl': '%s << %s', 'lshl': '%s << %s', 'ishr': '%s >> %s', 'lshr': '%s >> %s', 'iushr': '%s >>> %s', 'lushr': '%s >>> %s'}


class Expr(str):
    """A stack value that came from a method call (has side effects)."""
    def __new__(cls, txt):
        return str.__new__(cls, txt)


class NEW(str):
    def __new__(cls, c):
        s = str.__new__(cls, f'new {c}{{}}')
        s.cls = c
        return s


def short(n):
    return n.split('$')[-1] if False else n


def flags(fl):
    d = fl.to_dict() if hasattr(fl, 'to_dict') else {}
    out = []
    for k, v in (('acc_public', 'public'), ('acc_private', 'private'),
                 ('acc_protected', 'protected'), ('acc_static', 'static'),
                 ('acc_final', 'final'), ('acc_synchronized', 'synchronized'),
                 ('acc_abstract', 'abstract'), ('acc_native', 'native'),
                 ('acc_interface', 'interface'), ('acc_synthetic', '/*syn*/'),
                 ('acc_bridge', '/*bridge*/'), ('acc_varargs', '/*vararg*/'),
                 ('acc_enum', 'enum'), ('acc_annotation', '@interface')):
        if d.get(k):
            out.append(v)
    return ' '.join(x for x in out if x not in ('public',))


def branch_ops(i):
    """Absolute targets of a branch instruction."""
    out = []
    for o in i.operands:
        ot = getattr(o, 'op_type', None)
        if getattr(ot, 'name', '') == 'BRANCH' and isinstance(o.value, int):
            out.append(i.pos + o.value)
    return out


def jt(i):
    t = branch_ops(i)
    return t[0] if t else 0


def jump_targets(i):
    out = branch_ops(i)
    try:
        r = i.raw
        d = getattr(r, 'default', None)
        if isinstance(d, int):
            out.append(i.pos + d)
        offs = getattr(r, 'offsets', None)
        if isinstance(offs, (list, tuple)):
            out += [i.pos + x for x in offs]
    except Exception:
        pass
    return [x for x in out if isinstance(x, int) and x >= 0]


def ann(cf, a):
    parts = []
    for e in a.evalues:
        parts.append(f'{e.name.value} = {val(cf, e.value)}')
    return '(' + ', '.join(parts) + ')' if parts else ''


def val(cf, v):
    k = getattr(v, 'key', None) or type(v).__name__
    if k == 'ArrayValue':
        return '{' + ', '.join(val(cf, x) for x in v.values) + '}'
    if k == 'AnnotationValue':
        return '@' + tn(v.annotation.type.value) + ann(cf, v.annotation)
    if k == 'StringValue':
        return repr(v.const_value_index.value)
    if k == 'ClassValue':
        return tn(v.name_index.value) + '.class'
    if k == 'EnumValue':
        return f"{tn(v.type_name.value)}.{v.const_name.value}"
    for nm in ('const_value_index', 'value'):
        if hasattr(v, nm):
            c = getattr(v, nm)
            if isinstance(c, int) and c in cf.cp:
                cc = cf.cp[c]
                return str(getattr(cc, 'value', getattr(cc, 'string', c)))
            return str(c)
    return k


def member_ann(cf, attrs):
    out = []
    for a in attrs.find(name='RuntimeVisibleAnnotations'):
        for an in getattr(a, 'annotations', []) or []:
            out.append(f'@{tn(an.type.value)}' + ann(cf, an))
    return out


def render(path):
    return Cls(path).name, Decomp(Cls(path)).run()


def decompile_package(prefix=None, outdir=OUT):
    n = 0
    for base, _, files in os.walk(JAR):
        for fn in files:
            if not fn.endswith('.class'):
                continue
            rel = os.path.relpath(os.path.join(base, fn), JAR).replace(os.sep, '/')
            if prefix and not rel.startswith(prefix):
                continue
            if not rel.startswith(FIRST_PARTY):
                continue
            try:
                name, src = render(rel)
            except Exception as e:
                src = f'// FAILED: {e!r}'
                name = rel
            pkg = name.rsplit('/', 1)
            d = os.path.join(outdir, *(pkg[0].split('/'))) if len(pkg) > 1 else outdir
            os.makedirs(d, exist_ok=True)
            with open(os.path.join(d, pkg[-1] + '.java'), 'w') as fh:
                fh.write(src + '\n')
            n += 1
    return n


if __name__ == '__main__':
    a = sys.argv[1:]
    if not a or a[0] == 'all':
        os.makedirs(OUT, exist_ok=True)
        print('wrote', decompile_package(a[1] if len(a) > 1 else None), 'files ->', OUT)
    elif a[0] == 'tree':
        for r in sorted(os.listdir(JAR)):
            pass
    elif a[0] == 'cls':
        rel = a[1].replace('.', '/') + '.class'
        print(Decomp(Cls(rel)).run())
    elif a[0] == 'raw':
        c = Cls(a[1].replace('.', '/') + '.class')
        m = a[2] if len(a) > 2 else None
        d = Decomp(c)
        for mm in c.cf.methods:
            if m and mm.name.value != m:
                continue
            d.n = 0
            d.stack = []
            d.local_names = {}
            d.method(mm)
            print('\n'.join(d.cur))
