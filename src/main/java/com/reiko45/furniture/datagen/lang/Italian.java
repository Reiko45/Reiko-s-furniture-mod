package com.reiko45.furniture.datagen.lang;

import static com.reiko45.furniture.datagen.lang.Grammar.Gender.F;
import static com.reiko45.furniture.datagen.lang.Grammar.Gender.M;

import com.reiko45.furniture.core.Style;
import java.util.EnumMap;
import java.util.Map;

/** Italian. Not yet reviewed by a native speaker; corrections are welcome. */
public class Italian extends RomanceGrammar {
    private static final String[] WOODS_M = {"di quercia", "di abete", "di betulla", "di mogano", "di acacia",
            "di quercia scura", "di mangrovia", "di ciliegio", "di bambù", "cremisi", "distorto"};
    private static final String[] WOODS_F = {"di quercia", "di abete", "di betulla", "di mogano", "di acacia",
            "di quercia scura", "di mangrovia", "di ciliegio", "di bambù", "cremisi", "distorta"};
    private static final String[] COLORS_M = {"bianco", "arancione", "magenta", "azzurro", "giallo", "lime", "rosa", "grigio",
            "grigio chiaro", "ciano", "viola", "blu", "marrone", "verde", "rosso", "nero"};
    private static final String[] COLORS_F = {"bianca", "arancione", "magenta", "azzurra", "gialla", "lime", "rosa", "grigia",
            "grigio chiaro", "ciano", "viola", "blu", "marrone", "verde", "rossa", "nera"};
    private static final Map<Style, String[]> STYLES = new EnumMap<>(Map.of(
            Style.RUSTIC, new String[] {"rustico", "rustica"},
            Style.MODERN, new String[] {"moderno", "moderna"},
            Style.ROYAL, new String[] {"regale", "regale"},
            Style.JAPANESE, new String[] {"giapponese", "giapponese"},
            Style.MEDIEVAL, new String[] {"medievale", "medievale"},
            Style.VICTORIAN, new String[] {"vittoriano", "vittoriana"},
            Style.FUTURISTIC, new String[] {"futuristico", "futuristica"},
            Style.BEACH, new String[] {"da spiaggia", "da spiaggia"}));

