"""Model templates for the gym and sports room."""
from modelkit import *  # noqa: F401,F403

ROOM = "gym"
P = "#planks"
W = "#wool"

# ---- Treadmill: you step on at the open (north) end and face the console at the back --------------
TREAD = {"frame": "minecraft:block/black_concrete", "belt": "minecraft:block/gray_concrete",
         "moving": "reikos_furniture:block/gym/treadmill_belt", "steel": "minecraft:block/iron_block",
         "screen": "minecraft:block/black_stained_glass", "lit": "minecraft:block/light_blue_concrete"}


def treadmill(on):
    return [Box((1, 0, 0), (15, 2, 14), "#frame"),
            Box((2, 2, 0.5), (14, 2.5, 13.5), "#moving" if on else "#belt"),
            Box((1, 2, 0), (2, 3, 14), "#frame"), Box((14, 2, 0), (15, 3, 14), "#frame"),
            Box((1.5, 0, 13), (3, 14, 14.5), "#steel"), Box((13, 0, 13), (14.5, 14, 14.5), "#steel"),
            Box((1.5, 12.5, 6), (2.5, 13.5, 14), "#steel"), Box((13.5, 12.5, 6), (14.5, 13.5, 14), "#steel"),
            Box((3, 13, 12.5), (13, 16, 15), "#frame"),
            Box((4, 13.5, 12.25), (12, 15.5, 12.5), "#lit" if on else "#screen", glow=on)]


write(ROOM, "treadmill", treadmill(False), TREAD, particle="#frame")
write(ROOM, "treadmill_on", treadmill(True), TREAD, particle="#frame")

# ---- Exercise bike: a flywheel at the front, handlebars, and a saddle at the back -----------------
BIKE = {"frame": "minecraft:block/black_concrete", "steel": "minecraft:block/iron_block", "seat": "minecraft:block/black_wool",
        "wheel": "minecraft:block/gray_concrete"}
write(ROOM, "exercise_bike", [Box((7, 0, 1), (9, 1, 15), "#frame"), Box((4, 0, 1), (12, 1, 2.5), "#frame"),
                              Box((4, 0, 13.5), (12, 1, 15), "#frame"),
                              Box((7.5, 1, 11), (8.5, 9, 12), "#steel"), Box((6, 9, 9.5), (10, 10.5, 13.5), "#seat"),
                              Box((7, 1, 3), (9, 8, 5), "#frame"), Box((7.25, 2, 1.5), (8.75, 8, 6.5), "#wheel"),
                              Box((7.5, 8, 3), (8.5, 14, 4), "#steel"), Box((4.5, 14, 2.5), (11.5, 15, 3.5), "#steel"),
                              Box((7.5, 4, 7), (8.5, 5, 10), "#steel")], BIKE, particle="#frame")

# ---- Weight bench: a padded bench with a barbell on uprights at the head end --------------------
WEIGHTS = {"frame": "minecraft:block/black_concrete", "pad": "minecraft:block/red_wool", "steel": "minecraft:block/iron_block",
           "plate": "minecraft:block/black_concrete"}
write(ROOM, "weight_bench", [Box((5, 0, 1), (11, 1, 15), "#frame"), Box((7, 1, 2), (9, 5.5, 4), "#frame"),
                             Box((7, 1, 11), (9, 5.5, 13), "#frame"), Box((4.5, 5.5, 0.5), (11.5, 7, 15.5), "#pad"),
                             Box((1, 0, 13), (2, 13, 14.5), "#steel"), Box((14, 0, 13), (15, 13, 14.5), "#steel"),
                             Box((-2, 12, 13.25), (18, 12.75, 14), "#steel"),
                             Box((-1.5, 10, 12), (0, 15, 15.5), "#plate"), Box((16, 10, 12), (17.5, 15, 15.5), "#plate")],
      WEIGHTS, particle="#frame")

# ---- Punching bag: hangs on a chain; it tilts back for a moment when hit ------------------------------
BAG = {"chain": "minecraft:block/chain", "strap": "minecraft:block/black_concrete"}


def bag(swinging):
    tilt = {"origin": [8, 16, 8], "axis": "x", "angle": 22.5} if swinging else None
    parts = [Box((7.5, 13, 7.5), (8.5, 16, 8.5), "#chain", rotation=tilt),
             Box((5, 12, 5), (11, 13, 11), "#strap", rotation=tilt),
             Box((5, 2, 5), (11, 12, 11), W, rotation=tilt),
             Box((5.25, 1, 5.25), (10.75, 2, 10.75), "#strap", rotation=tilt)]
    return [b for b in parts]


write(ROOM, "punching_bag", bag(False), BAG, particle=W, render_type="minecraft:cutout")
write(ROOM, "punching_bag_swinging", bag(True), BAG, particle=W, render_type="minecraft:cutout")

# ---- Yoga mat: flat, rolled up a little at one end ----------------------------------------------
write(ROOM, "yoga_mat", [Box((1, 0, 0), (15, 0.5, 13), W), Box((1, 0, 13), (15, 2.5, 15.5), W)], {}, particle=W)

