# 10 — Tooling: how this analysis was built, and how to reproduce it

## Why custom tooling was necessary

The sandbox had **no JVM** (`java: command not found`), and outbound network access is limited to
`github.com`, `codeload.github.com`, `api.github.com`, `registry.npmjs.org`, `pypi.org`,
`files.pythonhosted.org`. That ruled out every practical decompiler path:

| Attempt | Result |
|---|---|
| `curl` the Drive file directly | ❌ `SSL_ERROR_SYSCALL` — `drive.google.com` not reachable |
| Vineflower / CFR / JADX (Java binaries) | ❌ no JRE, and GitHub release assets (`objects.githubusercontent.com`, `release-assets.githubusercontent.com`) are blocked |
| Install a JDK (`apt`, `install-jdk`, `jdk4py`) | ❌ `deb.debian.org`/Adoptium/JetBrains unreachable |
| `pip install jawa` into the system Python | ❌ PEP 668; needed a venv |
| `raw.githubusercontent.com` | ❌ blocked |

What worked: the Drive connector staged the file into the workspace (its `download_file` with
`return_download_url` writes the bytes to `google_drive/<name>` rather than returning a URL), and
**`jawa` from PyPI** provided a class-file reader. Everything above the reader is hand-written.

One catch worth knowing: **jawa 2.2.0's API differs from its documentation.** `ClassFile` exposes
`this`/`super_`/`constants`/`attributes` (not `this_class`/`constant_pool`), fields and methods are
non-indexable tables, `CodeAttribute` exposes `.disassemble()` yielding `Instruction` namedtuples
(`mnemonic, opcode, operands, pos`), `AttributeTable.find()` takes keyword-only args, and
**`RuntimeVisible/InvisibleAnnotations` are returned as `UnknownAttribute` with raw bytes.**
`tools/` handles all of that.

## Pipeline

```
Drive file ──▶ google_drive/*.jar ──▶ work/jar/ ──▶ work/index.json ──▶ registry.json
     (connector)      (unzip)          (classes)    (jre.py index)      (registry.py)
                                          │              mixins.json ◀── (mixins.py)
                                          ├────────────▶ settings.json ◀─ (settings.py)
                                          ├────────────▶ registrations.json
                     work/decompiled/  ◀── (decomp.py all)        716 pseudo-.java files
                                          │
                     docs/01-MODULES.md  ◀┴─ (dossier.py)   per-module tables
                     docs/03-MIXINS.md   ◀── (reports.py)   injection map
                     docs/11-CLASS-INVENTORY.md ◀─ (reports.py)
                     docs/04-RENDER.md   ◀── (renderdoc.py) pipelines + GLSL headers + assets
```

## The tools

### `tools/jre.py` — inspection Swiss-army knife
```
jre.py index                       # all classes → work/index.json (members, annotations, cp strings, refs)
jre.py dump  dev.sober.modules.Fly # one class, full bytecode dump
jre.py dump  dev/sober/modules     # whole package
jre.py strings dev.sober.modules   # constant-pool strings per class
jre.py grep --call MinecraftClient # who calls X    (--str regex | --ann | --field | --class)
```

### `tools/decomp.py` — the pseudo-decompiler (the important one)
A from-scratch **stack-simulating** JVM bytecode → Java renderer (~700 lines, no dependencies but
`jawa`). It is what makes 68,675 lines of readable output possible without a JVM.

What it reconstructs:
- class header (access flags, `extends`, `implements`, class annotations)
- fields with descriptors rendered as Java types (`tn()` descriptor→type)
- **parameters named from their types** (`class_310` → `mc`, `class_746` → `player`, `String` → `s`)
  and local variables named by slot+kind (`o1`, `i2`, `f3`, `l4`)
- operand-stack simulation collapsing instruction sequences into expressions:
  `new`/`dup`/`invokespecial` → `new Foo(a, b)` (via an identity-tracked `NEW` marker),
  `getfield`/`getstatic` → `recv.name`, all arithmetic/comparisons/casts/array load-store → infix
  expressions, `checkcast`/`instanceof` → casts
- **`Expr` wrapper so a value-returning call followed by `pop` is still emitted as a statement**
  (without this, `this.modules.add(m);` silently vanishes — a bug that initially hid the whole
  registration flow)
- correct **branch targets** resolved from jawa's `OperandTypes.BRANCH` relative offsets → `L<offset>:`
  labels, plus `tableswitch`/`lookupswitch` case bodies
- `invokedynamic` → `[bootstrapName: method(args)]` so lambdas stay traceable
- `invokespecial <init>` on `this` → `super(...)` / `this(...)`

Modes: `all [package]`, `cls <dotted.name>`, `raw <cls> [method]`.

```
$ .venv/bin/python tools/decomp.py all
wrote 716 files -> work/decompiled          # 1.5 s, zero failures
```

**Known limits (deliberate).** No control-flow structuring: `if`/`goto` stay as labelled jumps, so
loops appear as `goto L22` rather than `for`. Array-initialiser fills and fluent setter chains read a
little noisily. No dead-code elimination or constant folding. This is enough to recover *what* code
does; it is not a substitute for `vineflower` output if you can run a JVM.

