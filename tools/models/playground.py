"""Model templates for the playground and backyard."""
from modelkit import *  # noqa: F401,F403

ROOM = "playground"
P, L = "#planks", "#log"

# Pieces two blocks long (the slide, the seesaw) are shown smaller in the hand.
WIDE_ITEM_DISPLAY = {
    "gui": {"rotation": [30, 225, 0], "translation": [0, 0, 0], "scale": [0.38, 0.38, 0.38]},
    "ground": {"rotation": [0, 0, 0], "translation": [0, 2, 0], "scale": [0.18, 0.18, 0.18]},
    "fixed": {"rotation": [0, 0, 0], "translation": [0, 0, 0], "scale": [0.38, 0.38, 0.38]},
    "thirdperson_righthand": {"rotation": [75, 45, 0], "translation": [0, 1, 0], "scale": [0.25, 0.25, 0.25]},
    "firstperson_righthand": {"rotation": [0, 45, 0], "translation": [0, 0, 0], "scale": [0.28, 0.28, 0.28]},
    "firstperson_lefthand": {"rotation": [0, 225, 0], "translation": [0, 0, 0], "scale": [0.28, 0.28, 0.28]},
}
CHAIN = {"chain": "minecraft:block/chain"}

# ---- Swing: an A-frame of logs with a beam on top; the seat hangs from the beam on two chains -------
# The whole frame is drawn by the lower block (its legs reach up into the block above); the upper block
# only takes up the room. The seat is drawn moving by the renderer.
frame = [Box((0, 29, 7), (16, 31, 9), L)]
for x in (0, 14):
    for angle in (22.5, -22.5):
        frame.append(Box((x, -2, 7), (x + 2, 31, 9), L, rotation={"origin": [x + 1, 30, 8], "axis": "x", "angle": angle}))
seat = [Box((3, 5, 6), (13, 6.5, 10), P),
        Box((3.5, 6.5, 7.5), (4.5, 29, 8.5), "#chain", skip=("up", "down")),
        Box((11.5, 6.5, 7.5), (12.5, 29, 8.5), "#chain", skip=("up", "down"))]
write(ROOM, "swing_lower", frame, cull=False)
write(ROOM, "swing_upper", [], particle=P)
write(ROOM, "swing_seat", seat, CHAIN, cull=False, render_type="minecraft:cutout")
write(ROOM, "swing_item", frame + seat, CHAIN, display=TALL_ITEM_DISPLAY, cull=False, render_type="minecraft:cutout")

# ---- Sandbox: sand inside boards; posts and boards only around the outside of joined sandboxes -----
SAND = {"sand": "minecraft:block/sand"}
# No two faces may lie in the same plane, or they flicker: the sand's sides are always behind a board or
# against the next sandbox, so only its top and bottom are drawn; the boards have no end faces (those are
# inside a corner post or against the next board); and the corner posts stand a little proud of the boards.
write(ROOM, "sandbox_base", [Box((0, 0, 0), (16, 3, 16), "#sand", skip=("north", "south", "east", "west"))], SAND)
write(ROOM, "sandbox_side", [Box((0, 0, 0), (16, 5, 1.5), P, skip=("east", "west"))])
write(ROOM, "sandbox_post", [Box((-0.25, 0, -0.25), (2, 6.5, 2), L)])
castle = [Box((6, 3, 6), (10, 8, 10), "#sand"),
          Box((6, 8, 6), (7, 9, 7), "#sand"), Box((9, 8, 6), (10, 9, 7), "#sand"),
          Box((6, 8, 9), (7, 9, 10), "#sand"), Box((9, 8, 9), (10, 9, 10), "#sand")]
for x, z in ((4, 4), (11, 4), (4, 11), (11, 11)):
    castle.append(Box((x, 3, z), (x + 1.5, 6, z + 1.5), "#sand"))
write(ROOM, "sandbox_castle", castle, SAND, particle="#sand")
sandbox_item = [Box((0, 0, 0), (16, 3, 16), "#sand")] + castle
for side in (Box((0, 0, 0), (16, 5, 1.5), P), Box((0, 0, 14.5), (16, 5, 16), P),
             Box((0, 0, 1.5), (1.5, 5, 14.5), P), Box((14.5, 0, 1.5), (16, 5, 14.5), P)):
    sandbox_item.append(side)
