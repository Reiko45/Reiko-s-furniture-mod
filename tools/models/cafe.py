"""Model templates for the café and bakery."""
from modelkit import *  # noqa: F401,F403

ROOM = "cafe"
P, L, S = "#planks", "#log", "#stripped_log"
W = "#wool"

# ---- Oven: a white range oven with a window in the door that glows while baking -------------------
OVEN = {"body": "minecraft:block/white_concrete", "top": "minecraft:block/gray_concrete",
        "dark": "minecraft:block/black_concrete", "steel": "minecraft:block/iron_block",
        "window": "minecraft:block/black_stained_glass", "light": "minecraft:block/ochre_froglight_side"}


def oven(on):
    parts = [Box((0, 0, 1), (16, 14, 16), "#body"),
             Box((0, 14, 0.5), (16, 16, 16), "#top"),
             Box((0, 11, 0.5), (16, 14, 1), "#dark"),
             Box((1.5, 1.5, 0.5), (14.5, 10.5, 1), "#body"),
             Box((3, 3.5, 0.25), (13, 9, 0.5), "#light" if on else "#window", glow=on),
             Box((3, 9.4, -0.25), (13, 10, 0.25), "#steel"),
             Box((0, 0, 0.5), (16, 1, 1), "#dark")]
    parts += [Box((x, 12, 0), (x + 1.5, 13, 0.5), "#steel") for x in (2, 5, 9.5, 12.5)]
    return parts


write(ROOM, "oven", oven(False), OVEN, particle="#body")
write(ROOM, "oven_on", oven(True), OVEN, particle="#body")

# ---- Ice cream maker: a pink soft-serve machine; while running a cone stands under the nozzle --------
ICE = {"body": "minecraft:block/pink_concrete", "steel": "minecraft:block/iron_block",
       "cone": "minecraft:block/orange_terracotta", "cream": "minecraft:block/white_concrete_powder"}


def ice_cream_maker(on):
    parts = [Box((3, 0, 3), (13, 2, 13), "#steel"),
             Box((4, 2, 6), (12, 12, 13), "#body"),
             Box((5, 12, 7), (11, 14, 12), "#body"),
             Box((6.5, 14, 8.5), (9.5, 15, 10.5), "#steel"),
             Box((4.5, 8, 4.5), (11.5, 11, 6), "#body"),
             Box((7, 6.5, 4.75), (9, 8, 5.75), "#steel"),
             Box((5, 2, 3.5), (11, 2.5, 6), "#steel")]
    if on:
        parts += [Box((7.25, 2.5, 4.25), (8.75, 4.5, 5.75), "#cone"), Box((7, 4.5, 4), (9, 6.5, 6), "#cream")]
    return parts


write(ROOM, "ice_cream_maker", ice_cream_maker(False), ICE, particle="#body")
write(ROOM, "ice_cream_maker_on", ice_cream_maker(True), ICE, particle="#body")

# ---- Cake display case: a wooden counter with a glass case on top ------------------------------
GLASS = {"glass": "minecraft:block/glass"}
case = [Box((0, 0, 1), (16, 1, 16), P), Box((0.5, 1, 1.5), (15.5, 7.5, 16), P),
        Box((0, 7.5, 1), (16, 8.5, 16), P),
        Box((1, 8.5, 1.5), (15, 15, 2), "#glass"), Box((1, 8.5, 15), (15, 15, 15.5), "#glass"),
        Box((0.5, 8.5, 2), (1, 15, 15), "#glass"), Box((15, 8.5, 2), (15.5, 15, 15), "#glass"),
        Box((0, 15, 1), (16, 16, 16), P)]
case += [Box((x, 8.5, z), (x + 1, 15, z + 1), P) for x in (0, 15) for z in (1, 15)]
write(ROOM, "cake_display_case", case, GLASS, render_type="minecraft:cutout")

# ---- Bakery shelf: a deep wall shelf with a basket rim ----------------------------------------
write(ROOM, "bakery_shelf", [Box((0, 4, 7), (16, 6, 16), P), Box((0, 4, 15), (16, 12, 16), P),
                             Box((0, 6, 7), (16, 7.5, 8), P), Box((0, 6, 8), (1, 7.5, 15), P), Box((15, 6, 8), (16, 7.5, 15), P),
                             Box((1, 3, 14), (2, 4, 15), P), Box((14, 3, 14), (15, 4, 15), P)])

# ---- Cash register: a till with a drawer that slides out ----------------------------------------
TILL = {"body": "minecraft:block/gray_concrete", "keys": "minecraft:block/light_gray_concrete",
        "dark": "minecraft:block/black_concrete", "screen": "minecraft:block/lime_concrete",
        "coins": "minecraft:block/gold_block"}


