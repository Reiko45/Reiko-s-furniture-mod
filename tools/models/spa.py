"""Model templates for the spa and pool."""
from modelkit import *  # noqa: F401,F403

ROOM = "spa"
P = "#planks"
W = "#wool"

# ---- Hot tub: a floor, a wall on each side that has no tub next to it, and water when filled ---------
TUB = {"tile": "minecraft:block/quartz_block_side", "rim": "minecraft:block/stripped_spruce_log",
       "floor": "minecraft:block/cyan_terracotta", "water": "minecraft:block/water_still"}
tub_floor = [Box((0, 0, 0), (16, 2, 16), "#floor", faces={"down": "#tile"})]
tub_wall = [Box((0, 0, 0), (16, 12, 2), "#tile"), Box((0, 12, 0), (16, 13, 2.5), "#rim")]
tub_water = [Box((0, 10.5, 0), (16, 10.5, 16), "#water", skip=("down", "north", "south", "east", "west"), tint=True)]
write(ROOM, "hot_tub_base", tub_floor, TUB, particle="#tile")
write(ROOM, "hot_tub_wall", tub_wall, TUB, particle="#tile")
write(ROOM, "hot_tub_water", tub_water, TUB, particle="#tile")
write(ROOM, "hot_tub_item", tub_floor + rotate_ccw(rotate_ccw(tub_wall)) + tub_wall + rotate_ccw(tub_wall) + rotate_cw(tub_wall)
      + tub_water, TUB, particle="#tile")

# ---- Sauna heater: a dark stove with a glowing window, piled with stones -------------------------
HEATER = {"metal": "minecraft:block/gray_concrete", "fire": "minecraft:block/magma",
          "stone": "minecraft:block/cobblestone", "stone2": "minecraft:block/andesite", "bars": "minecraft:block/iron_bars"}
heater = [Box((2, 0, 2), (14, 9, 14), "#metal"),
          Box((5, 2, 1.75), (11, 6, 2), "#fire", glow=True),
          Box((2.5, 9, 2.5), (13.5, 12, 13.5), "#stone"),
          Box((4, 12, 4), (9, 14, 9), "#stone2"), Box((8, 12, 7), (12, 13.5, 12), "#stone"),
          Box((4.5, 12, 9.5), (8, 13, 12.5), "#stone2")]
heater += [Box((x, 9, z), (x + 0.5, 13, z + 0.5), "#metal") for x in (2, 13.5) for z in (2, 13.5)]
write(ROOM, "sauna_heater", heater, HEATER, particle="#metal")

# ---- Sauna bench: slats on a frame -------------------------------------------------------------
bench = [Box((0, 7, z), (16, 8, z + 2.5), P) for z in (2, 5, 8, 11)]
bench += [Box((x, 0, 2.5), (x + 1.5, 7, 4), P) for x in (1, 13.5)] + [Box((x, 0, 12), (x + 1.5, 7, 13.5), P) for x in (1, 13.5)]
bench += [Box((1, 5.5, 4), (2.5, 7, 12), P), Box((13.5, 5.5, 4), (15, 7, 12), P)]
write(ROOM, "sauna_bench", bench)

# ---- Massage table: a padded top on birch legs, with a face rest -----------------------------------
FRAME = {"frame": "minecraft:block/birch_planks"}
table = [Box((x, 0, z), (x + 1.5, 9, z + 1.5), "#frame") for x in (2, 12.5) for z in (1, 13.5)]
table += [Box((1, 9, 0), (15, 11, 16), W), Box((2, 8, 1), (14, 9, 15), "#frame")]
write(ROOM, "massage_table", table, FRAME, particle=W)

# ---- Pool ladder: two steel rails with steps, bent over the edge at the top ------------------------
LADDER = {"steel": "minecraft:block/iron_block", "step": "minecraft:block/smooth_stone"}
ladder = [Box((2, 0, 13), (3, 15, 14), "#steel"), Box((13, 0, 13), (14, 15, 14), "#steel"),
          Box((2, 15, 13), (3, 16, 16), "#steel"), Box((13, 15, 13), (14, 16, 16), "#steel")]
ladder += [Box((3, y, 12.5), (13, y + 1, 14.5), "#step") for y in (2, 7, 12)]
write(ROOM, "pool_ladder", ladder, LADDER, particle="#steel")

# ---- Diving board: a white board on a blue stand at the back; the tip points north -----------------
BOARD = {"board": "minecraft:block/white_concrete", "stand": "minecraft:block/blue_concrete", "grip": "minecraft:block/light_gray_concrete"}
write(ROOM, "diving_board", [Box((3, 4, 0), (13, 5, 16), "#board", faces={"up": "#grip"}),
                             Box((4, 0, 11), (12, 4, 16), "#stand"), Box((5, 3, 6), (11, 4, 11), "#stand")], BOARD, particle="#board")

# ---- Sun lounger: a white frame and a cushion, raised at the head end -------------------------------
LOUNGER = {"frame": "minecraft:block/white_concrete"}
lounger = [Box((x, 0, z), (x + 1, 4, z + 1), "#frame") for x in (2.5, 12.5) for z in (1, 14)]
lounger += [Box((2, 4, 0), (14, 5, 16), "#frame"), Box((2.5, 5, 0.5), (13.5, 6.5, 10), W),
            Box((2.5, 5, 10), (13.5, 8.5, 12.5), W), Box((2.5, 5, 12.5), (13.5, 11.5, 14.5), W),
            Box((2.5, 5, 14.5), (13.5, 14, 16), W)]
write(ROOM, "sun_lounger", lounger, LOUNGER, particle=W)

# ---- Beach umbrella: a pole on a base, with a wide striped canopy above ----------------------------
UMBRELLA = {"pole": "minecraft:block/white_concrete"}
umbrella_lower = [Box((5, 0, 5), (11, 2, 11), "#pole"), Box((7.5, 2, 7.5), (8.5, 16, 8.5), "#pole", skip=("up",))]
umbrella_upper = [Box((7.5, 0, 7.5), (8.5, 9, 8.5), "#pole", skip=("down",)),
                  Box((-8, 9, -8), (24, 10, 24), W), Box((-4, 10, -4), (20, 11, 20), W), Box((2, 11, 2), (14, 12, 14), W),
                  Box((7.5, 12, 7.5), (8.5, 13.5, 8.5), "#pole")]
write(ROOM, "parasol_lower", umbrella_lower, UMBRELLA, particle=W)
write(ROOM, "parasol_upper", umbrella_upper, UMBRELLA, particle=W)
write(ROOM, "parasol_item", [Box((6, 0, 6), (10, 1, 10), "#pole"), Box((7.5, 1, 7.5), (8.5, 12, 8.5), "#pole"),
                                    Box((1, 12, 1), (15, 13, 15), W), Box((4, 13, 4), (12, 14, 12), W)], UMBRELLA, particle=W)

# ---- Pool float: an inflatable ring -------------------------------------------------------------
ring = [Box((1, 0, 1), (15, 3, 4), "#color"), Box((1, 0, 12), (15, 3, 15), "#color"),
        Box((1, 0, 4), (4, 3, 12), "#color"), Box((12, 0, 4), (15, 3, 12), "#color"),
        Box((2, 3, 2), (14, 3.5, 3), "#color"), Box((2, 3, 13), (14, 3.5, 14), "#color")]
write(ROOM, "pool_float", ring, {}, particle="#color")
