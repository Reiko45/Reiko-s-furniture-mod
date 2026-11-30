package com.reiko45.furniture.datagen.lang;

import static com.reiko45.furniture.datagen.lang.Grammar.Gender.F;
import static com.reiko45.furniture.datagen.lang.Grammar.Gender.M;
import static com.reiko45.furniture.datagen.lang.Grammar.Gender.N;

import com.reiko45.furniture.core.Style;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Polish. Not yet reviewed by a native speaker; corrections are welcome. */
public class Polish extends SlavicGrammar {
    /** Masculine, feminine, neuter and plural forms. */
    private static final String[][] WOODS = {
            {"dębowy", "dębowa", "dębowe", "dębowe"},
            {"świerkowy", "świerkowa", "świerkowe", "świerkowe"},
            {"brzozowy", "brzozowa", "brzozowe", "brzozowe"},
            {"tropikalny", "tropikalna", "tropikalne", "tropikalne"},
            {"akacjowy", "akacjowa", "akacjowe", "akacjowe"},
            {"z ciemnego dębu", "z ciemnego dębu", "z ciemnego dębu", "z ciemnego dębu"},
            {"namorzynowy", "namorzynowa", "namorzynowe", "namorzynowe"},
            {"wiśniowy", "wiśniowa", "wiśniowe", "wiśniowe"},
            {"bambusowy", "bambusowa", "bambusowe", "bambusowe"},
            {"karmazynowy", "karmazynowa", "karmazynowe", "karmazynowe"},
            {"spaczony", "spaczona", "spaczone", "spaczone"}};
    private static final String[][] COLORS = {
            {"biały", "biała", "białe", "białe"},
            {"pomarańczowy", "pomarańczowa", "pomarańczowe", "pomarańczowe"},
            {"purpurowy", "purpurowa", "purpurowe", "purpurowe"},
            {"jasnoniebieski", "jasnoniebieska", "jasnoniebieskie", "jasnoniebieskie"},
            {"żółty", "żółta", "żółte", "żółte"},
            {"limonkowy", "limonkowa", "limonkowe", "limonkowe"},
            {"różowy", "różowa", "różowe", "różowe"},
            {"szary", "szara", "szare", "szare"},
            {"jasnoszary", "jasnoszara", "jasnoszare", "jasnoszare"},
            {"błękitny", "błękitna", "błękitne", "błękitne"},
            {"fioletowy", "fioletowa", "fioletowe", "fioletowe"},
            {"niebieski", "niebieska", "niebieskie", "niebieskie"},
            {"brązowy", "brązowa", "brązowe", "brązowe"},
            {"zielony", "zielona", "zielone", "zielone"},
            {"czerwony", "czerwona", "czerwone", "czerwone"},
            {"czarny", "czarna", "czarne", "czarne"}};
    private static final Map<Style, String[]> STYLES = new EnumMap<>(Map.of(
            Style.RUSTIC, new String[] {"rustykalny", "rustykalna", "rustykalne", "rustykalne"},
            Style.MODERN, new String[] {"nowoczesny", "nowoczesna", "nowoczesne", "nowoczesne"},
            Style.ROYAL, new String[] {"królewski", "królewska", "królewskie", "królewskie"},
            Style.JAPANESE, new String[] {"japoński", "japońska", "japońskie", "japońskie"},
            Style.MEDIEVAL, new String[] {"średniowieczny", "średniowieczna", "średniowieczne", "średniowieczne"},
            Style.VICTORIAN, new String[] {"wiktoriański", "wiktoriańska", "wiktoriańskie", "wiktoriańskie"},
            Style.FUTURISTIC, new String[] {"futurystyczny", "futurystyczna", "futurystyczne", "futurystyczne"},
            Style.BEACH, new String[] {"plażowy", "plażowa", "plażowe", "plażowe"}));

