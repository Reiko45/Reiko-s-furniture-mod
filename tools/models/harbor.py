"""Model templates for the ship cabin and harbor."""
import math

from modelkit import *  # noqa: F401,F403

ROOM = "harbor"
P, L = "#planks", "#log"
ALLOWED = (-45, -22.5, 0, 22.5, 45)


def bar(cx, cy, z1, z2, length, width, direction, tex):
    """A bar of the given length centred on (cx, cy), pointing at `direction` degrees (counterclockwise
    from +x in the model's x/y plane). Elements only turn in 22.5 degree steps up to 45, so the bar is laid
    along x or y, whichever is nearer, and turned the rest of the way about its own centre."""
    direction %= 180
    base = 0 if direction <= 45 or direction >= 135 else 90
    angle = direction - base
    if angle > 90:
        angle -= 180
    assert angle in ALLOWED, (direction, angle)
    hl, hw = length / 2, width / 2
    if base == 0:
        f, t = (cx - hl, cy - hw, z1), (cx + hl, cy + hw, z2)
    else:
        f, t = (cx - hw, cy - hl, z1), (cx + hw, cy + hl, z2)
    rotation = {"origin": [round(cx, 4), round(cy, 4), (z1 + z2) / 2], "axis": "z", "angle": angle} if angle else None
    return Box(f, t, tex, rotation=rotation)


# ---- Ship's wheel: an eight-spoked wheel with handles on a post. It spins in 22.5 degree steps; with eight
# spokes, every other step looks the same, so two models do. The wheel is on the north (front) side. --------
def ships_wheel(turned):
    cx, cy, z1, z2 = 8, 10, 4, 5
    turn = 22.5 if turned else 0
    boxes = [Box((5, 0, 6), (11, 1.5, 12), L), Box((6.5, 1.5, 7), (9.5, 11, 10.5), P),
             Box((7.5, 9.5, 5), (8.5, 10.5, 7), L)]
    rim, length = 5.0, 2 * 5.5 * math.tan(math.radians(22.5))
    for k in range(8):
        normal = turn + 45 * k
        x = cx + rim * math.cos(math.radians(normal))
        y = cy + rim * math.sin(math.radians(normal))
        boxes.append(bar(x, y, z1, z2, length, 1, normal + 90, P))
    for k in range(4):
        boxes.append(bar(cx, cy, z1 + 0.1, z2 - 0.1, 13, 0.8, turn + 45 * k, P))
    for k in range(8):
        a = turn + 45 * k
        x = cx + 7.5 * math.cos(math.radians(a))
        y = cy + 7.5 * math.sin(math.radians(a))
        boxes.append(bar(x, y, z1 - 0.25, z2 + 0.25, 2, 1.3, a, L))
    boxes.append(bar(cx, cy, z1 - 1, z2 + 0.5, 2.5, 2.5, turn, L))
    return boxes


write(ROOM, "ships_wheel", ships_wheel(False))
write(ROOM, "ships_wheel_turned", ships_wheel(True))

# ---- Captain's chair: a wooden armchair with a spindle back and a red cushion (the sitter looks north) -----
chair = [Box((1.5, 8, 1.5), (14.5, 9.5, 14.5), P), Box((2.5, 9.5, 2.5), (13.5, 10.5, 13), "#cushion")]
for x in (2, 12.5):
    for z in (2, 12.5):
        chair.append(Box((x, 0, z), (x + 1.5, 8, z + 1.5), L))
chair += [Box((1.5, 9.5, 13.5), (14.5, 11, 15), P), Box((1, 15, 13), (15, 17, 15.5), L),
          Box((1.5, 11, 13.75), (3, 15, 14.75), L), Box((13, 11, 13.75), (14.5, 15, 14.75), L)]
for x in (4.75, 7.25, 9.75, 12.25):
    chair.append(Box((x - 0.5, 11, 14), (x + 0.5, 15, 14.5), P))
for x in (1, 13):
    chair += [Box((x, 13, 3), (x + 2, 14, 14), P), Box((x + 0.5, 9.5, 3.5), (x + 1.5, 13, 4.5), L)]
