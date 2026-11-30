package com.reiko45.furniture.core.catalog;

import com.reiko45.furniture.ReikosFurniture;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.world.item.Item;
import com.reiko45.furniture.core.item.FurnitureBlockItem;
import com.reiko45.furniture.core.registry.ModRecipes;
import com.reiko45.furniture.core.workbench.CarpentryRecipe;
import com.reiko45.furniture.kitchen.appliance.ApplianceRecipe;
import java.util.ArrayList;
import java.util.List;
import com.reiko45.furniture.core.network.ModNetwork;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.PacketDistributor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;

/**
 * The furniture catalog. Sections on the left: search results, favorites, the shopping list, then rooms,
 * styles and extras; the pieces of the chosen section in the middle, cycling through their woods and
 * colors; the chosen piece's recipe on the right (or, for the shopping list, the materials it needs).
 * Scroll the lists with the mouse wheel; scroll over the recipe to step through a piece's variants.
 */
public class CatalogScreen extends Screen {
    private static final int WIDTH = 340;
    private static final int HEIGHT = 204;
    private static final int LIST_W = 100;
    private static final int ROW_H = 11;
    private static final int COLS = 7;
    private static final int SLOT = 18;
    private static final int GRID_ROWS = 9;

    private static final int PAPER = 0xFFF3E9D2;
    private static final int PAPER_DARK = 0xFFE4D5B4;
    private static final int COVER = 0xFF6B4226;
    private static final int INK = 0xFF3B2A1A;
    private static final int INK_LIGHT = 0xFF7A6248;
    private static final int HIGHLIGHT = 0xFFD9C08F;

    private static final int GOOD = 0xFF2E7D32;
    private static final int BAD = 0xFFB3261E;

    private final List<CatalogEntries.Section> base = CatalogEntries.sections();
    /** What the section list shows: [search results], favorites, shopping list, then {@link #base}. */
    private List<CatalogEntries.Section> sections = List.of();
    @Nullable
    private Map<Item, CatalogEntries.Entry> entryByItem;
    @Nullable
    private List<Map.Entry<CatalogEntries.Entry, String>> searchText;
    private String query = "";
    private List<CatalogEntries.Entry> searchResults = List.of();
    @Nullable
    private CatalogLists materialsFor;
    private List<CatalogShopping.Material> materials = List.of();
    private EditBox search;
    /** A tooltip to draw on top of everything this frame. */
    @Nullable
    private List<Component> tooltip;
    private Button favoriteButton;
    private Button listButton;
    private Button clearButton;
    private Button blueprintButton;
    private Button craftListButton;
    private int section;
    private int listScroll;
    private int gridScroll;
    @Nullable
    private CatalogEntries.Entry selected;
    private int variant;
    private Button craftButton;
    @Nullable
    private ResourceLocation craftTarget;
    /** The open "How it works" page, or -1 for the list of pages. */
    private int topic = -1;
    private int textScroll;

    public CatalogScreen() {
        super(Component.translatable("item.reikos_furniture.furniture_catalog"));
    }

    private int left() {
        return (width - WIDTH) / 2;
    }

    private int top() {
        return (height - HEIGHT) / 2;
    }

    private int listRows() {
        return (HEIGHT - 28) / ROW_H;
    }

    private int gridX() {
        return left() + LIST_W + 12;
    }

    private int detailX() {
        return gridX() + COLS * SLOT + 8;
    }

    private static int cycle(int size) {
        return size == 0 ? 0 : (int) ((System.currentTimeMillis() / 1000) % size);
    }

