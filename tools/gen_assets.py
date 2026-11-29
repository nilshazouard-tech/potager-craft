#!/usr/bin/env python3
"""Genere les textures 16x16 et les modeles de PotagerCraft (mod + pack serveur)."""
import json
import os
import struct
import zlib

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
MOD_ASSETS = os.path.join(ROOT, "src", "main", "resources", "assets", "potagercraft")
PACK_ASSETS = os.path.join(ROOT, "resourcepack", "assets", "potagercraft")


def png(path, w, h, pixels):
    raw = b"".join(b"\x00" + b"".join(struct.pack("4B", *px) for px in row) for row in pixels)
    def chunk(tag, data):
        c = struct.pack(">I", len(data)) + tag + data
        return c + struct.pack(">I", zlib.crc32(tag + data) & 0xFFFFFFFF)
    blob = (b"\x89PNG\r\n\x1a\n"
            + chunk(b"IHDR", struct.pack(">IIBBBBB", w, h, 8, 6, 0, 0, 0))
            + chunk(b"IDAT", zlib.compress(raw))
            + chunk(b"IEND", b""))
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "wb") as f:
        f.write(blob)


def canvas():
    return [[(0, 0, 0, 0)] * 16 for _ in range(16)]


def shade(color, factor, alpha=255):
    r, g, b = color
    return (max(0, min(255, int(r * factor))), max(0, min(255, int(g * factor))),
            max(0, min(255, int(b * factor))), alpha)


def set_px(c, x, y, color):
    if 0 <= x < 16 and 0 <= y < 16:
        if len(color) == 3:
            color = (color[0], color[1], color[2], 255)
        c[y][x] = color


def rect(c, x0, y0, w, h, color, outline=None):
    for y in range(y0, y0 + h):
        for x in range(x0, x0 + w):
            edge = x in (x0, x0 + w - 1) or y in (y0, y0 + h - 1)
            set_px(c, x, y, outline if edge and outline else color)


def circle(c, cx, cy, r, color, outline=None):
    for y in range(16):
        for x in range(16):
            d2 = (x - cx) ** 2 + (y - cy) ** 2
            if d2 <= r * r:
                set_px(c, x, y, color)
            if outline and (r * r) < d2 <= (r + 1.2) ** 2:
                set_px(c, x, y, outline)


def ellipse(c, cx, cy, rx, ry, color, outline=None):
    for y in range(16):
        for x in range(16):
            d = ((x - cx) / rx) ** 2 + ((y - cy) / ry) ** 2
            if d <= 1.0:
                set_px(c, x, y, color)
            if outline and 1.0 < d <= 1.35:
                set_px(c, x, y, outline)


def blob(c, cx, cy, rx, ry, color):
    ellipse(c, cx, cy, rx, ry, color)
    ellipse(c, cx, cy, rx - 1, ry - 1, shade(color, 1.08))


def highlight(c, cx, cy, color):
    set_px(c, cx, cy, color)
    set_px(c, cx + 1, cy, color)
    set_px(c, cx, cy + 1, color)


def stem(c, x, y, color):
    set_px(c, x, y, color)
    set_px(c, x, y - 1, color)
    set_px(c, x - 1, y - 1, color)
    set_px(c, x + 1, y - 1, color)


# ---------- legumes ----------

def t_tomate():
    c = canvas()
    circle(c, 8, 9, 5, (200, 40, 35), (140, 22, 20))
    highlight(c, 5, 7, (240, 120, 110))
    stem(c, 8, 3, (40, 120, 40))
    return c


def t_oignon():
    c = canvas()
    ellipse(c, 8, 9, 5, 6, (225, 205, 150), (160, 140, 90))
    for y in range(4, 15):
        set_px(c, 6, y, shade((225, 205, 150), 0.85))
        set_px(c, 10, y, shade((225, 205, 150), 0.85))
    set_px(c, 8, 2, (150, 110, 70))
    set_px(c, 7, 3, (150, 110, 70))
    set_px(c, 9, 3, (150, 110, 70))
    return c


