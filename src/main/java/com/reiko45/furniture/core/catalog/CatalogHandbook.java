package com.reiko45.furniture.core.catalog;

import com.reiko45.furniture.apiary.ApiaryFurniture;
import com.reiko45.furniture.clinic.ClinicFurniture;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.blueprint.Blueprints;
import com.reiko45.furniture.core.elevator.Elevators;
import com.reiko45.furniture.core.lighting.Lighting;
import com.reiko45.furniture.core.mail.Mail;
import com.reiko45.furniture.core.smarthome.SmartHome;
import com.reiko45.furniture.core.text.TextSigns;
import com.reiko45.furniture.core.tool.Tools;
import com.reiko45.furniture.core.workbench.Workbench;
import com.reiko45.furniture.dining.DiningFurniture;
import com.reiko45.furniture.farm.FarmFurniture;
import com.reiko45.furniture.harbor.HarborFurniture;
import com.reiko45.furniture.kitchen.KitchenFurniture;
import com.reiko45.furniture.lab.LabFurniture;
import com.reiko45.furniture.livingroom.LivingRoomFurniture;
import com.reiko45.furniture.pets.PetFurniture;
import com.reiko45.furniture.playground.PlaygroundFurniture;
import com.reiko45.furniture.school.SchoolFurniture;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

/**
 * The catalog's "How it works" pages: one short page for each thing the furniture does that isn't obvious
 * from looking at it. Shown in the catalog after the shopping list; the texts are translated like any other.
 */
public final class CatalogHandbook {
    public static final String SECTION_KEY = "catalog.reikos_furniture.handbook";
    public static final String HINT_KEY = "catalog.reikos_furniture.handbook_hint";
    public static final String BACK_KEY = "catalog.reikos_furniture.handbook_back";

    /** A page: its icon and the English title and text (the language files hold the others). */
    public record Topic(String id, Supplier<ItemLike> icon, String title, String text) {
        public String titleKey() {
            return "catalog.reikos_furniture.handbook." + id + ".title";
        }

        public String textKey() {
            return "catalog.reikos_furniture.handbook." + id + ".text";
        }

        public ItemStack iconStack() {
            return new ItemStack(icon.get());
        }
    }

