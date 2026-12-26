#!/usr/bin/env python3
"""Generate the Dusk visual assets (totem/pearl/sword reskins, custom glint
textures, custom skins) plus their item-model JSONs.

The original client shipped these as hand-made textures; they are recreated
procedurally here (pixel templates + per-variant palettes) so the JAR is
self-contained. Run from the repo root; safe to re-run.
"""
import colorsys
import json
import math
import os

from PIL import Image, ImageDraw

BASE = os.path.join(os.path.dirname(__file__), "..", "mod/src/main/resources/assets/eradicate")


def save(img, *parts):
    path = os.path.join(BASE, *parts)
    os.makedirs(os.path.dirname(path), exist_ok=True)
    img.save(path)
    return path


def rgb(h, s, v):
    r, g, b = colorsys.hsv_to_rgb((h % 360) / 360.0, max(0.0, min(1.0, s)), max(0.0, min(1.0, v)))
    return (int(r * 255), int(g * 255), int(b * 255))


def shade(c, f):
    return tuple(max(0, min(255, int(v * f))) for v in c)


# --------------------------------------------------------------------- totems

TOTEM_LABELS = [
    'Rose Eclipse', 'Frostbite', 'Deep Sea', 'Black Gold', 'Dusk Rose',
    'Pink Lemonade', 'Blue Ice', 'Snow Ghost', 'Ruby Glow', 'Lavender',
    'Lilac Dawn', 'Hot Pink', 'Amethyst', 'Garnet', 'Purple', 'Orchid',
    'Sky Blue', 'Sapphire', 'Copper', 'Blush', 'Ocean', 'Emerald', 'Aqua',
    'Magenta', 'Peach', 'Honey', 'Ember', 'Purple Haze', 'Bubblegum',
    'Cotton Candy', 'Glacier', 'Rainbow Eyes', 'Moonstone', 'Sunburst',
    'Gold Mask', 'Holiday', 'Shadow Iris', 'Dark Ruby',
]

# (hue, sat) per label, hand-tuned to the names; accents derived below.
TOTEM_HUES = [
    (340, .55), (200, .45), (190, .65), (45, .15), (335, .45),
    (320, .5), (205, .55), (210, .18), (350, .8), (260, .35),
    (270, .4), (325, .75), (265, .6), (0, .65), (270, .65),
    (290, .5), (200, .6), (225, .7), (25, .6), (350, .35),
    (195, .65), (145, .6), (185, .55), (315, .75), (25, .55),
    (45, .75), (18, .8), (275, .45), (315, .55), (320, .4),
    (205, .35), (0, .0), (220, .15), (35, .85), (45, .8),
    (130, .5), (255, .3), (348, .7),
]


def totem_image(primary, secondary, accent, rainbow=False):
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    px = img.load()
    shape = {}

    def put(x, y, c):
        if 0 <= x < 16 and 0 <= y < 16:
            shape[(x, y)] = c

    def rect(x0, y0, x1, y1, c):
        for y in range(y0, y1 + 1):
            for x in range(x0, x1 + 1):
                put(x, y, c)

    P, S, A = primary, secondary, accent
    # crown + head
    rect(4, 1, 11, 1, A)
    rect(3, 2, 12, 7, P)
    rect(3, 6, 12, 7, shade(P, .82))
    rect(5, 2, 10, 2, shade(P, 1.12))
    # face: eyes + mouth
    for ex in (5, 10):
        put(ex, 4, A if not rainbow else rgb(ex * 40, .9, .95))
        put(ex, 5, A if not rainbow else rgb(ex * 40 + 40, .9, .8))
    rect(7, 6, 8, 6, shade(P, .6))
    # ears / side fins
    rect(2, 3, 2, 5, S)
    rect(13, 3, 13, 5, S)
    # body robe (trapezoid)
    for y in range(8, 13):
        inset = 1 if y < 10 else 0
        rect(4 + inset, y, 11 - inset, y, P if y < 12 else shade(P, .8))
    rect(7, 9, 8, 10, A)          # chest gem
    put(7, 10, shade(A, .75))
    # arms
    rect(2, 8, 3, 11, S)
    rect(12, 8, 13, 11, S)
    rect(2, 11, 3, 11, shade(S, .75))
    rect(12, 11, 13, 11, shade(S, .75))
    # base
    rect(4, 13, 11, 13, S)
    rect(5, 14, 10, 14, shade(S, .8))
    # outline pass
    outline = (24, 18, 16, 255)
    for (x, y) in list(shape.keys()):
        for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)):
            n = (x + dx, y + dy)
            if n not in shape and 0 <= n[0] < 16 and 0 <= n[1] < 16:
                shape[n] = outline
    for (x, y), c in shape.items():
        px[x, y] = c if len(c) == 4 else c + (255,)
    return img