def t_aubergine():
    c = canvas()
    ellipse(c, 8, 10, 4, 5, (90, 40, 110), (55, 20, 70))
    ellipse(c, 7, 8, 2, 2, (120, 60, 140))
    for x in range(5, 11):
        set_px(c, x, 5, (60, 130, 50))
    set_px(c, 8, 4, (60, 130, 50))
    set_px(c, 8, 3, (60, 130, 50))
    return c


def t_courgette():
    c = canvas()
    for i in range(11):
        for w in (-1, 0):
            set_px(c, 3 + i + w, 12 - i, (70, 130, 55))
            set_px(c, 4 + i + w, 12 - i, (90, 155, 70))
    for i in range(3, 13):
        set_px(c, i + 1, 13 - i, shade((70, 130, 55), 0.7))
    stem(c, 3, 3, (50, 100, 40))
    return c


def t_poireau():
    c = canvas()
    rect(c, 6, 7, 4, 8, (235, 235, 215), (190, 190, 165))
    for x in range(5, 11):
        h = 7 - abs(x - 8)
        for y in range(2, 3 + h):
            set_px(c, x, y, (70, 140, 60))
    set_px(c, 6, 2, (90, 160, 75))
    set_px(c, 10, 2, (90, 160, 75))
    return c


def t_radis():
    c = canvas()
    ellipse(c, 8, 10, 4, 5, (240, 240, 235), (200, 200, 195))
    for x in range(6, 11):
        set_px(c, x, 5, (60, 150, 60))
    set_px(c, 7, 3, (60, 150, 60))
    set_px(c, 9, 3, (60, 150, 60))
    set_px(c, 8, 2, (60, 150, 60))
    return c


def t_chou():
    c = canvas()
    circle(c, 8, 9, 5, (110, 170, 80), (70, 120, 50))
    circle(c, 8, 9, 3, (140, 195, 105))
    circle(c, 8, 9, 1, (170, 215, 130))
    for x, y in ((5, 6), (11, 6), (5, 12), (11, 12)):
        set_px(c, x, y, (70, 120, 50))
    return c


def t_piment():
    c = canvas()
    for i in range(10):
        x = 5 + i
        y = 4 + i
        set_px(c, x, y, (200, 35, 30))
        set_px(c, x + 1, y, (230, 70, 60))
        if i > 6:
            set_px(c, x + 1, y - 1, (200, 35, 30))
    set_px(c, 5, 3, (50, 120, 45))
    set_px(c, 4, 2, (50, 120, 45))
    set_px(c, 6, 2, (50, 120, 45))
    return c


def t_patate_douce():
    c = canvas()
    ellipse(c, 8, 9, 6, 4, (215, 120, 45), (160, 80, 25))
    set_px(c, 3, 8, (160, 80, 25))
    set_px(c, 13, 9, (160, 80, 25))
    highlight(c, 6, 7, (240, 170, 95))
    return c


def t_asperge():
    c = canvas()
    for bx in (5, 8, 11):
        for y in range(6, 14):
            set_px(c, bx, y, (85, 150, 70))
            set_px(c, bx + 1, y, (110, 175, 90))
        set_px(c, bx, 5, (140, 200, 115))
        set_px(c, bx + 1, 5, (140, 200, 115))
        set_px(c, bx, 4, (90, 160, 75))
    return c


# ---------- graines ----------

def seed_packet(fruit_color):
    def draw():
        c = canvas()
        rect(c, 4, 4, 8, 10, (175, 140, 95), (120, 90, 55))
        rect(c, 4, 4, 8, 2, (140, 110, 70))
        circle(c, 8, 10, 2, fruit_color)
        set_px(c, 6, 6, (90, 65, 40))
        set_px(c, 7, 6, (90, 65, 40))
        return c
    return draw


# ---------- fromages & pate ----------

def t_fromage_frais():
    c = canvas()
    rect(c, 4, 7, 8, 6, (245, 242, 225), (200, 195, 175))
    rect(c, 4, 7, 8, 2, (255, 253, 240))
    return c


def wedge(base, veins=None):
    def draw():
        c = canvas()
        for y in range(5, 13):
            w = 12 - (y - 5)
            x0 = 2 + (y - 5) // 2
            for x in range(x0, x0 + w):
                set_px(c, x, y, base)
        for x in range(2, 14):
            set_px(c, x, 12, shade(base, 0.8))
        set_px(c, 2, 5, shade(base, 0.85))
        if veins:
            for (vx, vy) in veins:
                set_px(c, vx, vy, veins)
        return c
    return draw


