package com.reiko45.furniture.core.advancement;

import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.bedroom.BedroomFurniture;
import com.reiko45.furniture.cafe.CafeFurniture;
import com.reiko45.furniture.camping.CampingFurniture;
import com.reiko45.furniture.core.blueprint.Blueprints;
import com.reiko45.furniture.core.FurnitureTags;
import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.Room;
import com.reiko45.furniture.core.Style;
import com.reiko45.furniture.core.lighting.Lighting;
import com.reiko45.furniture.core.mail.Mail;
import com.reiko45.furniture.core.registry.ModEntities;
import com.reiko45.furniture.core.tool.Tools;
import com.reiko45.furniture.core.workbench.Workbench;
import com.reiko45.furniture.dining.DiningFurniture;
import com.reiko45.furniture.gameroom.GameRoomFurniture;
import com.reiko45.furniture.greenhouse.GreenhouseFurniture;
import com.reiko45.furniture.holiday.HolidayFurniture;
import com.reiko45.furniture.kitchen.KitchenFurniture;
import com.reiko45.furniture.laundry.LaundryFurniture;
import com.reiko45.furniture.livingroom.LivingRoomFurniture;
import com.reiko45.furniture.material.CopperStage;
import com.reiko45.furniture.material.MaterialData;
import com.reiko45.furniture.material.MaterialFurniture;
import com.reiko45.furniture.music.MusicFurniture;
import com.reiko45.furniture.gym.GymFurniture;
import com.reiko45.furniture.pets.PetFurniture;
import com.reiko45.furniture.spa.SpaFurniture;
import com.reiko45.furniture.studio.StudioFurniture;
import com.reiko45.furniture.styles.StyleFurniture;
import com.reiko45.furniture.theater.TheaterFurniture;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.BlockPredicate;
import net.minecraft.advancements.critereon.ConsumeItemTrigger;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.PlayerTrigger;
import net.minecraft.advancements.critereon.StartRidingTrigger;
import net.minecraft.advancements.critereon.TradeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

/** The "Reiko's Furniture" advancement tab, written by data generation. */
public class FurnitureAdvancements implements AdvancementProvider.AdvancementGenerator {
    /** The loot table the "Woodworker" advancement gives: a furniture catalog. */
    public static final ResourceKey<LootTable> CATALOG_REWARD =
            ResourceKey.create(Registries.LOOT_TABLE, ReikosFurniture.id("advancement/catalog"));

    /** English title and description of every advancement, by id (also used for the translations). */
    public static final Map<String, String[]> NAMES = new LinkedHashMap<>();

    static {
        name("root", "Reiko's Furniture", "Make your first piece of furniture");
        name("woodworker", "Woodworker", "Make a Furniture Workbench. You get a furniture catalog with it");
        name("take_a_seat", "Take a Seat", "Sit down on a chair, sofa or stool");
        name("coffee_break", "Coffee Break", "Have a drink made with a kitchen or bar appliance");
        name("home_sweet_home", "Home Sweet Home", "Have a piece of furniture from every room");
        name("interior_designer", "Interior Designer", "Turn a piece of furniture with a hammer");
        name("heavy_lifting", "Heavy Lifting", "Move storage furniture with a moving dolly, contents and all");
        name("a_matter_of_style", "A Matter of Style", "Make a piece of furniture in a style");
        name("style_icon", "Style Icon", "Have a piece in each of the eight styles");
        name("tickling_the_ivories", "Tickling the Ivories", "Play a note on a piano");
        name("bullseye", "Bullseye!", "Score 50 with a dart");
        name("high_score", "High Score", "Score 9000 or more on an arcade cabinet");
        name("fresh_laundry", "Fresh Laundry", "Wash the dye out of something in a washing machine");
        name("good_boy", "Who's a Good Boy?", "Have your pet eat from a feeding bowl");
        name("valued_customer", "Valued Customer", "Buy furniture from a Furniture Maker");
        name("youve_got_mail", "You've Got Mail", "Receive a parcel in your mailbox");
        name("let_there_be_light", "Let There Be Light", "Link five lamps to one light switch");
        name("movie_night", "Movie Night", "Watch a film from a recliner");
        name("the_artist", "The Artist", "Sign a painting");
        name("green_thumb", "Green Thumb", "Grow a plant in a growing pot to full size");
        name("deck_the_halls", "Deck the Halls", "Light up a Christmas tree");
        name("a_fresh_coat", "A Fresh Coat", "Repaint or stain a piece of furniture");
        name("copper_age", "Copper Age", "Get a piece of waxed copper furniture");
        name("fresh_from_the_oven", "Fresh from the Oven", "Bake something in an oven");
        name("spa_day", "Spa Day", "Relax in a bubbling hot tub");
        name("happy_camper", "Happy Camper", "Sleep in a tent");
        name("no_pain_no_gain", "No Pain, No Gain", "Finish a workout on gym equipment");
        name("master_plan", "Master Plan", "Build a room from a room blueprint");
        name("smart_home", "Smart Home", "Run a scene on a control panel that switches ten things at once");
        name("bright_lights", "Bright Lights", "Write something on a neon sign");
        name("make_yourself_at_home", "Make Yourself at Home", "See a villager sit down on your furniture");
        name("weee", "Weee!", "Go down a slide");
        name("boing", "Boing!", "Land on a trampoline from eight blocks up and bounce");
        name("farm_fresh", "Farm Fresh", "Take eggs from a nesting box");
        name("feeding_time", "Feeding Time", "See animals fall in love at a feeding trough");
        name("stargazer", "Stargazer", "Look at the night sky through a telescope");
        name("mad_scientist", "Mad Scientist", "Brew a potion in an alembic");
        name("going_up", "Going Up", "Ride an elevator");
        name("cat_nap", "Cat Nap", "See your pet take a nap on the furniture");
        name("busy_bee", "Busy Bee", "Take the honey from a full hive box");
        name("teachers_pet", "Teacher's Pet", "Write on a blackboard or a whiteboard");
        name("doctors_orders", "Doctor's Orders", "Get well again in a medical bed");
        name("ahoy", "Ahoy!", "Spin a ship's wheel");
    }