def make_totems():
    for i, label in enumerate(TOTEM_LABELS):
        h, s = TOTEM_HUES[i]
        primary = rgb(h, s, .62)
        secondary = rgb(h, min(1, s + .1), .38)
        accent = rgb((h + 160) % 360, .75, .8)
        low = label.lower()
        if 'black gold' in low:
            primary, secondary, accent = (28, 26, 30), (52, 48, 52), (255, 190, 70)
        elif 'gold mask' in low or 'honey' in low:
            primary, secondary, accent = (240, 180, 60), (170, 120, 35), (255, 230, 150)
        elif 'snow ghost' in low:
            primary, secondary, accent = (232, 240, 248), (170, 190, 210), (140, 220, 255)
        elif 'moonstone' in low:
            primary, secondary, accent = (205, 215, 235), (140, 155, 190), (190, 240, 255)
        elif 'shadow iris' in low:
            primary, secondary, accent = (45, 40, 70), (70, 60, 110), (150, 130, 255)
        elif 'holiday' in low:
            primary, secondary, accent = (180, 40, 40), (30, 120, 60), (255, 210, 80)
        img = totem_image(primary, secondary, accent, rainbow=('rainbow' in low))
        save(img, "textures", "item", f"totem_{i:02d}.png")
        write_item_model(f"totem_{i:02d}", "minecraft:item/generated", f"totem_{i:02d}")


# --------------------------------------------------------------------- pearls

PEARL_LABELS = ['P03', 'P04', 'P09', 'P10', 'P12', 'P13', 'P18', 'P20',
                'P23', 'P27', 'P33', 'P40', 'P42', 'P63', 'P75']
PEARL_HUES = [275, 35, 200, 320, 160, 210, 190, 255, 340, 25, 130, 300, 55, 215, 265]


def pearl_image(hue):
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    px = img.load()
    cx = cy = 7.5
    for y in range(16):
        for x in range(16):
            dx, dy = x - cx, y - cy
            d = math.sqrt(dx * dx + dy * dy)
            if d > 7.4:
                continue
            nz = math.sqrt(max(0.0, 7.4 * 7.4 - d * d)) / 7.4
            light = 0.35 + 0.65 * max(0.0, (-dx * .6 - dy * .8) / max(d, .001) * (1 - nz) + nz * .8)
            swirl = 0.82 + 0.18 * math.sin(x * 1.7 + y * 2.3 + d * 1.5)
            base = rgb(hue, .72, .55 * light * swirl * 1.6)
            if d < 2.2 and dx < 0 and dy < 0:
                base = shade(base, 1.9)
            px[x, y] = base + (255,)
    return img


def make_pearls():
    for i, hue in enumerate(PEARL_HUES):
        save(pearl_image(hue), "textures", "item", f"pearl_{i:02d}.png")
        write_item_model(f"pearl_{i:02d}", "minecraft:item/generated", f"pearl_{i:02d}")


# --------------------------------------------------------------------- swords