def t_fromage_affine():
    c = wedge((235, 180, 60))()
    for (x, y) in ((6, 7), (10, 9), (8, 11)):
        set_px(c, x, y, (200, 145, 35))
    return c


def t_bleu_potager():
    c = wedge((230, 225, 205))()
    for (x, y) in ((6, 7), (7, 8), (10, 8), (9, 10), (5, 11), (11, 11)):
        set_px(c, x, y, (70, 110, 140))
    return c


def t_pate():
    c = canvas()
    circle(c, 8, 9, 5, (225, 190, 140), (180, 145, 95))
    set_px(c, 6, 7, (240, 210, 165))
    set_px(c, 10, 9, (240, 210, 165))
    set_px(c, 8, 12, (240, 210, 165))
    return c


# ---------- plats ----------

def bowl(content, content2=None):
    def draw():
        c = canvas()
        rect(c, 3, 9, 10, 4, (90, 90, 95), (55, 55, 60))
        rect(c, 3, 9, 10, 1, (130, 130, 135))
        rect(c, 4, 8, 8, 1, content)
        if content2:
            set_px(c, 5, 8, content2)
            set_px(c, 10, 8, content2)
        return c
    return draw


def t_pizza():
    c = canvas()
    circle(c, 8, 8, 6, (230, 175, 90), (190, 135, 55))
    circle(c, 8, 8, 4, (210, 70, 50))
    for (x, y) in ((6, 7), (10, 9), (8, 11), (11, 6), (5, 10)):
        set_px(c, x, y, (240, 200, 90))
    return c


def t_sandwich():
    c = canvas()
    rect(c, 3, 10, 10, 3, (225, 185, 120), (185, 145, 80))
    rect(c, 4, 8, 8, 2, (120, 175, 80))
    rect(c, 3, 6, 10, 2, (230, 195, 130), (185, 145, 80))
    return c


def t_frites():
    c = canvas()
    rect(c, 4, 6, 3, 8, (225, 145, 55), (180, 105, 30))
    rect(c, 8, 5, 3, 9, (240, 165, 70), (180, 105, 30))
    rect(c, 11, 7, 2, 7, (215, 130, 45), (180, 105, 30))
    return c


def t_brochette():
    c = canvas()
    for y in range(3, 14):
        set_px(c, 8, y, (140, 105, 60))
    for (x, y, col) in ((7, 4, (110, 175, 90)), (8, 7, (90, 90, 95)), (7, 10, (200, 40, 35))):
        rect(c, x, y, 3, 3, col)
    return c


def t_tarte():
    c = canvas()
    circle(c, 8, 9, 6, (225, 175, 95), (180, 130, 55))
    circle(c, 8, 9, 4, (215, 90, 60))
    for x in range(5, 12, 2):
        set_px(c, x, 5, (200, 150, 70))
    return c


def t_quiche():
    c = canvas()
    circle(c, 8, 9, 6, (235, 200, 130), (185, 145, 75))
    circle(c, 8, 9, 4, (250, 240, 210))
    for (x, y) in ((6, 8), (10, 10), (8, 7)):
        set_px(c, x, y, (110, 175, 90))
    return c


def t_fondue():
    c = canvas()
    rect(c, 3, 8, 10, 5, (150, 60, 45), (100, 35, 25))
    rect(c, 4, 7, 8, 1, (240, 185, 70))
    for y in range(4, 8):
        set_px(c, 8, y, (240, 185, 70))
    set_px(c, 9, 5, (250, 205, 95))
    return c


def t_croque():
    c = canvas()
    rect(c, 3, 5, 10, 3, (225, 185, 120), (185, 145, 80))
    rect(c, 4, 8, 8, 2, (240, 190, 80))
    rect(c, 3, 10, 10, 3, (215, 170, 105), (185, 145, 80))
    return c


def t_festin():
    c = canvas()
    rect(c, 2, 10, 12, 3, (140, 100, 60), (100, 70, 40))
    rect(c, 3, 8, 10, 2, (240, 200, 90))
    circle(c, 5, 7, 1, (200, 40, 35))
    circle(c, 8, 6, 1, (110, 175, 90))
    circle(c, 11, 7, 1, (235, 180, 60))
    return c


