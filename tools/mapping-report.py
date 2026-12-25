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

import re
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


CLASS_RE = re.compile(r"^class_\d+$")
MEMBER_RE = re.compile(r"^(method|field)_\d+$")
DESC_RE = re.compile(r"^[\[(].*[\])]$")
INTER_RE = re.compile(r"^(class|method|field)_\d+$")
IDENT_RE = re.compile(r"^[A-Za-z_$][\w$]*$")


def first_matching(fields, pattern):
    for value in fields:
        if pattern.match(value):
            return value
    return None


def last(fields):
    return fields[-1] if fields else ""


def named_for_class(fields, inter: str) -> str:
    """Class lines carry a qualified internal name: c <inter> <path>."""
    for value in reversed(fields):
        if value and value != inter and ("/" in value or "." in value):
            return value
    tail = [v for v in fields if v and v != inter]
    return tail[-1] if tail else "### NO NAME"


def named_for_member(fields, inter: str) -> str:
    """Member lines are <owner> <inter> <desc> <named> [ <argIndex> <argName> ]*.

    Walk back over complete argument pairs first, then take the last column that
    is a plain identifier and is not itself an intermediary token.
    """
    tail = list(fields)
    while len(tail) >= 2 and tail[-2].isdigit() and IDENT_RE.match(tail[-1]):
        del tail[-2:]
    for value in reversed(tail):
        if not value or value == inter:
            continue
        if INTER_RE.match(value):
            continue
        if IDENT_RE.match(value):
            return value
    tail = [v for v in tail if v and v != inter and not INTER_RE.match(v)]
    return tail[-1] if tail else "### NO NAME"


def parse(path: str):
    """Return (format, classes, members). members maps (owner, name) -> info.

    The columns are located by pattern rather than by fixed index: yarn's tiny
    output has shipped with an official/intermediary/named header, which shifts
    every column, and an index-based reader silently resolves nothing.
    """
    classes: dict[str, str] = {}
    members: dict[tuple[str, str], tuple[str, str, str]] = {}
    fmt = None
    header = ""
    current = None
    with open(path, encoding="utf-8", errors="replace") as handle:
        for raw in handle:
            line = raw.rstrip("\n")
            if not line or line.startswith("#"):
                continue
            fields = line.split("\t")
            head = fields[0]
            if head == "v1":
                fmt, header = "v1", line
                continue
            if head == "tiny" and len(fields) > 1 and fields[1] == "v2":
                fmt, header = "v2", line
                continue
            kind = head
            if kind == "c":
                inter = first_matching(fields, CLASS_RE)
                if inter:
                    classes[inter] = named_for_class(fields, inter)
                    current = inter
                continue
            if kind in ("f", "m", "1", "2"):
                inter = first_matching(fields, MEMBER_RE)
                owner = first_matching(fields, CLASS_RE) or current
                if inter and owner:
                    members[(owner, inter)] = (
                        "method" if kind in ("m", "1") else "field",
                        named_for_member(fields, inter),
                        first_matching(fields, DESC_RE) or "",
                    )
                continue
            # an indented continuation line (tiny v1 members hang off their class)
            inter = first_matching(fields, MEMBER_RE)
            if inter and current:
                members[(current, inter)] = (
                    "method" if inter.startswith("method_") else "field",
                    named_for_member(fields, inter),
                    first_matching(fields, DESC_RE) or "",
                )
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
    out.append("### Raw sample (tabs shown as ⇥)")
    out.append("```")
    with open(source, encoding="utf-8", errors="replace") as handle:
        for index, line in enumerate(handle):
            if index >= 14:
                break
            out.append(line.rstrip("\n").replace("\t", " ⇥ ")[:150])
    out.append("```")
    out.append("")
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
