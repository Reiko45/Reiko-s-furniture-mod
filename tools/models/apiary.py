"""Model templates for the apiary and candle shop."""
from modelkit import *  # noqa: F401,F403

ROOM = "apiary"
P, L = "#planks", "#log"
FRONT_ONLY = ("south", "east", "west", "up", "down")

# ---- Hive box: two stacked boxes on a base under a metal roof, with an entrance slit; honey drips when full ----
HIVE = {"roof": "minecraft:block/iron_block", "hole": "minecraft:block/black_concrete", "honey": "minecraft:block/honey_block_side"}


def hive(full):
    boxes = [Box((1, 0, 1), (15, 2, 15), L),
             Box((1.5, 2, 1.5), (14.5, 7, 14.5), P), Box((2, 7, 2), (14, 7.5, 14), L),
             Box((1.5, 7.5, 1.5), (14.5, 12.5, 14.5), P),
             Box((1, 12.5, 1), (15, 14, 15), "#roof"),
             Box((5, 2.5, 1.4), (11, 3.5, 1.4), "#hole", skip=FRONT_ONLY)]
    if full:
        boxes += [Box((3, 8.5, 1.3), (5, 12, 1.3), "#honey", skip=FRONT_ONLY), Box((3.5, 6.5, 1.3), (4.5, 8.5, 1.3), "#honey", skip=FRONT_ONLY),
                  Box((10, 9, 1.3), (12.5, 12, 1.3), "#honey", skip=FRONT_ONLY), Box((11, 7, 1.3), (12, 9, 1.3), "#honey", skip=FRONT_ONLY)]
    return boxes


write(ROOM, "hive_box", hive(False), HIVE)
write(ROOM, "hive_box_honey", hive(True), HIVE)

# ---- Flower cart: a planked cart full of soil on wheels; three plants grow in it ----------------------------
write(ROOM, "flower_cart", [
    Box((0, 4, 2), (16, 8.5, 14), P, skip=("up",)),
    Box((1, 8.5, 3), (15, 8.5, 13), "#soil", skip=("down", "north", "south", "east", "west")),
    Box((0, 8.5, 2), (16, 9.5, 3), P), Box((0, 8.5, 13), (16, 9.5, 14), P),
    Box((0, 8.5, 3), (1, 9.5, 13), P), Box((15, 8.5, 3), (16, 9.5, 13), P),
    Box((3, 0, 0.5), (7, 4, 2), L), Box((9, 0, 0.5), (13, 4, 2), L),
    Box((3, 0, 14), (7, 4, 15.5), L), Box((9, 0, 14), (13, 4, 15.5), L)],
    {"soil": "minecraft:block/rooted_dirt"})

# ---- Honey and candle shelf: two shelves between two sides, on the wall, with a honeycomb trim -------------
write(ROOM, "honey_shelf", [Box((0, 1, 9), (16, 2, 16), P), Box((0, 8, 9), (16, 9, 16), P), Box((0, 15, 9), (16, 16, 16), P),
                            Box((0, 2, 9), (1, 15, 16), P), Box((15, 2, 9), (16, 15, 16), P),
                            Box((1, 2, 15.5), (15, 15, 16), P),
                            Box((1, 15.5, 8.75), (15, 16, 9), "#comb"), Box((1, 8.5, 8.75), (15, 9, 9), "#comb")],
      {"comb": "minecraft:block/honeycomb_block"})

# ---- Honey extractor: a steel drum with a crank on the lid and a spout at the front (the crank turns) ------
STEEL = {"steel": "minecraft:block/iron_block", "lid": "minecraft:block/light_gray_concrete", "wood": "minecraft:block/spruce_planks"}


def extractor(turned):
    handle = Box((5, 14.5, 7.5), (7.5, 15.5, 8.5), "#wood") if turned else Box((8.5, 14.5, 7.5), (11, 15.5, 8.5), "#wood")
    return [Box((3, 0, 3), (13, 12, 13), "#steel"), Box((2.5, 12, 2.5), (13.5, 13, 13.5), "#lid"),
            Box((7.5, 13, 7.5), (8.5, 15.5, 8.5), "#steel"), handle,
            Box((7, 2, 2), (9, 3, 3), "#steel"), Box((7.5, 1.5, 1.5), (8.5, 2, 2.5), "#steel")]


