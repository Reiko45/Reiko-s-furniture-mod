"""Model templates for camping and the cabin."""
from modelkit import *  # noqa: F401,F403

ROOM = "camping"
P, L, S = "#planks", "#log", "#stripped_log"
W = "#wool"

BED_ITEM_DISPLAY = {
    "gui": {"rotation": [30, 160, 0], "translation": [2, 3, 0], "scale": [0.5, 0.5, 0.5]},
    "ground": {"rotation": [0, 0, 0], "translation": [0, 3, 0], "scale": [0.25, 0.25, 0.25]},
    "fixed": {"rotation": [0, 180, 0], "translation": [0, 0, 0], "scale": [0.5, 0.5, 0.5]},
    "thirdperson_righthand": {"rotation": [30, 160, 0], "translation": [0, 3, -2], "scale": [0.375, 0.375, 0.375]},
    "firstperson_righthand": {"rotation": [30, 160, 0], "translation": [0, 0, 0], "scale": [0.375, 0.375, 0.375]},
    "firstperson_lefthand": {"rotation": [30, 160, 0], "translation": [0, 0, 0], "scale": [0.375, 0.375, 0.375]},
}


def bed(name, head, foot, textures):
    """A two-block bed, facing north: the head half is north of the foot half."""
    write(ROOM, name + "_head", head, textures, particle=W)
    write(ROOM, name + "_foot", foot, textures, particle=W)
    write(ROOM, name + "_item", [b.moved(dz=-8) for b in head] + [b.moved(dz=8) for b in foot], textures,
          display=BED_ITEM_DISPLAY, cull=False, particle=W)


# ---- Tent: a ridge tent over both halves; the way in is at the foot end ------------------------------
TENT = {"pole": "minecraft:block/stripped_spruce_log", "dark": "minecraft:block/black_wool", "peg": "minecraft:block/iron_block"}


def tent_body():
    layers = [(0, 3, 0.5, 15.5), (3, 5.5, 2, 14), (5.5, 7.5, 3.5, 12.5), (7.5, 9, 5, 11), (9, 10, 6.5, 9.5)]
    return [Box((x1, y1, 0), (x2, y2, 16), W) for y1, y2, x1, x2 in layers]


tent_head = tent_body() + [Box((7.5, 0, 0.5), (8.5, 10.5, 1.5), "#pole"), Box((7.5, 10, 0), (8.5, 10.5, 16), "#pole"),
                           Box((7.5, 0, -1.5), (8.5, 1, -0.5), "#peg")]
tent_foot = tent_body() + [Box((7.5, 0, 14.5), (8.5, 10.5, 15.5), "#pole"), Box((7.5, 10, 0), (8.5, 10.5, 16), "#pole"),
                           Box((5.5, 0, 15.75), (10.5, 6.5, 16.25), "#dark"), Box((7.5, 0, 16.5), (8.5, 1, 17.5), "#peg")]
bed("tent", tent_head, tent_foot, TENT)

# ---- Sleeping bag: a quilted bag with a hood at the head end -----------------------------------------
BAG = {"lining": "minecraft:block/white_wool"}
bag_head = [Box((2, 0, 0.5), (14, 2.5, 16), W), Box((2.5, 2.5, 1), (13.5, 3.5, 5.5), W),
            Box((3.5, 2.5, 5.5), (12.5, 2.75, 8), "#lining")]
bag_foot = [Box((2, 0, 0), (14, 2.5, 15), W), Box((3, 0, 15), (13, 2, 15.5), W)]
bag_foot += [Box((2, 2.5, z), (14, 2.75, z + 0.5), W) for z in (3, 7, 11)]
bed("sleeping_bag", bag_head, bag_foot, BAG)

# ---- Hammock: a cloth slung between two posts on a frame ----------------------------------------
FRAME = {"frame": "minecraft:block/spruce_log", "rope": "minecraft:block/white_wool"}
ham_head = [Box((7, 0, 0.5), (9, 1, 16), "#frame"), Box((7, 0, 0.5), (9, 15, 2.5), "#frame"),
            Box((2, 10, 2.5), (14, 11, 5), W), Box((2, 8.5, 5), (14, 9.5, 10), W), Box((2, 7, 10), (14, 8, 16), W),
            Box((7.75, 11, 2), (8.25, 14.5, 2.5), "#rope"), Box((3, 11, 2.5), (13, 11.5, 3), "#rope")]
ham_foot = [Box((7, 0, 0), (9, 1, 15.5), "#frame"), Box((7, 0, 13.5), (9, 15, 15.5), "#frame"),
            Box((2, 7, 0), (14, 8, 6), W), Box((2, 8.5, 6), (14, 9.5, 11), W), Box((2, 10, 11), (14, 11, 13.5), W),
            Box((7.75, 11, 13.5), (8.25, 14.5, 14), "#rope"), Box((3, 11, 13), (13, 11.5, 13.5), "#rope")]
