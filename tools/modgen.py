#!/usr/bin/env python3
"""Generate the mod's Java module catalogue from the web catalogue.

Reads ui/src/data/modules.json (itself generated from the client jar by
tools/uigen.py) and writes the matching Java source under
mod/src/client/java/io/eradicate/client/catalog/Catalogue.java, so the
in-game ClickGUI carries exactly the same 130 modules / 557 settings —
ids, labels, help text, sections, defaults, ranges and options — as the
web interface. Re-run after every catalogue change:

    python3 tools/modgen.py

The mod build workflow (.github/workflows/mod.yml) re-runs this script
and fails if the committed Catalogue.java differs.
"""

import json
import pathlib

ROOT = pathlib.Path(__file__).resolve().parent.parent
SRC = ROOT / "ui" / "src" / "data" / "modules.json"
OUT = (ROOT / "mod" / "src" / "client" / "java" / "io" / "eradicate"
       / "client" / "catalog" / "Catalogue.java")


def java_str(s) -> str:
    """A safe Java string literal for arbitrary catalogue text."""
    if s is None:
        s = ""
    raw = str(s).encode("utf-16-be", "surrogatepass")
    parts = ['"']
    for i in range(0, len(raw), 2):
        unit = int.from_bytes(raw[i:i + 2], "big")
        ch = chr(unit)
        if ch == '"':
            parts.append('\\"')
        elif ch == "\\":
            parts.append("\\\\")
        elif unit == 0x0A:
            parts.append("\\n")
        elif unit == 0x0D:
            parts.append("\\r")
        elif unit == 0x09:
            parts.append("\\t")
        elif 0x20 <= unit < 0x7F:
            parts.append(ch)
        else:
            parts.append(f"\\u{unit:04x}")
    parts.append('"')
    return "".join(parts)


def num(x) -> str:
    """Java double literal."""
    return repr(float(x))


def setting_expr(s: dict) -> str:
    label = java_str(s.get("label", ""))
    help_ = java_str(s.get("help", ""))
    section = java_str(s.get("section", ""))
    kind = s.get("kind")
    if kind == "toggle":
        return (f"new Setting.BooleanSetting({label}, {help_}, {section}, "
                f"{'true' if s.get('default') else 'false'})")
    if kind == "slider":
        mn = float(s.get("min", 0))
        mx = float(s.get("max", 100))
        st = float(s.get("step", 1))
        dv = float(s.get("default", mn))
        return (f"new Setting.DoubleSetting({label}, {help_}, {section}, "
                f"{num(dv)}, {num(mn)}, {num(mx)}, {num(st)})")
    if kind == "range":
        mn = float(s.get("min", 0))
        mx = float(s.get("max", 100))
        st = float(s.get("step", 1))
        default = s.get("default") or [mn, mx]
        lo, hi = float(default[0]), float(default[1])
        return (f"new Setting.RangeSetting({label}, {help_}, {section}, "
                f"{num(lo)}, {num(hi)}, {num(mn)}, {num(mx)}, {num(st)})")
    if kind == "select":
        options = ", ".join(java_str(o) for o in s.get("options", []))
        return (f"new Setting.EnumSetting({label}, {help_}, {section}, "
                f"{java_str(s.get('default', ''))}, List.of({options}))")
    if kind == "color":
        return (f"new Setting.ColorSetting({label}, {help_}, {section}, "
                f"{java_str(s.get('default', '#ffffff'))}, {num(s.get('alpha', 1.0))})")
    if kind in ("text", "item"):
        return (f"new Setting.TextSetting({label}, {help_}, {section}, "
                f"{java_str(s.get('default', ''))}, {java_str(s.get('placeholder', ''))}, "
                f"{'true' if kind == 'item' else 'false'})")
    if kind == "key":
        return (f"new Setting.KeySetting({label}, {help_}, {section}, "
                f"{java_str(s.get('default', ''))})")
    raise ValueError(f"unknown setting kind: {kind!r} in {label}")


def main() -> None:
    data = json.loads(SRC.read_text(encoding="utf-8"))
    modules = data["modules"]
    lines = []
    lines.append("package io.eradicate.client.catalog;")
    lines.append("")
    lines.append("import io.eradicate.client.module.ClientModule;")
    lines.append("import io.eradicate.client.module.Setting;")
    lines.append("")
    lines.append("import java.util.ArrayList;")
    lines.append("import java.util.List;")
    lines.append("")
    lines.append("/**")
    lines.append(" * GENERATED FILE - produced by tools/modgen.py from ui/src/data/modules.json")
    lines.append(" * (itself generated from the client jar by tools/uigen.py). Do not edit by hand;")
    lines.append(" * change the catalogue and re-run: python3 tools/modgen.py")
    lines.append(" */")
    lines.append("public final class Catalogue {")
    lines.append("")
    lines.append("    private Catalogue() {")
    lines.append("    }")
    lines.append("")
    lines.append("    public static List<ClientModule> build() {")
    lines.append("        List<ClientModule> out = new ArrayList<>();")
    total_settings = 0
    for m in modules:
        settings = m.get("settings", [])
        total_settings += len(settings)
        if settings:
            exprs = ", ".join(setting_expr(s) for s in settings)
            settings_arg = f"List.of({exprs})"
        else:
            settings_arg = "List.of()"
        lines.append(
            f"        out.add(new ClientModule({java_str(m['id'])}, {java_str(m['name'])}, "
            f"{java_str(m['category'])}, {java_str(m.get('description', ''))}, {settings_arg}));"
        )
    lines.append("        return out;")
    lines.append("    }")
    lines.append("}")
    lines.append("")
    OUT.parent.mkdir(parents=True, exist_ok=True)
    OUT.write_text("\n".join(lines), encoding="utf-8")
    print(f"wrote {OUT.relative_to(ROOT)}: {len(modules)} modules, {total_settings} settings")


if __name__ == "__main__":
    main()