    public static final List<Topic> TOPICS = List.of(
            new Topic("sitting", () -> DiningFurniture.DINING_CHAIR.get(FurnitureWood.OAK).get(), "Sitting & Beds",
                    "Right-click a seat with an empty hand to sit down, and sneak to stand up. One player fits on each seat. Beds, "
                            + "bunk beds, tents, sleeping bags and hammocks work like vanilla beds: sleep through the night and set your "
                            + "spawn. Sofas facing the same way join into one long sofa, and tables of the same wood into one big table."),
            new Topic("placing", () -> LivingRoomFurniture.SOFA.get(DyeColor.RED).get(), "Placing Pieces",
                    "While you hold a piece, a see-through preview shows where it will go and which way it will face, and turns "
                            + "red where it doesn't fit. Press R to turn it a quarter turn before you place it (sneak and R for the "
                            + "other way). Pieces on walls follow the wall. Most pieces can be placed underwater."),
            new Topic("hammer", () -> Tools.HAMMER.get(), "Furniture Hammer",
                    "Right-click a placed piece with the furniture hammer to turn it clockwise, or sneak and right-click to turn it "
                            + "the other way. Pieces two blocks tall turn as a whole. Beds, doors and pieces that wouldn't fit after "
                            + "turning stay as they are."),
            new Topic("dolly", () -> Tools.MOVING_DOLLY.get(), "Moving Dolly",
                    "Right-click a storage piece with the moving dolly to pick it up with everything inside, then right-click where "
                            + "you want it. It is put down facing you, contents and all. A safe or a treasure chest only moves for its "
                            + "owner."),
            new Topic("repaint", () -> Items.RED_DYE, "Repaint & Stain",
                    "Sneak and right-click a placed piece with planks of another wood to remake it in that wood, with a dye or wool "
                            + "to change the color of its fabric, or with a style's material to give it that style. It keeps its facing "
                            + "and what is stored in it. To stain wooden furniture, sneak and right-click it with a dye; a sponge takes "
                            + "the stain off."),
            new Topic("workbench", () -> Workbench.BLOCK.get(), "Workbench",
                    "The furniture workbench works like a stonecutter: put planks of any wood in the left slot, click a piece and "
                            + "take it out (shift-click for as many as the planks allow). It makes every all-wood piece in that wood. "
                            + "Pieces that need other materials are made at a crafting table."),
            new Topic("catalog", () -> Catalog.CATALOG.get(), "This Catalog",
                    "Pick a section on the left and click a piece to see its recipe; scroll over it to see its other woods and "
                            + "colors. Craft makes it from what is in your inventory (shift: as many as you can). Search by name, room "
                            + "or style, star your favorites, and put pieces on the shopping list to see every material they need."),
            new Topic("blueprints", () -> Blueprints.ROOM_BLUEPRINT.get(), "Room Blueprints",
                    "Right-click two opposite corners of a room with a room blueprint to copy its furniture, then right-click where "
                            + "the copy should go: a preview shows first, and R turns it. In survival it uses pieces from your "
                            + "inventory and tells you what is missing. Sneak and right-click the air to clear the blueprint."),
            new Topic("light_switches", () -> Lighting.LIGHT_SWITCH.get(), "Light Switches",
                    "Hold a light switch, sneak and right-click lamps to link them (up to 32 lamps within 32 blocks), then put the "
                            + "switch on a wall. Right-click it to turn all its lamps off, or on if they are all off. Every lamp in the "
                            + "mod can be linked."),
            new Topic("smart_home", () -> SmartHome.CONTROL_PANEL.get(), "Smart Home",
                    "Link lamps, the TV, the projector and curtains, blinds or shutters to a control panel, lamp timer or motion "
                            + "sensor the same way as to a light switch. The control panel works them all from one screen, with scenes "
                            + "like Movie Night and Good Night. The timer follows the time of day, and the motion sensor switches the "
                            + "lamps on while someone is near."),
            new Topic("signs", () -> TextSigns.NEON_SIGN.get(DyeColor.PINK).get(), "Signs & Boards",
                    "Right-click a neon sign, doormat, house number plate, shop sign, blackboard or whiteboard to write on it. Neon "
                            + "signs of one color, and boards of one kind, side by side on a wall join into one long sign with the text "
                            + "across the whole row. Sneak and right-click a neon sign, or use redstone, to switch it on and off."),
            new Topic("appliances", () -> KitchenFurniture.MICROWAVE.get(), "Appliances",
                    "The stove and the microwave cook food like a smoker. The food and drink makers, from the coffee machine to the "
                            + "candle maker, start as soon as what you put in makes a recipe: right-click them with each ingredient, and "
                            + "the result pops out when it is done. Each piece's page in this catalog shows what makes it."),
            new Topic("villagers", () -> Items.EMERALD, "Villagers",
                    "When they have time, villagers walk to the chairs, benches and sofas nearby and sit down for a while: at a "
                            + "table at meeting time, and in front of a TV that is on in the evening. They get up when a player wants "
                            + "the seat. The furniture maker works at the furniture workbench and trades furniture."),
            new Topic("pets", () -> PetFurniture.PET_BED.get(DyeColor.RED).get(), "Pets",
                    "Tamed cats and dogs nap on pet beds nearby, and on sofas and beds too (a server setting can keep them to pet "
                            + "beds). They stay near an owner who is around and never take a seat someone is sitting on. Hurt pets eat "
                            + "from a feeding bowl filled with meat or fish, and heal."),
            new Topic("mail", () -> Mail.MAILBOX.get(FurnitureWood.OAK).get(), "Mail",
                    "A mailbox belongs to whoever places it. Anyone can send up to nine items from it to its owner, or to another "
                            + "player who has a mailbox too. Mail waits while they are away, any of their mailboxes shows it, and the "
                            + "red flag goes up when there is mail."),
            new Topic("elevator", () -> Elevators.ELEVATOR.get(DyeColor.WHITE).get(), "Elevators",
                    "Put elevator blocks above each other, with two free blocks above each one. Jump on an elevator to go up to the "
                            + "next one above, and sneak to go down to the next one below, up to 32 blocks away. Elevators of any "
                            + "colors work together."),
            new Topic("playground", () -> PlaygroundFurniture.SWING.get(FurnitureWood.OAK).get(), "Playground",
                    "Sit on a swing and it swings higher and higher. Climb the slide's ladder and step onto the chute to slide down "
                            + "(sneak to stay put). Trampolines bounce you a little higher each time, and landing on them never hurts; "
                            + "sneak to stop. Two can ride a seesaw, and a right-click builds a sandcastle in the sandbox."),
            new Topic("farm", () -> FarmFurniture.FEEDING_TROUGH.get(FurnitureWood.OAK).get(), "Farm & Stable",
                    "Fill a feeding trough with what animals eat: hurt animals nearby heal, and grown-ups with a partner nearby "
                            + "breed as if you had fed them. Hens lay their eggs in nesting boxes. Sneak and right-click a stable door "
                            + "to open just its top half. A milk can keeps four buckets of milk."),
            new Topic("lab", () -> LabFurniture.TELESCOPE.get(), "Lab & Observatory",
                    "The alembic is a brewing stand underneath: every potion brews in it, and hoppers fill it. Right-click a "
                            + "telescope to look through it; under the open sky at night it tells you the moon's phase. The moon "
                            + "calendar follows the moon."),
            new Topic("apiary", () -> ApiaryFurniture.HIVE_BOX.get(FurnitureWood.OAK).get(), "Apiary",
                    "Bees live in hive boxes as in beehives: the boxes fill with honey, and shears or a bottle take it out. The "
                            + "honey extractor makes a honey bottle from two honeycombs and a glass bottle, and the candle maker makes "
                            + "candles from honeycomb and string (add a dye for colored ones)."),
            new Topic("classroom", () -> SchoolFurniture.BLACKBOARD.get(), "Classroom",
                    "Write three lines on a blackboard or whiteboard; boards side by side make one big board. A school desk is a "
                            + "seat and a desk in one. The school bell rings when you click it or give it a redstone pulse, and the "
                            + "abacus beads slide when you click them."),
            new Topic("clinic", () -> ClinicFurniture.MEDICAL_BED.get(DyeColor.LIGHT_BLUE).get(), "Clinic",
                    "Sit up in a medical bed while you are hurt and you get Regeneration until you are well again. Villagers leave "
                            + "the beds to the patients. The X-ray lightbox is a lamp, and privacy screens and IV stands are two blocks "
                            + "tall."),
            new Topic("harbor", () -> HarborFurniture.SHIPS_WHEEL.get(FurnitureWood.OAK).get(), "Ship Cabin",
                    "Right-click a ship's wheel to give it a spin. The treasure chest is a safe: only the player who placed it can "
                            + "open or break it. Click a porthole to swing it open, and switch the ship's lantern like any lamp."));

    private CatalogHandbook() {
    }

    /** The English texts: the section, its hint and every page's title and text. */
    public static void translations(BiConsumer<String, String> add) {
        add.accept(SECTION_KEY, "How It Works");
        add.accept(HINT_KEY, "Pick a topic to read how it works.");
        add.accept(BACK_KEY, "‹ All topics");
        for (Topic topic : TOPICS) {
            add.accept(topic.titleKey(), topic.title());
            add.accept(topic.textKey(), topic.text());
        }
    }
}
