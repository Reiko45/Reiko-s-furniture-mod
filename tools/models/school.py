"""Model templates for the classroom and school."""
from modelkit import *  # noqa: F401,F403

ROOM = "school"
P, L = "#planks", "#log"
IRON = {"iron": "minecraft:block/iron_block"}

# ---- Boards: a panel on the wall between a top and bottom frame, with a chalk tray; a frame end on each
# side that doesn't join another board. Facing north, the viewer's left (where a row goes on) is east (x=16).
write(ROOM, "board", [Box((0, 2, 15), (16, 14, 16), "#board"),
                      Box((0, 14, 14.5), (16, 15, 16), "#frame"), Box((0, 1, 14.5), (16, 2, 16), "#frame"),
                      Box((0, 1.5, 13), (16, 2.5, 14.5), "#frame"),
                      Box((3, 2.5, 13.5), (5, 3, 14), "#chalk"), Box((9, 2.5, 13.5), (10.5, 3, 14), "#chalk")],
      {"chalk": "minecraft:block/white_concrete"}, particle="#frame")
write(ROOM, "board_left", [Box((15, 1, 14.5), (16, 15, 16), "#frame")], particle="#frame")
write(ROOM, "board_right", [Box((0, 1, 14.5), (1, 15, 16), "#frame")], particle="#frame")
write(ROOM, "board_item", [Box((0, 2, 15), (16, 14, 16), "#board"),
                           Box((0, 14, 14.5), (16, 15, 16), "#frame"), Box((0, 1, 14.5), (16, 2, 16), "#frame"),
                           Box((0, 1, 14.5), (1, 15, 16), "#frame"), Box((15, 1, 14.5), (16, 15, 16), "#frame"),
                           Box((0, 1.5, 13), (16, 2.5, 14.5), "#frame")], particle="#frame")

# ---- School desk: a desk with a book shelf under it, and its chair behind (south), on metal legs ----------
desk = [Box((1, 11, 1), (15, 12, 8), P), Box((2, 8, 2), (14, 8.5, 7.5), P),
        Box((1.5, 0, 1.5), (2.5, 11, 2.5), "#iron"), Box((13.5, 0, 1.5), (14.5, 11, 2.5), "#iron"),
        Box((1.5, 0, 6.5), (2.5, 11, 7.5), "#iron"), Box((13.5, 0, 6.5), (14.5, 11, 7.5), "#iron"),
        Box((3, 6, 8.5), (13, 7, 14.5), P),
        Box((3.5, 0, 9), (4.5, 6, 10), "#iron"), Box((11.5, 0, 9), (12.5, 6, 10), "#iron"),
        Box((3.5, 0, 13.5), (4.5, 15, 14.5), "#iron"), Box((11.5, 0, 13.5), (12.5, 15, 14.5), "#iron"),
        Box((3, 10, 14), (13, 14, 15), P)]
write(ROOM, "school_desk", desk, IRON)

# ---- Teacher's desk: a wide top over a pedestal of two drawers (pulled out when open) and two legs ---------
def teachers_desk(opened):
    boxes = [Box((0, 14, 1), (16, 15.5, 16), P),
             Box((9, 0, 2), (16, 14, 15), P), Box((1, 0, 13), (2.5, 14, 14.5), L), Box((1, 0, 2), (2.5, 14, 3.5), L),
             Box((2.5, 11, 13.5), (9, 14, 14.5), P)]
    pull = 4 if opened else 0
    for y1, y2 in ((7.5, 13.5), (1, 7)):
        boxes.append(Box((9.5, y1, 1.5 - pull), (15.5, y2, 2 - pull), P))
        boxes.append(Box((11.5, (y1 + y2) / 2 - 0.5, 1 - pull), (13.5, (y1 + y2) / 2 + 0.5, 1.5 - pull), "#iron"))
        if opened:
            boxes.append(Box((10, y1, 2 - pull), (15, y1 + 0.5, 2), P))
    return boxes


write(ROOM, "teachers_desk", teachers_desk(False), IRON)
write(ROOM, "teachers_desk_open", teachers_desk(True), IRON)

# ---- Cubby shelf: a white frame of six cubbies with fabric bins (pulled out when open) ---------------------
CUBBY = {"frame": "minecraft:block/birch_planks"}


