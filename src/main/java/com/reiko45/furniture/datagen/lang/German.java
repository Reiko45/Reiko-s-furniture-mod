package com.reiko45.furniture.datagen.lang;

import static com.reiko45.furniture.datagen.lang.Grammar.Gender.F;
import static com.reiko45.furniture.datagen.lang.Grammar.Gender.M;
import static com.reiko45.furniture.datagen.lang.Grammar.Gender.N;

import com.reiko45.furniture.core.FurnitureWood;
import com.reiko45.furniture.core.Style;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.world.item.DyeColor;
import org.jetbrains.annotations.Nullable;

/**
 * German. Color and style come first and agree with the noun ("Roter Sessel", "Rote Lampe",
 * "Rotes Sofa"); the wood is joined to the noun: "Rustikales Eichenholz-Bett".
 */
public class German extends Grammar {
    /** Wood words as in Minecraft's door names ("Eichenholztür" without "tür"). */
    private static final String[] WOODS = {"Eichenholz", "Fichtenholz", "Birkenholz", "Tropenholz", "Akazienholz",
            "Schwarzeichenholz", "Mangrovenholz", "Kirschholz", "Bambus", "Karmesin", "Wirr"};
    /** Colors as in Minecraft's carpets (masculine), wool (feminine) and beds (neuter). */
    private static final String[] COLORS_M = {"Weißer", "Oranger", "Magenta", "Hellblauer", "Gelber", "Hellgrüner", "Rosa",
            "Grauer", "Hellgrauer", "Türkiser", "Violetter", "Blauer", "Brauner", "Grüner", "Roter", "Schwarzer"};
    private static final String[] COLORS_F = {"Weiße", "Orange", "Magenta", "Hellblaue", "Gelbe", "Hellgrüne", "Rosa",
            "Graue", "Hellgraue", "Türkise", "Violette", "Blaue", "Braune", "Grüne", "Rote", "Schwarze"};
    private static final String[] COLORS_N = {"Weißes", "Oranges", "Magenta", "Hellblaues", "Gelbes", "Hellgrünes", "Rosa",
            "Graues", "Hellgraues", "Türkises", "Violettes", "Blaues", "Braunes", "Grünes", "Rotes", "Schwarzes"};
    private static final Map<Style, String[]> STYLES = new EnumMap<>(Map.of(
            Style.RUSTIC, new String[] {"Rustikaler", "Rustikale", "Rustikales"},
            Style.MODERN, new String[] {"Moderner", "Moderne", "Modernes"},
            Style.ROYAL, new String[] {"Königlicher", "Königliche", "Königliches"},
            Style.JAPANESE, new String[] {"Japanischer", "Japanische", "Japanisches"},
            Style.MEDIEVAL, new String[] {"Mittelalterlicher", "Mittelalterliche", "Mittelalterliches"},
            Style.VICTORIAN, new String[] {"Viktorianischer", "Viktorianische", "Viktorianisches"},
            Style.FUTURISTIC, new String[] {"Futuristischer", "Futuristische", "Futuristisches"},
            Style.BEACH, new String[] {"Maritimer", "Maritime", "Maritimes"}));