write(ROOM, "captains_chair", chair, {"cushion": "minecraft:block/red_wool"})


# ---- Treasure chest: dark wood with brass bands and a lock; open, the lid stands up at 45 degrees on its
# hinge at the back and shows the gold inside. -----------------------------------------------------------------
def treasure_chest(opened):
    boxes = [Box((1, 0, 2), (15, 9, 14), "#wood"), Box((3, 0, 1.8), (4, 9, 14.2), "#brass"), Box((12, 0, 1.8), (13, 9, 14.2), "#brass")]
    lid = [Box((1, 9, 2), (15, 13, 14), "#wood"), Box((1.5, 13, 2.5), (14.5, 14.5, 13.5), "#wood"),
           Box((3, 9, 1.8), (4, 14.8, 14.2), "#brass"), Box((12, 9, 1.8), (13, 14.8, 14.2), "#brass"),
           Box((7, 8, 1.6), (9, 11, 2), "#brass")]
    if opened:
        hinge = {"origin": [8, 9, 14], "axis": "x", "angle": 45}
        for box in lid:
            box.rotation = hinge
        boxes += [Box((1.5, 8.5, 2.5), (14.5, 9.25, 13.5), "#gold"),
                  Box((4.5, 9.25, 5), (5.5, 10.25, 6), "#emerald"), Box((10, 9.25, 8.5), (11, 10.25, 9.5), "#diamond"),
                  Box((7, 9.25, 4), (9, 9.75, 6), "#gold")]
    else:
        boxes.append(Box((7.75, 8.75, 1.5), (8.25, 10, 1.6), "#keyhole"))
    return boxes + lid


CHEST = {"wood": "minecraft:block/dark_oak_planks", "brass": "minecraft:block/gold_block", "gold": "minecraft:block/raw_gold_block",
         "emerald": "minecraft:block/emerald_block", "diamond": "minecraft:block/diamond_block", "keyhole": "minecraft:block/black_concrete"}
write(ROOM, "treasure_chest", treasure_chest(False), CHEST, particle="#wood")
write(ROOM, "treasure_chest_open", treasure_chest(True), CHEST, particle="#wood")


# ---- Porthole: a brass plate that fills the wall, with a round glass window in a raised rim and bolts round
# it; open, the window swings out on its hinge (45 degrees). -----------------------------------------------
def porthole(opened):
    z1, z2 = 6, 10
    boxes = [Box((0, 13, z1), (16, 16, z2), "#brass"), Box((0, 0, z1), (16, 3, z2), "#brass"),
             Box((0, 3, z1), (3, 13, z2), "#brass"), Box((13, 3, z1), (16, 13, z2), "#brass")]
    for x1, x2 in ((3, 5), (11, 13)):  # round off the corners of the square hole
        for y1, y2 in ((3, 4), (12, 13)):
            boxes.append(Box((x1, y1, z1), (x2, y2, z2), "#brass"))
    for x1, x2 in ((3, 4), (12, 13)):
        for y1, y2 in ((4, 5), (11, 12)):
            boxes.append(Box((x1, y1, z1), (x2, y2, z2), "#brass"))
    for a in range(0, 360, 45):  # bolts
        x = 8 + 6.6 * math.cos(math.radians(a))
        y = 8 + 6.6 * math.sin(math.radians(a))
        boxes.append(Box((x - 0.5, y - 0.5, z1 - 0.4), (x + 0.5, y + 0.5, z1), "#bolt"))
    window = [Box((3, 3, 7.75), (13, 13, 8.25), "#glass"),
              Box((4, 3, 7), (12, 4, 7.75), "#rim"), Box((4, 12, 7), (12, 13, 7.75), "#rim"),
              Box((3, 4, 7), (4, 12, 7.75), "#rim"), Box((12, 4, 7), (13, 12, 7.75), "#rim")]
    if opened:
        for box in window:
            box.rotation = {"origin": [3, 8, 7], "axis": "y", "angle": 45}
        # the window's own round frame sits on the glass; with it swung out the hole shows through
    return boxes + window


