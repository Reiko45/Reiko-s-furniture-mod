package com.reiko45.furniture.datagen.lang;

import static com.reiko45.furniture.datagen.lang.Grammar.Gender.F;
import static com.reiko45.furniture.datagen.lang.Grammar.Gender.M;
import static com.reiko45.furniture.datagen.lang.Grammar.Gender.N;

import com.reiko45.furniture.core.Style;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Russian. Not yet reviewed by a native speaker; corrections are welcome. */
public class Russian extends SlavicGrammar {
    /** Masculine, feminine, neuter and plural forms. */
    private static final String[][] WOODS = {
            {"дубовый", "дубовая", "дубовое", "дубовые"},
            {"еловый", "еловая", "еловое", "еловые"},
            {"берёзовый", "берёзовая", "берёзовое", "берёзовые"},
            {"из тропического дерева", "из тропического дерева", "из тропического дерева", "из тропического дерева"},
            {"акациевый", "акациевая", "акациевое", "акациевые"},
            {"из тёмного дуба", "из тёмного дуба", "из тёмного дуба", "из тёмного дуба"},
            {"мангровый", "мангровая", "мангровое", "мангровые"},
            {"вишнёвый", "вишнёвая", "вишнёвое", "вишнёвые"},
            {"бамбуковый", "бамбуковая", "бамбуковое", "бамбуковые"},
            {"багровый", "багровая", "багровое", "багровые"},
            {"искажённый", "искажённая", "искажённое", "искажённые"}};
    private static final String[][] COLORS = {
            {"белый", "белая", "белое", "белые"},
            {"оранжевый", "оранжевая", "оранжевое", "оранжевые"},
            {"пурпурный", "пурпурная", "пурпурное", "пурпурные"},
            {"голубой", "голубая", "голубое", "голубые"},
            {"жёлтый", "жёлтая", "жёлтое", "жёлтые"},
            {"лаймовый", "лаймовая", "лаймовое", "лаймовые"},
            {"розовый", "розовая", "розовое", "розовые"},
            {"серый", "серая", "серое", "серые"},
            {"светло-серый", "светло-серая", "светло-серое", "светло-серые"},
            {"бирюзовый", "бирюзовая", "бирюзовое", "бирюзовые"},
            {"фиолетовый", "фиолетовая", "фиолетовое", "фиолетовые"},
            {"синий", "синяя", "синее", "синие"},
            {"коричневый", "коричневая", "коричневое", "коричневые"},
            {"зелёный", "зелёная", "зелёное", "зелёные"},
            {"красный", "красная", "красное", "красные"},
            {"чёрный", "чёрная", "чёрное", "чёрные"}};
    private static final Map<Style, String[]> STYLES = new EnumMap<>(Map.of(
            Style.RUSTIC, new String[] {"деревенский", "деревенская", "деревенское", "деревенские"},
            Style.MODERN, new String[] {"современный", "современная", "современное", "современные"},
            Style.ROYAL, new String[] {"королевский", "королевская", "королевское", "королевские"},
            Style.JAPANESE, new String[] {"японский", "японская", "японское", "японские"},
            Style.MEDIEVAL, new String[] {"средневековый", "средневековая", "средневековое", "средневековые"},
            Style.VICTORIAN, new String[] {"викторианский", "викторианская", "викторианское", "викторианские"},
            Style.FUTURISTIC, new String[] {"футуристический", "футуристическая", "футуристическое", "футуристические"},
            Style.BEACH, new String[] {"пляжный", "пляжная", "пляжное", "пляжные"}));

