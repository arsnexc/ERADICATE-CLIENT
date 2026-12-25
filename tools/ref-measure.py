#!/usr/bin/env python3
"""Measure a UI screenshot the way the reference was measured.

    python3 tools/ref-measure.py shot.png               # probe one image
    python3 tools/ref-measure.py ref.png shot.png       # probe and diff

The reference screenshot is 3077x1860 at device-pixel-ratio 2, so every number
this script prints is halved into CSS pixels before it is reported. The tokens
in ui/src/styles/tokens.css are set from this output; if a rendered shot drifts
from the reference, this says by how much and where.

Requires pillow + numpy (pip install pillow numpy).
"""

from __future__ import annotations

import collections
import sys

try:
    from PIL import Image
except ImportError:  # pragma: no cover
    print("pip install pillow numpy", file=sys.stderr)
    raise


def rgb(h: str) -> tuple[int, int, int]:
    h = h.lstrip('#')
    return (int(h[0:2], 16), int(h[2:4], 16), int(h[4:6], 16))


def hexof(c) -> str:
    return '#%02x%02x%02x' % (c[0], c[1], c[2])


def luminance(c) -> float:
    return (c[0] + c[1] + c[2]) / 3.0


def probe(path: str, dpr: float = 2.0) -> dict:
    im = Image.open(path).convert('RGB')
    w, h = im.size
    px = im.load()
    out: dict = {'size': (w, h), 'dpr': dpr}

    # ---- palette: the reference is 96% two greys and contains no hue at all
    q = collections.Counter()
    sat = collections.Counter()
    for y in range(0, h, 3):
        for x in range(0, w, 3):
            c = px[x, y]
            q[(c[0] // 8 * 8, c[1] // 8 * 8, c[2] // 8 * 8)] += 1
            r, g, b = c
            if max(r, g, b) - min(r, g, b) > 24 and max(r, g, b) > 60:
                sat[hexof(c)] += 1
    total = sum(q.values())
    out['palette'] = [(hexof(c), 100.0 * n / total) for c, n in q.most_common(10)]
    out['coloured_share'] = 100.0 * sum(sat.values()) / total
    out['colours_top'] = sat.most_common(5)

    # ---- canvas gradient down the middle of the page
    prof = []
    last = None
    for y in range(0, h, 4):
        c = hexof(px[w // 2, y])
        if c != last:
            prof.append((round(y / dpr), c))
            last = c
    out['canvas_profile'] = prof[:40]

    def runs(pred, y=None, x=None, lo=0, hi=None):
        """contiguous runs of pixels matching pred along a row or a column"""
        hi = hi if hi is not None else (w if y is not None else h)
        got, start = [], None
        for i in range(lo, hi):
            c = px[i, y] if y is not None else px[x, i]
            ok = pred(c)
            if ok and start is None:
                start = i
            elif not ok and start is not None:
                if i - start >= 6:
                    got.append((start, i - start))
                start = None
        if start is not None and hi - start >= 6:
            got.append((start, hi - start))
        return got

    # ---- switch: the widest run of track grey (#272727) on any row
    def near(t, tol):
        return lambda c: all(abs(c[i] - t[i]) <= tol for i in range(3))

    def pill_height(x, y, pred, lo, ln):
        """how tall the shape is at the middle of a run: a slider track is ~6px,
        a toggle pill ~45px. without this the probe reports slider halves."""
        mid = x + ln // 2
        top = y
        while top > 0 and pred(px[mid, top - 1]):
            top -= 1
        bot = y
        while bot < h - 1 and pred(px[mid, bot + 1]):
            bot += 1
        return bot - top + 1

    off = []
    on = []
    for y in range(0, h, 3):
        track = near((39, 39, 39), 7)
        white = near((255, 255, 255), 8)
        for start, ln in runs(track, y=y, lo=int(w * 0.15)):
            if 40 <= ln <= 110 and pill_height(start, y, track, start, ln) >= 24:
                off.append((start, y, ln))
        for start, ln in runs(white, y=y, lo=int(w * 0.15)):
            if 40 <= ln <= 110 and pill_height(start, y, white, start, ln) >= 24:
                on.append((start, y, ln))
    # a run at an arbitrary row clips the thumb, so re-measure each candidate at the
    # shape's own vertical centre: outer width = the whole pill, inner = the thumb
    def at_centre(cand, pred, other):
        x, y, ln = cand
        mid = y
        top = mid
        while top > 0 and pred(px[mid, top - 1]):
            top -= 1
        bot = mid
        while bot < h - 1 and pred(px[mid, bot + 1]):
            bot += 1
        yc = (top + bot) // 2
        limit = int(60 * dpr)          # nothing pill-shaped is wider than ~48 css
        left = x
        while left > x - limit and left > 0 and (pred(px[left - 1, yc]) or other(px[left - 1, yc])):
            left -= 1
        right = x + ln
        while right < x + ln + limit and right < w - 1 and (pred(px[right + 1, yc]) or other(px[right + 1, yc])):
            right += 1
        thumb = 0
        i = left
        while i < right:
            if other(px[i, yc]):
                j = i
                while j < right and other(px[j, yc]):
                    j += 1
                thumb = max(thumb, j - i)
                i = j
            i += 1
        return (left, yc, right - left + 1, thumb)

    grey = near((90, 90, 90), 18)          # the reference's off thumb is #5a5a5a
    black = near((4, 4, 4), 10)            # its on thumb is #000000; #121212 card must not match
    best = max(off, key=lambda t: t[2]) if off else None
    out['switch_off'] = at_centre(best, near((39, 39, 39), 7), grey) if best else None
    best = max(on, key=lambda t: t[2]) if on else None
    out['switch_on'] = at_centre(best, near((255, 255, 255), 8), black) if best else None

    # ---- ink levels: brightest greys that actually carry text
    inks = collections.Counter()
    for y in range(0, h, 2):
        for x in range(0, w, 2):
            c = px[x, y]
            l = luminance(c)
            if l > 70 and max(c) - min(c) < 12:
                inks[hexof(c)] += 1
    out['ink'] = [k for k, _ in inks.most_common(12)]

    # ---- surfaces: sampled where the chrome is not, at quarter-level resolution.
    # the whole-image palette mode is useless here: which of page/card wins depends on
    # how much of the frame the cards happen to fill, not on whether the tones match.
    def surface(x0: int, y0: int, x1: int, y1: int) -> str | None:
        if x1 * dpr >= w or y1 * dpr >= h:
            return None
        c: collections.Counter = collections.Counter()
        for y in range(int(y0 * dpr), int(y1 * dpr), 2):
            for x in range(int(x0 * dpr), int(x1 * dpr), 2):
                v = px[x, y]
                c[hexof((v[0] // 4 * 4, v[1] // 4 * 4, v[2] // 4 * 4))] += 1
        return c.most_common(1)[0][0] if c else None

    out['page'] = surface(4, 100, 12, 900)
    out['page_right'] = surface(1520, 100, 1536, 900)
    out['card'] = surface(470, 300, 520, 420)
    out['card_right'] = surface(1180, 300, 1230, 420)
    out['canvas'] = out['page'] or (out['palette'][0][0] if out['palette'] else None)
    return out


def css(v, dpr):
    return round(v / dpr, 1) if isinstance(v, (int, float)) else v


def show(tag: str, m: dict) -> None:
    dpr = m['dpr']
    print(f"\n=== {tag}  {m['size'][0]}x{m['size'][1]} (dpr {dpr}) ===")
    print("page         :", m.get('page'), " card:", m.get('card'), " page(right):", m.get('page_right'))
    print("palette      :", ", ".join(f"{c} {p:.1f}%" for c, p in m['palette'][:6]))
    print("coloured px  :", f"{m['coloured_share']:.3f}% of the image", m['colours_top'][:3])
    print("ink ramp     :", " ".join(m['ink'][:8]))
    for key, label in (('switch_off', 'switch off '), ('switch_on', 'switch on  ')):
        got = m.get(key)
        if got:
            x, y, ln, th = got
            print(f"{label}    : pill w {css(ln, dpr)} css, thumb w {css(th, dpr)} css, at y {css(y, dpr)} css")
    prof = m['canvas_profile']
    if prof:
        print("canvas ramp  :", " -> ".join(f"{y}:{c}" for y, c in prof[:5]))


def main(argv):
    if len(argv) < 2:
        print(__doc__)
        return 2
    a = probe(argv[1])
    show(argv[1], a)
    if len(argv) > 2:
        b = probe(argv[2])
        show(argv[2], b)
        print("\n=== deviation (reference -> render) ===")
        for key, label in (('page', 'page tone (left margin)'), ('page_right', 'page tone (right margin)'),
                           ('card', 'card fill (left column)'), ('card_right', 'card fill (right column)')):
            print(f"  {label:26s}: {a.get(key)} -> {b.get(key)}"
                  f"  {'OK' if a.get(key) == b.get(key) else 'DIFF'}")
        # the reference's only chroma is the player skin in its avatar, so the rule
        # is "no more hue than the reference", not "the same amount of hue"
        extra = b['coloured_share'] - a['coloured_share']
        verdict = 'OK' if extra <= 0.02 else f"DIFF +{extra:.3f}% {b['colours_top'][:3]}"
        print(f"  coloured pixels: {a['coloured_share']:.3f}% -> {b['coloured_share']:.3f}%   {verdict}")
        # NOTE: this is a raw pixel run, not a pill width. the track colour stops where
        # the thumb begins and the thumb's own tone varies with antialiasing, so these
        # numbers only say "a pill of track colour exists near this row". The switch's
        # real geometry is measured in the browser and lives in shots/tokens.json
        # (elements.sw / elements.swThumb), which is what box-diff should be read against.
        for key, label in (('switch_off', 'off track run'), ('switch_on', 'on track run')):
            ga, gb = a.get(key), b.get(key)
            va = css(ga[2], a['dpr']) if ga else 'none'
            vb = css(gb[2], b['dpr']) if gb else 'none'
            print(f"  {label:16s}: {va} -> {vb} css  (informational; see tokens.json)")
    return 0


if __name__ == '__main__':
    sys.exit(main(sys.argv))