    @Override
    protected void init() {
        super.init();
        int w = detailWidth();
        craftButton = addRenderableWidget(Button.builder(Component.translatable("catalog.reikos_furniture.craft"), button -> craft())
                .bounds(detailX(), top() + HEIGHT - 24, w, 18).build());
        craftButton.visible = false;
        favoriteButton = addRenderableWidget(Button.builder(Component.literal("☆"), button -> toggleFavorite())
                .bounds(detailX(), top() + HEIGHT - 44, 20, 18).build());
        listButton = addRenderableWidget(Button.builder(Component.empty(), button -> changeList())
                .bounds(detailX() + 22, top() + HEIGHT - 44, w - 22, 18).build());
        clearButton = addRenderableWidget(Button.builder(Component.translatable("catalog.reikos_furniture.clear_list"),
                button -> edit(CatalogShopping.Action.CLEAR, ReikosFurniture.id("none"), 0))
                .bounds(detailX(), top() + HEIGHT - 44, w, 18).build());
        blueprintButton = addRenderableWidget(Button.builder(Component.translatable("catalog.reikos_furniture.add_blueprint"),
                button -> edit(CatalogShopping.Action.ADD_BLUEPRINT, ReikosFurniture.id("none"), 0))
                .bounds(detailX(), top() + HEIGHT - 64, w, 18).build());
        craftListButton = addRenderableWidget(Button.builder(Component.translatable("catalog.reikos_furniture.craft_list"),
                button -> edit(CatalogShopping.Action.CRAFT, ReikosFurniture.id("none"), 0))
                .bounds(detailX(), top() + HEIGHT - 24, w, 18).build());
        String text = search == null ? "" : search.getValue();
        search = addRenderableWidget(new EditBox(font, left() + 6, top() + 4, LIST_W - 8, 12, Component.translatable("catalog.reikos_furniture.search")));
        search.setHint(Component.translatable("catalog.reikos_furniture.search"));
        search.setValue(text);
        search.setResponder(this::search);
        refreshSections();
    }

    /** Crafting and the lists are done by the server, so a single-player game must keep running to show them. */
    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private int detailWidth() {
        return left() + WIDTH - 6 - detailX();
    }

    // ---- Sections: search, favorites, shopping list ----------------------------------------------

    private ItemStack catalog() {
        return minecraft == null || minecraft.player == null ? ItemStack.EMPTY : CatalogShopping.heldCatalog(minecraft.player);
    }

    private CatalogLists lists() {
        return CatalogShopping.lists(catalog());
    }

    private int favoritesIndex() {
        return query.isEmpty() ? 0 : 1;
    }

    private int listIndex() {
        return favoritesIndex() + 1;
    }

    private boolean inList() {
        return section == listIndex();
    }

    private int handbookIndex() {
        return listIndex() + 1;
    }

    private boolean inHandbook() {
        return section == handbookIndex();
    }

    /** Every piece by any of its items (woods and colors). */
    private Map<Item, CatalogEntries.Entry> entryByItem() {
        if (entryByItem == null) {
            entryByItem = new HashMap<>();
            for (CatalogEntries.Section part : base) {
                for (CatalogEntries.Entry entry : part.entries()) {
                    entry.variants().forEach(stack -> entryByItem.putIfAbsent(stack.getItem(), entry));
                }
            }
        }
        return entryByItem;
    }

    private void refreshSections() {
        CatalogLists lists = lists();
        List<CatalogEntries.Section> out = new ArrayList<>();
        if (!query.isEmpty()) {
            out.add(new CatalogEntries.Section(Component.translatable("catalog.reikos_furniture.search_results", query), searchResults));
        }
        List<CatalogEntries.Entry> favorites = new ArrayList<>();
        for (ResourceLocation id : lists.favorites()) {
            CatalogEntries.Entry entry = entryByItem().get(BuiltInRegistries.ITEM.get(id));
            if (entry != null) {
                favorites.add(entry);
            }
        }
        out.add(new CatalogEntries.Section(Component.translatable("catalog.reikos_furniture.favorites"), favorites));
        List<CatalogEntries.Entry> wanted = new ArrayList<>();
        for (CatalogLists.Wanted entry : lists.wanted()) {
            wanted.add(new CatalogEntries.Entry(List.of(new ItemStack(BuiltInRegistries.ITEM.get(entry.item()), entry.count()))));
        }
        out.add(new CatalogEntries.Section(Component.translatable("catalog.reikos_furniture.shopping_list"), wanted));
        out.add(new CatalogEntries.Section(Component.translatable(CatalogHandbook.SECTION_KEY), List.of()));
        out.addAll(base);
        sections = out;
        section = Mth.clamp(section, 0, sections.size() - 1);
        if (!lists.equals(materialsFor) && minecraft != null && minecraft.level != null) {
            materialsFor = lists;
            materials = CatalogShopping.materials(minecraft.level.getRecipeManager(), minecraft.level.registryAccess(), lists.wanted());
        }
    }

