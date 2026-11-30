package com.reiko45.furniture.datagen.lang;

import static com.reiko45.furniture.datagen.lang.Grammar.Gender.F;
import static com.reiko45.furniture.datagen.lang.Grammar.Gender.M;

import com.reiko45.furniture.core.Style;
import java.util.EnumMap;
import java.util.Map;

/** French (France). */
public class French extends RomanceGrammar {
    private static final String[] WOODS_M = {"en chêne", "en sapin", "en bouleau", "en acajou", "en acacia", "en chêne noir",
            "en palétuvier", "en cerisier", "en bambou", "carmin", "biscornu"};
    private static final String[] WOODS_F = {"en chêne", "en sapin", "en bouleau", "en acajou", "en acacia", "en chêne noir",
            "en palétuvier", "en cerisier", "en bambou", "carmin", "biscornue"};
    private static final String[] COLORS_M = {"blanc", "orange", "magenta", "bleu clair", "jaune", "vert clair", "rose",
            "gris", "gris clair", "cyan", "violet", "bleu", "marron", "vert", "rouge", "noir"};
    private static final String[] COLORS_F = {"blanche", "orange", "magenta", "bleu clair", "jaune", "vert clair", "rose",
            "grise", "gris clair", "cyan", "violette", "bleue", "marron", "verte", "rouge", "noire"};
    private static final Map<Style, String[]> STYLES = new EnumMap<>(Map.of(
            Style.RUSTIC, new String[] {"rustique", "rustique"},
            Style.MODERN, new String[] {"moderne", "moderne"},
            Style.ROYAL, new String[] {"royal", "royale"},
            Style.JAPANESE, new String[] {"japonais", "japonaise"},
            Style.MEDIEVAL, new String[] {"médiéval", "médiévale"},
            Style.VICTORIAN, new String[] {"victorien", "victorienne"},
            Style.FUTURISTIC, new String[] {"futuriste", "futuriste"},
            Style.BEACH, new String[] {"balnéaire", "balnéaire"}));

