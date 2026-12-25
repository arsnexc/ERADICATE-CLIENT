#!/usr/bin/env python3
"""Print the interface catalogue summary (used by CI and the release notes)."""
import json
import sys
from collections import Counter

path = sys.argv[1] if len(sys.argv) > 1 else 'ui/src/data/modules.json'
d = json.load(open(path, encoding='utf-8'))
mods = d['modules']
kinds = Counter(s['kind'] for m in mods for s in m['settings'])
print(f"modules   {len(mods)}")
print(f"settings  {sum(len(m['settings']) for m in mods)}")
print(f"groups    {sum(len(m['sections']) for m in mods)}")
print(f"categories {dict(Counter(m['category'] for m in mods))}")
print(f"controls  {dict(kinds)}")
if len(mods) != 106 or len({m['id'] for m in mods}) != len(mods):
    sys.exit('catalogue is not 106 unique modules')