    public Polish() {
        noun("bar_counter", "Lada barowa", F);
        noun("baseboard", "Listwa przypodłogowa", F);
        noun("bed", "Łóżko", N);
        noun("bench", "Ławka", F);
        noun("book_stand", "Podstawka na książkę", F);
        noun("bookshelf", "Biblioteczka", F);
        noun("bunk_bed", "Łóżko piętrowe", N);
        noun("cat_tree", "Drapak dla kota", M);
        noun("changing_table", "Przewijak", M);
        noun("coffee_table", "Stolik kawowy", M);
        noun("counter", "Blat kuchenny", M);
        noun("crib", "Łóżeczko dziecięce", N);
        noun("crown_molding", "Listwa sufitowa", F);
        noun("cutting_board", "Deska do krojenia", F);
        noun("desk", "Biurko", N);
        noun("dining_chair", "Krzesło do jadalni", N);
        noun("dining_table", "Stół do jadalni", M);
        noun("dresser", "Komoda", F);
        noun("filing_cabinet", "Szafka na dokumenty", F);
        noun("floor_lamp", "Lampa stojąca", F);
        nounPlural("french_door", "Drzwi balkonowe", N);
        noun("garden_bench", "Ławka ogrodowa", F);
        noun("glass_cupboard", "Witryna", F);
        noun("glass_upper_cabinet", "Witryna wisząca", F);
        noun("globe", "Globus", M);
        noun("kids_chair", "Krzesełko dziecięce", N);
        noun("kids_table", "Stolik dziecięcy", M);
        noun("kitchen_island", "Wyspa kuchenna", F);
        noun("laundry_basket", "Kosz na pranie", M);
        noun("library_ladder", "Drabina biblioteczna", F);
        noun("mirror", "Lustro", N);
        noun("nightstand", "Szafka nocna", F);
        noun("parquet", "Parkiet", M);
        noun("parquet_slab", "Płyta parkietowa", F);
        noun("patio_chair", "Krzesło ogrodowe", N);
        noun("patio_table", "Stół ogrodowy", M);
        noun("pegboard", "Tablica perforowana", F);
        noun("piano", "Pianino", N);
        noun("piano_bench", "Ławka do pianina", F);
        noun("picture_frame", "Ramka na zdjęcie", F);
        noun("planter_box", "Skrzynia na rośliny", F);
        noun("pool_table", "Stół bilardowy", M);
        noun("record_player", "Gramofon", M);
        noun("rocking_horse", "Koń na biegunach", M);
        noun("shutters", "Okiennica", F);
        noun("sideboard", "Kredens", M);
        noun("sink", "Zlew", M);
        nounPlural("sliding_door", "Drzwi przesuwne", N);
        noun("table_lamp", "Lampa stołowa", F);
        noun("tall_bookcase", "Regał na książki", M);
        noun("toy_chest", "Skrzynia na zabawki", F);
        noun("tv_stand", "Szafka RTV", F);
        noun("upper_cabinet", "Szafka wisząca", F);
        noun("vanity", "Toaletka", F);
        noun("wall_clock", "Zegar ścienny", M);
        noun("wall_lamp", "Kinkiet", M);
        noun("wall_shelf", "Półka ścienna", F);
        noun("wardrobe", "Szafa", F);
        noun("window", "Okno", N);
        noun("wine_rack", "Stojak na wino", M);
        noun("workshop_bench", "Stół warsztatowy", M);
        noun("writing_desk", "Sekretarzyk", M);
        noun("plant_stand", "Kwietnik", M);
        noun("window_flower_box", "Skrzynka na kwiaty", F);
        noun("garden_shed_cabinet", "Szafka ogrodowa", F);
        noun("growing_pot", "Doniczka hodowlana", F);
        noun("hanging_planter", "Doniczka wisząca", F);
        noun("speaker", "Głośnik", M);
        noun("recliner", "Fotel rozkładany", M);
        noun("easel", "Sztaluga", F);
        noun("vase", "Wazon", M);
        noun("floor_cushion", "Poduszka podłogowa", F);
        noun("paint_pots", "Puszka farby", F);
        noun("present", "Prezent", M);
        noun("stocking", "Skarpeta świąteczna", F);
        noun("concrete_table", "Stół betonowy", M);
        noun("concrete_bench", "Ławka betonowa", F);
        noun("concrete_counter", "Blat betonowy", M);
        noun("concrete_planter", "Donica betonowa", F);
        noun("mailbox", "Skrzynka pocztowa", F);
        noun("cake_display_case", "Gablota na ciasta", F);
        noun("bakery_shelf", "Regał na pieczywo", M);
        noun("booth_seat", "Kanapa restauracyjna", F);
        noun("bistro_table", "Stolik kawiarniany", M);
        noun("bistro_chair", "Krzesło kawiarniane", N);
        noun("stand_mixer", "Mikser planetarny", M);
        noun("sauna_bench", "Ławka do sauny", F);
        noun("massage_table", "Stół do masażu", M);
        noun("sun_lounger", "Leżak", M);
        noun("parasol", "Parasol plażowy", M);
        noun("pool_float", "Koło do pływania", N);
        noun("tent", "Namiot", M);
        noun("sleeping_bag", "Śpiwór", M);
        noun("hammock", "Hamak", M);
        noun("camp_chair", "Krzesło turystyczne", N);
        noun("log_bench", "Ławka z bala", F);
        noun("rocking_chair", "Fotel bujany", M);
        noun("cooler", "Lodówka turystyczna", F);
        noun("lantern_post", "Słupek z latarnią", M);
        noun("firewood_rack", "Stojak na drewno", M);
        noun("punching_bag", "Worek bokserski", M);
        noun("yoga_mat", "Mata do jogi", F);
        noun("sports_locker", "Szafka szatniowa", F);
        noun("trophy_shelf", "Półka na trofea", F);
        noun("armchair", "Fotel", M);
        noun("baby_mobile", "Karuzela nad łóżeczko", F);
        noun("bar_stool", "Stołek barowy", M);
        noun("blinds", "Żaluzja", F);
        noun("curtains", "Zasłona", F);
        noun("feeding_bowl", "Miska na karmę", F);
        noun("gaming_chair", "Fotel gamingowy", M);
        noun("office_chair", "Krzesło biurowe", N);
        noun("oil_drum", "Beczka na olej", F);
        noun("pendant_lamp", "Lampa wisząca", F);
        noun("pet_bed", "Legowisko dla zwierzaka", N);
        noun("rug", "Dywan", M);
        noun("sofa", "Sofa", F);
        noun("toolbox", "Skrzynka na narzędzia", F);
        noun("towel_rack", "Wieszak na ręczniki", M);
        noun("wallpaper", "Tapeta", F);

        single("light_switch", "Włącznik światła");
        single("wrought_iron_garden_chair", "Krzesło ogrodowe z kutego żelaza");
        single("wrought_iron_garden_table", "Stół ogrodowy z kutego żelaza");
        single("wrought_iron_bench", "Ławka z kutego żelaza");
        single("wrought_iron_lamp_post", "Latarnia z kutego żelaza");
        single("christmas_tree", "Choinka");
        single("warm_string_lights", "Lampki ciepłobiałe");
        single("colorful_string_lights", "Lampki kolorowe");
        single("wreath", "Wieniec świąteczny");
        single("snow_globe", "Śnieżna kula");
        single("gravestone", "Nagrobek");
        single("fake_cobweb", "Sztuczna pajęczyna");
        single("hanging_bats", "Wiszące nietoperze");
        single("candy_bowl", "Miska na cukierki");
        single("witch_cauldron", "Kocioł wiedźmy");
        single("canvas", "Płótno");
        single("pottery_wheel", "Koło garncarskie");
        single("terracotta_vase", "Wazon z terakoty");
        single("sewing_machine", "Maszyna do szycia");
        single("oven", "Piekarnik");
        single("ice_cream_maker", "Maszyna do lodów");
        single("cash_register", "Kasa sklepowa");
        single("cake_stand", "Patera na ciasto");
        single("hot_tub", "Jacuzzi");
        single("sauna_heater", "Piec do sauny");
        single("pool_ladder", "Drabinka basenowa");
        single("diving_board", "Trampolina basenowa");
        single("campfire_grill", "Ruszt nad ogniskiem");
        single("wood_stove", "Piecyk na drewno");
        single("mounted_antlers", "Poroże na ścianę");
        single("treadmill", "Bieżnia");
        single("exercise_bike", "Rower stacjonarny");
        single("weight_bench", "Ławka do ćwiczeń");
        single("dumbbell_rack", "Stojak na hantle");
        single("gold_trophy", "Złoty puchar");
        single("silver_trophy", "Srebrny puchar");
        single("bronze_trophy", "Brązowy puchar");
        single("basketball_hoop", "Kosz do koszykówki");
        single("projector_screen", "Ekran projekcyjny");
        single("projector", "Projektor");
        single("popcorn_machine", "Maszyna do popcornu");
        single("movie_poster", "Plakat filmowy");
        single("terracotta_growing_pot", "Doniczka hodowlana z terakoty");
        single("aquarium", "Akwarium");
        single("arcade_cabinet", "Automat do gier");
        single("bathroom_cabinet", "Szafka łazienkowa");
        single("bathroom_sink", "Umywalka");
        single("bathtub", "Wanna");
        single("bird_cage", "Klatka dla ptaków");
        single("blender", "Blender");
        single("ceiling_light", "Lampa sufitowa");
        single("chalkboard", "Tablica kredowa");
        single("chandelier", "Żyrandol");
        single("coffee_machine", "Ekspres do kawy");
        single("computer", "Komputer");
        single("dartboard", "Tarcza do rzutek");
        single("desk_lamp", "Lampka biurkowa");
        single("doorbell", "Dzwonek do drzwi");
        single("drum_kit", "Perkusja");
        single("dryer", "Suszarka bębnowa");
        single("espresso_machine", "Ekspres do espresso");
        single("fireplace", "Kominek");
        single("fridge", "Lodówka");
        single("furniture_workbench", "Warsztat meblarski");
        single("grill", "Grill");
        single("metal_shelving", "Regał metalowy");
        single("microwave", "Mikrofalówka");
        single("plate", "Talerz");
        single("reading_lamp", "Lampa do czytania");
        single("safe", "Sejf");
        single("shower", "Prysznic");
        single("stove", "Kuchenka");
        single("toaster", "Toster");
        single("toilet", "Toaleta");
        single("trash_can", "Kosz na śmieci");
        single("tv", "Telewizor");
        single("washing_machine", "Pralka");
        single("white_tiles", "Białe kafelki");
        single("black_tiles", "Czarne kafelki");
        single("checkered_tiles", "Kafelki w szachownicę");
        single("blue_tiles", "Niebieskie kafelki");
        single("green_tiles", "Zielone kafelki");
        single("terracotta_tiles", "Kafelki z terakoty");
        single("marble_tiles", "Kafelki marmurowe");
        single("hexagon_tiles", "Sześciokątne kafelki");
        single("black_marble_bench", "Ławka z czarnego marmuru");
        single("black_marble_coffee_table", "Stolik kawowy z czarnego marmuru");
        single("black_marble_counter", "Blat z czarnego marmuru");
        single("black_marble_dining_table", "Stół do jadalni z czarnego marmuru");
        single("black_marble_planter", "Donica z czarnego marmuru");
        single("blackstone_bench", "Ławka z czernitu");
        single("blackstone_coffee_table", "Stolik kawowy z czernitu");
        single("blackstone_counter", "Blat z czernitu");
        single("blackstone_dining_table", "Stół do jadalni z czernitu");
        single("blackstone_planter", "Donica z czernitu");
        single("copper_chair", "Miedziane krzesło");
        single("copper_lamp", "Miedziana lampa");
        single("copper_table", "Miedziany stół");
        single("exposed_copper_chair", "Naruszone miedziane krzesło");
        single("exposed_copper_lamp", "Naruszona miedziana lampa");
        single("exposed_copper_table", "Naruszony miedziany stół");
        single("oxidized_copper_chair", "Utlenione miedziane krzesło");
        single("oxidized_copper_lamp", "Utleniona miedziana lampa");
        single("oxidized_copper_table", "Utleniony miedziany stół");
        single("quartz_bench", "Ławka z kwarcu");
        single("quartz_coffee_table", "Stolik kawowy z kwarcu");
        single("quartz_counter", "Blat z kwarcu");
        single("quartz_dining_table", "Stół do jadalni z kwarcu");
        single("quartz_planter", "Donica z kwarcu");
        single("stone_brick_bench", "Ławka z kamiennych cegieł");
        single("stone_brick_coffee_table", "Stolik kawowy z kamiennych cegieł");
        single("stone_brick_counter", "Blat z kamiennych cegieł");
        single("stone_brick_dining_table", "Stół do jadalni z kamiennych cegieł");
        single("stone_brick_planter", "Donica z kamiennych cegieł");
        single("waxed_copper_chair", "Woskowane miedziane krzesło");
        single("waxed_copper_lamp", "Woskowana miedziana lampa");
        single("waxed_copper_table", "Woskowany miedziany stół");
        single("waxed_exposed_copper_chair", "Woskowane naruszone miedziane krzesło");
        single("waxed_exposed_copper_lamp", "Woskowana naruszona miedziana lampa");
        single("waxed_exposed_copper_table", "Woskowany naruszony miedziany stół");
        single("waxed_oxidized_copper_chair", "Woskowane utlenione miedziane krzesło");
        single("waxed_oxidized_copper_lamp", "Woskowana utleniona miedziana lampa");
        single("waxed_oxidized_copper_table", "Woskowany utleniony miedziany stół");
        single("waxed_weathered_copper_chair", "Woskowane zwietrzałe miedziane krzesło");
        single("waxed_weathered_copper_lamp", "Woskowana zwietrzała miedziana lampa");
        single("waxed_weathered_copper_table", "Woskowany zwietrzały miedziany stół");
        single("weathered_copper_chair", "Zwietrzałe miedziane krzesło");
        single("weathered_copper_lamp", "Zwietrzała miedziana lampa");
        single("weathered_copper_table", "Zwietrzały miedziany stół");
        single("white_marble_bench", "Ławka z białego marmuru");
        single("white_marble_coffee_table", "Stolik kawowy z białego marmuru");
        single("white_marble_counter", "Blat z białego marmuru");
        single("white_marble_dining_table", "Stół do jadalni z białego marmuru");
        single("white_marble_planter", "Donica z białego marmuru");

        String adv = "advancements.reikos_furniture.";
        text(adv + "a_fresh_coat.description", "Przemaluj lub zabejcuj mebel");
        text(adv + "a_fresh_coat.title", "Jak nowe!");
        text(adv + "a_matter_of_style.description", "Wytwórz mebel w jednym ze stylów");
        text(adv + "a_matter_of_style.title", "Kwestia stylu");
        text(adv + "bullseye.description", "Zdobądź 50 punktów jedną rzutką");
        text(adv + "bullseye.title", "W dziesiątkę!");
        text(adv + "coffee_break.description", "Wypij napój przygotowany w urządzeniu kuchennym lub barowym");
        text(adv + "coffee_break.title", "Przerwa na kawę");
        text(adv + "copper_age.description", "Zdobądź woskowany miedziany mebel");
        text(adv + "copper_age.title", "Epoka miedzi");
        text(adv + "deck_the_halls.description", "Zapal lampki na choince");
        text(adv + "deck_the_halls.title", "Magia świąt");
        text(adv + "fresh_laundry.description", "Spierz barwnik z jakiegoś przedmiotu w pralce");
        text(adv + "fresh_laundry.title", "Świeże pranie");
        text(adv + "good_boy.description", "Nakarm swojego pupila z miski na karmę");
        text(adv + "good_boy.title", "Kto tu jest grzecznym pieskiem?");
        text(adv + "green_thumb.description", "Wyhoduj dorosłą roślinę w doniczce hodowlanej");
        text(adv + "green_thumb.title", "Ręka do roślin");
        text(adv + "heavy_lifting.description", "Przewieź mebel do przechowywania na wózku transportowym razem z zawartością");
        text(adv + "heavy_lifting.title", "Ciężka robota");
        text(adv + "high_score.description", "Zdobądź co najmniej 9000 punktów na automacie do gier");
        text(adv + "high_score.title", "Rekordzista");
        text(adv + "home_sweet_home.description", "Zdobądź mebel z każdego pomieszczenia");
        text(adv + "home_sweet_home.title", "Domowe pielesze");
        text(adv + "interior_designer.description", "Obróć mebel młotkiem");
        text(adv + "interior_designer.title", "Projektant wnętrz");
        text(adv + "let_there_be_light.description", "Połącz pięć lamp z jednym włącznikiem światła");
        text(adv + "let_there_be_light.title", "Niech stanie się światłość");
        text(adv + "movie_night.description", "Obejrzyj film, siedząc w fotelu rozkładanym");
        text(adv + "movie_night.title", "Wieczór filmowy");
        text(adv + "root.description", "Wytwórz swój pierwszy mebel");
        text(adv + "root.title", "Reiko's Furniture");
        text(adv + "style_icon.description", "Zdobądź mebel w każdym z ośmiu stylów");
        text(adv + "style_icon.title", "Ikona stylu");
        text(adv + "take_a_seat.description", "Usiądź na krześle, sofie lub stołku");
        text(adv + "take_a_seat.title", "Proszę spocząć");
        text(adv + "the_artist.description", "Podpisz obraz");
        text(adv + "the_artist.title", "Artysta");
        text(adv + "tickling_the_ivories.description", "Zagraj dźwięk na pianinie");
        text(adv + "tickling_the_ivories.title", "Brzdąkanie na klawiszach");
        text(adv + "valued_customer.description", "Kup meble od meblarza");
        text(adv + "valued_customer.title", "Stały klient");
        text(adv + "woodworker.description", "Wytwórz warsztat meblarski. Otrzymasz z nim katalog mebli");
        text(adv + "woodworker.title", "Stolarz");
        text(adv + "youve_got_mail.description", "Odbierz przesyłkę w swojej skrzynce pocztowej");
        text(adv + "youve_got_mail.title", "Masz wiadomość");
        text("block.reikos_furniture.present.full", "Coś jest w środku...");

        String catalog = "catalog.reikos_furniture.";
        text(catalog + "add_blueprint", "+ Plan");
        text(catalog + "clear_list", "Wyczyść");
        text(catalog + "craft", "Wytwórz");
        text(catalog + "craft_all", "Wytwórz wszystko");
        text(catalog + "craft_list", "Wytwórz, co się da");
        text(catalog + "extras", "Narzędzia i jedzenie");
        text(catalog + "favorite_add", "Dodaj do ulubionych");
        text(catalog + "favorite_remove", "Usuń z ulubionych");
        text(catalog + "favorites", "★ Ulubione");
        text(catalog + "have", "Masz %s z %s");
        text(catalog + "hint",
                "Wybierz dział po lewej, a potem kliknij mebel, aby zobaczyć, jak się go wytwarza. Przewiń nad recepturą, aby zobaczyć inne rodzaje drewna i kolory.");
        text(catalog + "list_add", "+ Lista");
        text(catalog + "list_add_tip", "Dodaj jedną sztukę do listy zakupów (Shift: cztery)");
        text(catalog + "list_empty",
                "Lista zakupów jest pusta. Wybierz mebel i kliknij + Lista albo trzymaj plan pomieszczenia i kliknij + Plan.");
        text(catalog + "list_remove", "− Lista");
        text(catalog + "list_remove_tip", "Usuń jedną sztukę z listy zakupów (Shift: wszystkie)");
        text(catalog + "made_in", "Miejsce wytwarzania: %s");
        text(catalog + "materials", "Potrzebne materiały");
        text(catalog + "missing", "Nie masz potrzebnych materiałów");
        text(catalog + "more_materials", "…i jeszcze %s");
        text(catalog + "no_favorites", "Nie masz jeszcze ulubionych. Wybierz mebel i kliknij gwiazdkę.");
        text(catalog + "no_recipe", "Nie można wytworzyć");
        text(catalog + "no_results", "Nic nie znaleziono.");
        text(catalog + "pieces", "Meble: %s");
        text(catalog + "search", "Szukaj…");
        text(catalog + "search_results", "Wyszukiwanie: %s");
        text(catalog + "shopping_list", "Lista zakupów");
        text(catalog + "variants", "Wariant %s z %s");
        text(catalog + "workbench", "Warsztat meblarski (deski: %s)");
        text("config.jade.plugin_reikos_furniture.furniture", "Reiko's Furniture");

        String config = "config.reikos_furniture.";
        text(config + "appliance_speed", "Szybkość urządzeń");
        text(config + "display", "Wyświetlanie");
        text(config + "dolly_carries_full_storage", "Wózek przewozi meble z zawartością");
        text(config + "furnish_vanilla_houses", "Umeblowanie domów w zwykłych wioskach");
        text(config + "furnished_house_weight", "Częstość umeblowanych domów");
        text(config + "furniture_store_weight", "Częstość sklepów meblowych");
        text(config + "gameplay", "Rozgrywka");
        text(config + "laundry_cycle_seconds", "Cykl prania (sekundy)");
        text(config + "modded_woods", "Drewno z innych modów");
        text(config + "modded_woods.enabled", "Meble z drewna z innych modów");
        text(config + "modded_woods.styles", "Style dla drewna z innych modów");
        text(config + "placement_preview", "Podgląd stawiania");
        text(config + "preview_opacity", "Nieprzezroczystość podglądu");
        text(config + "safe_owner_only", "Sejfy otwiera tylko właściciel");
        text(config + "village_workshop_weight", "Częstość warsztatów w wioskach");
        text(config + "world", "Świat");
        text("config.waila.plugin_reikos_furniture.furniture", "Reiko's Furniture");

        String container = "container.reikos_furniture.";
        text(container + "easel", "Obraz");
        text(container + "easel.brush", "Pędzel");
        text(container + "easel.fill", "Wypełnienie");
        text(container + "easel.sign", "Podpisz");
        text(container + "easel.signing", "Nadaj mu tytuł. Podpisanego obrazu nie można już zmienić.");
        text(container + "easel.title", "Tytuł");
        text(container + "furniture_workbench", "Warsztat meblarski");
        text(container + "furniture_workbench.cost", "Wymaga desek: %s");
        text(container + "mailbox", "Skrzynka pocztowa: %s");
        text(container + "mailbox.not_yours", "Tylko %s może odczytać pocztę z tej skrzynki. Stąd możesz wysyłać przesyłki.");
        text(container + "mailbox.send", "Wyślij");
        text(container + "mailbox.send_to", "Wyślij do:");
        text(container + "microwave", "Mikrofalówka");
        text(container + "stove", "Kuchenka");
        text("emi.category.reikos_furniture.appliance", "Urządzenia kuchenne");
        text("emi.category.reikos_furniture.carpentry", "Warsztat meblarski");
        text("entity.minecraft.villager.furniture_maker", "Meblarz");
        text("entity.minecraft.villager.reikos_furniture.furniture_maker", "Meblarz");

        String item = "item.reikos_furniture.";
        text(item + "berry_ice_cream", "Lody jagodowe");
        text(item + "berry_muffin", "Muffinka jagodowa");
        text(item + "canvas.by", "autor: %s");
        text(item + "canvas.tooltip", "Umieść je na sztaludze, aby na nim malować");
        text(item + "canvas.unfinished", "Nieukończony obraz");
        text(item + "chocolate_ice_cream", "Lody czekoladowe");
        text(item + "coffee", "Kawa");
        text(item + "croissant", "Croissant");
        text(item + "cupcake", "Babeczka");
        text(item + "espresso", "Espresso");
        text(item + "fruit_smoothie", "Smoothie owocowe");
        text(item + "furniture_catalog", "Katalog mebli");
        text(item + "furniture_catalog.tooltip", "Wszystkie meble według pomieszczeń i stylów");
        text(item + "hammer", "Młotek meblarski");
        text(item + "hammer.tooltip", "Kliknij mebel prawym przyciskiem, aby go obrócić (skradając się: w drugą stronę)");
        text(item + "hot_cocoa", "Gorące kakao");
        text(item + "latte", "Latte");
        text(item + "light_switch.tooltip", "Skradając się, kliknij lampy prawym przyciskiem, aby je połączyć (połączone: %s)");
        text(item + "melon_ice_cream", "Lody arbuzowe");
        text(item + "moving_dolly", "Wózek transportowy");
        text(item + "moving_dolly.carrying", "Przewozi: %s");
        text(item + "moving_dolly.tooltip", "Kliknij prawym przyciskiem mebel do przechowywania, aby przewieźć go razem z zawartością");
        text(item + "popcorn", "Popcorn");
        text(item + "room_blueprint", "Plan pomieszczenia");
        text(item + "room_blueprint.build",
                "Kliknij prawym przyciskiem, aby zbudować (R obraca); skradając się, kliknij prawym przyciskiem w powietrze, aby wyczyścić");
        text(item + "room_blueprint.corner", "Pierwszy narożnik: %s, %s, %s");
        text(item + "room_blueprint.count", "%s× %s");
        text(item + "room_blueprint.empty", "Kliknij prawym przyciskiem dwa narożniki, aby skopiować meble pomiędzy nimi");
        text(item + "room_blueprint.have", "(masz %s)");
        text(item + "room_blueprint.more", "…i jeszcze %s");
        text(item + "room_blueprint.pieces", "Elementy: %s, obszar %s × %s, wysokość %s");
        text(item + "stain", "Bejca: %s");
        text(item + "toast", "Tost");
        text(item + "watering_can", "Konewka");
        text(item + "watering_can.tooltip",
                "Kliknij prawym przyciskiem wodę, zlew lub wannę, aby napełnić konewkę, a potem rośliny, aby je podlać (3×3)");
        text(item + "watering_can.water", "Woda: %s/%s");
        text("itemGroup.reikos_furniture", "Reiko's Furniture");
        text("itemGroup.reikos_furniture.styles", "Reiko's Furniture: style");
        text("key.categories.reikos_furniture", "Reiko's Furniture");
        text("key.reikos_furniture.turn", "Obróć mebel");

        String message = "message.reikos_furniture.";
        text(message + "arcade_score", "Nowy rekord: %s!");
        text(message + "bird_cage_empty", "Przyjdź z papugą na ramieniu, aby ją tu umieścić");
        text(message + "blueprint_blocked", "Nie zmieściło się: %s.");
        text(message + "blueprint_built", "Zbudowano %s z %s elementów.");
        text(message + "blueprint_cleared", "Plan wyczyszczony");
        text(message + "blueprint_copied", "Skopiowano elementy: %s");
        text(message + "blueprint_corner", "Ustawiono pierwszy narożnik: teraz kliknij prawym przyciskiem przeciwległy narożnik");
        text(message + "blueprint_empty", "Na tym obszarze nie ma mebli");
        text(message + "blueprint_missing", "Brakuje: %s");
        text(message + "blueprint_too_big", "Za duży obszar: plan obejmuje do %s bloków w każdym kierunku");
        text(message + "clock_time", "Jest godzina %s");
        text(message + "dart_score", "Twój wynik: %s");
        text(message + "dolly_no_room", "Nie ma tu na to miejsca");
        text(message + "dolly_not_empty", "Najpierw go opróżnij (serwer nie pozwala przewozić mebli z zawartością)");
        text(message + "dolly_not_storage", "Wózek przewozi tylko meble do przechowywania");
        text(message + "dolly_not_yours", "Ten sejf nie należy do ciebie");
        text(message + "hammer_cannot_turn", "Tego mebla nie da się obrócić młotkiem");
        text(message + "hot_tub_empty", "Najpierw napełnij jacuzzi wiadrem wody");
        text(message + "ladder_cannot_slide", "Nie ma tam o co oprzeć drabiny");
        text(message + "lamp_linked", "Połączono lampę z włącznikiem (%s z %s)");
        text(message + "lamp_unlinked", "Odłączono lampę od włącznika (%s z %s)");
        text(message + "laundry_busy", "Zaczekaj, aż cykl się zakończy");
        text(message + "mail_no_mailbox", "%s nie ma skrzynki pocztowej");
        text(message + "mail_nothing", "Włóż to, co chcesz wysłać, do pól pod nazwą odbiorcy");
        text(message + "mail_partly_sent", "Skrzynka pocztowa gracza %s jest pełna: to, co się nie zmieściło, zostało tutaj");
        text(message + "mail_received", "Masz pocztę od gracza %s");
        text(message + "mail_sent", "Wysłano do gracza %s");
        text(message + "mail_unknown_player", "Nie ma gracza o nazwie %s");
        text(message + "projector_no_screen", "Przed obiektywem nie ma ekranu projekcyjnego");
        text(message + "safe_locked", "Ten sejf należy do gracza %s");
        text(message + "switch_full", "Ten włącznik steruje już %s z %s lamp");
        text(message + "turned", "Obrócono mebel o %s°");
        text(message + "watering_can_empty", "Konewka jest pusta");
        text(message + "workout_done", "Trening ukończony: %s na minutę!");
        text(message + "workout_progress", "Trening: %s%%");
        text(message + "workout_rest", "Odpocznij przed następnym treningiem");
        text("recipe.reikos_furniture.appliance_time", "Czas: %s s");
        text("recipe_category.reikos_furniture.appliance", "Urządzenia kuchenne");
        text("recipe_category.reikos_furniture.carpentry", "Warsztat meblarski");
        text("reikos_furniture.configuration.title", "Ustawienia Reiko's Furniture");

        String room = "room.reikos_furniture.";
        text(room + "bar", "Domowy barek");
        text(room + "bathroom", "Łazienka");
        text(room + "bedroom", "Sypialnia");
        text(room + "cafe", "Kawiarnia i piekarnia");
        text(room + "camping", "Biwak i chatka");
        text(room + "decor", "Dekoracje");
        text(room + "dining", "Jadalnia");
        text(room + "gameroom", "Pokój gier");
        text(room + "garage", "Garaż");
        text(room + "greenhouse", "Szklarnia i ogród");
        text(room + "gym", "Siłownia i sport");
        text(room + "holiday", "Święta");
        text(room + "kids", "Pokój dziecięcy");
        text(room + "kitchen", "Kuchnia");
        text(room + "laundry", "Pralnia");
        text(room + "library", "Biblioteka");
        text(room + "livingroom", "Salon");
        text(room + "metal", "Miedź i żelazo");
        text(room + "music", "Pokój muzyczny");
        text(room + "nursery", "Pokój niemowlęcy i hobby");
        text(room + "office", "Gabinet");
        text(room + "outdoor", "Na zewnątrz");
        text(room + "pets", "Kącik dla zwierząt");
        text(room + "spa", "Spa i basen");
        text(room + "stone", "Kamień i beton");
        text(room + "studio", "Pracownia artystyczna");
        text(room + "theater", "Kino domowe");

        String style = "style.reikos_furniture.";
        text(style + "beach", "Styl plażowy");
        text(style + "futuristic", "Styl futurystyczny");
        text(style + "japanese", "Styl japoński");
        text(style + "medieval", "Styl średniowieczny");
        text(style + "modern", "Styl nowoczesny");
        text(style + "royal", "Styl królewski");
        text(style + "rustic", "Styl rustykalny");
        text(style + "victorian", "Styl wiktoriański");

        String sub = "subtitles.reikos_furniture.";
        text(sub + "arcade_blip", "Automat do gier popiskuje");
        text(sub + "basket_swish", "Piłka wpada do kosza");
        text(sub + "blender", "Blender warczy");
        text(sub + "cash_register", "Kasa dzwoni");
        text(sub + "coffee_brewing", "Kawa się parzy");
        text(sub + "doorbell", "Ktoś dzwoni do drzwi");
        text(sub + "dryer_running", "Suszarka szumi");
        text(sub + "globe_spin", "Globus się kręci");
        text(sub + "microwave_ding", "Mikrofalówka pika");
        text(sub + "oven_ding", "Minutnik piekarnika dzwoni");
        text(sub + "popcorn_popping", "Popcorn strzela");
        text(sub + "pottery_wheel", "Koło garncarskie się kręci");
        text(sub + "projector", "Projektor szumi");
        text(sub + "punch_thud", "Worek bokserski dudni");
        text(sub + "sewing_machine", "Maszyna do szycia terkocze");
        text(sub + "sliding_door", "Drzwi przesuwne suną");
        text(sub + "steam_hiss", "Para w saunie syczy");
        text(sub + "toaster_pop", "Tost wyskakuje");
        text(sub + "toilet_flush", "Spłuczka szumi");
        text(sub + "toolbox_latch", "Zatrzask skrzynki klika");
        text(sub + "treadmill", "Bieżnia buczy");
        text(sub + "tv_static", "Telewizor trzeszczy");
        text(sub + "washer_running", "Pralka pracuje");
        text(sub + "workbench_saw", "Piła tnie");

        String tooltip = "tooltip.reikos_furniture.";
        text(tooltip + "done_in", "Gotowe za %s s");
        text(tooltip + "fish", "Ryby: %s z %s");
        text(tooltip + "growth", "Wzrost: %s z %s");
        text(tooltip + "lamps", "Połączone lampy: %s");
        text(tooltip + "mail", "Poczta do odebrania: %s");
        text(tooltip + "owner", "Właściciel: %s");
        text(tooltip + "painting", "„%s”, autor: %s");
        text(tooltip + "progress", "Postęp: %s%%");
        text(adv + "fresh_from_the_oven.title", "Prosto z pieca");
        text(adv + "fresh_from_the_oven.description", "Upiecz coś w piekarniku");
        text(adv + "spa_day.title", "Dzień w spa");
        text(adv + "spa_day.description", "Zrelaksuj się w bulgoczącym jacuzzi");
        text(adv + "happy_camper.title", "Uroki biwakowania");
        text(adv + "happy_camper.description", "Prześpij się w namiocie");
        text(adv + "no_pain_no_gain.title", "Bez pracy nie ma kołaczy");
        text(adv + "no_pain_no_gain.description", "Ukończ trening na sprzęcie do ćwiczeń");
        text(adv + "master_plan.title", "Plan doskonały");
        text(adv + "master_plan.description", "Zbuduj pokój według planu pomieszczenia");

        painting("big_wave", "Wielka fala");
        painting("cat", "Kot");
        painting("city_lights", "Światła miasta");
        painting("fruit_bowl", "Misa z owocami");
        painting("lighthouse", "Latarnia morska");
        painting("meadow", "Łąka");
        painting("mountains", "Góry");
        painting("night_hills", "Nocne wzgórza");
        painting("sailboat", "Żaglówka");
        painting("shapes", "Kształty");
        painting("still_life", "Martwa natura");
        painting("sunset", "Zachód słońca");
        single("control_panel", "Panel sterowania");
        single("lamp_timer", "Wyłącznik czasowy lamp");
        single("motion_sensor", "Czujnik ruchu");
        text("item.reikos_furniture.control_panel.tooltip",
                "Skradając się, kliknij prawym przyciskiem lampy, telewizory, projektory, zasłony, żaluzje i włączniki, aby je połączyć (połączone: %s)");
        text("item.reikos_furniture.lamp_timer.tooltip",
                "Skradając się, kliknij prawym przyciskiem lampy, zasłony i żaluzje, aby je połączyć (połączone: %s)");
        text("item.reikos_furniture.motion_sensor.tooltip",
                "Skradając się, kliknij lampy prawym przyciskiem, aby je połączyć (połączone: %s)");
        text("message.reikos_furniture.device_linked", "Połączono (%s z %s)");
        text("message.reikos_furniture.device_unlinked", "Odłączono (%s z %s)");
        text("message.reikos_furniture.device_full", "Steruje już urządzeniami: %s z %s");
        text("message.reikos_furniture.devices_too_far", "Pominięto połączone urządzenia: %s (dalej niż %s bloków)");
        text("message.reikos_furniture.panel_empty", "Z tym panelem nic jeszcze nie połączono");
        text("message.reikos_furniture.sensor_range", "Zasięg czujnika ruchu: %s bloków");
        text("smarthome.reikos_furniture.lights", "Światła (%s)");
        text("smarthome.reikos_furniture.screens", "Telewizor i projektor (%s)");
        text("smarthome.reikos_furniture.coverings", "Zasłony i żaluzje (%s)");
        text("smarthome.reikos_furniture.on", "Włącz");
        text("smarthome.reikos_furniture.off", "Wyłącz");
        text("smarthome.reikos_furniture.open", "Otwórz");
        text("smarthome.reikos_furniture.close", "Zamknij");
        text("smarthome.reikos_furniture.scenes", "Sceny");
        text("smarthome.reikos_furniture.movie_night", "Wieczór filmowy");
        text("smarthome.reikos_furniture.good_morning", "Dzień dobry");
        text("smarthome.reikos_furniture.good_night", "Dobranoc");
        text("smarthome.reikos_furniture.all_off", "Wszystko wył.");
        text("smarthome.reikos_furniture.on_at", "Światła włączają się o %s");
        text("smarthome.reikos_furniture.off_at", "Światła wyłączają się o %s");
        text("smarthome.reikos_furniture.timer_hint",
                "Połączone zasłony i żaluzje zamykają się, gdy światła się włączają, i otwierają, gdy się wyłączają.");
        text("tooltip.reikos_furniture.devices", "Połączone urządzenia: %s");
        text("tooltip.reikos_furniture.timer", "Włączone od %s do %s");
        text("tooltip.reikos_furniture.sensor_range", "Zasięg: %s bloków");
        noun("neon_sign", "Neon", M);
        noun("doormat", "Wycieraczka", F);
        noun("shop_sign", "Szyld", M);
        single("house_number_plate", "Tabliczka z numerem domu");
        text("config.reikos_furniture.villagers_use_furniture", "Osadnicy korzystają z mebli");
        noun("swing", "Huśtawka", F);
        noun("slide", "Zjeżdżalnia", F);
        noun("trampoline", "Trampolina", F);
        noun("sandbox", "Piaskownica", F);
        noun("seesaw", "Huśtawka wagowa", F);
        noun("picnic_table", "Stół piknikowy", M);
        noun("garden_gnome", "Krasnal ogrodowy", M);
        single("garden_fountain", "Fontanna ogrodowa");
        single("bird_bath", "Poidełko dla ptaków");
        text("room.reikos_furniture.playground", "Plac zabaw i ogród");
        text("subtitles.reikos_furniture.slide", "Ktoś zjeżdża ze zjeżdżalni");
        noun("feeding_trough", "Koryto", N);
        noun("saddle_rack", "Stojak na siodło", M);
        nounPlural("stable_door", "Drzwi do stajni", N);
        noun("nesting_box", "Gniazdo dla kur", N);
        single("water_trough", "Poidło");
        single("straw_bale", "Bela słomy");
        single("butter_churn", "Maselnica");
        single("milk_can", "Bańka na mleko");
        text("room.reikos_furniture.farm", "Farma i stajnia");
        text("subtitles.reikos_furniture.churn", "Maselnica stuka");
        text("item.reikos_furniture.butter", "Masło");
        noun("potion_shelf", "Półka na mikstury", F);
        noun("specimen_jar", "Słoik na okazy", M);
        single("alembic", "Alembik");
        single("lab_bench", "Stół laboratoryjny");
        single("telescope", "Teleskop");
        single("star_chart", "Mapa nieba");
        single("moon_calendar", "Kalendarz księżycowy");
        single("plasma_lamp", "Lampa plazmowa");
        single("microscope", "Mikroskop");
        text("room.reikos_furniture.lab", "Laboratorium i obserwatorium");
        text("message.reikos_furniture.moon_phase", "Księżyc dziś w nocy: %s");
        text("message.reikos_furniture.moon_phase.0", "Pełnia");
        text("message.reikos_furniture.moon_phase.1", "Ubywający garbaty");
        text("message.reikos_furniture.moon_phase.2", "Ostatnia kwadra");
        text("message.reikos_furniture.moon_phase.3", "Ubywający sierp");
        text("message.reikos_furniture.moon_phase.4", "Nów");
        text("message.reikos_furniture.moon_phase.5", "Przybywający sierp");
        text("message.reikos_furniture.moon_phase.6", "Pierwsza kwadra");
        text("message.reikos_furniture.moon_phase.7", "Przybywający garbaty");
        text("advancements.reikos_furniture.smart_home.title", "Inteligentny dom");
        text("advancements.reikos_furniture.smart_home.description",
                "Uruchom na panelu sterowania scenę, która przełącza dziesięć rzeczy naraz");
        text("advancements.reikos_furniture.bright_lights.title", "Jasne światła");
        text("advancements.reikos_furniture.bright_lights.description", "Napisz coś na neonie");
        text("advancements.reikos_furniture.make_yourself_at_home.title", "Czuj się jak u siebie");
        text("advancements.reikos_furniture.make_yourself_at_home.description", "Zobacz, jak osadnik siada na twoich meblach");
        text("advancements.reikos_furniture.weee.title", "Juhuuu!");
        text("advancements.reikos_furniture.weee.description", "Zjedź ze zjeżdżalni");
        text("advancements.reikos_furniture.boing.title", "Boing!");
        text("advancements.reikos_furniture.boing.description", "Wyląduj na trampolinie z wysokości ośmiu bloków i odbij się");
        text("advancements.reikos_furniture.farm_fresh.title", "Prosto z farmy");
        text("advancements.reikos_furniture.farm_fresh.description", "Wyjmij jajka z gniazda dla kur");
        text("advancements.reikos_furniture.feeding_time.title", "Pora karmienia");
        text("advancements.reikos_furniture.feeding_time.description", "Zobacz, jak zwierzęta zakochują się przy korycie");
        text("advancements.reikos_furniture.stargazer.title", "Obserwator gwiazd");
        text("advancements.reikos_furniture.stargazer.description", "Popatrz na nocne niebo przez teleskop");
        text("advancements.reikos_furniture.mad_scientist.title", "Szalony naukowiec");
        text("advancements.reikos_furniture.mad_scientist.description", "Uwarz miksturę w alembiku");
        noun("elevator", "Winda", F);
        text("subtitles.reikos_furniture.elevator", "Winda dzwoni");
        text("config.reikos_furniture.pets_use_furniture", "Zwierzęta korzystają z mebli");
        noun("hive_box", "Ul", M);
        noun("flower_cart", "Wózek z kwiatami", M);
        noun("honey_shelf", "Półka na miód", F);
        single("honey_extractor", "Miodarka");
        single("candle_maker", "Maszyna do świec");
        single("candelabra", "Kandelabr");
        single("bee_smoker", "Podkurzacz");
        text("room.reikos_furniture.apiary", "Pasieka i sklep ze świecami");
        text("subtitles.reikos_furniture.extractor", "Miodarka szumi");
        noun("school_desk", "Ławka szkolna", F);
        noun("teachers_desk", "Biurko nauczyciela", N);
        noun("cubby_shelf", "Regał z koszykami", M);
        single("blackboard", "Tablica");
        single("whiteboard", "Biała tablica");
        single("abacus", "Liczydło");
        single("school_bell", "Dzwonek szkolny");
        single("pencil_cup", "Kubek na ołówki");
        single("abc_poster", "Plakat z alfabetem");
        text("room.reikos_furniture.school", "Klasa i szkoła");
        text("subtitles.reikos_furniture.school_bell", "Dzwoni dzwonek szkolny");
        noun("medical_bed", "Łóżko szpitalne", N);
        noun("privacy_screen", "Parawan", M);
        single("first_aid_cabinet", "Apteczka ścienna");
        single("xray_lightbox", "Negatoskop");
        single("iv_stand", "Stojak na kroplówkę");
        single("wheelchair", "Wózek inwalidzki");
        single("eye_chart", "Tablica do badania wzroku");
        single("doctors_scale", "Waga lekarska");
        text("room.reikos_furniture.clinic", "Przychodnia");
        noun("ships_wheel", "Ster", M);
        noun("captains_chair", "Fotel kapitański", M);
        single("treasure_chest", "Skrzynia skarbów");
        single("porthole", "Bulaj");
        single("ship_lantern", "Latarnia okrętowa");
        single("anchor", "Kotwica");
        single("lifebuoy", "Koło ratunkowe");
        single("rope_coil", "Zwój liny");
        single("ship_in_a_bottle", "Statek w butelce");
        single("sea_chart", "Mapa morska");
        text("room.reikos_furniture.harbor", "Kajuta i port");
        text("subtitles.reikos_furniture.ships_wheel", "Obraca się ster");
        text("catalog.reikos_furniture.handbook", "Jak to działa");
        text("catalog.reikos_furniture.handbook_hint", "Wybierz temat, aby przeczytać, jak to działa.");
        text("catalog.reikos_furniture.handbook_back", "‹ Wszystkie tematy");
        text("catalog.reikos_furniture.handbook.sitting.title", "Siedzenie i łóżka");
        text("catalog.reikos_furniture.handbook.sitting.text",
                "Z pustą ręką kliknij siedzisko prawym przyciskiem, aby usiąść, a skradaj się, aby wstać. Na każdym "
                + "siedzisku mieści się jeden gracz. Łóżka, łóżka piętrowe, namioty, śpiwory i hamaki działają jak "
                + "zwykłe łóżka: możesz w nich przespać noc i ustawić punkt odradzania. Sofy zwrócone w tę samą stronę "
                + "łączą się w jedną długą sofę, a stoły z tego samego drewna w jeden duży stół.");
        text("catalog.reikos_furniture.handbook.placing.title", "Stawianie mebli");
        text("catalog.reikos_furniture.handbook.placing.text",
                "Gdy trzymasz mebel, przezroczysty podgląd pokazuje, gdzie stanie i w którą stronę będzie zwrócony, "
                + "a tam, gdzie się nie mieści, robi się czerwony. Naciśnij R, aby przed postawieniem obrócić go o "
                + "ćwierć obrotu (skradając się: w drugą stronę). Meble na ścianach dopasowują się do ściany. "
                + "Większość mebli można stawiać pod wodą.");
        text("catalog.reikos_furniture.handbook.hammer.title", "Młotek meblarski");
        text("catalog.reikos_furniture.handbook.hammer.text",
                "Trzymając młotek meblarski, kliknij prawym przyciskiem postawiony mebel, aby obrócić go zgodnie z "
                + "ruchem wskazówek zegara; skradając się, obrócisz go w drugą stronę. Meble wysokie na dwa bloki "
                + "obracają się w całości. Łóżka, drzwi i meble, które po obróceniu by się nie zmieściły, zostają bez "
                + "zmian.");
        text("catalog.reikos_furniture.handbook.dolly.title", "Wózek transportowy");
        text("catalog.reikos_furniture.handbook.dolly.text",
                "Trzymając wózek transportowy, kliknij prawym przyciskiem mebel do przechowywania, aby podnieść go z "
                + "całą zawartością, a potem kliknij prawym przyciskiem tam, gdzie ma stanąć. Zostanie postawiony "
                + "przodem do ciebie, razem z zawartością. Sejf lub skrzynię skarbów może przewieźć tylko ich "
                + "właściciel.");
        text("catalog.reikos_furniture.handbook.repaint.title", "Malowanie i bejca");
        text("catalog.reikos_furniture.handbook.repaint.text",
                "Skradając się, kliknij prawym przyciskiem postawiony mebel: deskami z innego drewna, aby wykonać go "
                + "na nowo z tego drewna, barwnikiem lub wełną, aby zmienić kolor jego tkaniny, albo materiałem danego "
                + "stylu, aby nadać mu ten styl. Mebel zachowuje swoje ustawienie i zawartość. Aby zabejcować "
                + "drewniany mebel, kliknij go prawym przyciskiem barwnikiem, skradając się; gąbka usuwa bejcę.");
        text("catalog.reikos_furniture.handbook.workbench.title", "Warsztat meblarski");
        text("catalog.reikos_furniture.handbook.workbench.text",
                "Warsztat meblarski działa jak przecinarka: włóż deski z dowolnego drewna do lewego pola, kliknij "
                + "mebel i go wyjmij (Shift + kliknięcie: tyle, na ile starczy desek). Wytwarza z tego drewna każdy "
                + "mebel wykonany w całości z drewna. Meble wymagające innych materiałów wytwarza się na stole "
                + "rzemieślniczym.");
        text("catalog.reikos_furniture.handbook.catalog.title", "Ten katalog");
        text("catalog.reikos_furniture.handbook.catalog.text",
                "Wybierz dział po lewej i kliknij mebel, aby zobaczyć jego recepturę; przewiń nad nim, aby zobaczyć "
                + "inne rodzaje drewna i kolory. „Wytwórz” robi go z tego, co masz w ekwipunku (Shift: tyle, ile się "
                + "da). Szukaj według nazwy, pomieszczenia lub stylu, oznaczaj ulubione gwiazdką i dodawaj meble do "
                + "listy zakupów, aby zobaczyć wszystkie potrzebne materiały.");
        text("catalog.reikos_furniture.handbook.blueprints.title", "Plany pomieszczeń");
        text("catalog.reikos_furniture.handbook.blueprints.text",
                "Trzymając plan pomieszczenia, kliknij prawym przyciskiem dwa przeciwległe narożniki pokoju, aby "
                + "skopiować jego meble, a potem kliknij prawym przyciskiem miejsce, w którym ma stanąć kopia: "
                + "najpierw pojawi się podgląd, a R go obraca. W trybie przetrwania plan używa mebli z twojego "
                + "ekwipunku i mówi ci, czego brakuje. Skradając się, kliknij prawym przyciskiem w powietrze, aby "
                + "wyczyścić plan.");
        text("catalog.reikos_furniture.handbook.light_switches.title", "Włączniki światła");
        text("catalog.reikos_furniture.handbook.light_switches.text",
                "Trzymając włącznik światła, skradaj się i klikaj lampy prawym przyciskiem, aby je połączyć (do 32 "
                + "lamp w promieniu 32 bloków), a potem umieść włącznik na ścianie. Kliknij go prawym przyciskiem, aby "
                + "wyłączyć wszystkie jego lampy albo je włączyć, jeśli wszystkie są wyłączone. Połączyć można każdą "
                + "lampę z tego modu.");
        text("catalog.reikos_furniture.handbook.smart_home.title", "Inteligentny dom");
        text("catalog.reikos_furniture.handbook.smart_home.text",
                "Lampy, telewizor, projektor oraz zasłony, żaluzje lub okiennice łączysz z panelem sterowania, "
                + "wyłącznikiem czasowym lamp lub czujnikiem ruchu tak samo jak z włącznikiem światła. Panel "
                + "sterowania obsługuje je wszystkie z jednego ekranu, ze scenami takimi jak „Wieczór filmowy” i "
                + "„Dobranoc”. Wyłącznik czasowy kieruje się porą dnia, a czujnik ruchu włącza lampy, gdy ktoś jest w "
                + "pobliżu.");
        text("catalog.reikos_furniture.handbook.signs.title", "Szyldy i tablice");
        text("catalog.reikos_furniture.handbook.signs.text",
                "Kliknij prawym przyciskiem neon, wycieraczkę, tabliczkę z numerem domu, szyld, tablicę lub białą "
                + "tablicę, aby coś na nim napisać. Neony w jednym kolorze i tablice jednego rodzaju ustawione obok "
                + "siebie na ścianie łączą się w jeden długi napis, którego tekst biegnie przez cały rząd. Skradając "
                + "się, kliknij neon prawym przyciskiem lub użyj redstone, aby go włączyć lub wyłączyć.");
        text("catalog.reikos_furniture.handbook.appliances.title", "Urządzenia");
        text("catalog.reikos_furniture.handbook.appliances.text",
                "Kuchenka i mikrofalówka gotują jedzenie jak wędzarka. Urządzenia do jedzenia i napojów, od ekspresu "
                + "do kawy po maszynę do świec, zaczynają pracę, gdy tylko to, co do nich włożysz, tworzy recepturę: "
                + "kliknij je prawym przyciskiem, trzymając po kolei każdy składnik, a gotowy wynik sam wyskoczy. "
                + "Strona każdej pozycji w tym katalogu pokazuje, z czego powstaje.");
        text("catalog.reikos_furniture.handbook.villagers.title", "Osadnicy");
        text("catalog.reikos_furniture.handbook.villagers.text",
                "Gdy mają czas, osadnicy podchodzą do pobliskich krzeseł, ławek oraz sof i siadają na chwilę: przy "
                + "stole w porze spotkań, a wieczorem przed włączonym telewizorem. Wstają, gdy gracz chce zająć ich "
                + "miejsce. Meblarz pracuje przy warsztacie meblarskim i handluje meblami.");
        text("catalog.reikos_furniture.handbook.pets.title", "Zwierzaki");
        text("catalog.reikos_furniture.handbook.pets.text",
                "Oswojone koty i psy drzemią na pobliskich legowiskach dla zwierzaków, a także na sofach i łóżkach "
                + "(ustawienie serwera może ograniczyć je do legowisk). Trzymają się blisko właściciela, gdy ten jest "
                + "obecny, i nigdy nie zajmują miejsca, na którym ktoś siedzi. Ranne zwierzaki jedzą z miski na karmę "
                + "wypełnionej mięsem lub rybą i wracają do zdrowia.");
        text("catalog.reikos_furniture.handbook.mail.title", "Poczta");
        text("catalog.reikos_furniture.handbook.mail.text",
                "Skrzynka pocztowa należy do tego, kto ją postawi. Każdy może wysłać z niej do dziewięciu "
                + "przedmiotów jej właścicielowi albo innemu graczowi, który też ma skrzynkę pocztową. Poczta czeka, "
                + "gdy odbiorcy nie ma, widać ją w każdej z jego skrzynek, a czerwona chorągiewka podnosi się, gdy "
                + "jest poczta.");
        text("catalog.reikos_furniture.handbook.elevator.title", "Windy");
        text("catalog.reikos_furniture.handbook.elevator.text",
                "Ustaw bloki windy jeden nad drugim, z dwoma wolnymi blokami nad każdym. Skocz na windę, aby wjechać "
                + "na następną powyżej, a skradaj się, aby zjechać na następną poniżej, do 32 bloków dalej. Windy w "
                + "dowolnych kolorach współpracują ze sobą.");
        text("catalog.reikos_furniture.handbook.playground.title", "Plac zabaw");
        text("catalog.reikos_furniture.handbook.playground.text",
                "Usiądź na huśtawce, a będzie się bujać coraz wyżej. Wejdź po drabince zjeżdżalni i stań na ślizgu, "
                + "aby zjechać (skradaj się, aby zostać na miejscu). Trampoliny wybijają cię za każdym razem trochę "
                + "wyżej, a lądowanie na nich nigdy nie boli; skradaj się, aby się zatrzymać. Na huśtawce wagowej mogą "
                + "bujać się dwie osoby, a kliknięcie prawym przyciskiem buduje w piaskownicy zamek z piasku.");
        text("catalog.reikos_furniture.handbook.farm.title", "Farma i stajnia");
        text("catalog.reikos_furniture.handbook.farm.text",
                "Napełnij koryto tym, co jedzą zwierzęta: ranne zwierzęta dookoła wracają do zdrowia, a dorosłe z "
                + "partnerem w pobliżu rozmnażają się jak po nakarmieniu. Kury znoszą jajka do gniazd dla kur. "
                + "Skradając się, kliknij prawym przyciskiem drzwi do stajni, aby otworzyć tylko ich górną połowę. "
                + "Bańka na mleko mieści cztery wiadra mleka.");
        text("catalog.reikos_furniture.handbook.lab.title", "Lab i obserwatorium");
        text("catalog.reikos_furniture.handbook.lab.text",
                "Alembik to w gruncie rzeczy statyw alchemiczny: można w nim uwarzyć każdą miksturę, a napełniać go "
                + "mogą leje. Kliknij teleskop prawym przyciskiem, aby przez niego spojrzeć; nocą pod gołym niebem "
                + "pokaże ci fazę księżyca. Kalendarz księżycowy zmienia się razem z księżycem.");
        text("catalog.reikos_furniture.handbook.apiary.title", "Pasieka");
        text("catalog.reikos_furniture.handbook.apiary.text",
                "Ule działają jak zwykłe ule: mieszkają w nich pszczoły, wypełniają się miodem, a nożycami lub "
                + "butelką go zbierzesz. Miodarka wytwarza butelkę miodu z dwóch plastrów miodu i szklanej butelki, a "
                + "maszyna do świec robi świece z plastra miodu i nici (dodaj barwnik, aby były kolorowe).");
        text("catalog.reikos_furniture.handbook.classroom.title", "Klasa");
        text("catalog.reikos_furniture.handbook.classroom.text",
                "Na tablicy lub białej tablicy możesz napisać trzy linijki; tablice obok siebie tworzą jedną dużą "
                + "tablicę. Ławka szkolna to krzesło i biurko w jednym. Dzwonek szkolny dzwoni, gdy go klikniesz albo "
                + "podasz mu impuls redstone, a koraliki liczydła przesuwają się, gdy je klikniesz.");
        text("catalog.reikos_furniture.handbook.clinic.title", "Przychodnia");
        text("catalog.reikos_furniture.handbook.clinic.text",
                "Usiądź na łóżku szpitalnym, gdy brakuje ci zdrowia, a otrzymasz Regenerację, dopóki nie "
                + "wyzdrowiejesz. Osadnicy zostawiają łóżka pacjentom. Negatoskop jest lampą, a parawany i stojaki na "
                + "kroplówkę mają dwa bloki wysokości.");
        text("catalog.reikos_furniture.handbook.harbor.title", "Kajuta");
        text("catalog.reikos_furniture.handbook.harbor.text",
                "Kliknij ster prawym przyciskiem, aby nim zakręcić. Skrzynia skarbów to sejf: otworzyć lub zniszczyć "
                + "ją może tylko gracz, który ją postawił. Kliknij bulaj, aby go otworzyć, a latarnię okrętową włączaj "
                + "jak każdą lampę.");
        text("advancements.reikos_furniture.going_up.title", "W górę!");
        text("advancements.reikos_furniture.going_up.description", "Przejedź się windą");
        text("advancements.reikos_furniture.cat_nap.title", "Drzemka");
        text("advancements.reikos_furniture.cat_nap.description", "Zobacz, jak twój zwierzak drzemie na meblach");
        text("advancements.reikos_furniture.busy_bee.title", "Pracowita pszczółka");
        text("advancements.reikos_furniture.busy_bee.description", "Zbierz miód z pełnego ula");
        text("advancements.reikos_furniture.teachers_pet.title", "Pupil nauczyciela");
        text("advancements.reikos_furniture.teachers_pet.description", "Napisz coś na tablicy lub białej tablicy");
        text("advancements.reikos_furniture.doctors_orders.title", "Zalecenia lekarza");
        text("advancements.reikos_furniture.doctors_orders.description", "Wyzdrowiej na łóżku szpitalnym");
        text("advancements.reikos_furniture.ahoy.title", "Ahoj!");
        text("advancements.reikos_furniture.ahoy.description", "Zakręć sterem");
    }

    private void painting(String id, String title) {
        text("painting.reikos_furniture." + id + ".title", title);
        text("painting.reikos_furniture." + id + ".author", "Reiko's Furniture");
    }

    @Override
    public String locale() {
        return "pl_pl";
    }

    @Override
    protected List<String> prepositions() {
        return List.of("z ");
    }

    @Override
    protected String[][] woods() {
        return WOODS;
    }

    @Override
    protected String[][] colors() {
        return COLORS;
    }

    @Override
    protected Map<Style, String[]> styles() {
        return STYLES;
    }
}