    public French() {
        noun("bar_counter", "Comptoir de bar", M);
        noun("baseboard", "Plinthe", F);
        noun("bed", "Lit", M);
        noun("bench", "Banc", M);
        noun("book_stand", "Lutrin", M);
        noun("bookshelf", "Étagère à livres", F);
        noun("bunk_bed", "Lit superposé", M);
        noun("cat_tree", "Arbre à chat", M);
        noun("changing_table", "Table à langer", F);
        noun("coffee_table", "Table basse", F);
        noun("counter", "Plan de travail", M);
        noun("crib", "Berceau", M);
        noun("crown_molding", "Corniche", F);
        noun("cutting_board", "Planche à découper", F);
        noun("desk", "Bureau", M);
        noun("dining_chair", "Chaise de salle à manger", F);
        noun("dining_table", "Table de salle à manger", F);
        noun("dresser", "Commode", F);
        noun("filing_cabinet", "Classeur", M);
        noun("floor_lamp", "Lampadaire", M);
        noun("french_door", "Porte-fenêtre", F);
        noun("garden_bench", "Banc de jardin", M);
        noun("glass_cupboard", "Vaisselier vitré", M);
        noun("glass_upper_cabinet", "Meuble haut vitré", M);
        noun("globe", "Globe terrestre", M);
        noun("kids_chair", "Chaise pour enfant", F);
        noun("kids_table", "Table pour enfant", F);
        noun("kitchen_island", "Îlot de cuisine", M);
        noun("laundry_basket", "Panier à linge", M);
        noun("library_ladder", "Échelle de bibliothèque", F);
        noun("mirror", "Miroir", M);
        noun("nightstand", "Table de chevet", F);
        noun("parquet", "Parquet", M);
        noun("parquet_slab", "Dalle de parquet", F);
        noun("patio_chair", "Chaise de jardin", F);
        noun("patio_table", "Table de jardin", F);
        noun("pegboard", "Panneau perforé", M);
        noun("piano", "Piano", M);
        noun("piano_bench", "Banquette de piano", F);
        noun("picture_frame", "Cadre photo", M);
        noun("planter_box", "Jardinière", F);
        noun("pool_table", "Table de billard", F);
        noun("record_player", "Tourne-disque", M);
        noun("rocking_horse", "Cheval à bascule", M);
        noun("shutters", "Volet", M);
        noun("sideboard", "Buffet", M);
        noun("sink", "Évier", M);
        noun("sliding_door", "Porte coulissante", F);
        noun("table_lamp", "Lampe de chevet", F);
        noun("tall_bookcase", "Grande bibliothèque", F);
        noun("toy_chest", "Coffre à jouets", M);
        noun("tv_stand", "Meuble TV", M);
        noun("upper_cabinet", "Meuble haut", M);
        noun("vanity", "Coiffeuse", F);
        noun("wall_clock", "Horloge murale", F);
        noun("wall_lamp", "Applique murale", F);
        noun("wall_shelf", "Étagère murale", F);
        noun("wardrobe", "Armoire", F);
        noun("window", "Fenêtre", F);
        noun("wine_rack", "Casier à vin", M);
        noun("workshop_bench", "Établi", M);
        noun("writing_desk", "Secrétaire", M);
        noun("plant_stand", "Support à plantes", M);
        noun("window_flower_box", "Jardinière de fenêtre", F);
        noun("garden_shed_cabinet", "Armoire de jardin", F);
        noun("growing_pot", "Pot de culture", M);
        noun("hanging_planter", "Pot suspendu", M);
        noun("speaker", "Enceinte", F);
        noun("recliner", "Fauteuil inclinable", M);
        noun("easel", "Chevalet", M);
        noun("vase", "Vase", M);
        noun("floor_cushion", "Coussin de sol", M);
        noun("paint_pots", "Peinture", F);
        noun("present", "Cadeau", M);
        noun("stocking", "Chaussette de Noël", F);
        noun("concrete_table", "Table en béton", F);
        noun("concrete_bench", "Banc en béton", M);
        noun("concrete_counter", "Plan de travail en béton", M);
        noun("concrete_planter", "Jardinière en béton", F);
        noun("mailbox", "Boîte aux lettres", F);
        noun("cake_display_case", "Vitrine à gâteaux", F);
        noun("bakery_shelf", "Étagère à pain", F);
        noun("booth_seat", "Banquette", F);
        noun("bistro_table", "Table bistrot", F);
        noun("bistro_chair", "Chaise bistrot", F);
        noun("stand_mixer", "Robot pâtissier", M);
        noun("sauna_bench", "Banc de sauna", M);
        noun("massage_table", "Table de massage", F);
        noun("sun_lounger", "Transat", M);
        noun("parasol", "Parasol", M);
        noun("pool_float", "Bouée", F);
        noun("tent", "Tente", F);
        noun("sleeping_bag", "Sac de couchage", M);
        noun("hammock", "Hamac", M);
        noun("camp_chair", "Chaise de camping", F);
        noun("log_bench", "Banc rondin", M);
        noun("rocking_chair", "Fauteuil à bascule", M);
        noun("cooler", "Glacière", F);
        noun("lantern_post", "Poteau à lanterne", M);
        noun("firewood_rack", "Range-bûches", M);
        noun("punching_bag", "Sac de frappe", M);
        noun("yoga_mat", "Tapis de yoga", M);
        noun("sports_locker", "Casier", M);
        noun("trophy_shelf", "Étagère à trophées", F);
        noun("armchair", "Fauteuil", M);
        noun("baby_mobile", "Mobile pour bébé", M);
        noun("bar_stool", "Tabouret de bar", M);
        noun("blinds", "Store", M);
        noun("curtains", "Rideau", M);
        noun("feeding_bowl", "Gamelle", F);
        noun("gaming_chair", "Chaise gaming", F);
        noun("office_chair", "Chaise de bureau", F);
        noun("oil_drum", "Baril d'huile", M);
        noun("pendant_lamp", "Suspension", F);
        noun("pet_bed", "Panier pour animal", M);
        noun("rug", "Tapis", M);
        noun("sofa", "Canapé", M);
        noun("toolbox", "Boîte à outils", F);
        noun("towel_rack", "Porte-serviettes", M);
        noun("wallpaper", "Papier peint", M);

        single("light_switch", "Interrupteur");
        // Stone, copper and wrought-iron furniture.
        String[][] stones = {{"white_marble", "en marbre blanc"}, {"black_marble", "en marbre noir"}, {"quartz", "en quartz"},
                {"blackstone", "en pierre noire"}, {"stone_brick", "en briques de pierre"}};
        String[][] stonePieces = {{"dining_table", "Table à manger"}, {"bench", "Banc"}, {"coffee_table", "Table basse"},
                {"counter", "Plan de travail"}, {"planter", "Jardinière"}};
        for (String[] stone : stones) {
            for (String[] piece : stonePieces) {
                single(stone[0] + "_" + piece[0], piece[1] + " " + stone[1]);
            }
        }
        String[][] copperPieces = {{"lamp", "Lampe en cuivre"}, {"table", "Table en cuivre"}, {"chair", "Chaise en cuivre"}};
        String[][] ages = {{"", ""}, {"exposed_", " exposé"}, {"weathered_", " érodé"}, {"oxidized_", " oxydé"}};
        for (String[] piece : copperPieces) {
            for (String[] age : ages) {
                single(age[0] + "copper_" + piece[0], piece[1] + age[1]);
                single("waxed_" + age[0] + "copper_" + piece[0], piece[1] + age[1] + " ciré");
            }
        }
        single("wrought_iron_garden_chair", "Chaise de jardin en fer forgé");
        single("wrought_iron_garden_table", "Table de jardin en fer forgé");
        single("wrought_iron_bench", "Banc en fer forgé");
        single("wrought_iron_lamp_post", "Lampadaire en fer forgé");
        single("christmas_tree", "Sapin de Noël");
        single("warm_string_lights", "Guirlande lumineuse chaude");
        single("colorful_string_lights", "Guirlande lumineuse multicolore");
        single("wreath", "Couronne de Noël");
        single("snow_globe", "Boule à neige");
        single("gravestone", "Pierre tombale");
        single("fake_cobweb", "Fausse toile d'araignée");
        single("hanging_bats", "Chauves-souris suspendues");
        single("candy_bowl", "Bol à bonbons");
        single("witch_cauldron", "Chaudron de sorcière");
        single("canvas", "Toile");
        single("pottery_wheel", "Tour de potier");
        single("terracotta_vase", "Vase en terre cuite");
        single("sewing_machine", "Machine à coudre");
        single("oven", "Four");
        single("ice_cream_maker", "Machine à glace");
        single("cash_register", "Caisse enregistreuse");
        single("cake_stand", "Présentoir à gâteaux");
        single("hot_tub", "Jacuzzi");
        single("sauna_heater", "Poêle de sauna");
        single("pool_ladder", "Échelle de piscine");
        single("diving_board", "Plongeoir");
        single("campfire_grill", "Gril de feu de camp");
        single("wood_stove", "Poêle à bois");
        single("mounted_antlers", "Bois de cerf mural");
        single("treadmill", "Tapis de course");
        single("exercise_bike", "Vélo d'appartement");
        single("weight_bench", "Banc de musculation");
        single("dumbbell_rack", "Râtelier à haltères");
        single("gold_trophy", "Trophée en or");
        single("silver_trophy", "Trophée en argent");
        single("bronze_trophy", "Trophée en bronze");
        single("basketball_hoop", "Panier de basket");
        single("projector_screen", "Écran de projection");
        single("projector", "Projecteur");
        single("popcorn_machine", "Machine à pop-corn");
        single("movie_poster", "Affiche de film");
        single("terracotta_growing_pot", "Pot de culture en terre cuite");
        single("aquarium", "Aquarium");
        single("arcade_cabinet", "Borne d'arcade");
        single("bathroom_cabinet", "Armoire de toilette");
        single("bathroom_sink", "Lavabo");
        single("bathtub", "Baignoire");
        single("bird_cage", "Cage à oiseaux");
        single("blender", "Mixeur");
        single("ceiling_light", "Plafonnier");
        single("chalkboard", "Tableau noir");
        single("chandelier", "Lustre");
        single("coffee_machine", "Cafetière");
        single("computer", "Ordinateur");
        single("dartboard", "Cible de fléchettes");
        single("desk_lamp", "Lampe de bureau");
        single("doorbell", "Sonnette");
        single("drum_kit", "Batterie");
        single("dryer", "Sèche-linge");
        single("espresso_machine", "Machine à expresso");
        single("fireplace", "Cheminée");
        single("fridge", "Réfrigérateur");
        single("furniture_workbench", "Établi de menuiserie");
        single("grill", "Barbecue");
        single("metal_shelving", "Étagère métallique");
        single("microwave", "Micro-ondes");
        single("plate", "Assiette");
        single("reading_lamp", "Lampe de lecture");
        single("safe", "Coffre-fort");
        single("shower", "Douche");
        single("stove", "Cuisinière");
        single("toaster", "Grille-pain");
        single("toilet", "Toilettes");
        single("trash_can", "Poubelle");
        single("tv", "Télévision");
        single("washing_machine", "Lave-linge");
        single("white_tiles", "Carrelage blanc");
        single("black_tiles", "Carrelage noir");
        single("checkered_tiles", "Carrelage en damier");
        single("blue_tiles", "Carrelage bleu");
        single("green_tiles", "Carrelage vert");
        single("terracotta_tiles", "Carrelage en terre cuite");
        single("marble_tiles", "Carrelage en marbre");
        single("hexagon_tiles", "Carrelage hexagonal");

        String adv = "advancements.reikos_furniture.";
        text(adv + "root.title", "Reiko's Furniture");
        text(adv + "root.description", "Fabriquez votre premier meuble");
        text(adv + "woodworker.title", "Menuisier");
        text(adv + "woodworker.description", "Fabriquez un établi de menuiserie. Il est livré avec un catalogue de meubles");
        text(adv + "take_a_seat.title", "Asseyez-vous");
        text(adv + "take_a_seat.description", "Asseyez-vous sur une chaise, un canapé ou un tabouret");
        text(adv + "coffee_break.title", "Pause café");
        text(adv + "coffee_break.description", "Buvez une boisson préparée avec un appareil de la cuisine ou du bar");
        text(adv + "home_sweet_home.title", "Home sweet home");
        text(adv + "home_sweet_home.description", "Possédez un meuble de chaque pièce");
        text(adv + "interior_designer.title", "Décorateur d'intérieur");
        text(adv + "interior_designer.description", "Tournez un meuble avec un marteau");
        text(adv + "heavy_lifting.title", "Déménageur");
        text(adv + "heavy_lifting.description", "Déplacez un meuble de rangement avec un diable, avec tout son contenu");
        text(adv + "a_matter_of_style.title", "Une question de style");
        text(adv + "a_matter_of_style.description", "Fabriquez un meuble d'un style");
        text(adv + "style_icon.title", "Icône de style");
        text(adv + "style_icon.description", "Possédez un meuble de chacun des huit styles");
        text(adv + "youve_got_mail.title", "Vous avez du courrier");
        text(adv + "youve_got_mail.description", "Recevez un colis dans votre boîte aux lettres");
        text(adv + "let_there_be_light.title", "Que la lumière soit");
        text(adv + "let_there_be_light.description", "Reliez cinq lampes à un interrupteur");
        text(adv + "movie_night.title", "Soirée cinéma");
        text(adv + "movie_night.description", "Regardez un film depuis un fauteuil inclinable");
        text(adv + "the_artist.title", "L'artiste");
        text(adv + "the_artist.description", "Signez une peinture");
        text(adv + "green_thumb.title", "La main verte");
        text(adv + "green_thumb.description", "Faites pousser une plante à fond dans un pot de culture");
        text(adv + "deck_the_halls.title", "Décorons le sapin");
        text(adv + "deck_the_halls.description", "Allumez un sapin de Noël");
        text(adv + "a_fresh_coat.title", "Un coup de neuf");
        text(adv + "a_fresh_coat.description", "Changez la couleur ou teintez un meuble");
        text(adv + "copper_age.title", "L'âge du cuivre");
        text(adv + "copper_age.description", "Obtenez un meuble en cuivre ciré");
        text(adv + "fresh_from_the_oven.title", "Tout chaud sorti du four");
        text(adv + "fresh_from_the_oven.description", "Faites cuire quelque chose au four");
        text(adv + "spa_day.title", "Journée spa");
        text(adv + "spa_day.description", "Détendez-vous dans un jacuzzi bouillonnant");
        text(adv + "happy_camper.title", "Campeur heureux");
        text(adv + "happy_camper.description", "Dormez sous une tente");
        text(adv + "no_pain_no_gain.title", "On n'a rien sans rien");
        text(adv + "no_pain_no_gain.description", "Terminez une séance sur un appareil de sport");
        text(adv + "master_plan.title", "Un plan parfait");
        text(adv + "master_plan.description", "Construisez une pièce à partir d'un plan de pièce");
        text(adv + "tickling_the_ivories.title", "Pianiste");
        text(adv + "tickling_the_ivories.description", "Jouez une note sur un piano");
        text(adv + "bullseye.title", "Dans le mille !");
        text(adv + "bullseye.description", "Marquez 50 points avec une fléchette");
        text(adv + "high_score.title", "Meilleur score");
        text(adv + "high_score.description", "Marquez 9000 points ou plus sur une borne d'arcade");
        text(adv + "fresh_laundry.title", "Linge propre");
        text(adv + "fresh_laundry.description", "Retirez la teinture de quelque chose dans un lave-linge");
        text(adv + "good_boy.title", "Qui est un bon chien ?");
        text(adv + "good_boy.description", "Faites manger votre animal dans une gamelle");
        text(adv + "valued_customer.title", "Client fidèle");
        text(adv + "valued_customer.description", "Achetez des meubles à un ébéniste");

        text("catalog.reikos_furniture.extras", "Outils et nourriture");
        text("catalog.reikos_furniture.hint", "Choisissez une section à gauche, puis cliquez sur un meuble pour voir comment le "
                + "fabriquer. Faites défiler sur la recette pour voir ses autres bois et couleurs.");
        text("catalog.reikos_furniture.made_in", "Fabriqué avec : %s");
        text("catalog.reikos_furniture.no_recipe", "Ne se fabrique pas");
        text("catalog.reikos_furniture.pieces", "%s meubles");
        text("catalog.reikos_furniture.variants", "Variante %s sur %s");
        text("catalog.reikos_furniture.craft", "Fabriquer");
        text("catalog.reikos_furniture.craft_all", "Tout fabriquer");
        text("catalog.reikos_furniture.missing", "Vous n'avez pas les matériaux pour cela");
        text("catalog.reikos_furniture.search", "Rechercher…");
        text("catalog.reikos_furniture.search_results", "Recherche : %s");
        text("catalog.reikos_furniture.favorites", "★ Favoris");
        text("catalog.reikos_furniture.shopping_list", "Liste de courses");
        text("catalog.reikos_furniture.favorite_add", "Ajouter aux favoris");
        text("catalog.reikos_furniture.favorite_remove", "Retirer des favoris");
        text("catalog.reikos_furniture.list_add", "+ Liste");
        text("catalog.reikos_furniture.list_add_tip", "En ajouter un à la liste de courses (Maj : quatre)");
        text("catalog.reikos_furniture.list_remove", "− Liste");
        text("catalog.reikos_furniture.list_remove_tip", "En retirer un de la liste de courses (Maj : tous)");
        text("catalog.reikos_furniture.materials", "Matériaux nécessaires");
        text("catalog.reikos_furniture.have", "Vous en avez %s sur %s");
        text("catalog.reikos_furniture.more_materials", "…%s de plus");
        text("catalog.reikos_furniture.list_empty", "La liste de courses est vide. Choisissez un meuble et cliquez sur + Liste, ou tenez un plan de pièce et cliquez sur + Plan.");
        text("catalog.reikos_furniture.no_favorites", "Pas encore de favoris. Choisissez un meuble et cliquez sur l'étoile.");
        text("catalog.reikos_furniture.no_results", "Aucun résultat.");
        text("catalog.reikos_furniture.craft_list", "Fabriquer ce qui est possible");
        text("catalog.reikos_furniture.clear_list", "Vider");
        text("catalog.reikos_furniture.add_blueprint", "+ Plan");
        text("tooltip.reikos_furniture.progress", "Progression : %s %%");
        text("tooltip.reikos_furniture.done_in", "Terminé dans %s s");
        text("tooltip.reikos_furniture.owner", "Propriétaire : %s");
        text("tooltip.reikos_furniture.mail", "Courrier en attente : %s");
        text("tooltip.reikos_furniture.lamps", "Lampes reliées : %s");
        text("tooltip.reikos_furniture.fish", "Poissons : %s sur %s");
        text("tooltip.reikos_furniture.growth", "Croissance : %s sur %s");
        text("tooltip.reikos_furniture.painting", "« %s » par %s");
        text("config.jade.plugin_reikos_furniture.furniture", "Reiko's Furniture");
        text("config.waila.plugin_reikos_furniture.furniture", "Reiko's Furniture");
        text("catalog.reikos_furniture.workbench", "Établi de menuiserie : %s planches");

        String config = "config.reikos_furniture.";
        text(config + "appliance_speed", "Vitesse des appareils");
        text(config + "dolly_carries_full_storage", "Le diable transporte les meubles pleins");
        text(config + "gameplay", "Jeu");
        text(config + "laundry_cycle_seconds", "Cycle de lavage (secondes)");
        text(config + "modded_woods", "Bois des autres mods");
        text(config + "modded_woods.enabled", "Meubles dans les bois des autres mods");
        text(config + "modded_woods.styles", "Styles dans les bois des autres mods");
        text(config + "safe_owner_only", "Les coffres-forts ne s'ouvrent que pour leur propriétaire");
        text(config + "village_workshop_weight", "Fréquence des ateliers dans les villages");
        text(config + "furnished_house_weight", "Fréquence des maisons meublées");
        text(config + "furniture_store_weight", "Fréquence des magasins de meubles");
        text(config + "furnish_vanilla_houses", "Meubler les maisons des villages");
        text(config + "world", "Monde");
        text(config + "display", "Affichage");
        text(config + "placement_preview", "Aperçu du placement");
        text(config + "preview_opacity", "Opacité de l'aperçu");
        text("key.categories.reikos_furniture", "Reiko's Furniture");
        text("key.reikos_furniture.turn", "Tourner le meuble");
        text("message.reikos_furniture.turned", "Meuble tourné de %s°");
        text("reikos_furniture.configuration.title", "Paramètres de Reiko's Furniture");

        text("container.reikos_furniture.furniture_workbench", "Établi de menuiserie");
        text("container.reikos_furniture.furniture_workbench.cost", "Nécessite %s planches");
        text("container.reikos_furniture.microwave", "Micro-ondes");
        text("container.reikos_furniture.stove", "Cuisinière");
        text("emi.category.reikos_furniture.appliance", "Appareils de cuisine");
        text("emi.category.reikos_furniture.carpentry", "Établi de menuiserie");
        text("recipe_category.reikos_furniture.appliance", "Appareils de cuisine");
        text("recipe_category.reikos_furniture.carpentry", "Établi de menuiserie");
        text("recipe.reikos_furniture.appliance_time", "Prend %s s");
        text("entity.minecraft.villager.furniture_maker", "Ébéniste");
        text("entity.minecraft.villager.reikos_furniture.furniture_maker", "Ébéniste");

        String item = "item.reikos_furniture.";
        text(item + "coffee", "Café");
        text(item + "hot_cocoa", "Chocolat chaud");
        text(item + "fruit_smoothie", "Smoothie aux fruits");
        text(item + "toast", "Pain grillé");
        text(item + "espresso", "Expresso");
        text(item + "popcorn", "Pop-corn");
        text(item + "latte", "Café au lait");
        text(item + "furniture_catalog", "Catalogue de meubles");
        text(item + "furniture_catalog.tooltip", "Tous les meubles, par pièce et par style");
        text(item + "hammer", "Marteau de menuisier");
        text(item + "hammer.tooltip", "Clic droit sur un meuble pour le tourner (accroupi : dans l'autre sens)");
        text(item + "light_switch.tooltip", "Accroupi, clic droit sur des lampes pour les relier (%s reliées)");
        text(item + "watering_can", "Arrosoir");
        text(item + "watering_can.water", "Eau : %s/%s");
        text(item + "watering_can.tooltip", "Clic droit sur de l'eau, un évier ou une baignoire pour le remplir, puis sur des plantes pour les arroser (3×3)");
        text("message.reikos_furniture.watering_can_empty", "L'arrosoir est vide");
        text("message.reikos_furniture.projector_no_screen", "Il n'y a pas d'écran de projection devant l'objectif");
        text("block.reikos_furniture.present.full", "Il y a quelque chose dedans...");
        text("container.reikos_furniture.easel", "Peinture");
        text("container.reikos_furniture.easel.sign", "Signer");
        text("container.reikos_furniture.easel.title", "Titre");
        text("container.reikos_furniture.easel.fill", "Remplir");
        text("container.reikos_furniture.easel.brush", "Pinceau");
        text("container.reikos_furniture.easel.signing", "Donnez-lui un titre. Une peinture signée ne peut plus être modifiée.");
        text("item.reikos_furniture.canvas.by", "par %s");
        text("item.reikos_furniture.canvas.unfinished", "Peinture inachevée");
        text("item.reikos_furniture.canvas.tooltip", "Posez-la sur un chevalet pour la peindre");
        text("message.reikos_furniture.lamp_linked", "Lampe reliée à l'interrupteur (%s sur %s)");
        text("message.reikos_furniture.lamp_unlinked", "Lampe détachée de l'interrupteur (%s sur %s)");
        text("message.reikos_furniture.switch_full", "Cet interrupteur commande déjà %s lampes sur %s");
        text("container.reikos_furniture.mailbox", "Boîte aux lettres de %s");
        text("container.reikos_furniture.mailbox.not_yours", "Seul %s peut lire le courrier de cette boîte aux lettres. Vous pouvez envoyer du courrier d'ici.");
        text("container.reikos_furniture.mailbox.send_to", "Envoyer à :");
        text("container.reikos_furniture.mailbox.send", "Envoyer");
        text("message.reikos_furniture.mail_sent", "Envoyé à %s");
        text("message.reikos_furniture.mail_partly_sent", "La boîte aux lettres de %s est pleine : ce qui n'a pas tenu est encore ici");
        text("message.reikos_furniture.mail_no_mailbox", "%s n'a pas de boîte aux lettres");
        text("message.reikos_furniture.mail_unknown_player", "Aucun joueur ne s'appelle %s");
        text("message.reikos_furniture.mail_nothing", "Placez ce que vous voulez envoyer dans les cases sous le nom");
        text("message.reikos_furniture.mail_received", "Vous avez du courrier de %s");
        text(item + "stain", "Teinte : %s");
        text(item + "moving_dolly", "Diable de déménagement");
        text(item + "moving_dolly.tooltip", "Clic droit sur un meuble de rangement pour le déplacer avec son contenu");
        text(item + "moving_dolly.carrying", "Transporte : %s");
        text("item.reikos_furniture.room_blueprint", "Plan de pièce");
        text("item.reikos_furniture.room_blueprint.empty", "Clic droit sur deux coins pour copier les meubles entre eux");
        text("item.reikos_furniture.room_blueprint.corner", "Premier coin : %s, %s, %s");
        text("item.reikos_furniture.room_blueprint.pieces", "%s meubles, %s sur %s blocs et %s de haut");
        text("item.reikos_furniture.room_blueprint.count", "%s× %s");
        text("item.reikos_furniture.room_blueprint.have", "(vous en avez %s)");
        text("item.reikos_furniture.room_blueprint.more", "…et %s de plus");
        text("item.reikos_furniture.room_blueprint.build", "Clic droit pour le construire (R le tourne) ; accroupi, clic droit dans le vide pour l'effacer");
        text("message.reikos_furniture.blueprint_corner", "Premier coin choisi : faites un clic droit sur le coin opposé");
        text("message.reikos_furniture.blueprint_too_big", "Trop grand : un plan contient au plus %s blocs dans chaque sens");
        text("message.reikos_furniture.blueprint_empty", "Il n'y a aucun meuble dans cette zone");
        text("message.reikos_furniture.blueprint_copied", "%s meubles copiés");
        text("message.reikos_furniture.blueprint_cleared", "Plan effacé");
        text("message.reikos_furniture.blueprint_built", "%s meubles construits sur %s.");
        text("message.reikos_furniture.blueprint_blocked", "%s n'avaient pas la place.");
        text("message.reikos_furniture.blueprint_missing", "Il manque : %s");
        text("itemGroup.reikos_furniture", "Reiko's Furniture");
        text("itemGroup.reikos_furniture.styles", "Reiko's Furniture : styles");

        String message = "message.reikos_furniture.";
        text(message + "arcade_score", "Nouveau record : %s !");
        text(message + "bird_cage_empty", "Venez avec un perroquet sur l'épaule pour le mettre dedans");
        text(message + "clock_time", "Il est %s");
        text(message + "dart_score", "Vous avez marqué %s");
        text(message + "dolly_no_room", "Il n'y a pas de place ici");
        text(message + "dolly_not_empty", "Videz-le d'abord (le serveur n'autorise pas le déplacement des meubles pleins)");
        text(message + "dolly_not_storage", "Le diable ne transporte que des meubles de rangement");
        text(message + "dolly_not_yours", "Ce coffre-fort n'est pas à vous");
        text(message + "hammer_cannot_turn", "Ce meuble ne peut pas être tourné au marteau");
        text(message + "ladder_cannot_slide", "Il n'y a rien sur quoi s'appuyer ici");
        text(message + "laundry_busy", "Attendez la fin du cycle");
        text(message + "safe_locked", "Ce coffre-fort appartient à %s");

        painting("big_wave", "La grande vague");
        painting("cat", "Chat");
        painting("city_lights", "Lumières de la ville");
        painting("fruit_bowl", "Coupe de fruits");
        painting("lighthouse", "Phare");
        painting("meadow", "Prairie");
        painting("mountains", "Montagnes");
        painting("night_hills", "Collines la nuit");
        painting("sailboat", "Voilier");
        painting("shapes", "Formes");
        painting("still_life", "Nature morte");
        painting("sunset", "Coucher de soleil");

        String room = "room.reikos_furniture.";
        text(room + "bedroom", "Chambre");
        text(room + "kitchen", "Cuisine");
        text(room + "dining", "Salle à manger");
        text(room + "livingroom", "Salon");
        text(room + "bathroom", "Salle de bain");
        text(room + "office", "Bureau");
        text(room + "outdoor", "Extérieur");
        text(room + "kids", "Chambre d'enfant");
        text(room + "laundry", "Buanderie");
        text(room + "music", "Salle de musique");
        text(room + "gameroom", "Salle de jeux");
        text(room + "pets", "Coin des animaux");
        text(room + "decor", "Décoration");
        text(room + "garage", "Garage");
        text(room + "library", "Bibliothèque");
        text(room + "bar", "Bar maison");
        text(room + "nursery", "Chambre de bébé et loisirs");
        text(room + "greenhouse", "Serre et jardin");
        text(room + "theater", "Home cinéma");
        text(room + "studio", "Atelier d'art");
        text(room + "holiday", "Fêtes");
        text(room + "stone", "Pierre et béton");
        text(room + "metal", "Cuivre et fer");
        text(room + "cafe", "Café et boulangerie");
        text(room + "spa", "Spa et piscine");
        text(room + "camping", "Camping et chalet");
        text(room + "gym", "Gym et sport");
        text("message.reikos_furniture.workout_progress", "Entraînement : %s %%");
        text("message.reikos_furniture.workout_done", "Entraînement terminé : %s pendant une minute !");
        text("message.reikos_furniture.workout_rest", "Reposez-vous avant le prochain entraînement");
        text("message.reikos_furniture.hot_tub_empty", "Remplissez d'abord le jacuzzi avec un seau d'eau");
        text("item.reikos_furniture.croissant", "Croissant");
        text("item.reikos_furniture.cupcake", "Cupcake");
        text("item.reikos_furniture.berry_muffin", "Muffin aux baies");
        text("item.reikos_furniture.chocolate_ice_cream", "Glace au chocolat");
        text("item.reikos_furniture.berry_ice_cream", "Glace aux baies");
        text("item.reikos_furniture.melon_ice_cream", "Glace au melon");
        text("style.reikos_furniture.rustic", "Style rustique");
        text("style.reikos_furniture.modern", "Style moderne");
        text("style.reikos_furniture.royal", "Style royal");
        text("style.reikos_furniture.japanese", "Style japonais");
        text("style.reikos_furniture.medieval", "Style médiéval");
        text("style.reikos_furniture.victorian", "Style victorien");
        text("style.reikos_furniture.futuristic", "Style futuriste");
        text("style.reikos_furniture.beach", "Style maison de plage");

        String sub = "subtitles.reikos_furniture.";
        text(sub + "oven_ding", "Le minuteur du four sonne");
        text(sub + "cash_register", "La caisse enregistreuse sonne");
        text(sub + "steam_hiss", "La vapeur du sauna siffle");
        text(sub + "treadmill", "Le tapis de course ronronne");
        text(sub + "punch_thud", "Le sac de frappe encaisse un coup");
        text(sub + "basket_swish", "Le ballon passe dans le panier");
        text(sub + "arcade_blip", "Borne d'arcade bipe");
        text(sub + "blender", "Mixeur vrombit");
        text(sub + "coffee_brewing", "Café coule");
        text(sub + "doorbell", "Sonnette retentit");
        text(sub + "dryer_running", "Sèche-linge tourne");
        text(sub + "globe_spin", "Globe tourne");
        text(sub + "microwave_ding", "Micro-ondes bipe");
        text(sub + "sliding_door", "Porte coulissante glisse");
        text(sub + "toaster_pop", "Grille-pain saute");
        text(sub + "toilet_flush", "Chasse d'eau");
        text(sub + "toolbox_latch", "Loquet de boîte à outils");
        text(sub + "projector", "Un projecteur ronronne");
        text(sub + "popcorn_popping", "Le pop-corn éclate");
        text(sub + "pottery_wheel", "Un tour de potier tourne");
        text(sub + "sewing_machine", "Une machine à coudre cliquette");
        text(sub + "tv_static", "Télévision grésille");
        text(sub + "washer_running", "Lave-linge tourne");
        text(sub + "workbench_saw", "Scie coupe");
        single("control_panel", "Panneau de commande");
        single("lamp_timer", "Minuterie d'éclairage");
        single("motion_sensor", "Détecteur de mouvement");
        text("item.reikos_furniture.control_panel.tooltip",
                "Accroupi, clic droit sur des lampes, télés, projecteurs, rideaux, stores et interrupteurs pour les relier (%s reliés)");
        text("item.reikos_furniture.lamp_timer.tooltip",
                "Accroupi, clic droit sur des lampes, rideaux et stores pour les relier (%s reliés)");
        text("item.reikos_furniture.motion_sensor.tooltip", "Accroupi, clic droit sur des lampes pour les relier (%s reliées)");
        text("message.reikos_furniture.device_linked", "Relié (%s sur %s)");
        text("message.reikos_furniture.device_unlinked", "Détaché (%s sur %s)");
        text("message.reikos_furniture.device_full", "Commande déjà %s appareils sur %s");
        text("message.reikos_furniture.devices_too_far", "%s des appareils reliés sont à plus de %s blocs et ont été retirés");
        text("message.reikos_furniture.panel_empty", "Rien n'est encore relié à ce panneau");
        text("message.reikos_furniture.sensor_range", "Portée du détecteur : %s blocs");
        text("smarthome.reikos_furniture.lights", "Lumières (%s)");
        text("smarthome.reikos_furniture.screens", "Télé et projecteur (%s)");
        text("smarthome.reikos_furniture.coverings", "Rideaux et stores (%s)");
        text("smarthome.reikos_furniture.on", "Allumer");
        text("smarthome.reikos_furniture.off", "Éteindre");
        text("smarthome.reikos_furniture.open", "Ouvrir");
        text("smarthome.reikos_furniture.close", "Fermer");
        text("smarthome.reikos_furniture.scenes", "Ambiances");
        text("smarthome.reikos_furniture.movie_night", "Soirée cinéma");
        text("smarthome.reikos_furniture.good_morning", "Bonjour");
        text("smarthome.reikos_furniture.good_night", "Bonne nuit");
        text("smarthome.reikos_furniture.all_off", "Tout éteindre");
        text("smarthome.reikos_furniture.on_at", "Lumières allumées à %s");
        text("smarthome.reikos_furniture.off_at", "Lumières éteintes à %s");
        text("smarthome.reikos_furniture.timer_hint",
                "Les rideaux et stores reliés se ferment quand les lumières s'allument et s'ouvrent quand elles s'éteignent.");
        text("tooltip.reikos_furniture.devices", "Appareils reliés : %s");
        text("tooltip.reikos_furniture.timer", "Allumé de %s à %s");
        text("tooltip.reikos_furniture.sensor_range", "Portée : %s blocs");
        noun("neon_sign", "Enseigne néon", F);
        noun("doormat", "Paillasson", M);
        noun("shop_sign", "Enseigne suspendue", F);
        single("house_number_plate", "Plaque de numéro de maison");
        text("config.reikos_furniture.villagers_use_furniture", "Les villageois utilisent les meubles");
        noun("swing", "Balançoire", F);
        noun("slide", "Toboggan", M);
        noun("trampoline", "Trampoline", M);
        noun("sandbox", "Bac à sable", M);
        noun("seesaw", "Tape-cul", M);
        noun("picnic_table", "Table de pique-nique", F);
        noun("garden_gnome", "Nain de jardin", M);
        single("garden_fountain", "Fontaine de jardin");
        single("bird_bath", "Bain d'oiseaux");
        text("room.reikos_furniture.playground", "Aire de jeux et jardin");
        text("subtitles.reikos_furniture.slide", "Quelqu'un descend le toboggan");
        noun("feeding_trough", "Mangeoire", F);
        noun("saddle_rack", "Porte-selle", M);
        noun("stable_door", "Porte d'écurie", F);
        noun("nesting_box", "Pondoir", M);
        single("water_trough", "Abreuvoir");
        single("straw_bale", "Botte de paille");
        single("butter_churn", "Baratte");
        single("milk_can", "Bidon à lait");
        text("room.reikos_furniture.farm", "Ferme et écurie");
        text("subtitles.reikos_furniture.churn", "Une baratte cogne");
        text("item.reikos_furniture.butter", "Beurre");
        noun("potion_shelf", "Étagère à potions", F);
        noun("specimen_jar", "Bocal à spécimen", M);
        single("alembic", "Alambic");
        single("lab_bench", "Paillasse de laboratoire");
        single("telescope", "Télescope");
        single("star_chart", "Carte du ciel");
        single("moon_calendar", "Calendrier lunaire");
        single("plasma_lamp", "Lampe plasma");
        single("microscope", "Microscope");
        text("room.reikos_furniture.lab", "Laboratoire et observatoire");
        text("message.reikos_furniture.moon_phase", "La lune ce soir : %s");
        text("message.reikos_furniture.moon_phase.0", "Pleine lune");
        text("message.reikos_furniture.moon_phase.1", "Gibbeuse décroissante");
        text("message.reikos_furniture.moon_phase.2", "Dernier quartier");
        text("message.reikos_furniture.moon_phase.3", "Dernier croissant");
        text("message.reikos_furniture.moon_phase.4", "Nouvelle lune");
        text("message.reikos_furniture.moon_phase.5", "Premier croissant");
        text("message.reikos_furniture.moon_phase.6", "Premier quartier");
        text("message.reikos_furniture.moon_phase.7", "Gibbeuse croissante");
        text("advancements.reikos_furniture.smart_home.title", "Maison connectée");
        text("advancements.reikos_furniture.smart_home.description",
                "Lance une scène sur un panneau de contrôle qui commande dix appareils à la fois");
        text("advancements.reikos_furniture.bright_lights.title", "Néons brillants");
        text("advancements.reikos_furniture.bright_lights.description", "Écris quelque chose sur une enseigne néon");
        text("advancements.reikos_furniture.make_yourself_at_home.title", "Faites comme chez vous");
        text("advancements.reikos_furniture.make_yourself_at_home.description", "Regarde un villageois s'asseoir sur tes meubles");
        text("advancements.reikos_furniture.weee.title", "Youpiii !");
        text("advancements.reikos_furniture.weee.description", "Descends un toboggan");
        text("advancements.reikos_furniture.boing.title", "Boing !");
        text("advancements.reikos_furniture.boing.description", "Atterris sur un trampoline depuis huit blocs de haut et rebondis");
        text("advancements.reikos_furniture.farm_fresh.title", "Tout frais");
        text("advancements.reikos_furniture.farm_fresh.description", "Prends des œufs dans un pondoir");
        text("advancements.reikos_furniture.feeding_time.title", "L'heure du repas");
        text("advancements.reikos_furniture.feeding_time.description", "Vois des animaux tomber amoureux à une mangeoire");
        text("advancements.reikos_furniture.stargazer.title", "Astronome");
        text("advancements.reikos_furniture.stargazer.description", "Observe le ciel nocturne avec un télescope");
        text("advancements.reikos_furniture.mad_scientist.title", "Savant fou");
        text("advancements.reikos_furniture.mad_scientist.description", "Prépare une potion dans un alambic");
        noun("elevator", "Ascenseur", M);
        text("subtitles.reikos_furniture.elevator", "L'ascenseur sonne");
        text("config.reikos_furniture.pets_use_furniture", "Les animaux utilisent les meubles");
        noun("hive_box", "Ruche à cadres", F);
        noun("flower_cart", "Charrette à fleurs", F);
        noun("honey_shelf", "Étagère à miel", F);
        single("honey_extractor", "Extracteur de miel");
        single("candle_maker", "Fabrique de bougies");
        single("candelabra", "Candélabre");
        single("bee_smoker", "Enfumoir");
        text("room.reikos_furniture.apiary", "Rucher et chandellerie");
        text("subtitles.reikos_furniture.extractor", "Un extracteur de miel tourne");
        noun("school_desk", "Pupitre", M);
        noun("teachers_desk", "Bureau du professeur", M);
        noun("cubby_shelf", "Étagère à casiers", F);
        single("blackboard", "Tableau noir");
        single("whiteboard", "Tableau blanc");
        single("abacus", "Boulier");
        single("school_bell", "Sonnerie d'école");
        single("pencil_cup", "Pot à crayons");
        single("abc_poster", "Affiche de l'alphabet");
        text("room.reikos_furniture.school", "Classe et école");
        text("subtitles.reikos_furniture.school_bell", "La sonnerie de l'école retentit");
        noun("medical_bed", "Lit médicalisé", M);
        noun("privacy_screen", "Paravent", M);
        single("first_aid_cabinet", "Armoire à pharmacie");
        single("xray_lightbox", "Négatoscope");
        single("iv_stand", "Pied à perfusion");
        single("wheelchair", "Fauteuil roulant");
        single("eye_chart", "Tableau d'acuité visuelle");
        single("doctors_scale", "Balance médicale");
        text("room.reikos_furniture.clinic", "Clinique");
        noun("ships_wheel", "Barre à roue", F);
        noun("captains_chair", "Fauteuil de capitaine", M);
        single("treasure_chest", "Coffre au trésor");
        single("porthole", "Hublot");
        single("ship_lantern", "Lanterne de navire");
        single("anchor", "Ancre");
        single("lifebuoy", "Bouée de sauvetage");
        single("rope_coil", "Rouleau de corde");
        single("ship_in_a_bottle", "Bateau en bouteille");
        single("sea_chart", "Carte marine");
        text("room.reikos_furniture.harbor", "Cabine et port");
        text("subtitles.reikos_furniture.ships_wheel", "La barre tourne");
        text("catalog.reikos_furniture.handbook", "Mode d'emploi");
        text("catalog.reikos_furniture.handbook_hint", "Choisissez un sujet pour découvrir comment ça marche.");
        text("catalog.reikos_furniture.handbook_back", "‹ Tous les sujets");
        text("catalog.reikos_furniture.handbook.sitting.title", "Sièges et lits");
        text("catalog.reikos_furniture.handbook.sitting.text",
                "Faites un clic droit sur un siège, la main vide, pour vous asseoir, et accroupissez-vous pour vous "
                + "lever. Chaque siège accueille un seul joueur. Les lits, lits superposés, tentes, sacs de couchage "
                + "et hamacs fonctionnent comme les lits du jeu de base : dormez jusqu'au matin et définissez votre "
                + "point d'apparition. Les canapés tournés dans le même sens s'assemblent en un long canapé, et les "
                + "tables du même bois en une grande table.");
        text("catalog.reikos_furniture.handbook.placing.title", "Placer les meubles");
        text("catalog.reikos_furniture.handbook.placing.text",
                "Quand vous tenez un meuble, un aperçu transparent montre où il ira et dans quel sens il sera "
                + "tourné, et devient rouge là où il n'a pas la place. Appuyez sur R pour le tourner d'un quart de "
                + "tour avant de le placer (accroupi et R : dans l'autre sens). Les meubles muraux s'orientent selon "
                + "le mur. La plupart des meubles peuvent être placés sous l'eau.");
        text("catalog.reikos_furniture.handbook.hammer.title", "Marteau");
        text("catalog.reikos_furniture.handbook.hammer.text",
                "Faites un clic droit sur un meuble posé avec le marteau de menuisier pour le tourner dans le sens "
                + "horaire, ou accroupissez-vous et faites un clic droit pour le tourner dans l'autre sens. Les "
                + "meubles de deux blocs de haut tournent en entier. Les lits, les portes et les meubles qui "
                + "n'auraient plus la place une fois tournés restent tels quels.");
        text("catalog.reikos_furniture.handbook.dolly.title", "Diable");
        text("catalog.reikos_furniture.handbook.dolly.text",
                "Faites un clic droit sur un meuble de rangement avec le diable de déménagement pour le soulever "
                + "avec tout son contenu, puis faites un clic droit là où vous le voulez. Il est reposé face à vous, "
                + "contenu compris. Un coffre-fort ou un coffre au trésor ne se laisse déplacer que par son "
                + "propriétaire.");
        text("catalog.reikos_furniture.handbook.repaint.title", "Peinture et teinte");
        text("catalog.reikos_furniture.handbook.repaint.text",
                "Accroupissez-vous et faites un clic droit sur un meuble posé avec des planches d'un autre bois pour "
                + "le refaire dans ce bois, avec une teinture ou de la laine pour changer la couleur de son tissu, ou "
                + "avec le matériau d'un style pour lui donner ce style. Il conserve son orientation et ce qu'il "
                + "contient. Pour teinter un meuble en bois, faites un clic droit dessus avec une teinture en étant "
                + "accroupi ; une éponge retire la teinte.");
        text("catalog.reikos_furniture.handbook.workbench.title", "Établi de menuiserie");
        text("catalog.reikos_furniture.handbook.workbench.text",
                "L'établi de menuiserie fonctionne comme un tailleur de pierre : placez des planches de n'importe "
                + "quel bois dans la case de gauche, cliquez sur un meuble et récupérez-le (Maj+clic pour en fabriquer "
                + "autant que les planches le permettent). Il fabrique dans ce bois tous les meubles entièrement en "
                + "bois. Les meubles qui demandent d'autres matériaux se fabriquent sur un établi.");
        text("catalog.reikos_furniture.handbook.catalog.title", "Ce catalogue");
        text("catalog.reikos_furniture.handbook.catalog.text",
                "Choisissez une section à gauche et cliquez sur un meuble pour voir sa recette ; faites défiler sur "
                + "la recette pour voir ses autres bois et couleurs. « Fabriquer » le crée avec ce que contient votre "
                + "inventaire (Maj : autant que possible). Recherchez par nom, pièce ou style, marquez vos favoris "
                + "d'une étoile et ajoutez des meubles à la liste de courses pour voir tous les matériaux nécessaires.");
        text("catalog.reikos_furniture.handbook.blueprints.title", "Plans de pièce");
        text("catalog.reikos_furniture.handbook.blueprints.text",
                "Avec un plan de pièce, faites un clic droit sur deux coins opposés d'une pièce pour copier ses "
                + "meubles, puis faites un clic droit là où la copie doit aller : un aperçu s'affiche d'abord, et R le "
                + "tourne. En mode Survie, le plan utilise les meubles de votre inventaire et vous indique ce qui "
                + "manque. Accroupissez-vous et faites un clic droit dans le vide pour effacer le plan.");
        text("catalog.reikos_furniture.handbook.light_switches.title", "Interrupteurs");
        text("catalog.reikos_furniture.handbook.light_switches.text",
                "Tenez un interrupteur, accroupissez-vous et faites un clic droit sur des lampes pour les relier "
                + "(jusqu'à 32 lampes dans un rayon de 32 blocs), puis posez l'interrupteur sur un mur. Faites un clic "
                + "droit dessus pour éteindre toutes ses lampes, ou pour les allumer si elles sont toutes éteintes. "
                + "Toutes les lampes du mod peuvent être reliées.");
        text("catalog.reikos_furniture.handbook.smart_home.title", "Maison connectée");
        text("catalog.reikos_furniture.handbook.smart_home.text",
                "Reliez des lampes, la télévision, le projecteur et des rideaux, stores ou volets à un panneau de "
                + "commande, une minuterie d'éclairage ou un détecteur de mouvement, de la même façon qu'à un "
                + "interrupteur. Le panneau de commande les pilote tous depuis un seul écran, avec des ambiances comme "
                + "Soirée cinéma et Bonne nuit. La minuterie suit l'heure de la journée, et le détecteur de mouvement "
                + "allume les lampes tant que quelqu'un est à proximité.");
        text("catalog.reikos_furniture.handbook.signs.title", "Enseignes, tableaux");
        text("catalog.reikos_furniture.handbook.signs.text",
                "Faites un clic droit sur une enseigne néon, un paillasson, une plaque de numéro de maison, une "
                + "enseigne suspendue, un tableau noir ou un tableau blanc pour écrire dessus. Côte à côte sur un mur, "
                + "les enseignes néon d'une même couleur et les tableaux d'un même type s'assemblent en une seule "
                + "longue enseigne, avec le texte sur toute la rangée. Accroupissez-vous et faites un clic droit sur "
                + "une enseigne néon, ou utilisez de la redstone, pour l'allumer et l'éteindre.");
        text("catalog.reikos_furniture.handbook.appliances.title", "Appareils");
        text("catalog.reikos_furniture.handbook.appliances.text",
                "La cuisinière et le micro-ondes cuisent les aliments comme un fumoir. Les appareils qui préparent à "
                + "manger et à boire, de la cafetière à la fabrique de bougies, se mettent en marche dès que ce que "
                + "vous y mettez forme une recette : faites un clic droit dessus avec chaque ingrédient, et le "
                + "résultat sort quand il est prêt. Dans ce catalogue, la page de chaque objet indique comment il se "
                + "fabrique.");
        text("catalog.reikos_furniture.handbook.villagers.title", "Villageois");
        text("catalog.reikos_furniture.handbook.villagers.text",
                "Quand ils ont le temps, les villageois vont vers les chaises, bancs et canapés proches et s'y "
                + "assoient un moment : à une table à l'heure du rassemblement, et le soir devant une télévision "
                + "allumée. Ils se lèvent quand un joueur veut la place. L'ébéniste travaille à l'établi de menuiserie "
                + "et vend des meubles.");
        text("catalog.reikos_furniture.handbook.pets.title", "Animaux");
        text("catalog.reikos_furniture.handbook.pets.text",
                "Les chats et les chiens apprivoisés font la sieste dans les paniers pour animaux à proximité, et "
                + "aussi sur les canapés et les lits (un réglage du serveur peut les limiter aux paniers). Ils restent "
                + "près de leur propriétaire quand il est là et ne prennent jamais une place déjà occupée. Les animaux "
                + "blessés mangent dans une gamelle remplie de viande ou de poisson, et guérissent.");
        text("catalog.reikos_furniture.handbook.mail.title", "Courrier");
        text("catalog.reikos_furniture.handbook.mail.text",
                "Une boîte aux lettres appartient à celui qui la pose. N'importe qui peut s'en servir pour envoyer "
                + "jusqu'à neuf objets à son propriétaire, ou à un autre joueur qui a lui aussi une boîte aux lettres. "
                + "Le courrier attend pendant leur absence, chacune de leurs boîtes aux lettres l'affiche, et le "
                + "drapeau rouge se lève quand il y a du courrier.");
        text("catalog.reikos_furniture.handbook.elevator.title", "Ascenseurs");
        text("catalog.reikos_furniture.handbook.elevator.text",
                "Placez des blocs d'ascenseur les uns au-dessus des autres, avec deux blocs libres au-dessus de "
                + "chacun. Sautez sur un ascenseur pour monter jusqu'au prochain au-dessus, et accroupissez-vous pour "
                + "descendre jusqu'au prochain en dessous, à 32 blocs au maximum. Les ascenseurs de toutes les "
                + "couleurs fonctionnent ensemble.");
        text("catalog.reikos_furniture.handbook.playground.title", "Aire de jeux");
        text("catalog.reikos_furniture.handbook.playground.text",
                "Asseyez-vous sur une balançoire et elle monte de plus en plus haut. Grimpez à l'échelle du toboggan "
                + "et avancez sur la glissière pour descendre (accroupissez-vous pour rester en place). Les "
                + "trampolines vous font rebondir un peu plus haut à chaque fois, et y atterrir ne fait jamais mal ; "
                + "accroupissez-vous pour vous arrêter. On peut monter à deux sur un tape-cul, et un clic droit "
                + "construit un château de sable dans le bac à sable.");
        text("catalog.reikos_furniture.handbook.farm.title", "Ferme et écurie");
        text("catalog.reikos_furniture.handbook.farm.text",
                "Remplissez une mangeoire avec ce que mangent les animaux : les animaux blessés à proximité "
                + "guérissent, et les adultes qui ont un partenaire à côté se reproduisent comme si vous les aviez "
                + "nourris. Les poules pondent leurs œufs dans les pondoirs. Accroupissez-vous et faites un clic droit "
                + "sur une porte d'écurie pour n'en ouvrir que la moitié haute. Un bidon à lait contient quatre seaux "
                + "de lait.");
        text("catalog.reikos_furniture.handbook.lab.title", "Labo, observatoire");
        text("catalog.reikos_furniture.handbook.lab.text",
                "L'alambic fonctionne comme celui du jeu de base : toutes les potions s'y préparent, et les "
                + "entonnoirs le remplissent. Faites un clic droit sur un télescope pour regarder dedans ; la nuit, à "
                + "ciel ouvert, il vous indique la phase de la lune. Le calendrier lunaire suit la lune.");
        text("catalog.reikos_furniture.handbook.apiary.title", "Rucher");
        text("catalog.reikos_furniture.handbook.apiary.text",
                "Les ruches à cadres accueillent les abeilles comme les ruches du jeu de base : elles se remplissent "
                + "de miel, que l'on récolte avec des cisailles ou une fiole. L'extracteur de miel produit une fiole "
                + "de miel à partir de deux rayons de miel et d'une fiole, et la fabrique de bougies produit des "
                + "bougies à partir de rayon de miel et de ficelle (ajoutez une teinture pour des bougies de couleur).");
        text("catalog.reikos_furniture.handbook.classroom.title", "Salle de classe");
        text("catalog.reikos_furniture.handbook.classroom.text",
                "Écrivez trois lignes sur un tableau noir ou un tableau blanc ; des tableaux côte à côte forment un "
                + "seul grand tableau. Un pupitre est à la fois un siège et un bureau. La sonnerie d'école retentit "
                + "quand vous cliquez dessus ou lui envoyez une impulsion de redstone, et les boules du boulier "
                + "glissent quand vous cliquez dessus.");
        text("catalog.reikos_furniture.handbook.clinic.title", "Clinique");
        text("catalog.reikos_furniture.handbook.clinic.text",
                "Asseyez-vous dans un lit médicalisé quand vous êtes blessé et vous obtenez l'effet Régénération "
                + "jusqu'à ce que vous soyez rétabli. Les villageois laissent les lits aux patients. Le négatoscope "
                + "est une lampe, et les paravents et les pieds à perfusion font deux blocs de haut.");
        text("catalog.reikos_furniture.handbook.harbor.title", "Cabine de navire");
        text("catalog.reikos_furniture.handbook.harbor.text",
                "Faites un clic droit sur une barre à roue pour la faire tourner. Le coffre au trésor est un "
                + "coffre-fort : seul le joueur qui l'a posé peut l'ouvrir ou le casser. Cliquez sur un hublot pour "
                + "l'ouvrir, et allumez ou éteignez la lanterne de navire comme n'importe quelle lampe.");
        text("advancements.reikos_furniture.going_up.title", "Ça monte !");
        text("advancements.reikos_furniture.going_up.description", "Prends un ascenseur");
        text("advancements.reikos_furniture.cat_nap.title", "Petite sieste");
        text("advancements.reikos_furniture.cat_nap.description", "Regarde ton animal faire la sieste sur les meubles");
        text("advancements.reikos_furniture.busy_bee.title", "Abeille travailleuse");
        text("advancements.reikos_furniture.busy_bee.description", "Récolte le miel d'une ruche à cadres pleine");
        text("advancements.reikos_furniture.teachers_pet.title", "Chouchou de la maîtresse");
        text("advancements.reikos_furniture.teachers_pet.description", "Écris sur un tableau noir ou un tableau blanc");
        text("advancements.reikos_furniture.doctors_orders.title", "Ordre du médecin");
        text("advancements.reikos_furniture.doctors_orders.description", "Guéris dans un lit médicalisé");
        text("advancements.reikos_furniture.ahoy.title", "Ohé du bateau !");
        text("advancements.reikos_furniture.ahoy.description", "Fais tourner une barre à roue");
    }

    private void painting(String id, String title) {
        text("painting.reikos_furniture." + id + ".title", title);
        text("painting.reikos_furniture." + id + ".author", "Reiko's Furniture");
    }

    @Override
    public String locale() {
        return "fr_fr";
    }

    @Override
    public String oakWord() {
        return "chêne";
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