PORTHOLE = {"brass": "minecraft:block/cut_copper", "bolt": "minecraft:block/gold_block", "rim": "minecraft:block/gold_block",
            "glass": "minecraft:block/glass"}
write(ROOM, "porthole", porthole(False), PORTHOLE, particle="#brass", render_type="minecraft:cutout")
write(ROOM, "porthole_open", porthole(True), PORTHOLE, particle="#brass", render_type="minecraft:cutout")


# ---- Ship's lantern: a copper lantern with glass sides, a candle inside and a ring on top ------------------
def lantern(lit):
    boxes = [Box((4, 0, 4), (12, 1.5, 12), "#metal"), Box((5, 1.5, 5), (11, 9, 11), "#glass"),
             Box((4, 9, 4), (12, 10.5, 12), "#metal"), Box((5.5, 10.5, 5.5), (10.5, 12, 10.5), "#metal"),
             Box((7.5, 12, 7.75), (8.5, 14, 8.25), "#metal"), Box((6.5, 13.5, 7.75), (9.5, 14.5, 8.25), "#metal"),
             Box((7, 1.5, 7), (9, 5, 9), "#candle")]
    for x in (4.5, 10.5):
        for z in (4.5, 10.5):
            boxes.append(Box((x, 1.5, z), (x + 1, 9, z + 1), "#metal"))
    if lit:
        boxes.append(Box((7.5, 5, 7.5), (8.5, 6.5, 8.5), "#flame", glow=True))
    return boxes


LANTERN = {"metal": "minecraft:block/cut_copper", "glass": "minecraft:block/glass", "candle": "minecraft:block/white_candle",
           "flame": "minecraft:block/ochre_froglight_side"}
write(ROOM, "ship_lantern", lantern(False), LANTERN, particle="#metal", render_type="minecraft:cutout")
write(ROOM, "ship_lantern_on", lantern(True), LANTERN, particle="#metal", render_type="minecraft:cutout")

# ---- Anchor: an iron anchor standing on its crown, with a ring, a stock and a turn of rope ---------------------
write(ROOM, "anchor", [Box((7, 1.5, 7.5), (9, 14, 8.5), "#iron"), Box((4, 12, 7.25), (12, 13, 8.75), "#iron"),
                       Box((6.5, 14, 7.6), (7, 16, 8.4), "#iron"), Box((9, 14, 7.6), (9.5, 16, 8.4), "#iron"),
                       Box((6.5, 15.5, 7.6), (9.5, 16, 8.4), "#iron"),
                       Box((6, 0.5, 7.25), (10, 2, 8.75), "#iron"), Box((3, 1.5, 7.5), (13, 2.5, 8.5), "#iron"),
                       Box((2, 2.5, 7.25), (4, 5, 8.75), "#iron"), Box((12, 2.5, 7.25), (14, 5, 8.75), "#iron"),
                       Box((2.5, 5, 7.5), (3.5, 6, 8.5), "#iron"), Box((12.5, 5, 7.5), (13.5, 6, 8.5), "#iron"),
                       Box((6.75, 9, 7.25), (9.25, 10, 8.75), "#rope"), Box((6.75, 10.5, 7.25), (9.25, 11.5, 8.75), "#rope")],
      {"iron": "minecraft:block/anvil", "rope": "reikos_furniture:block/harbor/rope"}, particle="#iron")


# ---- Lifebuoy: a red and white ring on the wall ----------------------------------------------------------
def ring(cx, cy, z1, z2, outer, inner, tex):
    """A pixel ring: four sides and four corner pieces between `inner` and `outer` (half widths)."""
    corner = (outer + inner) / 2
    return [Box((cx - inner, cy + inner, z1), (cx + inner, cy + outer, z2), tex), Box((cx - inner, cy - outer, z1), (cx + inner, cy - inner, z2), tex),
            Box((cx - outer, cy - inner, z1), (cx - inner, cy + inner, z2), tex), Box((cx + inner, cy - inner, z1), (cx + outer, cy + inner, z2), tex),
            Box((cx - corner, cy + inner, z1), (cx - inner, cy + corner, z2), tex), Box((cx + inner, cy + inner, z1), (cx + corner, cy + corner, z2), tex),
            Box((cx - corner, cy - corner, z1), (cx - inner, cy - inner, z2), tex), Box((cx + inner, cy - corner, z1), (cx + corner, cy - inner, z2), tex)]


