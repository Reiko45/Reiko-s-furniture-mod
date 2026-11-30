package com.reiko45.furniture.datagen.lang;

import static com.reiko45.furniture.datagen.lang.Grammar.Gender.F;
import static com.reiko45.furniture.datagen.lang.Grammar.Gender.M;

import com.reiko45.furniture.core.Style;
import java.util.EnumMap;
import java.util.Map;

/** Spanish (Spain). */
public class Spanish extends RomanceGrammar {
    private static final String[] WOODS_M = {"de roble", "de abeto", "de abedul", "de jungla", "de acacia", "de roble oscuro",
            "de mangle", "de cerezo", "de bambú", "carmesí", "distorsionado"};
    private static final String[] WOODS_F = {"de roble", "de abeto", "de abedul", "de jungla", "de acacia", "de roble oscuro",
            "de mangle", "de cerezo", "de bambú", "carmesí", "distorsionada"};
    private static final String[] COLORS_M = {"blanco", "naranja", "magenta", "azul claro", "amarillo", "verde lima", "rosa",
            "gris", "gris claro", "cian", "morado", "azul", "marrón", "verde", "rojo", "negro"};
    private static final String[] COLORS_F = {"blanca", "naranja", "magenta", "azul claro", "amarilla", "verde lima", "rosa",
            "gris", "gris claro", "cian", "morada", "azul", "marrón", "verde", "roja", "negra"};
    private static final Map<Style, String[]> STYLES = new EnumMap<>(Map.of(
            Style.RUSTIC, new String[] {"rústico", "rústica"},
            Style.MODERN, new String[] {"moderno", "moderna"},
            Style.ROYAL, new String[] {"regio", "regia"},
            Style.JAPANESE, new String[] {"japonés", "japonesa"},
            Style.MEDIEVAL, new String[] {"medieval", "medieval"},
            Style.VICTORIAN, new String[] {"victoriano", "victoriana"},
            Style.FUTURISTIC, new String[] {"futurista", "futurista"},
            Style.BEACH, new String[] {"playero", "playera"}));