    private static void name(String id, String title, String description) {
        NAMES.put(id, new String[] {title, description});
    }

    public static String titleKey(String id) {
        return "advancements.reikos_furniture." + id + ".title";
    }

    public static String descriptionKey(String id) {
        return "advancements.reikos_furniture." + id + ".description";
    }

    public static ResourceLocation id(String id) {
        return ReikosFurniture.id(id);
    }

    /** Advancements written so far, so children can name their parent. */
    private final Map<String, AdvancementHolder> saved = new LinkedHashMap<>();

    @Override
    public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> saver, ExistingFileHelper files) {
        FurnitureWood oak = FurnitureWood.OAK;
        save(saver, "root", null, BedroomFurniture.NIGHTSTAND.get(oak).get(), AdvancementType.TASK,
                builder -> builder.addCriterion("has_furniture", has(FurnitureTags.FURNITURE)));
        save(saver, "woodworker", "root", Workbench.BLOCK.get(), AdvancementType.TASK, builder -> builder
                .addCriterion("has_workbench", InventoryChangeTrigger.TriggerInstance.hasItems(Workbench.BLOCK.get()))
                .rewards(AdvancementRewards.Builder.loot(CATALOG_REWARD)));
        save(saver, "take_a_seat", "root", DiningFurniture.DINING_CHAIR.get(oak).get(), AdvancementType.TASK, builder -> builder
                .addCriterion("sat_down", StartRidingTrigger.TriggerInstance.playerStartsRiding(EntityPredicate.Builder.entity()
                        .vehicle(EntityPredicate.Builder.entity().of(ModEntities.SEAT.get())))));
        save(saver, "coffee_break", "take_a_seat", KitchenFurniture.COFFEE.get(), AdvancementType.TASK, builder -> builder
                .addCriterion("drank", ConsumeItemTrigger.TriggerInstance.usedItem(ItemPredicate.Builder.item().of(FurnitureTags.DRINKS))));
        save(saver, "home_sweet_home", "take_a_seat", LivingRoomFurniture.SOFA.get(DyeColor.RED).get(), AdvancementType.CHALLENGE,
                builder -> {
                    for (Room room : Room.values()) {
                        builder.addCriterion(room.id(), has(FurnitureTags.room(room)));
                    }
                    builder.requirements(AdvancementRequirements.Strategy.AND).rewards(AdvancementRewards.Builder.experience(100));
                });
        save(saver, "interior_designer", "woodworker", Tools.HAMMER.get(), AdvancementType.TASK,
                builder -> builder.addCriterion("hammer", FurnitureActionTrigger.TriggerInstance.action(FurnitureActionTrigger.HAMMER)));
        save(saver, "heavy_lifting", "interior_designer", Tools.MOVING_DOLLY.get(), AdvancementType.TASK,
                builder -> builder.addCriterion("dolly", FurnitureActionTrigger.TriggerInstance.action(FurnitureActionTrigger.DOLLY)));
        save(saver, "a_matter_of_style", "woodworker", StyleFurniture.get(Style.RUSTIC).bed().get(oak).get(), AdvancementType.TASK,
                builder -> builder.addCriterion("has_style", has(FurnitureTags.STYLES)));
        save(saver, "style_icon", "a_matter_of_style", StyleFurniture.get(Style.ROYAL).bed().get(FurnitureWood.DARK_OAK).get(),
                AdvancementType.GOAL, builder -> {
                    for (Style style : Style.values()) {
                        builder.addCriterion(style.id(), has(FurnitureTags.style(style)));
                    }
                    builder.requirements(AdvancementRequirements.Strategy.AND);
                });
        save(saver, "valued_customer", "woodworker", Items.EMERALD, AdvancementType.TASK, builder -> builder
                .addCriterion("traded", CriteriaTriggers.TRADE.createCriterion(new TradeTrigger.TriggerInstance(
                        Optional.empty(), Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(FurnitureTags.FURNITURE).build())))));
        save(saver, "tickling_the_ivories", "root", MusicFurniture.PIANO.get(oak).get(), AdvancementType.TASK,
                builder -> builder.addCriterion("piano", FurnitureActionTrigger.TriggerInstance.action(FurnitureActionTrigger.PIANO)));
        save(saver, "bullseye", "tickling_the_ivories", GameRoomFurniture.DARTBOARD.get(), AdvancementType.TASK,
                builder -> builder.addCriterion("bullseye", FurnitureActionTrigger.TriggerInstance.action(FurnitureActionTrigger.BULLSEYE)));
        save(saver, "high_score", "bullseye", GameRoomFurniture.ARCADE_CABINET.get(), AdvancementType.GOAL, builder -> builder
                .addCriterion("high_score", FurnitureActionTrigger.TriggerInstance.action(FurnitureActionTrigger.ARCADE_HIGH_SCORE)));
        save(saver, "fresh_laundry", "root", LaundryFurniture.WASHING_MACHINE.get(), AdvancementType.TASK,
                builder -> builder.addCriterion("wash", FurnitureActionTrigger.TriggerInstance.action(FurnitureActionTrigger.WASH)));
        save(saver, "good_boy", "root", PetFurniture.FEEDING_BOWL.get(DyeColor.RED).get(), AdvancementType.TASK,
                builder -> builder.addCriterion("pet_fed", FurnitureActionTrigger.TriggerInstance.action(FurnitureActionTrigger.PET_FED)));
        action(saver, "youve_got_mail", "root", Mail.MAILBOX.get(oak).get(), FurnitureActionTrigger.MAIL);
        action(saver, "let_there_be_light", "root", Lighting.LIGHT_SWITCH.get(),
                FurnitureActionTrigger.LIGHT_SWITCH);
        action(saver, "movie_night", "take_a_seat", TheaterFurniture.PROJECTOR.get(),
                FurnitureActionTrigger.MOVIE_NIGHT);
        action(saver, "the_artist", "root", StudioFurniture.EASEL.get(oak).get(), FurnitureActionTrigger.THE_ARTIST);
        action(saver, "green_thumb", "root", GreenhouseFurniture.TERRACOTTA_GROWING_POT.get(),
                FurnitureActionTrigger.GREEN_THUMB);
        action(saver, "deck_the_halls", "root", HolidayFurniture.CHRISTMAS_TREE.get(),
                FurnitureActionTrigger.DECK_THE_HALLS);
        action(saver, "a_fresh_coat", "interior_designer", StudioFurniture.PAINT_POTS.get(DyeColor.RED).get(),
                FurnitureActionTrigger.REPAINT);
        save(saver, "copper_age", "root", MaterialFurniture.COPPER_LAMP
                .get(CopperStage.WAXED).get(), AdvancementType.TASK, builder -> builder
                .addCriterion("waxed", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(
                        MaterialData.waxing().values().toArray(new ItemLike[0])))));
        action(saver, "fresh_from_the_oven", "coffee_break", CafeFurniture.CROISSANT.get(), FurnitureActionTrigger.BAKE);
        action(saver, "spa_day", "take_a_seat", SpaFurniture.HOT_TUB.get(), FurnitureActionTrigger.SPA_DAY);
        Block[] tents = Arrays.stream(DyeColor.values()).map(color -> (Block) CampingFurniture.TENT.get(color).get()).toArray(Block[]::new);
        save(saver, "happy_camper", "root", CampingFurniture.TENT.get(DyeColor.GREEN).get(), AdvancementType.TASK, builder -> builder
                .addCriterion("slept_in_tent", CriteriaTriggers.SLEPT_IN_BED.createCriterion(new PlayerTrigger.TriggerInstance(
                        Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().located(LocationPredicate.Builder.location()
                                .setBlock(BlockPredicate.Builder.block().of(tents)))))))));
        action(saver, "no_pain_no_gain", "root", GymFurniture.GOLD_TROPHY.get(), FurnitureActionTrigger.WORKOUT);
        save(saver, "master_plan", "interior_designer", Blueprints.ROOM_BLUEPRINT.get(), AdvancementType.GOAL,
                builder -> builder.addCriterion("built", FurnitureActionTrigger.TriggerInstance.action(FurnitureActionTrigger.BLUEPRINT)));
        // 1.6: smart home, signs, villagers, the playground, the farm and the lab
        action(saver, "smart_home", "let_there_be_light", com.reiko45.furniture.core.smarthome.SmartHome.CONTROL_PANEL.get(),
                FurnitureActionTrigger.SMART_HOME);
        action(saver, "bright_lights", "root", com.reiko45.furniture.core.text.TextSigns.NEON_SIGN.get(DyeColor.PINK).get(),
                FurnitureActionTrigger.BRIGHT_LIGHTS);
        action(saver, "make_yourself_at_home", "take_a_seat", com.reiko45.furniture.dining.DiningFurniture.DINING_CHAIR.get(oak).get(),
                FurnitureActionTrigger.VILLAGER_SAT);
        action(saver, "weee", "root", com.reiko45.furniture.playground.PlaygroundFurniture.SLIDE.get(DyeColor.RED).get(),
                FurnitureActionTrigger.WEEE);
        action(saver, "boing", "weee", com.reiko45.furniture.playground.PlaygroundFurniture.TRAMPOLINE.get(DyeColor.BLUE).get(),
                FurnitureActionTrigger.BOING);
        action(saver, "farm_fresh", "root", com.reiko45.furniture.farm.FarmFurniture.NESTING_BOX.get(oak).get(),
                FurnitureActionTrigger.FARM_FRESH);
        action(saver, "feeding_time", "farm_fresh", com.reiko45.furniture.farm.FarmFurniture.FEEDING_TROUGH.get(oak).get(),
                FurnitureActionTrigger.FEEDING_TIME);
        action(saver, "stargazer", "root", com.reiko45.furniture.lab.LabFurniture.TELESCOPE.get(), FurnitureActionTrigger.STARGAZER);
        action(saver, "mad_scientist", "root", com.reiko45.furniture.lab.LabFurniture.ALEMBIC.get(), FurnitureActionTrigger.MAD_SCIENTIST);
        // 1.7: the elevator, pets on the furniture, the apiary, the classroom, the clinic and the harbor
        action(saver, "going_up", "root", com.reiko45.furniture.core.elevator.Elevators.ELEVATOR.get(DyeColor.WHITE).get(),
                FurnitureActionTrigger.GOING_UP);
        action(saver, "cat_nap", "take_a_seat", com.reiko45.furniture.pets.PetFurniture.PET_BED.get(DyeColor.RED).get(),
                FurnitureActionTrigger.PET_NAP);
        action(saver, "busy_bee", "root", com.reiko45.furniture.apiary.ApiaryFurniture.HIVE_BOX.get(oak).get(), FurnitureActionTrigger.BUSY_BEE);
        action(saver, "teachers_pet", "bright_lights", com.reiko45.furniture.school.SchoolFurniture.BLACKBOARD.get(),
                FurnitureActionTrigger.TEACHERS_PET);
        action(saver, "doctors_orders", "take_a_seat", com.reiko45.furniture.clinic.ClinicFurniture.MEDICAL_BED.get(DyeColor.LIGHT_BLUE).get(),
                FurnitureActionTrigger.DOCTORS_ORDERS);
        action(saver, "ahoy", "root", com.reiko45.furniture.harbor.HarborFurniture.SHIPS_WHEEL.get(oak).get(), FurnitureActionTrigger.AHOY);
    }

    /** An advancement for doing something with furniture ({@link FurnitureActionTrigger}). */
    private void action(Consumer<AdvancementHolder> saver, String id, String parent, ItemLike icon, String action) {
        save(saver, id, parent, icon, AdvancementType.TASK,
                builder -> builder.addCriterion(action, FurnitureActionTrigger.TriggerInstance.action(action)));
    }

    private static Criterion<InventoryChangeTrigger.TriggerInstance> has(TagKey<Item> tag) {
        return InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(tag));
    }

    private void save(Consumer<AdvancementHolder> saver, String id, @Nullable String parent, ItemLike icon,
                      AdvancementType type, Consumer<Advancement.Builder> criteria) {
        Advancement.Builder builder = Advancement.Builder.advancement();
        if (parent != null) {
            builder.parent(saved.get(parent));
        }
        boolean root = parent == null;
        builder.display(icon, Component.translatable(titleKey(id)), Component.translatable(descriptionKey(id)),
                root ? ResourceLocation.withDefaultNamespace("textures/block/stripped_oak_log.png") : null,
                type, !root, !root, false);
        criteria.accept(builder);
        saved.put(id, builder.save(saver, id(id).toString()));
    }
}