def t_marmitte():
    c = canvas()
    rect(c, 3, 6, 10, 7, (75, 75, 82), (45, 45, 50))
    rect(c, 3, 6, 10, 1, (105, 105, 112))
    rect(c, 4, 4, 8, 2, (90, 90, 97), (45, 45, 50))
    set_px(c, 2, 7, (55, 55, 60))
    set_px(c, 2, 8, (55, 55, 60))
    set_px(c, 13, 7, (55, 55, 60))
    set_px(c, 13, 8, (55, 55, 60))
    rect(c, 5, 13, 6, 1, (200, 90, 30))
    rect(c, 6, 14, 4, 1, (240, 150, 40))
    set_px(c, 7, 3, (150, 150, 155))
    return c


def t_marmitte_lit():
    c = t_marmitte()
    for x in range(5, 11):
        set_px(c, x, 13, (255, 170, 40))
        set_px(c, x, 14, (255, 110, 20))
    return c


# ---------- table des items ----------

VEGETABLES = {
    "tomate": t_tomate, "oignon": t_oignon, "aubergine": t_aubergine, "courgette": t_courgette,
    "poireau": t_poireau, "radis": t_radis, "chou": t_chou, "piment": t_piment,
    "patate_douce": t_patate_douce, "asperge": t_asperge,
}
SEED_COLORS = {
    "graine_tomate": (200, 40, 35), "graine_oignon": (225, 205, 150), "graine_aubergine": (90, 40, 110),
    "graine_courgette": (70, 130, 55), "graine_poireau": (70, 140, 60), "graine_radis": (220, 220, 210),
    "graine_chou": (110, 170, 80), "graine_piment": (200, 35, 30), "graine_patate_douce": (215, 120, 45),
    "graine_asperge": (85, 150, 70),
}
OTHERS = {
    "fromage_frais": t_fromage_frais, "fromage_affine": t_fromage_affine, "bleu_du_potager": t_bleu_potager,
    "pate": t_pate,
}
DISHERS = {
    "soupe_legumes": bowl((150, 170, 90)), "ratatouille": bowl((210, 90, 45), (120, 60, 110)),
    "ragout_patate_douce": bowl((215, 130, 55)), "veloute_poireau": bowl((215, 225, 160)),
    "salade_chou": bowl((140, 195, 105)), "soupe_piment": bowl((200, 60, 35)),
    "gratin_asperges": bowl((240, 200, 110), (110, 175, 90)), "puree_radis": bowl((235, 232, 220)),
    "brochette_grillee": t_brochette, "omelette_potager": bowl((250, 210, 90)),
    "tarte_fermier": t_tarte, "chili_vegetarien": bowl((185, 60, 30)),
    "fondue_potager": t_fondue, "pizza_vege": t_pizza, "quiche_asperges": t_quiche,
    "croque_potager": t_croque, "salade_composee": bowl((120, 180, 90), (200, 40, 35)),
    "frites_patate_douce": t_frites, "sandwich_fermier": t_sandwich, "festin_moissons": t_festin,
}
BLOCKS = {"marmitte": t_marmitte, "marmitte_lit": t_marmitte_lit}


def item_names():
    return (list(VEGETABLES) + list(SEED_COLORS) + list(OTHERS)
            + list(DISHERS) + ["marmitte"])


def write_textures():
    drawers = {}
    drawers.update(VEGETABLES)
    drawers.update({name: seed_packet(col) for name, col in SEED_COLORS.items()})
    drawers.update(OTHERS)
    drawers.update(DISHERS)
    drawers.update(BLOCKS)
    targets = [MOD_ASSETS, PACK_ASSETS]
    for name, drawer in drawers.items():
        img = drawer()
        for target in targets:
            png(os.path.join(target, "textures", "item", name + ".png"), 16, 16, img)
    # icone du mod (16x16)
    img = t_marmitte()
    png(os.path.join(ROOT, "src", "main", "resources", "assets", "potagercraft", "icon.png"), 16, 16, img)


