"""Model templates for the farm and stable."""
from modelkit import *  # noqa: F401,F403

ROOM = "farm"
P, L = "#planks", "#log"
HAY = {"hay": "minecraft:block/hay_block_top", "hay_side": "minecraft:block/hay_block_side"}
IRON = {"iron": "minecraft:block/iron_block"}


def mirror_x(boxes):
    """The same boxes on the other side of the block (x flipped), for symmetric pieces."""
    out = []
    for b in boxes:
        flip = {"east": "west", "west": "east"}
        out.append(Box((16 - b.t[0], b.f[1], b.f[2]), (16 - b.f[0], b.t[1], b.t[2]), b.tex,
                       faces={flip.get(k, k): v for k, v in b.faces.items()}, skip=[flip.get(s, s) for s in b.skip],
                       tint=b.tint))
    return out


# ---- Feeding trough: a plank trough on the ground; troughs side by side join, end boards only at the ends --
# Runs along x for a north-facing trough. The sides' ends are left open (an end board or the next trough
# closes them).
# The floor is raised so the food in it shows over the sides.
trough_body = [Box((0, 0, 3), (16, 5.5, 13), P, skip=("east", "west")),
               Box((0, 0, 2), (16, 8, 3), P, skip=("east", "west")),
               Box((0, 0, 13), (16, 8, 14), P, skip=("east", "west"))]
trough_end = [Box((0, 0, 3), (1.5, 8, 13), P),
              Box((0, 0, 1.5), (2, 9, 3.5), L), Box((0, 0, 12.5), (2, 9, 14.5), L)]
write(ROOM, "feeding_trough_body", trough_body)
write(ROOM, "feeding_trough_end", trough_end)
write(ROOM, "feeding_trough_item", trough_body + trough_end + mirror_x(trough_end))

# ---- Water trough: a stone trough full of water -------------------------------------------------------
WATER = {"stone": "minecraft:block/stone", "water": "minecraft:block/water_still"}
ONLY_UP = ("down", "north", "south", "east", "west")
write(ROOM, "water_trough", [
    Box((0, 0, 2), (16, 9, 3), "#stone"), Box((0, 0, 13), (16, 9, 14), "#stone"),
    Box((0, 0, 3), (1, 9, 13), "#stone"), Box((15, 0, 3), (16, 9, 13), "#stone"),
    Box((1, 0, 3), (15, 2, 13), "#stone"),
    Box((1, 7.5, 3), (15, 7.5, 13), "#water", skip=ONLY_UP, tint=True)],
    WATER, cull=False, particle="#stone", render_type="minecraft:translucent")

# ---- Straw bale: a bale lying on its side, tied with two bands of twine ----------------------------------
bale = Box((0, 0, 2), (16, 10, 14), "#hay_side", faces={"east": "#hay", "west": "#hay"})
twine = [Box((x, 0, 1.9), (x + 1, 10.1, 14.1), "#twine", skip=("down",)) for x in (3.5, 11.5)]
write(ROOM, "straw_bale", [bale] + twine, dict(HAY, twine="minecraft:block/brown_wool"), particle="#hay_side")

# ---- Saddle rack: a board on the wall with a rounded arm for the saddle and two hooks below -------------
hook = lambda x: [Box((x, 4, 13), (x + 1, 5, 14.75), "#iron"), Box((x, 4, 12.5), (x + 1, 6.5, 13), "#iron")]
write(ROOM, "saddle_rack", [Box((2, 1, 14.75), (14, 15, 16), P),
                            Box((5.5, 7, 7), (10.5, 9.5, 14.75), L), Box((6.5, 9.5, 7), (9.5, 10, 14.75), L),
                            Box((7, 6, 13.5), (9, 7, 14.75), L)] + hook(3) + hook(12), IRON)

# ---- Stable door: plank halves with rails and a brace, and a ledge on top of the bottom half -------------
# Like vanilla doors, the closed door is the slab x 0..3 and the blockstate turns it. Both faces look the
# same, so it doesn't matter which side the hinge is on.
def door_half(ledge):
    brace = {"origin": [1.5, 8, 8], "axis": "x", "angle": 45}
    boxes = [Box((0, 0, 0), (3, 16, 16), P),
             Box((-0.5, 1, 0.5), (3.5, 3, 15.5), L), Box((-0.5, 13, 0.5), (3.5, 15, 15.5), L),
             Box((-0.25, 7, -2.5), (3.25, 9, 18.5), L, rotation=brace)]
    if ledge:
        boxes.append(Box((-1.5, 15.25, 0), (4.5, 16.25, 16), L))
    return boxes


write(ROOM, "stable_door_bottom", door_half(True), cull=False)
write(ROOM, "stable_door_top", door_half(False), cull=False)
write(ROOM, "stable_door_item", door_half(True) + [b.moved(dy=16) for b in door_half(False)],
      display=TALL_ITEM_DISPLAY, cull=False)

# ---- Nesting box: a wooden box with a roof, open at the front, with straw inside -----------------------
write(ROOM, "nesting_box", [
    Box((1, 0, 1), (15, 2, 15), P),
    Box((1, 2, 14), (15, 12, 15), P), Box((1, 2, 1), (2, 12, 14), P), Box((14, 2, 1), (15, 12, 14), P),
    Box((2, 2, 1), (14, 4, 2), P),
    Box((0.5, 12, 0.5), (15.5, 13, 15.5), L),
    Box((2, 2, 2), (14, 3, 14), "#hay", skip=("down",))], HAY)

# ---- Butter churn: a banded wooden barrel with a lid and the dasher's handle (up while churning) -------
CHURN = {"wood": "minecraft:block/spruce_planks", "lid": "minecraft:block/dark_oak_planks", "iron": "minecraft:block/iron_block"}


def churn(running):
    lift = 2 if running else 0
    return [Box((4, 0, 4), (12, 11, 12), "#wood"),
            Box((3.75, 2, 3.75), (12.25, 3, 12.25), "#iron"), Box((3.75, 8, 3.75), (12.25, 9, 12.25), "#iron"),
            Box((4.5, 11, 4.5), (11.5, 12, 11.5), "#lid"),
            Box((7.5, 12, 7.5), (8.5, 15 + lift, 8.5), "#lid"),
            Box((7, 15 + lift, 7), (9, 16 + lift, 9), "#lid")]


write(ROOM, "butter_churn", churn(False), CHURN, particle="#wood")
write(ROOM, "butter_churn_on", churn(True), CHURN, particle="#wood")

# ---- Milk can: a steel can with a narrow neck, a lid and two handles --------------------------------------
CAN = {"steel": "minecraft:block/iron_block", "lid": "minecraft:block/light_gray_concrete"}
write(ROOM, "milk_can", [Box((4.5, 0, 4.5), (11.5, 10, 11.5), "#steel"), Box((5.5, 10, 5.5), (10.5, 12, 10.5), "#steel"),
                         Box((6, 12, 6), (10, 13, 10), "#steel"), Box((5.5, 13, 5.5), (10.5, 14, 10.5), "#lid"),
                         Box((3.5, 7, 7.5), (4.5, 10, 8.5), "#steel"), Box((11.5, 7, 7.5), (12.5, 10, 8.5), "#steel")],
      CAN, particle="#steel")