write(ROOM, "honey_extractor", extractor(False), STEEL, particle="#steel")
write(ROOM, "honey_extractor_on", extractor(True), STEEL, particle="#steel")

# ---- Candle maker: a wax pot over a little fire and a rack of candles drying ------------------------------
MAKER = {"planks": "minecraft:block/spruce_planks", "iron": "minecraft:block/iron_block", "wax": "minecraft:block/honeycomb_block",
         "candle": "minecraft:block/candle", "fire": "minecraft:block/fire_0"}


def candle_maker(lit):
    boxes = [Box((1, 0, 3), (15, 2, 13), "#planks"),
             Box((3, 3, 4), (9, 8, 12), "#iron", skip=("up",)), Box((3.5, 7, 4.5), (8.5, 7, 11.5), "#wax", skip=("down", "north", "south", "east", "west")),
             Box((3, 2, 4), (4, 3, 5), "#iron"), Box((8, 2, 4), (9, 3, 5), "#iron"), Box((3, 2, 11), (4, 3, 12), "#iron"), Box((8, 2, 11), (9, 3, 12), "#iron"),
             Box((10, 2, 5), (11, 12, 6), "#planks"), Box((14, 2, 5), (15, 12, 6), "#planks"),
             Box((10, 2, 10), (11, 12, 11), "#planks"), Box((14, 2, 10), (15, 12, 11), "#planks"),
             Box((10, 11, 6), (15, 12, 10), "#planks"),
             Box((11.5, 6, 7.5), (12.5, 11, 8.5), "#candle"), Box((13, 6.5, 7.5), (14, 11, 8.5), "#candle")]
    if lit:
        boxes.append(Box((4.5, 2, 6), (7.5, 3, 10), "#fire", glow=True))
    return boxes


write(ROOM, "candle_maker", candle_maker(False), MAKER, particle="#planks", render_type="minecraft:cutout")
write(ROOM, "candle_maker_on", candle_maker(True), MAKER, particle="#planks", render_type="minecraft:cutout")

# ---- Candelabra: a brass stand with three arms of beeswax candles (lit, their flames glow) ----------------
BRASS = {"brass": "minecraft:block/gold_block", "candle": "minecraft:block/candle", "flame": "minecraft:block/ochre_froglight_side"}


def candelabra(lit):
    boxes = [Box((6, 0, 6), (10, 1, 10), "#brass"), Box((7.5, 1, 7.5), (8.5, 10, 8.5), "#brass"),
             Box((4, 9, 7.5), (12, 10, 8.5), "#brass"),
             Box((3.5, 10, 7), (5.5, 11, 9), "#brass"), Box((7, 11, 7), (9, 12, 9), "#brass"), Box((10.5, 10, 7), (12.5, 11, 9), "#brass"),
             Box((7.5, 10, 7.5), (8.5, 11, 8.5), "#brass"),
             Box((4, 11, 7.5), (5, 14, 8.5), "#candle"), Box((7.5, 12, 7.5), (8.5, 15, 8.5), "#candle"), Box((11, 11, 7.5), (12, 14, 8.5), "#candle")]
    if lit:
        boxes += [Box((4.25, 14, 7.75), (4.75, 15, 8.25), "#flame", glow=True), Box((7.75, 15, 7.75), (8.25, 16, 8.25), "#flame", glow=True),
                  Box((11.25, 14, 7.75), (11.75, 15, 8.25), "#flame", glow=True)]
    return boxes


write(ROOM, "candelabra", candelabra(False), BRASS, particle="#brass")
write(ROOM, "candelabra_on", candelabra(True), BRASS, particle="#brass")

# ---- Bee smoker: a tin can with a spout and leather bellows at the back -----------------------------------
write(ROOM, "bee_smoker", [Box((6, 0, 6), (10, 8, 10), "#tin"), Box((6.5, 8, 6.5), (9.5, 9, 9.5), "#tin"),
                           Box((7.5, 9, 6.5), (8.5, 11, 7.5), "#tin"),
                           Box((6, 1, 10), (10, 7, 12), "#leather"), Box((7, 2, 12), (9, 6, 12.5), "#wood")],
      {"tin": "minecraft:block/iron_block", "leather": "minecraft:block/brown_wool", "wood": "minecraft:block/spruce_planks"},
      particle="#tin")
