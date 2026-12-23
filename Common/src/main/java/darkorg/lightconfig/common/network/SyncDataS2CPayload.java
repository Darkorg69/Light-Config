package darkorg.lightconfig.common.network;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jetbrains.annotations.NotNull;

/**
 * Common, loader-agnostic packet. It is built entirely on vanilla networking types,
 * so each loader only has to register it with its own networking implementation.
 */
public record SyncDataS2CPayload(CompoundTag data) implements CustomPacketPayload {
    public static final Type<SyncDataS2CPayload> TYPE = new Type<>(ModPackets.SYNC_DATA_S2C);
    public static final StreamCodec<FriendlyByteBuf, SyncDataS2CPayload> STREAM_CODEC =
            StreamCodec.composite(ByteBufCodecs.COMPOUND_TAG, SyncDataS2CPayload::data, SyncDataS2CPayload::new);

    @Override
    public @NotNull CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
