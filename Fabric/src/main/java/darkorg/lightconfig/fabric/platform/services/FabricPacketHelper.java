package darkorg.lightconfig.fabric.platform.services;

import darkorg.lightconfig.common.network.SyncDataS2CPayload;
import darkorg.lightconfig.common.platform.services.IPacketHelper;
import darkorg.lightconfig.fabric.network.FabricPackets;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

public final class FabricPacketHelper implements IPacketHelper {
    @Override
    public void registerPayloadTypes() {
        FabricPackets.registerPayloadTypes();
    }

    @Override
    public void registerClientBoundRecievers() {
        FabricPackets.registerS2CPackets();
    }

    @Override
    public void registerServerBoundRecievers() {
        FabricPackets.registerC2SPackets();
    }

    @Override
    public boolean canSend(ServerPlayer pServerPlayer) {
        return ServerPlayNetworking.canSend(pServerPlayer, SyncDataS2CPayload.TYPE);
    }

    @Override
    public void sendToPlayer(ServerPlayer pServerPlayer, CustomPacketPayload pCustomPacketPayload) {
        ServerPlayNetworking.send(pServerPlayer, pCustomPacketPayload);
    }

    @Override
    public void sendSyncDataS2C(ServerPlayer pServerPlayer, CompoundTag pData) {
        sendToPlayer(pServerPlayer, new SyncDataS2CPayload(pData));
    }
}
