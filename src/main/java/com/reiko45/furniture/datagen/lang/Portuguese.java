package com.reiko45.furniture.datagen.lang;

import static com.reiko45.furniture.datagen.lang.Grammar.Gender.F;
import static com.reiko45.furniture.datagen.lang.Grammar.Gender.M;

import com.reiko45.furniture.core.Style;
import java.util.EnumMap;
import java.util.Map;

/** Portuguese (Brazil). Names are in title case, like Minecraft's own Brazilian Portuguese names. */
public class Portuguese extends RomanceGrammar {
    private static final String[] WOODS_M = {"de Carvalho", "de Abeto", "de Bétula", "da Selva", "de Acácia",
            "de Carvalho Escuro", "de Mangue", "de Cerejeira", "de Bambu", "Carmesim", "Distorcido"};
    private static final String[] WOODS_F = {"de Carvalho", "de Abeto", "de Bétula", "da Selva", "de Acácia",
            "de Carvalho Escuro", "de Mangue", "de Cerejeira", "de Bambu", "Carmesim", "Distorcida"};
    private static final String[] COLORS_M = {"Branco", "Laranja", "Magenta", "Azul-Claro", "Amarelo", "Verde-Limão", "Rosa",
            "Cinza", "Cinza-Claro", "Ciano", "Roxo", "Azul", "Marrom", "Verde", "Vermelho", "Preto"};
    private static final String[] COLORS_F = {"Branca", "Laranja", "Magenta", "Azul-Clara", "Amarela", "Verde-Limão", "Rosa",
            "Cinza", "Cinza-Clara", "Ciano", "Roxa", "Azul", "Marrom", "Verde", "Vermelha", "Preta"};
    private static final Map<Style, String[]> STYLES = new EnumMap<>(Map.of(
            Style.RUSTIC, new String[] {"Rústico", "Rústica"},
            Style.MODERN, new String[] {"Moderno", "Moderna"},
            Style.ROYAL, new String[] {"Real", "Real"},
            Style.JAPANESE, new String[] {"Japonês", "Japonesa"},
            Style.MEDIEVAL, new String[] {"Medieval", "Medieval"},
            Style.VICTORIAN, new String[] {"Vitoriano", "Vitoriana"},
            Style.FUTURISTIC, new String[] {"Futurista", "Futurista"},
            Style.BEACH, new String[] {"Praiano", "Praiana"}));