bed("hammock", ham_head, ham_foot, FRAME)

# ---- Camp chair: a folding chair, cloth over a dark frame ---------------------------------------
CHAIR = {"frame": "minecraft:block/gray_concrete"}
chair = [Box((x, 0, z), (x + 1, 7, z + 1), "#frame") for x in (2.5, 12.5) for z in (2.5, 12.5)]
chair += [Box((2.5, 6, 2.5), (13.5, 7, 13.5), W), Box((2.5, 7, 12.5), (13.5, 16, 13.5), W),
          Box((2, 9, 3), (3, 10, 12), "#frame"), Box((13, 9, 3), (14, 10, 12), "#frame"),
          Box((2.5, 7, 3), (3.5, 9, 4), "#frame"), Box((12.5, 7, 3), (13.5, 9, 4), "#frame")]
write(ROOM, "camp_chair", chair, CHAIR, particle=W)

# ---- Log bench: half a log on two stubs ---------------------------------------------------------
write(ROOM, "log_bench", [Box((0, 2, 4), (16, 7, 12), L, faces={"up": S}),
                          Box((2, 0, 5), (5, 2, 11), L), Box((11, 0, 5), (14, 2, 11), L)])

# ---- Rocking chair: on curved runners, with a spindle back --------------------------------------
rock = [Box((2.5, 0, 1), (3.5, 1, 15), S), Box((12.5, 0, 1), (13.5, 1, 15), S),
        Box((2.5, 1, 0), (3.5, 2, 1), S), Box((12.5, 1, 0), (13.5, 2, 1), S),
        Box((2.5, 1, 15), (3.5, 2, 16), S), Box((12.5, 1, 15), (13.5, 2, 16), S)]
rock += [Box((x, 1, z), (x + 1, 8, z + 1), P) for x in (2.5, 12.5) for z in (3, 12)]
rock += [Box((2, 7, 2), (14, 8.5, 14), P), Box((2.5, 8.5, 12.5), (3.5, 16, 13.5), P), Box((12.5, 8.5, 12.5), (13.5, 16, 13.5), P),
         Box((3.5, 15, 12.75), (12.5, 16, 13.25), P)]
rock += [Box((x, 8.5, 12.75), (x + 0.75, 15, 13.25), S) for x in (5, 7, 9, 11)]
rock += [Box((2.5, 10.5, 3), (3.5, 11.5, 12.5), P), Box((12.5, 10.5, 3), (13.5, 11.5, 12.5), P)]
write(ROOM, "rocking_chair", rock)

# ---- Campfire grill: stones round a log fire, a grate on top ------------------------------------
GRILL = {"stone": "minecraft:block/cobblestone", "logs": "minecraft:block/spruce_log", "grate": "minecraft:block/iron_bars",
         "ash": "minecraft:block/gray_concrete_powder", "fire": "minecraft:block/campfire_fire", "steel": "minecraft:block/iron_block"}


def campfire(lit):
    parts = [Box((0, 0, 0), (16, 1, 16), "#ash")]
    parts += [Box((x, 0, z), (x + 4, 4, z + 4), "#stone") for x, z in ((0, 0), (12, 0), (0, 12), (12, 12), (6, 0), (6, 12), (0, 6), (12, 6))]
    parts += [Box((3, 1, 6), (13, 3, 8), "#logs"), Box((6, 3, 3), (8, 5, 13), "#logs"), Box((8, 1, 4), (10, 3, 12), "#logs")]
    if lit:
        parts += [Box((4, 3, 7.5), (12, 10, 8.5), "#fire", glow=True), Box((7.5, 3, 4), (8.5, 10, 12), "#fire", glow=True)]
    parts += [Box((1, 10.5, 1), (15, 11, 15), "#grate"), Box((0.5, 4, 0.5), (1.5, 11, 1.5), "#steel"), Box((14.5, 4, 0.5), (15.5, 11, 1.5), "#steel"),
              Box((0.5, 4, 14.5), (1.5, 11, 15.5), "#steel"), Box((14.5, 4, 14.5), (15.5, 11, 15.5), "#steel")]
    return parts


write(ROOM, "campfire_grill", campfire(False), GRILL, particle="#stone", render_type="minecraft:cutout")
write(ROOM, "campfire_grill_on", campfire(True), GRILL, particle="#stone", render_type="minecraft:cutout")

# ---- Wood stove: a black iron stove with a glass door and a flue --------------------------------
STOVE = {"iron": "minecraft:block/black_concrete", "trim": "minecraft:block/gray_concrete",
         "glass": "minecraft:block/black_stained_glass", "fire": "minecraft:block/magma"}


