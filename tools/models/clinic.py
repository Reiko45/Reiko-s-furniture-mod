"""Model templates for the clinic."""
from modelkit import *  # noqa: F401,F403

ROOM = "clinic"
METAL = {"metal": "minecraft:block/iron_block", "white": "minecraft:block/white_concrete"}

# ---- Medical bed: a mattress on a metal frame with castors, the head end raised for sitting up (south: the
# sitter looks north), a white sheet and a blanket in the bed's color over the foot end. -------------------
bed = [Box((0.5, 4, 0.5), (15.5, 5, 15.5), "#metal")]
for x in (0.5, 14):
    for z in (0.5, 14):
        bed.append(Box((x, 1, z), (x + 1.5, 4, z + 1.5), "#metal"))
        bed.append(Box((x + 0.25, 0, z + 0.25), (x + 1.25, 1, z + 1.25), "#castor"))
bed += [Box((1, 5, 1), (15, 8, 13), "#sheet"),
        Box((1, 5, 13), (15, 14, 15), "#sheet"), Box((3, 11, 12), (13, 14, 13), "#sheet"),
        Box((0.75, 6.5, 0.75), (15.25, 8.25, 9), "#wool"),
        Box((0.5, 4, 15), (15.5, 15, 16), "#metal"),
        Box((0.5, 8.5, 0), (15.5, 9.5, 0.5), "#metal"), Box((0.5, 4, 0), (1.5, 8.5, 0.5), "#metal"),
        Box((14.5, 4, 0), (15.5, 8.5, 0.5), "#metal"),
        Box((0, 8, 8), (0.5, 10, 13), "#metal"), Box((15.5, 8, 8), (16, 10, 13), "#metal"),
        Box((0, 5, 8.5), (0.5, 8, 9), "#metal"), Box((0, 5, 12), (0.5, 8, 12.5), "#metal"),
        Box((15.5, 5, 8.5), (16, 8, 9), "#metal"), Box((15.5, 5, 12), (16, 8, 12.5), "#metal")]
write(ROOM, "medical_bed", bed, {"metal": "minecraft:block/iron_block", "sheet": "minecraft:block/white_wool",
                                 "castor": "minecraft:block/black_concrete"}, particle="#wool")


# ---- Privacy screen: three cloth panels in a metal frame, two blocks tall ----------------------------------
def screen(half):
    boxes = []
    top = 16 if half == "lower" else 15
    for x in (0.5, 5.5, 10.5, 15):
        boxes.append(Box((x, 0, 7.5), (x + 0.5 if x == 15 else x + 1, top, 8.5), "#metal"))
    for x1, x2 in ((1.5, 5.5), (6.5, 10.5), (11.5, 15)):
        boxes.append(Box((x1, 1.5 if half == "lower" else 0, 7.75), (x2, 16 if half == "lower" else 14, 8.25), "#wool"))
    if half == "lower":
        for x in (0.5, 5.5, 10.5, 14.5):
            boxes.append(Box((x, 0, 6), (x + 1, 0.5, 10), "#metal"))
        boxes.append(Box((0.5, 1, 7.6), (15.5, 1.5, 8.4), "#metal"))
    else:
        boxes.append(Box((0.5, 14, 7.6), (15.5, 14.5, 8.4), "#metal"))
    return boxes


write_tall(ROOM, "privacy_screen", screen("lower"), screen("upper"), METAL, particle="#wool")


# ---- First-aid cabinet: a white wall cabinet with a red cross on the door; open, a shelf of supplies --------
def first_aid(opened):
    boxes = [Box((2, 2, 12), (14, 14, 16), "#white")]
    boxes += door(2.5, 13.5, 2.5, 13.5, 11, 12, "#white", opened, "left")
    if opened:
        # the door is swung out to the west: the cross is on its outer face, the supplies inside
        boxes += [Box((2.3, 6, 4.5), (2.5, 10, 6.5), "#red"), Box((2.3, 7, 3.5), (2.5, 9, 7.5), "#red"),
                  Box((3, 7.5, 11.5), (13, 8, 12), "#white"),
                  Box((3.5, 8, 10.5), (6.5, 10, 12), "#red"), Box((8, 8, 10.5), (9.5, 11, 12), "#bottle"),
                  Box((10.5, 8, 10.5), (12, 10.5, 12), "#bottle"),
                  Box((4, 3, 10.5), (8, 5, 12), "#bandage"), Box((9.5, 3, 10.5), (12.5, 6, 12), "#red")]
    else:
        boxes += [Box((7, 5, 10.8), (9, 11, 11), "#red"), Box((5, 7, 10.8), (11, 9, 11), "#red"),
                  Box((12, 7, 10.5), (12.5, 9, 11), "#metal")]
    return boxes


AID = {"white": "minecraft:block/white_concrete", "red": "minecraft:block/red_concrete", "metal": "minecraft:block/iron_block",
       "bottle": "minecraft:block/brown_terracotta", "bandage": "minecraft:block/white_wool"}
write(ROOM, "first_aid_cabinet", first_aid(False), AID, particle="#white")
write(ROOM, "first_aid_cabinet_open", first_aid(True), AID, particle="#white")


# ---- X-ray lightbox: a film of a chest on a wall box; switched on, the film glows -----------------------
def lightbox(lit):
    return [Box((1, 2, 14.5), (15, 14, 16), "#frame"),
            Box((2, 3, 14.25), (14, 13, 14.5), "#film_on" if lit else "#film", glow=lit, uvs={"north": [0, 0, 16, 16]}),
            Box((12.5, 1.5, 14.5), (14, 2, 15.5), "#frame")]