### `tools/registry.py` — module extraction
Finds every class whose supertype chain reaches `Module`/`BusModule`/`SoberModule`/`ScWidget`, then
**stack-simulates the constructor only up to the first `invokespecial <init>` of a different class**,
so the recovered tuple is exactly the `super(...)` arguments rather than every constant in the method
(early attempts mixed in inner-`new` constants and produced wrong names). Result: **106 modules** with
`id`, display `name`, `description`, `category`, plus `base` and `superInitOwner`.

### `tools/settings.py` — option surface
Same simulation, but records **every** `*Setting`/`*Option` constructor call in every method, keeping
the constant arguments (label, help text, default, min, max, choice list). **502 constructions across
107 classes.** This is where the verbatim help strings in the docs come from.

### `tools/mixins.py` — injection map
`@Mixin`/`@Inject` are `RetentionPolicy.CLASS`, so they live in `RuntimeInvisibleAnnotations`, which
jawa does not parse. This tool **decodes the JVM annotation attribute from raw bytes itself**
(JVMS §4.7: `u1 tag` + `u2 index`, tags `B C D F I J S Z s c e @ [`) and pairs it with the 12 mixin
config JSONs. Output: 124 classes, 162 injectors, with `@At value/target/shift`, `ordinal`, `expect`,
`callees`, `constants`.

### `tools/modules.py`, `tools/xref.py`, `tools/dossier.py`, `tools/reports.py`, `tools/renderdoc.py`
`modules.py` = base class-file index + superclass chain walking (imported by the others).
`xref.py` = `callers / callees / usedby / new / ann / strings / impl / ext / list` over constant pools —
this is how "who calls `ModuleManager.add`" and "who references `HttpClient`" get answered in one line.
`dossier.py`/`reports.py`/`renderdoc.py` = the document generators.

## Reproducing

```bash
cd ERADICATE-CLIENT
python3 -m venv .venv && .venv/bin/pip install jawa
unzip -o "google_drive/SOBER CLIENT FREE (ACTIVITIY) YEPESTEIN.jar" -d work/jar

./.venv/bin/python tools/decomp.py all          # decompiled/
./.venv/bin/python tools/registry.py            # work/registry.json
./.venv/bin/python tools/settings.py            # work/settings.json
./.venv/bin/python tools/mixins.py              # work/mixins.json
./.venv/bin/python tools/dossier.py             # docs/01-MODULES.md
./.venv/bin/python tools/reports.py             # docs/03-MIXINS.md + docs/11-CLASS-INVENTORY.md
./.venv/bin/python tools/renderdoc.py           # docs/04-RENDER.md
```

Whole pipeline: **under 5 seconds**.

## Verified numbers

| Metric | Value | How checked |
|---|---|---|
| SHA/size | `d05e1f324162eceaa94eaf5fb6aa652f` · 58,725,783 B | `md5sum` |
| Zip entries | 1,771 | `unzip -l` |
| `.class` files | 767 total = 716 first-party (`dev/sober` 444, `dusk` 272) + 51 `org/lwjgl/nanovg` | `find` |
| Decompile coverage | 716/716 files, 68,675 lines, **0 parse failures** | `grep -c "FAILED:"` → 0 |
| Unparsed opcodes | 0 (`// ??` count) | `grep -rho "// ??"` |
| Modules | 106 (COMBAT 22, MOVEMENT 24, DONUT 16, VISUALS 12, CLIENT 11, BASE_FINDING 8, DONUT_MACROS 1, CONFIG 1, EMODES 1, unresolved 10) | `registry.py` |
| Settings | 502 constructions | `settings.py` |
| Mixins | 124 classes / 162 injectors / 12 configs | `mixins.py` vs `fabric.mod.json` |
| Debug info | **none** — 0 methods have `LocalVariableTable`, and no `LineNumberTable` | checked across all of `dev/sober/modules` |
| Manifest | **absent**; no signatures | `unzip -l` |

The last row explains a lot about the output quality: **local variable names and line numbers are
gone**, so `decompiled/` uses synthetic local names. Class, field, method names and all string
constants survive intact — which is why the module names, help text and descriptions came through
perfectly.

## The one thing this analysis cannot do

Static analysis proves **what code exists and what it calls**. It cannot prove **what the server sends
back**, nor that a mixin resolved against real Minecraft 1.21.11 intermediary names at runtime
(`net/minecraft/class_310`, `method_1551`, …). Names like `class_634 → ClientPlayNetworkHandler` in
these docs were recovered from the jar's *own* self-describing evidence — readable mixin class names
(`ClientPlayerEntityMixin → class_746`, `GameRendererAccessor → class_757`,
`LightStorageAccessor → class_3560`) and call-shape inference (`class_310.method_1551()` +
`field_1724` ⇒ `MinecraftClient.getInstance().player`). Where a mapping was not independently
confirmable, the doc shows the intermediary id and describes the role instead of asserting a Yarn name.
