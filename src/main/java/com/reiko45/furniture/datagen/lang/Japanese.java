package com.reiko45.furniture.datagen.lang;

import static com.reiko45.furniture.datagen.lang.Grammar.Gender.N;

import com.reiko45.furniture.core.Style;
import java.util.EnumMap;
import java.util.Map;

/** Japanese. Not yet reviewed by a native speaker; corrections are welcome. */
public class Japanese extends CjkGrammar {
    private static final String[] WOODS = {"オークの", "トウヒの", "シラカバの", "ジャングルの", "アカシアの", "ダークオークの", "マングローブの", "サクラの", "竹の", "真紅の",
            "歪んだ"};
    private static final String[] COLORS = {"白色の", "橙色の", "赤紫色の", "空色の", "黄色の", "黄緑色の", "桃色の", "灰色の", "薄灰色の", "青緑色の", "紫色の",
            "青色の", "茶色の", "緑色の", "赤色の", "黒色の"};
    private static final Map<Style, String> STYLES = new EnumMap<>(Map.of(
            Style.RUSTIC, "素朴な",
            Style.MODERN, "モダンな",
            Style.ROYAL, "ロイヤルな",
            Style.JAPANESE, "和風の",
            Style.MEDIEVAL, "中世風の",
            Style.VICTORIAN, "ヴィクトリア朝風の",
            Style.FUTURISTIC, "近未来風の",
            Style.BEACH, "ビーチハウス風の"));

