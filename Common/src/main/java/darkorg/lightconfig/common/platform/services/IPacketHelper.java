package darkorg.lightconfig.common.platform.services;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

public interface IPacketHelper {
    void registerPayloadTypes();

    void registerClientBoundRecievers();

    void registerServerBoundRecievers();

    boolean canSend(ServerPlayer pServerPlayer);

    void sendToPlayer(ServerPlayer pServerPlayer, CustomPacketPayload pCustomPacketPayload);

    void sendSyncDataS2C(ServerPlayer pServerPlayer, CompoundTag pData);
}