    public Russian() {
        noun("bar_counter", "Барная стойка", F);
        noun("baseboard", "Плинтус", M);
        noun("bed", "Кровать", F);
        noun("bench", "Скамья", F);
        noun("book_stand", "Подставка для книг", F);
        noun("bookshelf", "Книжная полка", F);
        noun("bunk_bed", "Двухъярусная кровать", F);
        noun("cat_tree", "Кошачий домик", M);
        noun("changing_table", "Пеленальный столик", M);
        noun("coffee_table", "Журнальный столик", M);
        noun("counter", "Столешница", F);
        noun("crib", "Детская кроватка", F);
        noun("crown_molding", "Потолочный плинтус", M);
        noun("cutting_board", "Разделочная доска", F);
        noun("desk", "Рабочий стол", M);
        noun("dining_chair", "Обеденный стул", M);
        noun("dining_table", "Обеденный стол", M);
        noun("dresser", "Комод", M);
        noun("filing_cabinet", "Картотечный шкаф", M);
        noun("floor_lamp", "Торшер", M);
        noun("french_door", "Французская дверь", F);
        noun("garden_bench", "Садовая скамья", F);
        noun("glass_cupboard", "Сервант", M);
        noun("glass_upper_cabinet", "Застеклённый навесной шкаф", M);
        noun("globe", "Глобус", M);
        noun("kids_chair", "Детский стульчик", M);
        noun("kids_table", "Детский столик", M);
        noun("kitchen_island", "Кухонный остров", M);
        noun("laundry_basket", "Корзина для белья", F);
        noun("library_ladder", "Библиотечная лестница", F);
        noun("mirror", "Зеркало", N);
        noun("nightstand", "Тумбочка", F);
        noun("parquet", "Паркет", M);
        noun("parquet_slab", "Паркетная плита", F);
        noun("patio_chair", "Стул для веранды", M);
        noun("patio_table", "Стол для веранды", M);
        noun("pegboard", "Перфорированная панель", F);
        noun("piano", "Пианино", N);
        noun("piano_bench", "Банкетка для пианино", F);
        noun("picture_frame", "Фоторамка", F);
        noun("planter_box", "Ящик для растений", M);
        noun("pool_table", "Бильярдный стол", M);
        noun("record_player", "Виниловый проигрыватель", M);
        noun("rocking_horse", "Лошадка-качалка", F);
        nounPlural("shutters", "Ставни", F);
        noun("sideboard", "Буфет", M);
        noun("sink", "Кухонная мойка", F);
        noun("sliding_door", "Раздвижная дверь", F);
        noun("table_lamp", "Настольная лампа", F);
        noun("tall_bookcase", "Высокий книжный шкаф", M);
        noun("toy_chest", "Сундук для игрушек", M);
        noun("tv_stand", "Тумба под телевизор", F);
        noun("upper_cabinet", "Навесной шкаф", M);
        noun("vanity", "Туалетный столик", M);
        nounPlural("wall_clock", "Настенные часы", M);
        noun("wall_lamp", "Настенный светильник", M);
        noun("wall_shelf", "Настенная полка", F);
        noun("wardrobe", "Платяной шкаф", M);
        noun("window", "Окно", N);
        noun("wine_rack", "Стеллаж для вина", M);
        noun("workshop_bench", "Столярный верстак", M);
        noun("writing_desk", "Письменный стол", M);
        noun("plant_stand", "Подставка для цветов", F);
        noun("window_flower_box", "Оконный ящик для цветов", M);
        noun("garden_shed_cabinet", "Шкаф для садового инвентаря", M);
        noun("growing_pot", "Горшок для растений", M);
        noun("hanging_planter", "Подвесное кашпо", N);
        noun("speaker", "Акустическая колонка", F);
        noun("recliner", "Кресло-реклайнер", N);
        noun("easel", "Мольберт", M);
        noun("vase", "Ваза", F);
        noun("floor_cushion", "Напольная подушка", F);
        nounPlural("paint_pots", "Баночки с краской", F);
        noun("present", "Подарок", M);
        noun("stocking", "Рождественский носок", M);
        noun("concrete_table", "Бетонный стол", M);
        noun("concrete_bench", "Бетонная скамья", F);
        noun("concrete_counter", "Бетонная столешница", F);
        noun("concrete_planter", "Бетонное кашпо", N);
        noun("mailbox", "Почтовый ящик", M);
        noun("cake_display_case", "Витрина для тортов", F);
        noun("bakery_shelf", "Полка для выпечки", F);
        noun("booth_seat", "Диванчик для кафе", M);
        noun("bistro_table", "Столик бистро", M);
        noun("bistro_chair", "Стул бистро", M);
        noun("stand_mixer", "Планетарный миксер", M);
        noun("sauna_bench", "Полок для сауны", M);
        noun("massage_table", "Массажный стол", M);
        noun("sun_lounger", "Шезлонг", M);
        noun("parasol", "Зонт от солнца", M);
        noun("pool_float", "Надувной круг", M);
        noun("tent", "Палатка", F);
        noun("sleeping_bag", "Спальный мешок", M);
        noun("hammock", "Гамак", M);
        noun("camp_chair", "Походный стул", M);
        noun("log_bench", "Бревенчатая скамья", F);
        noun("rocking_chair", "Кресло-качалка", N);
        noun("cooler", "Переносной холодильник", M);
        noun("lantern_post", "Столб с фонарём", M);
        noun("firewood_rack", "Дровница", F);
        noun("punching_bag", "Боксёрская груша", F);
        noun("yoga_mat", "Коврик для йоги", M);
        noun("sports_locker", "Спортивный шкафчик", M);
        noun("trophy_shelf", "Полка для кубков", F);
        noun("armchair", "Кресло", N);
        noun("baby_mobile", "Детский мобиль", M);
        noun("bar_stool", "Барный табурет", M);
        nounPlural("blinds", "Жалюзи", N);
        nounPlural("curtains", "Шторы", F);
        noun("feeding_bowl", "Миска для корма", F);
        noun("gaming_chair", "Игровое кресло", N);
        noun("office_chair", "Офисное кресло", N);
        noun("oil_drum", "Металлическая бочка", F);
        noun("pendant_lamp", "Подвесной светильник", M);
        noun("pet_bed", "Лежанка для питомца", F);
        noun("rug", "Ковёр", M);
        noun("sofa", "Диван", M);
        noun("toolbox", "Ящик для инструментов", M);
        noun("towel_rack", "Вешалка для полотенец", F);
        nounPlural("wallpaper", "Обои", N);

        single("light_switch", "Выключатель");
        single("wrought_iron_garden_chair", "Кованый садовый стул");
        single("wrought_iron_garden_table", "Кованый садовый стол");
        single("wrought_iron_bench", "Кованая скамья");
        single("wrought_iron_lamp_post", "Кованый фонарный столб");
        single("christmas_tree", "Новогодняя ёлка");
        single("warm_string_lights", "Тёплая гирлянда");
        single("colorful_string_lights", "Разноцветная гирлянда");
        single("wreath", "Рождественский венок");
        single("snow_globe", "Снежный шар");
        single("gravestone", "Надгробие");
        single("fake_cobweb", "Искусственная паутина");
        single("hanging_bats", "Висящие летучие мыши");
        single("candy_bowl", "Ваза с конфетами");
        single("witch_cauldron", "Ведьмин котёл");
        single("canvas", "Холст");
        single("pottery_wheel", "Гончарный круг");
        single("terracotta_vase", "Терракотовая ваза");
        single("sewing_machine", "Швейная машинка");
        single("oven", "Духовка");
        single("ice_cream_maker", "Мороженица");
        single("cash_register", "Кассовый аппарат");
        single("cake_stand", "Подставка для торта");
        single("hot_tub", "Джакузи");
        single("sauna_heater", "Печь-каменка");
        single("pool_ladder", "Лестница для бассейна");
        single("diving_board", "Трамплин для бассейна");
        single("campfire_grill", "Решётка для костра");
        single("wood_stove", "Дровяная печь");
        single("mounted_antlers", "Настенные оленьи рога");
        single("treadmill", "Беговая дорожка");
        single("exercise_bike", "Велотренажёр");
        single("weight_bench", "Скамья для жима");
        single("dumbbell_rack", "Стойка для гантелей");
        single("gold_trophy", "Золотой кубок");
        single("silver_trophy", "Серебряный кубок");
        single("bronze_trophy", "Бронзовый кубок");
        single("basketball_hoop", "Баскетбольное кольцо");
        single("projector_screen", "Проекционный экран");
        single("projector", "Проектор");
        single("popcorn_machine", "Аппарат для попкорна");
        single("movie_poster", "Киноафиша");
        single("terracotta_growing_pot", "Терракотовый горшок для растений");
        single("aquarium", "Аквариум");
        single("arcade_cabinet", "Игровой автомат");
        single("bathroom_cabinet", "Шкафчик для ванной");
        single("bathroom_sink", "Раковина");
        single("bathtub", "Ванна");
        single("bird_cage", "Птичья клетка");
        single("blender", "Блендер");
        single("ceiling_light", "Потолочный светильник");
        single("chalkboard", "Меловая доска");
        single("chandelier", "Люстра");
        single("coffee_machine", "Кофеварка");
        single("computer", "Компьютер");
        single("dartboard", "Мишень для дартса");
        single("desk_lamp", "Лампа для рабочего стола");
        single("doorbell", "Дверной звонок");
        single("drum_kit", "Ударная установка");
        single("dryer", "Сушильная машина");
        single("espresso_machine", "Эспрессо-машина");
        single("fireplace", "Камин");
        single("fridge", "Холодильник");
        single("furniture_workbench", "Мебельный верстак");
        single("grill", "Гриль");
        single("metal_shelving", "Металлический стеллаж");
        single("microwave", "Микроволновая печь");
        single("plate", "Тарелка");
        single("reading_lamp", "Лампа для чтения");
        single("safe", "Сейф");
        single("shower", "Душ");
        single("stove", "Кухонная плита");
        single("toaster", "Тостер");
        single("toilet", "Унитаз");
        single("trash_can", "Мусорное ведро");
        single("tv", "Телевизор");
        single("washing_machine", "Стиральная машина");
        single("white_tiles", "Белая плитка");
        single("black_tiles", "Чёрная плитка");
        single("checkered_tiles", "Шахматная плитка");
        single("blue_tiles", "Синяя плитка");
        single("green_tiles", "Зелёная плитка");
        single("terracotta_tiles", "Терракотовая плитка");
        single("marble_tiles", "Мраморная плитка");
        single("hexagon_tiles", "Шестиугольная плитка");
        single("black_marble_bench", "Скамья из чёрного мрамора");
        single("black_marble_coffee_table", "Журнальный столик из чёрного мрамора");
        single("black_marble_counter", "Столешница из чёрного мрамора");
        single("black_marble_dining_table", "Обеденный стол из чёрного мрамора");
        single("black_marble_planter", "Кашпо из чёрного мрамора");
        single("blackstone_bench", "Скамья из чернита");
        single("blackstone_coffee_table", "Журнальный столик из чернита");
        single("blackstone_counter", "Столешница из чернита");
        single("blackstone_dining_table", "Обеденный стол из чернита");
        single("blackstone_planter", "Кашпо из чернита");
        single("copper_chair", "Медный стул");
        single("copper_lamp", "Медная лампа");
        single("copper_table", "Медный стол");
        single("exposed_copper_chair", "Потемневший медный стул");
        single("exposed_copper_lamp", "Потемневшая медная лампа");
        single("exposed_copper_table", "Потемневший медный стол");
        single("oxidized_copper_chair", "Окисленный медный стул");
        single("oxidized_copper_lamp", "Окисленная медная лампа");
        single("oxidized_copper_table", "Окисленный медный стол");
        single("quartz_bench", "Кварцевая скамья");
        single("quartz_coffee_table", "Кварцевый журнальный столик");
        single("quartz_counter", "Кварцевая столешница");
        single("quartz_dining_table", "Кварцевый обеденный стол");
        single("quartz_planter", "Кварцевое кашпо");
        single("stone_brick_bench", "Скамья из каменных кирпичей");
        single("stone_brick_coffee_table", "Журнальный столик из каменных кирпичей");
        single("stone_brick_counter", "Столешница из каменных кирпичей");
        single("stone_brick_dining_table", "Обеденный стол из каменных кирпичей");
        single("stone_brick_planter", "Кашпо из каменных кирпичей");
        single("waxed_copper_chair", "Вощёный медный стул");
        single("waxed_copper_lamp", "Вощёная медная лампа");
        single("waxed_copper_table", "Вощёный медный стол");
        single("waxed_exposed_copper_chair", "Вощёный потемневший медный стул");
        single("waxed_exposed_copper_lamp", "Вощёная потемневшая медная лампа");
        single("waxed_exposed_copper_table", "Вощёный потемневший медный стол");
        single("waxed_oxidized_copper_chair", "Вощёный окисленный медный стул");
        single("waxed_oxidized_copper_lamp", "Вощёная окисленная медная лампа");
        single("waxed_oxidized_copper_table", "Вощёный окисленный медный стол");
        single("waxed_weathered_copper_chair", "Вощёный состаренный медный стул");
        single("waxed_weathered_copper_lamp", "Вощёная состаренная медная лампа");
        single("waxed_weathered_copper_table", "Вощёный состаренный медный стол");
        single("weathered_copper_chair", "Состаренный медный стул");
        single("weathered_copper_lamp", "Состаренная медная лампа");
        single("weathered_copper_table", "Состаренный медный стол");
        single("white_marble_bench", "Скамья из белого мрамора");
        single("white_marble_coffee_table", "Журнальный столик из белого мрамора");
        single("white_marble_counter", "Столешница из белого мрамора");
        single("white_marble_dining_table", "Обеденный стол из белого мрамора");
        single("white_marble_planter", "Кашпо из белого мрамора");

        String adv = "advancements.reikos_furniture.";
        text(adv + "a_fresh_coat.description", "Перекрасьте мебель или покройте её морилкой");
        text(adv + "a_fresh_coat.title", "Как новенькая");
        text(adv + "a_matter_of_style.description", "Изготовьте мебель в одном из стилей");
        text(adv + "a_matter_of_style.title", "Дело вкуса");
        text(adv + "bullseye.description", "Наберите 50 очков одним дротиком");
        text(adv + "bullseye.title", "В яблочко!");
        text(adv + "coffee_break.description", "Выпейте напиток, приготовленный на кухонной или барной технике");
        text(adv + "coffee_break.title", "Перерыв на кофе");
        text(adv + "copper_age.description", "Получите вощёную медную мебель");
        text(adv + "copper_age.title", "Медный век");
        text(adv + "deck_the_halls.description", "Зажгите огни на новогодней ёлке");
        text(adv + "deck_the_halls.title", "Ёлочка, гори!");
        text(adv + "fresh_laundry.description", "Отстирайте краситель с чего-нибудь в стиральной машине");
        text(adv + "fresh_laundry.title", "Белее белого");
        text(adv + "good_boy.description", "Покормите питомца из миски для корма");
        text(adv + "good_boy.title", "Кто тут хороший мальчик?");
        text(adv + "green_thumb.description", "Полностью вырастите растение в горшке для растений");
        text(adv + "green_thumb.title", "Лёгкая рука");
        text(adv + "heavy_lifting.description", "Перевезите мебель для хранения вместе с содержимым на грузовой тележке");
        text(adv + "heavy_lifting.title", "Своя ноша не тянет");
        text(adv + "high_score.description", "Наберите 9000 очков или больше на игровом автомате");
        text(adv + "high_score.title", "Рекордсмен");
        text(adv + "home_sweet_home.description", "Получите мебель из каждой комнаты");
        text(adv + "home_sweet_home.title", "Дом, милый дом");
        text(adv + "interior_designer.description", "Поверните мебель молотком");
        text(adv + "interior_designer.title", "Дизайнер интерьеров");
        text(adv + "let_there_be_light.description", "Подключите пять ламп к одному выключателю");
        text(adv + "let_there_be_light.title", "Да будет свет!");
        text(adv + "movie_night.description", "Посмотрите фильм, сидя в кресле-реклайнере");
        text(adv + "movie_night.title", "Киновечер");
        text(adv + "root.description", "Изготовьте свой первый предмет мебели");
        text(adv + "root.title", "Reiko's Furniture");
        text(adv + "style_icon.description", "Соберите мебель во всех восьми стилях");
        text(adv + "style_icon.title", "Икона стиля");
        text(adv + "take_a_seat.description", "Сядьте на стул, диван или табурет");
        text(adv + "take_a_seat.title", "В ногах правды нет");
        text(adv + "the_artist.description", "Подпишите картину");
        text(adv + "the_artist.title", "Художник");
        text(adv + "tickling_the_ivories.description", "Сыграйте ноту на пианино");
        text(adv + "tickling_the_ivories.title", "Маэстро, музыку!");
        text(adv + "valued_customer.description", "Купите мебель у мебельщика");
        text(adv + "valued_customer.title", "Постоянный клиент");
        text(adv + "woodworker.description", "Изготовьте мебельный верстак. В придачу вы получите каталог мебели");
        text(adv + "woodworker.title", "Краснодеревщик");
        text(adv + "youve_got_mail.description", "Получите посылку в свой почтовый ящик");
        text(adv + "youve_got_mail.title", "Вам письмо!");
        text("block.reikos_furniture.present.full", "Внутри что-то есть...");

        String catalog = "catalog.reikos_furniture.";
        text(catalog + "add_blueprint", "+ Чертёж");
        text(catalog + "clear_list", "Очистить");
        text(catalog + "craft", "Создать");
        text(catalog + "craft_all", "Создать все");
        text(catalog + "craft_list", "Создать что можно");
        text(catalog + "extras", "Инструменты и еда");
        text(catalog + "favorite_add", "Добавить в избранное");
        text(catalog + "favorite_remove", "Убрать из избранного");
        text(catalog + "favorites", "★ Избранное");
        text(catalog + "have", "У вас %s из %s");
        text(catalog + "hint",
                "Выберите раздел слева, затем нажмите на предмет, чтобы узнать, как его изготовить. Прокрутите колёсико над рецептом, чтобы увидеть другие породы дерева и цвета.");
        text(catalog + "list_add", "+ Список");
        text(catalog + "list_add_tip", "Добавить один в список покупок (Shift: четыре)");
        text(catalog + "list_empty",
                "Список покупок пуст. Выберите предмет и нажмите «+ Список» или возьмите в руку чертёж комнаты и нажмите «+ Чертёж».");
        text(catalog + "list_remove", "− Список");
        text(catalog + "list_remove_tip", "Убрать один из списка покупок (Shift: все)");
        text(catalog + "made_in", "Изготовление: %s");
        text(catalog + "materials", "Необходимые материалы");
        text(catalog + "missing", "У вас не хватает материалов");
        text(catalog + "more_materials", "…и ещё %s");
        text(catalog + "no_favorites", "В избранном пока пусто. Выберите предмет и нажмите на звёздочку.");
        text(catalog + "no_recipe", "Нельзя создать");
        text(catalog + "no_results", "Ничего не найдено.");
        text(catalog + "pieces", "Предметов: %s");
        text(catalog + "search", "Поиск…");
        text(catalog + "search_results", "Поиск: %s");
        text(catalog + "shopping_list", "Список покупок");
        text(catalog + "variants", "Вариант %s из %s");
        text(catalog + "workbench", "Мебельный верстак (доски: %s)");
        text("config.jade.plugin_reikos_furniture.furniture", "Reiko's Furniture");

        String config = "config.reikos_furniture.";
        text(config + "appliance_speed", "Скорость бытовой техники");
        text(config + "display", "Отображение");
        text(config + "dolly_carries_full_storage", "Тележка перевозит мебель с содержимым");
        text(config + "furnish_vanilla_houses", "Обставлять дома в ванильных деревнях");
        text(config + "furnished_house_weight", "Вес обставленного дома");
        text(config + "furniture_store_weight", "Вес мебельного магазина");
        text(config + "gameplay", "Игровой процесс");
        text(config + "laundry_cycle_seconds", "Цикл стирки (секунды)");
        text(config + "modded_woods", "Древесина из других модов");
        text(config + "modded_woods.enabled", "Мебель из древесины других модов");
        text(config + "modded_woods.styles", "Стили для древесины других модов");
        text(config + "placement_preview", "Предпросмотр установки");
        text(config + "preview_opacity", "Непрозрачность предпросмотра");
        text(config + "safe_owner_only", "Сейфы открывает только владелец");
        text(config + "village_workshop_weight", "Вес деревенской мастерской");
        text(config + "world", "Мир");
        text("config.waila.plugin_reikos_furniture.furniture", "Reiko's Furniture");

        String container = "container.reikos_furniture.";
        text(container + "easel", "Картина");
        text(container + "easel.brush", "Кисть");
        text(container + "easel.fill", "Заливка");
        text(container + "easel.sign", "Подписать");
        text(container + "easel.signing", "Дайте картине название. Подписанную картину нельзя изменить.");
        text(container + "easel.title", "Название");
        text(container + "furniture_workbench", "Мебельный верстак");
        text(container + "furniture_workbench.cost", "Нужно досок: %s");
        text(container + "mailbox", "Почтовый ящик игрока %s");
        text(container + "mailbox.not_yours", "Только %s может читать почту из этого ящика. Отсюда можно отправить почту.");
        text(container + "mailbox.send", "Отправить");
        text(container + "mailbox.send_to", "Кому:");
        text(container + "microwave", "Микроволновая печь");
        text(container + "stove", "Кухонная плита");
        text("emi.category.reikos_furniture.appliance", "Кухонная техника");
        text("emi.category.reikos_furniture.carpentry", "Мебельный верстак");
        text("entity.minecraft.villager.furniture_maker", "Мебельщик");
        text("entity.minecraft.villager.reikos_furniture.furniture_maker", "Мебельщик");

        String item = "item.reikos_furniture.";
        text(item + "berry_ice_cream", "Ягодное мороженое");
        text(item + "berry_muffin", "Ягодный маффин");
        text(item + "canvas.by", "Автор: %s");
        text(item + "canvas.tooltip", "Поставьте на мольберт, чтобы нарисовать картину");
        text(item + "canvas.unfinished", "Незаконченная картина");
        text(item + "chocolate_ice_cream", "Шоколадное мороженое");
        text(item + "coffee", "Кофе");
        text(item + "croissant", "Круассан");
        text(item + "cupcake", "Капкейк");
        text(item + "espresso", "Эспрессо");
        text(item + "fruit_smoothie", "Фруктовый смузи");
        text(item + "furniture_catalog", "Каталог мебели");
        text(item + "furniture_catalog.tooltip", "Вся мебель по комнатам и стилям");
        text(item + "hammer", "Мебельный молоток");
        text(item + "hammer.tooltip", "Нажмите ПКМ по мебели, чтобы повернуть её (крадучись — в обратную сторону)");
        text(item + "hot_cocoa", "Горячее какао");
        text(item + "latte", "Латте");
        text(item + "light_switch.tooltip", "Крадучись нажмите ПКМ по лампам, чтобы подключить их (подключено: %s)");
        text(item + "melon_ice_cream", "Арбузное мороженое");
        text(item + "moving_dolly", "Грузовая тележка");
        text(item + "moving_dolly.carrying", "Груз: %s");
        text(item + "moving_dolly.tooltip", "Нажмите ПКМ по мебели для хранения, чтобы перевезти её вместе с содержимым");
        text(item + "popcorn", "Попкорн");
        text(item + "room_blueprint", "Чертёж комнаты");
        text(item + "room_blueprint.build",
                "Нажмите ПКМ, чтобы построить (R поворачивает); крадучись нажмите ПКМ в воздух, чтобы очистить");
        text(item + "room_blueprint.corner", "Первый угол: %s, %s, %s");
        text(item + "room_blueprint.count", "%s× %s");
        text(item + "room_blueprint.empty", "Нажмите ПКМ по двум углам, чтобы скопировать мебель между ними");
        text(item + "room_blueprint.have", "(у вас %s)");
        text(item + "room_blueprint.more", "…и ещё %s");
        text(item + "room_blueprint.pieces", "Предметов: %s, размер: %s × %s, высота: %s");
        text(item + "stain", "Морилка: %s");
        text(item + "toast", "Тост");
        text(item + "watering_can", "Лейка");
        text(item + "watering_can.tooltip",
                "Нажмите ПКМ по воде, раковине или ванне, чтобы наполнить лейку, затем по растениям, чтобы полить их (3×3)");
        text(item + "watering_can.water", "Вода: %s/%s");
        text("itemGroup.reikos_furniture", "Reiko's Furniture");
        text("itemGroup.reikos_furniture.styles", "Reiko's Furniture: стили");
        text("key.categories.reikos_furniture", "Reiko's Furniture");
        text("key.reikos_furniture.turn", "Повернуть мебель");

        String message = "message.reikos_furniture.";
        text(message + "arcade_score", "Новый рекорд: %s!");
        text(message + "bird_cage_empty", "Принесите попугая на плече, чтобы посадить его в клетку");
        text(message + "blueprint_blocked", "%s: не хватило места.");
        text(message + "blueprint_built", "Построено предметов: %s из %s.");
        text(message + "blueprint_cleared", "Чертёж очищен");
        text(message + "blueprint_copied", "Скопировано предметов: %s");
        text(message + "blueprint_corner", "Первый угол задан: теперь нажмите ПКМ по противоположному углу");
        text(message + "blueprint_empty", "В этой области нет мебели");
        text(message + "blueprint_missing", "Не хватает: %s");
        text(message + "blueprint_too_big", "Слишком большая область: максимальный размер чертежа по каждой оси — %s");
        text(message + "clock_time", "Сейчас %s");
        text(message + "dart_score", "Ваш результат: %s");
        text(message + "dolly_no_room", "Здесь для этого нет места");
        text(message + "dolly_not_empty", "Сначала выньте всё содержимое (сервер запрещает перевозить заполненные хранилища)");
        text(message + "dolly_not_storage", "Тележка перевозит только мебель для хранения");
        text(message + "dolly_not_yours", "Это не ваш сейф");
        text(message + "hammer_cannot_turn", "Этот предмет нельзя повернуть молотком");
        text(message + "hot_tub_empty", "Сначала наполните джакузи ведром воды");
        text(message + "ladder_cannot_slide", "Здесь не на что опереться");
        text(message + "lamp_linked", "Лампа подключена к выключателю (%s из %s)");
        text(message + "lamp_unlinked", "Лампа отключена от выключателя (%s из %s)");
        text(message + "laundry_busy", "Дождитесь окончания цикла");
        text(message + "mail_no_mailbox", "У игрока %s нет почтового ящика");
        text(message + "mail_nothing", "Положите то, что хотите отправить, в ячейки под именем");
        text(message + "mail_partly_sent", "Почтовый ящик игрока %s полон: то, что не поместилось, осталось здесь");
        text(message + "mail_received", "Вам пришла почта от игрока %s");
        text(message + "mail_sent", "Отправлено игроку %s");
        text(message + "mail_unknown_player", "Нет игрока с именем %s");
        text(message + "projector_no_screen", "Перед объективом нет проекционного экрана");
        text(message + "safe_locked", "Этот сейф принадлежит игроку %s");
        text(message + "switch_full", "Этот выключатель уже управляет лампами: %s из %s");
        text(message + "turned", "Мебель повёрнута на %s°");
        text(message + "watering_can_empty", "Лейка пуста");
        text(message + "workout_done", "Тренировка завершена: %s на минуту!");
        text(message + "workout_progress", "Тренировка: %s%%");
        text(message + "workout_rest", "Отдохните перед следующей тренировкой");
        text("recipe.reikos_furniture.appliance_time", "Время: %s с");
        text("recipe_category.reikos_furniture.appliance", "Кухонная техника");
        text("recipe_category.reikos_furniture.carpentry", "Мебельный верстак");
        text("reikos_furniture.configuration.title", "Настройки Reiko's Furniture");

        String room = "room.reikos_furniture.";
        text(room + "bar", "Домашний бар");
        text(room + "bathroom", "Ванная");
        text(room + "bedroom", "Спальня");
        text(room + "cafe", "Кафе и пекарня");
        text(room + "camping", "Кемпинг и хижина");
        text(room + "decor", "Декор");
        text(room + "dining", "Столовая");
        text(room + "gameroom", "Игровая");
        text(room + "garage", "Гараж");
        text(room + "greenhouse", "Теплица и сад");
        text(room + "gym", "Спорт и фитнес");
        text(room + "holiday", "Праздники");
        text(room + "kids", "Детская");
        text(room + "kitchen", "Кухня");
        text(room + "laundry", "Прачечная");
        text(room + "library", "Библиотека");
        text(room + "livingroom", "Гостиная");
        text(room + "metal", "Медь и железо");
        text(room + "music", "Музыкальная комната");
        text(room + "nursery", "Комната малыша и хобби");
        text(room + "office", "Кабинет");
        text(room + "outdoor", "Двор");
        text(room + "pets", "Уголок питомца");
        text(room + "spa", "Спа и бассейн");
        text(room + "stone", "Камень и бетон");
        text(room + "studio", "Мастерская художника");
        text(room + "theater", "Домашний кинотеатр");

        String style = "style.reikos_furniture.";
        text(style + "beach", "Пляжный стиль");
        text(style + "futuristic", "Футуристический стиль");
        text(style + "japanese", "Японский стиль");
        text(style + "medieval", "Средневековый стиль");
        text(style + "modern", "Современный стиль");
        text(style + "royal", "Королевский стиль");
        text(style + "rustic", "Деревенский стиль");
        text(style + "victorian", "Викторианский стиль");

        String sub = "subtitles.reikos_furniture.";
        text(sub + "arcade_blip", "Игровой автомат пиликает");
        text(sub + "basket_swish", "Мяч влетает в кольцо");
        text(sub + "blender", "Блендер жужжит");
        text(sub + "cash_register", "Касса звенит");
        text(sub + "coffee_brewing", "Кофе варится");
        text(sub + "doorbell", "Дверной звонок звенит");
        text(sub + "dryer_running", "Сушильная машина крутится");
        text(sub + "globe_spin", "Глобус вращается");
        text(sub + "microwave_ding", "Микроволновка пищит");
        text(sub + "oven_ding", "Таймер духовки звенит");
        text(sub + "popcorn_popping", "Попкорн лопается");
        text(sub + "pottery_wheel", "Гончарный круг вращается");
        text(sub + "projector", "Проектор жужжит");
        text(sub + "punch_thud", "Боксёрская груша глухо ухает");
        text(sub + "sewing_machine", "Швейная машинка стрекочет");
        text(sub + "sliding_door", "Раздвижная дверь скользит");
        text(sub + "steam_hiss", "Пар в сауне шипит");
        text(sub + "toaster_pop", "Тостер щёлкает");
        text(sub + "toilet_flush", "Унитаз смывает");
        text(sub + "toolbox_latch", "Защёлка ящика для инструментов щёлкает");
        text(sub + "treadmill", "Беговая дорожка гудит");
        text(sub + "tv_static", "Телевизор шипит");
        text(sub + "washer_running", "Стиральная машина работает");
        text(sub + "workbench_saw", "Пила пилит");

        String tooltip = "tooltip.reikos_furniture.";
        text(tooltip + "done_in", "Готово через %s с");
        text(tooltip + "fish", "Рыбы: %s из %s");
        text(tooltip + "growth", "Рост: %s из %s");
        text(tooltip + "lamps", "Подключено ламп: %s");
        text(tooltip + "mail", "Почта в ящике: %s");
        text(tooltip + "owner", "Владелец: %s");
        text(tooltip + "painting", "«%s», автор: %s");
        text(tooltip + "progress", "Прогресс: %s%%");
        text(adv + "fresh_from_the_oven.title", "С пылу с жару");
        text(adv + "fresh_from_the_oven.description", "Испеките что-нибудь в духовке");
        text(adv + "spa_day.title", "Банный день");
        text(adv + "spa_day.description", "Расслабьтесь в бурлящем джакузи");
        text(adv + "happy_camper.title", "Походное настроение");
        text(adv + "happy_camper.description", "Поспите в палатке");
        text(adv + "no_pain_no_gain.title", "Терпение и труд всё перетрут");
        text(adv + "no_pain_no_gain.description", "Завершите тренировку на спортивном тренажёре");
        text(adv + "master_plan.title", "Всё идёт по плану");
        text(adv + "master_plan.description", "Постройте комнату по чертежу");

        painting("big_wave", "Большая волна");
        painting("cat", "Кошка");
        painting("city_lights", "Огни города");
        painting("fruit_bowl", "Ваза с фруктами");
        painting("lighthouse", "Маяк");
        painting("meadow", "Луг");
        painting("mountains", "Горы");
        painting("night_hills", "Ночные холмы");
        painting("sailboat", "Парусник");
        painting("shapes", "Фигуры");
        painting("still_life", "Натюрморт");
        painting("sunset", "Закат");
        single("control_panel", "Панель управления");
        single("lamp_timer", "Таймер освещения");
        single("motion_sensor", "Датчик движения");
        text("item.reikos_furniture.control_panel.tooltip",
                "Крадучись нажмите ПКМ по лампам, телевизорам, проекторам, шторам, жалюзи и выключателям, чтобы подключить их (подключено: %s)");
        text("item.reikos_furniture.lamp_timer.tooltip",
                "Крадучись нажмите ПКМ по лампам, шторам и жалюзи, чтобы подключить их (подключено: %s)");
        text("item.reikos_furniture.motion_sensor.tooltip", "Крадучись нажмите ПКМ по лампам, чтобы подключить их (подключено: %s)");
        text("message.reikos_furniture.device_linked", "Подключено (%s из %s)");
        text("message.reikos_furniture.device_unlinked", "Отключено (%s из %s)");
        text("message.reikos_furniture.device_full", "Уже управляет устройствами: %s из %s");
        text("message.reikos_furniture.devices_too_far", "Устройств пропущено: %s (дальше %s блоков)");
        text("message.reikos_furniture.panel_empty", "К этой панели пока ничего не подключено");
        text("message.reikos_furniture.sensor_range", "Радиус датчика движения: %s бл.");
        text("smarthome.reikos_furniture.lights", "Свет (%s)");
        text("smarthome.reikos_furniture.screens", "Телевизор и проектор (%s)");
        text("smarthome.reikos_furniture.coverings", "Шторы и жалюзи (%s)");
        text("smarthome.reikos_furniture.on", "Вкл.");
        text("smarthome.reikos_furniture.off", "Выкл.");
        text("smarthome.reikos_furniture.open", "Открыть");
        text("smarthome.reikos_furniture.close", "Закрыть");
        text("smarthome.reikos_furniture.scenes", "Сценарии");
        text("smarthome.reikos_furniture.movie_night", "Вечер кино");
        text("smarthome.reikos_furniture.good_morning", "Доброе утро");
        text("smarthome.reikos_furniture.good_night", "Спокойной ночи");
        text("smarthome.reikos_furniture.all_off", "Всё выкл.");
        text("smarthome.reikos_furniture.on_at", "Свет включается в %s");
        text("smarthome.reikos_furniture.off_at", "Свет выключается в %s");
        text("smarthome.reikos_furniture.timer_hint",
                "Подключённые шторы и жалюзи закрываются, когда включается свет, и открываются, когда он выключается.");
        text("tooltip.reikos_furniture.devices", "Подключено устройств: %s");
        text("tooltip.reikos_furniture.timer", "Включено с %s до %s");
        text("tooltip.reikos_furniture.sensor_range", "Радиус: %s бл.");
        noun("neon_sign", "Неоновая вывеска", F);
        noun("doormat", "Придверный коврик", M);
        noun("shop_sign", "Подвесная вывеска", F);
        single("house_number_plate", "Табличка с номером дома");
        text("config.reikos_furniture.villagers_use_furniture", "Жители пользуются мебелью");
        nounPlural("swing", "Качели", F);
        noun("slide", "Горка", F);
        noun("trampoline", "Батут", M);
        noun("sandbox", "Песочница", F);
        nounPlural("seesaw", "Качели-балансир", F);
        noun("picnic_table", "Стол для пикника", M);
        noun("garden_gnome", "Садовый гном", M);
        single("garden_fountain", "Садовый фонтан");
        single("bird_bath", "Поилка для птиц");
        text("room.reikos_furniture.playground", "Детская площадка и двор");
        text("subtitles.reikos_furniture.slide", "Кто-то съезжает с горки");
        noun("feeding_trough", "Кормушка", F);
        noun("saddle_rack", "Стойка для седла", F);
        noun("stable_door", "Дверь конюшни", F);
        noun("nesting_box", "Гнездо для кур", N);
        single("water_trough", "Поилка");
        single("straw_bale", "Тюк соломы");
        single("butter_churn", "Маслобойка");
        single("milk_can", "Бидон для молока");
        text("room.reikos_furniture.farm", "Ферма и конюшня");
        text("subtitles.reikos_furniture.churn", "Маслобойка стучит");
        text("item.reikos_furniture.butter", "Сливочное масло");
        noun("potion_shelf", "Полка для зелий", F);
        noun("specimen_jar", "Банка для образцов", F);
        single("alembic", "Перегонный куб");
        single("lab_bench", "Лабораторный стол");
        single("telescope", "Телескоп");
        single("star_chart", "Звёздная карта");
        single("moon_calendar", "Лунный календарь");
        single("plasma_lamp", "Плазменная лампа");
        single("microscope", "Микроскоп");
        text("room.reikos_furniture.lab", "Лаборатория и обсерватория");
        text("message.reikos_furniture.moon_phase", "Луна сегодня ночью: %s");
        text("message.reikos_furniture.moon_phase.0", "Полнолуние");
        text("message.reikos_furniture.moon_phase.1", "Убывающая луна");
        text("message.reikos_furniture.moon_phase.2", "Последняя четверть");
        text("message.reikos_furniture.moon_phase.3", "Убывающий серп");
        text("message.reikos_furniture.moon_phase.4", "Новолуние");
        text("message.reikos_furniture.moon_phase.5", "Растущий серп");
        text("message.reikos_furniture.moon_phase.6", "Первая четверть");
        text("message.reikos_furniture.moon_phase.7", "Растущая луна");
        text("advancements.reikos_furniture.smart_home.title", "Умный дом");
        text("advancements.reikos_furniture.smart_home.description",
                "Запустите на панели управления сцену, которая переключит десять вещей сразу");
        text("advancements.reikos_furniture.bright_lights.title", "Яркие огни");
        text("advancements.reikos_furniture.bright_lights.description", "Напишите что-нибудь на неоновой вывеске");
        text("advancements.reikos_furniture.make_yourself_at_home.title", "Будьте как дома");
        text("advancements.reikos_furniture.make_yourself_at_home.description", "Посмотрите, как житель садится на вашу мебель");
        text("advancements.reikos_furniture.weee.title", "Ухууу!");
        text("advancements.reikos_furniture.weee.description", "Скатитесь с горки");
        text("advancements.reikos_furniture.boing.title", "Бум!");
        text("advancements.reikos_furniture.boing.description", "Приземлитесь на батут с высоты восьми блоков и подпрыгните");
        text("advancements.reikos_furniture.farm_fresh.title", "Прямо с фермы");
        text("advancements.reikos_furniture.farm_fresh.description", "Возьмите яйца из гнезда для кур");
        text("advancements.reikos_furniture.feeding_time.title", "Время кормёжки");
        text("advancements.reikos_furniture.feeding_time.description", "Посмотрите, как животные влюбляются у кормушки");
        text("advancements.reikos_furniture.stargazer.title", "Звездочёт");
        text("advancements.reikos_furniture.stargazer.description", "Посмотрите на ночное небо в телескоп");
        text("advancements.reikos_furniture.mad_scientist.title", "Безумный учёный");
        text("advancements.reikos_furniture.mad_scientist.description", "Сварите зелье в перегонном кубе");
        noun("elevator", "Лифт", M);
        text("subtitles.reikos_furniture.elevator", "Звонит лифт");
        text("config.reikos_furniture.pets_use_furniture", "Питомцы пользуются мебелью");
        noun("hive_box", "Улей", M);
        noun("flower_cart", "Цветочная тележка", F);
        noun("honey_shelf", "Полка для мёда", F);
        single("honey_extractor", "Медогонка");
        single("candle_maker", "Свечной станок");
        single("candelabra", "Канделябр");
        single("bee_smoker", "Дымарь");
        text("room.reikos_furniture.apiary", "Пасека и свечная лавка");
        text("subtitles.reikos_furniture.extractor", "Медогонка жужжит");
        noun("school_desk", "Школьная парта", F);
        noun("teachers_desk", "Учительский стол", M);
        noun("cubby_shelf", "Стеллаж с ящиками", M);
        single("blackboard", "Доска");
        single("whiteboard", "Маркерная доска");
        single("abacus", "Счёты");
        single("school_bell", "Школьный звонок");
        single("pencil_cup", "Стакан для карандашей");
        single("abc_poster", "Плакат с алфавитом");
        text("room.reikos_furniture.school", "Класс и школа");
        text("subtitles.reikos_furniture.school_bell", "Звенит школьный звонок");
        noun("medical_bed", "Больничная кровать", F);
        noun("privacy_screen", "Ширма", F);
        single("first_aid_cabinet", "Аптечка");
        single("xray_lightbox", "Негатоскоп");
        single("iv_stand", "Стойка для капельницы");
        single("wheelchair", "Инвалидная коляска");
        single("eye_chart", "Таблица для проверки зрения");
        single("doctors_scale", "Медицинские весы");
        text("room.reikos_furniture.clinic", "Клиника");
        noun("ships_wheel", "Штурвал", M);
        noun("captains_chair", "Капитанское кресло", N);
        single("treasure_chest", "Сундук с сокровищами");
        single("porthole", "Иллюминатор");
        single("ship_lantern", "Корабельный фонарь");
        single("anchor", "Якорь");
        single("lifebuoy", "Спасательный круг");
        single("rope_coil", "Бухта каната");
        single("ship_in_a_bottle", "Корабль в бутылке");
        single("sea_chart", "Морская карта");
        text("room.reikos_furniture.harbor", "Каюта и гавань");
        text("subtitles.reikos_furniture.ships_wheel", "Вращается штурвал");
        text("catalog.reikos_furniture.handbook", "Как это работает");
        text("catalog.reikos_furniture.handbook_hint", "Выберите тему, чтобы узнать, как это работает.");
        text("catalog.reikos_furniture.handbook_back", "‹ Все темы");
        text("catalog.reikos_furniture.handbook.sitting.title", "Сиденья и кровати");
        text("catalog.reikos_furniture.handbook.sitting.text",
                "Нажмите ПКМ по сиденью пустой рукой, чтобы сесть, а чтобы встать, начните красться. На каждом "
                + "сиденье помещается один игрок. Кровати, двухъярусные кровати, палатки, спальные мешки и гамаки "
                + "работают как ванильные кровати: в них можно проспать ночь и установить точку возрождения. Диваны, "
                + "повёрнутые в одну сторону, соединяются в один длинный диван, а столы из дерева одной породы — в "
                + "один большой стол.");
        text("catalog.reikos_furniture.handbook.placing.title", "Установка мебели");
        text("catalog.reikos_furniture.handbook.placing.text",
                "Пока вы держите предмет мебели, прозрачный предпросмотр показывает, где он встанет и куда будет "
                + "повёрнут, а там, где он не помещается, становится красным. Нажмите R, чтобы перед установкой "
                + "повернуть его на четверть оборота (R крадучись — в другую сторону). Настенные предметы "
                + "разворачиваются по стене. Большинство предметов можно ставить под водой.");
        text("catalog.reikos_furniture.handbook.hammer.title", "Мебельный молоток");
        text("catalog.reikos_furniture.handbook.hammer.text",
                "С мебельным молотком в руке нажмите ПКМ по установленному предмету, чтобы повернуть его по часовой "
                + "стрелке, или нажмите ПКМ крадучись, чтобы повернуть в другую сторону. Предметы высотой в два блока "
                + "поворачиваются целиком. Кровати, двери и предметы, которые после поворота не поместятся, остаются "
                + "как есть.");
        text("catalog.reikos_furniture.handbook.dolly.title", "Грузовая тележка");
        text("catalog.reikos_furniture.handbook.dolly.text",
                "С грузовой тележкой в руке нажмите ПКМ по мебели для хранения, чтобы поднять её вместе со всем "
                + "содержимым, затем нажмите ПКМ там, где хотите её поставить. Она встанет лицом к вам вместе со всем, "
                + "что в ней лежит. Сейф или сундук с сокровищами может перевезти только владелец.");
        text("catalog.reikos_furniture.handbook.repaint.title", "Краска и морилка");
        text("catalog.reikos_furniture.handbook.repaint.text",
                "Крадучись нажмите ПКМ по установленному предмету досками другой породы дерева, чтобы переделать его "
                + "из этой древесины, красителем или шерстью — чтобы сменить цвет ткани, а материалом стиля — чтобы "
                + "придать ему этот стиль. Предмет сохранит направление и всё, что в нём хранится. Чтобы покрыть "
                + "деревянную мебель морилкой, крадучись нажмите по ней ПКМ красителем; губка снимает морилку.");
        text("catalog.reikos_furniture.handbook.workbench.title", "Мебельный верстак");
        text("catalog.reikos_furniture.handbook.workbench.text",
                "Мебельный верстак работает как камнерез: положите доски любой породы в левую ячейку, нажмите на "
                + "предмет и заберите его (с Shift — столько, на сколько хватит досок). На нём делается любая "
                + "цельнодеревянная мебель из этой древесины. Предметы, для которых нужны другие материалы, создаются "
                + "на обычном верстаке.");
        text("catalog.reikos_furniture.handbook.catalog.title", "Этот каталог");
        text("catalog.reikos_furniture.handbook.catalog.text",
                "Выберите раздел слева и нажмите на предмет, чтобы увидеть его рецепт; прокрутите колёсико над ним, "
                + "чтобы посмотреть другие породы дерева и цвета. Кнопка «Создать» изготавливает его из того, что есть "
                + "в инвентаре (с Shift — столько, сколько получится). Ищите по названию, комнате или стилю, отмечайте "
                + "избранное звёздочкой и добавляйте предметы в список покупок, чтобы увидеть все нужные материалы.");
        text("catalog.reikos_furniture.handbook.blueprints.title", "Чертежи комнат");
        text("catalog.reikos_furniture.handbook.blueprints.text",
                "С чертежом комнаты в руке нажмите ПКМ по двум противоположным углам комнаты, чтобы скопировать её "
                + "мебель, затем нажмите ПКМ там, где должна быть копия: сначала появится предпросмотр, а R "
                + "поворачивает его. В режиме выживания используются предметы из вашего инвентаря, а чертёж сообщает, "
                + "чего не хватает. Чтобы очистить чертёж, крадучись нажмите ПКМ в воздух.");
        text("catalog.reikos_furniture.handbook.light_switches.title", "Выключатели");
        text("catalog.reikos_furniture.handbook.light_switches.text",
                "Возьмите выключатель в руку и крадучись нажмите ПКМ по лампам, чтобы подключить их (до 32 ламп в "
                + "пределах 32 блоков), затем повесьте выключатель на стену. Нажмите по нему ПКМ, чтобы выключить все "
                + "его лампы или включить их, если они все выключены. Подключить можно любую лампу из мода.");
        text("catalog.reikos_furniture.handbook.smart_home.title", "Умный дом");
        text("catalog.reikos_furniture.handbook.smart_home.text",
                "Лампы, телевизор, проектор, шторы, жалюзи или ставни подключаются к панели управления, таймеру "
                + "освещения или датчику движения так же, как к выключателю. С панели управления можно управлять всем "
                + "на одном экране и запускать сценарии вроде «Вечер кино» и «Спокойной ночи». Таймер работает по "
                + "времени суток, а датчик движения включает лампы, пока кто-то рядом.");
        text("catalog.reikos_furniture.handbook.signs.title", "Вывески и доски");
        text("catalog.reikos_furniture.handbook.signs.text",
                "Нажмите ПКМ по неоновой вывеске, придверному коврику, табличке с номером дома, подвесной вывеске, "
                + "доске или маркерной доске, чтобы написать текст. Неоновые вывески одного цвета и доски одного вида, "
                + "висящие рядом на стене, объединяются в одну длинную вывеску с текстом на весь ряд. Чтобы включить "
                + "или выключить неоновую вывеску, крадучись нажмите по ней ПКМ или используйте редстоун.");
        text("catalog.reikos_furniture.handbook.appliances.title", "Бытовая техника");
        text("catalog.reikos_furniture.handbook.appliances.text",
                "Кухонная плита и микроволновая печь готовят еду, как коптильня. Приборы для еды и напитков — от "
                + "кофеварки до свечного станка — начинают работу, как только положенное в них складывается в рецепт: "
                + "нажмите по ним ПКМ с каждым ингредиентом, и когда всё будет готово, результат выскочит наружу. На "
                + "странице каждого предмета в этом каталоге показано, как его сделать.");
        text("catalog.reikos_furniture.handbook.villagers.title", "Жители");
        text("catalog.reikos_furniture.handbook.villagers.text",
                "В свободное время жители подходят к ближайшим стульям, скамьям и диванам и ненадолго присаживаются: "
                + "в час сбора — за стол, а вечером — перед включённым телевизором. Они встают, если место нужно "
                + "игроку. Мебельщик работает за мебельным верстаком и торгует мебелью.");
        text("catalog.reikos_furniture.handbook.pets.title", "Питомцы");
        text("catalog.reikos_furniture.handbook.pets.text",
                "Приручённые кошки и собаки дремлют на ближайших лежанках для питомцев, а также на диванах и "
                + "кроватях (настройка сервера может оставить им только лежанки). Они держатся рядом с хозяином, если "
                + "он поблизости, и никогда не занимают место, на котором кто-то сидит. Раненые питомцы едят из миски "
                + "для корма с мясом или рыбой и восстанавливают здоровье.");
        text("catalog.reikos_furniture.handbook.mail.title", "Почта");
        text("catalog.reikos_furniture.handbook.mail.text",
                "Почтовый ящик принадлежит тому, кто его поставил. Любой может отправить из него до девяти предметов "
                + "его владельцу или другому игроку, у которого тоже есть почтовый ящик. Пока получателя нет, почта "
                + "ждёт его; она видна в любом из его ящиков, а когда есть почта, поднимается красный флажок.");
        text("catalog.reikos_furniture.handbook.elevator.title", "Лифты");
        text("catalog.reikos_furniture.handbook.elevator.text",
                "Ставьте блоки лифта друг над другом так, чтобы над каждым было два свободных блока. Прыгните на "
                + "лифте, чтобы подняться к следующему лифту выше, или начните красться, чтобы спуститься к следующему "
                + "ниже, — на расстояние до 32 блоков. Лифты любых цветов работают вместе.");
        text("catalog.reikos_furniture.handbook.playground.title", "Детская площадка");
        text("catalog.reikos_furniture.handbook.playground.text",
                "Сядьте на качели — и они раскачиваются всё выше и выше. Заберитесь по лесенке горки и шагните на "
                + "скат, чтобы скатиться вниз (крадитесь, чтобы остаться на месте). Батут с каждым разом подбрасывает "
                + "вас чуть выше, а приземление на него никогда не причиняет урона; крадитесь, чтобы остановиться. На "
                + "качелях-балансире катаются вдвоём, а нажатие ПКМ по песочнице строит в ней замок из песка.");
        text("catalog.reikos_furniture.handbook.farm.title", "Ферма и конюшня");
        text("catalog.reikos_furniture.handbook.farm.text",
                "Наполните кормушку тем, что едят животные: раненые животные поблизости восстанавливают здоровье, а "
                + "взрослые, у которых рядом есть пара, размножаются, как если бы вы их покормили. Куры несутся в "
                + "гнёздах для кур. Крадучись нажмите ПКМ по двери конюшни, чтобы открыть только её верхнюю половину. "
                + "В бидон для молока помещается четыре ведра молока.");
        text("catalog.reikos_furniture.handbook.lab.title", "Лаборатория");
        text("catalog.reikos_furniture.handbook.lab.text",
                "По сути перегонный куб — это варочная стойка: в нём варится любое зелье, а воронки его наполняют. "
                + "Нажмите ПКМ по телескопу, чтобы посмотреть в него; ночью под открытым небом он покажет фазу луны. "
                + "Лунный календарь меняется вместе с луной.");
        text("catalog.reikos_furniture.handbook.apiary.title", "Пасека");
        text("catalog.reikos_furniture.handbook.apiary.text",
                "Пчёлы живут в ульях так же, как в ванильных: ульи наполняются мёдом, а ножницы или пузырёк "
                + "позволяют его собрать. Медогонка делает бутылочку мёда из двух пчелиных сот и стеклянного пузырька, "
                + "а свечной станок — свечи из пчелиных сот и нити (добавьте краситель, чтобы получить цветные).");
        text("catalog.reikos_furniture.handbook.classroom.title", "Школьный класс");
        text("catalog.reikos_furniture.handbook.classroom.text",
                "На доске или маркерной доске можно написать три строки; доски, стоящие рядом, образуют одну большую "
                + "доску. Школьная парта — это одновременно и сиденье, и стол. Школьный звонок звенит, если по нему "
                + "щёлкнуть или подать на него импульс редстоуна, а костяшки счётов сдвигаются, если по ним щёлкнуть.");
        text("catalog.reikos_furniture.handbook.clinic.title", "Клиника");
        text("catalog.reikos_furniture.handbook.clinic.text",
                "Сядьте на больничную кровать, когда вы ранены, и вы будете получать Регенерацию, пока не "
                + "поправитесь. Жители оставляют эти кровати пациентам. Негатоскоп — это лампа, а ширмы и стойки для "
                + "капельницы высотой в два блока.");
        text("catalog.reikos_furniture.handbook.harbor.title", "Корабельная каюта");
        text("catalog.reikos_furniture.handbook.harbor.text",
                "Нажмите ПКМ по штурвалу, чтобы покрутить его. Сундук с сокровищами — это сейф: открыть или сломать "
                + "его может только тот, кто его поставил. Щёлкните по иллюминатору, чтобы распахнуть его, а "
                + "корабельный фонарь включается и выключается, как любая лампа.");
        text("advancements.reikos_furniture.going_up.title", "Поехали вверх!");
        text("advancements.reikos_furniture.going_up.description", "Прокатитесь на лифте");
        text("advancements.reikos_furniture.cat_nap.title", "Тихий час");
        text("advancements.reikos_furniture.cat_nap.description", "Увидьте, как ваш питомец дремлет на мебели");
        text("advancements.reikos_furniture.busy_bee.title", "Трудолюбивая пчёлка");
        text("advancements.reikos_furniture.busy_bee.description", "Соберите мёд из полного улья");
        text("advancements.reikos_furniture.teachers_pet.title", "Любимчик учителя");
        text("advancements.reikos_furniture.teachers_pet.description", "Напишите что-нибудь на доске или маркерной доске");
        text("advancements.reikos_furniture.doctors_orders.title", "Предписание врача");
        text("advancements.reikos_furniture.doctors_orders.description", "Выздоровейте на больничной кровати");
        text("advancements.reikos_furniture.ahoy.title", "Полундра!");
        text("advancements.reikos_furniture.ahoy.description", "Раскрутите штурвал");
    }

    private void painting(String id, String title) {
        text("painting.reikos_furniture." + id + ".title", title);
        text("painting.reikos_furniture." + id + ".author", "Reiko's Furniture");
    }

    @Override
    public String locale() {
        return "ru_ru";
    }

    @Override
    protected List<String> prepositions() {
        return List.of("из ");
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
