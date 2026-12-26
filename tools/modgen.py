#!/usr/bin/env python3
"""Port-parity report for the Minecraft 26.2 mod.

The mod ships real module classes reconstructed from the original client
(under mod/src/client/java/dev/sober/** and mod/src/client/java/dusk/**),
registered in io.eradicate.client.module.Modules. This tool checks that
every module in the web catalogue (ui/src/data/modules.json, itself
generated from the jar by tools/uigen.py) has a ported class file in the
mod, and reports the count. It is informational while the port is in
progress and reaches 130/130 when complete:

    python3 tools/modgen.py
"""

import json
import pathlib
import sys

ROOT = pathlib.Path(__file__).resolve().parent.parent
SRC = ROOT / "ui" / "src" / "data" / "modules.json"
JAVA_ROOT = ROOT / "mod" / "src" / "client" / "java"


def ported_file(klass: str) -> pathlib.Path:
    # Inner classes (dev/sober/Foo$Bar) live in the outer class file.
    outer = klass.split("$")[0]
    return JAVA_ROOT / (outer + ".java")


def main() -> None:
    data = json.loads(SRC.read_text(encoding="utf-8"))
    modules = data["modules"]
    missing = []
    for module in modules:
        klass = module.get("klass") or ""
        if not klass or not ported_file(klass).exists():
            missing.append(f"{module['id']} ({klass or 'no klass'})")
    print(f"mod port parity: {len(modules) - len(missing)}/{len(modules)} modules ported")
    for entry in missing:
        print(f"  missing: {entry}")
    if missing:
        print("port still in progress", file=sys.stderr)
        sys.exit(0)  # informational until the port completes; keep CI green


if __name__ == "__main__":
    main()