def cubby(opened):
    boxes = [Box((0, 0, 1), (16, 1, 16), "#frame"), Box((0, 15, 1), (16, 16, 16), "#frame"), Box((0, 7.5, 1), (16, 8.5, 16), "#frame"),
             Box((0, 1, 1), (1, 15, 16), "#frame"), Box((15, 1, 1), (16, 15, 16), "#frame"),
             Box((5.17, 1, 1), (5.83, 15, 16), "#frame"), Box((10.17, 1, 1), (10.83, 15, 16), "#frame"),
             Box((1, 1, 15), (15, 15, 16), "#frame")]
    pull = 3 if opened else 0
    for x1, x2 in ((1.5, 4.67), (6.33, 9.67), (11.33, 14.5)):
        for y1 in (1, 8.5):
            boxes.append(Box((x1, y1, 2 - pull), (x2, y1 + 5.5, 14 - pull), "#wool"))
    return boxes


write(ROOM, "cubby_shelf", cubby(False), CUBBY, particle="#frame")
write(ROOM, "cubby_shelf_open", cubby(True), CUBBY, particle="#frame")

# ---- Abacus: a wooden frame with four rods of beads; each step slides some beads across ------------------
BEADS = {"wood": "minecraft:block/spruce_planks", "rod": "minecraft:block/iron_block",
         "red": "minecraft:block/red_concrete", "yellow": "minecraft:block/yellow_concrete",
         "blue": "minecraft:block/blue_concrete", "green": "minecraft:block/lime_concrete"}
ROWS = [("#red", 10.5), ("#yellow", 8), ("#blue", 5.5), ("#green", 3)]


def abacus(step):
    boxes = [Box((1, 0, 6), (15, 1, 10), "#wood"), Box((1, 1, 7), (2, 12, 9), "#wood"), Box((14, 1, 7), (15, 12, 9), "#wood"),
             Box((2, 11, 7), (14, 12, 9), "#wood")]
    for row, (tex, y) in enumerate(ROWS):
        boxes.append(Box((2, y + 0.5, 7.75), (14, y + 1, 8.25), "#rod"))
        moved = (row + step) % 4  # how many of this row's beads sit on the right
        for i in range(5):
            x = 2.2 + i * 1.6 if i < 5 - moved else 13.8 - (4 - i) * 1.6 - 1.4
            boxes.append(Box((x, y, 7.25), (x + 1.4, y + 1.5, 8.75), tex))
    return boxes


for step in range(4):
    write(ROOM, f"abacus_{step}", abacus(step), BEADS, particle="#wood")

# ---- School bell: a red dome bell on a plate on the wall, with its striker ------------------------------
write(ROOM, "school_bell", [Box((4, 4, 15), (12, 12, 16), "#plate"), Box((5, 5, 12.5), (11, 11, 15), "#bell"),
                            Box((6, 6, 12), (10, 10, 12.5), "#bell"), Box((7.5, 3, 13), (8.5, 6, 14), "#plate")],
      {"plate": "minecraft:block/iron_block", "bell": "minecraft:block/red_concrete"}, particle="#bell")

# ---- Pencil cup: a clay cup with pencils and a ruler --------------------------------------------------------
write(ROOM, "pencil_cup", [Box((6, 0, 6), (10, 6, 10), "#cup"),
                           Box((6.5, 6, 7), (7.5, 9, 8), "#yellow"), Box((8, 6, 8), (9, 8.5, 9), "#red"),
                           Box((7.25, 6, 8.75), (8.25, 9.5, 9.25), "#blue"), Box((8.5, 6, 6.5), (9.5, 10, 6.75), "#ruler")],
      {"cup": "minecraft:block/terracotta", "yellow": "minecraft:block/yellow_concrete", "red": "minecraft:block/red_concrete",
       "blue": "minecraft:block/light_blue_concrete", "ruler": "minecraft:block/stripped_birch_log"}, particle="#cup")

# ---- ABC poster on the wall ------------------------------------------------------------------------------
write(ROOM, "abc_poster", [Box((1, 1, 15.5), (15, 15, 16), "#paper", faces={"north": "#poster"})],
      {"paper": "minecraft:block/white_wool", "poster": "reikos_furniture:block/school/abc_poster"}, particle="#paper")