def write_item_assets():
    for name in item_names():
        definition = {"model": {"type": "minecraft:model", "model": f"potagercraft:item/{name}"}}
        model = {
            "parent": "minecraft:item/generated",
            "textures": {"layer0": f"potagercraft:item/{name}"},
        }
        for target in [MOD_ASSETS, PACK_ASSETS]:
            out_def = os.path.join(target, "items", name + ".json")
            out_model = os.path.join(target, "models", "item", name + ".json")
            os.makedirs(os.path.dirname(out_def), exist_ok=True)
            os.makedirs(os.path.dirname(out_model), exist_ok=True)
            with open(out_def, "w") as f:
                json.dump(definition, f, indent=2)
            with open(out_model, "w") as f:
                json.dump(model, f, indent=2)
    # marmitte : item = bloc
    for target in [MOD_ASSETS, PACK_ASSETS]:
        out = os.path.join(target, "items", "marmitte.json")
        with open(out, "w") as f:
            json.dump({"model": {"type": "minecraft:model", "model": "potagercraft:block/marmitte"}}, f, indent=2)


def write_block_assets():
    os.makedirs(os.path.join(MOD_ASSETS, "blockstates"), exist_ok=True)
    os.makedirs(os.path.join(MOD_ASSETS, "models", "block"), exist_ok=True)
    blockstates = {
        "variants": {
            "lit=false": {"model": "potagercraft:block/marmitte"},
            "lit=true": {"model": "potagercraft:block/marmitte_lit"},
        }
    }
    with open(os.path.join(MOD_ASSETS, "blockstates", "marmitte.json"), "w") as f:
        json.dump(blockstates, f, indent=2)
    for variant, texture in (("marmitte", "marmitte"), ("marmitte_lit", "marmitte_lit")):
        model = {"parent": "minecraft:block/cube_all", "textures": {"all": f"potagercraft:block/{texture}"}}
        with open(os.path.join(MOD_ASSETS, "models", "block", variant + ".json"), "w") as f:
            json.dump(model, f, indent=2)
    png(os.path.join(MOD_ASSETS, "textures", "block", "marmitte.png"), 16, 16, t_marmitte())
    png(os.path.join(MOD_ASSETS, "textures", "block", "marmitte_lit.png"), 16, 16, t_marmitte_lit())


def write_loot_table():
    loot = {
        "type": "minecraft:block",
        "pools": [{
            "rolls": 1,
            "entries": [{"type": "minecraft:item", "name": "potagercraft:marmitte"}],
            "conditions": [{"condition": "minecraft:survives_explosion"}],
        }],
    }
    path = os.path.join(ROOT, "src", "main", "resources", "data", "potagercraft", "loot_table", "blocks", "marmitte.json")
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w") as f:
        json.dump(loot, f, indent=2)


def write_pack_mcmeta():
    meta = {
        "pack": {
            "pack_format": 46,
            "supported_formats": {"min_inclusive": 46, "max_inclusive": 999},
            "description": "PotagerCraft - textures des legumes, fromages et plats",
        }
    }
    path = os.path.join(ROOT, "resourcepack", "pack.mcmeta")
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w") as f:
        json.dump(meta, f, indent=2)


FR = {
    "itemGroup.potagercraft.main": "PotagerCraft",
    "block.potagercraft.marmitte": "Marmitte",
    "item.potagercraft.marmitte": "Marmitte",
    "message.potagercraft.marmitte.pleine": "La marmitte est pleine !",
    "message.potagercraft.marmitte.recupere": "Tu recuperes : %s",
    "message.potagercraft.marmitte.aucun_plat": "Rien ne cuit dans la marmitte.",
}
VEG_FR = {"tomate": "Tomate", "oignon": "Oignon", "aubergine": "Aubergine", "courgette": "Courgette",
          "poireau": "Poireau", "radis": "Radis blanc", "chou": "Chou", "piment": "Piment fort",
          "patate_douce": "Patate douce", "asperge": "Asperge"}
