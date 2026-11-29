"""Model templates for the smart home blocks (in the decor section): control panel, lamp timer, motion sensor."""
from modelkit import *  # noqa: F401,F403

ROOM = "decor"
TEX = {"frame": "minecraft:block/white_concrete", "screen": "reikos_furniture:block/decor/control_panel_screen",
       "display": "reikos_furniture:block/decor/timer_display", "lens": "reikos_furniture:block/decor/sensor_lens",
       "dark": "minecraft:block/gray_concrete", "green": "minecraft:block/lime_concrete", "red": "minecraft:block/red_concrete"}

# ---- Control panel: a flat touch screen on the wall -------------------------------------------------
write(ROOM, "control_panel", [Box((3, 3, 15), (13, 13, 16), "#frame"),
                              Box((3.5, 3.5, 14.75), (12.5, 12.5, 15), "#screen", glow=True, uvs={"north": [0, 0, 16, 16]})], TEX, particle="#frame")


# ---- Lamp timer: a small box with a clock display and a light that shows whether it is "on" --------
def timer(on):
    return [Box((5, 4, 15), (11, 12, 16), "#frame"),
            Box((5.5, 8, 14.75), (10.5, 10.5, 15), "#display", glow=True, uvs={"north": [1, 4, 15, 11]}),
            Box((7.5, 4.75, 14.5), (8.5, 5.75, 15), "#green" if on else "#dark", glow=on)]


write(ROOM, "lamp_timer", timer(False), TEX, particle="#frame")
write(ROOM, "lamp_timer_on", timer(True), TEX, particle="#frame")


# ---- Motion sensor: a white dome on a plate, with a red light while it sees someone ------------------
def sensor(on):
    return [Box((5.5, 7, 15), (10.5, 13, 16), "#frame"),
            Box((6, 8, 13.5), (10, 12, 15), "#lens"),
            Box((7.5, 7.25, 14.5), (8.5, 7.75, 15), "#red" if on else "#dark", glow=on)]


write(ROOM, "motion_sensor", sensor(False), TEX, particle="#frame")
write(ROOM, "motion_sensor_on", sensor(True), TEX, particle="#frame")