buoy = ring(8, 8, 14, 16, 6, 3, "#white")
for i in (4, 5, 6, 7):  # the corner pieces are red
    buoy[i].tex = "#red"
    buoy[i].f[2] -= 0.1
write(ROOM, "lifebuoy", buoy + [Box((7.5, 2, 13.75), (8.5, 3, 16), "#rope"), Box((7.5, 13, 13.75), (8.5, 14, 16), "#rope"),
                                Box((2, 7.5, 13.75), (3, 8.5, 16), "#rope"), Box((13, 7.5, 13.75), (14, 8.5, 16), "#rope")],
      {"white": "minecraft:block/white_concrete", "red": "minecraft:block/red_concrete", "rope": "reikos_furniture:block/harbor/rope"},
      particle="#red")

# ---- Rope coil: rope coiled on the floor, ring on ring, with the end hanging over the side -------------------
coil = []
for i, (outer, inner) in enumerate(((6, 3.5), (5.75, 3.5), (5.5, 3.25))):
    for box in ring(8, 8, 0, 1, outer, inner, "#rope"):
        # ring() lays the ring in the x/y plane: turn it to lie flat (y becomes z)
        f, t = box.f, box.t
        coil.append(Box((f[0], i * 1.5, f[1]), (t[0], i * 1.5 + 1.5, t[1]), "#rope"))
coil += [Box((13, 0, 7.5), (14.5, 4.5, 9), "#rope"), Box((14.5, 0, 7.5), (15.5, 1, 9), "#rope")]
write(ROOM, "rope_coil", coil, {"rope": "reikos_furniture:block/harbor/rope"}, particle="#rope")

# ---- Ship in a bottle: a little ship under sail in a bottle lying on a wooden stand ---------------------------
write(ROOM, "ship_in_a_bottle", [Box((1, 0, 5.5), (15, 1, 10.5), "#stand"), Box((3, 1, 6), (5, 3, 10), "#stand"),
                                 Box((10, 1, 6), (12, 3, 10), "#stand"),
                                 Box((4, 3.6, 7.2), (11, 4.6, 8.8), "#hull"), Box((7.3, 4.6, 7.8), (7.7, 7.5, 8.2), "#hull"),
                                 Box((5.5, 5, 7.9), (9.5, 7.2, 8.1), "#sail"), Box((10, 4.6, 7.9), (11.5, 6, 8.1), "#sail"),
                                 Box((2, 3, 6), (13, 8, 10), "#glass"), Box((13, 4.5, 7), (14.5, 6.5, 9), "#glass"),
                                 Box((14.5, 4.7, 7.2), (15.5, 6.3, 8.8), "#cork")],
      {"stand": "minecraft:block/dark_oak_planks", "hull": "minecraft:block/spruce_planks", "sail": "minecraft:block/white_wool",
       "glass": "minecraft:block/light_blue_stained_glass", "cork": "minecraft:block/stripped_oak_log"},
      particle="#stand", render_type="minecraft:translucent")

# ---- Sea chart: a chart of the coast with a route and an X, between two wooden rollers -----------------------
write(ROOM, "sea_chart", [Box((1, 1.5, 15.5), (15, 14.5, 16), "#chart", uvs={"north": [1, 1.5, 15, 14.5], "south": [1, 1.5, 15, 14.5]}),
                          Box((0.5, 14.5, 15), (15.5, 15.5, 16), "#roll"), Box((0.5, 0.5, 15), (15.5, 1.5, 16), "#roll")],
      {"chart": "reikos_furniture:block/harbor/sea_chart", "roll": "minecraft:block/dark_oak_planks"}, particle="#chart")
