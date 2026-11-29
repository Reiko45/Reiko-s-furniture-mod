"""Model templates for furniture you write on: neon signs (decor), doormats, house number plates and shop signs (outdoor)."""
from modelkit import *  # noqa: F401,F403

P = "#planks"

# ---- Neon sign: a black backboard with a glowing tube around the edge of the row ------------------
# The text is drawn by a renderer. "_l"/"_r": the row goes on to the viewer's left (+x here) or
# right (-x), so the tube there is left out and the top and bottom tubes run to the edge.
NEON = {"board": "minecraft:block/black_concrete", "post": "minecraft:block/iron_block"}


def neon(left, right, on):
    x1 = 0 if right else 0.5
    x2 = 16 if left else 15.5
    parts = [Box((0, 2, 15.25), (16, 14, 16), "#board"),
             Box((x1, 13, 14.75), (x2, 13.5, 15.25), "#color", glow=on),
             Box((x1, 2.5, 14.75), (x2, 3, 15.25), "#color", glow=on)]
    if not left:
        parts.append(Box((15, 3, 14.75), (15.5, 13, 15.25), "#color", glow=on))
    if not right:
        parts.append(Box((0.5, 3, 14.75), (1, 13, 15.25), "#color", glow=on))
    return parts


for left in (False, True):
    for right in (False, True):
        for on in (False, True):
            name = "neon_sign" + ("_l" if left else "") + ("_r" if right else "") + ("_on" if on else "")
            write("decor", name, neon(left, right, on), NEON, particle="#board")

# ---- Doormat: a flat mat in the color it was made with -------------------------------------------------------
write("outdoor", "doormat", [Box((1, 0, 3), (15, 1, 13), "#wool")], {}, particle="#wool")

# ---- House number plate: a dark slate plate with brass corners ---------------------------------------
PLATE = {"plate": "minecraft:block/polished_blackstone", "brass": "minecraft:block/gold_block"}
write("outdoor", "house_number_plate",
      [Box((3, 5, 15), (13, 11, 16), "#plate")]
      + [Box((x, y, 14.75), (x + 0.75, y + 0.75, 15), "#brass") for x in (3.5, 11.75) for y in (5.5, 9.75)],
      PLATE, particle="#plate")

# ---- Shop sign: a board hanging on two chains from a bracket that sticks out of the wall ------------
SHOP = {"metal": "minecraft:block/polished_blackstone", "chain": "minecraft:block/chain"}
write("outdoor", "shop_sign",
      [Box((7.5, 14, 2), (8.5, 15, 16), "#metal"), Box((7, 13, 15), (9, 16, 16), "#metal"),
       Box((7.75, 12, 4), (8.25, 14, 4.5), "#metal"), Box((7.75, 12, 13.5), (8.25, 14, 14), "#metal"),
       Box((7.25, 3, 3), (8.75, 12, 15), P)],
      SHOP, particle=P)
