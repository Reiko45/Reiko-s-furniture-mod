"""Model templates for the lab and observatory."""
from modelkit import *  # noqa: F401,F403

ROOM = "lab"
P = "#planks"
TRANSLUCENT = "minecraft:translucent"

# ---- Alembic: a flask over a burner on a tripod, a tube down to a second flask, and up to three vials ----
GLASSWARE = {"glass": "minecraft:block/glass", "liquid": "minecraft:block/purple_stained_glass",
             "iron": "minecraft:block/iron_block", "wood": "minecraft:block/dark_oak_planks",
             "flame": "minecraft:block/soul_fire_0"}
tube = {"origin": [9, 12.5, 8], "axis": "z", "angle": -22.5}
alembic_base = [
    Box((1, 0, 1), (15, 1, 15), "#wood"),
    Box((6.5, 1, 6.5), (9.5, 2.5, 9.5), "#iron"), Box((7.25, 2.5, 7.25), (8.75, 4, 8.75), "#flame", glow=True),
    Box((5, 6, 5), (11, 6.5, 11), "#iron"),
    Box((5, 1, 5), (5.5, 6, 5.5), "#iron"), Box((10.5, 1, 5), (11, 6, 5.5), "#iron"),
    Box((5, 1, 10.5), (5.5, 6, 11), "#iron"), Box((10.5, 1, 10.5), (11, 6, 11), "#iron"),
    Box((5.5, 6.5, 5.5), (10.5, 11.5, 10.5), "#glass"), Box((6, 7, 6), (10, 10, 10), "#liquid"),
    Box((7, 11.5, 7), (9, 13, 9), "#glass"),
    Box((9, 12, 7.5), (15.5, 13, 8.5), "#glass", rotation=tube),
    Box((12, 1, 6.5), (15, 5, 9.5), "#glass"), Box((12.5, 1.5, 7), (14.5, 3, 9), "#liquid"),
]


def vial(x, z):
    return [Box((x, 1, z), (x + 2, 5, z + 2), "#glass"), Box((x + 0.5, 1.5, z + 0.5), (x + 1.5, 3.5, z + 1.5), "#liquid"),
            Box((x + 0.5, 5, z + 0.5), (x + 1.5, 5.5, z + 1.5), "#wood")]


VIALS = [vial(1.5, 1.5), vial(4.5, 1.5), vial(1.5, 4.5)]
write(ROOM, "alembic_base", alembic_base, GLASSWARE, cull=False, particle="#iron", render_type=TRANSLUCENT)
for i, v in enumerate(VIALS):
    write(ROOM, f"alembic_bottle_{i}", v, GLASSWARE, cull=False, particle="#glass", render_type=TRANSLUCENT)
write(ROOM, "alembic_item", alembic_base + [b for v in VIALS for b in v], GLASSWARE, cull=False, particle="#iron",
      render_type=TRANSLUCENT)

# ---- Potion shelf: two shelves between two sides, on the wall ---------------------------------------
write(ROOM, "potion_shelf", [Box((0, 1, 9), (16, 2, 16), P), Box((0, 8, 9), (16, 9, 16), P), Box((0, 15, 9), (16, 16, 16), P),
                             Box((0, 2, 9), (1, 15, 16), P), Box((15, 2, 9), (16, 15, 16), P),
                             Box((1, 2, 15.5), (15, 15, 16), P),
                             Box((1, 4.5, 9.25), (15, 5, 9.75), P), Box((1, 11.5, 9.25), (15, 12, 9.75), P)])

# ---- Specimen jar: a glass jar of colored liquid with a metal lid ------------------------------------
write(ROOM, "specimen_jar", [Box((4, 0, 4), (12, 10, 12), "#glass"), Box((4.5, 0.5, 4.5), (11.5, 8.5, 11.5), "#liquid"),
                             Box((3.75, 10, 3.75), (12.25, 11.5, 12.25), "#lid"), Box((7, 11.5, 7), (9, 12, 9), "#lid")],
      {"glass": "minecraft:block/glass", "lid": "minecraft:block/iron_block"}, cull=False, particle="#glass",
      render_type=TRANSLUCENT)

