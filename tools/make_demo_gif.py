"""Generates docs/assets/demo.gif - an animated walkthrough of Image Swaper.

Usage:  python tools/make_demo_gif.py      (requires Pillow)
"""
import math
import os
from PIL import Image, ImageDraw, ImageFont

W, H = 360, 640          # output size
S = 2                    # supersampling factor
FW, FH = W * S, H * S

BG = (11, 13, 18)
CARD_BG = (24, 27, 36)
TEXT = (236, 238, 245)
MUTED = (140, 146, 165)
GREEN = (52, 211, 153)
RED = (248, 113, 113)
INDIGO = (129, 140, 248)

FONT_DIR = "C:/Windows/Fonts/"


def font(size, bold=False):
    name = "segoeuib.ttf" if bold else "segoeui.ttf"
    try:
        return ImageFont.truetype(FONT_DIR + name, size * S)
    except OSError:
        return ImageFont.load_default()


F_TITLE = font(18, True)
F_SMALL = font(12)
F_SMALL_B = font(12, True)
F_BTN = font(11, True)
F_STAMP = font(30, True)
F_BIG = font(22, True)
F_CAP = font(14, True)

SCENES = [
    ((255, 154, 90), (99, 102, 241), (36, 30, 80)),    # sunset
    ((96, 165, 250), (16, 185, 129), (20, 60, 70)),    # sky & hills
    ((244, 114, 182), (139, 92, 246), (60, 30, 90)),   # pink dusk
    ((253, 224, 71), (251, 146, 60), (110, 50, 20)),   # golden
    ((45, 212, 191), (59, 130, 246), (15, 50, 90)),    # ocean
]

# (photo index, direction)  +1 = keep (right), -1 = delete (left)
PLAN = [(0, +1), (1, -1), (2, -1), (3, +1)]

CARD_W, CARD_H = 292 * S, 400 * S
CARD_X, CARD_Y = (FW - CARD_W) // 2, 96 * S


def lerp(a, b, t):
    return a + (b - a) * t


def ease(t):
    return 1 - (1 - t) ** 3


def mix(c1, c2, t):
    return tuple(int(lerp(a, b, t)) for a, b in zip(c1, c2))


def photo(idx, w, h):
    top, bottom, mountain = SCENES[idx % len(SCENES)]
    img = Image.new("RGB", (w, h))
    d = ImageDraw.Draw(img)
    for y in range(h):
        d.line([(0, y), (w, y)], fill=mix(top, bottom, y / h))
    r = int(w * 0.13)
    sx, sy = int(w * (0.28 + 0.12 * (idx % 3))), int(h * 0.28)
    d.ellipse([sx - r, sy - r, sx + r, sy + r], fill=(255, 245, 210))
    base = int(h * 0.72)
    d.polygon([(0, base), (w * 0.25, h * 0.45), (w * 0.5, base), (w * 0.72, h * 0.52),
               (w, base), (w, h), (0, h)], fill=mountain)
    d.rectangle([0, int(h * 0.86), w, h], fill=mix(mountain, (0, 0, 0), 0.35))
    return img


def rounded_mask(w, h, r):
    m = Image.new("L", (w, h), 0)
    ImageDraw.Draw(m).rounded_rectangle([0, 0, w - 1, h - 1], r, fill=255)
    return m