    public Portuguese() {
        noun("bar_counter", "Balcão de Bar", M);
        noun("baseboard", "Rodapé", M);
        noun("bed", "Cama", F);
        noun("bench", "Banco", M);
        noun("book_stand", "Suporte de Livro", M);
        noun("bookshelf", "Estante de Livros", F);
        noun("bunk_bed", "Beliche", M);
        noun("cat_tree", "Arranhador para Gatos", M);
        noun("changing_table", "Trocador", M);
        noun("coffee_table", "Mesa de Centro", F);
        noun("counter", "Bancada", F);
        noun("crib", "Berço", M);
        noun("crown_molding", "Moldura de Teto", F);
        noun("cutting_board", "Tábua de Corte", F);
        noun("desk", "Escrivaninha", F);
        noun("dining_chair", "Cadeira de Jantar", F);
        noun("dining_table", "Mesa de Jantar", F);
        noun("dresser", "Cômoda", F);
        noun("filing_cabinet", "Arquivo", M);
        noun("floor_lamp", "Luminária de Chão", F);
        noun("french_door", "Porta Francesa", F);
        noun("garden_bench", "Banco de Jardim", M);
        noun("glass_cupboard", "Cristaleira", F);
        noun("glass_upper_cabinet", "Armário Aéreo de Vidro", M);
        noun("globe", "Globo Terrestre", M);
        noun("kids_chair", "Cadeira Infantil", F);
        noun("kids_table", "Mesa Infantil", F);
        noun("kitchen_island", "Ilha de Cozinha", F);
        noun("laundry_basket", "Cesto de Roupa", M);
        noun("library_ladder", "Escada de Biblioteca", F);
        noun("mirror", "Espelho", M);
        noun("nightstand", "Criado-Mudo", M);
        noun("parquet", "Parquete", M);
        noun("parquet_slab", "Laje de Parquete", F);
        noun("patio_chair", "Cadeira de Jardim", F);
        noun("patio_table", "Mesa de Jardim", F);
        noun("pegboard", "Painel Perfurado", M);
        noun("piano", "Piano", M);
        noun("piano_bench", "Banqueta de Piano", F);
        noun("picture_frame", "Porta-Retrato", M);
        noun("planter_box", "Floreira", F);
        noun("pool_table", "Mesa de Sinuca", F);
        noun("record_player", "Toca-Discos", M);
        noun("rocking_horse", "Cavalinho de Balanço", M);
        noun("shutters", "Veneziana", F);
        noun("sideboard", "Aparador", M);
        noun("sink", "Pia", F);
        noun("sliding_door", "Porta de Correr", F);
        noun("table_lamp", "Abajur", M);
        noun("tall_bookcase", "Estante Alta", F);
        noun("toy_chest", "Baú de Brinquedos", M);
        noun("tv_stand", "Rack de TV", M);
        noun("upper_cabinet", "Armário Aéreo", M);
        noun("vanity", "Penteadeira", F);
        noun("wall_clock", "Relógio de Parede", M);
        noun("wall_lamp", "Arandela", F);
        noun("wall_shelf", "Prateleira de Parede", F);
        noun("wardrobe", "Guarda-Roupa", M);
        noun("window", "Janela", F);
        noun("wine_rack", "Adega", F);
        noun("workshop_bench", "Bancada de Trabalho", F);
        noun("writing_desk", "Secretária", F);
        noun("plant_stand", "Suporte para Plantas", M);
        noun("window_flower_box", "Floreira de Janela", F);
        noun("garden_shed_cabinet", "Armário de Jardim", M);
        noun("growing_pot", "Vaso de Cultivo", M);
        noun("hanging_planter", "Vaso Suspenso", M);
        noun("speaker", "Caixa de Som", F);
        noun("recliner", "Poltrona Reclinável", F);
        noun("easel", "Cavalete", M);
        noun("vase", "Vaso Decorativo", M);
        noun("floor_cushion", "Almofada de Chão", F);
        noun("paint_pots", "Tinta", F);
        noun("present", "Presente", M);
        noun("stocking", "Meia de Natal", F);
        noun("concrete_table", "Mesa de Concreto", F);
        noun("concrete_bench", "Banco de Concreto", M);
        noun("concrete_counter", "Bancada de Concreto", F);
        noun("concrete_planter", "Floreira de Concreto", F);
        noun("mailbox", "Caixa de Correio", F);
        noun("cake_display_case", "Vitrine de Bolos", F);
        noun("bakery_shelf", "Prateleira de Padaria", F);
        noun("booth_seat", "Banco Estofado", M);
        noun("bistro_table", "Mesa de Bistrô", F);
        noun("bistro_chair", "Cadeira de Bistrô", F);
        noun("stand_mixer", "Batedeira", F);
        noun("sauna_bench", "Banco de Sauna", M);
        noun("massage_table", "Maca de Massagem", F);
        noun("sun_lounger", "Espreguiçadeira", F);
        noun("parasol", "Guarda-Sol", M);
        noun("pool_float", "Boia", F);
        noun("tent", "Barraca", F);
        noun("sleeping_bag", "Saco de Dormir", M);
        noun("hammock", "Rede", F);
        noun("camp_chair", "Cadeira de Camping", F);
        noun("log_bench", "Banco de Tronco", M);
        noun("rocking_chair", "Cadeira de Balanço", F);
        noun("cooler", "Caixa Térmica", F);
        noun("lantern_post", "Poste de Lampião", M);
        noun("firewood_rack", "Suporte de Lenha", M);
        noun("punching_bag", "Saco de Pancada", M);
        noun("yoga_mat", "Tapete de Ioga", M);
        noun("sports_locker", "Armário de Vestiário", M);
        noun("trophy_shelf", "Prateleira de Troféus", F);
        noun("armchair", "Poltrona", F);
        noun("baby_mobile", "Móbile", M);
        noun("bar_stool", "Banqueta de Bar", F);
        noun("blinds", "Persiana", F);
        noun("curtains", "Cortina", F);
        noun("feeding_bowl", "Comedouro", M);
        noun("gaming_chair", "Cadeira Gamer", F);
        noun("office_chair", "Cadeira de Escritório", F);
        noun("oil_drum", "Tambor de Óleo", M);
        noun("pendant_lamp", "Luminária Pendente", F);
        noun("pet_bed", "Caminha de Pet", F);
        noun("rug", "Tapete", M);
        noun("sofa", "Sofá", M);
        noun("toolbox", "Caixa de Ferramentas", F);
        noun("towel_rack", "Toalheiro", M);
        noun("wallpaper", "Papel de Parede", M);

        single("light_switch", "Interruptor de Luz");
        // Stone, copper and wrought-iron furniture.
        String[][] stones = {{"white_marble", "de Mármore Branco"}, {"black_marble", "de Mármore Preto"}, {"quartz", "de Quartzo"},
                {"blackstone", "de Pedra-Negra"}, {"stone_brick", "de Tijolos de Pedra"}};
        String[][] stonePieces = {{"dining_table", "Mesa de Jantar"}, {"bench", "Banco"}, {"coffee_table", "Mesa de Centro"},
                {"counter", "Bancada"}, {"planter", "Floreira"}};
        for (String[] stone : stones) {
            for (String[] piece : stonePieces) {
                single(stone[0] + "_" + piece[0], piece[1] + " " + stone[1]);
            }
        }
        String[][] copperPieces = {{"lamp", "Luminária de Cobre"}, {"table", "Mesa de Cobre"}, {"chair", "Cadeira de Cobre"}};
        String[][] ages = {{"", ""}, {"exposed_", " Exposto"}, {"weathered_", " Desgastado"}, {"oxidized_", " Oxidado"}};
        for (String[] piece : copperPieces) {
            for (String[] age : ages) {
                single(age[0] + "copper_" + piece[0], piece[1] + age[1]);
                single("waxed_" + age[0] + "copper_" + piece[0], piece[1] + age[1] + " Encerado");
            }
        }
        single("wrought_iron_garden_chair", "Cadeira de Jardim de Ferro Forjado");
        single("wrought_iron_garden_table", "Mesa de Jardim de Ferro Forjado");
        single("wrought_iron_bench", "Banco de Ferro Forjado");
        single("wrought_iron_lamp_post", "Poste de Luz de Ferro Forjado");
        single("christmas_tree", "Árvore de Natal");
        single("warm_string_lights", "Pisca-Pisca Branco Quente");
        single("colorful_string_lights", "Pisca-Pisca Colorido");
        single("wreath", "Guirlanda de Natal");
        single("snow_globe", "Globo de Neve");
        single("gravestone", "Lápide");
        single("fake_cobweb", "Teia de Aranha Falsa");
        single("hanging_bats", "Morcegos Pendurados");
        single("candy_bowl", "Pote de Doces");
        single("witch_cauldron", "Caldeirão de Bruxa");
        single("canvas", "Tela de Pintura");
        single("pottery_wheel", "Torno de Oleiro");
        single("terracotta_vase", "Vaso Decorativo de Terracota");
        single("sewing_machine", "Máquina de Costura");
        single("oven", "Forno");
        single("ice_cream_maker", "Máquina de Sorvete");
        single("cash_register", "Caixa Registradora");
        single("cake_stand", "Suporte de Bolo");
        single("hot_tub", "Banheira de Hidromassagem");
        single("sauna_heater", "Aquecedor de Sauna");
        single("pool_ladder", "Escada de Piscina");
        single("diving_board", "Trampolim");
        single("campfire_grill", "Grelha de Fogueira");
        single("wood_stove", "Fogão a Lenha");
        single("mounted_antlers", "Chifres de Parede");
        single("treadmill", "Esteira");
        single("exercise_bike", "Bicicleta Ergométrica");
        single("weight_bench", "Banco de Supino");
        single("dumbbell_rack", "Suporte de Halteres");
        single("gold_trophy", "Troféu de Ouro");
        single("silver_trophy", "Troféu de Prata");
        single("bronze_trophy", "Troféu de Bronze");
        single("basketball_hoop", "Cesta de Basquete");
        single("projector_screen", "Tela de Projeção");
        single("projector", "Projetor");
        single("popcorn_machine", "Máquina de Pipoca");
        single("movie_poster", "Pôster de Filme");
        single("terracotta_growing_pot", "Vaso de Cultivo de Terracota");
        single("aquarium", "Aquário");
        single("arcade_cabinet", "Fliperama");
        single("bathroom_cabinet", "Armário de Banheiro");
        single("bathroom_sink", "Pia de Banheiro");
        single("bathtub", "Banheira");
        single("bird_cage", "Gaiola");
        single("blender", "Liquidificador");
        single("ceiling_light", "Luminária de Teto");
        single("chalkboard", "Quadro-Negro");
        single("chandelier", "Lustre");
        single("coffee_machine", "Cafeteira");
        single("computer", "Computador");
        single("dartboard", "Alvo de Dardos");
        single("desk_lamp", "Luminária de Mesa");
        single("doorbell", "Campainha");
        single("drum_kit", "Bateria");
        single("dryer", "Secadora");
        single("espresso_machine", "Máquina de Espresso");
        single("fireplace", "Lareira");
        single("fridge", "Geladeira");
        single("furniture_workbench", "Bancada de Marcenaria");
        single("grill", "Churrasqueira");
        single("metal_shelving", "Estante de Metal");
        single("microwave", "Micro-ondas");
        single("plate", "Prato");
        single("reading_lamp", "Luminária de Leitura");
        single("safe", "Cofre");
        single("shower", "Chuveiro");
        single("stove", "Fogão");
        single("toaster", "Torradeira");
        single("toilet", "Vaso Sanitário");
        single("trash_can", "Lixeira");
        single("tv", "Televisão");
        single("washing_machine", "Máquina de Lavar");
        single("white_tiles", "Azulejos Brancos");
        single("black_tiles", "Azulejos Pretos");
        single("checkered_tiles", "Azulejos Xadrez");
        single("blue_tiles", "Azulejos Azuis");
        single("green_tiles", "Azulejos Verdes");
        single("terracotta_tiles", "Azulejos de Terracota");
        single("marble_tiles", "Azulejos de Mármore");
        single("hexagon_tiles", "Azulejos Hexagonais");

        String adv = "advancements.reikos_furniture.";
        text(adv + "root.title", "Reiko's Furniture");
        text(adv + "root.description", "Faça seu primeiro móvel");
        text(adv + "woodworker.title", "Marceneiro");
        text(adv + "woodworker.description", "Faça uma Bancada de Marcenaria. Ela vem com um catálogo de móveis");
        text(adv + "take_a_seat.title", "Sente-se");
        text(adv + "take_a_seat.description", "Sente-se em uma cadeira, um sofá ou uma banqueta");
        text(adv + "coffee_break.title", "Pausa para o Café");
        text(adv + "coffee_break.description", "Tome uma bebida feita com um eletrodoméstico da cozinha ou do bar");
        text(adv + "home_sweet_home.title", "Lar, Doce Lar");
        text(adv + "home_sweet_home.description", "Tenha um móvel de cada cômodo");
        text(adv + "interior_designer.title", "Designer de Interiores");
        text(adv + "interior_designer.description", "Gire um móvel com um martelo");
        text(adv + "heavy_lifting.title", "Peso Pesado");
        text(adv + "heavy_lifting.description", "Mova um móvel de armazenamento com um carrinho de mudança, com tudo dentro");
        text(adv + "a_matter_of_style.title", "Questão de Estilo");
        text(adv + "a_matter_of_style.description", "Faça um móvel de um estilo");
        text(adv + "style_icon.title", "Ícone de Estilo");
        text(adv + "style_icon.description", "Tenha um móvel de cada um dos oito estilos");
        text(adv + "youve_got_mail.title", "Você Tem Correio");
        text(adv + "youve_got_mail.description", "Receba um pacote na sua caixa de correio");
        text(adv + "let_there_be_light.title", "Faça-se a Luz");
        text(adv + "let_there_be_light.description", "Conecte cinco luminárias a um interruptor");
        text(adv + "movie_night.title", "Noite de Cinema");
        text(adv + "movie_night.description", "Assista a um filme de uma poltrona reclinável");
        text(adv + "the_artist.title", "O Artista");
        text(adv + "the_artist.description", "Assine uma pintura");
        text(adv + "green_thumb.title", "Mão Verde");
        text(adv + "green_thumb.description", "Faça uma planta crescer por completo num vaso de cultivo");
        text(adv + "deck_the_halls.title", "Clima de Natal");
        text(adv + "deck_the_halls.description", "Acenda uma árvore de Natal");
        text(adv + "a_fresh_coat.title", "Uma Nova Demão");
        text(adv + "a_fresh_coat.description", "Pinte de novo ou tinja um móvel");
        text(adv + "copper_age.title", "Idade do Cobre");
        text(adv + "copper_age.description", "Obtenha um móvel de cobre encerado");
        text(adv + "fresh_from_the_oven.title", "Saído do Forno");
        text(adv + "fresh_from_the_oven.description", "Asse algo em um forno");
        text(adv + "spa_day.title", "Dia de Spa");
        text(adv + "spa_day.description", "Relaxe em uma banheira de hidromassagem borbulhando");
        text(adv + "happy_camper.title", "Campista Feliz");
        text(adv + "happy_camper.description", "Durma em uma barraca");
        text(adv + "no_pain_no_gain.title", "Sem Dor, Sem Ganho");
        text(adv + "no_pain_no_gain.description", "Termine um treino em um aparelho de academia");
        text(adv + "master_plan.title", "Plano Mestre");
        text(adv + "master_plan.description", "Construa um cômodo a partir de uma planta de cômodo");
        text(adv + "tickling_the_ivories.title", "Ao Piano");
        text(adv + "tickling_the_ivories.description", "Toque uma nota em um piano");
        text(adv + "bullseye.title", "Na Mosca!");
        text(adv + "bullseye.description", "Faça 50 pontos com um dardo");
        text(adv + "high_score.title", "Recorde");
        text(adv + "high_score.description", "Faça 9000 pontos ou mais em um fliperama");
        text(adv + "fresh_laundry.title", "Roupa Limpa");
        text(adv + "fresh_laundry.description", "Tire a tinta de algo em uma máquina de lavar");
        text(adv + "good_boy.title", "Quem é um Bom Garoto?");
        text(adv + "good_boy.description", "Faça seu pet comer de um comedouro");
        text(adv + "valued_customer.title", "Cliente Especial");
        text(adv + "valued_customer.description", "Compre móveis de um Moveleiro");

        text("catalog.reikos_furniture.extras", "Ferramentas e Comida");
        text("catalog.reikos_furniture.hint", "Escolha uma seção à esquerda e clique em um móvel para ver como é feito. "
                + "Role sobre a receita para ver suas outras madeiras e cores.");
        text("catalog.reikos_furniture.made_in", "Feito em: %s");
        text("catalog.reikos_furniture.no_recipe", "Não pode ser fabricado");
        text("catalog.reikos_furniture.pieces", "%s móveis");
        text("catalog.reikos_furniture.variants", "Variante %s de %s");
        text("catalog.reikos_furniture.craft", "Fabricar");
        text("catalog.reikos_furniture.craft_all", "Fabricar Tudo");
        text("catalog.reikos_furniture.missing", "Você não tem os materiais para isto");
        text("catalog.reikos_furniture.search", "Pesquisar…");
        text("catalog.reikos_furniture.search_results", "Pesquisa: %s");
        text("catalog.reikos_furniture.favorites", "★ Favoritos");
        text("catalog.reikos_furniture.shopping_list", "Lista de Compras");
        text("catalog.reikos_furniture.favorite_add", "Adicionar aos favoritos");
        text("catalog.reikos_furniture.favorite_remove", "Remover dos favoritos");
        text("catalog.reikos_furniture.list_add", "+ Lista");
        text("catalog.reikos_furniture.list_add_tip", "Pôr um na lista de compras (Shift: quatro)");
        text("catalog.reikos_furniture.list_remove", "− Lista");
        text("catalog.reikos_furniture.list_remove_tip", "Tirar um da lista de compras (Shift: todos)");
        text("catalog.reikos_furniture.materials", "Materiais Necessários");
        text("catalog.reikos_furniture.have", "Você tem %s de %s");
        text("catalog.reikos_furniture.more_materials", "…mais %s");
        text("catalog.reikos_furniture.list_empty", "A lista de compras está vazia. Escolha um móvel e clique em + Lista, ou segure uma planta de cômodo e clique em + Planta.");
        text("catalog.reikos_furniture.no_favorites", "Nenhum favorito ainda. Escolha um móvel e clique na estrela.");
        text("catalog.reikos_furniture.no_results", "Nada encontrado.");
        text("catalog.reikos_furniture.craft_list", "Fabricar o Que Der");
        text("catalog.reikos_furniture.clear_list", "Limpar");
        text("catalog.reikos_furniture.add_blueprint", "+ Planta");
        text("tooltip.reikos_furniture.progress", "Progresso: %s%%");
        text("tooltip.reikos_furniture.done_in", "Pronto em %s s");
        text("tooltip.reikos_furniture.owner", "Dono: %s");
        text("tooltip.reikos_furniture.mail", "Correio esperando: %s");
        text("tooltip.reikos_furniture.lamps", "Luminárias conectadas: %s");
        text("tooltip.reikos_furniture.fish", "Peixes: %s de %s");
        text("tooltip.reikos_furniture.growth", "Crescimento: %s de %s");
        text("tooltip.reikos_furniture.painting", "“%s”, por %s");
        text("config.jade.plugin_reikos_furniture.furniture", "Reiko's Furniture");
        text("config.waila.plugin_reikos_furniture.furniture", "Reiko's Furniture");
        text("catalog.reikos_furniture.workbench", "Bancada de Marcenaria: %s tábuas");

        String config = "config.reikos_furniture.";
        text(config + "appliance_speed", "Velocidade dos Eletrodomésticos");
        text(config + "dolly_carries_full_storage", "Carrinho Leva Móveis Cheios");
        text(config + "gameplay", "Jogabilidade");
        text(config + "laundry_cycle_seconds", "Ciclo de Lavagem (Segundos)");
        text(config + "modded_woods", "Madeiras de Outros Mods");
        text(config + "modded_woods.enabled", "Móveis em Madeiras de Outros Mods");
        text(config + "modded_woods.styles", "Estilos em Madeiras de Outros Mods");
        text(config + "safe_owner_only", "Cofres Só Abrem para o Dono");
        text(config + "village_workshop_weight", "Frequência de Oficinas nas Vilas");
        text(config + "furnished_house_weight", "Frequência de Casas Mobiliadas");
        text(config + "furniture_store_weight", "Frequência de Lojas de Móveis");
        text(config + "furnish_vanilla_houses", "Mobiliar as Casas das Vilas");
        text(config + "world", "Mundo");
        text(config + "display", "Exibição");
        text(config + "placement_preview", "Prévia de Colocação");
        text(config + "preview_opacity", "Opacidade da Prévia");
        text("key.categories.reikos_furniture", "Reiko's Furniture");
        text("key.reikos_furniture.turn", "Girar Móvel");
        text("message.reikos_furniture.turned", "Móvel girado em %s°");
        text("reikos_furniture.configuration.title", "Configurações do Reiko's Furniture");

        text("container.reikos_furniture.furniture_workbench", "Bancada de Marcenaria");
        text("container.reikos_furniture.furniture_workbench.cost", "Precisa de %s tábuas");
        text("container.reikos_furniture.microwave", "Micro-ondas");
        text("container.reikos_furniture.stove", "Fogão");
        text("emi.category.reikos_furniture.appliance", "Eletrodomésticos de Cozinha");
        text("emi.category.reikos_furniture.carpentry", "Bancada de Marcenaria");
        text("recipe_category.reikos_furniture.appliance", "Eletrodomésticos de Cozinha");
        text("recipe_category.reikos_furniture.carpentry", "Bancada de Marcenaria");
        text("recipe.reikos_furniture.appliance_time", "Leva %s s");
        text("entity.minecraft.villager.furniture_maker", "Moveleiro");
        text("entity.minecraft.villager.reikos_furniture.furniture_maker", "Moveleiro");

        String item = "item.reikos_furniture.";
        text(item + "coffee", "Café");
        text(item + "hot_cocoa", "Chocolate Quente");
        text(item + "fruit_smoothie", "Vitamina de Frutas");
        text(item + "toast", "Torrada");
        text(item + "espresso", "Café Espresso");
        text(item + "popcorn", "Pipoca");
        text(item + "latte", "Café com Leite");
        text(item + "furniture_catalog", "Catálogo de Móveis");
        text(item + "furniture_catalog.tooltip", "Todos os móveis, por cômodo e estilo");
        text(item + "hammer", "Martelo de Marceneiro");
        text(item + "hammer.tooltip", "Clique com o botão direito em um móvel para girá-lo (agachado: para o outro lado)");
        text(item + "light_switch.tooltip", "Agache e clique com o botão direito em luminárias para conectá-las (%s conectadas)");
        text(item + "watering_can", "Regador");
        text(item + "watering_can.water", "Água: %s/%s");
        text(item + "watering_can.tooltip", "Clique com o botão direito na água, numa pia ou numa banheira para enchê-lo e depois em plantas para regá-las (3×3)");
        text("message.reikos_furniture.watering_can_empty", "O regador está vazio");
        text("message.reikos_furniture.projector_no_screen", "Não há tela de projeção na frente da lente");
        text("block.reikos_furniture.present.full", "Tem algo dentro...");
        text("container.reikos_furniture.easel", "Pintura");
        text("container.reikos_furniture.easel.sign", "Assinar");
        text("container.reikos_furniture.easel.title", "Título");
        text("container.reikos_furniture.easel.fill", "Preencher");
        text("container.reikos_furniture.easel.brush", "Pincel");
        text("container.reikos_furniture.easel.signing", "Dê um título. Uma pintura assinada não pode mais ser alterada.");
        text("item.reikos_furniture.canvas.by", "por %s");
        text("item.reikos_furniture.canvas.unfinished", "Pintura inacabada");
        text("item.reikos_furniture.canvas.tooltip", "Coloque-a num cavalete para pintá-la");
        text("message.reikos_furniture.lamp_linked", "Luminária conectada ao interruptor (%s de %s)");
        text("message.reikos_furniture.lamp_unlinked", "Luminária desconectada do interruptor (%s de %s)");
        text("message.reikos_furniture.switch_full", "Este interruptor já controla %s de %s luminárias");
        text("container.reikos_furniture.mailbox", "Caixa de Correio de %s");
        text("container.reikos_furniture.mailbox.not_yours", "Só %s pode ler a correspondência desta caixa. Você pode enviar correspondência daqui.");
        text("container.reikos_furniture.mailbox.send_to", "Enviar para:");
        text("container.reikos_furniture.mailbox.send", "Enviar");
        text("message.reikos_furniture.mail_sent", "Enviado para %s");
        text("message.reikos_furniture.mail_partly_sent", "A caixa de correio de %s está cheia: o que não coube continua aqui");
        text("message.reikos_furniture.mail_no_mailbox", "%s não tem caixa de correio");
        text("message.reikos_furniture.mail_unknown_player", "Não há nenhum jogador chamado %s");
        text("message.reikos_furniture.mail_nothing", "Coloque o que quer enviar nos espaços abaixo do nome");
        text("message.reikos_furniture.mail_received", "Você tem correspondência de %s");
        text(item + "stain", "Tingimento: %s");
        text(item + "moving_dolly", "Carrinho de Mudança");
        text(item + "moving_dolly.tooltip", "Clique com o botão direito em um móvel de armazenamento para movê-lo com o conteúdo");
        text(item + "moving_dolly.carrying", "Levando: %s");
        text("item.reikos_furniture.room_blueprint", "Planta de Cômodo");
        text("item.reikos_furniture.room_blueprint.empty", "Clique com o botão direito em dois cantos para copiar os móveis entre eles");
        text("item.reikos_furniture.room_blueprint.corner", "Primeiro canto: %s, %s, %s");
        text("item.reikos_furniture.room_blueprint.pieces", "%s móveis, %s por %s blocos e %s de altura");
        text("item.reikos_furniture.room_blueprint.count", "%s× %s");
        text("item.reikos_furniture.room_blueprint.have", "(você tem %s)");
        text("item.reikos_furniture.room_blueprint.more", "…e mais %s");
        text("item.reikos_furniture.room_blueprint.build", "Clique com o botão direito para construí-la (R gira); agachado, clique no ar para apagá-la");
        text("message.reikos_furniture.blueprint_corner", "Primeiro canto marcado: agora clique com o botão direito no canto oposto");
        text("message.reikos_furniture.blueprint_too_big", "Grande demais: uma planta cabe até %s blocos em cada direção");
        text("message.reikos_furniture.blueprint_empty", "Não há móveis nessa área");
        text("message.reikos_furniture.blueprint_copied", "%s móveis copiados");
        text("message.reikos_furniture.blueprint_cleared", "Planta apagada");
        text("message.reikos_furniture.blueprint_built", "%s de %s móveis construídos.");
        text("message.reikos_furniture.blueprint_blocked", "%s não couberam.");
        text("message.reikos_furniture.blueprint_missing", "Faltando: %s");
        text("itemGroup.reikos_furniture", "Reiko's Furniture");
        text("itemGroup.reikos_furniture.styles", "Reiko's Furniture: Estilos");

        String message = "message.reikos_furniture.";
        text(message + "arcade_score", "Novo recorde: %s!");
        text(message + "bird_cage_empty", "Traga um papagaio no ombro para colocá-lo dentro");
        text(message + "clock_time", "São %s");
        text(message + "dart_score", "Você fez %s");
        text(message + "dolly_no_room", "Não há espaço para ele aqui");
        text(message + "dolly_not_empty", "Esvazie primeiro (o servidor não permite mover móveis cheios)");
        text(message + "dolly_not_storage", "O carrinho só leva móveis de armazenamento");
        text(message + "dolly_not_yours", "Este cofre não é seu");
        text(message + "hammer_cannot_turn", "Este móvel não pode ser girado com o martelo");
        text(message + "ladder_cannot_slide", "Não há onde apoiar ali");
        text(message + "laundry_busy", "Espere o ciclo terminar");
        text(message + "safe_locked", "Este cofre pertence a %s");

        painting("big_wave", "A Grande Onda");
        painting("cat", "Gato");
        painting("city_lights", "Luzes da Cidade");
        painting("fruit_bowl", "Fruteira");
        painting("lighthouse", "Farol");
        painting("meadow", "Prado");
        painting("mountains", "Montanhas");
        painting("night_hills", "Colinas à Noite");
        painting("sailboat", "Veleiro");
        painting("shapes", "Formas");
        painting("still_life", "Natureza-Morta");
        painting("sunset", "Pôr do Sol");

        String room = "room.reikos_furniture.";
        text(room + "bedroom", "Quarto");
        text(room + "kitchen", "Cozinha");
        text(room + "dining", "Sala de Jantar");
        text(room + "livingroom", "Sala de Estar");
        text(room + "bathroom", "Banheiro");
        text(room + "office", "Escritório");
        text(room + "outdoor", "Área Externa");
        text(room + "kids", "Quarto Infantil");
        text(room + "laundry", "Lavanderia");
        text(room + "music", "Sala de Música");
        text(room + "gameroom", "Sala de Jogos");
        text(room + "pets", "Cantinho do Pet");
        text(room + "decor", "Decoração");
        text(room + "garage", "Garagem");
        text(room + "library", "Biblioteca");
        text(room + "bar", "Bar em Casa");
        text(room + "nursery", "Quarto do Bebê e Hobbies");
        text(room + "greenhouse", "Estufa e Jardim");
        text(room + "theater", "Cinema em Casa");
        text(room + "studio", "Ateliê de Arte");
        text(room + "holiday", "Festas");
        text(room + "stone", "Pedra e Concreto");
        text(room + "metal", "Cobre e Ferro");
        text(room + "cafe", "Café & Padaria");
        text(room + "spa", "Spa & Piscina");
        text(room + "camping", "Camping & Cabana");
        text(room + "gym", "Academia & Esportes");
        text("message.reikos_furniture.workout_progress", "Treino: %s %%");
        text("message.reikos_furniture.workout_done", "Treino concluído: %s por um minuto!");
        text("message.reikos_furniture.workout_rest", "Descanse antes do próximo treino");
        text("message.reikos_furniture.hot_tub_empty", "Encha a banheira de hidromassagem com um balde de água primeiro");
        text("item.reikos_furniture.croissant", "Croissant");
        text("item.reikos_furniture.cupcake", "Cupcake");
        text("item.reikos_furniture.berry_muffin", "Muffin de Frutas Vermelhas");
        text("item.reikos_furniture.chocolate_ice_cream", "Sorvete de Chocolate");
        text("item.reikos_furniture.berry_ice_cream", "Sorvete de Frutas Vermelhas");
        text("item.reikos_furniture.melon_ice_cream", "Sorvete de Melancia");
        text("style.reikos_furniture.rustic", "Estilo Rústico");
        text("style.reikos_furniture.modern", "Estilo Moderno");
        text("style.reikos_furniture.royal", "Estilo Real");
        text("style.reikos_furniture.japanese", "Estilo Japonês");
        text("style.reikos_furniture.medieval", "Estilo Medieval");
        text("style.reikos_furniture.victorian", "Estilo Vitoriano");
        text("style.reikos_furniture.futuristic", "Estilo Futurista");
        text("style.reikos_furniture.beach", "Estilo Casa de Praia");

        String sub = "subtitles.reikos_furniture.";
        text(sub + "oven_ding", "Timer do forno toca");
        text(sub + "cash_register", "Caixa registradora toca");
        text(sub + "steam_hiss", "Vapor da sauna chia");
        text(sub + "treadmill", "Esteira zumbe");
        text(sub + "punch_thud", "Saco de pancada recebe um golpe");
        text(sub + "basket_swish", "Bola passa pela cesta");
        text(sub + "arcade_blip", "Fliperama apita");
        text(sub + "blender", "Liquidificador zune");
        text(sub + "coffee_brewing", "Café é passado");
        text(sub + "doorbell", "Campainha toca");
        text(sub + "dryer_running", "Secadora gira");
        text(sub + "globe_spin", "Globo gira");
        text(sub + "microwave_ding", "Micro-ondas apita");
        text(sub + "sliding_door", "Porta de correr desliza");
        text(sub + "toaster_pop", "Torradeira estala");
        text(sub + "toilet_flush", "Descarga é acionada");
        text(sub + "toolbox_latch", "Trava da caixa de ferramentas");
        text(sub + "projector", "Projetor zumbe");
        text(sub + "popcorn_popping", "Pipoca estoura");
        text(sub + "pottery_wheel", "Torno de oleiro gira");
        text(sub + "sewing_machine", "Máquina de costura chacoalha");
        text(sub + "tv_static", "TV chia");
        text(sub + "washer_running", "Máquina de lavar funciona");
        text(sub + "workbench_saw", "Serra corta");
        single("control_panel", "Painel de Controle");
        single("lamp_timer", "Temporizador de Luminárias");
        single("motion_sensor", "Sensor de Movimento");
        text("item.reikos_furniture.control_panel.tooltip",
                "Agache e clique com o botão direito em luminárias, TVs, projetores, cortinas, persianas e interruptores para conectá-los (%s conectados)");
        text("item.reikos_furniture.lamp_timer.tooltip",
                "Agache e clique com o botão direito em luminárias, cortinas e persianas para conectá-las (%s conectadas)");
        text("item.reikos_furniture.motion_sensor.tooltip",
                "Agache e clique com o botão direito em luminárias para conectá-las (%s conectadas)");
        text("message.reikos_furniture.device_linked", "Conectado (%s de %s)");
        text("message.reikos_furniture.device_unlinked", "Desconectado (%s de %s)");
        text("message.reikos_furniture.device_full", "Já controla %s de %s aparelhos");
        text("message.reikos_furniture.devices_too_far", "%s dos aparelhos conectados estão a mais de %s blocos e ficaram de fora");
        text("message.reikos_furniture.panel_empty", "Nada está conectado a este painel ainda");
        text("message.reikos_furniture.sensor_range", "Alcance do sensor de movimento: %s blocos");
        text("smarthome.reikos_furniture.lights", "Luzes (%s)");
        text("smarthome.reikos_furniture.screens", "TV e projetor (%s)");
        text("smarthome.reikos_furniture.coverings", "Cortinas e persianas (%s)");
        text("smarthome.reikos_furniture.on", "Ligar");
        text("smarthome.reikos_furniture.off", "Desligar");
        text("smarthome.reikos_furniture.open", "Abrir");
        text("smarthome.reikos_furniture.close", "Fechar");
        text("smarthome.reikos_furniture.scenes", "Cenas");
        text("smarthome.reikos_furniture.movie_night", "Noite de Cinema");
        text("smarthome.reikos_furniture.good_morning", "Bom Dia");
        text("smarthome.reikos_furniture.good_night", "Boa Noite");
        text("smarthome.reikos_furniture.all_off", "Tudo Desligado");
        text("smarthome.reikos_furniture.on_at", "Luzes acesas às %s");
        text("smarthome.reikos_furniture.off_at", "Luzes apagadas às %s");
        text("smarthome.reikos_furniture.timer_hint",
                "Cortinas e persianas conectadas fecham quando as luzes acendem e abrem quando elas apagam.");
        text("tooltip.reikos_furniture.devices", "Aparelhos conectados: %s");
        text("tooltip.reikos_furniture.timer", "Ligado das %s às %s");
        text("tooltip.reikos_furniture.sensor_range", "Alcance: %s blocos");
        noun("neon_sign", "Letreiro de Neon", M);
        noun("doormat", "Capacho", M);
        noun("shop_sign", "Placa Suspensa", F);
        single("house_number_plate", "Placa de Número da Casa");
        text("config.reikos_furniture.villagers_use_furniture", "Aldeões Usam os Móveis");
        noun("swing", "Balanço", M);
        noun("slide", "Escorregador", M);
        noun("trampoline", "Cama Elástica", F);
        noun("sandbox", "Caixa de Areia", F);
        noun("seesaw", "Gangorra", F);
        noun("picnic_table", "Mesa de Piquenique", F);
        noun("garden_gnome", "Gnomo de Jardim", M);
        single("garden_fountain", "Fonte de Jardim");
        single("bird_bath", "Bebedouro de Pássaros");
        text("room.reikos_furniture.playground", "Parquinho e Quintal");
        text("subtitles.reikos_furniture.slide", "Alguém desce o escorregador");
        noun("feeding_trough", "Cocho", M);
        noun("saddle_rack", "Suporte de Sela", M);
        noun("stable_door", "Porta de Estábulo", F);
        noun("nesting_box", "Ninho", M);
        single("water_trough", "Bebedouro");
        single("straw_bale", "Fardo de Palha");
        single("butter_churn", "Batedeira de Manteiga");
        single("milk_can", "Latão de Leite");
        text("room.reikos_furniture.farm", "Fazenda e Estábulo");
        text("subtitles.reikos_furniture.churn", "Batedeira de manteiga bate");
        text("item.reikos_furniture.butter", "Manteiga");
        noun("potion_shelf", "Prateleira de Poções", F);
        noun("specimen_jar", "Pote de Espécime", M);
        single("alembic", "Alambique");
        single("lab_bench", "Bancada de Laboratório");
        single("telescope", "Telescópio");
        single("star_chart", "Mapa Estelar");
        single("moon_calendar", "Calendário Lunar");
        single("plasma_lamp", "Lâmpada de Plasma");
        single("microscope", "Microscópio");
        text("room.reikos_furniture.lab", "Laboratório e Observatório");
        text("message.reikos_furniture.moon_phase", "A lua esta noite: %s");
        text("message.reikos_furniture.moon_phase.0", "Lua cheia");
        text("message.reikos_furniture.moon_phase.1", "Minguante gibosa");
        text("message.reikos_furniture.moon_phase.2", "Quarto minguante");
        text("message.reikos_furniture.moon_phase.3", "Lua minguante");
        text("message.reikos_furniture.moon_phase.4", "Lua nova");
        text("message.reikos_furniture.moon_phase.5", "Lua crescente");
        text("message.reikos_furniture.moon_phase.6", "Quarto crescente");
        text("message.reikos_furniture.moon_phase.7", "Crescente gibosa");
        text("advancements.reikos_furniture.smart_home.title", "Casa Inteligente");
        text("advancements.reikos_furniture.smart_home.description",
                "Ative uma cena em um painel de controle que mude dez coisas de uma vez");
        text("advancements.reikos_furniture.bright_lights.title", "Luzes Brilhantes");
        text("advancements.reikos_furniture.bright_lights.description", "Escreva algo em um letreiro de neon");
        text("advancements.reikos_furniture.make_yourself_at_home.title", "Sinta-se em Casa");
        text("advancements.reikos_furniture.make_yourself_at_home.description", "Veja um aldeão sentar nos seus móveis");
        text("advancements.reikos_furniture.weee.title", "Uhuuu!");
        text("advancements.reikos_furniture.weee.description", "Desça por um escorregador");
        text("advancements.reikos_furniture.boing.title", "Boing!");
        text("advancements.reikos_furniture.boing.description", "Caia em uma cama elástica de oito blocos de altura e quique");
        text("advancements.reikos_furniture.farm_fresh.title", "Fresquinhos da Fazenda");
        text("advancements.reikos_furniture.farm_fresh.description", "Pegue ovos de um ninho");
        text("advancements.reikos_furniture.feeding_time.title", "Hora da Comida");
        text("advancements.reikos_furniture.feeding_time.description", "Veja animais se apaixonarem em um cocho");
        text("advancements.reikos_furniture.stargazer.title", "Observador de Estrelas");
        text("advancements.reikos_furniture.stargazer.description", "Olhe o céu noturno por um telescópio");
        text("advancements.reikos_furniture.mad_scientist.title", "Cientista Maluco");
        text("advancements.reikos_furniture.mad_scientist.description", "Prepare uma poção em um alambique");
        noun("elevator", "Elevador", M);
        text("subtitles.reikos_furniture.elevator", "Elevador toca");
        text("config.reikos_furniture.pets_use_furniture", "Animais usam os móveis");
        noun("hive_box", "Caixa de Colmeia", F);
        noun("flower_cart", "Carrinho de Flores", M);
        noun("honey_shelf", "Prateleira de Mel", F);
        single("honey_extractor", "Centrífuga de Mel");
        single("candle_maker", "Máquina de Velas");
        single("candelabra", "Candelabro");
        single("bee_smoker", "Fumigador");
        text("room.reikos_furniture.apiary", "Apiário e Loja de Velas");
        text("subtitles.reikos_furniture.extractor", "Centrífuga de mel zumbe");
        noun("school_desk", "Carteira Escolar", F);
        noun("teachers_desk", "Mesa do Professor", F);
        noun("cubby_shelf", "Estante de Nichos", F);
        single("blackboard", "Quadro-Negro");
        single("whiteboard", "Quadro Branco");
        single("abacus", "Ábaco");
        single("school_bell", "Sino Escolar");
        single("pencil_cup", "Porta-Lápis");
        single("abc_poster", "Pôster do Alfabeto");
        text("room.reikos_furniture.school", "Sala de Aula e Escola");
        text("subtitles.reikos_furniture.school_bell", "Sino da escola toca");
        noun("medical_bed", "Cama Hospitalar", F);
        noun("privacy_screen", "Biombo", M);
        single("first_aid_cabinet", "Armário de Primeiros Socorros");
        single("xray_lightbox", "Negatoscópio");
        single("iv_stand", "Suporte de Soro");
        single("wheelchair", "Cadeira de Rodas");
        single("eye_chart", "Tabela Optométrica");
        single("doctors_scale", "Balança Médica");
        text("room.reikos_furniture.clinic", "Clínica");
        noun("ships_wheel", "Timão", M);
        noun("captains_chair", "Cadeira de Capitão", F);
        single("treasure_chest", "Baú do Tesouro");
        single("porthole", "Escotilha");
        single("ship_lantern", "Lanterna de Navio");
        single("anchor", "Âncora");
        single("lifebuoy", "Boia Salva-Vidas");
        single("rope_coil", "Rolo de Corda");
        single("ship_in_a_bottle", "Navio na Garrafa");
        single("sea_chart", "Carta Náutica");
        text("room.reikos_furniture.harbor", "Cabine e Porto");
        text("subtitles.reikos_furniture.ships_wheel", "Timão gira");
        text("catalog.reikos_furniture.handbook", "Como Funciona");
        text("catalog.reikos_furniture.handbook_hint", "Escolha um tópico para ler como funciona.");
        text("catalog.reikos_furniture.handbook_back", "‹ Todos os Tópicos");
        text("catalog.reikos_furniture.handbook.sitting.title", "Assentos e Camas");
        text("catalog.reikos_furniture.handbook.sitting.text",
                "Clique com o botão direito em um assento com a mão vazia para sentar, e agache para levantar. Cabe "
                + "um jogador em cada assento. Camas, beliches, barracas, sacos de dormir e redes funcionam como camas "
                + "normais: durma para passar a noite e definir seu ponto de renascimento. Sofás virados para o mesmo "
                + "lado se juntam em um sofá comprido, e mesas da mesma madeira, em uma mesa grande.");
        text("catalog.reikos_furniture.handbook.placing.title", "Colocar Móveis");
        text("catalog.reikos_furniture.handbook.placing.text",
                "Enquanto você segura um móvel, uma prévia transparente mostra onde ele vai ficar e para que lado "
                + "vai estar virado, e fica vermelha onde ele não cabe. Aperte R para girá-lo um quarto de volta antes "
                + "de colocá-lo (agache e aperte R para o outro lado). Móveis de parede acompanham a parede. A maioria "
                + "dos móveis pode ser colocada debaixo d'água.");
        text("catalog.reikos_furniture.handbook.hammer.title", "Martelo");
        text("catalog.reikos_furniture.handbook.hammer.text",
                "Clique com o botão direito em um móvel colocado com o martelo de marceneiro para girá-lo no sentido "
                + "horário, ou agache e clique com o botão direito para girá-lo para o outro lado. Móveis de dois "
                + "blocos de altura giram inteiros. Camas, portas e móveis que não caberiam depois de girar ficam como "
                + "estão.");
        text("catalog.reikos_furniture.handbook.dolly.title", "Carrinho");
        text("catalog.reikos_furniture.handbook.dolly.text",
                "Clique com o botão direito em um móvel de armazenamento com o carrinho de mudança para pegá-lo com "
                + "tudo o que tem dentro e depois clique com o botão direito onde quiser deixá-lo. Ele fica virado "
                + "para você, com todo o conteúdo. Um cofre ou um baú do tesouro só pode ser movido pelo dono.");
        text("catalog.reikos_furniture.handbook.repaint.title", "Repintar e Tingir");
        text("catalog.reikos_furniture.handbook.repaint.text",
                "Agache e clique com o botão direito em um móvel colocado com tábuas de outra madeira para refazê-lo "
                + "nessa madeira, com um corante ou lã para mudar a cor do tecido, ou com o material de um estilo para "
                + "dar a ele esse estilo. Ele continua virado para o mesmo lado e mantém o que estiver guardado nele. "
                + "Para tingir um móvel de madeira, agache e clique com o botão direito nele com um corante; uma "
                + "esponja tira o tingimento.");
        text("catalog.reikos_furniture.handbook.workbench.title", "Marcenaria");
        text("catalog.reikos_furniture.handbook.workbench.text",
                "A bancada de marcenaria funciona como um cortador de pedras: coloque tábuas de qualquer madeira no "
                + "espaço da esquerda, clique em um móvel e retire-o (Shift + clique para tantos quanto as tábuas "
                + "permitirem). Ela faz, nessa madeira, todos os móveis feitos só de madeira. Móveis que precisam de "
                + "outros materiais são feitos numa bancada de trabalho.");
        text("catalog.reikos_furniture.handbook.catalog.title", "Este Catálogo");
        text("catalog.reikos_furniture.handbook.catalog.text",
                "Escolha uma seção à esquerda e clique em um móvel para ver a receita; role sobre ela para ver as "
                + "outras madeiras e cores. “Fabricar” faz o móvel com o que está no seu inventário (Shift: quantos "
                + "der). Pesquise por nome, cômodo ou estilo, marque seus favoritos com a estrela e coloque móveis na "
                + "lista de compras para ver todos os materiais de que eles precisam.");
        text("catalog.reikos_furniture.handbook.blueprints.title", "Plantas de Cômodo");
        text("catalog.reikos_furniture.handbook.blueprints.text",
                "Clique com o botão direito em dois cantos opostos de um cômodo com uma planta de cômodo para copiar "
                + "os móveis dele e depois clique com o botão direito onde a cópia deve ficar: primeiro aparece uma "
                + "prévia, e R a gira. No modo Sobrevivência, ela usa móveis do seu inventário e diz o que está "
                + "faltando. Agache e clique com o botão direito no ar para apagar a planta.");
        text("catalog.reikos_furniture.handbook.light_switches.title", "Interruptores");
        text("catalog.reikos_furniture.handbook.light_switches.text",
                "Segure um interruptor de luz, agache e clique com o botão direito em luminárias para conectá-las "
                + "(até 32 luminárias num raio de 32 blocos) e depois coloque o interruptor numa parede. Clique nele "
                + "com o botão direito para apagar todas as suas luminárias, ou para acendê-las se estiverem todas "
                + "apagadas. Todas as luminárias do mod podem ser conectadas.");
        text("catalog.reikos_furniture.handbook.smart_home.title", "Casa Inteligente");
        text("catalog.reikos_furniture.handbook.smart_home.text",
                "Conecte luminárias, a TV, o projetor e cortinas, persianas ou venezianas a um painel de controle, "
                + "temporizador de luminárias ou sensor de movimento do mesmo jeito que a um interruptor de luz. O "
                + "painel de controle comanda tudo de uma só tela, com cenas como Noite de Cinema e Boa Noite. O "
                + "temporizador segue a hora do dia, e o sensor de movimento acende as luminárias enquanto houver "
                + "alguém por perto.");
        text("catalog.reikos_furniture.handbook.signs.title", "Placas e Quadros");
        text("catalog.reikos_furniture.handbook.signs.text",
                "Clique com o botão direito em um letreiro de neon, capacho, placa de número da casa, placa "
                + "suspensa, quadro-negro ou quadro branco para escrever nele. Letreiros de neon da mesma cor e "
                + "quadros do mesmo tipo, lado a lado numa parede, se juntam em um só letreiro comprido, com o texto "
                + "ao longo de toda a fileira. Agache e clique com o botão direito em um letreiro de neon, ou use "
                + "redstone, para ligá-lo e desligá-lo.");
        text("catalog.reikos_furniture.handbook.appliances.title", "Eletrodomésticos");
        text("catalog.reikos_furniture.handbook.appliances.text",
                "O fogão e o micro-ondas cozinham a comida como um defumador. As máquinas de comidas e bebidas, da "
                + "cafeteira à máquina de velas, começam assim que o que você coloca forma uma receita: clique com o "
                + "botão direito nelas com cada ingrediente, e o resultado sai quando fica pronto. Neste catálogo, a "
                + "página de cada item mostra como ele é feito.");
        text("catalog.reikos_furniture.handbook.villagers.title", "Aldeões");
        text("catalog.reikos_furniture.handbook.villagers.text",
                "Quando têm tempo, os aldeões vão até as cadeiras, bancos e sofás por perto e se sentam um pouco: à "
                + "mesa na hora da reunião, e diante de uma TV ligada no fim da tarde. Eles se levantam quando um "
                + "jogador quer o assento. O moveleiro trabalha na bancada de marcenaria e negocia móveis.");
        text("catalog.reikos_furniture.handbook.pets.title", "Pets");
        text("catalog.reikos_furniture.handbook.pets.text",
                "Gatos e cachorros domesticados tiram uma soneca nas caminhas de pet por perto, e também em sofás e "
                + "camas (uma configuração do servidor pode limitá-los às caminhas de pet). Eles ficam perto do dono "
                + "quando ele está por ali e nunca pegam um assento em que alguém esteja sentado. Pets feridos comem "
                + "de um comedouro cheio de carne ou peixe e se curam.");
        text("catalog.reikos_furniture.handbook.mail.title", "Correio");
        text("catalog.reikos_furniture.handbook.mail.text",
                "Uma caixa de correio pertence a quem a coloca. Qualquer um pode enviar dela até nove itens para o "
                + "dono, ou para outro jogador que também tenha uma caixa de correio. A correspondência espera "
                + "enquanto eles estão fora, aparece em qualquer uma das caixas deles, e a bandeira vermelha sobe "
                + "quando há correspondência.");
        text("catalog.reikos_furniture.handbook.elevator.title", "Elevadores");
        text("catalog.reikos_furniture.handbook.elevator.text",
                "Coloque blocos de elevador um acima do outro, com dois blocos livres acima de cada um. Pule em um "
                + "elevador para subir até o próximo acima, e agache para descer até o próximo abaixo, a até 32 blocos "
                + "de distância. Elevadores de qualquer cor funcionam juntos.");
        text("catalog.reikos_furniture.handbook.playground.title", "Parquinho");
        text("catalog.reikos_furniture.handbook.playground.text",
                "Sente-se num balanço e ele balança cada vez mais alto. Suba a escada do escorregador e passe para a "
                + "rampa para escorregar (agache para ficar parado). Camas elásticas fazem você quicar um pouco mais "
                + "alto a cada vez, e cair nelas nunca machuca; agache para parar. Cabem dois numa gangorra, e um "
                + "clique com o botão direito faz um castelo de areia na caixa de areia.");
        text("catalog.reikos_furniture.handbook.farm.title", "Fazenda e Estábulo");
        text("catalog.reikos_furniture.handbook.farm.text",
                "Encha um cocho com o que os animais comem: animais feridos próximos se curam, e adultos com um "
                + "parceiro por perto acasalam como se você os tivesse alimentado. As galinhas botam seus ovos nos "
                + "ninhos. Agache e clique com o botão direito numa porta de estábulo para abrir só a metade de cima. "
                + "Um latão de leite guarda quatro baldes de leite.");
        text("catalog.reikos_furniture.handbook.lab.title", "Lab. e Observatório");
        text("catalog.reikos_furniture.handbook.lab.text",
                "No fundo, o alambique é um suporte de poções: qualquer poção pode ser preparada nele, e funis o "
                + "abastecem. Clique com o botão direito num telescópio para olhar por ele; à noite, a céu aberto, ele "
                + "diz qual é a fase da lua. O calendário lunar acompanha a lua.");
        text("catalog.reikos_furniture.handbook.apiary.title", "Apiário");
        text("catalog.reikos_furniture.handbook.apiary.text",
                "As abelhas vivem nas caixas de colmeia como nas colmeias artificiais: as caixas se enchem de mel, "
                + "que se tira com uma tesoura ou um frasco. A centrífuga de mel faz um frasco de mel com dois favos "
                + "de mel e um frasco de vidro, e a máquina de velas faz velas com favo de mel e linha (adicione um "
                + "corante para fazer velas coloridas).");
        text("catalog.reikos_furniture.handbook.classroom.title", "Sala de Aula");
        text("catalog.reikos_furniture.handbook.classroom.text",
                "Escreva três linhas num quadro-negro ou quadro branco; quadros lado a lado formam um só quadro "
                + "grande. A carteira escolar é assento e mesa ao mesmo tempo. O sino escolar toca quando você clica "
                + "nele ou quando ele recebe um pulso de redstone, e as contas do ábaco deslizam quando você clica "
                + "nelas.");
        text("catalog.reikos_furniture.handbook.clinic.title", "Clínica");
        text("catalog.reikos_furniture.handbook.clinic.text",
                "Sente-se numa cama hospitalar quando estiver ferido para receber Regeneração até se recuperar. Os "
                + "aldeões deixam as camas para os pacientes. O negatoscópio é uma luminária, e os biombos e suportes "
                + "de soro têm dois blocos de altura.");
        text("catalog.reikos_furniture.handbook.harbor.title", "Cabine do Navio");
        text("catalog.reikos_furniture.handbook.harbor.text",
                "Clique com o botão direito num timão para fazê-lo girar. O baú do tesouro é um cofre: só o jogador "
                + "que o colocou pode abri-lo ou quebrá-lo. Clique numa escotilha para abri-la, e acenda e apague a "
                + "lanterna de navio como qualquer luminária.");
        text("advancements.reikos_furniture.going_up.title", "Subindo!");
        text("advancements.reikos_furniture.going_up.description", "Ande de elevador");
        text("advancements.reikos_furniture.cat_nap.title", "Soneca");
        text("advancements.reikos_furniture.cat_nap.description", "Veja seu pet tirar uma soneca nos móveis");
        text("advancements.reikos_furniture.busy_bee.title", "Abelhinha Ocupada");
        text("advancements.reikos_furniture.busy_bee.description", "Tire o mel de uma caixa de colmeia cheia");
        text("advancements.reikos_furniture.teachers_pet.title", "Queridinho do Professor");
        text("advancements.reikos_furniture.teachers_pet.description", "Escreva em um quadro-negro ou quadro branco");
        text("advancements.reikos_furniture.doctors_orders.title", "Ordens Médicas");
        text("advancements.reikos_furniture.doctors_orders.description", "Recupere-se em uma cama hospitalar");
        text("advancements.reikos_furniture.ahoy.title", "Ahoy!");
        text("advancements.reikos_furniture.ahoy.description", "Gire um timão");
    }

    private void painting(String id, String title) {
        text("painting.reikos_furniture." + id + ".title", title);
        text("painting.reikos_furniture." + id + ".author", "Reiko's Furniture");
    }

    @Override
    public String locale() {
        return "pt_br";
    }

    @Override
    public String oakWord() {
        return "Carvalho";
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