    public Spanish() {
        // Wooden pieces.
        noun("bar_counter", "Barra", F);
        noun("baseboard", "Rodapié", M);
        noun("bed", "Cama", F);
        noun("bench", "Banco", M);
        noun("book_stand", "Atril", M);
        noun("bookshelf", "Estantería", F);
        noun("bunk_bed", "Litera", F);
        noun("cat_tree", "Rascador para gatos", M);
        noun("changing_table", "Cambiador", M);
        noun("coffee_table", "Mesa de centro", F);
        noun("counter", "Encimera", F);
        noun("crib", "Cuna", F);
        noun("crown_molding", "Moldura de techo", F);
        noun("cutting_board", "Tabla de cortar", F);
        noun("desk", "Escritorio", M);
        noun("dining_chair", "Silla de comedor", F);
        noun("dining_table", "Mesa de comedor", F);
        noun("dresser", "Cómoda", F);
        noun("filing_cabinet", "Archivador", M);
        noun("floor_lamp", "Lámpara de pie", F);
        noun("french_door", "Puerta francesa", F);
        noun("garden_bench", "Banco de jardín", M);
        noun("glass_cupboard", "Vitrina", F);
        noun("glass_upper_cabinet", "Armario alto acristalado", M);
        noun("globe", "Globo terráqueo", M);
        noun("kids_chair", "Silla infantil", F);
        noun("kids_table", "Mesa infantil", F);
        noun("kitchen_island", "Isla de cocina", F);
        noun("laundry_basket", "Cesto de la ropa", M);
        noun("library_ladder", "Escalera de biblioteca", F);
        noun("mirror", "Espejo", M);
        noun("nightstand", "Mesita de noche", F);
        noun("parquet", "Parqué", M);
        noun("parquet_slab", "Losa de parqué", F);
        noun("patio_chair", "Silla de jardín", F);
        noun("patio_table", "Mesa de jardín", F);
        noun("pegboard", "Panel perforado", M);
        noun("piano", "Piano", M);
        noun("piano_bench", "Banqueta de piano", F);
        noun("picture_frame", "Marco de fotos", M);
        noun("planter_box", "Jardinera", F);
        noun("pool_table", "Mesa de billar", F);
        noun("record_player", "Tocadiscos", M);
        noun("rocking_horse", "Caballito de balancín", M);
        noun("shutters", "Contraventana", F);
        noun("sideboard", "Aparador", M);
        noun("sink", "Fregadero", M);
        noun("sliding_door", "Puerta corredera", F);
        noun("table_lamp", "Lámpara de mesa", F);
        noun("tall_bookcase", "Librería alta", F);
        noun("toy_chest", "Baúl de juguetes", M);
        noun("tv_stand", "Mueble de televisión", M);
        noun("upper_cabinet", "Armario alto", M);
        noun("vanity", "Tocador", M);
        noun("wall_clock", "Reloj de pared", M);
        noun("wall_lamp", "Aplique", M);
        noun("wall_shelf", "Estante de pared", M);
        noun("wardrobe", "Armario", M);
        noun("window", "Ventana", F);
        noun("wine_rack", "Botellero", M);
        noun("workshop_bench", "Banco de trabajo", M);
        noun("writing_desk", "Secreter", M);
        noun("plant_stand", "Soporte para plantas", M);
        noun("window_flower_box", "Jardinera de ventana", F);
        noun("garden_shed_cabinet", "Armario de jardín", M);
        // Colored pieces.
        noun("growing_pot", "Maceta de cultivo", F);
        noun("hanging_planter", "Maceta colgante", F);
        noun("speaker", "Altavoz", M);
        noun("recliner", "Sillón reclinable", M);
        noun("easel", "Caballete", M);
        noun("vase", "Jarrón", M);
        noun("floor_cushion", "Cojín de suelo", M);
        noun("paint_pots", "Pintura", F);
        noun("present", "Regalo", M);
        noun("stocking", "Calcetín navideño", M);
        noun("concrete_table", "Mesa de hormigón", F);
        noun("concrete_bench", "Banco de hormigón", M);
        noun("concrete_counter", "Encimera de hormigón", F);
        noun("concrete_planter", "Jardinera de hormigón", F);
        noun("mailbox", "Buzón", M);
        noun("cake_display_case", "Vitrina de pasteles", F);
        noun("bakery_shelf", "Estante de panadería", M);
        noun("booth_seat", "Banco tapizado", M);
        noun("bistro_table", "Mesa de bistró", F);
        noun("bistro_chair", "Silla de bistró", F);
        noun("stand_mixer", "Batidora de pie", F);
        noun("sauna_bench", "Banco de sauna", M);
        noun("massage_table", "Camilla de masaje", F);
        noun("sun_lounger", "Tumbona", F);
        noun("parasol", "Sombrilla", F);
        noun("pool_float", "Flotador", M);
        noun("tent", "Tienda de campaña", F);
        noun("sleeping_bag", "Saco de dormir", M);
        noun("hammock", "Hamaca", F);
        noun("camp_chair", "Silla de camping", F);
        noun("log_bench", "Banco de tronco", M);
        noun("rocking_chair", "Mecedora", F);
        noun("cooler", "Nevera portátil", F);
        noun("lantern_post", "Poste de farol", M);
        noun("firewood_rack", "Leñero", M);
        noun("punching_bag", "Saco de boxeo", M);
        noun("yoga_mat", "Esterilla de yoga", F);
        noun("sports_locker", "Taquilla", F);
        noun("trophy_shelf", "Estante de trofeos", M);
        noun("armchair", "Sillón", M);
        noun("baby_mobile", "Móvil de cuna", M);
        noun("bar_stool", "Taburete de bar", M);
        noun("blinds", "Persiana", F);
        noun("curtains", "Cortina", F);
        noun("feeding_bowl", "Comedero", M);
        noun("gaming_chair", "Silla gaming", F);
        noun("office_chair", "Silla de oficina", F);
        noun("oil_drum", "Bidón de aceite", M);
        noun("pendant_lamp", "Lámpara colgante", F);
        noun("pet_bed", "Cama para mascotas", F);
        noun("rug", "Alfombra", F);
        noun("sofa", "Sofá", M);
        noun("toolbox", "Caja de herramientas", F);
        noun("towel_rack", "Toallero", M);
        noun("wallpaper", "Papel pintado", M);

        single("light_switch", "Interruptor de luz");
        // Stone, copper and wrought-iron furniture.
        String[][] stones = {{"white_marble", "de mármol blanco"}, {"black_marble", "de mármol negro"}, {"quartz", "de cuarzo"},
                {"blackstone", "de piedra negra"}, {"stone_brick", "de ladrillos de piedra"}};
        String[][] stonePieces = {{"dining_table", "Mesa de comedor"}, {"bench", "Banco"}, {"coffee_table", "Mesa de centro"},
                {"counter", "Encimera"}, {"planter", "Jardinera"}};
        for (String[] stone : stones) {
            for (String[] piece : stonePieces) {
                single(stone[0] + "_" + piece[0], piece[1] + " " + stone[1]);
            }
        }
        String[][] copperPieces = {{"lamp", "Lámpara de cobre"}, {"table", "Mesa de cobre"}, {"chair", "Silla de cobre"}};
        String[][] ages = {{"", ""}, {"exposed_", " expuesto"}, {"weathered_", " erosionado"}, {"oxidized_", " oxidado"}};
        for (String[] piece : copperPieces) {
            for (String[] age : ages) {
                single(age[0] + "copper_" + piece[0], piece[1] + age[1]);
                single("waxed_" + age[0] + "copper_" + piece[0], piece[1] + age[1] + " encerado");
            }
        }
        single("wrought_iron_garden_chair", "Silla de jardín de hierro forjado");
        single("wrought_iron_garden_table", "Mesa de jardín de hierro forjado");
        single("wrought_iron_bench", "Banco de hierro forjado");
        single("wrought_iron_lamp_post", "Farola de hierro forjado");
        single("christmas_tree", "Árbol de Navidad");
        single("warm_string_lights", "Guirnalda de luces cálidas");
        single("colorful_string_lights", "Guirnalda de luces de colores");
        single("wreath", "Corona navideña");
        single("snow_globe", "Bola de nieve");
        single("gravestone", "Lápida");
        single("fake_cobweb", "Telaraña falsa");
        single("hanging_bats", "Murciélagos colgantes");
        single("candy_bowl", "Cuenco de caramelos");
        single("witch_cauldron", "Caldero de bruja");
        single("canvas", "Lienzo");
        single("pottery_wheel", "Torno de alfarero");
        single("terracotta_vase", "Jarrón de terracota");
        single("sewing_machine", "Máquina de coser");
        single("oven", "Horno");
        single("ice_cream_maker", "Máquina de helados");
        single("cash_register", "Caja registradora");
        single("cake_stand", "Soporte para tartas");
        single("hot_tub", "Jacuzzi");
        single("sauna_heater", "Estufa de sauna");
        single("pool_ladder", "Escalera de piscina");
        single("diving_board", "Trampolín");
        single("campfire_grill", "Parrilla de fogata");
        single("wood_stove", "Estufa de leña");
        single("mounted_antlers", "Cornamenta de pared");
        single("treadmill", "Cinta de correr");
        single("exercise_bike", "Bicicleta estática");
        single("weight_bench", "Banco de pesas");
        single("dumbbell_rack", "Soporte de mancuernas");
        single("gold_trophy", "Trofeo de oro");
        single("silver_trophy", "Trofeo de plata");
        single("bronze_trophy", "Trofeo de bronce");
        single("basketball_hoop", "Canasta de baloncesto");
        single("projector_screen", "Pantalla de proyección");
        single("projector", "Proyector");
        single("popcorn_machine", "Máquina de palomitas");
        single("movie_poster", "Póster de película");
        single("terracotta_growing_pot", "Maceta de cultivo de terracota");
        single("aquarium", "Acuario");
        single("arcade_cabinet", "Máquina recreativa");
        single("bathroom_cabinet", "Armario de baño");
        single("bathroom_sink", "Lavabo");
        single("bathtub", "Bañera");
        single("bird_cage", "Jaula de pájaros");
        single("blender", "Batidora");
        single("ceiling_light", "Plafón");
        single("chalkboard", "Pizarra");
        single("chandelier", "Lámpara de araña");
        single("coffee_machine", "Cafetera");
        single("computer", "Ordenador");
        single("dartboard", "Diana");
        single("desk_lamp", "Flexo");
        single("doorbell", "Timbre");
        single("drum_kit", "Batería");
        single("dryer", "Secadora");
        single("espresso_machine", "Máquina de café expreso");
        single("fireplace", "Chimenea");
        single("fridge", "Frigorífico");
        single("furniture_workbench", "Mesa de carpintería");
        single("grill", "Barbacoa");
        single("metal_shelving", "Estantería metálica");
        single("microwave", "Microondas");
        single("plate", "Plato");
        single("reading_lamp", "Lámpara de lectura");
        single("safe", "Caja fuerte");
        single("shower", "Ducha");
        single("stove", "Horno");
        single("toaster", "Tostadora");
        single("toilet", "Inodoro");
        single("trash_can", "Cubo de basura");
        single("tv", "Televisor");
        single("washing_machine", "Lavadora");
        single("white_tiles", "Baldosas blancas");
        single("black_tiles", "Baldosas negras");
        single("checkered_tiles", "Baldosas a cuadros");
        single("blue_tiles", "Baldosas azules");
        single("green_tiles", "Baldosas verdes");
        single("terracotta_tiles", "Baldosas de terracota");
        single("marble_tiles", "Baldosas de mármol");
        single("hexagon_tiles", "Baldosas hexagonales");

        String adv = "advancements.reikos_furniture.";
        text(adv + "root.title", "Reiko's Furniture");
        text(adv + "root.description", "Fabrica tu primer mueble");
        text(adv + "woodworker.title", "Carpintero");
        text(adv + "woodworker.description", "Fabrica una mesa de carpintería. Viene con un catálogo de muebles");
        text(adv + "take_a_seat.title", "Toma asiento");
        text(adv + "take_a_seat.description", "Siéntate en una silla, un sofá o un taburete");
        text(adv + "coffee_break.title", "Pausa para el café");
        text(adv + "coffee_break.description", "Tómate una bebida hecha con un electrodoméstico de la cocina o del bar");
        text(adv + "home_sweet_home.title", "Hogar, dulce hogar");
        text(adv + "home_sweet_home.description", "Ten un mueble de cada habitación");
        text(adv + "interior_designer.title", "Interiorista");
        text(adv + "interior_designer.description", "Gira un mueble con un martillo");
        text(adv + "heavy_lifting.title", "Trabajo pesado");
        text(adv + "heavy_lifting.description", "Mueve un mueble de almacenamiento con una carretilla, con todo lo que lleva dentro");
        text(adv + "a_matter_of_style.title", "Cuestión de estilo");
        text(adv + "a_matter_of_style.description", "Fabrica un mueble de un estilo");
        text(adv + "style_icon.title", "Icono de estilo");
        text(adv + "style_icon.description", "Ten un mueble de cada uno de los ocho estilos");
        text(adv + "youve_got_mail.title", "¡Tienes correo!");
        text(adv + "youve_got_mail.description", "Recibe un paquete en tu buzón");
        text(adv + "let_there_be_light.title", "Hágase la luz");
        text(adv + "let_there_be_light.description", "Conecta cinco lámparas a un interruptor");
        text(adv + "movie_night.title", "Noche de cine");
        text(adv + "movie_night.description", "Mira una película desde un sillón reclinable");
        text(adv + "the_artist.title", "El artista");
        text(adv + "the_artist.description", "Firma una pintura");
        text(adv + "green_thumb.title", "Buena mano con las plantas");
        text(adv + "green_thumb.description", "Haz crecer del todo una planta en una maceta de cultivo");
        text(adv + "deck_the_halls.title", "Adornos navideños");
        text(adv + "deck_the_halls.description", "Enciende un árbol de Navidad");
        text(adv + "a_fresh_coat.title", "Una mano de pintura");
        text(adv + "a_fresh_coat.description", "Cambia el color o tiñe un mueble");
        text(adv + "copper_age.title", "Edad del cobre");
        text(adv + "copper_age.description", "Consigue un mueble de cobre encerado");
        text(adv + "fresh_from_the_oven.title", "Recién salido del horno");
        text(adv + "fresh_from_the_oven.description", "Hornea algo en un horno");
        text(adv + "spa_day.title", "Día de spa");
        text(adv + "spa_day.description", "Relájate en un jacuzzi con burbujas");
        text(adv + "happy_camper.title", "Campista feliz");
        text(adv + "happy_camper.description", "Duerme en una tienda de campaña");
        text(adv + "no_pain_no_gain.title", "Sin dolor no hay gloria");
        text(adv + "no_pain_no_gain.description", "Termina un entrenamiento en un aparato de gimnasio");
        text(adv + "master_plan.title", "Plan maestro");
        text(adv + "master_plan.description", "Construye una habitación con un plano de habitación");
        text(adv + "tickling_the_ivories.title", "Al piano");
        text(adv + "tickling_the_ivories.description", "Toca una nota en un piano");
        text(adv + "bullseye.title", "¡En el blanco!");
        text(adv + "bullseye.description", "Consigue 50 puntos con un dardo");
        text(adv + "high_score.title", "Récord");
        text(adv + "high_score.description", "Consigue 9000 puntos o más en una máquina recreativa");
        text(adv + "fresh_laundry.title", "Ropa limpia");
        text(adv + "fresh_laundry.description", "Quita el tinte de algo en una lavadora");
        text(adv + "good_boy.title", "¿Quién es un buen chico?");
        text(adv + "good_boy.description", "Haz que tu mascota coma de un comedero");
        text(adv + "valued_customer.title", "Cliente preferente");
        text(adv + "valued_customer.description", "Compra muebles a un mueblista");

        text("catalog.reikos_furniture.extras", "Herramientas y comida");
        text("catalog.reikos_furniture.hint", "Elige una sección a la izquierda y haz clic en un mueble para ver cómo se fabrica. "
                + "Desplázate sobre la receta para ver sus otras maderas y colores.");
        text("catalog.reikos_furniture.made_in", "Se hace en: %s");
        text("catalog.reikos_furniture.no_recipe", "No se puede fabricar");
        text("catalog.reikos_furniture.pieces", "%s muebles");
        text("catalog.reikos_furniture.variants", "Variante %s de %s");
        text("catalog.reikos_furniture.craft", "Fabricar");
        text("catalog.reikos_furniture.craft_all", "Fabricar todo");
        text("catalog.reikos_furniture.missing", "No tienes los materiales para esto");
        text("catalog.reikos_furniture.search", "Buscar…");
        text("catalog.reikos_furniture.search_results", "Búsqueda: %s");
        text("catalog.reikos_furniture.favorites", "★ Favoritos");
        text("catalog.reikos_furniture.shopping_list", "Lista de la compra");
        text("catalog.reikos_furniture.favorite_add", "Añadir a favoritos");
        text("catalog.reikos_furniture.favorite_remove", "Quitar de favoritos");
        text("catalog.reikos_furniture.list_add", "+ Lista");
        text("catalog.reikos_furniture.list_add_tip", "Añadir uno a la lista de la compra (Mayús: cuatro)");
        text("catalog.reikos_furniture.list_remove", "− Lista");
        text("catalog.reikos_furniture.list_remove_tip", "Quitar uno de la lista de la compra (Mayús: todos)");
        text("catalog.reikos_furniture.materials", "Materiales necesarios");
        text("catalog.reikos_furniture.have", "Tienes %s de %s");
        text("catalog.reikos_furniture.more_materials", "…%s más");
        text("catalog.reikos_furniture.list_empty", "La lista de la compra está vacía. Elige un mueble y pulsa + Lista, o sujeta un plano de habitación y pulsa + Plano.");
        text("catalog.reikos_furniture.no_favorites", "Aún no hay favoritos. Elige un mueble y pulsa la estrella.");
        text("catalog.reikos_furniture.no_results", "No se encontró nada.");
        text("catalog.reikos_furniture.craft_list", "Fabricar lo que se pueda");
        text("catalog.reikos_furniture.clear_list", "Vaciar");
        text("catalog.reikos_furniture.add_blueprint", "+ Plano");
        text("tooltip.reikos_furniture.progress", "Progreso: %s%%");
        text("tooltip.reikos_furniture.done_in", "Listo en %s s");
        text("tooltip.reikos_furniture.owner", "Dueño: %s");
        text("tooltip.reikos_furniture.mail", "Correo esperando: %s");
        text("tooltip.reikos_furniture.lamps", "Lámparas conectadas: %s");
        text("tooltip.reikos_furniture.fish", "Peces: %s de %s");
        text("tooltip.reikos_furniture.growth", "Crecimiento: %s de %s");
        text("tooltip.reikos_furniture.painting", "«%s», de %s");
        text("config.jade.plugin_reikos_furniture.furniture", "Reiko's Furniture");
        text("config.waila.plugin_reikos_furniture.furniture", "Reiko's Furniture");
        text("catalog.reikos_furniture.workbench", "Mesa de carpintería: %s tablones");

        String config = "config.reikos_furniture.";
        text(config + "appliance_speed", "Velocidad de los electrodomésticos");
        text(config + "dolly_carries_full_storage", "La carretilla lleva muebles llenos");
        text(config + "gameplay", "Jugabilidad");
        text(config + "laundry_cycle_seconds", "Ciclo de lavado (segundos)");
        text(config + "modded_woods", "Maderas de otros mods");
        text(config + "modded_woods.enabled", "Muebles en maderas de otros mods");
        text(config + "modded_woods.styles", "Estilos en maderas de otros mods");
        text(config + "safe_owner_only", "Las cajas fuertes solo se abren para su dueño");
        text(config + "village_workshop_weight", "Frecuencia de talleres en las aldeas");
        text(config + "furnished_house_weight", "Frecuencia de casas amuebladas");
        text(config + "furniture_store_weight", "Frecuencia de tiendas de muebles");
        text(config + "furnish_vanilla_houses", "Amueblar las casas de las aldeas");
        text(config + "world", "Mundo");
        text(config + "display", "Visualización");
        text(config + "placement_preview", "Vista previa de colocación");
        text(config + "preview_opacity", "Opacidad de la vista previa");
        text("key.categories.reikos_furniture", "Reiko's Furniture");
        text("key.reikos_furniture.turn", "Girar mueble");
        text("message.reikos_furniture.turned", "Mueble girado %s°");
        text("reikos_furniture.configuration.title", "Ajustes de Reiko's Furniture");

        text("container.reikos_furniture.furniture_workbench", "Mesa de carpintería");
        text("container.reikos_furniture.furniture_workbench.cost", "Necesita %s tablones");
        text("container.reikos_furniture.microwave", "Microondas");
        text("container.reikos_furniture.stove", "Horno");
        text("emi.category.reikos_furniture.appliance", "Electrodomésticos de cocina");
        text("emi.category.reikos_furniture.carpentry", "Mesa de carpintería");
        text("recipe_category.reikos_furniture.appliance", "Electrodomésticos de cocina");
        text("recipe_category.reikos_furniture.carpentry", "Mesa de carpintería");
        text("recipe.reikos_furniture.appliance_time", "Tarda %s s");
        text("entity.minecraft.villager.furniture_maker", "Mueblista");
        text("entity.minecraft.villager.reikos_furniture.furniture_maker", "Mueblista");

        String item = "item.reikos_furniture.";
        text(item + "coffee", "Café");
        text(item + "hot_cocoa", "Chocolate caliente");
        text(item + "fruit_smoothie", "Batido de frutas");
        text(item + "toast", "Tostada");
        text(item + "espresso", "Café expreso");
        text(item + "popcorn", "Palomitas");
        text(item + "latte", "Café con leche");
        text(item + "furniture_catalog", "Catálogo de muebles");
        text(item + "furniture_catalog.tooltip", "Todos los muebles, por habitación y estilo");
        text(item + "hammer", "Martillo de muebles");
        text(item + "hammer.tooltip", "Clic derecho en un mueble para girarlo (agachado: hacia el otro lado)");
        text(item + "light_switch.tooltip", "Agáchate y haz clic derecho en lámparas para conectarlas (%s conectadas)");
        text(item + "watering_can", "Regadera");
        text(item + "watering_can.water", "Agua: %s/%s");
        text(item + "watering_can.tooltip", "Haz clic derecho en agua, un fregadero o una bañera para llenarla y luego en plantas para regarlas (3×3)");
        text("message.reikos_furniture.watering_can_empty", "La regadera está vacía");
        text("message.reikos_furniture.projector_no_screen", "No hay ninguna pantalla de proyección delante del objetivo");
        text("block.reikos_furniture.present.full", "Hay algo dentro...");
        text("container.reikos_furniture.easel", "Pintura");
        text("container.reikos_furniture.easel.sign", "Firmar");
        text("container.reikos_furniture.easel.title", "Título");
        text("container.reikos_furniture.easel.fill", "Relleno");
        text("container.reikos_furniture.easel.brush", "Pincel");
        text("container.reikos_furniture.easel.signing", "Ponle un título. Una pintura firmada ya no se puede cambiar.");
        text("item.reikos_furniture.canvas.by", "de %s");
        text("item.reikos_furniture.canvas.unfinished", "Pintura sin terminar");
        text("item.reikos_furniture.canvas.tooltip", "Ponlo en un caballete para pintarlo");
        text("message.reikos_furniture.lamp_linked", "Lámpara conectada al interruptor (%s de %s)");
        text("message.reikos_furniture.lamp_unlinked", "Lámpara desconectada del interruptor (%s de %s)");
        text("message.reikos_furniture.switch_full", "Este interruptor ya controla %s de %s lámparas");
        text("container.reikos_furniture.mailbox", "Buzón de %s");
        text("container.reikos_furniture.mailbox.not_yours", "Solo %s puede leer el correo de este buzón. Puedes enviar correo desde aquí.");
        text("container.reikos_furniture.mailbox.send_to", "Enviar a:");
        text("container.reikos_furniture.mailbox.send", "Enviar");
        text("message.reikos_furniture.mail_sent", "Enviado a %s");
        text("message.reikos_furniture.mail_partly_sent", "El buzón de %s está lleno: lo que no cabía sigue aquí");
        text("message.reikos_furniture.mail_no_mailbox", "%s no tiene buzón");
        text("message.reikos_furniture.mail_unknown_player", "No hay ningún jugador llamado %s");
        text("message.reikos_furniture.mail_nothing", "Pon lo que quieras enviar en las casillas bajo el nombre");
        text("message.reikos_furniture.mail_received", "Tienes correo de %s");
        text(item + "stain", "Tinte: %s");
        text(item + "moving_dolly", "Carretilla de mudanzas");
        text(item + "moving_dolly.tooltip", "Clic derecho en un mueble de almacenamiento para moverlo con su contenido");
        text(item + "moving_dolly.carrying", "Lleva: %s");
        text("item.reikos_furniture.room_blueprint", "Plano de habitación");
        text("item.reikos_furniture.room_blueprint.empty", "Haz clic derecho en dos esquinas para copiar los muebles que hay entre ellas");
        text("item.reikos_furniture.room_blueprint.corner", "Primera esquina: %s, %s, %s");
        text("item.reikos_furniture.room_blueprint.pieces", "%s muebles, %s por %s bloques y %s de alto");
        text("item.reikos_furniture.room_blueprint.count", "%s× %s");
        text("item.reikos_furniture.room_blueprint.have", "(tienes %s)");
        text("item.reikos_furniture.room_blueprint.more", "…y %s más");
        text("item.reikos_furniture.room_blueprint.build", "Clic derecho para construirlo (R lo gira); agáchate y haz clic derecho en el aire para borrarlo");
        text("message.reikos_furniture.blueprint_corner", "Primera esquina marcada: ahora haz clic derecho en la esquina opuesta");
        text("message.reikos_furniture.blueprint_too_big", "Demasiado grande: un plano abarca hasta %s bloques en cada dirección");
        text("message.reikos_furniture.blueprint_empty", "No hay muebles en esa zona");
        text("message.reikos_furniture.blueprint_copied", "%s muebles copiados");
        text("message.reikos_furniture.blueprint_cleared", "Plano borrado");
        text("message.reikos_furniture.blueprint_built", "Construidos %s de %s muebles.");
        text("message.reikos_furniture.blueprint_blocked", "%s no cabían.");
        text("message.reikos_furniture.blueprint_missing", "Faltan: %s");
        text("itemGroup.reikos_furniture", "Reiko's Furniture");
        text("itemGroup.reikos_furniture.styles", "Reiko's Furniture: estilos");

        String message = "message.reikos_furniture.";
        text(message + "arcade_score", "¡Nuevo récord: %s!");
        text(message + "bird_cage_empty", "Trae un loro en el hombro para meterlo");
        text(message + "clock_time", "Son las %s");
        text(message + "dart_score", "Has conseguido %s");
        text(message + "dolly_no_room", "Aquí no cabe");
        text(message + "dolly_not_empty", "Vacíalo primero (el servidor no permite mover muebles llenos)");
        text(message + "dolly_not_storage", "La carretilla solo lleva muebles de almacenamiento");
        text(message + "dolly_not_yours", "Esta caja fuerte no es tuya");
        text(message + "hammer_cannot_turn", "Este mueble no se puede girar con el martillo");
        text(message + "ladder_cannot_slide", "Ahí no hay nada en lo que apoyarla");
        text(message + "laundry_busy", "Espera a que termine el ciclo");
        text(message + "safe_locked", "Esta caja fuerte es de %s");

        painting("big_wave", "La gran ola");
        painting("cat", "Gato");
        painting("city_lights", "Luces de la ciudad");
        painting("fruit_bowl", "Frutero");
        painting("lighthouse", "Faro");
        painting("meadow", "Pradera");
        painting("mountains", "Montañas");
        painting("night_hills", "Colinas de noche");
        painting("sailboat", "Velero");
        painting("shapes", "Formas");
        painting("still_life", "Bodegón");
        painting("sunset", "Atardecer");

        String room = "room.reikos_furniture.";
        text(room + "bedroom", "Dormitorio");
        text(room + "kitchen", "Cocina");
        text(room + "dining", "Comedor");
        text(room + "livingroom", "Salón");
        text(room + "bathroom", "Baño");
        text(room + "office", "Despacho");
        text(room + "outdoor", "Exterior");
        text(room + "kids", "Habitación infantil");
        text(room + "laundry", "Lavadero");
        text(room + "music", "Sala de música");
        text(room + "gameroom", "Sala de juegos");
        text(room + "pets", "Rincón de mascotas");
        text(room + "decor", "Decoración");
        text(room + "garage", "Garaje");
        text(room + "library", "Biblioteca");
        text(room + "bar", "Bar en casa");
        text(room + "nursery", "Cuarto del bebé y manualidades");
        text(room + "greenhouse", "Invernadero y jardín");
        text(room + "theater", "Cine en casa");
        text(room + "studio", "Taller de arte");
        text(room + "holiday", "Fiestas");
        text(room + "stone", "Piedra y hormigón");
        text(room + "metal", "Cobre y hierro");
        text(room + "cafe", "Cafetería y panadería");
        text(room + "spa", "Spa y piscina");
        text(room + "camping", "Camping y cabaña");
        text(room + "gym", "Gimnasio y deporte");
        text("message.reikos_furniture.workout_progress", "Entrenamiento: %s %%");
        text("message.reikos_furniture.workout_done", "¡Entrenamiento terminado: %s durante un minuto!");
        text("message.reikos_furniture.workout_rest", "Descansa antes del próximo entrenamiento");
        text("message.reikos_furniture.hot_tub_empty", "Llena primero el jacuzzi con un cubo de agua");
        text("item.reikos_furniture.croissant", "Cruasán");
        text("item.reikos_furniture.cupcake", "Cupcake");
        text("item.reikos_furniture.berry_muffin", "Magdalena de bayas");
        text("item.reikos_furniture.chocolate_ice_cream", "Helado de chocolate");
        text("item.reikos_furniture.berry_ice_cream", "Helado de bayas");
        text("item.reikos_furniture.melon_ice_cream", "Helado de melón");
        text("style.reikos_furniture.rustic", "Estilo rústico");
        text("style.reikos_furniture.modern", "Estilo moderno");
        text("style.reikos_furniture.royal", "Estilo regio");
        text("style.reikos_furniture.japanese", "Estilo japonés");
        text("style.reikos_furniture.medieval", "Estilo medieval");
        text("style.reikos_furniture.victorian", "Estilo victoriano");
        text("style.reikos_furniture.futuristic", "Estilo futurista");
        text("style.reikos_furniture.beach", "Estilo casa de playa");

        String sub = "subtitles.reikos_furniture.";
        text(sub + "oven_ding", "Suena el temporizador del horno");
        text(sub + "cash_register", "Suena la caja registradora");
        text(sub + "steam_hiss", "Sisea el vapor de la sauna");
        text(sub + "treadmill", "Zumba la cinta de correr");
        text(sub + "punch_thud", "Golpe en el saco de boxeo");
        text(sub + "basket_swish", "La pelota entra en la canasta");
        text(sub + "arcade_blip", "Máquina recreativa pita");
        text(sub + "blender", "Batidora zumba");
        text(sub + "coffee_brewing", "Se prepara café");
        text(sub + "doorbell", "Suena el timbre");
        text(sub + "dryer_running", "Secadora gira");
        text(sub + "globe_spin", "Globo gira");
        text(sub + "microwave_ding", "Microondas pita");
        text(sub + "sliding_door", "Puerta corredera se desliza");
        text(sub + "toaster_pop", "Tostadora salta");
        text(sub + "toilet_flush", "Cisterna se descarga");
        text(sub + "toolbox_latch", "Cierre de caja de herramientas");
        text(sub + "projector", "Proyector zumba");
        text(sub + "popcorn_popping", "Palomitas estallan");
        text(sub + "pottery_wheel", "Torno de alfarero gira");
        text(sub + "sewing_machine", "Máquina de coser traquetea");
        text(sub + "tv_static", "Televisor chisporrotea");
        text(sub + "washer_running", "Lavadora funciona");
        text(sub + "workbench_saw", "Sierra corta");
        single("control_panel", "Panel de control");
        single("lamp_timer", "Temporizador de lámparas");
        single("motion_sensor", "Sensor de movimiento");
        text("item.reikos_furniture.control_panel.tooltip",
                "Agáchate y haz clic derecho en lámparas, televisores, proyectores, cortinas, persianas e interruptores para conectarlos (%s conectados)");
        text("item.reikos_furniture.lamp_timer.tooltip",
                "Agáchate y haz clic derecho en lámparas, cortinas y persianas para conectarlas (%s conectadas)");
        text("item.reikos_furniture.motion_sensor.tooltip", "Agáchate y haz clic derecho en lámparas para conectarlas (%s conectadas)");
        text("message.reikos_furniture.device_linked", "Conectado (%s de %s)");
        text("message.reikos_furniture.device_unlinked", "Desconectado (%s de %s)");
        text("message.reikos_furniture.device_full", "Ya controla %s de %s aparatos");
        text("message.reikos_furniture.devices_too_far", "%s de los aparatos conectados están a más de %s bloques y se han quitado");
        text("message.reikos_furniture.panel_empty", "Todavía no hay nada conectado a este panel");
        text("message.reikos_furniture.sensor_range", "Alcance del sensor de movimiento: %s bloques");
        text("smarthome.reikos_furniture.lights", "Luces (%s)");
        text("smarthome.reikos_furniture.screens", "Tele y proyector (%s)");
        text("smarthome.reikos_furniture.coverings", "Cortinas y persianas (%s)");
        text("smarthome.reikos_furniture.on", "Encender");
        text("smarthome.reikos_furniture.off", "Apagar");
        text("smarthome.reikos_furniture.open", "Abrir");
        text("smarthome.reikos_furniture.close", "Cerrar");
        text("smarthome.reikos_furniture.scenes", "Escenas");
        text("smarthome.reikos_furniture.movie_night", "Noche de cine");
        text("smarthome.reikos_furniture.good_morning", "Buenos días");
        text("smarthome.reikos_furniture.good_night", "Buenas noches");
        text("smarthome.reikos_furniture.all_off", "Todo apagado");
        text("smarthome.reikos_furniture.on_at", "Luces encendidas a las %s");
        text("smarthome.reikos_furniture.off_at", "Luces apagadas a las %s");
        text("smarthome.reikos_furniture.timer_hint",
                "Las cortinas y persianas conectadas se cierran cuando se encienden las luces y se abren cuando se apagan.");
        text("tooltip.reikos_furniture.devices", "Aparatos conectados: %s");
        text("tooltip.reikos_furniture.timer", "Encendido de %s a %s");
        text("tooltip.reikos_furniture.sensor_range", "Alcance: %s bloques");
        noun("neon_sign", "Letrero de neón", M);
        noun("doormat", "Felpudo", M);
        noun("shop_sign", "Letrero colgante", M);
        single("house_number_plate", "Placa de número de casa");
        text("config.reikos_furniture.villagers_use_furniture", "Los aldeanos usan los muebles");
        noun("swing", "Columpio", M);
        noun("slide", "Tobogán", M);
        noun("trampoline", "Cama elástica", F);
        noun("sandbox", "Arenero", M);
        noun("seesaw", "Balancín", M);
        noun("picnic_table", "Mesa de pícnic", F);
        noun("garden_gnome", "Gnomo de jardín", M);
        single("garden_fountain", "Fuente de jardín");
        single("bird_bath", "Bebedero para pájaros");
        text("room.reikos_furniture.playground", "Parque infantil y patio");
        text("subtitles.reikos_furniture.slide", "Alguien se tira por el tobogán");
        noun("feeding_trough", "Comedero", M);
        noun("saddle_rack", "Soporte para silla de montar", M);
        noun("stable_door", "Puerta de establo", F);
        noun("nesting_box", "Nidal", M);
        single("water_trough", "Abrevadero");
        single("straw_bale", "Fardo de paja");
        single("butter_churn", "Mantequera");
        single("milk_can", "Cántara de leche");
        text("room.reikos_furniture.farm", "Granja y establo");
        text("subtitles.reikos_furniture.churn", "La mantequera bate");
        text("item.reikos_furniture.butter", "Mantequilla");
        noun("potion_shelf", "Estante de pociones", M);
        noun("specimen_jar", "Frasco de muestras", M);
        single("alembic", "Alambique");
        single("lab_bench", "Mesa de laboratorio");
        single("telescope", "Telescopio");
        single("star_chart", "Carta estelar");
        single("moon_calendar", "Calendario lunar");
        single("plasma_lamp", "Lámpara de plasma");
        single("microscope", "Microscopio");
        text("room.reikos_furniture.lab", "Laboratorio y observatorio");
        text("message.reikos_furniture.moon_phase", "La luna esta noche: %s");
        text("message.reikos_furniture.moon_phase.0", "Luna llena");
        text("message.reikos_furniture.moon_phase.1", "Gibosa menguante");
        text("message.reikos_furniture.moon_phase.2", "Cuarto menguante");
        text("message.reikos_furniture.moon_phase.3", "Luna menguante");
        text("message.reikos_furniture.moon_phase.4", "Luna nueva");
        text("message.reikos_furniture.moon_phase.5", "Luna creciente");
        text("message.reikos_furniture.moon_phase.6", "Cuarto creciente");
        text("message.reikos_furniture.moon_phase.7", "Gibosa creciente");
        text("advancements.reikos_furniture.smart_home.title", "Casa inteligente");
        text("advancements.reikos_furniture.smart_home.description",
                "Activa una escena en un panel de control que cambie diez cosas a la vez");
        text("advancements.reikos_furniture.bright_lights.title", "Luces brillantes");
        text("advancements.reikos_furniture.bright_lights.description", "Escribe algo en un letrero de neón");
        text("advancements.reikos_furniture.make_yourself_at_home.title", "Estás en tu casa");
        text("advancements.reikos_furniture.make_yourself_at_home.description", "Mira cómo un aldeano se sienta en tus muebles");
        text("advancements.reikos_furniture.weee.title", "¡Yujuuu!");
        text("advancements.reikos_furniture.weee.description", "Baja por un tobogán");
        text("advancements.reikos_furniture.boing.title", "¡Boing!");
        text("advancements.reikos_furniture.boing.description", "Cae sobre una cama elástica desde ocho bloques de altura y rebota");
        text("advancements.reikos_furniture.farm_fresh.title", "Recién puestos");
        text("advancements.reikos_furniture.farm_fresh.description", "Saca huevos de un nidal");
        text("advancements.reikos_furniture.feeding_time.title", "Hora de comer");
        text("advancements.reikos_furniture.feeding_time.description", "Mira cómo los animales se enamoran en un comedero");
        text("advancements.reikos_furniture.stargazer.title", "Observador de estrellas");
        text("advancements.reikos_furniture.stargazer.description", "Mira el cielo nocturno con un telescopio");
        text("advancements.reikos_furniture.mad_scientist.title", "Científico loco");
        text("advancements.reikos_furniture.mad_scientist.description", "Prepara una poción en un alambique");
        noun("elevator", "Ascensor", M);
        text("subtitles.reikos_furniture.elevator", "Suena el ascensor");
        text("config.reikos_furniture.pets_use_furniture", "Las mascotas usan los muebles");
        noun("hive_box", "Caja de colmena", F);
        noun("flower_cart", "Carrito de flores", M);
        noun("honey_shelf", "Estante de miel", M);
        single("honey_extractor", "Extractor de miel");
        single("candle_maker", "Máquina de velas");
        single("candelabra", "Candelabro");
        single("bee_smoker", "Ahumador");
        text("room.reikos_furniture.apiary", "Colmenar y velería");
        text("subtitles.reikos_furniture.extractor", "El extractor de miel zumba");
        noun("school_desk", "Pupitre", M);
        noun("teachers_desk", "Escritorio del maestro", M);
        noun("cubby_shelf", "Estantería con cestas", F);
        single("blackboard", "Pizarra");
        single("whiteboard", "Pizarra blanca");
        single("abacus", "Ábaco");
        single("school_bell", "Campana escolar");
        single("pencil_cup", "Lapicero");
        single("abc_poster", "Póster del abecedario");
        text("room.reikos_furniture.school", "Aula y escuela");
        text("subtitles.reikos_furniture.school_bell", "Suena el timbre de la escuela");
        noun("medical_bed", "Cama de hospital", F);
        noun("privacy_screen", "Biombo", M);
        single("first_aid_cabinet", "Botiquín");
        single("xray_lightbox", "Negatoscopio");
        single("iv_stand", "Portasueros");
        single("wheelchair", "Silla de ruedas");
        single("eye_chart", "Optotipo");
        single("doctors_scale", "Báscula médica");
        text("room.reikos_furniture.clinic", "Clínica");
        noun("ships_wheel", "Timón", M);
        noun("captains_chair", "Silla de capitán", F);
        single("treasure_chest", "Cofre del tesoro");
        single("porthole", "Ojo de buey");
        single("ship_lantern", "Farol de barco");
        single("anchor", "Ancla");
        single("lifebuoy", "Salvavidas");
        single("rope_coil", "Rollo de cuerda");
        single("ship_in_a_bottle", "Barco en una botella");
        single("sea_chart", "Carta náutica");
        text("room.reikos_furniture.harbor", "Camarote y puerto");
        text("subtitles.reikos_furniture.ships_wheel", "El timón gira");
        text("catalog.reikos_furniture.handbook", "Cómo funciona");
        text("catalog.reikos_furniture.handbook_hint", "Elige un tema para leer cómo funciona.");
        text("catalog.reikos_furniture.handbook_back", "‹ Todos los temas");
        text("catalog.reikos_furniture.handbook.sitting.title", "Asientos y camas");
        text("catalog.reikos_furniture.handbook.sitting.text",
                "Haz clic derecho en un asiento con la mano vacía para sentarte y agáchate para levantarte. En cada "
                + "asiento cabe un jugador. Las camas, literas, tiendas de campaña, sacos de dormir y hamacas "
                + "funcionan como las camas normales: duerme para pasar la noche y fija tu punto de reaparición. Los "
                + "sofás orientados hacia el mismo lado se unen en un sofá largo, y las mesas de la misma madera, en "
                + "una mesa grande.");
        text("catalog.reikos_furniture.handbook.placing.title", "Colocar muebles");
        text("catalog.reikos_furniture.handbook.placing.text",
                "Mientras sujetas un mueble, una vista previa transparente muestra dónde irá y hacia dónde quedará "
                + "orientado, y se vuelve roja donde no cabe. Pulsa R para girarlo un cuarto de vuelta antes de "
                + "colocarlo (agáchate y pulsa R para girarlo hacia el otro lado). Los muebles de pared se orientan "
                + "según la pared. La mayoría de los muebles se pueden colocar bajo el agua.");
        text("catalog.reikos_furniture.handbook.hammer.title", "Martillo");
        text("catalog.reikos_furniture.handbook.hammer.text",
                "Haz clic derecho en un mueble colocado con el martillo de muebles para girarlo en el sentido de las "
                + "agujas del reloj, o agáchate y haz clic derecho para girarlo hacia el otro lado. Los muebles de dos "
                + "bloques de alto giran enteros. Las camas, las puertas y los muebles que no cabrían después de "
                + "girarlos se quedan como están.");
        text("catalog.reikos_furniture.handbook.dolly.title", "Carretilla");
        text("catalog.reikos_furniture.handbook.dolly.text",
                "Haz clic derecho en un mueble de almacenamiento con la carretilla de mudanzas para cogerlo con todo "
                + "lo que tiene dentro y luego haz clic derecho donde lo quieras. Se coloca mirando hacia ti, con todo "
                + "su contenido. Una caja fuerte o un cofre del tesoro solo lo puede mover su dueño.");
        text("catalog.reikos_furniture.handbook.repaint.title", "Repintar y teñir");
        text("catalog.reikos_furniture.handbook.repaint.text",
                "Agáchate y haz clic derecho en un mueble colocado con tablones de otra madera para rehacerlo en esa "
                + "madera, con un tinte o lana para cambiar el color de su tela, o con el material de un estilo para "
                + "darle ese estilo. Conserva su orientación y lo que tenga guardado. Para teñir un mueble de madera, "
                + "agáchate y haz clic derecho en él con un tinte; una esponja quita el tinte.");
        text("catalog.reikos_furniture.handbook.workbench.title", "Mesa de carpintería");
        text("catalog.reikos_furniture.handbook.workbench.text",
                "La mesa de carpintería funciona como un cortapiedras: pon tablones de cualquier madera en la "
                + "casilla de la izquierda, haz clic en un mueble y sácalo (Mayús + clic para sacar tantos como den "
                + "los tablones). Fabrica en esa madera todos los muebles hechos solo de madera. Los muebles que "
                + "necesitan otros materiales se fabrican en una mesa de trabajo.");
        text("catalog.reikos_furniture.handbook.catalog.title", "Este catálogo");
        text("catalog.reikos_furniture.handbook.catalog.text",
                "Elige una sección a la izquierda y haz clic en un mueble para ver su receta; desplázate sobre ella "
                + "para ver sus otras maderas y colores. «Fabricar» lo hace con lo que tienes en el inventario (Mayús: "
                + "todos los que puedas). Busca por nombre, habitación o estilo, marca tus favoritos con la estrella y "
                + "añade muebles a la lista de la compra para ver todos los materiales que necesitan.");
        text("catalog.reikos_furniture.handbook.blueprints.title", "Planos");
        text("catalog.reikos_furniture.handbook.blueprints.text",
                "Haz clic derecho en dos esquinas opuestas de una habitación con un plano de habitación para copiar "
                + "sus muebles y luego haz clic derecho donde deba ir la copia: primero se muestra una vista previa, y "
                + "R la gira. En modo supervivencia usa muebles de tu inventario y te dice lo que falta. Agáchate y "
                + "haz clic derecho en el aire para borrar el plano.");
        text("catalog.reikos_furniture.handbook.light_switches.title", "Interruptores");
        text("catalog.reikos_furniture.handbook.light_switches.text",
                "Sujeta un interruptor de luz, agáchate y haz clic derecho en lámparas para conectarlas (hasta 32 "
                + "lámparas en un radio de 32 bloques) y luego pon el interruptor en una pared. Haz clic derecho en él "
                + "para apagar todas sus lámparas, o para encenderlas si están todas apagadas. Se puede conectar "
                + "cualquier lámpara del mod.");
        text("catalog.reikos_furniture.handbook.smart_home.title", "Casa inteligente");
        text("catalog.reikos_furniture.handbook.smart_home.text",
                "Conecta lámparas, el televisor, el proyector y cortinas, persianas o contraventanas a un panel de "
                + "control, un temporizador de lámparas o un sensor de movimiento igual que a un interruptor de luz. "
                + "El panel de control lo maneja todo desde una sola pantalla, con escenas como «Noche de cine» y "
                + "«Buenas noches». El temporizador sigue la hora del día, y el sensor de movimiento enciende las "
                + "lámparas mientras haya alguien cerca.");
        text("catalog.reikos_furniture.handbook.signs.title", "Letreros y pizarras");
        text("catalog.reikos_furniture.handbook.signs.text",
                "Haz clic derecho en un letrero de neón, un felpudo, una placa de número de casa, un letrero "
                + "colgante, una pizarra o una pizarra blanca para escribir en él. Los letreros de neón de un mismo "
                + "color y las pizarras de un mismo tipo, colocados uno al lado de otro en una pared, se unen en un "
                + "solo letrero largo, con el texto a lo largo de toda la fila. Agáchate y haz clic derecho en un "
                + "letrero de neón, o usa redstone, para encenderlo y apagarlo.");
        text("catalog.reikos_furniture.handbook.appliances.title", "Electrodomésticos");
        text("catalog.reikos_furniture.handbook.appliances.text",
                "El horno y el microondas cocinan la comida como un ahumador. Las máquinas de comida y bebida, desde "
                + "la cafetera hasta la máquina de velas, se ponen en marcha en cuanto lo que les metes forma una "
                + "receta: haz clic derecho en ellas con cada ingrediente y el resultado sale cuando está listo. En "
                + "este catálogo, la página de cada objeto muestra cómo se hace.");
        text("catalog.reikos_furniture.handbook.villagers.title", "Aldeanos");
        text("catalog.reikos_furniture.handbook.villagers.text",
                "Cuando tienen tiempo, los aldeanos van a las sillas, bancos y sofás cercanos y se sientan un rato: "
                + "a una mesa a la hora de reunirse, y delante de un televisor encendido al atardecer. Se levantan "
                + "cuando un jugador quiere el asiento. El mueblista trabaja en la mesa de carpintería y comercia con "
                + "muebles.");
        text("catalog.reikos_furniture.handbook.pets.title", "Mascotas");
        text("catalog.reikos_furniture.handbook.pets.text",
                "Los gatos y perros domesticados se echan la siesta en las camas para mascotas cercanas, y también "
                + "en sofás y camas (un ajuste del servidor puede limitarlos a las camas para mascotas). Se quedan "
                + "cerca de su dueño cuando está por allí y nunca ocupan un asiento en el que hay alguien sentado. Las "
                + "mascotas heridas comen de un comedero lleno de carne o pescado y se curan.");
        text("catalog.reikos_furniture.handbook.mail.title", "Correo");
        text("catalog.reikos_furniture.handbook.mail.text",
                "Un buzón pertenece a quien lo coloca. Cualquiera puede enviar desde él hasta nueve objetos a su "
                + "dueño, o a otro jugador que también tenga buzón. El correo espera mientras están fuera, aparece en "
                + "cualquiera de sus buzones y la bandera roja se levanta cuando hay correo.");
        text("catalog.reikos_furniture.handbook.elevator.title", "Ascensores");
        text("catalog.reikos_furniture.handbook.elevator.text",
                "Pon bloques de ascensor uno encima de otro, con dos bloques libres encima de cada uno. Salta sobre "
                + "un ascensor para subir al siguiente de arriba y agáchate para bajar al siguiente de abajo, hasta a "
                + "32 bloques de distancia. Los ascensores de cualquier color funcionan juntos.");
        text("catalog.reikos_furniture.handbook.playground.title", "Parque infantil");
        text("catalog.reikos_furniture.handbook.playground.text",
                "Siéntate en un columpio y se balanceará cada vez más alto. Sube por la escalera del tobogán y pasa "
                + "a la rampa para tirarte (agáchate para quedarte quieto). Las camas elásticas te hacen rebotar un "
                + "poco más alto cada vez, y caer en ellas nunca hace daño; agáchate para parar. En un balancín pueden "
                + "montar dos, y con un clic derecho haces un castillo de arena en el arenero.");
        text("catalog.reikos_furniture.handbook.farm.title", "Granja y establo");
        text("catalog.reikos_furniture.handbook.farm.text",
                "Llena un comedero con lo que comen los animales: los animales heridos cercanos se curan, y los "
                + "adultos que tengan pareja cerca se reproducen como si les hubieras dado de comer. Las gallinas "
                + "ponen sus huevos en los nidales. Agáchate y haz clic derecho en una puerta de establo para abrir "
                + "solo su mitad superior. Una cántara de leche guarda cuatro cubos con leche.");
        text("catalog.reikos_furniture.handbook.lab.title", "Lab. y observatorio");
        text("catalog.reikos_furniture.handbook.lab.text",
                "En el fondo, el alambique es un soporte para pociones: en él se puede preparar cualquier poción, y "
                + "las tolvas lo llenan. Haz clic derecho en un telescopio para mirar por él; de noche y a cielo "
                + "abierto, te dice la fase de la luna. El calendario lunar sigue a la luna.");
        text("catalog.reikos_furniture.handbook.apiary.title", "Colmenar");
        text("catalog.reikos_furniture.handbook.apiary.text",
                "Las abejas viven en las cajas de colmena como en los apiarios: las cajas se llenan de miel, que se "
                + "saca con unas tijeras o un frasco. El extractor de miel hace un frasco con miel a partir de dos "
                + "panales y un frasco de cristal, y la máquina de velas hace velas con panal e hilo (añade un tinte "
                + "para hacerlas de color).");
        text("catalog.reikos_furniture.handbook.classroom.title", "Aula");
        text("catalog.reikos_furniture.handbook.classroom.text",
                "Escribe tres líneas en una pizarra o una pizarra blanca; las pizarras colocadas una al lado de otra "
                + "forman una sola pizarra grande. Un pupitre es un asiento y una mesa a la vez. La campana escolar "
                + "suena cuando haces clic en ella o le das un pulso de redstone, y las cuentas del ábaco se deslizan "
                + "cuando haces clic en ellas.");
        text("catalog.reikos_furniture.handbook.clinic.title", "Clínica");
        text("catalog.reikos_furniture.handbook.clinic.text",
                "Siéntate en una cama de hospital mientras estás herido y obtendrás Regeneración hasta que te "
                + "recuperes. Los aldeanos dejan las camas a los pacientes. El negatoscopio es una lámpara, y los "
                + "biombos y portasueros miden dos bloques de alto.");
        text("catalog.reikos_furniture.handbook.harbor.title", "Camarote");
        text("catalog.reikos_furniture.handbook.harbor.text",
                "Haz clic derecho en un timón para hacerlo girar. El cofre del tesoro es una caja fuerte: solo el "
                + "jugador que lo colocó puede abrirlo o romperlo. Haz clic en un ojo de buey para abrirlo, y enciende "
                + "y apaga el farol de barco como cualquier lámpara.");
        text("advancements.reikos_furniture.going_up.title", "Hacia arriba");
        text("advancements.reikos_furniture.going_up.description", "Viaja en un ascensor");
        text("advancements.reikos_furniture.cat_nap.title", "Siestecita");
        text("advancements.reikos_furniture.cat_nap.description", "Ve a tu mascota echarse una siesta en los muebles");
        text("advancements.reikos_furniture.busy_bee.title", "Abeja obrera");
        text("advancements.reikos_furniture.busy_bee.description", "Saca la miel de una caja de colmena llena");
        text("advancements.reikos_furniture.teachers_pet.title", "El favorito del maestro");
        text("advancements.reikos_furniture.teachers_pet.description", "Escribe en una pizarra o una pizarra blanca");
        text("advancements.reikos_furniture.doctors_orders.title", "Órdenes del médico");
        text("advancements.reikos_furniture.doctors_orders.description", "Recupérate en una cama de hospital");
        text("advancements.reikos_furniture.ahoy.title", "¡Ah del barco!");
        text("advancements.reikos_furniture.ahoy.description", "Haz girar un timón");
    }

    private void painting(String id, String title) {
        text("painting.reikos_furniture." + id + ".title", title);
        text("painting.reikos_furniture." + id + ".author", "Reiko's Furniture");
    }

    @Override
    public String locale() {
        return "es_es";
    }

    @Override
    public String oakWord() {
        return "roble";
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