    public German() {
        noun("bar_counter", "Bartheke", F);
        noun("baseboard", "Fußleiste", F);
        noun("bed", "Bett", N);
        noun("bench", "Sitzbank", F);
        noun("book_stand", "Buchständer", M);
        noun("bookshelf", "Bücherregal", N);
        noun("bunk_bed", "Etagenbett", N);
        noun("cat_tree", "Kratzbaum", M);
        noun("changing_table", "Wickeltisch", M);
        noun("coffee_table", "Couchtisch", M);
        noun("counter", "Küchentheke", F);
        noun("crib", "Gitterbett", N);
        noun("crown_molding", "Deckenleiste", F);
        noun("cutting_board", "Schneidebrett", N);
        noun("desk", "Schreibtisch", M);
        noun("dining_chair", "Esszimmerstuhl", M);
        noun("dining_table", "Esstisch", M);
        noun("dresser", "Kommode", F);
        noun("filing_cabinet", "Aktenschrank", M);
        noun("floor_lamp", "Stehlampe", F);
        noun("french_door", "Sprossentür", F);
        noun("garden_bench", "Gartenbank", F);
        noun("glass_cupboard", "Vitrinenschrank", M);
        noun("glass_upper_cabinet", "Hängevitrine", F);
        noun("globe", "Globus", M);
        noun("kids_chair", "Kinderstuhl", M);
        noun("kids_table", "Kindertisch", M);
        noun("kitchen_island", "Kücheninsel", F);
        noun("laundry_basket", "Wäschekorb", M);
        noun("library_ladder", "Bibliotheksleiter", F);
        noun("mirror", "Spiegel", M);
        noun("nightstand", "Nachttisch", M);
        noun("parquet", "Parkett", N);
        noun("parquet_slab", "Parkettstufe", F);
        noun("patio_chair", "Gartenstuhl", M);
        noun("patio_table", "Gartentisch", M);
        noun("pegboard", "Lochwand", F);
        noun("piano", "Klavier", N);
        noun("piano_bench", "Klavierbank", F);
        noun("picture_frame", "Bilderrahmen", M);
        noun("planter_box", "Pflanzkasten", M);
        noun("pool_table", "Billardtisch", M);
        noun("record_player", "Plattenspieler", M);
        noun("rocking_horse", "Schaukelpferd", N);
        noun("shutters", "Fensterladen", M);
        noun("sideboard", "Sideboard", N);
        noun("sink", "Spüle", F);
        noun("sliding_door", "Schiebetür", F);
        noun("table_lamp", "Tischlampe", F);
        noun("tall_bookcase", "Bücherwand", F);
        noun("toy_chest", "Spielzeugkiste", F);
        noun("tv_stand", "TV-Schrank", M);
        noun("upper_cabinet", "Hängeschrank", M);
        noun("vanity", "Schminktisch", M);
        noun("wall_clock", "Wanduhr", F);
        noun("wall_lamp", "Wandlampe", F);
        noun("wall_shelf", "Wandregal", N);
        noun("wardrobe", "Kleiderschrank", M);
        noun("window", "Fenster", N);
        noun("wine_rack", "Weinregal", N);
        noun("workshop_bench", "Werkbank", F);
        noun("writing_desk", "Sekretär", M);
        noun("plant_stand", "Pflanzenständer", M);
        noun("window_flower_box", "Blumenkasten", M);
        noun("garden_shed_cabinet", "Gartenschrank", M);
        noun("growing_pot", "Pflanztopf", M);
        noun("hanging_planter", "Blumenampel", F);
        noun("speaker", "Lautsprecher", M);
        noun("recliner", "Liegesessel", M);
        noun("easel", "Staffelei", F);
        noun("vase", "Vase", F);
        noun("floor_cushion", "Sitzkissen", N);
        noun("paint_pots", "Farbeimer", M);
        noun("present", "Geschenk", N);
        noun("stocking", "Nikolausstiefel", M);
        noun("concrete_table", "Betontisch", M);
        noun("concrete_bench", "Betonbank", F);
        noun("concrete_counter", "Betonarbeitsplatte", F);
        noun("concrete_planter", "Betonpflanzkübel", M);
        noun("mailbox", "Briefkasten", M);
        noun("cake_display_case", "Kuchenvitrine", F);
        noun("bakery_shelf", "Brotregal", N);
        noun("booth_seat", "Polsterbank", F);
        noun("bistro_table", "Bistrotisch", M);
        noun("bistro_chair", "Bistrostuhl", M);
        noun("stand_mixer", "Küchenmaschine", F);
        noun("sauna_bench", "Saunabank", F);
        noun("massage_table", "Massageliege", F);
        noun("sun_lounger", "Sonnenliege", F);
        noun("parasol", "Sonnenschirm", M);
        noun("pool_float", "Schwimmring", M);
        noun("tent", "Zelt", N);
        noun("sleeping_bag", "Schlafsack", M);
        noun("hammock", "Hängematte", F);
        noun("camp_chair", "Campingstuhl", M);
        noun("log_bench", "Baumstammbank", F);
        noun("rocking_chair", "Schaukelstuhl", M);
        noun("cooler", "Kühlbox", F);
        noun("lantern_post", "Laternenpfahl", M);
        noun("firewood_rack", "Brennholzregal", N);
        noun("punching_bag", "Sandsack", M);
        noun("yoga_mat", "Yogamatte", F);
        noun("sports_locker", "Spind", M);
        noun("trophy_shelf", "Pokalregal", N);
        noun("armchair", "Sessel", M);
        noun("baby_mobile", "Mobile", N);
        noun("bar_stool", "Barhocker", M);
        noun("blinds", "Jalousie", F);
        noun("curtains", "Vorhang", M);
        noun("feeding_bowl", "Futternapf", M);
        noun("gaming_chair", "Gaming-Stuhl", M);
        noun("office_chair", "Bürostuhl", M);
        noun("oil_drum", "Ölfass", N);
        noun("pendant_lamp", "Hängelampe", F);
        noun("pet_bed", "Haustierbett", N);
        noun("rug", "Teppich", M);
        noun("sofa", "Sofa", N);
        noun("toolbox", "Werkzeugkasten", M);
        noun("towel_rack", "Handtuchhalter", M);
        noun("wallpaper", "Tapete", F);

        single("light_switch", "Lichtschalter");
        // Stone, copper and wrought-iron furniture.
        String[][] stones = {{"white_marble", "Weißmarmor"}, {"black_marble", "Schwarzmarmor"}, {"quartz", "Quarz"},
                {"blackstone", "Schwarzstein"}, {"stone_brick", "Steinziegel"}};
        String[][] stonePieces = {{"dining_table", "Esstisch"}, {"bench", "Bank"}, {"coffee_table", "Couchtisch"},
                {"counter", "Arbeitsplatte"}, {"planter", "Pflanzkübel"}};
        for (String[] stone : stones) {
            for (String[] piece : stonePieces) {
                single(stone[0] + "_" + piece[0], stone[1] + "-" + piece[1]);
            }
        }
        // Lamp is feminine, table and chair masculine.
        String[][] copperPieces = {{"lamp", "Kupferlampe", "e"}, {"table", "Kupfertisch", "er"}, {"chair", "Kupferstuhl", "er"}};
        String[][] ages = {{"", ""}, {"exposed_", "Angelaufen"}, {"weathered_", "Verwittert"}, {"oxidized_", "Oxidiert"}};
        for (String[] piece : copperPieces) {
            for (String[] age : ages) {
                String aged = age[1].isEmpty() ? "" : age[1] + piece[2] + " ";
                single(age[0] + "copper_" + piece[0], aged + piece[1]);
                single("waxed_" + age[0] + "copper_" + piece[0], "Gewachst" + piece[2] + " " + lowerFirst(aged) + piece[1]);
            }
        }
        single("wrought_iron_garden_chair", "Schmiedeeiserner Gartenstuhl");
        single("wrought_iron_garden_table", "Schmiedeeiserner Gartentisch");
        single("wrought_iron_bench", "Schmiedeeiserne Bank");
        single("wrought_iron_lamp_post", "Schmiedeeiserner Laternenpfahl");
        single("christmas_tree", "Weihnachtsbaum");
        single("warm_string_lights", "Lichterkette (warmweiß)");
        single("colorful_string_lights", "Bunte Lichterkette");
        single("wreath", "Türkranz");
        single("snow_globe", "Schneekugel");
        single("gravestone", "Grabstein");
        single("fake_cobweb", "Falsches Spinnennetz");
        single("hanging_bats", "Hängende Fledermäuse");
        single("candy_bowl", "Süßigkeitenschale");
        single("witch_cauldron", "Hexenkessel");
        single("canvas", "Leinwand");
        single("pottery_wheel", "Töpferscheibe");
        single("terracotta_vase", "Terrakottavase");
        single("sewing_machine", "Nähmaschine");
        single("oven", "Backofen");
        single("ice_cream_maker", "Eismaschine");
        single("cash_register", "Registrierkasse");
        single("cake_stand", "Tortenständer");
        single("hot_tub", "Whirlpool");
        single("sauna_heater", "Saunaofen");
        single("pool_ladder", "Poolleiter");
        single("diving_board", "Sprungbrett");
        single("campfire_grill", "Lagerfeuergrill");
        single("wood_stove", "Holzofen");
        single("mounted_antlers", "Wandgeweih");
        single("treadmill", "Laufband");
        single("exercise_bike", "Heimtrainer");
        single("weight_bench", "Hantelbank");
        single("dumbbell_rack", "Hantelständer");
        single("gold_trophy", "Goldpokal");
        single("silver_trophy", "Silberpokal");
        single("bronze_trophy", "Bronzepokal");
        single("basketball_hoop", "Basketballkorb");
        single("projector_screen", "Projektionsleinwand");
        single("projector", "Projektor");
        single("popcorn_machine", "Popcornmaschine");
        single("movie_poster", "Filmplakat");
        single("terracotta_growing_pot", "Terrakotta-Pflanztopf");
        single("aquarium", "Aquarium");
        single("arcade_cabinet", "Spielautomat");
        single("bathroom_cabinet", "Badezimmerschrank");
        single("bathroom_sink", "Waschbecken");
        single("bathtub", "Badewanne");
        single("bird_cage", "Vogelkäfig");
        single("blender", "Standmixer");
        single("ceiling_light", "Deckenleuchte");
        single("chalkboard", "Kreidetafel");
        single("chandelier", "Kronleuchter");
        single("coffee_machine", "Kaffeemaschine");
        single("computer", "Computer");
        single("dartboard", "Dartscheibe");
        single("desk_lamp", "Schreibtischlampe");
        single("doorbell", "Türklingel");
        single("drum_kit", "Schlagzeug");
        single("dryer", "Wäschetrockner");
        single("espresso_machine", "Espressomaschine");
        single("fireplace", "Kamin");
        single("fridge", "Kühlschrank");
        single("furniture_workbench", "Möbelwerkbank");
        single("grill", "Grill");
        single("metal_shelving", "Metallregal");
        single("microwave", "Mikrowelle");
        single("plate", "Teller");
        single("reading_lamp", "Leselampe");
        single("safe", "Tresor");
        single("shower", "Dusche");
        single("stove", "Herd");
        single("toaster", "Toaster");
        single("toilet", "Toilette");
        single("trash_can", "Mülleimer");
        single("tv", "Fernseher");
        single("washing_machine", "Waschmaschine");
        single("white_tiles", "Weiße Fliesen");
        single("black_tiles", "Schwarze Fliesen");
        single("checkered_tiles", "Schachbrettfliesen");
        single("blue_tiles", "Blaue Fliesen");
        single("green_tiles", "Grüne Fliesen");
        single("terracotta_tiles", "Terrakottafliesen");
        single("marble_tiles", "Marmorfliesen");
        single("hexagon_tiles", "Sechseckfliesen");

        String adv = "advancements.reikos_furniture.";
        text(adv + "root.title", "Reiko's Furniture");
        text(adv + "root.description", "Stelle dein erstes Möbelstück her");
        text(adv + "woodworker.title", "Schreiner");
        text(adv + "woodworker.description", "Stelle eine Möbelwerkbank her. Dazu gibt es einen Möbelkatalog");
        text(adv + "take_a_seat.title", "Nimm Platz");
        text(adv + "take_a_seat.description", "Setz dich auf einen Stuhl, ein Sofa oder einen Hocker");
        text(adv + "coffee_break.title", "Kaffeepause");
        text(adv + "coffee_break.description", "Trinke etwas, das ein Küchen- oder Bargerät zubereitet hat");
        text(adv + "home_sweet_home.title", "Trautes Heim");
        text(adv + "home_sweet_home.description", "Besitze ein Möbelstück aus jedem Raum");
        text(adv + "interior_designer.title", "Innenarchitekt");
        text(adv + "interior_designer.description", "Drehe ein Möbelstück mit einem Hammer");
        text(adv + "heavy_lifting.title", "Schwerstarbeit");
        text(adv + "heavy_lifting.description", "Bewege ein Aufbewahrungsmöbel samt Inhalt mit einer Sackkarre");
        text(adv + "a_matter_of_style.title", "Eine Frage des Stils");
        text(adv + "a_matter_of_style.description", "Stelle ein Möbelstück in einem Stil her");
        text(adv + "style_icon.title", "Stilikone");
        text(adv + "style_icon.description", "Besitze ein Stück in jedem der acht Stile");
        text(adv + "youve_got_mail.title", "Sie haben Post");
        text(adv + "youve_got_mail.description", "Erhalte ein Paket in deinem Briefkasten");
        text(adv + "let_there_be_light.title", "Es werde Licht");
        text(adv + "let_there_be_light.description", "Verbinde fünf Lampen mit einem Lichtschalter");
        text(adv + "movie_night.title", "Filmabend");
        text(adv + "movie_night.description", "Schau einen Film von einem Liegesessel aus");
        text(adv + "the_artist.title", "Der Künstler");
        text(adv + "the_artist.description", "Signiere ein Gemälde");
        text(adv + "green_thumb.title", "Grüner Daumen");
        text(adv + "green_thumb.description", "Lass eine Pflanze in einem Pflanztopf ganz groß werden");
        text(adv + "deck_the_halls.title", "Festlich geschmückt");
        text(adv + "deck_the_halls.description", "Schalte die Lichter eines Weihnachtsbaums ein");
        text(adv + "a_fresh_coat.title", "Frischer Anstrich");
        text(adv + "a_fresh_coat.description", "Streiche ein Möbelstück um oder beize es");
        text(adv + "copper_age.title", "Kupferzeit");
        text(adv + "copper_age.description", "Besorge dir ein gewachstes Kupfermöbel");
        text(adv + "fresh_from_the_oven.title", "Frisch aus dem Ofen");
        text(adv + "fresh_from_the_oven.description", "Backe etwas in einem Backofen");
        text(adv + "spa_day.title", "Wellnesstag");
        text(adv + "spa_day.description", "Entspanne dich in einem sprudelnden Whirlpool");
        text(adv + "happy_camper.title", "Glücklicher Camper");
        text(adv + "happy_camper.description", "Schlafe in einem Zelt");
        text(adv + "no_pain_no_gain.title", "Ohne Fleiß kein Preis");
        text(adv + "no_pain_no_gain.description", "Beende ein Training an einem Fitnessgerät");
        text(adv + "master_plan.title", "Der große Plan");
        text(adv + "master_plan.description", "Baue einen Raum nach einem Raumbauplan");
        text(adv + "tickling_the_ivories.title", "In die Tasten");
        text(adv + "tickling_the_ivories.description", "Spiele eine Note auf einem Klavier");
        text(adv + "bullseye.title", "Volltreffer!");
        text(adv + "bullseye.description", "Erziele 50 Punkte mit einem Dartpfeil");
        text(adv + "high_score.title", "Highscore");
        text(adv + "high_score.description", "Erziele 9000 Punkte oder mehr an einem Spielautomaten");
        text(adv + "fresh_laundry.title", "Frische Wäsche");
        text(adv + "fresh_laundry.description", "Wasche in einer Waschmaschine die Farbe aus etwas heraus");
        text(adv + "good_boy.title", "Wer ist ein Braver?");
        text(adv + "good_boy.description", "Lass dein Haustier aus einem Futternapf fressen");
        text(adv + "valued_customer.title", "Stammkunde");
        text(adv + "valued_customer.description", "Kaufe Möbel bei einem Möbeltischler");

        text("catalog.reikos_furniture.extras", "Werkzeug & Essen");
        text("catalog.reikos_furniture.hint", "Wähle links einen Bereich und klicke auf ein Möbelstück, um zu sehen, wie es "
                + "hergestellt wird. Scrolle über dem Rezept für andere Hölzer und Farben.");
        text("catalog.reikos_furniture.made_in", "Hergestellt in: %s");
        text("catalog.reikos_furniture.no_recipe", "Nicht herstellbar");
        text("catalog.reikos_furniture.pieces", "%s Möbelstücke");
        text("catalog.reikos_furniture.variants", "Variante %s von %s");
        text("catalog.reikos_furniture.craft", "Herstellen");
        text("catalog.reikos_furniture.craft_all", "Alles herstellen");
        text("catalog.reikos_furniture.missing", "Dir fehlen die Materialien dafür");
        text("catalog.reikos_furniture.search", "Suchen …");
        text("catalog.reikos_furniture.search_results", "Suche: %s");
        text("catalog.reikos_furniture.favorites", "★ Favoriten");
        text("catalog.reikos_furniture.shopping_list", "Einkaufsliste");
        text("catalog.reikos_furniture.favorite_add", "Zu den Favoriten");
        text("catalog.reikos_furniture.favorite_remove", "Aus den Favoriten entfernen");
        text("catalog.reikos_furniture.list_add", "+ Liste");
        text("catalog.reikos_furniture.list_add_tip", "Eins auf die Einkaufsliste setzen (Umschalt: vier)");
        text("catalog.reikos_furniture.list_remove", "− Liste");
        text("catalog.reikos_furniture.list_remove_tip", "Eins von der Einkaufsliste nehmen (Umschalt: alle)");
        text("catalog.reikos_furniture.materials", "Benötigte Materialien");
        text("catalog.reikos_furniture.have", "Du hast %s von %s");
        text("catalog.reikos_furniture.more_materials", "…%s weitere");
        text("catalog.reikos_furniture.list_empty", "Die Einkaufsliste ist leer. Wähle ein Möbelstück und klicke auf + Liste, oder halte einen Raumbauplan und klicke auf + Bauplan.");
        text("catalog.reikos_furniture.no_favorites", "Noch keine Favoriten. Wähle ein Möbelstück und klicke auf den Stern.");
        text("catalog.reikos_furniture.no_results", "Nichts gefunden.");
        text("catalog.reikos_furniture.craft_list", "Herstellen, was geht");
        text("catalog.reikos_furniture.clear_list", "Leeren");
        text("catalog.reikos_furniture.add_blueprint", "+ Bauplan");
        text("tooltip.reikos_furniture.progress", "Fortschritt: %s %%");
        text("tooltip.reikos_furniture.done_in", "Fertig in %s s");
        text("tooltip.reikos_furniture.owner", "Besitzer: %s");
        text("tooltip.reikos_furniture.mail", "Wartende Post: %s");
        text("tooltip.reikos_furniture.lamps", "Verbundene Lampen: %s");
        text("tooltip.reikos_furniture.fish", "Fische: %s von %s");
        text("tooltip.reikos_furniture.growth", "Wachstum: %s von %s");
        text("tooltip.reikos_furniture.painting", "„%s“ von %s");
        text("config.jade.plugin_reikos_furniture.furniture", "Reiko's Furniture");
        text("config.waila.plugin_reikos_furniture.furniture", "Reiko's Furniture");
        text("catalog.reikos_furniture.workbench", "Möbelwerkbank: %s Bretter");

        String config = "config.reikos_furniture.";
        text(config + "appliance_speed", "Gerätegeschwindigkeit");
        text(config + "dolly_carries_full_storage", "Sackkarre trägt volle Möbel");
        text(config + "gameplay", "Spielmechanik");
        text(config + "laundry_cycle_seconds", "Waschgang (Sekunden)");
        text(config + "modded_woods", "Hölzer anderer Mods");
        text(config + "modded_woods.enabled", "Möbel aus Hölzern anderer Mods");
        text(config + "modded_woods.styles", "Stile aus Hölzern anderer Mods");
        text(config + "safe_owner_only", "Tresore öffnen sich nur für ihren Besitzer");
        text(config + "village_workshop_weight", "Häufigkeit von Werkstätten in Dörfern");
        text(config + "furnished_house_weight", "Häufigkeit eingerichteter Häuser");
        text(config + "furniture_store_weight", "Häufigkeit von Möbelläden");
        text(config + "furnish_vanilla_houses", "Vanilla-Dorfhäuser einrichten");
        text(config + "world", "Welt");
        text(config + "display", "Anzeige");
        text(config + "placement_preview", "Platzierungsvorschau");
        text(config + "preview_opacity", "Deckkraft der Vorschau");
        text("key.categories.reikos_furniture", "Reiko's Furniture");
        text("key.reikos_furniture.turn", "Möbel drehen");
        text("message.reikos_furniture.turned", "Möbel um %s° gedreht");
        text("reikos_furniture.configuration.title", "Reiko's Furniture – Einstellungen");

        text("container.reikos_furniture.furniture_workbench", "Möbelwerkbank");
        text("container.reikos_furniture.furniture_workbench.cost", "Benötigt %s Bretter");
        text("container.reikos_furniture.microwave", "Mikrowelle");
        text("container.reikos_furniture.stove", "Herd");
        text("emi.category.reikos_furniture.appliance", "Küchengeräte");
        text("emi.category.reikos_furniture.carpentry", "Möbelwerkbank");
        text("recipe_category.reikos_furniture.appliance", "Küchengeräte");
        text("recipe_category.reikos_furniture.carpentry", "Möbelwerkbank");
        text("recipe.reikos_furniture.appliance_time", "Dauert %s s");
        text("entity.minecraft.villager.furniture_maker", "Möbeltischler");
        text("entity.minecraft.villager.reikos_furniture.furniture_maker", "Möbeltischler");

        String item = "item.reikos_furniture.";
        text(item + "coffee", "Kaffee");
        text(item + "hot_cocoa", "Heiße Schokolade");
        text(item + "fruit_smoothie", "Fruchtsmoothie");
        text(item + "toast", "Toast");
        text(item + "espresso", "Espresso");
        text(item + "popcorn", "Popcorn");
        text(item + "latte", "Milchkaffee");
        text(item + "furniture_catalog", "Möbelkatalog");
        text(item + "furniture_catalog.tooltip", "Alle Möbelstücke, nach Raum und Stil");
        text(item + "hammer", "Möbelhammer");
        text(item + "hammer.tooltip", "Rechtsklick auf ein Möbelstück dreht es (beim Schleichen andersherum)");
        text(item + "light_switch.tooltip", "Beim Schleichen verbindet ein Rechtsklick Lampen mit dem Schalter (%s verbunden)");
        text(item + "watering_can", "Gießkanne");
        text(item + "watering_can.water", "Wasser: %s/%s");
        text(item + "watering_can.tooltip", "Rechtsklick auf Wasser, ein Spülbecken oder eine Badewanne füllt sie, dann auf Pflanzen, um sie zu gießen (3×3)");
        text("message.reikos_furniture.watering_can_empty", "Die Gießkanne ist leer");
        text("message.reikos_furniture.projector_no_screen", "Vor dem Objektiv ist keine Projektionsleinwand");
        text("block.reikos_furniture.present.full", "Da ist etwas drin...");
        text("container.reikos_furniture.easel", "Gemälde");
        text("container.reikos_furniture.easel.sign", "Signieren");
        text("container.reikos_furniture.easel.title", "Titel");
        text("container.reikos_furniture.easel.fill", "Füllen");
        text("container.reikos_furniture.easel.brush", "Pinsel");
        text("container.reikos_furniture.easel.signing", "Gib ihm einen Titel. Ein signiertes Gemälde kann nicht mehr geändert werden.");
        text("item.reikos_furniture.canvas.by", "von %s");
        text("item.reikos_furniture.canvas.unfinished", "Unfertiges Gemälde");
        text("item.reikos_furniture.canvas.tooltip", "Stell sie auf eine Staffelei, um sie zu bemalen");
        text("message.reikos_furniture.lamp_linked", "Lampe mit dem Schalter verbunden (%s von %s)");
        text("message.reikos_furniture.lamp_unlinked", "Lampe vom Schalter getrennt (%s von %s)");
        text("message.reikos_furniture.switch_full", "Dieser Schalter steuert schon %s von %s Lampen");
        text("container.reikos_furniture.mailbox", "Briefkasten von %s");
        text("container.reikos_furniture.mailbox.not_yours", "Nur %s kann die Post in diesem Briefkasten lesen. Von hier kannst du Post verschicken.");
        text("container.reikos_furniture.mailbox.send_to", "Senden an:");
        text("container.reikos_furniture.mailbox.send", "Senden");
        text("message.reikos_furniture.mail_sent", "An %s gesendet");
        text("message.reikos_furniture.mail_partly_sent", "Der Briefkasten von %s ist voll: Was nicht hineinpasste, ist noch hier");
        text("message.reikos_furniture.mail_no_mailbox", "%s hat keinen Briefkasten");
        text("message.reikos_furniture.mail_unknown_player", "Es gibt keinen Spieler namens %s");
        text("message.reikos_furniture.mail_nothing", "Lege, was du senden möchtest, in die Felder unter dem Namen");
        text("message.reikos_furniture.mail_received", "Du hast Post von %s");
        text(item + "stain", "Beize: %s");
        text(item + "moving_dolly", "Sackkarre");
        text(item + "moving_dolly.tooltip", "Rechtsklick auf ein Aufbewahrungsmöbel bewegt es samt Inhalt");
        text(item + "moving_dolly.carrying", "Trägt: %s");
        text("item.reikos_furniture.room_blueprint", "Raumbauplan");
        text("item.reikos_furniture.room_blueprint.empty", "Rechtsklick auf zwei Ecken kopiert die Möbel dazwischen");
        text("item.reikos_furniture.room_blueprint.corner", "Erste Ecke: %s, %s, %s");
        text("item.reikos_furniture.room_blueprint.pieces", "%s Möbelstücke, %s mal %s Blöcke und %s hoch");
        text("item.reikos_furniture.room_blueprint.count", "%s× %s");
        text("item.reikos_furniture.room_blueprint.have", "(du hast %s)");
        text("item.reikos_furniture.room_blueprint.more", "…und %s weitere");
        text("item.reikos_furniture.room_blueprint.build", "Rechtsklick baut es auf (R dreht es); schleichend Rechtsklick in die Luft leert den Plan");
        text("message.reikos_furniture.blueprint_corner", "Erste Ecke gesetzt: jetzt Rechtsklick auf die gegenüberliegende Ecke");
        text("message.reikos_furniture.blueprint_too_big", "Zu groß: ein Bauplan fasst bis zu %s Blöcke in jede Richtung");
        text("message.reikos_furniture.blueprint_empty", "In diesem Bereich sind keine Möbel");
        text("message.reikos_furniture.blueprint_copied", "%s Möbelstücke kopiert");
        text("message.reikos_furniture.blueprint_cleared", "Bauplan geleert");
        text("message.reikos_furniture.blueprint_built", "%s von %s Möbelstücken gebaut.");
        text("message.reikos_furniture.blueprint_blocked", "%s hatten keinen Platz.");
        text("message.reikos_furniture.blueprint_missing", "Es fehlen: %s");
        text("itemGroup.reikos_furniture", "Reiko's Furniture");
        text("itemGroup.reikos_furniture.styles", "Reiko's Furniture: Stile");

        String message = "message.reikos_furniture.";
        text(message + "arcade_score", "Neuer Highscore: %s!");
        text(message + "bird_cage_empty", "Komm mit einem Papagei auf der Schulter, um ihn hineinzusetzen");
        text(message + "clock_time", "Es ist %s");
        text(message + "dart_score", "Du hast %s Punkte erzielt");
        text(message + "dolly_no_room", "Hier ist kein Platz dafür");
        text(message + "dolly_not_empty", "Leere es zuerst (der Server erlaubt es nicht, volle Möbel zu bewegen)");
        text(message + "dolly_not_storage", "Die Sackkarre trägt nur Aufbewahrungsmöbel");
        text(message + "dolly_not_yours", "Dieser Tresor gehört dir nicht");
        text(message + "hammer_cannot_turn", "Dieses Möbelstück kann nicht mit dem Hammer gedreht werden");
        text(message + "ladder_cannot_slide", "Dort gibt es nichts zum Anlehnen");
        text(message + "laundry_busy", "Warte, bis der Waschgang fertig ist");
        text(message + "safe_locked", "Dieser Tresor gehört %s");

        painting("big_wave", "Die große Welle");
        painting("cat", "Katze");
        painting("city_lights", "Lichter der Stadt");
        painting("fruit_bowl", "Obstschale");
        painting("lighthouse", "Leuchtturm");
        painting("meadow", "Wiese");
        painting("mountains", "Berge");
        painting("night_hills", "Hügel bei Nacht");
        painting("sailboat", "Segelboot");
        painting("shapes", "Formen");
        painting("still_life", "Stillleben");
        painting("sunset", "Sonnenuntergang");

        String room = "room.reikos_furniture.";
        text(room + "bedroom", "Schlafzimmer");
        text(room + "kitchen", "Küche");
        text(room + "dining", "Esszimmer");
        text(room + "livingroom", "Wohnzimmer");
        text(room + "bathroom", "Badezimmer");
        text(room + "office", "Büro");
        text(room + "outdoor", "Außenbereich");
        text(room + "kids", "Kinderzimmer");
        text(room + "laundry", "Waschküche");
        text(room + "music", "Musikzimmer");
        text(room + "gameroom", "Spielzimmer");
        text(room + "pets", "Haustierecke");
        text(room + "decor", "Dekoration");
        text(room + "garage", "Garage");
        text(room + "library", "Bibliothek");
        text(room + "bar", "Hausbar");
        text(room + "nursery", "Babyzimmer & Hobbyraum");
        text(room + "greenhouse", "Gewächshaus & Garten");
        text(room + "theater", "Heimkino");
        text(room + "studio", "Kunstatelier");
        text(room + "holiday", "Feiertage");
        text(room + "stone", "Stein & Beton");
        text(room + "metal", "Kupfer & Eisen");
        text(room + "cafe", "Café & Bäckerei");
        text(room + "spa", "Spa & Pool");
        text(room + "camping", "Camping & Hütte");
        text(room + "gym", "Fitness & Sport");
        text("message.reikos_furniture.workout_progress", "Training: %s %%");
        text("message.reikos_furniture.workout_done", "Training geschafft: %s für eine Minute!");
        text("message.reikos_furniture.workout_rest", "Ruh dich vor dem nächsten Training aus");
        text("message.reikos_furniture.hot_tub_empty", "Füll den Whirlpool zuerst mit einem Wassereimer");
        text("item.reikos_furniture.croissant", "Croissant");
        text("item.reikos_furniture.cupcake", "Cupcake");
        text("item.reikos_furniture.berry_muffin", "Beerenmuffin");
        text("item.reikos_furniture.chocolate_ice_cream", "Schokoladeneis");
        text("item.reikos_furniture.berry_ice_cream", "Beereneis");
        text("item.reikos_furniture.melon_ice_cream", "Meloneneis");
        text("style.reikos_furniture.rustic", "Rustikaler Stil");
        text("style.reikos_furniture.modern", "Moderner Stil");
        text("style.reikos_furniture.royal", "Königlicher Stil");
        text("style.reikos_furniture.japanese", "Japanischer Stil");
        text("style.reikos_furniture.medieval", "Mittelalterlicher Stil");
        text("style.reikos_furniture.victorian", "Viktorianischer Stil");
        text("style.reikos_furniture.futuristic", "Futuristischer Stil");
        text("style.reikos_furniture.beach", "Strandhaus-Stil");

        String sub = "subtitles.reikos_furniture.";
        text(sub + "oven_ding", "Backofen-Timer klingelt");
        text(sub + "cash_register", "Registrierkasse klingelt");
        text(sub + "steam_hiss", "Saunadampf zischt");
        text(sub + "treadmill", "Laufband surrt");
        text(sub + "punch_thud", "Sandsack wummert");
        text(sub + "basket_swish", "Ball fällt durch den Korb");
        text(sub + "arcade_blip", "Spielautomat piept");
        text(sub + "blender", "Mixer surrt");
        text(sub + "coffee_brewing", "Kaffee läuft durch");
        text(sub + "doorbell", "Türklingel läutet");
        text(sub + "dryer_running", "Trockner rumpelt");
        text(sub + "globe_spin", "Globus dreht sich");
        text(sub + "microwave_ding", "Mikrowelle piept");
        text(sub + "sliding_door", "Schiebetür gleitet");
        text(sub + "toaster_pop", "Toaster springt auf");
        text(sub + "toilet_flush", "Toilettenspülung rauscht");
        text(sub + "toolbox_latch", "Werkzeugkasten klickt");
        text(sub + "projector", "Projektor surrt");
        text(sub + "popcorn_popping", "Popcorn platzt");
        text(sub + "pottery_wheel", "Töpferscheibe dreht sich");
        text(sub + "sewing_machine", "Nähmaschine rattert");
        text(sub + "tv_static", "Fernseher rauscht");
        text(sub + "washer_running", "Waschmaschine läuft");
        text(sub + "workbench_saw", "Säge sägt");
        single("control_panel", "Steuerpanel");
        single("lamp_timer", "Lampen-Zeitschaltuhr");
        single("motion_sensor", "Bewegungsmelder");
        text("item.reikos_furniture.control_panel.tooltip",
                "Beim Schleichen verbindet ein Rechtsklick Lampen, Fernseher, Projektoren, Vorhänge, Jalousien und Lichtschalter (%s verbunden)");
        text("item.reikos_furniture.lamp_timer.tooltip",
                "Beim Schleichen verbindet ein Rechtsklick Lampen, Vorhänge und Jalousien (%s verbunden)");
        text("item.reikos_furniture.motion_sensor.tooltip", "Beim Schleichen verbindet ein Rechtsklick Lampen (%s verbunden)");
        text("message.reikos_furniture.device_linked", "Verbunden (%s von %s)");
        text("message.reikos_furniture.device_unlinked", "Getrennt (%s von %s)");
        text("message.reikos_furniture.device_full", "Steuert bereits %s von %s Geräten");
        text("message.reikos_furniture.devices_too_far",
                "%s der verbundenen Geräte sind mehr als %s Blöcke entfernt und wurden weggelassen");
        text("message.reikos_furniture.panel_empty", "Mit diesem Panel ist noch nichts verbunden");
        text("message.reikos_furniture.sensor_range", "Reichweite des Bewegungsmelders: %s Blöcke");
        text("smarthome.reikos_furniture.lights", "Licht (%s)");
        text("smarthome.reikos_furniture.screens", "Fernseher & Projektor (%s)");
        text("smarthome.reikos_furniture.coverings", "Vorhänge & Jalousien (%s)");
        text("smarthome.reikos_furniture.on", "An");
        text("smarthome.reikos_furniture.off", "Aus");
        text("smarthome.reikos_furniture.open", "Öffnen");
        text("smarthome.reikos_furniture.close", "Schließen");
        text("smarthome.reikos_furniture.scenes", "Szenen");
        text("smarthome.reikos_furniture.movie_night", "Filmabend");
        text("smarthome.reikos_furniture.good_morning", "Guten Morgen");
        text("smarthome.reikos_furniture.good_night", "Gute Nacht");
        text("smarthome.reikos_furniture.all_off", "Alles aus");
        text("smarthome.reikos_furniture.on_at", "Licht an um %s");
        text("smarthome.reikos_furniture.off_at", "Licht aus um %s");
        text("smarthome.reikos_furniture.timer_hint",
                "Verbundene Vorhänge und Jalousien schließen sich, wenn das Licht angeht, und öffnen sich, wenn es ausgeht.");
        text("tooltip.reikos_furniture.devices", "Verbundene Geräte: %s");
        text("tooltip.reikos_furniture.timer", "An von %s bis %s");
        text("tooltip.reikos_furniture.sensor_range", "Reichweite: %s Blöcke");
        noun("neon_sign", "Neonschild", N);
        noun("doormat", "Fußmatte", F);
        noun("shop_sign", "Ladenschild", N);
        single("house_number_plate", "Hausnummernschild");
        text("config.reikos_furniture.villagers_use_furniture", "Dorfbewohner benutzen Möbel");
        noun("swing", "Schaukel", F);
        noun("slide", "Rutsche", F);
        noun("trampoline", "Trampolin", N);
        noun("sandbox", "Sandkasten", M);
        noun("seesaw", "Wippe", F);
        noun("picnic_table", "Picknicktisch", M);
        noun("garden_gnome", "Gartenzwerg", M);
        single("garden_fountain", "Gartenbrunnen");
        single("bird_bath", "Vogeltränke");
        text("room.reikos_furniture.playground", "Spielplatz & Garten");
        text("subtitles.reikos_furniture.slide", "Jemand rutscht");
        noun("feeding_trough", "Futtertrog", M);
        noun("saddle_rack", "Sattelhalter", M);
        noun("stable_door", "Stalltür", F);
        noun("nesting_box", "Nistkasten", M);
        single("water_trough", "Wassertrog");
        single("straw_bale", "Strohballen");
        single("butter_churn", "Butterfass");
        single("milk_can", "Milchkanne");
        text("room.reikos_furniture.farm", "Bauernhof & Stall");
        text("subtitles.reikos_furniture.churn", "Butterfass stampft");
        text("item.reikos_furniture.butter", "Butter");
        noun("potion_shelf", "Trankregal", N);
        noun("specimen_jar", "Präparateglas", N);
        single("alembic", "Alembik");
        single("lab_bench", "Labortisch");
        single("telescope", "Teleskop");
        single("star_chart", "Sternkarte");
        single("moon_calendar", "Mondkalender");
        single("plasma_lamp", "Plasmalampe");
        single("microscope", "Mikroskop");
        text("room.reikos_furniture.lab", "Labor & Sternwarte");
        text("message.reikos_furniture.moon_phase", "Der Mond heute Nacht: %s");
        text("message.reikos_furniture.moon_phase.0", "Vollmond");
        text("message.reikos_furniture.moon_phase.1", "Abnehmender Dreiviertelmond");
        text("message.reikos_furniture.moon_phase.2", "Letztes Viertel");
        text("message.reikos_furniture.moon_phase.3", "Abnehmende Sichel");
        text("message.reikos_furniture.moon_phase.4", "Neumond");
        text("message.reikos_furniture.moon_phase.5", "Zunehmende Sichel");
        text("message.reikos_furniture.moon_phase.6", "Erstes Viertel");
        text("message.reikos_furniture.moon_phase.7", "Zunehmender Dreiviertelmond");
        text("advancements.reikos_furniture.smart_home.title", "Smart Home");
        text("advancements.reikos_furniture.smart_home.description",
                "Starte an einem Bedienfeld eine Szene, die zehn Dinge auf einmal schaltet");
        text("advancements.reikos_furniture.bright_lights.title", "Helle Lichter");
        text("advancements.reikos_furniture.bright_lights.description", "Schreibe etwas auf ein Neonschild");
        text("advancements.reikos_furniture.make_yourself_at_home.title", "Fühl dich wie zu Hause");
        text("advancements.reikos_furniture.make_yourself_at_home.description", "Sieh zu, wie sich ein Dorfbewohner auf deine Möbel setzt");
        text("advancements.reikos_furniture.weee.title", "Juhuuu!");
        text("advancements.reikos_furniture.weee.description", "Rutsche eine Rutsche hinunter");
        text("advancements.reikos_furniture.boing.title", "Boing!");
        text("advancements.reikos_furniture.boing.description", "Lande aus acht Blöcken Höhe auf einem Trampolin und federe ab");
        text("advancements.reikos_furniture.farm_fresh.title", "Frisch vom Hof");
        text("advancements.reikos_furniture.farm_fresh.description", "Nimm Eier aus einem Nistkasten");
        text("advancements.reikos_furniture.feeding_time.title", "Fütterungszeit");
        text("advancements.reikos_furniture.feeding_time.description", "Sieh zu, wie sich Tiere an einem Futtertrog verlieben");
        text("advancements.reikos_furniture.stargazer.title", "Sterngucker");
        text("advancements.reikos_furniture.stargazer.description", "Betrachte den Nachthimmel durch ein Teleskop");
        text("advancements.reikos_furniture.mad_scientist.title", "Verrückter Wissenschaftler");
        text("advancements.reikos_furniture.mad_scientist.description", "Braue einen Trank in einem Alembik");
        noun("elevator", "Aufzug", M);
        text("subtitles.reikos_furniture.elevator", "Aufzug klingelt");
        text("config.reikos_furniture.pets_use_furniture", "Haustiere nutzen Möbel");
        noun("hive_box", "Bienenbeute", F);
        noun("flower_cart", "Blumenkarren", M);
        noun("honey_shelf", "Honigregal", N);
        single("honey_extractor", "Honigschleuder");
        single("candle_maker", "Kerzenmacher");
        single("candelabra", "Kerzenleuchter");
        single("bee_smoker", "Bienensmoker");
        text("room.reikos_furniture.apiary", "Imkerei & Kerzenladen");
        text("subtitles.reikos_furniture.extractor", "Honigschleuder surrt");
        noun("school_desk", "Schulbank", F);
        noun("teachers_desk", "Lehrerpult", N);
        noun("cubby_shelf", "Fächerregal", N);
        single("blackboard", "Tafel");
        single("whiteboard", "Whiteboard");
        single("abacus", "Abakus");
        single("school_bell", "Schulglocke");
        single("pencil_cup", "Stiftebecher");
        single("abc_poster", "ABC-Poster");
        text("room.reikos_furniture.school", "Klassenzimmer & Schule");
        text("subtitles.reikos_furniture.school_bell", "Schulglocke läutet");
        noun("medical_bed", "Krankenbett", N);
        noun("privacy_screen", "Paravent", M);
        single("first_aid_cabinet", "Erste-Hilfe-Schrank");
        single("xray_lightbox", "Röntgenbildbetrachter");
        single("iv_stand", "Infusionsständer");
        single("wheelchair", "Rollstuhl");
        single("eye_chart", "Sehtesttafel");
        single("doctors_scale", "Arztwaage");
        text("room.reikos_furniture.clinic", "Klinik");
        noun("ships_wheel", "Steuerrad", N);
        noun("captains_chair", "Kapitänsstuhl", M);
        single("treasure_chest", "Schatztruhe");
        single("porthole", "Bullauge");
        single("ship_lantern", "Schiffslaterne");
        single("anchor", "Anker");
        single("lifebuoy", "Rettungsring");
        single("rope_coil", "Seilrolle");
        single("ship_in_a_bottle", "Buddelschiff");
        single("sea_chart", "Seekarte");
        text("room.reikos_furniture.harbor", "Kajüte & Hafen");
        text("subtitles.reikos_furniture.ships_wheel", "Steuerrad dreht sich");
        text("catalog.reikos_furniture.handbook", "So funktioniert's");
        text("catalog.reikos_furniture.handbook_hint", "Wähle ein Thema, um zu lesen, wie es funktioniert.");
        text("catalog.reikos_furniture.handbook_back", "‹ Alle Themen");
        text("catalog.reikos_furniture.handbook.sitting.title", "Sitzen & Betten");
        text("catalog.reikos_furniture.handbook.sitting.text",
                "Ein Rechtsklick mit leerer Hand auf einen Sitz setzt dich hin, durch Schleichen stehst du wieder "
                + "auf. Auf jeden Sitz passt ein Spieler. Betten, Etagenbetten, Zelte, Schlafsäcke und Hängematten "
                + "funktionieren wie Vanilla-Betten: Du schläfst die Nacht durch und setzt deinen "
                + "Wiedereinstiegspunkt. Gleich ausgerichtete Sofas verbinden sich zu einem langen Sofa, Tische aus "
                + "demselben Holz zu einem großen Tisch.");
        text("catalog.reikos_furniture.handbook.placing.title", "Möbel platzieren");
        text("catalog.reikos_furniture.handbook.placing.text",
                "Solange du ein Möbelstück hältst, zeigt eine durchsichtige Vorschau, wo es hinkommt und in welche "
                + "Richtung es zeigt; wo es nicht passt, färbt sie sich rot. Drücke R, um es vor dem Platzieren um "
                + "eine Vierteldrehung zu drehen (Schleichen und R für die andere Richtung). Möbel an Wänden richten "
                + "sich nach der Wand. Die meisten Möbel lassen sich auch unter Wasser platzieren.");
        text("catalog.reikos_furniture.handbook.hammer.title", "Möbelhammer");
        text("catalog.reikos_furniture.handbook.hammer.text",
                "Ein Rechtsklick mit dem Möbelhammer auf ein platziertes Möbelstück dreht es im Uhrzeigersinn, beim "
                + "Schleichen andersherum. Zwei Blöcke hohe Möbel drehen sich als Ganzes. Betten, Türen und Möbel, die "
                + "nach dem Drehen nicht mehr passen würden, bleiben, wie sie sind.");
        text("catalog.reikos_furniture.handbook.dolly.title", "Sackkarre");
        text("catalog.reikos_furniture.handbook.dolly.text",
                "Ein Rechtsklick mit der Sackkarre auf ein Aufbewahrungsmöbel hebt es mit allem darin auf, ein "
                + "weiterer Rechtsklick stellt es dort ab, wo du es haben willst. Es wird samt Inhalt abgestellt und "
                + "zeigt zu dir. Einen Tresor oder eine Schatztruhe kann nur der Besitzer bewegen.");
        text("catalog.reikos_furniture.handbook.repaint.title", "Streichen & Beizen");
        text("catalog.reikos_furniture.handbook.repaint.text",
                "Klicke ein platziertes Möbelstück beim Schleichen rechts an: mit Brettern einer anderen Holzart, um "
                + "es aus diesem Holz neu zu bauen, mit Farbstoff oder Wolle, um die Farbe seines Stoffs zu ändern, "
                + "oder mit dem Material eines Stils, um ihm diesen Stil zu geben. Es behält seine Ausrichtung und "
                + "seinen Inhalt. Um Holzmöbel zu beizen, klicke sie beim Schleichen mit einem Farbstoff rechts an; "
                + "ein Schwamm entfernt die Beize.");
        text("catalog.reikos_furniture.handbook.workbench.title", "Möbelwerkbank");
        text("catalog.reikos_furniture.handbook.workbench.text",
                "Die Möbelwerkbank funktioniert wie eine Steinsäge: Lege Bretter einer beliebigen Holzart in das "
                + "linke Feld, klicke ein Möbelstück an und nimm es heraus (Umschalt-Klick für so viele, wie die "
                + "Bretter reichen). Sie stellt jedes Möbelstück, das ganz aus Holz ist, in diesem Holz her. Möbel, "
                + "die andere Materialien brauchen, werden an einer Werkbank hergestellt.");
        text("catalog.reikos_furniture.handbook.catalog.title", "Dieser Katalog");
        text("catalog.reikos_furniture.handbook.catalog.text",
                "Wähle links einen Bereich und klicke auf ein Möbelstück, um sein Rezept zu sehen; scrolle darüber "
                + "für seine anderen Hölzer und Farben. „Herstellen“ stellt es aus deinem Inventar her (Umschalt: so "
                + "viele wie möglich). Suche nach Name, Raum oder Stil, markiere deine Favoriten mit dem Stern und "
                + "setze Möbel auf die Einkaufsliste, um alle Materialien zu sehen, die sie brauchen.");
        text("catalog.reikos_furniture.handbook.blueprints.title", "Raumbaupläne");
        text("catalog.reikos_furniture.handbook.blueprints.text",
                "Klicke mit einem Raumbauplan zwei gegenüberliegende Ecken eines Raums rechts an, um seine Möbel zu "
                + "kopieren, und dann die Stelle, an die die Kopie soll: Zuerst erscheint eine Vorschau, und R dreht "
                + "sie. Im Überlebensmodus nimmt der Plan die Möbel aus deinem Inventar und sagt dir, was fehlt. Ein "
                + "Rechtsklick beim Schleichen in die Luft leert den Bauplan.");
        text("catalog.reikos_furniture.handbook.light_switches.title", "Lichtschalter");
        text("catalog.reikos_furniture.handbook.light_switches.text",
                "Halte einen Lichtschalter und klicke beim Schleichen Lampen rechts an, um sie zu verbinden (bis zu "
                + "32 Lampen im Umkreis von 32 Blöcken), und setze den Schalter dann an eine Wand. Ein Rechtsklick "
                + "darauf schaltet alle seine Lampen aus oder, wenn alle aus sind, ein. Jede Lampe aus dieser Mod "
                + "lässt sich verbinden.");
        text("catalog.reikos_furniture.handbook.smart_home.title", "Smart Home");
        text("catalog.reikos_furniture.handbook.smart_home.text",
                "Lampen, den Fernseher, den Projektor sowie Vorhänge, Jalousien oder Fensterläden verbindest du "
                + "genauso mit einem Steuerpanel, einer Lampen-Zeitschaltuhr oder einem Bewegungsmelder wie mit einem "
                + "Lichtschalter. Das Steuerpanel bedient alles von einem Bildschirm aus, mit Szenen wie „Filmabend“ "
                + "und „Gute Nacht“. Die Zeitschaltuhr richtet sich nach der Tageszeit, und der Bewegungsmelder "
                + "schaltet die Lampen ein, solange jemand in der Nähe ist.");
        text("catalog.reikos_furniture.handbook.signs.title", "Schilder & Tafeln");
        text("catalog.reikos_furniture.handbook.signs.text",
                "Klicke ein Neonschild, eine Fußmatte, ein Hausnummernschild, ein Ladenschild, eine Tafel oder ein "
                + "Whiteboard rechts an, um darauf zu schreiben. Neonschilder einer Farbe und Tafeln einer Art "
                + "verbinden sich nebeneinander an einer Wand zu einem langen Schild, dessen Text über die ganze Reihe "
                + "läuft. Ein Rechtsklick beim Schleichen oder Redstone schaltet ein Neonschild ein und aus.");
        text("catalog.reikos_furniture.handbook.appliances.title", "Küchengeräte");
        text("catalog.reikos_furniture.handbook.appliances.text",
                "Herd und Mikrowelle garen Essen wie ein Räucherofen. Die Geräte für Essen und Getränke, von der "
                + "Kaffeemaschine bis zum Kerzenmacher, legen los, sobald das Hineingelegte ein Rezept ergibt: Klicke "
                + "sie mit jeder Zutat rechts an, und wenn es fertig ist, springt das Ergebnis heraus. In diesem "
                + "Katalog zeigt die Seite jedes Stücks, woraus es gemacht wird.");
        text("catalog.reikos_furniture.handbook.villagers.title", "Dorfbewohner");
        text("catalog.reikos_furniture.handbook.villagers.text",
                "Wenn sie Zeit haben, gehen Dorfbewohner zu Stühlen, Bänken und Sofas in der Nähe und setzen sich "
                + "eine Weile: zur Versammlungszeit an einen Tisch und abends vor einen eingeschalteten Fernseher. Sie "
                + "stehen auf, wenn ein Spieler den Platz haben möchte. Der Möbeltischler arbeitet an der "
                + "Möbelwerkbank und handelt mit Möbeln.");
        text("catalog.reikos_furniture.handbook.pets.title", "Haustiere");
        text("catalog.reikos_furniture.handbook.pets.text",
                "Gezähmte Katzen und Hunde machen auf Haustierbetten in der Nähe ein Nickerchen, aber auch auf Sofas "
                + "und Betten (eine Servereinstellung kann sie auf Haustierbetten beschränken). Sie bleiben bei ihrem "
                + "Besitzer, solange er da ist, und nehmen nie einen Platz ein, auf dem schon jemand sitzt. Verletzte "
                + "Haustiere fressen aus einem mit Fleisch oder Fisch gefüllten Futternapf und werden geheilt.");
        text("catalog.reikos_furniture.handbook.mail.title", "Post");
        text("catalog.reikos_furniture.handbook.mail.text",
                "Ein Briefkasten gehört dem, der ihn aufstellt. Jeder kann von dort bis zu neun Gegenstände an den "
                + "Besitzer schicken oder an einen anderen Spieler, der auch einen Briefkasten hat. Die Post wartet, "
                + "solange der Empfänger fort ist, jeder seiner Briefkästen zeigt sie an, und die rote Fahne geht "
                + "hoch, wenn Post da ist.");
        text("catalog.reikos_furniture.handbook.elevator.title", "Aufzüge");
        text("catalog.reikos_furniture.handbook.elevator.text",
                "Stelle Aufzüge übereinander, mit zwei freien Blöcken über jedem. Spring auf einen Aufzug, um zum "
                + "nächsten darüber zu fahren, und schleiche, um zum nächsten darunter zu fahren, bis zu 32 Blöcke "
                + "weit. Aufzüge beliebiger Farben arbeiten zusammen.");
        text("catalog.reikos_furniture.handbook.playground.title", "Spielplatz");
        text("catalog.reikos_furniture.handbook.playground.text",
                "Setz dich auf eine Schaukel, und sie schwingt immer höher. Klettere die Leiter der Rutsche hinauf "
                + "und tritt auf die Rutschfläche, um hinunterzurutschen (schleiche, um stehen zu bleiben). Trampoline "
                + "lassen dich jedes Mal ein wenig höher springen, und die Landung darauf tut nie weh; schleiche, um "
                + "anzuhalten. Auf einer Wippe haben zwei Platz, und ein Rechtsklick baut im Sandkasten eine Sandburg.");
        text("catalog.reikos_furniture.handbook.farm.title", "Bauernhof & Stall");
        text("catalog.reikos_furniture.handbook.farm.text",
                "Fülle einen Futtertrog mit dem, was Tiere fressen: Verletzte Tiere in der Nähe werden geheilt, und "
                + "ausgewachsene Tiere mit einem Partner daneben vermehren sich, als hättest du sie gefüttert. Hühner "
                + "legen ihre Eier in Nistkästen. Ein Rechtsklick beim Schleichen auf eine Stalltür öffnet nur ihre "
                + "obere Hälfte. Eine Milchkanne fasst vier Milcheimer.");
        text("catalog.reikos_furniture.handbook.lab.title", "Labor & Sternwarte");
        text("catalog.reikos_furniture.handbook.lab.text",
                "Der Alembik ist im Grunde ein Braustand: Jeder Trank lässt sich darin brauen, und Trichter befüllen "
                + "ihn. Ein Rechtsklick auf ein Teleskop lässt dich hindurchschauen; nachts unter freiem Himmel verrät "
                + "es dir die Mondphase. Der Mondkalender folgt dem Mond.");
        text("catalog.reikos_furniture.handbook.apiary.title", "Imkerei");
        text("catalog.reikos_furniture.handbook.apiary.text",
                "Bienen leben in Bienenbeuten wie in Bienenstöcken: Die Beuten füllen sich mit Honig, und mit einer "
                + "Schere oder einer Glasflasche holst du ihn heraus. Die Honigschleuder macht aus zwei Honigwaben und "
                + "einer Glasflasche eine Honigflasche, und der Kerzenmacher macht aus Honigwabe und Faden Kerzen (gib "
                + "einen Farbstoff dazu für farbige).");
        text("catalog.reikos_furniture.handbook.classroom.title", "Klassenzimmer");
        text("catalog.reikos_furniture.handbook.classroom.text",
                "Schreibe drei Zeilen auf eine Tafel oder ein Whiteboard; nebeneinander bilden Tafeln eine große "
                + "Tafel. Eine Schulbank ist Sitz und Pult in einem. Die Schulglocke läutet, wenn du sie anklickst "
                + "oder ihr einen Redstone-Impuls gibst, und die Perlen des Abakus gleiten, wenn du sie anklickst.");
        text("catalog.reikos_furniture.handbook.clinic.title", "Klinik");
        text("catalog.reikos_furniture.handbook.clinic.text",
                "Setz dich, wenn du verletzt bist, in ein Krankenbett, und du bekommst Regeneration, bis du wieder "
                + "gesund bist. Dorfbewohner überlassen die Betten den Patienten. Der Röntgenbildbetrachter ist eine "
                + "Lampe, und Paravents und Infusionsständer sind zwei Blöcke hoch.");
        text("catalog.reikos_furniture.handbook.harbor.title", "Schiffskajüte");
        text("catalog.reikos_furniture.handbook.harbor.text",
                "Ein Rechtsklick auf ein Steuerrad bringt es zum Drehen. Die Schatztruhe ist ein Tresor: Nur der "
                + "Spieler, der sie platziert hat, kann sie öffnen oder abbauen. Klicke ein Bullauge an, um es "
                + "aufzuklappen, und schalte die Schiffslaterne wie jede Lampe.");
        text("advancements.reikos_furniture.going_up.title", "Aufwärts!");
        text("advancements.reikos_furniture.going_up.description", "Fahre mit einem Aufzug");
        text("advancements.reikos_furniture.cat_nap.title", "Nickerchen");
        text("advancements.reikos_furniture.cat_nap.description", "Sieh zu, wie dein Haustier auf den Möbeln ein Nickerchen macht");
        text("advancements.reikos_furniture.busy_bee.title", "Fleißiges Bienchen");
        text("advancements.reikos_furniture.busy_bee.description", "Ernte den Honig aus einer vollen Bienenbeute");
        text("advancements.reikos_furniture.teachers_pet.title", "Lehrers Liebling");
        text("advancements.reikos_furniture.teachers_pet.description", "Schreibe an eine Tafel oder ein Whiteboard");
        text("advancements.reikos_furniture.doctors_orders.title", "Ärztliche Anordnung");
        text("advancements.reikos_furniture.doctors_orders.description", "Werde in einem Krankenbett wieder gesund");
        text("advancements.reikos_furniture.ahoy.title", "Ahoi!");
        text("advancements.reikos_furniture.ahoy.description", "Dreh an einem Steuerrad");
    }

    private void painting(String id, String title) {
        text("painting.reikos_furniture." + id + ".title", title);
        text("painting.reikos_furniture." + id + ".author", "Reiko's Furniture");
    }

    @Override
    public String locale() {
        return "de_de";
    }

    @Override
    public String oakWord() {
        return "Eichenholz";
    }

    @Override
    public String name(Noun noun, @Nullable FurnitureWood wood, @Nullable DyeColor color, @Nullable Style style) {
        int form = noun.gender().ordinal(); // M, F, N
        StringBuilder name = new StringBuilder();
        if (color != null) {
            name.append(new String[][] {COLORS_M, COLORS_F, COLORS_N}[form][color.ordinal()]).append(' ');
        }
        if (style != null) {
            String adjective = STYLES.get(style)[form];
            name.append(name.isEmpty() ? adjective : lowerFirst(adjective)).append(' ');
        }
        if (wood != null) {
            name.append(WOODS[index(wood)]).append('-');
        }
        return name.append(noun.text()).toString();
    }
}