write(ROOM, "sandbox_item", sandbox_item, SAND)

# ---- Picnic table: a table with a bench on each side, on two A-frames --------------------------------
write(ROOM, "picnic_table", [
    Box((0, 11, 3), (16, 12.5, 13), P),
    Box((0, 6, 0.5), (16, 7.5, 3.5), P), Box((0, 6, 12.5), (16, 7.5, 15.5), P),
    Box((1, 0, 7), (2.5, 11, 9), L), Box((13.5, 0, 7), (15, 11, 9), L),
    Box((1, 4.5, 0.5), (2.5, 6, 15.5), L), Box((13.5, 4.5, 0.5), (15, 6, 15.5), L)])

# ---- Slide: a ladder at the back, a chute running down to the front ---------------------------------
SLIDE = {"iron": "minecraft:block/iron_block"}
ladder = [Box((0, 0, 14), (2, 24, 16), "#color"), Box((14, 0, 14), (16, 24, 16), "#color"),
          Box((0, 0, 0), (2, 22, 2), "#color"), Box((14, 0, 0), (16, 22, 2), "#color"),
          Box((0, 22, 0), (2, 24, 16), "#color"), Box((14, 22, 0), (16, 24, 16), "#color")]
ladder += [Box((2, y, 14.5), (14, y + 1, 15.5), "#iron") for y in (3, 7, 11, 15)]
tilt = {"origin": [8, 8, 8], "axis": "x", "angle": -45}
chute = [Box((2, 7.5, -3), (14, 8.5, 19), "#color", rotation=tilt),
         Box((0.5, 7.5, -3), (2, 12, 19), "#color", rotation=tilt),
         Box((14, 7.5, -3), (15.5, 12, 19), "#color", rotation=tilt),
         Box((2, 0, 0.5), (4, 2, 2.5), "#iron"), Box((12, 0, 0.5), (14, 2, 2.5), "#iron")]
write(ROOM, "slide_back", ladder, SLIDE, cull=False, particle="#color")
write(ROOM, "slide_front", chute, SLIDE, cull=False, particle="#color")
# The item shows both blocks, centred (model elements must stay within -16..32).
write(ROOM, "slide_item", [b.moved(dz=8) for b in ladder] + [b.moved(dz=-8) for b in chute], SLIDE,
      display=WIDE_ITEM_DISPLAY, cull=False, particle="#color")

# ---- Trampoline: a black mat on a padded colored frame, legs only at the outer corners --------------
TRAMP = {"mat": "minecraft:block/black_concrete", "steel": "minecraft:block/gray_concrete"}
top = [Box((0, 9.5, 0), (16, 10.5, 16), "#mat"), Box((0, 7.5, 0), (16, 9.5, 16), "#wool", skip=("up",))]
leg = [Box((1, 0, 1), (2.5, 7.5, 2.5), "#steel")]
write(ROOM, "trampoline_top", top, TRAMP, particle="#wool")
write(ROOM, "trampoline_leg", leg, TRAMP, particle="#steel")
write(ROOM, "trampoline_item", top + leg + [Box((13.5, 0, 1), (15, 7.5, 2.5), "#steel"), Box((1, 0, 13.5), (2.5, 7.5, 15), "#steel"),
                                            Box((13.5, 0, 13.5), (15, 7.5, 15), "#steel")], TRAMP, particle="#wool")

# ---- Seesaw: each half has a plank with a seat and a handle; the stand sits between the halves ------
SAW = {"iron": "minecraft:block/iron_block", "seat": "minecraft:block/black_concrete"}
stand = [Box((4, 0, -2), (12, 1, 2), "#iron"), Box((5, 1, -0.5), (6, 6, 0.5), "#iron"), Box((10, 1, -0.5), (11, 6, 0.5), "#iron"),
         Box((5, 5.5, -0.5), (11, 6.5, 0.5), "#iron")]