SWORD_VARIANTS = [  # (blade, edge, guard, grip, gem)
    ((190, 150, 255), (235, 220, 255), (120, 90, 200), (60, 40, 90), (255, 140, 255)),   # Amethyst
    ((255, 180, 90), (255, 230, 170), (200, 110, 40), (90, 50, 25), (255, 90, 60)),      # Sunfire
    ((170, 230, 255), (235, 250, 255), (110, 170, 220), (50, 80, 110), (160, 255, 240)),  # Frost
]


def sword_image(blade, edge, guard, grip, gem):
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    px = img.load()

    def put(x, y, c):
        if 0 <= x < 16 and 0 <= y < 16:
            px[x, y] = c + (255,)

    # Anti-diagonal from tip (15,0) to pommel (0,15); t = distance from tip.
    for t in range(16):
        bx, by = 15 - t, t
        if t <= 6:      # blade, two px wide (tapered near tip)
            put(bx, by, blade)
            put(bx, by + 1, edge)
            if t >= 2:
                put(bx - 1, by, shade(blade, .8))
        elif t <= 7:    # guard cross
            for k in range(-2, 3):
                put(bx + (1 if k > 0 else -1 if k < 0 else 0),
                    by + (1 if k > 0 else -1 if k < 0 else 0), guard)
            put(bx, by, guard)
        elif t <= 13:   # grip
            put(bx, by, grip)
            put(bx + 1, by, shade(grip, 1.35) if t % 2 else grip)
        else:           # pommel gem
            put(bx, by, gem)
            put(bx, by + 1, gem)
    return img


def make_swords():
    for i, (b, e, g, gr, gem) in enumerate(SWORD_VARIANTS):
        save(sword_image(b, e, g, gr, gem), "textures", "item", f"sword_{i}.png")
        write_item_model(f"sword_{i}", "minecraft:item/handheld", f"sword_{i}")


# --------------------------------------------------------------------- glints

GLINTS = {  # filename -> base colour (rainbow handled specially)
    'aqua': (0, 220, 255), 'borealis_xxvi': (110, 255, 190), 'copper': (255, 140, 60),
    'fancy': (255, 185, 235), 'fire': (255, 120, 40), 'galaxy': (175, 125, 255),
    'gamma': (195, 255, 120), 'golden': (255, 210, 80), 'ice': (190, 240, 255),
    'jade': (80, 255, 170), 'mirror': (235, 245, 255), 'pink': (255, 140, 200),
    'purple_default': (185, 105, 255), 'rainbow': None, 'scarlet_crimson': (255, 60, 85),
    'shockblue': (80, 145, 255), 'summer': (255, 230, 125), 'sunset': (255, 140, 95),
}


def glint_image(color):
    size = 256
    img = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    px = img.load()
    for y in range(size):
        for x in range(size):
            phase = ((x + y * 2) % 128) / 128.0
            band = max(0.0, 1.0 - abs(phase - .5) * 2.0)          # triangle band
            band = band * band
            sparkle = 1.0 if ((x * 37 + y * 91) % 997) < 3 else 0.0
            a = min(1.0, band * .85 + sparkle * .5)
            if a <= .01:
                continue
            if color is None:
                c = rgb((x + y) % 360, .8, .75)
            else:
                c = color
            px[x, y] = c + (int(a * 255),)
    return img


def make_glints():
    for name, color in GLINTS.items():
        save(glint_image(color), "textures", "misc", f"glint_{name}.png")


# --------------------------------------------------------------------- skins

SKIN_VARIANTS = [  # (skin, hair, shirt, pants, shoes, accent)
    ((196, 150, 116), (38, 30, 52), (70, 55, 130), (35, 33, 52), (22, 20, 30), (150, 130, 255)),   # Nightfall
    ((215, 170, 130), (120, 74, 40), (240, 140, 50), (70, 90, 140), (160, 100, 60), (255, 200, 80)),  # Solar
    ((225, 190, 160), (200, 230, 245), (120, 180, 220), (90, 120, 170), (240, 248, 255), (170, 240, 255)),  # Glacier
]