def make_card(idx, dx_norm):
    """dx_norm: -1..1 drag progress (sign = direction). Returns RGBA card."""
    card = Image.new("RGBA", (CARD_W, CARD_H), (0, 0, 0, 0))
    ph = photo(idx, CARD_W, CARD_H).convert("RGBA")
    card.paste(ph, (0, 0), rounded_mask(CARD_W, CARD_H, 26 * S))
    d = ImageDraw.Draw(card)
    # bottom info chip
    d.rounded_rectangle([14 * S, CARD_H - 52 * S, 176 * S, CARD_H - 16 * S], 12 * S, fill=(0, 0, 0, 120))
    d.text((24 * S, CARD_H - 47 * S), f"IMG_{2041 + idx}.jpg", font=F_SMALL_B, fill=TEXT)
    d.text((24 * S, CARD_H - 31 * S), "2.4 MB  \u2022  Camera", font=F_SMALL, fill=MUTED)
    # stamp
    p = min(abs(dx_norm) * 1.6, 1.0)
    if p > 0.05:
        col = GREEN if dx_norm > 0 else RED
        label = "KEEP" if dx_norm > 0 else "DELETE"
        tint = Image.new("RGBA", (CARD_W, CARD_H), col + (int(70 * p),))
        card.paste(tint, (0, 0), rounded_mask(CARD_W, CARD_H, 26 * S))
        sw = int(d.textlength(label, font=F_STAMP)) + 36 * S
        sh = 52 * S
        stamp = Image.new("RGBA", (sw, sh), (0, 0, 0, 0))
        sd = ImageDraw.Draw(stamp)
        sd.rounded_rectangle([0, 0, sw - 1, sh - 1], 12 * S, outline=col + (int(255 * p),), width=4 * S)
        sd.text((18 * S, 3 * S), label, font=F_STAMP, fill=col + (int(255 * p),))
        stamp = stamp.rotate(14 if dx_norm < 0 else -14, expand=True, resample=Image.BICUBIC)
        sx = 18 * S if dx_norm > 0 else CARD_W - stamp.width - 18 * S
        card.alpha_composite(stamp, (sx, 26 * S))
    # border
    ImageDraw.Draw(card).rounded_rectangle([0, 0, CARD_W - 1, CARD_H - 1], 26 * S,
                                           outline=(255, 255, 255, 40), width=S)
    return card


def draw_button(d, cx, cy, label, color, glow, kind):
    r = int(27 * S * (1 + 0.14 * glow))
    fill = mix((30, 33, 44), color, 0.55 * glow)
    d.ellipse([cx - r, cy - r, cx + r, cy + r], fill=fill, outline=color, width=2 * S)
    c = color if glow < 0.5 else (255, 255, 255)
    k = 9 * S
    lw = 3 * S
    if kind == "keep":
        d.line([(cx - k, cy), (cx - k * 0.3, cy + k * 0.7), (cx + k, cy - k * 0.7)], fill=c, width=lw, joint="curve")
    elif kind == "delete":
        d.line([(cx - k * 0.8, cy - k * 0.8), (cx + k * 0.8, cy + k * 0.8)], fill=c, width=lw)
        d.line([(cx - k * 0.8, cy + k * 0.8), (cx + k * 0.8, cy - k * 0.8)], fill=c, width=lw)
    else:  # undo
        d.arc([cx - k, cy - k, cx + k, cy + k], 200, 500, fill=c, width=lw)
        d.polygon([(cx - k - 2 * S, cy - 2 * S), (cx - k + 7 * S, cy - 9 * S), (cx - k + 8 * S, cy + 3 * S)], fill=c)
    tw = d.textlength(label, font=F_BTN)
    d.text((cx - tw / 2, cy + 36 * S), label, font=F_BTN, fill=MUTED)


def centered(d, y, text, f, fill):
    tw = d.textlength(text, font=f)
    d.text(((FW - tw) / 2, y), text, font=f, fill=fill)