plank = [Box((6, 6, 0), (10, 7, 16), "#color"), Box((5.5, 7, 11), (10.5, 8, 15), "#seat"),
         Box((7.5, 7, 9), (8.5, 11, 10), "#iron"), Box((5.5, 10, 9), (10.5, 11, 10), "#iron")]
other_plank = [Box((b.f[0], b.f[1], -b.t[2]), (b.t[0], b.t[1], -b.f[2]), b.tex) for b in plank]
write(ROOM, "seesaw_stand", stand, SAW, cull=False, particle="#color")
write(ROOM, "seesaw_end", [], SAW, particle="#color")
write(ROOM, "seesaw_plank", plank, SAW, cull=False, particle="#color")
write(ROOM, "seesaw_item", [b.moved(dz=8) for b in stand + plank + other_plank], SAW, display=WIDE_ITEM_DISPLAY,
      cull=False, particle="#color")

# ---- Garden gnome: boots, a coat, a white beard and a tall pointed hat (the color) -------------------
GNOME = {"boots": "minecraft:block/brown_terracotta", "coat": "minecraft:block/blue_terracotta",
         "beard": "minecraft:block/white_wool", "face": "minecraft:block/white_terracotta"}
write(ROOM, "garden_gnome", [Box((6, 0, 6.5), (10, 2, 9.5), "#boots"), Box((5.5, 2, 6), (10.5, 6.5, 10), "#coat"),
                             Box((6.5, 6.5, 6.5), (9.5, 9.5, 9.5), "#face"), Box((6, 4.5, 5.5), (10, 8, 6.5), "#beard"),
                             Box((6, 9.5, 6), (10, 11, 10), "#color"), Box((6.75, 11, 6.75), (9.25, 13, 9.25), "#color"),
                             Box((7.5, 13, 7.5), (8.5, 15, 8.5), "#color")], GNOME, particle="#color")

# ---- Garden fountain: a stone basin with a bowl on a column; water falls from the bowl --------------
WATER = {"stone": "minecraft:block/stone_bricks", "water": "minecraft:block/water_still", "flow": "minecraft:block/water_flow"}
ONLY_UP = ("down", "north", "south", "east", "west")
fountain = [Box((1, 0, 1), (15, 1, 15), "#stone"),
            Box((1, 1, 1), (15, 6, 2), "#stone"), Box((1, 1, 14), (15, 6, 15), "#stone"),
            Box((1, 1, 2), (2, 6, 14), "#stone"), Box((14, 1, 2), (15, 6, 14), "#stone"),
            Box((2, 5, 2), (14, 5, 14), "#water", skip=ONLY_UP, tint=True),
            Box((7, 1, 7), (9, 10, 9), "#stone"),
            Box((5, 10, 5), (11, 11.5, 11), "#stone"),
            Box((5.5, 11.6, 5.5), (10.5, 11.6, 10.5), "#water", skip=ONLY_UP, tint=True)]
for f, t in (((4.6, 5, 7), (5, 11.5, 9)), ((11, 5, 7), (11.4, 11.5, 9)), ((7, 5, 4.6), (9, 11.5, 5)), ((7, 5, 11), (9, 11.5, 11.4))):
    fountain.append(Box(f, t, "#flow", skip=("up", "down"), tint=True))
write(ROOM, "garden_fountain", fountain, WATER, cull=False, particle="#stone", render_type="minecraft:translucent")

# ---- Bird bath: a shallow bowl of water on a pedestal ------------------------------------------------
BATH = {"stone": "minecraft:block/stone", "water": "minecraft:block/water_still"}
write(ROOM, "bird_bath", [Box((5, 0, 5), (11, 1, 11), "#stone"), Box((6.5, 1, 6.5), (9.5, 10, 9.5), "#stone"),
                          Box((2, 10, 2), (14, 11, 14), "#stone"),
                          Box((2, 11, 2), (14, 13, 3), "#stone"), Box((2, 11, 13), (14, 13, 14), "#stone"),
                          Box((2, 11, 3), (3, 13, 13), "#stone"), Box((13, 11, 3), (14, 13, 13), "#stone"),
                          Box((3, 12.5, 3), (13, 12.5, 13), "#water", skip=ONLY_UP, tint=True)],
      BATH, cull=False, particle="#stone", render_type="minecraft:translucent")