    public Japanese() {
        noun("bar_counter", "バーカウンター", N);
        noun("baseboard", "幅木", N);
        noun("bed", "ベッド", N);
        noun("bench", "ベンチ", N);
        noun("book_stand", "書見台", N);
        noun("bookshelf", "本棚", N);
        noun("bunk_bed", "二段ベッド", N);
        noun("cat_tree", "キャットタワー", N);
        noun("changing_table", "おむつ替え台", N);
        noun("coffee_table", "ローテーブル", N);
        noun("counter", "カウンター", N);
        noun("crib", "ベビーベッド", N);
        noun("crown_molding", "廻り縁", N);
        noun("cutting_board", "まな板", N);
        noun("desk", "机", N);
        noun("dining_chair", "ダイニングチェア", N);
        noun("dining_table", "ダイニングテーブル", N);
        noun("dresser", "整理だんす", N);
        noun("filing_cabinet", "ファイルキャビネット", N);
        noun("floor_lamp", "フロアランプ", N);
        noun("french_door", "フレンチドア", N);
        noun("garden_bench", "ガーデンベンチ", N);
        noun("glass_cupboard", "ガラス扉の食器棚", N);
        noun("glass_upper_cabinet", "ガラス扉の吊り戸棚", N);
        noun("globe", "地球儀", N);
        noun("kids_chair", "子ども用椅子", N);
        noun("kids_table", "子ども用テーブル", N);
        noun("kitchen_island", "キッチンアイランド", N);
        noun("laundry_basket", "洗濯かご", N);
        noun("library_ladder", "書架用はしご", N);
        noun("mirror", "鏡", N);
        noun("nightstand", "ナイトテーブル", N);
        noun("parquet", "寄木フローリング", N);
        noun("parquet_slab", "寄木フローリングのハーフブロック", N);
        noun("patio_chair", "パティオチェア", N);
        noun("patio_table", "パティオテーブル", N);
        noun("pegboard", "有孔ボード", N);
        noun("piano", "ピアノ", N);
        noun("piano_bench", "ピアノ椅子", N);
        noun("picture_frame", "フォトフレーム", N);
        noun("planter_box", "プランターボックス", N);
        noun("pool_table", "ビリヤード台", N);
        noun("record_player", "レコードプレーヤー", N);
        noun("rocking_horse", "揺り木馬", N);
        noun("shutters", "鎧戸", N);
        noun("sideboard", "サイドボード", N);
        noun("sink", "流し台", N);
        noun("sliding_door", "引き戸", N);
        noun("table_lamp", "テーブルランプ", N);
        noun("tall_bookcase", "背の高い本棚", N);
        noun("toy_chest", "おもちゃ箱", N);
        noun("tv_stand", "テレビ台", N);
        noun("upper_cabinet", "吊り戸棚", N);
        noun("vanity", "ドレッサー", N);
        noun("wall_clock", "掛け時計", N);
        noun("wall_lamp", "壁掛けランプ", N);
        noun("wall_shelf", "壁掛け棚", N);
        noun("wardrobe", "ワードローブ", N);
        noun("window", "窓", N);
        noun("wine_rack", "ワインラック", N);
        noun("workshop_bench", "工作台", N);
        noun("writing_desk", "ライティングデスク", N);
        noun("plant_stand", "フラワースタンド", N);
        noun("window_flower_box", "窓用フラワーボックス", N);
        noun("garden_shed_cabinet", "ガーデン収納棚", N);
        noun("growing_pot", "栽培鉢", N);
        noun("hanging_planter", "ハンギングプランター", N);
        noun("speaker", "スピーカー", N);
        noun("recliner", "リクライニングチェア", N);
        noun("easel", "イーゼル", N);
        noun("vase", "花瓶", N);
        noun("floor_cushion", "座布団", N);
        noun("paint_pots", "ペンキ缶", N);
        noun("present", "プレゼント", N);
        noun("stocking", "クリスマスの靴下", N);
        noun("concrete_table", "コンクリートテーブル", N);
        noun("concrete_bench", "コンクリートベンチ", N);
        noun("concrete_counter", "コンクリートカウンター", N);
        noun("concrete_planter", "コンクリートプランター", N);
        noun("mailbox", "郵便受け", N);
        noun("cake_display_case", "ケーキショーケース", N);
        noun("bakery_shelf", "パン陳列棚", N);
        noun("booth_seat", "ボックスシート", N);
        noun("bistro_table", "ビストロテーブル", N);
        noun("bistro_chair", "ビストロチェア", N);
        noun("stand_mixer", "スタンドミキサー", N);
        noun("sauna_bench", "サウナベンチ", N);
        noun("massage_table", "マッサージベッド", N);
        noun("sun_lounger", "サンラウンジャー", N);
        noun("parasol", "パラソル", N);
        noun("pool_float", "浮き輪", N);
        noun("tent", "テント", N);
        noun("sleeping_bag", "寝袋", N);
        noun("hammock", "ハンモック", N);
        noun("camp_chair", "キャンプチェア", N);
        noun("log_bench", "丸太ベンチ", N);
        noun("rocking_chair", "ロッキングチェア", N);
        noun("cooler", "クーラーボックス", N);
        noun("lantern_post", "ランタンポール", N);
        noun("firewood_rack", "薪ラック", N);
        noun("punching_bag", "サンドバッグ", N);
        noun("yoga_mat", "ヨガマット", N);
        noun("sports_locker", "ロッカー", N);
        noun("trophy_shelf", "トロフィー棚", N);
        noun("armchair", "アームチェア", N);
        noun("baby_mobile", "ベビーメリー", N);
        noun("bar_stool", "バースツール", N);
        noun("blinds", "ブラインド", N);
        noun("curtains", "カーテン", N);
        noun("feeding_bowl", "餌皿", N);
        noun("gaming_chair", "ゲーミングチェア", N);
        noun("office_chair", "オフィスチェア", N);
        noun("oil_drum", "ドラム缶", N);
        noun("pendant_lamp", "ペンダントライト", N);
        noun("pet_bed", "ペットベッド", N);
        noun("rug", "ラグ", N);
        noun("sofa", "ソファ", N);
        noun("toolbox", "工具箱", N);
        noun("towel_rack", "タオル掛け", N);
        noun("wallpaper", "壁紙", N);

        single("light_switch", "照明スイッチ");
        single("wrought_iron_garden_chair", "錬鉄製のガーデンチェア");
        single("wrought_iron_garden_table", "錬鉄製のガーデンテーブル");
        single("wrought_iron_bench", "錬鉄製のベンチ");
        single("wrought_iron_lamp_post", "錬鉄製の街灯");
        single("christmas_tree", "クリスマスツリー");
        single("warm_string_lights", "暖色のストリングライト");
        single("colorful_string_lights", "カラフルなストリングライト");
        single("wreath", "リース");
        single("snow_globe", "スノードーム");
        single("gravestone", "墓石");
        single("fake_cobweb", "飾りのクモの巣");
        single("hanging_bats", "コウモリの吊り飾り");
        single("candy_bowl", "キャンディボウル");
        single("witch_cauldron", "魔女の大釜");
        single("canvas", "キャンバス");
        single("pottery_wheel", "ろくろ");
        single("terracotta_vase", "テラコッタの花瓶");
        single("sewing_machine", "ミシン");
        single("oven", "オーブン");
        single("ice_cream_maker", "アイスクリームメーカー");
        single("cash_register", "レジ");
        single("cake_stand", "ケーキスタンド");
        single("hot_tub", "ジャグジー");
        single("sauna_heater", "サウナストーブ");
        single("pool_ladder", "プール用はしご");
        single("diving_board", "飛び込み台");
        single("campfire_grill", "焚き火グリル");
        single("wood_stove", "薪ストーブ");
        single("mounted_antlers", "鹿角の壁飾り");
        single("treadmill", "ランニングマシン");
        single("exercise_bike", "エアロバイク");
        single("weight_bench", "トレーニングベンチ");
        single("dumbbell_rack", "ダンベルラック");
        single("gold_trophy", "金のトロフィー");
        single("silver_trophy", "銀のトロフィー");
        single("bronze_trophy", "銅のトロフィー");
        single("basketball_hoop", "バスケットゴール");
        single("projector_screen", "プロジェクタースクリーン");
        single("projector", "プロジェクター");
        single("popcorn_machine", "ポップコーンマシン");
        single("movie_poster", "映画のポスター");
        single("terracotta_growing_pot", "テラコッタの栽培鉢");
        single("aquarium", "水槽");
        single("arcade_cabinet", "アーケードゲーム機");
        single("bathroom_cabinet", "洗面所の戸棚");
        single("bathroom_sink", "洗面台");
        single("bathtub", "バスタブ");
        single("bird_cage", "鳥かご");
        single("blender", "ミキサー");
        single("ceiling_light", "シーリングライト");
        single("chalkboard", "黒板");
        single("chandelier", "シャンデリア");
        single("coffee_machine", "コーヒーメーカー");
        single("computer", "パソコン");
        single("dartboard", "ダーツボード");
        single("desk_lamp", "デスクライト");
        single("doorbell", "ドアベル");
        single("drum_kit", "ドラムセット");
        single("dryer", "乾燥機");
        single("espresso_machine", "エスプレッソマシン");
        single("fireplace", "暖炉");
        single("fridge", "冷蔵庫");
        single("furniture_workbench", "家具作業台");
        single("grill", "バーベキューグリル");
        single("metal_shelving", "スチールラック");
        single("microwave", "電子レンジ");
        single("plate", "皿");
        single("reading_lamp", "読書灯");
        single("safe", "金庫");
        single("shower", "シャワー");
        single("stove", "コンロ");
        single("toaster", "トースター");
        single("toilet", "トイレ");
        single("trash_can", "ゴミ箱");
        single("tv", "テレビ");
        single("washing_machine", "洗濯機");
        single("white_tiles", "白色のタイル");
        single("black_tiles", "黒色のタイル");
        single("checkered_tiles", "市松模様のタイル");
        single("blue_tiles", "青色のタイル");
        single("green_tiles", "緑色のタイル");
        single("terracotta_tiles", "テラコッタタイル");
        single("marble_tiles", "大理石のタイル");
        single("hexagon_tiles", "六角形のタイル");
        single("black_marble_bench", "黒大理石のベンチ");
        single("black_marble_coffee_table", "黒大理石のローテーブル");
        single("black_marble_counter", "黒大理石のカウンター");
        single("black_marble_dining_table", "黒大理石のダイニングテーブル");
        single("black_marble_planter", "黒大理石のプランター");
        single("blackstone_bench", "ブラックストーンのベンチ");
        single("blackstone_coffee_table", "ブラックストーンのローテーブル");
        single("blackstone_counter", "ブラックストーンのカウンター");
        single("blackstone_dining_table", "ブラックストーンのダイニングテーブル");
        single("blackstone_planter", "ブラックストーンのプランター");
        single("copper_chair", "銅の椅子");
        single("copper_lamp", "銅のランプ");
        single("copper_table", "銅のテーブル");
        single("exposed_copper_chair", "風化した銅の椅子");
        single("exposed_copper_lamp", "風化した銅のランプ");
        single("exposed_copper_table", "風化した銅のテーブル");
        single("oxidized_copper_chair", "酸化した銅の椅子");
        single("oxidized_copper_lamp", "酸化した銅のランプ");
        single("oxidized_copper_table", "酸化した銅のテーブル");
        single("quartz_bench", "クォーツのベンチ");
        single("quartz_coffee_table", "クォーツのローテーブル");
        single("quartz_counter", "クォーツのカウンター");
        single("quartz_dining_table", "クォーツのダイニングテーブル");
        single("quartz_planter", "クォーツのプランター");
        single("stone_brick_bench", "石レンガのベンチ");
        single("stone_brick_coffee_table", "石レンガのローテーブル");
        single("stone_brick_counter", "石レンガのカウンター");
        single("stone_brick_dining_table", "石レンガのダイニングテーブル");
        single("stone_brick_planter", "石レンガのプランター");
        single("waxed_copper_chair", "錆止めされた銅の椅子");
        single("waxed_copper_lamp", "錆止めされた銅のランプ");
        single("waxed_copper_table", "錆止めされた銅のテーブル");
        single("waxed_exposed_copper_chair", "錆止めされた風化した銅の椅子");
        single("waxed_exposed_copper_lamp", "錆止めされた風化した銅のランプ");
        single("waxed_exposed_copper_table", "錆止めされた風化した銅のテーブル");
        single("waxed_oxidized_copper_chair", "錆止めされた酸化した銅の椅子");
        single("waxed_oxidized_copper_lamp", "錆止めされた酸化した銅のランプ");
        single("waxed_oxidized_copper_table", "錆止めされた酸化した銅のテーブル");
        single("waxed_weathered_copper_chair", "錆止めされた錆びた銅の椅子");
        single("waxed_weathered_copper_lamp", "錆止めされた錆びた銅のランプ");
        single("waxed_weathered_copper_table", "錆止めされた錆びた銅のテーブル");
        single("weathered_copper_chair", "錆びた銅の椅子");
        single("weathered_copper_lamp", "錆びた銅のランプ");
        single("weathered_copper_table", "錆びた銅のテーブル");
        single("white_marble_bench", "白大理石のベンチ");
        single("white_marble_coffee_table", "白大理石のローテーブル");
        single("white_marble_counter", "白大理石のカウンター");
        single("white_marble_dining_table", "白大理石のダイニングテーブル");
        single("white_marble_planter", "白大理石のプランター");

        String adv = "advancements.reikos_furniture.";
        text(adv + "a_fresh_coat.description", "家具を塗り替えるか、ステインで着色する");
        text(adv + "a_fresh_coat.title", "ペンキ塗りたて");
        text(adv + "a_matter_of_style.description", "スタイル付きの家具を作る");
        text(adv + "a_matter_of_style.title", "スタイルにこだわって");
        text(adv + "bullseye.description", "ダーツで50点を取る");
        text(adv + "bullseye.title", "ど真ん中！");
        text(adv + "coffee_break.description", "キッチン家電かバーの機器で作った飲み物を飲む");
        text(adv + "coffee_break.title", "コーヒーブレイク");
        text(adv + "copper_age.description", "錆止めされた銅の家具を手に入れる");
        text(adv + "copper_age.title", "銅器時代");
        text(adv + "deck_the_halls.description", "クリスマスツリーに明かりを灯す");
        text(adv + "deck_the_halls.title", "ひいらぎ飾ろう");
        text(adv + "fresh_laundry.description", "洗濯機で何かの染料を洗い落とす");
        text(adv + "fresh_laundry.title", "洗いたて");
        text(adv + "good_boy.description", "ペットに餌皿から餌を食べさせる");
        text(adv + "good_boy.title", "いい子はだーれだ？");
        text(adv + "green_thumb.description", "栽培鉢で植物を最後まで育てる");
        text(adv + "green_thumb.title", "園芸の達人");
        text(adv + "heavy_lifting.description", "台車で収納家具を中身ごと運ぶ");
        text(adv + "heavy_lifting.title", "力仕事");
        text(adv + "high_score.description", "アーケードゲーム機で9000点以上を取る");
        text(adv + "high_score.title", "ハイスコア");
        text(adv + "home_sweet_home.description", "すべての部屋の家具を1つずつ手に入れる");
        text(adv + "home_sweet_home.title", "我が家が一番");
        text(adv + "interior_designer.description", "ハンマーで家具を回転させる");
        text(adv + "interior_designer.title", "インテリアデザイナー");
        text(adv + "let_there_be_light.description", "1つの照明スイッチに5つのランプを接続する");
        text(adv + "let_there_be_light.title", "光あれ");
        text(adv + "movie_night.description", "リクライニングチェアに座って映画を観る");
        text(adv + "movie_night.title", "おうち映画館");
        text(adv + "root.description", "最初の家具を作る");
        text(adv + "root.title", "Reiko's Furniture");
        text(adv + "style_icon.description", "8つのスタイルすべての家具を1つずつ手に入れる");
        text(adv + "style_icon.title", "おしゃれの達人");
        text(adv + "take_a_seat.description", "椅子、ソファ、スツールのどれかに座る");
        text(adv + "take_a_seat.title", "どうぞお掛けください");
        text(adv + "the_artist.description", "絵にサインする");
        text(adv + "the_artist.title", "芸術家");
        text(adv + "tickling_the_ivories.description", "ピアノで音を鳴らす");
        text(adv + "tickling_the_ivories.title", "鍵盤の調べ");
        text(adv + "valued_customer.description", "家具職人から家具を買う");
        text(adv + "valued_customer.title", "お得意様");
        text(adv + "woodworker.description", "家具作業台を作る。家具カタログも一緒にもらえる");
        text(adv + "woodworker.title", "木工職人");
        text(adv + "youve_got_mail.description", "郵便受けで小包を受け取る");
        text(adv + "youve_got_mail.title", "お届け物です！");
        text("block.reikos_furniture.present.full", "何か入っている…");

        String catalog = "catalog.reikos_furniture.";
        text(catalog + "add_blueprint", "+ 設計図");
        text(catalog + "clear_list", "クリア");
        text(catalog + "craft", "作成");
        text(catalog + "craft_all", "すべて作成");
        text(catalog + "craft_list", "作れる分を作成");
        text(catalog + "extras", "道具と食べ物");
        text(catalog + "favorite_add", "お気に入りに追加");
        text(catalog + "favorite_remove", "お気に入りから削除");
        text(catalog + "favorites", "★ お気に入り");
        text(catalog + "have", "所持数：%s / %s");
        text(catalog + "hint", "左のセクションを選び、家具をクリックすると作り方が表示されます。レシピの上でスクロールすると、ほかの木材や色に切り替わります。");
        text(catalog + "list_add", "+ リスト");
        text(catalog + "list_add_tip", "買い物リストに1つ追加（Shift：4つ）");
        text(catalog + "list_empty", "買い物リストは空です。家具を選んで「+ リスト」をクリックするか、部屋の設計図を持って「+ 設計図」をクリックしてください。");
        text(catalog + "list_remove", "− リスト");
        text(catalog + "list_remove_tip", "買い物リストから1つ削除（Shift：すべて）");
        text(catalog + "made_in", "作成場所：%s");
        text(catalog + "materials", "必要な材料");
        text(catalog + "missing", "これを作る材料が足りません");
        text(catalog + "more_materials", "…ほか%s個");
        text(catalog + "no_favorites", "お気に入りはまだありません。家具を選んで星をクリックしてください。");
        text(catalog + "no_recipe", "作成不可");
        text(catalog + "no_results", "見つかりませんでした。");
        text(catalog + "pieces", "%s点");
        text(catalog + "search", "検索…");
        text(catalog + "search_results", "検索：%s");
        text(catalog + "shopping_list", "買い物リスト");
        text(catalog + "variants", "バリエーション %s / %s");
        text(catalog + "workbench", "家具作業台：板材%s枚");
        text("config.jade.plugin_reikos_furniture.furniture", "Reiko's Furniture");

        String config = "config.reikos_furniture.";
        text(config + "appliance_speed", "家電の速度");
        text(config + "display", "表示");
        text(config + "dolly_carries_full_storage", "台車で中身入りの収納家具を運べる");
        text(config + "furnish_vanilla_houses", "バニラの村の家に家具を置く");
        text(config + "furnished_house_weight", "家具付きの家の生成重み");
        text(config + "furniture_store_weight", "家具店の生成重み");
        text(config + "gameplay", "ゲームプレイ");
        text(config + "laundry_cycle_seconds", "洗濯時間（秒）");
        text(config + "modded_woods", "他のModの木材");
        text(config + "modded_woods.enabled", "他のModの木材の家具");
        text(config + "modded_woods.styles", "他のModの木材のスタイル");
        text(config + "placement_preview", "設置プレビュー");
        text(config + "preview_opacity", "プレビューの不透明度");
        text(config + "safe_owner_only", "金庫を持ち主だけが開けられるようにする");
        text(config + "village_workshop_weight", "村の工房の生成重み");
        text(config + "world", "ワールド");
        text("config.waila.plugin_reikos_furniture.furniture", "Reiko's Furniture");

        String container = "container.reikos_furniture.";
        text(container + "easel", "絵画");
        text(container + "easel.brush", "筆");
        text(container + "easel.fill", "塗りつぶし");
        text(container + "easel.sign", "サインする");
        text(container + "easel.signing", "タイトルを付けてください。サインした絵は変更できません。");
        text(container + "easel.title", "タイトル");
        text(container + "furniture_workbench", "家具作業台");
        text(container + "furniture_workbench.cost", "板材%s枚が必要");
        text(container + "mailbox", "%sの郵便受け");
        text(container + "mailbox.not_yours", "この郵便受けの郵便を読めるのは%sだけです。ここから郵便を送ることはできます。");
        text(container + "mailbox.send", "送る");
        text(container + "mailbox.send_to", "宛先：");
        text(container + "microwave", "電子レンジ");
        text(container + "stove", "コンロ");
        text("emi.category.reikos_furniture.appliance", "キッチン家電");
        text("emi.category.reikos_furniture.carpentry", "家具作業台");
        text("entity.minecraft.villager.furniture_maker", "家具職人");
        text("entity.minecraft.villager.reikos_furniture.furniture_maker", "家具職人");

        String item = "item.reikos_furniture.";
        text(item + "berry_ice_cream", "ベリーアイスクリーム");
        text(item + "berry_muffin", "ベリーマフィン");
        text(item + "canvas.by", "作：%s");
        text(item + "canvas.tooltip", "イーゼルに置くと絵を描けます");
        text(item + "canvas.unfinished", "未完成の絵");
        text(item + "chocolate_ice_cream", "チョコレートアイスクリーム");
        text(item + "coffee", "コーヒー");
        text(item + "croissant", "クロワッサン");
        text(item + "cupcake", "カップケーキ");
        text(item + "espresso", "エスプレッソ");
        text(item + "fruit_smoothie", "フルーツスムージー");
        text(item + "furniture_catalog", "家具カタログ");
        text(item + "furniture_catalog.tooltip", "すべての家具を部屋とスタイル別に掲載");
        text(item + "hammer", "家具用ハンマー");
        text(item + "hammer.tooltip", "家具を右クリックで回転（スニーク：逆回転）");
        text(item + "hot_cocoa", "ホットココア");
        text(item + "latte", "カフェラテ");
        text(item + "light_switch.tooltip", "スニークしながらランプを右クリックで接続（接続数：%s）");
        text(item + "melon_ice_cream", "スイカアイスクリーム");
        text(item + "moving_dolly", "台車");
        text(item + "moving_dolly.carrying", "運搬中：%s");
        text(item + "moving_dolly.tooltip", "収納家具を右クリックすると中身ごと運べます");
        text(item + "popcorn", "ポップコーン");
        text(item + "room_blueprint", "部屋の設計図");
        text(item + "room_blueprint.build", "右クリックで建築（Rで回転）。スニークしながら空中を右クリックで消去");
        text(item + "room_blueprint.corner", "最初の角：%s, %s, %s");
        text(item + "room_blueprint.count", "%s× %s");
        text(item + "room_blueprint.empty", "2つの角を右クリックすると、その間にある家具をコピーします");
        text(item + "room_blueprint.have", "（所持：%s）");
        text(item + "room_blueprint.more", "…ほか%s点");
        text(item + "room_blueprint.pieces", "%s点、%s×%sブロック、高さ%s");
        text(item + "stain", "ステイン：%s");
        text(item + "toast", "トースト");
        text(item + "watering_can", "じょうろ");
        text(item + "watering_can.tooltip", "水、流し台、バスタブを右クリックして水を汲み、植物を右クリックして水やり（3×3）");
        text(item + "watering_can.water", "水：%s/%s");
        text("itemGroup.reikos_furniture", "Reiko's Furniture");
        text("itemGroup.reikos_furniture.styles", "Reiko's Furniture：スタイル");
        text("key.categories.reikos_furniture", "Reiko's Furniture");
        text("key.reikos_furniture.turn", "家具を回転");

        String message = "message.reikos_furniture.";
        text(message + "arcade_score", "ハイスコア更新：%s！");
        text(message + "bird_cage_empty", "オウムを肩に乗せて来ると、鳥かごに入れられます");
        text(message + "blueprint_blocked", "%sを置く場所がありませんでした。");
        text(message + "blueprint_built", "%s/%s点を設置しました。");
        text(message + "blueprint_cleared", "設計図を消去しました");
        text(message + "blueprint_copied", "%s点をコピーしました");
        text(message + "blueprint_corner", "最初の角を設定しました。次に反対側の角を右クリックしてください");
        text(message + "blueprint_empty", "その範囲には家具がありません");
        text(message + "blueprint_missing", "不足：%s");
        text(message + "blueprint_too_big", "大きすぎます。設計図に入るのは各方向%sブロックまでです");
        text(message + "clock_time", "現在の時刻：%s");
        text(message + "dart_score", "%s点！");
        text(message + "dolly_no_room", "ここには置く場所がありません");
        text(message + "dolly_not_empty", "先に中身を空にしてください（このサーバーでは中身入りの収納家具は運べません）");
        text(message + "dolly_not_storage", "台車で運べるのは収納家具だけです");
        text(message + "dolly_not_yours", "この金庫はあなたのものではありません");
        text(message + "hammer_cannot_turn", "この家具はハンマーで回転できません");
        text(message + "hot_tub_empty", "先に水入りバケツでジャグジーに水を入れてください");
        text(message + "ladder_cannot_slide", "そこには立てかけられる場所がありません");
        text(message + "lamp_linked", "ランプをスイッチに接続しました（%s/%s）");
        text(message + "lamp_unlinked", "ランプとスイッチの接続を解除しました（%s/%s）");
        text(message + "laundry_busy", "洗濯が終わるまでお待ちください");
        text(message + "mail_no_mailbox", "%sは郵便受けを持っていません");
        text(message + "mail_nothing", "送りたいものを名前の下のスロットに入れてください");
        text(message + "mail_partly_sent", "%sの郵便受けがいっぱいです。入りきらなかった分はここに残っています");
        text(message + "mail_received", "%sから郵便が届きました");
        text(message + "mail_sent", "%sに送りました");
        text(message + "mail_unknown_player", "%sという名前のプレイヤーはいません");
        text(message + "projector_no_screen", "レンズの前にプロジェクタースクリーンがありません");
        text(message + "safe_locked", "この金庫は%sのものです");
        text(message + "switch_full", "このスイッチはすでに%s/%s個のランプを制御しています");
        text(message + "turned", "家具を%s°回転しました");
        text(message + "watering_can_empty", "じょうろが空です");
        text(message + "workout_done", "トレーニング完了：1分間の%s！");
        text(message + "workout_progress", "トレーニング：%s%%");
        text(message + "workout_rest", "次のトレーニングの前に休憩しましょう");
        text("recipe.reikos_furniture.appliance_time", "所要時間：%s秒");
        text("recipe_category.reikos_furniture.appliance", "キッチン家電");
        text("recipe_category.reikos_furniture.carpentry", "家具作業台");
        text("reikos_furniture.configuration.title", "Reiko's Furniture の設定");

        String room = "room.reikos_furniture.";
        text(room + "bar", "ホームバー");
        text(room + "bathroom", "バスルーム");
        text(room + "bedroom", "寝室");
        text(room + "cafe", "カフェ＆ベーカリー");
        text(room + "camping", "キャンプ＆山小屋");
        text(room + "decor", "インテリア雑貨");
        text(room + "dining", "ダイニング");
        text(room + "gameroom", "ゲームルーム");
        text(room + "garage", "ガレージ");
        text(room + "greenhouse", "温室＆ガーデン");
        text(room + "gym", "ジム＆スポーツ");
        text(room + "holiday", "季節のイベント");
        text(room + "kids", "子ども部屋");
        text(room + "kitchen", "キッチン");
        text(room + "laundry", "ランドリールーム");
        text(room + "library", "図書室");
        text(room + "livingroom", "リビング");
        text(room + "metal", "銅＆鉄");
        text(room + "music", "音楽室");
        text(room + "nursery", "ベビールーム＆趣味部屋");
        text(room + "office", "オフィス");
        text(room + "outdoor", "屋外");
        text(room + "pets", "ペットコーナー");
        text(room + "spa", "スパ＆プール");
        text(room + "stone", "石＆コンクリート");
        text(room + "studio", "アトリエ");
        text(room + "theater", "ホームシアター");

        String style = "style.reikos_furniture.";
        text(style + "beach", "ビーチハウス風");
        text(style + "futuristic", "近未来風");
        text(style + "japanese", "和風");
        text(style + "medieval", "中世風");
        text(style + "modern", "モダンスタイル");
        text(style + "royal", "ロイヤルスタイル");
        text(style + "rustic", "素朴なスタイル");
        text(style + "victorian", "ヴィクトリア朝風");

        String sub = "subtitles.reikos_furniture.";
        text(sub + "arcade_blip", "ゲーム機が電子音を鳴らす");
        text(sub + "basket_swish", "シュートが決まる");
        text(sub + "blender", "ミキサーが回る");
        text(sub + "cash_register", "レジが鳴る");
        text(sub + "coffee_brewing", "コーヒーが淹れられる");
        text(sub + "doorbell", "ドアベルが鳴る");
        text(sub + "dryer_running", "乾燥機が回る");
        text(sub + "globe_spin", "地球儀が回る");
        text(sub + "microwave_ding", "電子レンジが鳴る");
        text(sub + "oven_ding", "オーブンのタイマーが鳴る");
        text(sub + "popcorn_popping", "ポップコーンが弾ける");
        text(sub + "pottery_wheel", "ろくろが回る");
        text(sub + "projector", "プロジェクターが作動する");
        text(sub + "punch_thud", "サンドバッグを打つ");
        text(sub + "sewing_machine", "ミシンがカタカタ鳴る");
        text(sub + "sliding_door", "引き戸が滑る");
        text(sub + "steam_hiss", "サウナの蒸気が噴き出す");
        text(sub + "toaster_pop", "トースターが跳ねる");
        text(sub + "toilet_flush", "トイレの水が流れる");
        text(sub + "toolbox_latch", "工具箱の留め金が鳴る");
        text(sub + "treadmill", "ランニングマシンが動く");
        text(sub + "tv_static", "テレビがザーザー鳴る");
        text(sub + "washer_running", "洗濯機が回る");
        text(sub + "workbench_saw", "のこぎりで切る");

        String tooltip = "tooltip.reikos_furniture.";
        text(tooltip + "done_in", "完成まで%s秒");
        text(tooltip + "fish", "魚：%s/%s");
        text(tooltip + "growth", "成長：%s/%s");
        text(tooltip + "lamps", "接続中のランプ：%s");
        text(tooltip + "mail", "届いている郵便：%s");
        text(tooltip + "owner", "持ち主：%s");
        text(tooltip + "painting", "「%s」（作：%s）");
        text(tooltip + "progress", "進行度：%s%%");
        text(adv + "fresh_from_the_oven.title", "焼きたて");
        text(adv + "fresh_from_the_oven.description", "オーブンで何かを焼く");
        text(adv + "spa_day.title", "極楽、極楽");
        text(adv + "spa_day.description", "泡立つジャグジーでくつろぐ");
        text(adv + "happy_camper.title", "キャンプ日和");
        text(adv + "happy_camper.description", "テントで寝る");
        text(adv + "no_pain_no_gain.title", "痛みなくして得るものなし");
        text(adv + "no_pain_no_gain.description", "トレーニング器具でトレーニングをやり遂げる");
        text(adv + "master_plan.title", "計画通り");
        text(adv + "master_plan.description", "部屋の設計図から部屋を建てる");

        painting("big_wave", "大波");
        painting("cat", "猫");
        painting("city_lights", "街の灯り");
        painting("fruit_bowl", "果物鉢");
        painting("lighthouse", "灯台");
        painting("meadow", "草原");
        painting("mountains", "山々");
        painting("night_hills", "夜の丘");
        painting("sailboat", "帆船");
        painting("shapes", "かたち");
        painting("still_life", "静物画");
        painting("sunset", "夕焼け");
        single("control_panel", "コントロールパネル");
        single("lamp_timer", "照明タイマー");
        single("motion_sensor", "人感センサー");
        text("item.reikos_furniture.control_panel.tooltip", "スニークしながらランプ、テレビ、プロジェクター、カーテン、ブラインド、照明スイッチを右クリックで接続（接続数：%s）");
        text("item.reikos_furniture.lamp_timer.tooltip", "スニークしながらランプ、カーテン、ブラインドを右クリックで接続（接続数：%s）");
        text("item.reikos_furniture.motion_sensor.tooltip", "スニークしながらランプを右クリックで接続（接続数：%s）");
        text("message.reikos_furniture.device_linked", "接続しました（%s/%s）");
        text("message.reikos_furniture.device_unlinked", "接続を解除しました（%s/%s）");
        text("message.reikos_furniture.device_full", "すでに%s/%s台の機器を制御しています");
        text("message.reikos_furniture.devices_too_far", "接続した機器のうち%s台は%sブロックより遠いため外されました");
        text("message.reikos_furniture.panel_empty", "このパネルにはまだ何も接続されていません");
        text("message.reikos_furniture.sensor_range", "人感センサーの範囲：%sブロック");
        text("smarthome.reikos_furniture.lights", "照明（%s）");
        text("smarthome.reikos_furniture.screens", "テレビとプロジェクター（%s）");
        text("smarthome.reikos_furniture.coverings", "カーテンとブラインド（%s）");
        text("smarthome.reikos_furniture.on", "オン");
        text("smarthome.reikos_furniture.off", "オフ");
        text("smarthome.reikos_furniture.open", "開く");
        text("smarthome.reikos_furniture.close", "閉じる");
        text("smarthome.reikos_furniture.scenes", "シーン");
        text("smarthome.reikos_furniture.movie_night", "映画の夜");
        text("smarthome.reikos_furniture.good_morning", "おはよう");
        text("smarthome.reikos_furniture.good_night", "おやすみ");
        text("smarthome.reikos_furniture.all_off", "すべてオフ");
        text("smarthome.reikos_furniture.on_at", "点灯時刻：%s");
        text("smarthome.reikos_furniture.off_at", "消灯時刻：%s");
        text("smarthome.reikos_furniture.timer_hint", "接続したカーテンとブラインドは、点灯時に閉まり、消灯時に開きます。");
        text("tooltip.reikos_furniture.devices", "接続した機器：%s");
        text("tooltip.reikos_furniture.timer", "%sから%sまでオン");
        text("tooltip.reikos_furniture.sensor_range", "範囲：%sブロック");
        noun("neon_sign", "ネオンサイン", N);
        noun("doormat", "玄関マット", N);
        noun("shop_sign", "吊り看板", N);
        single("house_number_plate", "番地プレート");
        text("config.reikos_furniture.villagers_use_furniture", "村人が家具を使う");
        noun("swing", "ブランコ", N);
        noun("slide", "すべり台", N);
        noun("trampoline", "トランポリン", N);
        noun("sandbox", "砂場", N);
        noun("seesaw", "シーソー", N);
        noun("picnic_table", "ピクニックテーブル", N);
        noun("garden_gnome", "ガーデンノーム", N);
        single("garden_fountain", "庭の噴水");
        single("bird_bath", "バードバス");
        text("room.reikos_furniture.playground", "遊び場と裏庭");
        text("subtitles.reikos_furniture.slide", "誰かがすべり台をすべる");
        noun("feeding_trough", "飼い葉桶", N);
        noun("saddle_rack", "鞍掛け", N);
        noun("stable_door", "馬房の扉", N);
        noun("nesting_box", "産卵箱", N);
        single("water_trough", "水飲み桶");
        single("straw_bale", "わらの俵");
        single("butter_churn", "バターチャーン");
        single("milk_can", "ミルク缶");
        text("room.reikos_furniture.farm", "農場と馬小屋");
        text("subtitles.reikos_furniture.churn", "バターチャーンが鳴る");
        text("item.reikos_furniture.butter", "バター");
        noun("potion_shelf", "ポーション棚", N);
        noun("specimen_jar", "標本瓶", N);
        single("alembic", "蒸留器");
        single("lab_bench", "実験台");
        single("telescope", "望遠鏡");
        single("star_chart", "星図");
        single("moon_calendar", "月齢カレンダー");
        single("plasma_lamp", "プラズマランプ");
        single("microscope", "顕微鏡");
        text("room.reikos_furniture.lab", "研究室と天文台");
        text("message.reikos_furniture.moon_phase", "今夜の月：%s");
        text("message.reikos_furniture.moon_phase.0", "満月");
        text("message.reikos_furniture.moon_phase.1", "欠けゆく月");
        text("message.reikos_furniture.moon_phase.2", "下弦の月");
        text("message.reikos_furniture.moon_phase.3", "有明の月");
        text("message.reikos_furniture.moon_phase.4", "新月");
        text("message.reikos_furniture.moon_phase.5", "三日月");
        text("message.reikos_furniture.moon_phase.6", "上弦の月");
        text("message.reikos_furniture.moon_phase.7", "十三夜");
        text("advancements.reikos_furniture.smart_home.title", "スマートホーム");
        text("advancements.reikos_furniture.smart_home.description", "コントロールパネルで10個の機器を一度に切り替えるシーンを使う");
        text("advancements.reikos_furniture.bright_lights.title", "まばゆい光");
        text("advancements.reikos_furniture.bright_lights.description", "ネオンサインに文字を書く");
        text("advancements.reikos_furniture.make_yourself_at_home.title", "くつろいでね");
        text("advancements.reikos_furniture.make_yourself_at_home.description", "村人があなたの家具に座るのを見る");
        text("advancements.reikos_furniture.weee.title", "わーい！");
        text("advancements.reikos_furniture.weee.description", "すべり台をすべる");
        text("advancements.reikos_furniture.boing.title", "ボヨーン！");
        text("advancements.reikos_furniture.boing.description", "8ブロックの高さからトランポリンに着地して跳ねる");
        text("advancements.reikos_furniture.farm_fresh.title", "産みたて");
        text("advancements.reikos_furniture.farm_fresh.description", "産卵箱から卵を取る");
        text("advancements.reikos_furniture.feeding_time.title", "ごはんの時間");
        text("advancements.reikos_furniture.feeding_time.description", "飼い葉桶のそばで動物が恋に落ちるのを見る");
        text("advancements.reikos_furniture.stargazer.title", "星を見る人");
        text("advancements.reikos_furniture.stargazer.description", "望遠鏡で夜空を見る");
        text("advancements.reikos_furniture.mad_scientist.title", "マッドサイエンティスト");
        text("advancements.reikos_furniture.mad_scientist.description", "蒸留器でポーションを醸造する");
        noun("elevator", "エレベーター", N);
        text("subtitles.reikos_furniture.elevator", "エレベーターのチャイム");
        text("config.reikos_furniture.pets_use_furniture", "ペットが家具を使う");
        noun("hive_box", "巣箱", N);
        noun("flower_cart", "花のカート", N);
        noun("honey_shelf", "はちみつ棚", N);
        single("honey_extractor", "はちみつ分離機");
        single("candle_maker", "キャンドルメーカー");
        single("candelabra", "燭台");
        single("bee_smoker", "燻煙器");
        text("room.reikos_furniture.apiary", "養蜂場とキャンドル店");
        text("subtitles.reikos_furniture.extractor", "はちみつ分離機が回る");
        noun("school_desk", "学校の机", N);
        noun("teachers_desk", "先生の机", N);
        noun("cubby_shelf", "小物棚", N);
        single("blackboard", "黒板");
        single("whiteboard", "ホワイトボード");
        single("abacus", "そろばん");
        single("school_bell", "学校のベル");
        single("pencil_cup", "ペン立て");
        single("abc_poster", "ABCポスター");
        text("room.reikos_furniture.school", "教室と学校");
        text("subtitles.reikos_furniture.school_bell", "学校のベルが鳴る");
        noun("medical_bed", "医療用ベッド", N);
        noun("privacy_screen", "衝立", N);
        single("first_aid_cabinet", "救急箱");
        single("xray_lightbox", "シャウカステン");
        single("iv_stand", "点滴スタンド");
        single("wheelchair", "車椅子");
        single("eye_chart", "視力検査表");
        single("doctors_scale", "体重計");
        text("room.reikos_furniture.clinic", "診療所");
        noun("ships_wheel", "舵輪", N);
        noun("captains_chair", "船長の椅子", N);
        single("treasure_chest", "宝箱");
        single("porthole", "舷窓");
        single("ship_lantern", "船のランタン");
        single("anchor", "錨");
        single("lifebuoy", "救命浮き輪");
        single("rope_coil", "巻いたロープ");
        single("ship_in_a_bottle", "ボトルシップ");
        single("sea_chart", "海図");
        text("room.reikos_furniture.harbor", "船室と港");
        text("subtitles.reikos_furniture.ships_wheel", "舵輪が回る");
        text("catalog.reikos_furniture.handbook", "使い方");
        text("catalog.reikos_furniture.handbook_hint", "トピックを選ぶと、使い方を読めます。");
        text("catalog.reikos_furniture.handbook_back", "‹ トピック一覧");
        text("catalog.reikos_furniture.handbook.sitting.title", "座席とベッド");
        text("catalog.reikos_furniture.handbook.sitting.text",
                "素手で座席を右クリックすると座り、スニークすると立ち上がります。1つの座席に座れるのは1人までです。ベッド、二段ベッド、テント、寝袋、ハンモックはバニラのベッドと同じように使え、眠って夜を明かしたり、"
                + "スポーン地点を設定したりできます。同じ向きのソファはつながって1つの長いソファになり、同じ木材のテーブルは1つの大きなテーブルになります。");
        text("catalog.reikos_furniture.handbook.placing.title", "家具の設置");
        text("catalog.reikos_furniture.handbook.placing.text",
                "家具を持っていると、半透明のプレビューで置く場所と向きが表示され、置けない場所では赤くなります。設置する前にRを押すと90度回転します（スニークしながらRで逆回転）。壁に付ける家具は壁に合わせた向きに"
                + "なります。ほとんどの家具は水中にも置けます。");
        text("catalog.reikos_furniture.handbook.hammer.title", "家具用ハンマー");
        text("catalog.reikos_furniture.handbook.hammer.text",
                "設置した家具を家具用ハンマーで右クリックすると時計回りに、スニークしながら右クリックすると逆回りに回転します。高さ2ブロックの家具は丸ごと回転します。ベッド、ドア、回転すると収まらなくなる家具はそのま"
                + "まです。");
        text("catalog.reikos_furniture.handbook.dolly.title", "台車");
        text("catalog.reikos_furniture.handbook.dolly.text",
                "収納家具を台車で右クリックすると中身ごと持ち上げ、置きたい場所を右クリックすると降ろせます。家具はこちらを向いて、中身も入ったまま置かれます。金庫と宝箱は持ち主しか運べません。");
        text("catalog.reikos_furniture.handbook.repaint.title", "塗り替えとステイン");
        text("catalog.reikos_furniture.handbook.repaint.text",
                "設置した家具をスニークしながら右クリックすると、別の木材の板材ならその木材で作り直され、染料か羊毛なら布の色が変わり、スタイルの素材ならそのスタイルになります。向きも収納した中身もそのままです。木製家"
                + "具をステインで着色するには、スニークしながら染料で右クリックします。スポンジでステインを落とせます。");
        text("catalog.reikos_furniture.handbook.workbench.title", "家具作業台");
        text("catalog.reikos_furniture.handbook.workbench.text",
                "家具作業台は石切台と同じように使えます。左のスロットに好きな木材の板材を入れ、家具をクリックして取り出します（Shift+クリックで板材が足りる分だけまとめて）。木材だけでできた家具は、すべてその木材"
                + "で作れます。ほかの材料が必要な家具は作業台で作ります。");
        text("catalog.reikos_furniture.handbook.catalog.title", "このカタログ");
        text("catalog.reikos_furniture.handbook.catalog.text",
                "左のセクションを選び、家具をクリックするとレシピが表示されます。その上でスクロールすると、ほかの木材や色に切り替わります。「作成」でインベントリ内の材料から作れます（Shift：作れるだけ）。名前・部"
                + "屋・スタイルで検索したり、お気に入りに星を付けたり、家具を買い物リストに入れて必要な材料をすべて確認したりできます。");
        text("catalog.reikos_furniture.handbook.blueprints.title", "部屋の設計図");
        text("catalog.reikos_furniture.handbook.blueprints.text",
                "部屋の設計図で部屋の対角にある2つの角を右クリックすると、その部屋の家具をコピーします。次にコピーを置きたい場所を右クリックします。まずプレビューが表示され、Rで回転できます。サバイバルではインベント"
                + "リの家具が使われ、足りないものが表示されます。スニークしながら空中を右クリックすると設計図を消去します。");
        text("catalog.reikos_furniture.handbook.light_switches.title", "照明スイッチ");
        text("catalog.reikos_furniture.handbook.light_switches.text",
                "照明スイッチを持ってスニークしながらランプを右クリックして接続し（32ブロック以内で最大32個）、スイッチを壁に取り付けます。スイッチを右クリックすると接続したランプがすべて消え、すべて消えているとき"
                + "は点きます。このModのランプはすべて接続できます。");
        text("catalog.reikos_furniture.handbook.smart_home.title", "スマートホーム");
        text("catalog.reikos_furniture.handbook.smart_home.text",
                "ランプ、テレビ、プロジェクター、カーテン、ブラインド、鎧戸は、照明スイッチと同じ方法でコントロールパネル、照明タイマー、人感センサーに接続できます。コントロールパネルでは1つの画面ですべてを操作でき、"
                + "「映画の夜」や「おやすみ」などのシーンも使えます。タイマーは時刻に合わせて動き、人感センサーは近くに誰かいる間ランプを点けます。");
        text("catalog.reikos_furniture.handbook.signs.title", "看板とボード");
        text("catalog.reikos_furniture.handbook.signs.text",
                "ネオンサイン、玄関マット、番地プレート、吊り看板、黒板、ホワイトボードを右クリックすると文字を書けます。同じ色のネオンサインや同じ種類のボードを壁に横に並べると、つながって1つの長い看板になり、文字が"
                + "列全体に表示されます。ネオンサインは、スニークしながら右クリックするかレッドストーンでオン・オフを切り替えられます。");
        text("catalog.reikos_furniture.handbook.appliances.title", "家電");
        text("catalog.reikos_furniture.handbook.appliances.text",
                "コンロと電子レンジは燻製器のように食べ物を調理します。コーヒーメーカーからキャンドルメーカーまで、食べ物や飲み物を作る家電は、入れたものでレシピがそろうとすぐに動き出します。材料を1つずつ持って右クリ"
                + "ックすれば、完成したものが飛び出してきます。作り方はこのカタログのそれぞれのページに載っています。");
        text("catalog.reikos_furniture.handbook.villagers.title", "村人");
        text("catalog.reikos_furniture.handbook.villagers.text",
                "村人は時間があると、近くの椅子やベンチ、ソファまで歩いて行き、しばらく座ります。集会の時間にはテーブルに、夜にはついているテレビの前に座ります。プレイヤーがその席に座りたいときは立ち上がります。家具職"
                + "人は家具作業台で働き、家具を取引します。");
        text("catalog.reikos_furniture.handbook.pets.title", "ペット");
        text("catalog.reikos_furniture.handbook.pets.text",
                "飼いならしたネコやイヌは、近くのペットベッドや、ソファやベッドの上で昼寝をします（サーバー設定でペットベッドだけにできます）。飼い主が近くにいればそのそばにいて、誰かが座っている席には座りません。けが"
                + "をしたペットは、肉や魚を入れた餌皿から食べて回復します。");
        text("catalog.reikos_furniture.handbook.mail.title", "郵便");
        text("catalog.reikos_furniture.handbook.mail.text",
                "郵便受けは設置した人のものになります。誰でもそこから、持ち主や、郵便受けを持っているほかのプレイヤーにアイテムを9個まで送れます。郵便は相手が留守の間も届いたまま待っていて、相手のどの郵便受けからでも"
                + "確認でき、郵便があると赤い旗が上がります。");
        text("catalog.reikos_furniture.handbook.elevator.title", "エレベーター");
        text("catalog.reikos_furniture.handbook.elevator.text",
                "エレベーターブロックを縦に並べ、それぞれの上に2ブロックの空きを作ります。エレベーターの上でジャンプすると上の次のエレベーターへ、スニークすると下の次のエレベーターへ移動します（最大32ブロック先まで"
                + "）。色が違うエレベーター同士でも使えます。");
        text("catalog.reikos_furniture.handbook.playground.title", "遊び場");
        text("catalog.reikos_furniture.handbook.playground.text",
                "ブランコに座ると、どんどん高く揺れます。すべり台のはしごを登ってすべり面に乗るとすべり降ります（スニークするとその場にとどまります）。トランポリンは跳ねるたびに少しずつ高く跳び、着地してもダメージを受"
                + "けません。スニークすると止まります。シーソーには2人で乗れます。砂場を右クリックすると砂の城ができます。");
        text("catalog.reikos_furniture.handbook.farm.title", "農場と馬小屋");
        text("catalog.reikos_furniture.handbook.farm.text",
                "飼い葉桶に動物の食べ物を入れると、近くのけがをした動物は回復し、近くに相手がいる大人の動物は、エサを与えたときと同じように繁殖します。ニワトリは産卵箱に卵を産みます。スニークしながら馬房の扉を右クリッ"
                + "クすると、上半分だけが開きます。ミルク缶には牛乳入りバケツ4杯分が入ります。");
        text("catalog.reikos_furniture.handbook.lab.title", "研究室と天文台");
        text("catalog.reikos_furniture.handbook.lab.text",
                "蒸留器のしくみは醸造台と同じです。どんなポーションも醸造でき、ホッパーで補充できます。望遠鏡を右クリックするとのぞけます。夜に空の開けた場所なら、月の満ち欠けを教えてくれます。月齢カレンダーは月に合わ"
                + "せて変わります。");
        text("catalog.reikos_furniture.handbook.apiary.title", "養蜂場");
        text("catalog.reikos_furniture.handbook.apiary.text",
                "ミツバチは養蜂箱と同じように巣箱に住みます。巣箱にはハチミツがたまり、ハサミか瓶で取り出せます。はちみつ分離機はハニカム2個とガラス瓶からハチミツ入りの瓶を作り、キャンドルメーカーはハニカムと糸からろ"
                + "うそくを作ります（染料を加えると色付きになります）。");
        text("catalog.reikos_furniture.handbook.classroom.title", "教室");
        text("catalog.reikos_furniture.handbook.classroom.text",
                "黒板やホワイトボードには3行書けます。横に並べたボードは1つの大きなボードになります。学校の机は座席と机を兼ねています。学校のベルはクリックするかレッドストーンのパルスを送ると鳴り、そろばんの玉はクリ"
                + "ックするとスライドします。");
        text("catalog.reikos_furniture.handbook.clinic.title", "診療所");
        text("catalog.reikos_furniture.handbook.clinic.text",
                "けがをしているときに医療用ベッドで体を起こして座ると、治るまで再生能力の効果を受けます。村人は患者のためにベッドを空けておきます。シャウカステンはランプとして使え、衝立と点滴スタンドは高さ2ブロックで"
                + "す。");
        text("catalog.reikos_furniture.handbook.harbor.title", "船室");
        text("catalog.reikos_furniture.handbook.harbor.text",
                "舵輪を右クリックすると回せます。宝箱は金庫と同じで、設置したプレイヤーだけが開けたり壊したりできます。舷窓はクリックすると開き、船のランタンはほかのランプと同じように点けたり消したりできます。");
        text("advancements.reikos_furniture.going_up.title", "上へまいります");
        text("advancements.reikos_furniture.going_up.description", "エレベーターに乗る");
        text("advancements.reikos_furniture.cat_nap.title", "お昼寝");
        text("advancements.reikos_furniture.cat_nap.description", "ペットが家具の上でお昼寝するのを見る");
        text("advancements.reikos_furniture.busy_bee.title", "働き蜂");
        text("advancements.reikos_furniture.busy_bee.description", "いっぱいになった巣箱からハチミツを採る");
        text("advancements.reikos_furniture.teachers_pet.title", "先生のお気に入り");
        text("advancements.reikos_furniture.teachers_pet.description", "黒板かホワイトボードに書く");
        text("advancements.reikos_furniture.doctors_orders.title", "お医者さんの指示");
        text("advancements.reikos_furniture.doctors_orders.description", "医療用ベッドで元気になる");
        text("advancements.reikos_furniture.ahoy.title", "アホイ！");
        text("advancements.reikos_furniture.ahoy.description", "舵輪を回す");
    }

    private void painting(String id, String title) {
        text("painting.reikos_furniture." + id + ".title", title);
        text("painting.reikos_furniture." + id + ".author", "Reiko's Furniture");
    }

    @Override
    public String locale() {
        return "ja_jp";
    }

    @Override
    public String oakWord() {
        return "オーク";
    }

    @Override
    protected String[] woods() {
        return WOODS;
    }

    @Override
    protected String[] colors() {
        return COLORS;
    }

    @Override
    protected Map<Style, String> styles() {
        return STYLES;
    }
}