def wood_stove(lit):
    parts = [Box((x, 0, z), (x + 1.5, 2, z + 1.5), "#iron") for x in (2, 12.5) for z in (2, 12.5)]
    parts += [Box((2, 2, 2), (14, 11, 14), "#iron"), Box((1.5, 11, 1.5), (14.5, 12, 14.5), "#trim"),
              Box((6, 12, 9), (10, 16, 13), "#iron"),
              Box((4, 3.5, 1.5), (12, 9.5, 2), "#trim"),
              Box((5, 4.5, 1.25), (11, 8.5, 1.5), "#fire" if lit else "#glass", glow=lit)]
    return parts


write(ROOM, "wood_stove", wood_stove(False), STOVE, particle="#iron")
write(ROOM, "wood_stove_on", wood_stove(True), STOVE, particle="#iron")

# ---- Cooler: a painted box with a white lid and a handle ----------------------------------------
COOLER = {"lid": "minecraft:block/white_concrete", "handle": "minecraft:block/gray_concrete"}


def cooler(opened):
    parts = [Box((1, 0, 3), (15, 8, 13), "#color"), Box((1, 0, 2.75), (15, 1, 3), "#lid"),
             Box((0.5, 4, 6), (1, 6, 10), "#handle"), Box((15, 4, 6), (15.5, 6, 10), "#handle")]
    if opened:
        parts.append(Box((1, 8, 12), (15, 18, 14), "#lid"))
    else:
        parts += [Box((1, 8, 3), (15, 10, 13), "#lid"), Box((5, 10, 7), (11, 11, 9), "#handle")]
    return parts


write(ROOM, "cooler", cooler(False), COOLER, particle="#color")
write(ROOM, "cooler_open", cooler(True), COOLER, particle="#color")

# ---- Lantern post: a post with an arm and a hanging lantern -------------------------------------
LANTERN = {"lantern": "minecraft:block/lantern", "chain": "minecraft:block/chain", "light": "minecraft:block/ochre_froglight_side",
           "dark": "minecraft:block/black_concrete"}


def lantern_post(on):
    return [Box((6.5, 0, 6.5), (9.5, 1, 9.5), L), Box((7, 1, 7), (9, 16, 9), L),
            Box((7.5, 14, 2), (8.5, 15, 7), L),
            Box((7.75, 11, 2.75), (8.25, 14, 3.25), "#chain"),
            Box((5.5, 6, 0.5), (10.5, 7, 5.5), "#dark"), Box((6, 7, 1), (10, 10.5, 5), "#light" if on else "#lantern", glow=on),
            Box((5.5, 10.5, 0.5), (10.5, 11, 5.5), "#dark")]


write(ROOM, "lantern_post", lantern_post(False), LANTERN, particle=L)
write(ROOM, "lantern_post_on", lantern_post(True), LANTERN, particle=L)

# ---- Firewood rack: an open frame stacked with logs ---------------------------------------------
rack = [Box((0, 0, 3), (2, 14, 5), P), Box((0, 0, 11), (2, 14, 13), P), Box((14, 0, 3), (16, 14, 5), P), Box((14, 0, 11), (16, 14, 13), P),
        Box((0, 0, 5), (16, 1, 11), P)]
rack += [Box((2, y, z), (14, y + 3, z + 3), L) for y in (1, 4, 7, 10) for z in (4.5, 8.5)]
write(ROOM, "firewood_rack", rack)

# ---- Mounted antlers: a shield-shaped plaque with a pair of antlers ------------------------------
ANTLERS = {"plaque": "minecraft:block/dark_oak_planks", "antler": "minecraft:block/stripped_birch_log"}
antlers = [Box((5, 5, 14.5), (11, 12, 16), "#plaque"), Box((6, 4, 14.5), (10, 5, 16), "#plaque"),
           Box((6.5, 7.5, 13.5), (9.5, 10, 14.5), "#plaque")]
for side in (-1, 1):
    x = 8 + side * 1.5
    antlers += [Box((min(x, x + side * 3), 9.5, 13.25), (max(x, x + side * 3), 10.5, 14.25), "#antler"),
                Box((min(x + side * 3, x + side * 4), 9.5, 13.25), (max(x + side * 3, x + side * 4), 14, 14.25), "#antler"),
                Box((min(x + side * 4, x + side * 6), 13, 13.25), (max(x + side * 4, x + side * 6), 14, 14.25), "#antler"),
                Box((min(x + side * 1.5, x + side * 2.5), 10.5, 13.25), (max(x + side * 1.5, x + side * 2.5), 13, 14.25), "#antler")]
write(ROOM, "mounted_antlers", antlers, ANTLERS, particle="#plaque")