def base_frame(reviewed, queued, caption=None, cap_color=INDIGO, glow=(0, 0, 0)):
    img = Image.new("RGBA", (FW, FH), BG + (255,))
    d = ImageDraw.Draw(img)
    # top bar
    d.text((20 * S, 22 * S), "Image Swaper", font=F_TITLE, fill=TEXT)
    d.text((20 * S, 48 * S), f"Photo {min(reviewed + 1, 5)} of 5  \u2022  {max(5 - reviewed, 0)} left",
           font=F_SMALL, fill=MUTED)
    # queue badge
    bw = 78 * S
    d.rounded_rectangle([FW - bw - 20 * S, 26 * S, FW - 20 * S, 52 * S], 13 * S,
                        fill=(60, 28, 32), outline=RED, width=S)
    d.text((FW - bw - 8 * S, 29 * S), f"Queue {queued}", font=F_SMALL_B, fill=RED)
    # progress bar
    d.rounded_rectangle([20 * S, 74 * S, FW - 20 * S, 78 * S], 2 * S, fill=(40, 44, 58))
    if reviewed:
        d.rounded_rectangle([20 * S, 74 * S, 20 * S + (FW - 40 * S) * reviewed / 5, 78 * S], 2 * S, fill=INDIGO)
    # buttons
    by = 560 * S
    draw_button(d, FW // 2 - 90 * S, by, "Undo", INDIGO, glow[0], "undo")
    draw_button(d, FW // 2, by, "Delete", RED, glow[1], "delete")
    draw_button(d, FW // 2 + 90 * S, by, "Keep", GREEN, glow[2], "keep")
    # caption pill
    if caption:
        tw = d.textlength(caption, font=F_CAP) + 30 * S
        x0 = (FW - tw) / 2
        d.rounded_rectangle([x0, 508 * S - 4 * S, x0 + tw, 508 * S + 26 * S], 15 * S,
                            fill=mix(BG, cap_color, 0.18), outline=cap_color, width=S)
        d.text((x0 + 15 * S, 508 * S - 1 * S), caption, font=F_CAP, fill=cap_color)
    return img


def compose(reviewed, queued, idx, dx_norm=0.0, caption=None, cap_color=INDIGO, glow=(0, 0, 0)):
    img = base_frame(reviewed, queued, caption, cap_color, glow)
    # next card peeking behind
    if idx + 1 < 5:
        nxt = make_card(idx + 1, 0)
        sc = 0.94 + 0.06 * min(abs(dx_norm), 1)
        nxt = nxt.resize((int(CARD_W * sc), int(CARD_H * sc)), Image.LANCZOS)
        nx = CARD_X + (CARD_W - nxt.width) // 2
        ny = CARD_Y + (CARD_H - nxt.height) // 2 + int(14 * S * (1 - min(abs(dx_norm), 1)))
        img.alpha_composite(nxt, (nx, ny))
    if idx < 5:
        card = make_card(idx, dx_norm)
        angle = -dx_norm * 12
        rot = card.rotate(angle, expand=True, resample=Image.BICUBIC)
        ox = int(dx_norm * FW * 0.85)
        oy = int(abs(dx_norm) * 20 * S)
        x = CARD_X + (CARD_W - rot.width) // 2 + ox
        y = CARD_Y + (CARD_H - rot.height) // 2 + oy
        img.alpha_composite(rot, (x, y))
    return img


def final_frame(queued_ids):
    img = Image.new("RGBA", (FW, FH), BG + (255,))
    d = ImageDraw.Draw(img)
    d.text((20 * S, 22 * S), "Review Deletion List", font=F_TITLE, fill=TEXT)
    d.text((20 * S, 48 * S), "2 photos  \u2022  4.8 MB to free", font=F_SMALL, fill=MUTED)
    cw = (FW - 60 * S) // 2
    ch = 200 * S
    for i, pid in enumerate(queued_ids):
        x = 20 * S + i * (cw + 20 * S)
        y = 100 * S
        ph = photo(pid, cw, ch).convert("RGBA")
        img.paste(ph, (x, y), rounded_mask(cw, ch, 18 * S))
        d.rounded_rectangle([x, y, x + cw, y + ch], 18 * S, outline=RED, width=2 * S)
        d.ellipse([x + cw - 36 * S, y + 8 * S, x + cw - 8 * S, y + 36 * S], fill=(30, 33, 44), outline=INDIGO, width=S)
        d.arc([x + cw - 30 * S, y + 14 * S, x + cw - 14 * S, y + 30 * S], 200, 500, fill=INDIGO, width=2 * S)
        d.text((x + 6 * S, y + ch + 6 * S), "Tap undo to restore", font=F_SMALL, fill=MUTED)
    # safety banner
    d.rounded_rectangle([20 * S, 360 * S, FW - 20 * S, 424 * S], 16 * S, fill=(28, 31, 42), outline=(60, 64, 80), width=S)
    d.text((34 * S, 370 * S), "Nothing is deleted yet.", font=F_SMALL_B, fill=TEXT)
    d.text((34 * S, 390 * S), "Restore photos or confirm final deletion.", font=F_SMALL, fill=MUTED)
    # delete button
    d.rounded_rectangle([20 * S, 470 * S, FW - 20 * S, 520 * S], 18 * S, fill=RED)
    centered(d, 481 * S, "Delete Permanently (2)", F_CAP, (30, 10, 12))
    d.text((20 * S, 540 * S), "", font=F_SMALL)
    centered(d, 548 * S, "Android asks for final confirmation", F_SMALL, MUTED)
    return img


def title_frame():
    img = Image.new("RGBA", (FW, FH), BG + (255,))
    d = ImageDraw.Draw(img)
    centered(d, 230 * S, "Image Swaper", F_BIG, TEXT)
    centered(d, 268 * S, "Clean your gallery with a swipe", F_SMALL, MUTED)
    d.rounded_rectangle([50 * S, 330 * S, FW - 50 * S, 372 * S], 21 * S, outline=GREEN, width=2 * S, fill=mix(BG, GREEN, 0.15))
    centered(d, 338 * S, "Swipe right  =  Keep", F_CAP, GREEN)
    d.rounded_rectangle([50 * S, 390 * S, FW - 50 * S, 432 * S], 21 * S, outline=RED, width=2 * S, fill=mix(BG, RED, 0.15))
    centered(d, 398 * S, "Swipe left  =  Delete queue", F_CAP, RED)
    return img


def build():
    frames, durations = [], []

    def add(img, ms):
        frames.append(img.resize((W, H), Image.LANCZOS).convert("RGB"))
        durations.append(ms)

    add(title_frame(), 1800)

    reviewed = 0
    queued = 0
    queued_ids = []
    for idx, direction in PLAN:
        cap = "Swipe right \u2192 Keep" if direction > 0 else "\u2190 Swipe left \u2192 Delete queue"
        col = GREEN if direction > 0 else RED
        add(compose(reviewed, queued, idx), 700)
        steps = 16
        for s in range(1, steps + 1):
            t = ease(s / steps)
            gl = [0, 0, 0]
            gl[2 if direction > 0 else 1] = min(t * 1.5, 1)
            add(compose(reviewed, queued, idx, direction * t, cap, col, tuple(gl)), 40)
        reviewed += 1
        if direction < 0:
            queued += 1
            queued_ids.append(idx)
        # card gone, next card settles
        add(compose(reviewed, queued, idx + 1), 350)

    # undo demo: restore last (kept) photo is not queued; show undo glow instead
    add(compose(reviewed, queued, 4, 0, "Undo brings back your last decision", INDIGO, (1, 0, 0)), 1300)

    add(final_frame(queued_ids), 3200)
    return frames, durations


if __name__ == "__main__":
    out_dir = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "docs", "assets")
    os.makedirs(out_dir, exist_ok=True)
    out = os.path.join(out_dir, "demo.gif")
    frames, durations = build()
    pal = [f.quantize(colors=96, method=Image.MEDIANCUT, dither=Image.Dither.NONE) for f in frames]
    pal[0].save(out, save_all=True, append_images=pal[1:], duration=durations, loop=0, optimize=True, disposal=1)
    print(f"Saved {out}  ({len(frames)} frames, {os.path.getsize(out) / 1024:.0f} KB)")