def skin_image(skin, hair, shirt, pants, shoes, accent):
    img = Image.new("RGBA", (64, 64), (0, 0, 0, 0))
    d = ImageDraw.Draw(img)

    def region(x, y, w, h, c):
        d.rectangle([x, y, x + w - 1, y + h - 1], fill=c + (255,))

    def limb(x, y, upper, lower, foot):
        # top, bottom, right, front, left, back (4px wide faces, 12 tall)
        region(x + 4, y, 4, 4, shade(upper, 1.12))
        region(x + 8, y, 4, 4, shade(upper, .7))
        region(x, y + 4, 4, 12, shade(upper, .92))
        region(x + 4, y + 4, 4, 12, upper)
        region(x + 8, y + 4, 4, 12, shade(upper, .85))
        region(x + 12, y + 4, 4, 12, shade(upper, .78))
        region(x + 4, y + 12, 4, 4, foot)
        region(x + 8, y + 12, 4, 4, shade(foot, .8))

    # head + hat
    region(8, 0, 8, 8, shade(skin, 1.15))
    region(16, 0, 8, 8, shade(skin, .65))
    region(0, 8, 8, 8, shade(skin, .9))
    region(8, 8, 8, 8, skin)
    region(16, 8, 8, 8, shade(skin, .85))
    region(24, 8, 8, 8, shade(skin, .8))
    region(40, 0, 8, 8, shade(hair, 1.1))
    region(48, 0, 8, 8, shade(hair, .65))
    region(32, 8, 8, 8, shade(hair, .9))
    region(48, 8, 8, 8, shade(hair, .85))
    region(56, 8, 8, 8, shade(hair, .8))
    # hair fringe on front top rows
    region(40, 8, 8, 3, hair)
    region(32, 8, 8, 2, shade(hair, .95))
    region(56, 8, 8, 5, hair)
    # face (front head at 8,8)
    for ex in (10, 13):
        region(ex, 12, 2, 1, (255, 255, 255))
        region(ex, 12, 1, 1, accent)
    region(11, 14, 2, 1, shade(skin, .55))
    # torso
    region(20, 16, 8, 4, shade(shirt, 1.12))
    region(28, 16, 8, 4, shade(shirt, .7))
    region(16, 20, 4, 12, shade(shirt, .9))
    region(20, 20, 8, 12, shirt)
    region(28, 20, 4, 12, shade(shirt, .85))
    region(32, 20, 8, 12, shade(shirt, .8))
    region(23, 24, 2, 3, accent)
    # arms: sleeve upper, skin lower, hand
    limb(40, 16, shirt, skin, skin)
    limb(32, 48, shirt, skin, skin)
    # recolour lower arm halves to skin tone
    for (x, y) in [(40, 20), (44, 20), (48, 20), (52, 20),
                   (32, 52), (36, 52), (40, 52), (44, 52)]:
        region(x, y + 6, 4, 6, skin)
    # legs: pants + shoes
    limb(4, 16, pants, pants, shoes)
    limb(16, 48, pants, pants, shoes)
    return img


def make_skins():
    for i, v in enumerate(SKIN_VARIANTS):
        save(skin_image(*v), "textures", "entity", f"skin_{i}.png")


# --------------------------------------------------------------------- models

def write_item_model(name, parent, texture):
    """items/<name>.json (client item def) + models/item/<name>.json."""
    items_dir = os.path.join(BASE, "items")
    models_dir = os.path.join(BASE, "models", "item")
    os.makedirs(items_dir, exist_ok=True)
    os.makedirs(models_dir, exist_ok=True)
    with open(os.path.join(items_dir, f"{name}.json"), "w") as f:
        json.dump({"model": {"type": "minecraft:model", "model": f"eradicate:item/{name}"}}, f, indent=2)
        f.write("\n")
    with open(os.path.join(models_dir, f"{name}.json"), "w") as f:
        json.dump({"parent": parent, "textures": {"layer0": f"eradicate:item/{texture}"}}, f, indent=2)
        f.write("\n")


if __name__ == "__main__":
    make_totems()
    make_pearls()
    make_swords()
    make_glints()
    make_skins()
    print("assets written to", BASE)