    /** Called as the search text changes: lists the pieces whose name, room or style matches. */
    private void search(String text) {
        boolean searching = !query.isEmpty();
        query = text.trim().toLowerCase(Locale.ROOT);
        if (searchText == null) {
            searchText = new ArrayList<>();
            for (CatalogEntries.Section part : base) {
                String title = part.title().getString().toLowerCase(Locale.ROOT);
                for (CatalogEntries.Entry entry : part.entries()) {
                    StringBuilder words = new StringBuilder(title);
                    entry.variants().forEach(stack -> words.append('\n').append(stack.getHoverName().getString().toLowerCase(Locale.ROOT)));
                    searchText.add(Map.entry(entry, words.toString()));
                }
            }
        }
        Set<CatalogEntries.Entry> found = new LinkedHashSet<>();
        if (!query.isEmpty()) {
            for (Map.Entry<CatalogEntries.Entry, String> candidate : searchText) {
                if (candidate.getValue().contains(query)) {
                    found.add(candidate.getKey());
                }
            }
        }
        searchResults = List.copyOf(found);
        if (!searching && !query.isEmpty()) {
            section = 0;
            listScroll = 0;
        } else if (searching && query.isEmpty()) {
            section = Math.max(0, section - 1);
        }
        gridScroll = 0;
        refreshSections();
    }

    /** Whether two entries are the same piece (shopping list entries are made anew each time). */
    private static boolean same(@Nullable CatalogEntries.Entry a, @Nullable CatalogEntries.Entry b) {
        return a == b || a != null && b != null && a.variants().size() == 1 && b.variants().size() == 1
                && a.first().getItem() == b.first().getItem();
    }

    private ItemStack shown() {
        return selected == null ? ItemStack.EMPTY : selected.variants().get(variant % selected.variants().size());
    }

    /** Changes the lists here at once, and on the server. */
    private void edit(CatalogShopping.Action action, ResourceLocation item, int amount) {
        if (minecraft != null && minecraft.player != null && !catalog().isEmpty()) {
            CatalogShopping.edit(minecraft.player, action, item, amount);
            PacketDistributor.sendToServer(new ModNetwork.CatalogListEdit(action, item, amount));
            refreshSections();
        }
    }

    private void toggleFavorite() {
        if (selected != null) {
            edit(CatalogShopping.Action.FAVORITE, BuiltInRegistries.ITEM.getKey(selected.first().getItem()), 0);
        }
    }

    private void changeList() {
        if (selected != null) {
            ResourceLocation id = BuiltInRegistries.ITEM.getKey(shown().getItem());
            if (inList()) {
                edit(CatalogShopping.Action.ADD, id, hasShiftDown() ? -CatalogLists.MAX_COUNT : -1);
                if (lists().count(id) == 0) {
                    selected = null;
                }
            } else {
                edit(CatalogShopping.Action.ADD, id, hasShiftDown() ? 4 : 1);
            }
        }
    }

    /** Which buttons show: the piece's (favorite, list, craft) or the shopping list's (clear, blueprint, craft all). */
    private void updateButtons() {
        boolean summary = inList() && selected == null;
        boolean hasCatalog = !catalog().isEmpty();
        favoriteButton.visible = selected != null && hasCatalog;
        listButton.visible = selected != null && hasCatalog;
        if (selected != null) {
            boolean favorite = lists().isFavorite(BuiltInRegistries.ITEM.getKey(selected.first().getItem()));
            favoriteButton.setMessage(Component.literal(favorite ? "★" : "☆"));
            favoriteButton.setTooltip(Tooltip.create(Component.translatable(favorite
                    ? "catalog.reikos_furniture.favorite_remove" : "catalog.reikos_furniture.favorite_add")));
            listButton.setMessage(Component.translatable(inList() ? "catalog.reikos_furniture.list_remove" : "catalog.reikos_furniture.list_add"));
            listButton.setTooltip(Tooltip.create(Component.translatable(inList()
                    ? "catalog.reikos_furniture.list_remove_tip" : "catalog.reikos_furniture.list_add_tip")));
        }
        clearButton.visible = summary && hasCatalog;
        clearButton.active = !lists().wanted().isEmpty();
        blueprintButton.visible = summary && hasCatalog && minecraft != null && minecraft.player != null
                && CatalogShopping.heldBlueprint(minecraft.player) != null;
        craftListButton.visible = summary && hasCatalog;
        craftListButton.active = !lists().wanted().isEmpty();
    }

