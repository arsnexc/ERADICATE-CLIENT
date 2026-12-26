#!/usr/bin/env python3
"""Re-emit javac errors from a Gradle build log as GitHub Actions annotations.

Usage: python3 tools/ci-errors.py <build.log>
Prints up to 30 `::error file=...,line=...::` workflow commands (including
the `symbol:` detail line when javac provides one), plus the log tail as
plain annotations, so failures are readable without downloading run logs.
"""

import re
import sys

ERROR_RE = re.compile(r".*/(mod/src/[^:]+\.java):(\d+): error: (.*)")


def main() -> None:
    path = sys.argv[1] if len(sys.argv) > 1 else "build.log"
    try:
        lines = open(path, encoding="utf-8", errors="replace").read().splitlines()
    except OSError as exc:
        print(f"::error::could not read {path}: {exc}")
        return

    shown = 0
    for i, line in enumerate(lines):
        match = ERROR_RE.match(line)
        if not match:
            continue
        extra = ""
        for j in range(i + 1, min(i + 4, len(lines))):
            if "symbol:" in lines[j]:
                extra = " | " + lines[j].strip()
                break
        print(f"::error file={match.group(1)},line={match.group(2)}::{match.group(3)}{extra}")
        shown += 1
        if shown >= 30:
            break

    print("::error::--- build log tail ---")
    for line in lines[-12:]:
        print(f"::error::tail: {line}")


if __name__ == "__main__":
    main()
