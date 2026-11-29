package com.reiko45.furniture.core.catalog;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * What a furniture catalog remembers: the pieces marked as favorites (by item), and a shopping list of
 * pieces to make, with how many of each. Kept on the catalog item, so the lists go wherever the book goes.
 */
public record CatalogLists(List<ResourceLocation> favorites, List<Wanted> wanted) {
    public static final int MAX_FAVORITES = 512;
    public static final int MAX_WANTED = 256;
    public static final int MAX_COUNT = 999;
    public static final CatalogLists EMPTY = new CatalogLists(List.of(), List.of());

    /** A piece on the shopping list. */
    public record Wanted(ResourceLocation item, int count) {
        public static final Codec<Wanted> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                ResourceLocation.CODEC.fieldOf("item").forGetter(Wanted::item),
                Codec.intRange(1, MAX_COUNT).fieldOf("count").forGetter(Wanted::count)).apply(instance, Wanted::new));
        public static final StreamCodec<ByteBuf, Wanted> STREAM_CODEC = StreamCodec.composite(
                ResourceLocation.STREAM_CODEC, Wanted::item, ByteBufCodecs.VAR_INT, Wanted::count, Wanted::new);
    }

    public static final Codec<CatalogLists> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ResourceLocation.CODEC.listOf().optionalFieldOf("favorites", List.of()).forGetter(CatalogLists::favorites),
            Wanted.CODEC.listOf().optionalFieldOf("shopping_list", List.of()).forGetter(CatalogLists::wanted))
            .apply(instance, CatalogLists::new));
    public static final StreamCodec<ByteBuf, CatalogLists> STREAM_CODEC = StreamCodec.composite(
            ResourceLocation.STREAM_CODEC.apply(ByteBufCodecs.list(MAX_FAVORITES)), CatalogLists::favorites,
            Wanted.STREAM_CODEC.apply(ByteBufCodecs.list(MAX_WANTED)), CatalogLists::wanted,
            CatalogLists::new);

    public CatalogLists {
        favorites = List.copyOf(favorites);
        wanted = List.copyOf(wanted);
    }

    public boolean isFavorite(ResourceLocation item) {
        return favorites.contains(item);
    }

    /** These lists with {@code item} added to the favorites, or taken off if it was there. */
    public CatalogLists toggleFavorite(ResourceLocation item) {
        List<ResourceLocation> out = new ArrayList<>(favorites);
        if (!out.remove(item)) {
            if (out.size() >= MAX_FAVORITES) {
                return this;
            }
            out.add(item);
        }
        return new CatalogLists(out, wanted);
    }

    /** How many of {@code item} are on the shopping list. */
    public int count(ResourceLocation item) {
        for (Wanted entry : wanted) {
            if (entry.item().equals(item)) {
                return entry.count();
            }
        }
        return 0;
    }

    /** These lists with {@code amount} more (or, if negative, fewer) of {@code item} on the shopping list. */
    public CatalogLists add(ResourceLocation item, int amount) {
        List<Wanted> out = new ArrayList<>(wanted);
        int at = -1;
        for (int i = 0; i < out.size(); i++) {
            if (out.get(i).item().equals(item)) {
                at = i;
            }
        }
        int count = Mth.clamp((at < 0 ? 0 : out.get(at).count()) + amount, 0, MAX_COUNT);
        if (at >= 0 && count == 0) {
            out.remove(at);
        } else if (at >= 0) {
            out.set(at, new Wanted(item, count));
        } else if (count > 0 && out.size() < MAX_WANTED) {
            out.add(new Wanted(item, count));
        }
        return new CatalogLists(favorites, out);
    }

    public CatalogLists clearList() {
        return new CatalogLists(favorites, List.of());
    }
}