    /** The book itself is drawn as the background, so the craft button shows on top of it. */
    @Override
    public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.renderBackground(g, mouseX, mouseY, partialTick);
        int x = left();
        int y = top();
        g.fill(x - 4, y - 4, x + WIDTH + 4, y + HEIGHT + 4, COVER);
        g.fill(x, y, x + WIDTH, y + HEIGHT, PAPER);
        g.fill(x + LIST_W + 6, y + 18, x + LIST_W + 7, y + HEIGHT - 6, PAPER_DARK);
        if (!inHandbook() || topic < 0) {
            g.fill(detailX() - 4, y + 18, detailX() - 3, y + HEIGHT - 6, PAPER_DARK);
        }
        g.drawString(font, title, x + (WIDTH - font.width(title)) / 2, y + 6, INK, false);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        refreshSections();
        updateButtons();
        updateCraftButton();
        super.render(g, mouseX, mouseY, partialTick);
        renderSections(g, mouseX, mouseY);
        tooltip = null;
        if (inHandbook()) {
            renderHandbook(g, mouseX, mouseY);
            return;
        }
        ItemStack hoveredItem = renderGrid(g, mouseX, mouseY);
        ItemStack hoveredRecipe = inList() && selected == null ? renderMaterials(g, mouseX, mouseY) : renderDetail(g, mouseX, mouseY);
        if (hoveredItem != null) {
            g.renderTooltip(font, hoveredItem, mouseX, mouseY);
        } else if (hoveredRecipe != null) {
            g.renderTooltip(font, hoveredRecipe, mouseX, mouseY);
        } else if (tooltip != null) {
            g.renderComponentTooltip(font, tooltip, mouseX, mouseY);
        } else if (craftButton.visible && !craftButton.active && craftButton.isHovered()) {
            g.renderTooltip(font, Component.translatable("catalog.reikos_furniture.missing"), mouseX, mouseY);
        }
    }

    /**
     * The craft button uses the crafting recipe of the chosen piece, or its furniture workbench recipe,
     * whichever the player has the materials for. Shift crafts as many as possible (up to a stack).
     */
    private void updateCraftButton() {
        craftTarget = null;
        craftButton.visible = false;
        if (selected == null || minecraft == null || minecraft.player == null || minecraft.level == null) {
            return;
        }
        ItemStack stack = selected.variants().get(variant % selected.variants().size());
        List<RecipeHolder<?>> candidates = new ArrayList<>();
        RecipeHolder<?> crafting = craftingHolder(stack);
        if (crafting != null) {
            candidates.add(crafting);
        }
        for (RecipeHolder<CarpentryRecipe> holder : minecraft.level.getRecipeManager().getAllRecipesFor(ModRecipes.CARPENTRY.get())) {
            if (holder.value().result().is(stack.getItem())) {
                candidates.add(holder);
            }
        }
        if (candidates.isEmpty()) {
            return;
        }
        RecipeHolder<?> usable = candidates.stream().filter(holder -> CatalogCrafting.canCraft(minecraft.player, holder.value()))
                .findFirst().orElse(null);
        craftTarget = usable != null ? usable.id() : candidates.get(0).id();
        craftButton.visible = true;
        craftButton.active = usable != null;
        craftButton.setMessage(Component.translatable(hasShiftDown() ? "catalog.reikos_furniture.craft_all" : "catalog.reikos_furniture.craft"));
    }

    private void craft() {
        if (craftTarget != null) {
            PacketDistributor.sendToServer(new ModNetwork.CatalogCraft(craftTarget, hasShiftDown()));
        }
    }

    /** The section list; long names are shortened to fit. */
    private void renderSections(GuiGraphics g, int mouseX, int mouseY) {
        int x = left() + 6;
        int y = top() + 20;
        int rows = Math.min(listRows(), sections.size() - listScroll);
        for (int i = 0; i < rows; i++) {
            int index = listScroll + i;
            int rowY = y + i * ROW_H;
            boolean over = mouseX >= x && mouseX < x + LIST_W && mouseY >= rowY && mouseY < rowY + ROW_H;
            if (index == section) {
                g.fill(x - 2, rowY - 1, x + LIST_W - 2, rowY + ROW_H - 1, HIGHLIGHT);
            } else if (over) {
                g.fill(x - 2, rowY - 1, x + LIST_W - 2, rowY + ROW_H - 1, PAPER_DARK);
            }
            String name = sections.get(index).title().getString();
            if (font.width(name) > LIST_W - 6) {
                name = font.plainSubstrByWidth(name, LIST_W - 6 - font.width("..")) + "..";
            }
            g.drawString(font, name, x, rowY + 1, index == section ? INK : INK_LIGHT, false);
        }
        if (listScroll > 0) {
            g.drawString(font, "^", x + LIST_W - 10, y - 9, INK_LIGHT, false);
        }
        if (listScroll + listRows() < sections.size()) {
            g.drawString(font, "v", x + LIST_W - 10, y + listRows() * ROW_H, INK_LIGHT, false);
        }
    }

    /** The pieces of the chosen section; returns the item under the mouse, if any. */
    @Nullable
    private ItemStack renderGrid(GuiGraphics g, int mouseX, int mouseY) {
        List<CatalogEntries.Entry> entries = sections.get(section).entries();
        int x = gridX();
        int y = top() + 20;
        ItemStack hovered = null;
        if (entries.isEmpty()) {
            String hint = !query.isEmpty() && section == 0 ? "catalog.reikos_furniture.no_results"
                    : section == favoritesIndex() ? "catalog.reikos_furniture.no_favorites"
                    : inList() ? "catalog.reikos_furniture.list_empty" : null;
            if (hint != null) {
                lines(g, Component.translatable(hint), x, y + 2, COLS * SLOT - 2, INK_LIGHT);
            }
        }
        for (int i = 0; i < GRID_ROWS * COLS; i++) {
            int index = gridScroll * COLS + i;
            if (index >= entries.size()) {
                break;
            }
            CatalogEntries.Entry entry = entries.get(index);
            int sx = x + (i % COLS) * SLOT;
            int sy = y + (i / COLS) * SLOT;
            boolean over = mouseX >= sx && mouseX < sx + SLOT && mouseY >= sy && mouseY < sy + SLOT;
            g.fill(sx, sy, sx + SLOT - 1, sy + SLOT - 1, same(entry, selected) ? HIGHLIGHT : over ? PAPER_DARK : 0xFFEADFC4);
            ItemStack stack = entry.variants().get(cycle(entry.variants().size()));
            g.renderItem(stack, sx + 1, sy + 1);
            if (inList()) {
                g.renderItemDecorations(font, stack, sx + 1, sy + 1);
            }
            if (over) {
                hovered = stack;
            }
        }
        int pages = Mth.positiveCeilDiv(entries.size(), COLS) - GRID_ROWS;
        if (pages > 0) {
            String scroll = (gridScroll + 1) + "/" + (pages + 1);
            g.drawString(font, scroll, x + COLS * SLOT - font.width(scroll), top() + HEIGHT - 11, INK_LIGHT, false);
        }
        g.drawString(font, Component.translatable("catalog.reikos_furniture.pieces", entries.size()), x, top() + HEIGHT - 11,
                INK_LIGHT, false);
        return hovered;
    }

    /** The chosen piece: its name, recipe and workbench cost; returns the ingredient under the mouse. */
    @Nullable
    private ItemStack renderDetail(GuiGraphics g, int mouseX, int mouseY) {
        int x = detailX();
        int y = top() + 20;
        int w = left() + WIDTH - 6 - x;
        if (selected == null) {
            lines(g, Component.translatable("catalog.reikos_furniture.hint"), x, y, w, INK_LIGHT);
            return null;
        }
        ItemStack stack = selected.variants().get(variant % selected.variants().size());
        g.renderItem(stack, x, y);
        for (FormattedCharSequence line : font.split(stack.getHoverName(), w - 20)) {
            g.drawString(font, line, x + 20, y + 1, INK, false);
            y += 10;
        }
        y = Math.max(y + 2, top() + 40);
        if (stack.getItem() instanceof FurnitureBlockItem furniture && furniture.room() != null) {
            y = lines(g, Component.translatable(furniture.room().translationKey()), x, y, w, INK_LIGHT);
            if (furniture.style() != null) {
                y = lines(g, Component.translatable(furniture.style().translationKey()), x, y, w, 0xFF9A6A00);
            }
        }
        if (selected.variants().size() > 1) {
            y = lines(g, Component.translatable("catalog.reikos_furniture.variants", variant % selected.variants().size() + 1,
                    selected.variants().size()), x, y, w, INK_LIGHT);
        }
        y += 4;
        ItemStack hovered = null;
        Recipe recipe = recipeFor(stack);
        if (recipe != null) {
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    int sx = x + col * SLOT;
                    int sy = y + row * SLOT;
                    g.fill(sx, sy, sx + SLOT - 1, sy + SLOT - 1, 0xFFEADFC4);
                    Ingredient ingredient = recipe.grid().get(row * 3 + col);
                    ItemStack[] options = ingredient.getItems();
                    if (options.length > 0) {
                        ItemStack shown = options[cycle(options.length)];
                        g.renderItem(shown, sx + 1, sy + 1);
                        if (mouseX >= sx && mouseX < sx + SLOT && mouseY >= sy && mouseY < sy + SLOT) {
                            hovered = shown;
                        }
                    }
                }
            }
            g.drawString(font, "→", x + 3 * SLOT + 3, y + SLOT + 5, INK, false);
            g.renderItem(recipe.result(), x + 3 * SLOT + 12, y + SLOT + 1);
            g.renderItemDecorations(font, recipe.result(), x + 3 * SLOT + 12, y + SLOT + 1);
            y += 3 * SLOT + 3;
            if (recipe.note() != null) {
                y = lines(g, recipe.note(), x, y, w, INK_LIGHT);
            }
        } else {
            y = lines(g, Component.translatable("catalog.reikos_furniture.no_recipe"), x, y, w, INK_LIGHT) + 2;
        }
        Integer cost = carpentryCost(stack);
        if (cost != null) {
            lines(g, Component.translatable("catalog.reikos_furniture.workbench", cost), x, y, w, INK);
        }
        return hovered;
    }

    // ---- How it works ------------------------------------------------------------------------------

    private int handbookRows() {
        return GRID_ROWS;
    }

    private int handbookWidth() {
        return left() + WIDTH - 6 - gridX();
    }

    /** The y of the first line of a page's text, below the back link and the title. */
    private int pageTextTop() {
        return top() + 20 + 30;
    }

    private int pageTextLines() {
        return (top() + HEIGHT - 8 - pageTextTop()) / 10;
    }

    /**
     * The "How it works" section: the list of pages in the middle with a hint on the right, or one page,
     * whose text runs across both the middle and the right (the right alone is too narrow to read).
     */
    private void renderHandbook(GuiGraphics g, int mouseX, int mouseY) {
        int x = gridX();
        int y = top() + 20;
        List<CatalogHandbook.Topic> topics = CatalogHandbook.TOPICS;
        if (topic < 0) {
            int rowW = COLS * SLOT;
            for (int i = 0; i < handbookRows() && gridScroll + i < topics.size(); i++) {
                CatalogHandbook.Topic page = topics.get(gridScroll + i);
                int rowY = y + i * SLOT;
                if (mouseX >= x && mouseX < x + rowW && mouseY >= rowY && mouseY < rowY + SLOT) {
                    g.fill(x, rowY, x + rowW - 1, rowY + SLOT - 1, PAPER_DARK);
                }
                g.renderItem(page.iconStack(), x + 1, rowY + 1);
                String name = Component.translatable(page.titleKey()).getString();
                if (font.width(name) > rowW - 22) {
                    name = font.plainSubstrByWidth(name, rowW - 22 - font.width("..")) + "..";
                }
                g.drawString(font, name, x + 20, rowY + 5, INK, false);
            }
            int pages = topics.size() - handbookRows();
            if (pages > 0) {
                String scroll = (gridScroll + 1) + "/" + (pages + 1);
                g.drawString(font, scroll, x + COLS * SLOT - font.width(scroll), top() + HEIGHT - 11, INK_LIGHT, false);
            }
            lines(g, Component.translatable(CatalogHandbook.HINT_KEY), detailX(), y, detailWidth(), INK_LIGHT);
            return;
        }
        CatalogHandbook.Topic page = topics.get(topic);
        int w = handbookWidth();
        Component back = Component.translatable(CatalogHandbook.BACK_KEY);
        boolean overBack = mouseX >= x && mouseX < x + font.width(back) && mouseY >= y && mouseY < y + 9;
        g.drawString(font, back, x, y, overBack ? INK : INK_LIGHT, false);
        g.renderItem(page.iconStack(), x, y + 11);
        g.drawString(font, Component.translatable(page.titleKey()).withStyle(ChatFormatting.BOLD), x + 20, y + 15, INK, false);
        List<FormattedCharSequence> text = font.split(Component.translatable(page.textKey()), w);
        int shown = pageTextLines();
        textScroll = Mth.clamp(textScroll, 0, Math.max(0, text.size() - shown));
        int lineY = pageTextTop();
        for (int i = textScroll; i < text.size() && i < textScroll + shown; i++) {
            g.drawString(font, text.get(i), x, lineY, INK, false);
            lineY += 10;
        }
        if (textScroll > 0) {
            g.drawString(font, "^", x + w - 6, pageTextTop() - 10, INK_LIGHT, false);
        }
        if (textScroll + shown < text.size()) {
            g.drawString(font, "v", x + w - 6, top() + HEIGHT - 11, INK_LIGHT, false);
        }
    }

    /** For the shopping list: everything it needs, with how much of each the player has. */
    @Nullable
    private ItemStack renderMaterials(GuiGraphics g, int mouseX, int mouseY) {
        int x = detailX();
        int y = lines(g, Component.translatable("catalog.reikos_furniture.materials"), x, top() + 20, detailWidth(), INK) + 2;
        if (minecraft == null || minecraft.player == null) {
            return null;
        }
        // Three to a row: each material with how many are needed, green when the inventory has enough.
        int columns = 3;
        int rows = (top() + HEIGHT - 68 - y) / SLOT;
        for (int i = 0; i < materials.size() && i < rows * columns; i++) {
            int sx = x + (i % columns) * 29;
            int sy = y + (i / columns) * SLOT;
            if (i == rows * columns - 1 && materials.size() > rows * columns) {
                g.drawString(font, Component.translatable("catalog.reikos_furniture.more_materials", materials.size() - i),
                        sx, sy + 5, INK_LIGHT, false);
                break;
            }
            CatalogShopping.Material material = materials.get(i);
            ItemStack[] options = material.ingredient().getItems();
            ItemStack icon = options.length > 0 ? options[cycle(options.length)] : material.icon();
            g.renderItem(icon, sx, sy);
            int have = material.have(minecraft.player.getInventory());
            g.drawString(font, String.valueOf(material.need()), sx + 17, sy + 5, have >= material.need() ? GOOD : BAD, false);
            if (mouseX >= sx && mouseX < sx + 28 && mouseY >= sy && mouseY < sy + 16) {
                tooltip = List.of(icon.getHoverName(), Component.translatable("catalog.reikos_furniture.have", have, material.need())
                        .withStyle(have >= material.need() ? ChatFormatting.GREEN : ChatFormatting.RED));
            }
        }
        return null;
    }

    /** Draws text wrapped to {@code width}; returns the y below it. */
    private int lines(GuiGraphics g, Component text, int x, int y, int width, int color) {
        for (FormattedCharSequence line : font.split(text, width)) {
            g.drawString(font, line, x, y, color, false);
            y += 10;
        }
        return y;
    }

    /** A recipe laid out on a 3x3 grid, with an optional note (where it is made). */
    private record Recipe(List<Ingredient> grid, ItemStack result, @Nullable Component note) {
    }

    /** The crafting table recipe that makes the item, if any. */
    @Nullable
    private RecipeHolder<CraftingRecipe> craftingHolder(ItemStack stack) {
        if (minecraft == null || minecraft.level == null) {
            return null;
        }
        RegistryAccess access = minecraft.level.registryAccess();
        for (RecipeHolder<CraftingRecipe> holder : minecraft.level.getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING)) {
            if (!holder.value().isSpecial() && holder.value().getResultItem(access).is(stack.getItem())) {
                return holder;
            }
        }
        return null;
    }

    @Nullable
    private Recipe recipeFor(ItemStack stack) {
        if (minecraft == null || minecraft.level == null) {
            return null;
        }
        RecipeManager recipes = minecraft.level.getRecipeManager();
        RegistryAccess access = minecraft.level.registryAccess();
        RecipeHolder<CraftingRecipe> holder = craftingHolder(stack);
        if (holder != null) {
            CraftingRecipe recipe = holder.value();
            List<Ingredient> grid = emptyGrid();
            NonNullList<Ingredient> ingredients = recipe.getIngredients();
            if (recipe instanceof ShapedRecipe shaped) {
                for (int row = 0; row < shaped.getHeight(); row++) {
                    for (int col = 0; col < shaped.getWidth(); col++) {
                        grid.set(row * 3 + col, ingredients.get(row * shaped.getWidth() + col));
                    }
                }
            } else {
                for (int i = 0; i < Math.min(9, ingredients.size()); i++) {
                    grid.set(i, ingredients.get(i));
                }
            }
            return new Recipe(grid, recipe.getResultItem(access), null);
        }
        for (RecipeHolder<ApplianceRecipe> applianceRecipe : recipes.getAllRecipesFor(ModRecipes.APPLIANCE.get())) {
            ApplianceRecipe recipe = applianceRecipe.value();
            if (recipe.result().is(stack.getItem())) {
                List<Ingredient> grid = emptyGrid();
                for (int i = 0; i < Math.min(9, recipe.ingredients().size()); i++) {
                    grid.set(i, recipe.ingredients().get(i));
                }
                Block appliance = BuiltInRegistries.BLOCK.get(ReikosFurniture.id(recipe.appliance()));
                Component where = appliance == Blocks.AIR ? Component.literal(recipe.appliance()) : appliance.getName();
                return new Recipe(grid, recipe.result(), Component.translatable("catalog.reikos_furniture.made_in", where));
            }
        }
        return null;
    }

    private static List<Ingredient> emptyGrid() {
        List<Ingredient> grid = new ArrayList<>(9);
        for (int i = 0; i < 9; i++) {
            grid.add(Ingredient.EMPTY);
        }
        return grid;
    }

    @Nullable
    private Integer carpentryCost(ItemStack stack) {
        if (minecraft == null || minecraft.level == null) {
            return null;
        }
        for (RecipeHolder<CarpentryRecipe> holder : minecraft.level.getRecipeManager().getAllRecipesFor(ModRecipes.CARPENTRY.get())) {
            if (holder.value().result().is(stack.getItem())) {
                return holder.value().count();
            }
        }
        return null;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int x = left() + 6;
        int y = top() + 20;
        if (mouseX >= x && mouseX < x + LIST_W && mouseY >= y && mouseY < y + listRows() * ROW_H) {
            int index = listScroll + (int) ((mouseY - y) / ROW_H);
            if (index < sections.size()) {
                section = index;
                gridScroll = 0;
                topic = -1;
                if (inList() || inHandbook()) {
                    selected = null; // show what the list needs, or the pages
                }
                search.setFocused(false);
                return true;
            }
        }
        int gx = gridX();
        if (inHandbook()) {
            if (topic < 0 && mouseX >= gx && mouseX < gx + COLS * SLOT && mouseY >= y && mouseY < y + handbookRows() * SLOT) {
                int index = gridScroll + (int) ((mouseY - y) / SLOT);
                if (index < CatalogHandbook.TOPICS.size()) {
                    topic = index;
                    textScroll = 0;
                    search.setFocused(false);
                    return true;
                }
            } else if (topic >= 0 && mouseX >= gx && mouseX < gx + font.width(Component.translatable(CatalogHandbook.BACK_KEY))
                    && mouseY >= y && mouseY < y + 9) {
                topic = -1;
                return true;
            }
            return super.mouseClicked(mouseX, mouseY, button);
        }
        if (mouseX >= gx && mouseX < gx + COLS * SLOT && mouseY >= y && mouseY < y + GRID_ROWS * SLOT) {
            int index = gridScroll * COLS + (int) ((mouseY - y) / SLOT) * COLS + (int) ((mouseX - gx) / SLOT);
            List<CatalogEntries.Entry> entries = sections.get(section).entries();
            if (index < entries.size()) {
                selected = entries.get(index);
                variant = cycle(selected.variants().size());
                search.setFocused(false);
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        int step = scrollY > 0 ? -1 : scrollY < 0 ? 1 : 0;
        if (mouseX < gridX() - 4) {
            listScroll = Mth.clamp(listScroll + step, 0, Math.max(0, sections.size() - listRows()));
        } else if (inHandbook()) {
            if (topic < 0) {
                gridScroll = Mth.clamp(gridScroll + step, 0, Math.max(0, CatalogHandbook.TOPICS.size() - handbookRows()));
            } else {
                textScroll = Math.max(0, textScroll + step); // clamped when drawn
            }
        } else if (mouseX < detailX() - 4) {
            int rows = Mth.positiveCeilDiv(sections.get(section).entries().size(), COLS);
            gridScroll = Mth.clamp(gridScroll + step, 0, Math.max(0, rows - GRID_ROWS));
        } else if (selected != null) {
            variant = Math.floorMod(variant + step, selected.variants().size());
        }
        return true;
    }
}