LIGHTBOX = {"frame": "minecraft:block/light_gray_concrete", "film": "reikos_furniture:block/clinic/xray_off",
            "film_on": "reikos_furniture:block/clinic/xray"}
write(ROOM, "xray_lightbox", lightbox(False), LIGHTBOX, particle="#frame")
write(ROOM, "xray_lightbox_on", lightbox(True), LIGHTBOX, particle="#frame")

# ---- IV stand: a pole on five castors with a bag hanging from the hooks at the top, two blocks tall ----------
iv_lower = [Box((3, 0.5, 7.5), (13, 1.5, 8.5), "#metal"), Box((7.5, 0.5, 3), (8.5, 1.5, 13), "#metal"),
            Box((7, 1, 7), (9, 2.5, 9), "#metal"), Box((7.5, 2.5, 7.5), (8.5, 16, 8.5), "#metal")]
for x, z in ((3, 7.5), (12, 7.5), (7.5, 3), (7.5, 12)):
    iv_lower.append(Box((x, 0, z), (x + 1, 0.5, z + 1), "#castor"))
iv_upper = [Box((7.5, 0, 7.5), (8.5, 12, 8.5), "#metal"), Box((4, 11, 7.75), (12, 11.5, 8.25), "#metal"),
            Box((4, 10, 7.75), (4.5, 11, 8.25), "#metal"), Box((11.5, 10, 7.75), (12, 11, 8.25), "#metal"),
            Box((2.5, 5, 7), (6, 10, 9), "#bag"), Box((4, 4, 7.75), (4.5, 5, 8.25), "#metal"),
            Box((4.1, -4, 7.9), (4.4, 4, 8.1), "#tube")]
write_tall(ROOM, "iv_stand", iv_lower, iv_upper,
           {"metal": "minecraft:block/iron_block", "castor": "minecraft:block/black_concrete",
            "bag": "minecraft:block/light_blue_stained_glass", "tube": "minecraft:block/white_stained_glass"},
           particle="#metal", render_type="minecraft:translucent")

# ---- Wheelchair: a cloth seat and back on a metal frame, big wheels at the sides, castors and footrests
# in front (north: the sitter looks north) and push handles at the back. -----------------------------------
chair = []
for x in (0, 15):
    # a pixel circle of tyre round (y 7, z 10), with a smaller metal hand rim on the outside and the hub
    out = -0.25 if x == 0 else 0.25
    chair += [Box((x, 5, 5), (x + 1, 9, 15), "#tire"), Box((x, 3, 6), (x + 1, 11, 14), "#tire"), Box((x, 2, 8), (x + 1, 12, 12), "#tire"),
              Box((x + out, 5, 7), (x + 1 + out, 9, 13), "#metal"), Box((x + out, 4, 8), (x + 1 + out, 10, 12), "#metal"),
              Box((x + 2 * out, 6, 9), (x + 1 + 2 * out, 8, 11), "#tire")]
for x in (1, 14):
    chair += [Box((x, 6, 3), (x + 1, 7, 13), "#metal"), Box((x, 7, 12.5), (x + 1, 15, 13.5), "#metal"),
              Box((x, 10, 5), (x + 1, 11, 12.5), "#metal"), Box((x, 7, 5), (x + 1, 10, 6), "#metal"),
              Box((x, 15, 12.5), (x + 1, 16, 15.5), "#metal"), Box((x, 2.5, 2.5), (x + 1, 6, 3.5), "#metal")]
for x in (2, 13):
    chair.append(Box((x, 0, 1.5), (x + 1, 2, 3.5), "#tire"))
chair += [Box((2, 6, 4), (14, 7.5, 13), "#cloth"), Box((2, 7.5, 12.75), (14, 15, 13.25), "#cloth"),
          Box((2.5, 2, 0.5), (7, 2.5, 3.5), "#metal"), Box((9, 2, 0.5), (13.5, 2.5, 3.5), "#metal")]
write(ROOM, "wheelchair", chair, {"metal": "minecraft:block/iron_block", "tire": "minecraft:block/black_concrete",
                                  "cloth": "minecraft:block/blue_wool"}, particle="#metal")

# ---- Eye chart: rows of letters, big to small, on the wall --------------------------------------------------
write(ROOM, "eye_chart", [Box((2, 0, 15.5), (14, 16, 16), "#chart", uvs={"north": [2, 0, 14, 16], "south": [2, 0, 14, 16]})],
      {"chart": "reikos_furniture:block/clinic/eye_chart"}, particle="#chart")

# ---- Doctor's scale: a platform with a column and a sliding-weight beam at the top -------------------------
write(ROOM, "doctors_scale", [Box((3, 0, 2), (13, 2, 12), "#white"), Box((3.5, 2, 2.5), (12.5, 2.5, 11.5), "#mat"),
                              Box((7, 2, 12), (9, 15, 13.5), "#white"), Box((6.5, 0, 11.5), (9.5, 2, 14), "#white"),
                              Box((3, 13, 12.25), (13, 14, 13.25), "#metal"), Box((3, 11, 12.25), (13, 12, 13.25), "#metal"),
                              Box((5, 12.75, 12), (6, 14.25, 13.5), "#black"), Box((10, 10.75, 12), (11, 12.25, 13.5), "#black"),
                              Box((7.75, 15, 12.5), (8.25, 16, 13), "#metal")],
      {"white": "minecraft:block/white_concrete", "mat": "minecraft:block/black_concrete", "metal": "minecraft:block/iron_block",
       "black": "minecraft:block/black_concrete"}, particle="#white")
