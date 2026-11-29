"""Model template for the elevator (a decor piece): a wool frame around a steel plate with arrows."""
from modelkit import *  # noqa: F401,F403

ROOM = "decor"
ONLY_UP = ("down", "north", "south", "east", "west")
write(ROOM, "elevator", [
    Box((0, 0, 0), (16, 15, 16), "#wool", skip=("up",)),
    Box((0, 15, 0), (16, 16, 2), "#wool"), Box((0, 15, 14), (16, 16, 16), "#wool"),
    Box((0, 15, 2), (2, 16, 14), "#wool"), Box((14, 15, 2), (16, 16, 14), "#wool"),
    Box((2, 15.5, 2), (14, 15.5, 14), "#plate", skip=ONLY_UP),
], {"plate": "reikos_furniture:block/decor/elevator_plate"}, particle="#wool")