DISH_FR = {
    "soupe_legumes": "Soupe de legumes", "ratatouille": "Ratatouille", "ragout_patate_douce": "Ragout de patate douce",
    "veloute_poireau": "Veloute de poireau", "salade_chou": "Salade de chou", "soupe_piment": "Soupe au piment",
    "gratin_asperges": "Gratin d'asperges", "puree_radis": "Puree de radis", "brochette_grillee": "Brochette grillee",
    "omelette_potager": "Omelette du potager", "tarte_fermier": "Tarte du fermier", "chili_vegetarien": "Chili vegetarien",
    "fondue_potager": "Fondue du potager", "pizza_vege": "Pizza vege", "quiche_asperges": "Quiche aux asperges",
    "croque_potager": "Croque-potager", "salade_composee": "Salade composee", "frites_patate_douce": "Frites de patate douce",
    "sandwich_fermier": "Sandwich du fermier", "festin_moissons": "Festin des moissons",
}
for veg, label in VEG_FR.items():
    FR[f"item.potagercraft.{veg}"] = label
    FR[f"item.potagercraft.graine_{veg}"] = f"Graine de {label.lower()}"
FR["item.potagercraft.graine_patate_douce"] = "Graine de patate douce"
FR["item.potagercraft.fromage_frais"] = "Fromage frais"
FR["item.potagercraft.fromage_affine"] = "Fromage affine"
FR["item.potagercraft.bleu_du_potager"] = "Bleu du potager"
FR["item.potagercraft.pate"] = "Pate"
for dish, label in DISH_FR.items():
    FR[f"item.potagercraft.{dish}"] = label

EN = {
    "itemGroup.potagercraft.main": "PotagerCraft",
    "block.potagercraft.marmitte": "Cooking Pot",
    "item.potagercraft.marmitte": "Cooking Pot",
    "message.potagercraft.marmitte.pleine": "The cooking pot is full!",
    "message.potagercraft.marmitte.recupere": "You receive: %s",
    "message.potagercraft.marmitte.aucun_plat": "Nothing is cooking in the pot.",
    "item.potagercraft.pate": "Dough",
    "item.potagercraft.fromage_frais": "Fresh Cheese",
    "item.potagercraft.fromage_affine": "Aged Cheese",
    "item.potagercraft.bleu_du_potager": "Garden Blue Cheese",
}
VEG_EN = {"tomate": "Tomato", "oignon": "Onion", "aubergine": "Eggplant", "courgette": "Zucchini",
          "poireau": "Leek", "radis": "Daikon", "chou": "Cabbage", "piment": "Chili Pepper",
          "patate_douce": "Sweet Potato", "asperge": "Asparagus"}
for veg, label in VEG_EN.items():
    EN[f"item.potagercraft.{veg}"] = label
    EN[f"item.potagercraft.graine_{veg}"] = f"{label} Seeds"
EN["item.potagercraft.graine_patate_douce"] = "Sweet Potato Seeds"
DISH_EN = {
    "soupe_legumes": "Vegetable Soup", "ratatouille": "Ratatouille", "ragout_patate_douce": "Sweet Potato Stew",
    "veloute_poireau": "Leek Veloute", "salade_chou": "Cabbage Salad", "soupe_piment": "Chili Soup",
    "gratin_asperges": "Asparagus Gratin", "puree_radis": "Daikon Mash", "brochette_grillee": "Grilled Skewer",
    "omelette_potager": "Garden Omelette", "tarte_fermier": "Farmer's Pie", "chili_vegetarien": "Vegetarian Chili",
    "fondue_potager": "Garden Fondue", "pizza_vege": "Veggie Pizza", "quiche_asperges": "Asparagus Quiche",
    "croque_potager": "Garden Croque", "salade_composee": "Mixed Salad", "frites_patate_douce": "Sweet Potato Fries",
    "sandwich_fermier": "Farmer's Sandwich", "festin_moissons": "Harvest Feast",
}
for dish, label in DISH_EN.items():
    EN[f"item.potagercraft.{dish}"] = label


def write_lang():
    for target in [MOD_ASSETS, PACK_ASSETS]:
        for code, table in (("en_us", EN), ("fr_fr", FR)):
            path = os.path.join(target, "lang", code + ".json")
            os.makedirs(os.path.dirname(path), exist_ok=True)
            with open(path, "w", encoding="utf-8") as f:
                json.dump(table, f, indent=2, ensure_ascii=False)


if __name__ == "__main__":
    write_textures()
    write_item_assets()
    write_block_assets()
    write_loot_table()
    write_pack_mcmeta()
    write_lang()
    print("Assets generes.")