# ---- Telescope: a black tube with brass rings, tilted up towards the front, on a brass tripod ---------
SCOPE = {"brass": "minecraft:block/gold_block", "tube": "minecraft:block/black_concrete", "lens": "minecraft:block/light_blue_stained_glass"}
up = {"origin": [8, 11.5, 8], "axis": "x", "angle": 22.5}
legs = [Box((7.5, 0, 7.5), (8.5, 11, 8.5), "#brass", rotation={"origin": [8, 11, 8], "axis": "x", "angle": 22.5}),
        Box((7.5, 0, 7.5), (8.5, 11, 8.5), "#brass", rotation={"origin": [8, 11, 8], "axis": "z", "angle": 22.5}),
        Box((7.5, 0, 7.5), (8.5, 11, 8.5), "#brass", rotation={"origin": [8, 11, 8], "axis": "z", "angle": -22.5})]
telescope = legs + [
    Box((7, 10, 7), (9, 11.5, 9), "#brass"),
    Box((6.5, 10.5, 2), (9.5, 13.5, 14), "#tube", rotation=up),
    Box((6.25, 10.25, 2), (9.75, 13.75, 3), "#brass", rotation=up),
    Box((6.25, 10.25, 8), (9.75, 13.75, 8.75), "#brass", rotation=up),
    Box((6.75, 10.75, 1.5), (9.25, 13.25, 2), "#lens", rotation=up),
    Box((7.25, 11.25, 14), (8.75, 12.75, 16), "#brass", rotation=up),
]
write(ROOM, "telescope", telescope, SCOPE, cull=False, particle="#brass")

# ---- Star chart and moon calendar: framed on the wall ---------------------------------------------------
FRAME = {"frame": "minecraft:block/dark_oak_planks"}
FRONT_ONLY = ("south", "east", "west", "up", "down")
write(ROOM, "star_chart", [Box((0.5, 0.5, 15), (15.5, 15.5, 16), "#frame"),
                           Box((1.5, 1.5, 14.9), (14.5, 14.5, 14.9), "#chart", skip=FRONT_ONLY)],
      dict(FRAME, chart="reikos_furniture:block/lab/star_chart"), particle="#frame")
write(ROOM, "moon_calendar", [Box((2, 2, 15), (14, 14, 16), "#frame"),
                              Box((3, 3, 14.9), (13, 13, 14.9), "#moon", skip=FRONT_ONLY)], FRAME, particle="#frame")

# ---- Plasma lamp: a glass globe on a black base; lit, it glows with purple sparks -------------------
def plasma(lit):
    globe = "#plasma" if lit else "#glass"
    return [Box((5, 0, 5), (11, 3, 11), "#base"), Box((6, 3, 6), (10, 3.5, 10), "#base"),
            Box((4, 3.5, 4), (12, 11, 12), globe, glow=lit),
            Box((7, 6, 7), (9, 8, 9), "#core", glow=lit)]


LAMP = {"base": "minecraft:block/black_concrete", "glass": "minecraft:block/tinted_glass", "core": "minecraft:block/amethyst_block",
        "plasma": "reikos_furniture:block/lab/plasma"}
write(ROOM, "plasma_lamp", plasma(False), LAMP, cull=False, particle="#base", render_type=TRANSLUCENT)
write(ROOM, "plasma_lamp_on", plasma(True), LAMP, cull=False, particle="#base", render_type=TRANSLUCENT)

# ---- Microscope: a white body with a stage, an eyepiece tube and a lamp underneath -------------------
LENS = {"body": "minecraft:block/white_concrete", "metal": "minecraft:block/iron_block", "black": "minecraft:block/black_concrete"}
tilt = {"origin": [8, 9, 9], "axis": "x", "angle": -22.5}
write(ROOM, "microscope", [
    Box((4, 0, 4), (12, 1.5, 13), "#body"),
    Box((7, 1.5, 10), (9, 10, 12.5), "#body"),
    Box((5, 4, 4.5), (11, 4.5, 10), "#black"), Box((7.25, 1.5, 6.25), (8.75, 4, 7.75), "#metal"),
    Box((7, 8, 6), (9, 13, 8), "#metal", rotation=tilt),
    Box((7.5, 5.5, 6.5), (8.5, 8, 7.5), "#black"),
    Box((7.25, 13, 6.25), (8.75, 14, 7.75), "#black", rotation=tilt)],
    LENS, particle="#body")
