package com.reiko45.furniture.core.text;

import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/** The lines of text written on a neon sign, doormat, house number plate or shop sign. */
public class TextBlockEntity extends BlockEntity {
    private static final Codec<List<String>> LINES = Codec.STRING.listOf();
    private List<String> lines = List.of();

    public TextBlockEntity(BlockPos pos, BlockState state) {
        super(TextSigns.TEXT_BLOCK_ENTITY.get(), pos, state);
    }

    public List<String> lines() {
        return lines;
    }

    public boolean hasText() {
        return lines.stream().anyMatch(line -> !line.isBlank());
    }

    public void setLines(List<String> lines) {
        this.lines = List.copyOf(lines);
        setChanged();
        if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    /** Lines cut to the block's limits, with blank lines at the end dropped. */
    public static List<String> clean(List<String> lines, int count, int maxLength) {
        List<String> out = new ArrayList<>();
        for (int i = 0; i < count && i < lines.size(); i++) {
            String line = net.minecraft.util.StringUtil.filterText(lines.get(i)).strip();
            out.add(line.length() > maxLength ? line.substring(0, maxLength) : line);
        }
        while (!out.isEmpty() && out.get(out.size() - 1).isEmpty()) {
            out.remove(out.size() - 1);
        }
        return out;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (!lines.isEmpty()) {
            LINES.encodeStart(NbtOps.INSTANCE, lines).ifSuccess(list -> tag.put("Lines", list));
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        Tag list = tag.get("Lines");
        lines = list == null ? List.of() : LINES.parse(NbtOps.INSTANCE, list).result().orElse(List.of());
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveCustomOnly(registries);
    }

    @Override
    @Nullable
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
