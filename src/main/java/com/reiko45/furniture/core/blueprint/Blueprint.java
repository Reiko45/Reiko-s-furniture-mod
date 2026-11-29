package com.reiko45.furniture.core.blueprint;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.reiko45.furniture.ReikosFurniture;
import com.reiko45.furniture.core.placement.PieceLayout;
import com.reiko45.furniture.core.repaint.Repaint;
import com.reiko45.furniture.core.stain.Stains;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.jetbrains.annotations.Nullable;

/**
 * The furniture copied onto a room blueprint: the pieces (by their main block) in a box of up to
 * {@link #MAX_SIZE} blocks each way, with their stains, and the way the player faced when copying.
 * Never what is stored in them. Each piece is packed into one int: its x, y and z in the box (4 bits
 * each), its state's index in the palette (12 bits) and its stain (5 bits, 0 for none).
 */
public record Blueprint(BlockPos size, Direction facing, List<BlockState> palette, List<Integer> pieces) {
    public static final int MAX_SIZE = 16;
    public static final int MAX_PIECES = MAX_SIZE * MAX_SIZE * MAX_SIZE;

    /** A block from a mod that is gone loads as air, and is left out when building. */
    private static final Codec<BlockState> LENIENT_STATE = BlockState.CODEC.orElse(Blocks.AIR.defaultBlockState());
    public static final Codec<Blueprint> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BlockPos.CODEC.fieldOf("size").forGetter(Blueprint::size),
            Direction.CODEC.fieldOf("facing").forGetter(Blueprint::facing),
            LENIENT_STATE.listOf().fieldOf("palette").forGetter(Blueprint::palette),
            Codec.INT.listOf().fieldOf("pieces").forGetter(Blueprint::pieces)).apply(instance, Blueprint::new));
    public static final StreamCodec<ByteBuf, Blueprint> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, Blueprint::size,
            Direction.STREAM_CODEC, Blueprint::facing,
            ByteBufCodecs.idMapper(Block.BLOCK_STATE_REGISTRY).apply(ByteBufCodecs.list(MAX_PIECES)), Blueprint::palette,
            ByteBufCodecs.INT.apply(ByteBufCodecs.list(MAX_PIECES)), Blueprint::pieces,
            Blueprint::new);

    /** States that are only about the moment (open doors, someone in bed, under water) start out plain. */
    private static final List<BooleanProperty> RESET = List.of(BlockStateProperties.OPEN, BlockStateProperties.POWERED,
            BlockStateProperties.OCCUPIED, BlockStateProperties.WATERLOGGED);

    public Blueprint {
        palette = List.copyOf(palette);
        pieces = List.copyOf(pieces);
    }

    /** One piece to build: its main block and stain, where it goes. */
    public record Piece(BlockPos pos, BlockState state, @Nullable DyeColor stain) {
    }

    public int pieceCount() {
        return pieces.size();
    }

    /** Whether the blocks between the two corners fit on a blueprint. */
    public static boolean fits(BlockPos a, BlockPos b) {
        return Math.abs(a.getX() - b.getX()) < MAX_SIZE && Math.abs(a.getY() - b.getY()) < MAX_SIZE
                && Math.abs(a.getZ() - b.getZ()) < MAX_SIZE;
    }

    /** Whether the block is one of the mod's. */
    public static boolean isFurniture(BlockState state) {
        return BuiltInRegistries.BLOCK.getKey(state.getBlock()).getNamespace().equals(ReikosFurniture.MODID);
    }

    /** Copies the furniture between two corners (which must {@link #fits fit}). */
    public static Blueprint capture(Level level, BlockPos a, BlockPos b, Direction facing) {
        BlockPos min = new BlockPos(Math.min(a.getX(), b.getX()), Math.min(a.getY(), b.getY()), Math.min(a.getZ(), b.getZ()));
        BlockPos max = new BlockPos(Math.max(a.getX(), b.getX()), Math.max(a.getY(), b.getY()), Math.max(a.getZ(), b.getZ()));
        Map<BlockState, Integer> palette = new LinkedHashMap<>();
        List<Integer> pieces = new ArrayList<>();
        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            BlockState state = level.getBlockState(pos);
            if (!isFurniture(state) || !PieceLayout.isMain(state)) {
                continue;
            }
            BlockState plain = plain(state);
            int index = palette.computeIfAbsent(plain, s -> palette.size());
            DyeColor stain = Repaint.isWooden(state.getBlock()) ? Stains.getPiece(level, pos) : null;
            BlockPos rel = pos.subtract(min);
            pieces.add(pack(rel.getX(), rel.getY(), rel.getZ(), index, stain));
        }
        BlockPos size = max.subtract(min).offset(1, 1, 1);
        return new Blueprint(size, facing.getAxis().isHorizontal() ? facing : Direction.NORTH, List.copyOf(palette.keySet()), pieces);
    }

    private static BlockState plain(BlockState state) {
        for (BooleanProperty property : RESET) {
            if (state.hasProperty(property)) {
                state = state.setValue(property, false);
            }
        }
        if (state.getBlock() instanceof com.reiko45.furniture.theater.ProjectorScreenBlock) {
            state = state.setValue(com.reiko45.furniture.theater.ProjectorScreenBlock.LIT, false);
        }
        return state;
    }

    static int pack(int x, int y, int z, int index, @Nullable DyeColor stain) {
        return x | y << 4 | z << 8 | index << 12 | (stain == null ? 0 : stain.getId() + 1) << 24;
    }

    /**
     * The pieces as they would be built with the layout turned by {@code rotation} and its bottom centred
     * on {@code anchor}, lowest first.
     */
    public List<Piece> layout(BlockPos anchor, Rotation rotation) {
        BlockPos corner = new BlockPos(size.getX() - 1, size.getY() - 1, size.getZ() - 1).rotate(rotation);
        int minX = Math.min(0, corner.getX());
        int minZ = Math.min(0, corner.getZ());
        int width = Math.abs(corner.getX()) + 1;
        int depth = Math.abs(corner.getZ()) + 1;
        BlockPos origin = anchor.offset(-minX - width / 2, 0, -minZ - depth / 2);
        List<Piece> out = new ArrayList<>();
        for (int packed : pieces) {
            int index = packed >> 12 & 0xFFF;
            BlockState state = index < palette.size() ? palette.get(index) : Blocks.AIR.defaultBlockState();
            if (state.isAir()) {
                continue;
            }
            int stain = packed >> 24 & 0x1F;
            BlockPos rel = new BlockPos(packed & 0xF, packed >> 4 & 0xF, packed >> 8 & 0xF).rotate(rotation);
            out.add(new Piece(origin.offset(rel), state.rotate(rotation), stain == 0 ? null : DyeColor.byId(stain - 1)));
        }
        out.sort(Comparator.comparingInt((Piece piece) -> piece.pos().getY()).thenComparingLong(piece -> piece.pos().asLong()));
        return out;
    }

    /** How many of each item building it takes, in the order they were copied. */
    public Map<Item, Integer> items() {
        Map<Item, Integer> items = new LinkedHashMap<>();
        for (int packed : pieces) {
            int index = packed >> 12 & 0xFFF;
            if (index < palette.size() && !palette.get(index).isAir()) {
                items.merge(palette.get(index).getBlock().asItem(), 1, Integer::sum);
            }
        }
        return items;
    }

    /** The turn that makes a layout copied facing {@link #facing} face {@code now}, plus {@code extraTurns}. */
    public Rotation rotationFor(Direction now, int extraTurns) {
        int steps = now.get2DDataValue() - facing.get2DDataValue() + extraTurns;
        return Rotation.values()[steps & 3];
    }
}
