#!/usr/bin/env python3
"""Turn a yarn mapping file into a markdown report of intermediary -> Yarn names.

    python3 tools/mapping-report.py mappings.tiny report.md class_332 class_329 ...

Used by ``.github/workflows/probe.yml``. The Java client is written against Yarn
names, and guessing them is how a mod ends up with ``### NOT FOUND`` in the
compiler output; this script turns the mapping jar yarn publishes into a table
that can be pasted into ``docs/03-MIXINS.md`` and checked against the sources in
``decompiled/``. Handles tiny v1 (yarn's ``-tiny.gz``) and tiny v2 (the ``-v2`` /
``-mergedv2`` jars).
"""

from __future__ import annotations

import sys
from collections import defaultdict

# DrawContext methods the decompiled client actually calls, most-used first. The
# report resolves these by id so the port can copy the Yarn name directly.
DRAW_CONTEXT_METHODS = [
    "method_51448", "method_51449", "method_51441", "method_51439", "method_51438",
    "method_51436", "method_51435", "method_51434", "method_51433", "method_51432",
    "method_51431", "method_51430", "method_51428", "method_51427", "method_51426",
    "method_51425", "method_51424", "method_51423", "method_51422", "method_51421",
    "method_47367", "method_47366", "method_47365", "method_47364", "method_47363",
    "method_47362", "method_47361", "method_47360", "method_25294", "method_25293",
    "method_25292", "method_1745",
]

# Only these get a full member dump; the rest are resolved by class name alone.
DETAIL_CLASSES = {
    "class_332": "DrawContext",
    "class_329": "MinecraftClient",
    "class_327": "InGameHud",
    "class_757": "Screen",
    "class_746": "KeyBinding",
    "class_634": "Identifier",
    "class_2893": "Keybindings",
}

MAX_DUMP = 90


def parse(path: str):
    """Return (format, classes, members). members maps (owner, name) -> info."""
    classes: dict[str, str] = {}
    members: dict[tuple[str, str], tuple[str, str, str]] = {}
    fmt = None
    header = ""
    with open(path, encoding="utf-8", errors="replace") as handle:
        for raw in handle:
            line = raw.rstrip("\n")
            if not line or line.startswith("#"):
                continue
            fields = line.split("\t")
            if fields[0] == "v1":
                fmt = "v1"
                header = line
                continue
            if fields[0] == "tiny" and len(fields) > 1 and fields[1] == "v2":
                fmt = "v2"
                header = line
                continue
            if fmt == "v1":
                kind = fields[0]
                if kind == "c" and len(fields) >= 3:
                    classes[fields[1]] = fields[-1]
                elif kind in ("f", "m") and len(fields) >= 5:
                    members[(fields[1], fields[2])] = (
                        "method" if kind == "m" else "field",
                        fields[4],
                        fields[3],
                    )
            elif fmt == "v2":
                kind = fields[0]
                if kind == "c" and len(fields) >= 3:
                    classes[fields[1]] = fields[-1]
                elif kind in ("1", "2") and len(fields) >= 5:
                    members[(fields[1], fields[2])] = (
                        "method" if kind == "1" else "field",
                        fields[4],
                        fields[3],
                    )
            else:
                # Unknown header: recover by looking for the intermediary column.
                for index, value in enumerate(fields):
                    if value.startswith("class_"):
                        classes[value] = fields[-1]
                        break
    return fmt or "unknown", header, classes, members


def fence(text: str) -> str:
    return "```\n" + text.rstrip() + "\n```" if text.strip() else "```\n(empty)\n```"


def column_table(rows: list[list[str]]) -> str:
    if not rows:
        return "(nothing matched)"
    widths = [max(len(row[i]) for row in rows) for i in range(len(rows[0]))]
    lines = []
    for pos, row in enumerate(rows):
        lines.append("  ".join(cell.ljust(widths[i]) for i, cell in enumerate(row)).rstrip())
        if pos == 0:
            lines.append("  ".join("-" * width for width in widths))
    return "\n".join(lines)


def main(argv: list[str]) -> int:
    if len(argv) < 3:
        print(__doc__)
        return 2
    source, target = argv[1], argv[2]
    wanted = argv[3:]

    fmt, header, classes, members = parse(source)
    by_owner: dict[str, list[tuple[str, str, str, str]]] = defaultdict(list)
    for (owner, name), (kind, named, desc) in members.items():
        by_owner[owner].append((kind, name, named, desc))
    for entries in by_owner.values():
        entries.sort()

    out: list[str] = ["## Verified intermediary → Yarn names", ""]
    out.append(f"- Mapping format: `{fmt}`")
    out.append(f"- Header: `{header[:90] or '(none)'}`")
    out.append(f"- Classes resolved: {len(classes)} · members resolved: {len(members)}")
    out.append("")

    rows = [["intermediary", "Yarn", "simple name"]]
    missing = []
    for cls in wanted:
        named = classes.get(cls)
        if named:
            rows.append([cls, named, named.rsplit("/", 1)[-1]])
        else:
            missing.append(cls)
    out.append("### Classes")
    out.append(fence(column_table(rows)))
    out.append("")
    if missing:
        out.append(f"**Not found in this mapping file:** `{'`, `'.join(missing)}`")
        out.append("")

    out.append("### DrawContext (class_332) — the calls the renderer makes")
    drows = [["intermediary", "Yarn", "descriptor"]]
    unresolved = []
    for method in DRAW_CONTEXT_METHODS:
        info = members.get(("class_332", method))
        if info:
            drows.append([method, info[1], info[2] if len(info) > 2 else ""])
        else:
            unresolved.append(method)
    out.append(fence(column_table(drows)))
    if unresolved:
        out.append(f"_{len(unresolved)} of {len(DRAW_CONTEXT_METHODS)} ids absent from this "
                   f"mapping file (new/renamed in 1.21.9+): `{'`, `'.join(unresolved)}`_")
    out.append("")

    for cls, label in DETAIL_CLASSES.items():
        entries = sorted(by_owner.get(cls, []))
        if not entries:
            continue
        out.append(f"### Full member list — {label} (`{cls}` → {classes.get(cls, '???')})")
        mrows = [["kind", "intermediary", "Yarn", "descriptor"]]
        for kind, name, named, desc in entries[:MAX_DUMP]:
            mrows.append([kind, name, named, desc])
        out.append(fence(column_table(mrows)))
        if len(entries) > MAX_DUMP:
            out.append(f"_{len(entries) - MAX_DUMP} more members omitted._")
        out.append("")

    body = "\n".join(out)
    with open(target, "w", encoding="utf-8") as handle:
        handle.write(body[:60000])
    print(f"{fmt}: {len(classes)} classes, {len(members)} members -> {target} ({len(body)} chars)")
    return 0


if __name__ == "__main__":
    sys.exit(main(sys.argv))