def register(opened):
    parts = [Box((3, 0, 3), (13, 3, 13), "#dark"),
             Box((3, 3, 5), (13, 6, 13), "#body"),
             Box((3.5, 6, 6), (12.5, 7, 12), "#keys"),
             Box((5, 3, 3.5), (11, 6, 5), "#body"),
             Box((6, 7, 10), (10, 9, 11), "#body"), Box((6.5, 7.5, 9.75), (9.5, 8.75, 10), "#screen", glow=True)]
    parts += [Box((x, 7, z), (x + 1, 7.4, z + 1), "#dark") for x in (4.5, 6.5, 8.5, 10.5) for z in (6.5, 8)]
    if opened:
        parts += [Box((3.5, 0.5, -2), (12.5, 2.75, 3), "#dark"), Box((4.5, 2.5, -1.5), (11.5, 2.75, 2.5), "#coins")]
    return parts


write(ROOM, "cash_register", register(False), TILL, particle="#body")
write(ROOM, "cash_register_open", register(True), TILL, particle="#body")

# ---- Booth seat: a sofa with a high back (it uses the sofa's parts: base, arms and corners) ---------
FRAME = {"frame": "minecraft:block/dark_oak_planks"}
booth_base = [Box((0, 0, 1), (16, 6, 16), "#frame"),
              Box((0, 6, 1), (16, 8, 12.5), W),
              Box((0, 8, 12.5), (16, 16, 15), W),
              Box((0, 6, 15), (16, 17, 16), "#frame"),
              Box((0, 16, 12), (16, 17, 15), "#frame")]
booth_left = [Box((0, 6, 1), (1.5, 12, 12.5), "#frame")]
booth_right = [Box((14.5, 6, 1), (16, 12, 12.5), "#frame")]
write(ROOM, "sofa_base", booth_base, FRAME, particle=W)
write(ROOM, "sofa_arm_left", booth_left, FRAME, particle=W)
write(ROOM, "sofa_arm_right", booth_right, FRAME, particle=W)
write(ROOM, "sofa_item", booth_base + booth_left + booth_right, FRAME, particle=W)
write(ROOM, "sofa_corner_left", [Box((0, 8, 0), (2.5, 16, 12.5), W), Box((-0.5, 6, 0), (0, 17, 12), "#frame")], FRAME, particle=W)
write(ROOM, "sofa_corner_right", [Box((13.5, 8, 0), (16, 16, 12.5), W), Box((16, 6, 0), (16.5, 17, 12), "#frame")], FRAME, particle=W)

# ---- Bistro table and chair: wooden tops on black metal frames ----------------------------------
METAL = {"metal": "minecraft:block/black_concrete"}
write(ROOM, "bistro_table", [Box((2, 13, 2), (14, 14.5, 14), P), Box((3, 12.5, 3), (13, 13, 13), P),
                             Box((7, 1, 7), (9, 12.5, 9), "#metal"), Box((4, 0, 7), (12, 1, 9), "#metal"),
                             Box((7, 0, 4), (9, 1, 12), "#metal")], METAL)
chair = [Box((x, 0, z), (x + 1, 8, z + 1), "#metal") for x in (3.5, 11.5) for z in (3.5, 11.5)]
chair += [Box((3, 7, 3), (13, 8.5, 13), P),
          Box((3.5, 8.5, 11.75), (4.5, 16, 12.75), "#metal"), Box((11.5, 8.5, 11.75), (12.5, 16, 12.75), "#metal"),
          Box((4.5, 12, 11.75), (11.5, 15.5, 12.5), P),
          Box((4.5, 3, 3.75), (11.5, 3.75, 4.25), "#metal")]
write(ROOM, "bistro_chair", chair, METAL)

# ---- Cake stand: a plate on a stem under a glass dome ------------------------------------------
STAND = {"plate": "minecraft:block/white_terracotta", "glass": "minecraft:block/glass"}
write(ROOM, "cake_stand", [Box((5, 0, 5), (11, 1, 11), "#plate"), Box((7.5, 1, 7.5), (8.5, 3, 8.5), "#plate"),
                           Box((3, 3, 3), (13, 3.5, 13), "#plate"),
                           Box((3.5, 3.5, 3.5), (12.5, 9, 12.5), "#glass"), Box((7.25, 9, 7.25), (8.75, 10, 8.75), "#glass")],
      STAND, particle="#plate", render_type="minecraft:cutout")

# ---- Stand mixer: a colored body over a steel bowl; the beater drops into the bowl while it runs -----
MIXER = {"steel": "minecraft:block/iron_block", "batter": "minecraft:block/white_concrete_powder"}


def mixer(running):
    parts = [Box((4, 0, 3), (12, 1.5, 13), "#color"),
             Box((6, 1.5, 9.5), (10, 10, 12.5), "#color"),
             Box((5.5, 10, 4), (10.5, 13, 12.5), "#color"),
             Box((5, 1.5, 4), (11, 5.5, 9), "#steel"),
             Box((5.5, 1.5, 4.5), (10.5, 1.75, 8.5), "#steel")]
    if running:
        parts += [Box((7.5, 4, 6), (8.5, 10, 7), "#steel"), Box((5.5, 4.5, 4.5), (10.5, 5, 8.5), "#batter")]
    else:
        parts += [Box((7.5, 7.5, 6), (8.5, 10, 7), "#steel")]
    return parts


write(ROOM, "stand_mixer", mixer(False), MIXER, particle="#color")
write(ROOM, "stand_mixer_running", mixer(True), MIXER, particle="#color")
