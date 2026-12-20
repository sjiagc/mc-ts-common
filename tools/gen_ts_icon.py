"""Draws the 16x16 icon of the recipe book's TS tab: the letters "TS" in gold, with serifs, a soft highlight on top
and a dark brown outline so they read on the tab's grey.

It is also the mod's logo in the mod list: the same pixels scaled up LOGO_SCALE times.

Run from the project root:  python tools/gen_ts_icon.py
Writes src/main/resources/assets/ts/textures/item/ts.png (16x16)
   and src/main/resources/ts_common.png (256x256, the iconFile in neoforge.mods.toml)
"""
import os
import struct
import zlib

W = H = 16
LOGO_SCALE = 16
CLEAR = (0, 0, 0, 0)
OUTLINE = (74, 40, 16, 255)
# Gold, light at the top of the letters and deeper towards the bottom
GOLD = [
    (255, 236, 150, 255),  # highlight
    (255, 214, 92, 255),
    (246, 186, 52, 255),
    (222, 150, 34, 255),
    (190, 118, 24, 255),
]

# The letter shapes, X = gold. T: a top bar with serifs that dip at both ends, a stem and a footed base.
# S: a round S with a terminal on its top right and bottom left.
LETTERS = [
    "................",
    "................",
    ".XXXXXXX..XXXX..",
    ".XXXXXXX.XXXXXX.",
    ".X.XXX.X.XX..XX.",
    "...XXX...XX.....",
    "...XXX...XXXX...",
    "...XXX....XXXX..",
    "...XXX......XXX.",
    "...XXX.......XX.",
    "...XXX...XX..XX.",
    "...XXX...XXXXXX.",
    "..XXXXX...XXXX..",
    "................",
    "................",
    "................",
]

assert len(LETTERS) == H and all(len(row) == W for row in LETTERS)

fill = [[c == "X" for c in row] for row in LETTERS]
top = min(y for y in range(H) if any(fill[y]))
bottom = max(y for y in range(H) if any(fill[y]))

img = [[CLEAR] * W for _ in range(H)]
# Outline: every empty pixel touching a letter pixel, diagonals included
for y in range(H):
    for x in range(W):
        if fill[y][x]:
            continue
        if any(0 <= y + dy < H and 0 <= x + dx < W and fill[y + dy][x + dx]
               for dy in (-1, 0, 1) for dx in (-1, 0, 1)):
            img[y][x] = OUTLINE
# Letters: a vertical gold gradient, with the top edge of each stroke picked out in the highlight colour
for y in range(H):
    for x in range(W):
        if not fill[y][x]:
            continue
        shade = 1 + round((y - top) / max(1, bottom - top) * (len(GOLD) - 2))
        if y == 0 or not fill[y - 1][x]:
            shade = 0
        img[y][x] = GOLD[shade]


def write_png(path, rows):
    raw = b"".join(b"\x00" + bytes(c for px in row for c in px) for row in rows)

    def chunk(kind, data):
        return struct.pack(">I", len(data)) + kind + data + struct.pack(">I", zlib.crc32(kind + data) & 0xFFFFFFFF)

    png = b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", struct.pack(">IIBBBBB", len(rows[0]), len(rows), 8, 6, 0, 0, 0)) \
        + chunk(b"IDAT", zlib.compress(raw, 9)) + chunk(b"IEND", b"")
    with open(path, "wb") as f:
        f.write(png)


ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
write_png(os.path.join(ROOT, "src/main/resources/assets/ts/textures/item/ts.png"), img)
print("wrote ts.png")

# Nearest-neighbour upscale, so the logo keeps the icon's crisp pixels
logo = [[px for px in row for _ in range(LOGO_SCALE)] for row in img for _ in range(LOGO_SCALE)]
write_png(os.path.join(ROOT, "src/main/resources/ts_common.png"), logo)
print("wrote ts_common.png")