# ---- Dumbbell rack: two shelves of dumbbells -----------------------------------------------------
RACK = {"frame": "minecraft:block/black_concrete", "steel": "minecraft:block/iron_block", "plate": "minecraft:block/gray_concrete"}
rack = [Box((1, 0, 4), (2, 10, 12), "#frame"), Box((14, 0, 4), (15, 10, 12), "#frame"),
        Box((2, 3, 5), (14, 4, 11), "#frame"), Box((2, 7, 6), (14, 8, 11), "#frame")]
for i, x in enumerate((3, 7, 11)):
    for y, z in ((4, 5.5), (8, 6.5)):
        rack += [Box((x, y + 0.75, z), (x + 2, y + 1.25, z + 4), "#steel"),
                 Box((x - 0.25, y, z - 0.5), (x + 2.25, y + 2, z + 0.75), "#plate"),
                 Box((x - 0.25, y, z + 3.25), (x + 2.25, y + 2, z + 4.5), "#plate")]
write(ROOM, "dumbbell_rack", rack, RACK, particle="#frame")

# ---- Sports locker: a tall painted locker with vents and a handle ----------------------------------
LOCKER = {"dark": "minecraft:block/black_concrete", "handle": "minecraft:block/iron_block"}


def locker(half, opened):
    parts = [Box((1, 0, 2), (15, 16, 16), "#color")]
    door_parts = [Box((1.5, 0 if half == "upper" else 1, 1), (14.5, 15 if half == "upper" else 16, 2), "#color")]
    if half == "upper":
        door_parts += [Box((4, y, 0.75), (12, y + 0.5, 1), "#dark") for y in (11, 12.5, 14)]
    else:
        door_parts += [Box((12, 14, 0.5), (13, 16, 1), "#handle"), Box((4, 2, 0.75), (12, 2.5, 1), "#dark")]
    if opened:
        # The door swings out to the left, edge on.
        door_parts = [Box((1, 0 if half == "upper" else 1, -12), (2, 15 if half == "upper" else 16, 1), "#color")]
        parts.append(Box((2, 0, 2), (14, 16, 2.25), "#dark"))
    return parts + door_parts


write(ROOM, "sports_locker_lower", locker("lower", False), LOCKER, particle="#color")
write(ROOM, "sports_locker_upper", locker("upper", False), LOCKER, particle="#color")
write(ROOM, "sports_locker_lower_open", locker("lower", True), LOCKER, particle="#color")
write(ROOM, "sports_locker_upper_open", locker("upper", True), LOCKER, particle="#color")
write(ROOM, "sports_locker_item", locker("lower", False) + [b.moved(dy=16) for b in locker("upper", False)], LOCKER,
      display=TALL_ITEM_DISPLAY, cull=False, particle="#color")

# ---- Trophies: a cup with handles on a dark base --------------------------------------------------
cup = [Box((5, 0, 5), (11, 2, 11), "#base"), Box((7, 2, 7), (9, 5, 9), "#metal"), Box((6, 5, 6), (10, 6, 10), "#metal"),
       Box((5, 6, 5), (11, 12, 11), "#metal"), Box((4.5, 12, 4.5), (11.5, 13, 11.5), "#metal"),
       Box((3, 8, 7.5), (5, 11, 8.5), "#metal"), Box((11, 8, 7.5), (13, 11, 8.5), "#metal")]
for name, metal in (("gold_trophy", "minecraft:block/gold_block"), ("silver_trophy", "minecraft:block/iron_block"),
                    ("bronze_trophy", "minecraft:block/copper_block")):
    write(ROOM, name, cup, {"metal": metal, "base": "minecraft:block/black_concrete"}, particle="#metal")

# ---- Trophy shelf: a wall shelf with a back board -------------------------------------------------
write(ROOM, "trophy_shelf", [Box((0, 3, 9), (16, 5, 16), P), Box((0, 3, 15), (16, 14, 16), P),
                             Box((1, 1, 14), (2, 3, 15), P), Box((14, 1, 14), (15, 3, 15), P)])

# ---- Basketball hoop: a backboard on the wall, an orange rim and a net -------------------------------
HOOP = {"board": "minecraft:block/white_concrete", "red": "minecraft:block/red_concrete", "rim": "minecraft:block/orange_concrete",
        "net": "minecraft:block/cobweb", "steel": "minecraft:block/gray_concrete"}
hoop = [Box((1, 6, 15), (15, 16, 16), "#board"),
        Box((5, 9, 14.75), (11, 9.5, 15), "#red"), Box((5, 13, 14.75), (11, 13.5, 15), "#red"),
        Box((5, 9.5, 14.75), (5.5, 13, 15), "#red"), Box((10.5, 9.5, 14.75), (11, 13, 15), "#red"),
        Box((5, 8.5, 8), (11, 9, 8.75), "#rim"), Box((5, 8.5, 14), (11, 9, 14.75), "#rim"),
        Box((5, 8.5, 8.75), (5.75, 9, 14), "#rim"), Box((10.25, 8.5, 8.75), (11, 9, 14), "#rim"),
        Box((7, 7.5, 14.75), (9, 9, 15), "#steel"),
        Box((5.5, 4, 8.5), (10.5, 8.5, 13.5), "#net")]
write(ROOM, "basketball_hoop", hoop, HOOP, particle="#board", render_type="minecraft:cutout")