    public Italian() {
        noun("bar_counter", "Bancone da bar", M);
        noun("baseboard", "Battiscopa", M);
        noun("bed", "Letto", M);
        noun("bench", "Panca", F);
        noun("book_stand", "Leggio", M);
        noun("bookshelf", "Libreria", F);
        noun("bunk_bed", "Letto a castello", M);
        noun("cat_tree", "Tiragraffi", M);
        noun("changing_table", "Fasciatoio", M);
        noun("coffee_table", "Tavolino da salotto", M);
        noun("counter", "Bancone", M);
        noun("crib", "Culla", F);
        noun("crown_molding", "Cornice da soffitto", F);
        noun("cutting_board", "Tagliere", M);
        noun("desk", "Scrivania", F);
        noun("dining_chair", "Sedia da pranzo", F);
        noun("dining_table", "Tavolo da pranzo", M);
        noun("dresser", "Cassettiera", F);
        noun("filing_cabinet", "Schedario", M);
        noun("floor_lamp", "Lampada da terra", F);
        noun("french_door", "Portafinestra", F);
        noun("garden_bench", "Panchina da giardino", F);
        noun("glass_cupboard", "Vetrina", F);
        noun("glass_upper_cabinet", "Pensile a vetri", M);
        noun("globe", "Mappamondo", M);
        noun("kids_chair", "Sedia per bambini", F);
        noun("kids_table", "Tavolino per bambini", M);
        noun("kitchen_island", "Isola da cucina", F);
        noun("laundry_basket", "Cesto portabiancheria", M);
        noun("library_ladder", "Scala da libreria", F);
        noun("mirror", "Specchio", M);
        noun("nightstand", "Comodino", M);
        noun("parquet", "Parquet", M);
        noun("parquet_slab", "Lastra di parquet", F);
        noun("patio_chair", "Sedia da esterno", F);
        noun("patio_table", "Tavolo da esterno", M);
        noun("pegboard", "Pannello forato", M);
        noun("piano", "Pianoforte", M);
        noun("piano_bench", "Panchetta da pianoforte", F);
        noun("picture_frame", "Cornice", F);
        noun("planter_box", "Fioriera", F);
        noun("pool_table", "Tavolo da biliardo", M);
        noun("record_player", "Giradischi", M);
        noun("rocking_horse", "Cavallo a dondolo", M);
        noun("shutters", "Persiana", F);
        noun("sideboard", "Credenza", F);
        noun("sink", "Lavello", M);
        noun("sliding_door", "Porta scorrevole", F);
        noun("table_lamp", "Lampada da tavolo", F);
        noun("tall_bookcase", "Libreria alta", F);
        noun("toy_chest", "Baule portagiochi", M);
        noun("tv_stand", "Mobile TV", M);
        noun("upper_cabinet", "Pensile", M);
        noun("vanity", "Toeletta", F);
        noun("wall_clock", "Orologio da parete", M);
        noun("wall_lamp", "Lampada da parete", F);
        noun("wall_shelf", "Mensola", F);
        noun("wardrobe", "Armadio", M);
        noun("window", "Finestra", F);
        noun("wine_rack", "Portabottiglie", M);
        noun("workshop_bench", "Banco da officina", M);
        noun("writing_desk", "Scrittoio", M);
        noun("plant_stand", "Portavasi", M);
        noun("window_flower_box", "Fioriera da davanzale", F);
        noun("garden_shed_cabinet", "Armadietto da giardino", M);
        noun("growing_pot", "Vaso da coltivazione", M);
        noun("hanging_planter", "Fioriera sospesa", F);
        noun("speaker", "Cassa acustica", F);
        noun("recliner", "Poltrona reclinabile", F);
        noun("easel", "Cavalletto", M);
        noun("vase", "Vaso", M);
        noun("floor_cushion", "Cuscino da pavimento", M);
        noun("paint_pots", "Vernice", F);
        noun("present", "Regalo", M);
        noun("stocking", "Calza di Natale", F);
        noun("concrete_table", "Tavolo di calcestruzzo", M);
        noun("concrete_bench", "Panca di calcestruzzo", F);
        noun("concrete_counter", "Bancone di calcestruzzo", M);
        noun("concrete_planter", "Fioriera di calcestruzzo", F);
        noun("mailbox", "Cassetta delle lettere", F);
        noun("cake_display_case", "Espositore per torte", M);
        noun("bakery_shelf", "Scaffale da panetteria", M);
        noun("booth_seat", "Divanetto da ristorante", M);
        noun("bistro_table", "Tavolino da bistrot", M);
        noun("bistro_chair", "Sedia da bistrot", F);
        noun("stand_mixer", "Planetaria", F);
        noun("sauna_bench", "Panca da sauna", F);
        noun("massage_table", "Lettino da massaggio", M);
        noun("sun_lounger", "Lettino prendisole", M);
        noun("parasol", "Ombrellone", M);
        noun("pool_float", "Gonfiabile da piscina", M);
        noun("tent", "Tenda da campeggio", F);
        noun("sleeping_bag", "Sacco a pelo", M);
        noun("hammock", "Amaca", F);
        noun("camp_chair", "Sedia da campeggio", F);
        noun("log_bench", "Panca a tronco", F);
        noun("rocking_chair", "Sedia a dondolo", F);
        noun("cooler", "Ghiacciaia", F);
        noun("lantern_post", "Palo con lanterna", M);
        noun("firewood_rack", "Portalegna", M);
        noun("punching_bag", "Sacco da boxe", M);
        noun("yoga_mat", "Tappetino da yoga", M);
        noun("sports_locker", "Armadietto da spogliatoio", M);
        noun("trophy_shelf", "Mensola per trofei", F);
        noun("armchair", "Poltrona", F);
        noun("baby_mobile", "Giostrina per culla", F);
        noun("bar_stool", "Sgabello da bar", M);
        noun("blinds", "Veneziana", F);
        noun("curtains", "Tenda", F);
        noun("feeding_bowl", "Ciotola per animali", F);
        noun("gaming_chair", "Sedia da gaming", F);
        noun("office_chair", "Sedia da ufficio", F);
        noun("oil_drum", "Fusto di petrolio", M);
        noun("pendant_lamp", "Lampada a sospensione", F);
        noun("pet_bed", "Cuccia", F);
        noun("rug", "Tappeto", M);
        noun("sofa", "Divano", M);
        noun("toolbox", "Cassetta degli attrezzi", F);
        noun("towel_rack", "Portasciugamani", M);
        noun("wallpaper", "Carta da parati", F);

        single("light_switch", "Interruttore della luce");
        single("wrought_iron_garden_chair", "Sedia da giardino in ferro battuto");
        single("wrought_iron_garden_table", "Tavolo da giardino in ferro battuto");
        single("wrought_iron_bench", "Panchina in ferro battuto");
        single("wrought_iron_lamp_post", "Lampione in ferro battuto");
        single("christmas_tree", "Albero di Natale");
        single("warm_string_lights", "Catena di luci calde");
        single("colorful_string_lights", "Catena di luci colorate");
        single("wreath", "Ghirlanda");
        single("snow_globe", "Sfera di neve");
        single("gravestone", "Lapide");
        single("fake_cobweb", "Ragnatela finta");
        single("hanging_bats", "Pipistrelli appesi");
        single("candy_bowl", "Ciotola di caramelle");
        single("witch_cauldron", "Calderone da strega");
        single("canvas", "Tela");
        single("pottery_wheel", "Tornio da vasaio");
        single("terracotta_vase", "Vaso di terracotta");
        single("sewing_machine", "Macchina da cucire");
        single("oven", "Forno");
        single("ice_cream_maker", "Gelatiera");
        single("cash_register", "Registratore di cassa");
        single("cake_stand", "Alzata per torte");
        single("hot_tub", "Vasca idromassaggio");
        single("sauna_heater", "Stufa per sauna");
        single("pool_ladder", "Scaletta per piscina");
        single("diving_board", "Trampolino");
        single("campfire_grill", "Griglia per falò");
        single("wood_stove", "Stufa a legna");
        single("mounted_antlers", "Corna da parete");
        single("treadmill", "Tapis roulant");
        single("exercise_bike", "Cyclette");
        single("weight_bench", "Panca per pesi");
        single("dumbbell_rack", "Rastrelliera per manubri");
        single("gold_trophy", "Trofeo d'oro");
        single("silver_trophy", "Trofeo d'argento");
        single("bronze_trophy", "Trofeo di bronzo");
        single("basketball_hoop", "Canestro da basket");
        single("projector_screen", "Schermo per proiettore");
        single("projector", "Proiettore");
        single("popcorn_machine", "Macchina per popcorn");
        single("movie_poster", "Locandina cinematografica");
        single("terracotta_growing_pot", "Vaso da coltivazione di terracotta");
        single("aquarium", "Acquario");
        single("arcade_cabinet", "Cabinato arcade");
        single("bathroom_cabinet", "Mobiletto da bagno");
        single("bathroom_sink", "Lavabo");
        single("bathtub", "Vasca da bagno");
        single("bird_cage", "Gabbia per uccelli");
        single("blender", "Frullatore");
        single("ceiling_light", "Plafoniera");
        single("chalkboard", "Lavagna");
        single("chandelier", "Lampadario");
        single("coffee_machine", "Macchina del caffè");
        single("computer", "Computer");
        single("dartboard", "Bersaglio per freccette");
        single("desk_lamp", "Lampada da scrivania");
        single("doorbell", "Campanello");
        single("drum_kit", "Batteria");
        single("dryer", "Asciugatrice");
        single("espresso_machine", "Macchina per espresso");
        single("fireplace", "Caminetto");
        single("fridge", "Frigorifero");
        single("furniture_workbench", "Banco da falegname");
        single("grill", "Barbecue");
        single("metal_shelving", "Scaffalatura metallica");
        single("microwave", "Microonde");
        single("plate", "Piatto");
        single("reading_lamp", "Lampada da lettura");
        single("safe", "Cassaforte");
        single("shower", "Doccia");
        single("stove", "Piano cottura");
        single("toaster", "Tostapane");
        single("toilet", "Gabinetto");
        single("trash_can", "Pattumiera");
        single("tv", "Televisore");
        single("washing_machine", "Lavatrice");
        single("white_tiles", "Piastrelle bianche");
        single("black_tiles", "Piastrelle nere");
        single("checkered_tiles", "Piastrelle a scacchi");
        single("blue_tiles", "Piastrelle blu");
        single("green_tiles", "Piastrelle verdi");
        single("terracotta_tiles", "Piastrelle di terracotta");
        single("marble_tiles", "Piastrelle di marmo");
        single("hexagon_tiles", "Piastrelle esagonali");
        single("black_marble_bench", "Panca di marmo nero");
        single("black_marble_coffee_table", "Tavolino da salotto di marmo nero");
        single("black_marble_counter", "Bancone di marmo nero");
        single("black_marble_dining_table", "Tavolo da pranzo di marmo nero");
        single("black_marble_planter", "Fioriera di marmo nero");
        single("blackstone_bench", "Panca di pietranera");
        single("blackstone_coffee_table", "Tavolino da salotto di pietranera");
        single("blackstone_counter", "Bancone di pietranera");
        single("blackstone_dining_table", "Tavolo da pranzo di pietranera");
        single("blackstone_planter", "Fioriera di pietranera");
        single("copper_chair", "Sedia di rame");
        single("copper_lamp", "Lampada di rame");
        single("copper_table", "Tavolo di rame");
        single("exposed_copper_chair", "Sedia di rame esposto");
        single("exposed_copper_lamp", "Lampada di rame esposto");
        single("exposed_copper_table", "Tavolo di rame esposto");
        single("oxidized_copper_chair", "Sedia di rame ossidato");
        single("oxidized_copper_lamp", "Lampada di rame ossidato");
        single("oxidized_copper_table", "Tavolo di rame ossidato");
        single("quartz_bench", "Panca di quarzo");
        single("quartz_coffee_table", "Tavolino da salotto di quarzo");
        single("quartz_counter", "Bancone di quarzo");
        single("quartz_dining_table", "Tavolo da pranzo di quarzo");
        single("quartz_planter", "Fioriera di quarzo");
        single("stone_brick_bench", "Panca di mattoni di pietra");
        single("stone_brick_coffee_table", "Tavolino da salotto di mattoni di pietra");
        single("stone_brick_counter", "Bancone di mattoni di pietra");
        single("stone_brick_dining_table", "Tavolo da pranzo di mattoni di pietra");
        single("stone_brick_planter", "Fioriera di mattoni di pietra");
        single("waxed_copper_chair", "Sedia di rame cerato");
        single("waxed_copper_lamp", "Lampada di rame cerato");
        single("waxed_copper_table", "Tavolo di rame cerato");
        single("waxed_exposed_copper_chair", "Sedia di rame esposto cerato");
        single("waxed_exposed_copper_lamp", "Lampada di rame esposto cerato");
        single("waxed_exposed_copper_table", "Tavolo di rame esposto cerato");
        single("waxed_oxidized_copper_chair", "Sedia di rame ossidato cerato");
        single("waxed_oxidized_copper_lamp", "Lampada di rame ossidato cerato");
        single("waxed_oxidized_copper_table", "Tavolo di rame ossidato cerato");
        single("waxed_weathered_copper_chair", "Sedia di rame corroso cerato");
        single("waxed_weathered_copper_lamp", "Lampada di rame corroso cerato");
        single("waxed_weathered_copper_table", "Tavolo di rame corroso cerato");
        single("weathered_copper_chair", "Sedia di rame corroso");
        single("weathered_copper_lamp", "Lampada di rame corroso");
        single("weathered_copper_table", "Tavolo di rame corroso");
        single("white_marble_bench", "Panca di marmo bianco");
        single("white_marble_coffee_table", "Tavolino da salotto di marmo bianco");
        single("white_marble_counter", "Bancone di marmo bianco");
        single("white_marble_dining_table", "Tavolo da pranzo di marmo bianco");
        single("white_marble_planter", "Fioriera di marmo bianco");

        String adv = "advancements.reikos_furniture.";
        text(adv + "a_fresh_coat.description", "Ridipingi o tingi un mobile");
        text(adv + "a_fresh_coat.title", "Una mano di vernice");
        text(adv + "a_matter_of_style.description", "Crea un mobile in uno stile");
        text(adv + "a_matter_of_style.title", "Questione di stile");
        text(adv + "bullseye.description", "Fai 50 punti con una freccetta");
        text(adv + "bullseye.title", "Fai centro!");
        text(adv + "coffee_break.description", "Bevi qualcosa preparato con un elettrodomestico da cucina o da bar");
        text(adv + "coffee_break.title", "Pausa caffè");
        text(adv + "copper_age.description", "Ottieni un mobile di rame cerato");
        text(adv + "copper_age.title", "Età del rame");
        text(adv + "deck_the_halls.description", "Accendi un albero di Natale");
        text(adv + "deck_the_halls.title", "Aria di Natale");
        text(adv + "fresh_laundry.description", "Lava via il colorante da un oggetto in lavatrice");
        text(adv + "fresh_laundry.title", "Profumo di pulito");
        text(adv + "good_boy.description", "Fai mangiare il tuo animale da una ciotola");
        text(adv + "good_boy.title", "Chi è il più bravo?");
        text(adv + "green_thumb.description", "Fai crescere completamente una pianta in un vaso da coltivazione");
        text(adv + "green_thumb.title", "Pollice verde");
        text(adv + "heavy_lifting.description", "Sposta un mobile contenitore con un carrello da trasloco, contenuto compreso");
        text(adv + "heavy_lifting.title", "Lavoro pesante");
        text(adv + "high_score.description", "Fai 9000 punti o più su un cabinato arcade");
        text(adv + "high_score.title", "Nuovo record");
        text(adv + "home_sweet_home.description", "Possiedi un mobile di ogni stanza");
        text(adv + "home_sweet_home.title", "Casa dolce casa");
        text(adv + "interior_designer.description", "Ruota un mobile con il martello");
        text(adv + "interior_designer.title", "Arredatore d'interni");
        text(adv + "let_there_be_light.description", "Collega cinque lampade a un solo interruttore");
        text(adv + "let_there_be_light.title", "Sia la luce");
        text(adv + "movie_night.description", "Guarda un film da una poltrona reclinabile");
        text(adv + "movie_night.title", "Serata cinema");
        text(adv + "root.description", "Crea il tuo primo mobile");
        text(adv + "root.title", "Reiko's Furniture");
        text(adv + "style_icon.description", "Possiedi un mobile in ognuno degli otto stili");
        text(adv + "style_icon.title", "Icona di stile");
        text(adv + "take_a_seat.description", "Siediti su una sedia, un divano o uno sgabello");
        text(adv + "take_a_seat.title", "Accomodati");
        text(adv + "the_artist.description", "Firma un quadro");
        text(adv + "the_artist.title", "L'artista");
        text(adv + "tickling_the_ivories.description", "Suona una nota al pianoforte");
        text(adv + "tickling_the_ivories.title", "Do, re, mi, fa, sol");
        text(adv + "valued_customer.description", "Compra dei mobili da un mobiliere");
        text(adv + "valued_customer.title", "Cliente affezionato");
        text(adv + "woodworker.description", "Crea un banco da falegname. Riceverai anche un catalogo di mobili");
        text(adv + "woodworker.title", "Mastro falegname");
        text(adv + "youve_got_mail.description", "Ricevi un pacco nella tua cassetta delle lettere");
        text(adv + "youve_got_mail.title", "C'è posta per te");
        text("block.reikos_furniture.present.full", "C'è qualcosa dentro...");

        String catalog = "catalog.reikos_furniture.";
        text(catalog + "add_blueprint", "+ Progetto");
        text(catalog + "clear_list", "Svuota");
        text(catalog + "craft", "Crea");
        text(catalog + "craft_all", "Crea tutto");
        text(catalog + "craft_list", "Crea il possibile");
        text(catalog + "extras", "Attrezzi e cibo");
        text(catalog + "favorite_add", "Aggiungi ai preferiti");
        text(catalog + "favorite_remove", "Rimuovi dai preferiti");
        text(catalog + "favorites", "★ Preferiti");
        text(catalog + "have", "Ne hai %s su %s");
        text(catalog + "hint",
                "Scegli una sezione a sinistra, poi clicca su un mobile per vedere come si crea. Scorri sulla ricetta per vederne gli altri legni e colori.");
        text(catalog + "list_add", "+ Lista");
        text(catalog + "list_add_tip", "Aggiungine uno alla lista della spesa (Maiusc: quattro)");
        text(catalog + "list_empty",
                "La lista della spesa è vuota. Scegli un mobile e clicca + Lista, oppure tieni in mano un progetto di stanza e clicca + Progetto.");
        text(catalog + "list_remove", "− Lista");
        text(catalog + "list_remove_tip", "Togline uno dalla lista della spesa (Maiusc: tutti)");
        text(catalog + "made_in", "Si crea con: %s");
        text(catalog + "materials", "Materiali necessari");
        text(catalog + "missing", "Non hai i materiali necessari");
        text(catalog + "more_materials", "…altri %s");
        text(catalog + "no_favorites", "Ancora nessun preferito. Scegli un mobile e clicca sulla stella.");
        text(catalog + "no_recipe", "Non fabbricabile");
        text(catalog + "no_results", "Nessun risultato.");
        text(catalog + "pieces", "%s pezzi");
        text(catalog + "search", "Cerca…");
        text(catalog + "search_results", "Ricerca: %s");
        text(catalog + "shopping_list", "Lista della spesa");
        text(catalog + "variants", "Variante %s di %s");
        text(catalog + "workbench", "Banco da falegname: %s assi");
        text("config.jade.plugin_reikos_furniture.furniture", "Reiko's Furniture");

        String config = "config.reikos_furniture.";
        text(config + "appliance_speed", "Velocità degli elettrodomestici");
        text(config + "display", "Visualizzazione");
        text(config + "dolly_carries_full_storage", "Il carrello trasporta contenitori pieni");
        text(config + "furnish_vanilla_houses", "Arreda le case dei villaggi vanilla");
        text(config + "furnished_house_weight", "Peso delle case arredate");
        text(config + "furniture_store_weight", "Peso dei negozi di mobili");
        text(config + "gameplay", "Gameplay");
        text(config + "laundry_cycle_seconds", "Ciclo di lavaggio (secondi)");
        text(config + "modded_woods", "Legni di altre mod");
        text(config + "modded_woods.enabled", "Mobili nei legni di altre mod");
        text(config + "modded_woods.styles", "Stili nei legni di altre mod");
        text(config + "placement_preview", "Anteprima di posizionamento");
        text(config + "preview_opacity", "Opacità dell'anteprima");
        text(config + "safe_owner_only", "Casseforti apribili solo dal proprietario");
        text(config + "village_workshop_weight", "Peso delle botteghe nei villaggi");
        text(config + "world", "Mondo");
        text("config.waila.plugin_reikos_furniture.furniture", "Reiko's Furniture");

        String container = "container.reikos_furniture.";
        text(container + "easel", "Pittura");
        text(container + "easel.brush", "Pennello");
        text(container + "easel.fill", "Riempi");
        text(container + "easel.sign", "Firma");
        text(container + "easel.signing", "Dagli un titolo. Un quadro firmato non può più essere modificato.");
        text(container + "easel.title", "Titolo");
        text(container + "furniture_workbench", "Banco da falegname");
        text(container + "furniture_workbench.cost", "Richiede %s assi");
        text(container + "mailbox", "Cassetta delle lettere di %s");
        text(container + "mailbox.not_yours", "Solo %s può leggere la posta di questa cassetta. Da qui puoi spedire posta.");
        text(container + "mailbox.send", "Invia");
        text(container + "mailbox.send_to", "Invia a:");
        text(container + "microwave", "Microonde");
        text(container + "stove", "Piano cottura");
        text("emi.category.reikos_furniture.appliance", "Elettrodomestici da cucina");
        text("emi.category.reikos_furniture.carpentry", "Banco da falegname");
        text("entity.minecraft.villager.furniture_maker", "Mobiliere");
        text("entity.minecraft.villager.reikos_furniture.furniture_maker", "Mobiliere");

        String item = "item.reikos_furniture.";
        text(item + "berry_ice_cream", "Gelato ai frutti di bosco");
        text(item + "berry_muffin", "Muffin ai frutti di bosco");
        text(item + "canvas.by", "di %s");
        text(item + "canvas.tooltip", "Mettila su un cavalletto per dipingerla");
        text(item + "canvas.unfinished", "Quadro incompiuto");
        text(item + "chocolate_ice_cream", "Gelato al cioccolato");
        text(item + "coffee", "Caffè");
        text(item + "croissant", "Cornetto");
        text(item + "cupcake", "Cupcake");
        text(item + "espresso", "Espresso");
        text(item + "fruit_smoothie", "Frullato di frutta");
        text(item + "furniture_catalog", "Catalogo di mobili");
        text(item + "furniture_catalog.tooltip", "Tutti i mobili, per stanza e stile");
        text(item + "hammer", "Martello per mobili");
        text(item + "hammer.tooltip", "Clic destro su un mobile per ruotarlo (accovacciato: nel senso opposto)");
        text(item + "hot_cocoa", "Cioccolata calda");
        text(item + "latte", "Latte macchiato");
        text(item + "light_switch.tooltip", "Accovacciati e fai clic destro sulle lampade per collegarle (%s collegate)");
        text(item + "melon_ice_cream", "Gelato all'anguria");
        text(item + "moving_dolly", "Carrello da trasloco");
        text(item + "moving_dolly.carrying", "Carico: %s");
        text(item + "moving_dolly.tooltip", "Clic destro su un mobile contenitore per spostarlo insieme al suo contenuto");
        text(item + "popcorn", "Popcorn");
        text(item + "room_blueprint", "Progetto di stanza");
        text(item + "room_blueprint.build",
                "Clic destro per costruirlo (R lo ruota); accovacciati e fai clic destro nel vuoto per cancellarlo");
        text(item + "room_blueprint.corner", "Primo angolo: %s, %s, %s");
        text(item + "room_blueprint.count", "%s× %s");
        text(item + "room_blueprint.empty", "Clic destro su due angoli per copiare i mobili compresi tra essi");
        text(item + "room_blueprint.have", "(ne hai %s)");
        text(item + "room_blueprint.more", "…e altri %s");
        text(item + "room_blueprint.pieces", "%s pezzi, %s per %s blocchi e %s di altezza");
        text(item + "stain", "Mordente: %s");
        text(item + "toast", "Pane tostato");
        text(item + "watering_can", "Annaffiatoio");
        text(item + "watering_can.tooltip",
                "Clic destro sull'acqua, su un lavello o su una vasca da bagno per riempirlo, poi sulle piante per annaffiarle (3×3)");
        text(item + "watering_can.water", "Acqua: %s/%s");
        text("itemGroup.reikos_furniture", "Reiko's Furniture");
        text("itemGroup.reikos_furniture.styles", "Reiko's Furniture: stili");
        text("key.categories.reikos_furniture", "Reiko's Furniture");
        text("key.reikos_furniture.turn", "Ruota mobile");

        String message = "message.reikos_furniture.";
        text(message + "arcade_score", "Nuovo record: %s!");
        text(message + "bird_cage_empty", "Porta un pappagallo sulla spalla per metterlo dentro");
        text(message + "blueprint_blocked", "Non c'era spazio per %s.");
        text(message + "blueprint_built", "Costruiti %s pezzi su %s.");
        text(message + "blueprint_cleared", "Progetto cancellato");
        text(message + "blueprint_copied", "Copiati %s pezzi");
        text(message + "blueprint_corner", "Primo angolo impostato: ora fai clic destro sull'angolo opposto");
        text(message + "blueprint_empty", "Non ci sono mobili in quell'area");
        text(message + "blueprint_missing", "Mancano: %s");
        text(message + "blueprint_too_big", "Troppo grande: un progetto può contenere al massimo %s blocchi per lato");
        text(message + "clock_time", "Sono le %s");
        text(message + "dart_score", "Hai fatto %s punti");
        text(message + "dolly_no_room", "Qui non c'è spazio");
        text(message + "dolly_not_empty", "Prima svuotalo (il server non permette di spostare contenitori pieni)");
        text(message + "dolly_not_storage", "Il carrello trasporta solo mobili contenitori");
        text(message + "dolly_not_yours", "Questa cassaforte non è tua");
        text(message + "hammer_cannot_turn", "Questo mobile non può essere ruotato con il martello");
        text(message + "hot_tub_empty", "Prima riempi la vasca idromassaggio con un secchio d'acqua");
        text(message + "ladder_cannot_slide", "Lì non c'è niente a cui appoggiarla");
        text(message + "lamp_linked", "Lampada collegata all'interruttore (%s di %s)");
        text(message + "lamp_unlinked", "Lampada scollegata dall'interruttore (%s di %s)");
        text(message + "laundry_busy", "Attendi la fine del ciclo");
        text(message + "mail_no_mailbox", "%s non ha una cassetta delle lettere");
        text(message + "mail_nothing", "Metti ciò che vuoi spedire negli slot sotto il nome");
        text(message + "mail_partly_sent", "La cassetta delle lettere di %s è piena: ciò che non ci stava è ancora qui");
        text(message + "mail_received", "Hai ricevuto posta da %s");
        text(message + "mail_sent", "Inviato a %s");
        text(message + "mail_unknown_player", "Non esiste nessun giocatore di nome %s");
        text(message + "projector_no_screen", "Non c'è uno schermo per proiettore davanti all'obiettivo");
        text(message + "safe_locked", "Questa cassaforte appartiene a %s");
        text(message + "switch_full", "Questo interruttore controlla già %s lampade su %s");
        text(message + "turned", "Mobile ruotato di %s°");
        text(message + "watering_can_empty", "L'annaffiatoio è vuoto");
        text(message + "workout_done", "Allenamento completato: %s per un minuto!");
        text(message + "workout_progress", "Allenamento: %s%%");
        text(message + "workout_rest", "Riposati prima del prossimo allenamento");
        text("recipe.reikos_furniture.appliance_time", "Richiede %s s");
        text("recipe_category.reikos_furniture.appliance", "Elettrodomestici da cucina");
        text("recipe_category.reikos_furniture.carpentry", "Banco da falegname");
        text("reikos_furniture.configuration.title", "Impostazioni di Reiko's Furniture");

        String room = "room.reikos_furniture.";
        text(room + "bar", "Angolo bar");
        text(room + "bathroom", "Bagno");
        text(room + "bedroom", "Camera da letto");
        text(room + "cafe", "Caffetteria e panetteria");
        text(room + "camping", "Campeggio e baita");
        text(room + "decor", "Decorazioni");
        text(room + "dining", "Sala da pranzo");
        text(room + "gameroom", "Sala giochi");
        text(room + "garage", "Garage");
        text(room + "greenhouse", "Serra e giardino");
        text(room + "gym", "Palestra e sport");
        text(room + "holiday", "Feste");
        text(room + "kids", "Cameretta");
        text(room + "kitchen", "Cucina");
        text(room + "laundry", "Lavanderia");
        text(room + "library", "Biblioteca");
        text(room + "livingroom", "Soggiorno");
        text(room + "metal", "Rame e ferro");
        text(room + "music", "Sala della musica");
        text(room + "nursery", "Stanza del bebè e hobby");
        text(room + "office", "Ufficio");
        text(room + "outdoor", "Esterni");
        text(room + "pets", "Angolo degli animali");
        text(room + "spa", "Spa e piscina");
        text(room + "stone", "Pietra e calcestruzzo");
        text(room + "studio", "Studio d'arte");
        text(room + "theater", "Cinema in casa");

        String style = "style.reikos_furniture.";
        text(style + "beach", "Stile casa al mare");
        text(style + "futuristic", "Stile futuristico");
        text(style + "japanese", "Stile giapponese");
        text(style + "medieval", "Stile medievale");
        text(style + "modern", "Stile moderno");
        text(style + "royal", "Stile regale");
        text(style + "rustic", "Stile rustico");
        text(style + "victorian", "Stile vittoriano");

        String sub = "subtitles.reikos_furniture.";
        text(sub + "arcade_blip", "Il cabinato arcade fa bip");
        text(sub + "basket_swish", "La palla entra nel canestro");
        text(sub + "blender", "Il frullatore ronza");
        text(sub + "cash_register", "Il registratore di cassa suona");
        text(sub + "coffee_brewing", "Il caffè gorgoglia");
        text(sub + "doorbell", "Il campanello suona");
        text(sub + "dryer_running", "L'asciugatrice gira");
        text(sub + "globe_spin", "Il mappamondo gira");
        text(sub + "microwave_ding", "Il microonde fa bip");
        text(sub + "oven_ding", "Il timer del forno suona");
        text(sub + "popcorn_popping", "I popcorn scoppiettano");
        text(sub + "pottery_wheel", "Il tornio da vasaio gira");
        text(sub + "projector", "Il proiettore ronza");
        text(sub + "punch_thud", "Il sacco da boxe viene colpito");
        text(sub + "sewing_machine", "La macchina da cucire sferraglia");
        text(sub + "sliding_door", "La porta scorrevole scorre");
        text(sub + "steam_hiss", "Il vapore della sauna sibila");
        text(sub + "toaster_pop", "Il tostapane scatta");
        text(sub + "toilet_flush", "Lo sciacquone scroscia");
        text(sub + "toolbox_latch", "La chiusura della cassetta degli attrezzi scatta");
        text(sub + "treadmill", "Il tapis roulant ronza");
        text(sub + "tv_static", "Il televisore crepita");
        text(sub + "washer_running", "La lavatrice è in funzione");
        text(sub + "workbench_saw", "La sega taglia");

        String tooltip = "tooltip.reikos_furniture.";
        text(tooltip + "done_in", "Pronto tra %s s");
        text(tooltip + "fish", "Pesci: %s su %s");
        text(tooltip + "growth", "Crescita: %s su %s");
        text(tooltip + "lamps", "Lampade collegate: %s");
        text(tooltip + "mail", "Posta in attesa: %s");
        text(tooltip + "owner", "Proprietario: %s");
        text(tooltip + "painting", "\"%s\" di %s");
        text(tooltip + "progress", "Avanzamento: %s%%");
        text(adv + "fresh_from_the_oven.title", "Appena sfornato");
        text(adv + "fresh_from_the_oven.description", "Cuoci qualcosa nel forno");
        text(adv + "spa_day.title", "Giornata alla spa");
        text(adv + "spa_day.description", "Rilassati in una vasca idromassaggio piena di bolle");
        text(adv + "happy_camper.title", "Sotto le stelle");
        text(adv + "happy_camper.description", "Dormi in una tenda");
        text(adv + "no_pain_no_gain.title", "Chi la dura la vince");
        text(adv + "no_pain_no_gain.description", "Completa un allenamento su un attrezzo da palestra");
        text(adv + "master_plan.title", "Un piano geniale");
        text(adv + "master_plan.description", "Costruisci una stanza da un progetto di stanza");

        painting("big_wave", "La grande onda");
        painting("cat", "Gatto");
        painting("city_lights", "Luci della città");
        painting("fruit_bowl", "Fruttiera");
        painting("lighthouse", "Faro");
        painting("meadow", "Prato");
        painting("mountains", "Montagne");
        painting("night_hills", "Colline notturne");
        painting("sailboat", "Barca a vela");
        painting("shapes", "Forme");
        painting("still_life", "Natura morta");
        painting("sunset", "Tramonto");
        single("control_panel", "Pannello di controllo");
        single("lamp_timer", "Timer per lampade");
        single("motion_sensor", "Sensore di movimento");
        text("item.reikos_furniture.control_panel.tooltip",
                "Accovacciati e fai clic destro su lampade, TV, proiettori, tende, veneziane e interruttori per collegarli (%s collegati)");
        text("item.reikos_furniture.lamp_timer.tooltip",
                "Accovacciati e fai clic destro su lampade, tende e veneziane per collegarle (%s collegate)");
        text("item.reikos_furniture.motion_sensor.tooltip", "Accovacciati e fai clic destro sulle lampade per collegarle (%s collegate)");
        text("message.reikos_furniture.device_linked", "Collegato (%s di %s)");
        text("message.reikos_furniture.device_unlinked", "Scollegato (%s di %s)");
        text("message.reikos_furniture.device_full", "Controlla già %s dispositivi su %s");
        text("message.reikos_furniture.devices_too_far", "%s dei dispositivi collegati sono a più di %s blocchi e sono stati esclusi");
        text("message.reikos_furniture.panel_empty", "Nessun dispositivo è ancora collegato a questo pannello");
        text("message.reikos_furniture.sensor_range", "Portata del sensore di movimento: %s blocchi");
        text("smarthome.reikos_furniture.lights", "Luci (%s)");
        text("smarthome.reikos_furniture.screens", "TV e proiettore (%s)");
        text("smarthome.reikos_furniture.coverings", "Tende e veneziane (%s)");
        text("smarthome.reikos_furniture.on", "Accendi");
        text("smarthome.reikos_furniture.off", "Spegni");
        text("smarthome.reikos_furniture.open", "Apri");
        text("smarthome.reikos_furniture.close", "Chiudi");
        text("smarthome.reikos_furniture.scenes", "Scene");
        text("smarthome.reikos_furniture.movie_night", "Serata film");
        text("smarthome.reikos_furniture.good_morning", "Buongiorno");
        text("smarthome.reikos_furniture.good_night", "Buonanotte");
        text("smarthome.reikos_furniture.all_off", "Tutto spento");
        text("smarthome.reikos_furniture.on_at", "Luci accese alle %s");
        text("smarthome.reikos_furniture.off_at", "Luci spente alle %s");
        text("smarthome.reikos_furniture.timer_hint",
                "Le tende e le veneziane collegate si chiudono quando le luci si accendono e si aprono quando si spengono.");
        text("tooltip.reikos_furniture.devices", "Dispositivi collegati: %s");
        text("tooltip.reikos_furniture.timer", "Acceso dalle %s alle %s");
        text("tooltip.reikos_furniture.sensor_range", "Portata: %s blocchi");
        noun("neon_sign", "Insegna al neon", F);
        noun("doormat", "Zerbino", M);
        noun("shop_sign", "Insegna appesa", F);
        single("house_number_plate", "Targa del numero civico");
        text("config.reikos_furniture.villagers_use_furniture", "Gli abitanti usano i mobili");
        noun("swing", "Altalena", F);
        noun("slide", "Scivolo", M);
        noun("trampoline", "Trampolino elastico", M);
        noun("sandbox", "Sabbiera", F);
        noun("seesaw", "Altalena a bilico", F);
        noun("picnic_table", "Tavolo da picnic", M);
        noun("garden_gnome", "Nano da giardino", M);
        single("garden_fountain", "Fontana da giardino");
        single("bird_bath", "Bagnetto per uccelli");
        text("room.reikos_furniture.playground", "Parco giochi e giardino");
        text("subtitles.reikos_furniture.slide", "Qualcuno scende dallo scivolo");
        noun("feeding_trough", "Mangiatoia", F);
        noun("saddle_rack", "Portasella", M);
        noun("stable_door", "Porta della stalla", F);
        noun("nesting_box", "Nido per galline", M);
        single("water_trough", "Abbeveratoio");
        single("straw_bale", "Balla di paglia");
        single("butter_churn", "Zangola");
        single("milk_can", "Bidone del latte");
        text("room.reikos_furniture.farm", "Fattoria e stalla");
        text("subtitles.reikos_furniture.churn", "La zangola batte");
        text("item.reikos_furniture.butter", "Burro");
        noun("potion_shelf", "Mensola per pozioni", F);
        noun("specimen_jar", "Barattolo per campioni", M);
        single("alembic", "Alambicco");
        single("lab_bench", "Banco da laboratorio");
        single("telescope", "Telescopio");
        single("star_chart", "Mappa stellare");
        single("moon_calendar", "Calendario lunare");
        single("plasma_lamp", "Lampada al plasma");
        single("microscope", "Microscopio");
        text("room.reikos_furniture.lab", "Laboratorio e osservatorio");
        text("message.reikos_furniture.moon_phase", "La luna stanotte: %s");
        text("message.reikos_furniture.moon_phase.0", "Luna piena");
        text("message.reikos_furniture.moon_phase.1", "Gibbosa calante");
        text("message.reikos_furniture.moon_phase.2", "Ultimo quarto");
        text("message.reikos_furniture.moon_phase.3", "Falce calante");
        text("message.reikos_furniture.moon_phase.4", "Luna nuova");
        text("message.reikos_furniture.moon_phase.5", "Falce crescente");
        text("message.reikos_furniture.moon_phase.6", "Primo quarto");
        text("message.reikos_furniture.moon_phase.7", "Gibbosa crescente");
        text("advancements.reikos_furniture.smart_home.title", "Casa intelligente");
        text("advancements.reikos_furniture.smart_home.description",
                "Avvia una scena su un pannello di controllo che comandi dieci cose insieme");
        text("advancements.reikos_furniture.bright_lights.title", "Luci brillanti");
        text("advancements.reikos_furniture.bright_lights.description", "Scrivi qualcosa su un'insegna al neon");
        text("advancements.reikos_furniture.make_yourself_at_home.title", "Fai come se fossi a casa tua");
        text("advancements.reikos_furniture.make_yourself_at_home.description", "Guarda un abitante del villaggio sedersi sui tuoi mobili");
        text("advancements.reikos_furniture.weee.title", "Uiii!");
        text("advancements.reikos_furniture.weee.description", "Scendi da uno scivolo");
        text("advancements.reikos_furniture.boing.title", "Boing!");
        text("advancements.reikos_furniture.boing.description", "Atterra su un trampolino elastico da otto blocchi d'altezza e rimbalza");
        text("advancements.reikos_furniture.farm_fresh.title", "Appena fatte");
        text("advancements.reikos_furniture.farm_fresh.description", "Prendi le uova da un nido per galline");
        text("advancements.reikos_furniture.feeding_time.title", "L'ora della pappa");
        text("advancements.reikos_furniture.feeding_time.description", "Guarda degli animali innamorarsi davanti a una mangiatoia");
        text("advancements.reikos_furniture.stargazer.title", "Osservatore di stelle");
        text("advancements.reikos_furniture.stargazer.description", "Guarda il cielo notturno con un telescopio");
        text("advancements.reikos_furniture.mad_scientist.title", "Scienziato pazzo");
        text("advancements.reikos_furniture.mad_scientist.description", "Prepara una pozione in un alambicco");
        noun("elevator", "Ascensore", M);
        text("subtitles.reikos_furniture.elevator", "L'ascensore suona");
        text("config.reikos_furniture.pets_use_furniture", "Gli animali usano i mobili");
        noun("hive_box", "Arnia", F);
        noun("flower_cart", "Carretto dei fiori", M);
        noun("honey_shelf", "Mensola del miele", F);
        single("honey_extractor", "Smielatore");
        single("candle_maker", "Macchina per candele");
        single("candelabra", "Candelabro");
        single("bee_smoker", "Affumicatore");
        text("room.reikos_furniture.apiary", "Apiario e negozio di candele");
        text("subtitles.reikos_furniture.extractor", "Lo smielatore ronza");
        noun("school_desk", "Banco di scuola", M);
        noun("teachers_desk", "Cattedra", F);
        noun("cubby_shelf", "Scaffale a scomparti", M);
        single("blackboard", "Lavagna");
        single("whiteboard", "Lavagna bianca");
        single("abacus", "Abaco");
        single("school_bell", "Campanella della scuola");
        single("pencil_cup", "Portapenne");
        single("abc_poster", "Poster dell'alfabeto");
        text("room.reikos_furniture.school", "Aula e scuola");
        text("subtitles.reikos_furniture.school_bell", "Suona la campanella");
        noun("medical_bed", "Letto da ospedale", M);
        noun("privacy_screen", "Paravento", M);
        single("first_aid_cabinet", "Armadietto del pronto soccorso");
        single("xray_lightbox", "Diafanoscopio");
        single("iv_stand", "Asta portaflebo");
        single("wheelchair", "Sedia a rotelle");
        single("eye_chart", "Ottotipo");
        single("doctors_scale", "Bilancia medica");
        text("room.reikos_furniture.clinic", "Clinica");
        noun("ships_wheel", "Timone", M);
        noun("captains_chair", "Sedia del capitano", F);
        single("treasure_chest", "Forziere del tesoro");
        single("porthole", "Oblò");
        single("ship_lantern", "Lanterna da nave");
        single("anchor", "Ancora");
        single("lifebuoy", "Salvagente");
        single("rope_coil", "Rotolo di corda");
        single("ship_in_a_bottle", "Nave in bottiglia");
        single("sea_chart", "Carta nautica");
        text("room.reikos_furniture.harbor", "Cabina e porto");
        text("subtitles.reikos_furniture.ships_wheel", "Il timone gira");
        text("catalog.reikos_furniture.handbook", "Come funziona");
        text("catalog.reikos_furniture.handbook_hint", "Scegli un argomento per leggere come funziona.");
        text("catalog.reikos_furniture.handbook_back", "‹ Tutti gli argomenti");
        text("catalog.reikos_furniture.handbook.sitting.title", "Sedute e letti");
        text("catalog.reikos_furniture.handbook.sitting.text",
                "Fai clic destro su una seduta a mani vuote per sederti, e accovacciati per alzarti. Ogni seduta "
                + "ospita un solo giocatore. Letti, letti a castello, tende da campeggio, sacchi a pelo e amache "
                + "funzionano come i letti vanilla: dormi fino al mattino e imposta il tuo punto di rigenerazione. I "
                + "divani rivolti nella stessa direzione si uniscono in un unico divano lungo, e i tavoli dello stesso "
                + "legno in un unico grande tavolo.");
        text("catalog.reikos_furniture.handbook.placing.title", "Posizionamento");
        text("catalog.reikos_furniture.handbook.placing.text",
                "Mentre tieni in mano un mobile, un'anteprima trasparente mostra dove andrà e in che direzione sarà "
                + "rivolto, e diventa rossa dove non c'è spazio. Premi R per ruotarlo di un quarto di giro prima di "
                + "posizionarlo (accovacciato e R: nel senso opposto). I mobili a parete si orientano secondo la "
                + "parete. La maggior parte dei mobili si può posizionare sott'acqua.");
        text("catalog.reikos_furniture.handbook.hammer.title", "Martello");
        text("catalog.reikos_furniture.handbook.hammer.text",
                "Fai clic destro su un mobile posizionato con il martello per mobili per ruotarlo in senso orario, "
                + "oppure accovacciati e fai clic destro per ruotarlo nel senso opposto. I mobili alti due blocchi "
                + "ruotano per intero. Letti, porte e mobili che dopo la rotazione non ci starebbero più restano come "
                + "sono.");
        text("catalog.reikos_furniture.handbook.dolly.title", "Carrello");
        text("catalog.reikos_furniture.handbook.dolly.text",
                "Fai clic destro su un mobile contenitore con il carrello da trasloco per sollevarlo con tutto ciò "
                + "che contiene, poi fai clic destro dove lo vuoi. Viene posato rivolto verso di te, contenuto "
                + "compreso. Una cassaforte o un forziere del tesoro si lascia spostare solo dal suo proprietario.");
        text("catalog.reikos_furniture.handbook.repaint.title", "Vernice e mordente");
        text("catalog.reikos_furniture.handbook.repaint.text",
                "Accovacciati e fai clic destro su un mobile posizionato con assi di un altro legno per rifarlo in "
                + "quel legno, con un colorante o della lana per cambiare il colore del tessuto, oppure con il "
                + "materiale di uno stile per dargli quello stile. Mantiene il suo orientamento e ciò che contiene. "
                + "Per tingere un mobile di legno, accovacciati e fai clic destro su di esso con un colorante; una "
                + "spugna rimuove il mordente.");
        text("catalog.reikos_furniture.handbook.workbench.title", "Banco da falegname");
        text("catalog.reikos_furniture.handbook.workbench.text",
                "Il banco da falegname funziona come un tagliapietre: metti assi di qualsiasi legno nello slot di "
                + "sinistra, clicca su un mobile e prendilo (Maiusc+clic per crearne quanti ne permettono le assi). "
                + "Crea in quel legno tutti i mobili fatti interamente di legno. I mobili che richiedono altri "
                + "materiali si creano al banco da lavoro.");
        text("catalog.reikos_furniture.handbook.catalog.title", "Questo catalogo");
        text("catalog.reikos_furniture.handbook.catalog.text",
                "Scegli una sezione a sinistra e clicca su un mobile per vederne la ricetta; scorri sulla ricetta "
                + "per vederne gli altri legni e colori. Con Crea lo fabbrichi usando ciò che hai nell'inventario "
                + "(Maiusc: quanti più possibile). Cerca per nome, stanza o stile, segna i preferiti con la stella e "
                + "aggiungi i mobili alla lista della spesa per vedere tutti i materiali che servono.");
        text("catalog.reikos_furniture.handbook.blueprints.title", "Progetti di stanza");
        text("catalog.reikos_furniture.handbook.blueprints.text",
                "Con un progetto di stanza, fai clic destro su due angoli opposti di una stanza per copiarne i "
                + "mobili, poi fai clic destro dove deve andare la copia: prima compare un'anteprima, e R la ruota. In "
                + "modalità Sopravvivenza usa i mobili del tuo inventario e ti dice cosa manca. Accovacciati e fai "
                + "clic destro nel vuoto per cancellare il progetto.");
        text("catalog.reikos_furniture.handbook.light_switches.title", "Interruttori");
        text("catalog.reikos_furniture.handbook.light_switches.text",
                "Tieni in mano un interruttore della luce, accovacciati e fai clic destro sulle lampade per "
                + "collegarle (fino a 32 lampade entro 32 blocchi), poi metti l'interruttore su una parete. Fai clic "
                + "destro su di esso per spegnere tutte le sue lampade, o per accenderle se sono tutte spente. Ogni "
                + "lampada della mod si può collegare.");
        text("catalog.reikos_furniture.handbook.smart_home.title", "Casa intelligente");
        text("catalog.reikos_furniture.handbook.smart_home.text",
                "Collega lampade, il televisore, il proiettore e tende, veneziane o persiane a un pannello di "
                + "controllo, a un timer per lampade o a un sensore di movimento, come faresti con un interruttore "
                + "della luce. Il pannello di controllo li comanda tutti da un'unica schermata, con scene come Serata "
                + "film e Buonanotte. Il timer segue l'ora del giorno e il sensore di movimento accende le lampade "
                + "finché c'è qualcuno vicino.");
        text("catalog.reikos_furniture.handbook.signs.title", "Insegne e lavagne");
        text("catalog.reikos_furniture.handbook.signs.text",
                "Fai clic destro su un'insegna al neon, uno zerbino, una targa del numero civico, un'insegna appesa, "
                + "una lavagna o una lavagna bianca per scriverci sopra. Affiancate su una parete, le insegne al neon "
                + "dello stesso colore e le lavagne dello stesso tipo si uniscono in un'unica insegna lunga, con il "
                + "testo su tutta la fila. Accovacciati e fai clic destro su un'insegna al neon, oppure usa la "
                + "redstone, per accenderla e spegnerla.");
        text("catalog.reikos_furniture.handbook.appliances.title", "Elettrodomestici");
        text("catalog.reikos_furniture.handbook.appliances.text",
                "Il piano cottura e il microonde cuociono il cibo come un affumicatore. Le macchine per cibi e "
                + "bevande, dalla macchina del caffè alla macchina per candele, partono appena ciò che ci metti forma "
                + "una ricetta: fai clic destro su di esse con ogni ingrediente e il risultato esce quando è pronto. "
                + "In questo catalogo, la pagina di ogni oggetto mostra come si crea.");
        text("catalog.reikos_furniture.handbook.villagers.title", "Villici");
        text("catalog.reikos_furniture.handbook.villagers.text",
                "Quando hanno tempo, gli abitanti del villaggio vanno verso le sedie, le panche e i divani vicini e "
                + "si siedono per un po': a un tavolo all'ora del raduno e, la sera, davanti a un televisore acceso. "
                + "Si alzano quando un giocatore vuole il posto. Il mobiliere lavora al banco da falegname e vende "
                + "mobili.");
        text("catalog.reikos_furniture.handbook.pets.title", "Animali domestici");
        text("catalog.reikos_furniture.handbook.pets.text",
                "Gatti e cani addomesticati fanno un pisolino nelle cucce vicine, e anche su divani e letti "
                + "(un'impostazione del server può limitarli alle cucce). Restano vicino al proprietario quando è nei "
                + "paraggi e non prendono mai un posto su cui è seduto qualcuno. Gli animali feriti mangiano da una "
                + "ciotola per animali piena di carne o pesce e guariscono.");
        text("catalog.reikos_furniture.handbook.mail.title", "Posta");
        text("catalog.reikos_furniture.handbook.mail.text",
                "Una cassetta delle lettere appartiene a chi la posiziona. Chiunque può usarla per spedire fino a "
                + "nove oggetti al suo proprietario, o a un altro giocatore che abbia anche lui una cassetta delle "
                + "lettere. La posta aspetta mentre sono via, compare in ognuna delle loro cassette e la bandierina "
                + "rossa si alza quando c'è posta.");
        text("catalog.reikos_furniture.handbook.elevator.title", "Ascensori");
        text("catalog.reikos_furniture.handbook.elevator.text",
                "Metti i blocchi ascensore uno sopra l'altro, con due blocchi liberi sopra ciascuno. Salta su un "
                + "ascensore per salire al prossimo più in alto, e accovacciati per scendere al prossimo più in basso, "
                + "fino a 32 blocchi di distanza. Gli ascensori di qualsiasi colore funzionano insieme.");
        text("catalog.reikos_furniture.handbook.playground.title", "Parco giochi");
        text("catalog.reikos_furniture.handbook.playground.text",
                "Siediti su un'altalena e andrà sempre più in alto. Sali la scaletta dello scivolo e passa sulla "
                + "pista per scivolare giù (accovacciati per restare fermo). I trampolini elastici ti fanno rimbalzare "
                + "un po' più in alto ogni volta e atterrarci sopra non fa mai male; accovacciati per fermarti. "
                + "Sull'altalena a bilico si sale in due, e un clic destro costruisce un castello di sabbia nella "
                + "sabbiera.");
        text("catalog.reikos_furniture.handbook.farm.title", "Fattoria e stalla");
        text("catalog.reikos_furniture.handbook.farm.text",
                "Riempi una mangiatoia con ciò che mangiano gli animali: gli animali feriti nei paraggi guariscono e "
                + "gli adulti con un compagno vicino si accoppiano come se li avessi nutriti tu. Le galline depongono "
                + "le uova nei nidi per galline. Accovacciati e fai clic destro su una porta della stalla per aprirne "
                + "solo la metà superiore. Un bidone del latte contiene quattro secchi di latte.");
        text("catalog.reikos_furniture.handbook.lab.title", "Lab e osservatorio");
        text("catalog.reikos_furniture.handbook.lab.text",
                "L'alambicco funziona come quello vanilla: ci si preparano tutte le pozioni e le tramogge lo "
                + "riempiono. Fai clic destro su un telescopio per guardarci dentro; di notte, a cielo aperto, ti dice "
                + "la fase lunare. Il calendario lunare segue la luna.");
        text("catalog.reikos_furniture.handbook.apiary.title", "Apiario");
        text("catalog.reikos_furniture.handbook.apiary.text",
                "Le arnie ospitano le api come gli alveari: si riempiono di miele, che si raccoglie con le cesoie o "
                + "con un'ampolla di vetro. Lo smielatore produce un'ampolla di miele da due favi e un'ampolla di "
                + "vetro, e la macchina per candele produce candele da favo e filo (aggiungi un colorante per averle "
                + "colorate).");
        text("catalog.reikos_furniture.handbook.classroom.title", "Aula");
        text("catalog.reikos_furniture.handbook.classroom.text",
                "Scrivi tre righe su una lavagna o una lavagna bianca; più lavagne affiancate formano un'unica "
                + "grande lavagna. Il banco di scuola è seduta e scrivania insieme. La campanella della scuola suona "
                + "quando la clicchi o le dai un impulso di redstone, e le palline dell'abaco scorrono quando le "
                + "clicchi.");
        text("catalog.reikos_furniture.handbook.clinic.title", "Clinica");
        text("catalog.reikos_furniture.handbook.clinic.text",
                "Siediti in un letto da ospedale quando sei ferito e otterrai Rigenerazione finché non sarai "
                + "guarito. Gli abitanti del villaggio lasciano i letti ai pazienti. Il diafanoscopio è una lampada, e "
                + "paraventi e aste portaflebo sono alti due blocchi.");
        text("catalog.reikos_furniture.handbook.harbor.title", "Cabina della nave");
        text("catalog.reikos_furniture.handbook.harbor.text",
                "Fai clic destro su un timone per farlo girare. Il forziere del tesoro è una cassaforte: solo il "
                + "giocatore che l'ha posizionato può aprirlo o romperlo. Clicca su un oblò per aprirlo e accendi o "
                + "spegni la lanterna da nave come qualsiasi lampada.");
        text("advancements.reikos_furniture.going_up.title", "Si sale!");
        text("advancements.reikos_furniture.going_up.description", "Prendi un ascensore");
        text("advancements.reikos_furniture.cat_nap.title", "Pisolino");
        text("advancements.reikos_furniture.cat_nap.description", "Guarda il tuo animale fare un pisolino sui mobili");
        text("advancements.reikos_furniture.busy_bee.title", "Ape operosa");
        text("advancements.reikos_furniture.busy_bee.description", "Raccogli il miele da un'arnia piena");
        text("advancements.reikos_furniture.teachers_pet.title", "Il cocco della maestra");
        text("advancements.reikos_furniture.teachers_pet.description", "Scrivi su una lavagna o una lavagna bianca");
        text("advancements.reikos_furniture.doctors_orders.title", "Ordini del dottore");
        text("advancements.reikos_furniture.doctors_orders.description", "Guarisci in un letto da ospedale");
        text("advancements.reikos_furniture.ahoy.title", "Ohoi!");
        text("advancements.reikos_furniture.ahoy.description", "Fai girare un timone");
    }

    private void painting(String id, String title) {
        text("painting.reikos_furniture." + id + ".title", title);
        text("painting.reikos_furniture." + id + ".author", "Reiko's Furniture");
    }

    @Override
    public String locale() {
        return "it_it";
    }

    @Override
    public String oakWord() {
        return "quercia";
    }

    @Override
    protected String[] woodsMasculine() {
        return WOODS_M;
    }

    @Override
    protected String[] woodsFeminine() {
        return WOODS_F;
    }

    @Override
    protected String[] colorsMasculine() {
        return COLORS_M;
    }

    @Override
    protected String[] colorsFeminine() {
        return COLORS_F;
    }

    @Override
    protected Map<Style, String[]> styles() {
        return STYLES;
    }
}
